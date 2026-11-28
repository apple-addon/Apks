package com.google.android.gms.internal.cast;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H {
    public static java.util.Map a(java.lang.String r2, android.os.Bundle r3) {
            java.io.Serializable r2 = r3.getSerializable(r2)
            java.util.Map r2 = (java.util.Map) r2
            if (r2 != 0) goto Lb
            com.google.android.gms.internal.cast.r1 r2 = com.google.android.gms.internal.cast.C4489r1.f53269g
            return r2
        Lb:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.Set r2 = r2.entrySet()
            java.util.Iterator r2 = r2.iterator()
        L18:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L42
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            if (r0 == 0) goto L18
            java.lang.Object r1 = r0.getKey()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.getValue()
            if (r1 == 0) goto L18
            java.lang.Object r1 = r0.getKey()
            java.lang.Integer r1 = (java.lang.Integer) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            r3.put(r1, r0)
            goto L18
        L42:
            java.util.Map r2 = java.util.Collections.unmodifiableMap(r3)
            return r2
    }
}
