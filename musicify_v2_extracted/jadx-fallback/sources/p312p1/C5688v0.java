package p312p1;

/* JADX INFO: renamed from: p1.v0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5688v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.Class<? extends java.lang.Object>[] f68044a = null;

    static {
            java.lang.Class<android.util.Size> r5 = android.util.Size.class
            java.lang.Class<android.util.SizeF> r6 = android.util.SizeF.class
            java.lang.Class<java.io.Serializable> r0 = java.io.Serializable.class
            java.lang.Class<android.os.Parcelable> r1 = android.os.Parcelable.class
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Class<android.util.SparseArray> r3 = android.util.SparseArray.class
            java.lang.Class<android.os.Binder> r4 = android.os.Binder.class
            java.lang.Class[] r0 = new java.lang.Class[]{r0, r1, r2, r3, r4, r5, r6}
            p312p1.C5688v0.f68044a = r0
            return
    }

    public static final boolean a(java.lang.Object r4) {
            boolean r0 = r4 instanceof M0.o
            r1 = 0
            if (r0 == 0) goto L2b
            M0.o r4 = (M0.o) r4
            z0.t1 r0 = r4.b()
            z0.v0 r2 = p506z0.C7004v0.f86196a
            if (r0 == r2) goto L1f
            z0.t1 r0 = r4.b()
            z0.G1 r2 = p506z0.G1.f85886a
            if (r0 == r2) goto L1f
            z0.t1 r0 = r4.b()
            z0.a1 r2 = p506z0.C6955a1.f85997a
            if (r0 != r2) goto L47
        L1f:
            java.lang.Object r4 = r4.getValue()
            if (r4 != 0) goto L26
            goto L42
        L26:
            boolean r4 = a(r4)
            return r4
        L2b:
            boolean r0 = r4 instanceof p020ai.InterfaceC2826f
            if (r0 == 0) goto L34
            boolean r0 = r4 instanceof java.io.Serializable
            if (r0 == 0) goto L34
            return r1
        L34:
            java.lang.Class<? extends java.lang.Object>[] r0 = p312p1.C5688v0.f68044a
            r2 = r1
        L37:
            r3 = 7
            if (r2 >= r3) goto L47
            r3 = r0[r2]
            boolean r3 = r3.isInstance(r4)
            if (r3 == 0) goto L44
        L42:
            r4 = 1
            return r4
        L44:
            int r2 = r2 + 1
            goto L37
        L47:
            return r1
    }
}
