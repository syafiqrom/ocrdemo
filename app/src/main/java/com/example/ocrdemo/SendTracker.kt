package com.example.ocrdemo

import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference

// Lives outside the Activity, so send states survive rotation and theme changes
object SendTracker {
    val sending = mutableSetOf<String>()   // not yet confirmed by the server
    val unsent = mutableSetOf<String>()    // rejected, can be scanned again
    var onResult: ((String, DatabaseError?) -> Unit)? = null

    fun send(root: DatabaseReference, updates: Map<String, Any?>, number: String) {
        unsent.remove(number)
        sending.add(number)
        root.updateChildren(updates) { error, _ ->
            sending.remove(number)
            if (error != null) unsent.add(number)
            onResult?.invoke(number, error)
        }
    }

    fun clear() {
        sending.clear()
        unsent.clear()
    }
}