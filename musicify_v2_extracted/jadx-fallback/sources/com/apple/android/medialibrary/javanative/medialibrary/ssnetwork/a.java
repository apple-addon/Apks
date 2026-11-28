package com.apple.android.medialibrary.javanative.medialibrary.ssnetwork;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr a(com.apple.android.music.model.CollectionItemView r5) {
            com.google.gson.GsonBuilder r0 = new com.google.gson.GsonBuilder
            r0.<init>()
            r0.enableComplexMapKeySerialization()
            com.google.gson.Gson r0 = r0.create()
            java.lang.String r0 = r0.toJson(r5)
            com.google.gson.GsonBuilder r1 = new com.google.gson.GsonBuilder
            r1.<init>()
            com.google.gson.GsonBuilder r1 = r1.setPrettyPrinting()
            com.google.gson.GsonBuilder r1 = r1.serializeNulls()
            com.google.gson.Gson r1 = r1.create()
            r1.toJson(r5)
            r0.length()
            r1 = 0
            java.lang.String r2 = "UTF-8"
            byte[] r0 = r0.getBytes(r2)     // Catch: java.io.UnsupportedEncodingException -> L42
            int r2 = r0.length     // Catch: java.io.UnsupportedEncodingException -> L42
            int r2 = r0.length     // Catch: java.io.UnsupportedEncodingException -> L42
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemPtr r1 = com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem.LookupItemPtr.createWithJSONByteArray(r0, r2)     // Catch: java.io.UnsupportedEncodingException -> L42
            com.apple.android.medialibrary.javanative.medialibrary.ssnetwork.LookupItem$LookupItemNative r0 = r1.get()     // Catch: java.io.UnsupportedEncodingException -> L42
            java.lang.String r2 = "persistentId"
            long r3 = r5.getPersistentId()     // Catch: java.io.UnsupportedEncodingException -> L42
            r0.setValueForKeyLongLong(r2, r3)     // Catch: java.io.UnsupportedEncodingException -> L42
            return r1
        L42:
            r5 = move-exception
            r5.printStackTrace()
            return r1
    }
}
