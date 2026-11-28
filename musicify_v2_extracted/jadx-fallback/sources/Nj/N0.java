package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class N0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final java.lang.ThreadLocal<Nj.AbstractC1696e0> f13574a = null;

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            Nj.N0.f13574a = r0
            return
    }

    public static Nj.AbstractC1696e0 a() {
            java.lang.ThreadLocal<Nj.e0> r0 = Nj.N0.f13574a
            java.lang.Object r1 = r0.get()
            Nj.e0 r1 = (Nj.AbstractC1696e0) r1
            if (r1 != 0) goto L16
            Nj.f r1 = new Nj.f
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r1.<init>(r2)
            r0.set(r1)
        L16:
            return r1
    }
}
