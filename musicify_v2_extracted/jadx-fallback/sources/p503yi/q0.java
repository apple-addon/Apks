package p503yi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.ref.WeakReference<java.lang.ClassLoader> f85784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f85785b;

    public q0(java.lang.ClassLoader r2) {
            r1 = this;
            r1.<init>()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r2)
            r1.f85784a = r0
            int r2 = java.lang.System.identityHashCode(r2)
            r1.f85785b = r2
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof p503yi.q0
            if (r0 == 0) goto L16
            java.lang.ref.WeakReference<java.lang.ClassLoader> r1 = r1.f85784a
            java.lang.Object r1 = r1.get()
            yi.q0 r2 = (p503yi.q0) r2
            java.lang.ref.WeakReference<java.lang.ClassLoader> r2 = r2.f85784a
            java.lang.Object r2 = r2.get()
            if (r1 != r2) goto L16
            r1 = 1
            return r1
        L16:
            r1 = 0
            return r1
    }

    public final int hashCode() {
            r0 = this;
            int r0 = r0.f85785b
            return r0
    }

    public final java.lang.String toString() {
            r0 = this;
            java.lang.ref.WeakReference<java.lang.ClassLoader> r0 = r0.f85784a
            java.lang.Object r0 = r0.get()
            java.lang.ClassLoader r0 = (java.lang.ClassLoader) r0
            if (r0 == 0) goto L12
            java.lang.String r0 = r0.toString()
            if (r0 != 0) goto L11
            goto L12
        L11:
            return r0
        L12:
            java.lang.String r0 = "<null>"
            return r0
    }
}
