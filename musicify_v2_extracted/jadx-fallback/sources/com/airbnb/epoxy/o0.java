package com.airbnb.epoxy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.HashMap f37512b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.airbnb.epoxy.AbstractC3245w<?> f37513a;

    static {
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.airbnb.epoxy.o0.f37512b = r0
            return
    }

    public static int a(com.airbnb.epoxy.AbstractC3245w<?> r2) {
            int r0 = r2.n()
            if (r0 == 0) goto L7
            return r0
        L7:
            java.lang.Class r2 = r2.getClass()
            java.util.HashMap r0 = com.airbnb.epoxy.o0.f37512b
            java.lang.Object r1 = r0.get(r2)
            java.lang.Integer r1 = (java.lang.Integer) r1
            if (r1 != 0) goto L23
            int r1 = r0.size()
            int r1 = -r1
            int r1 = r1 + (-1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.put(r2, r1)
        L23:
            int r2 = r1.intValue()
            return r2
    }
}
