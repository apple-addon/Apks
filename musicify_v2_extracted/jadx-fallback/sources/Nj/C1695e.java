package Nj;

/* JADX INFO: renamed from: Nj.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1695e<T> extends Nj.AbstractC1687a<T> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.lang.Thread f13614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.AbstractC1696e0 f13615e;

    public C1695e(p108ei.e r2, java.lang.Thread r3, Nj.AbstractC1696e0 r4) {
            r1 = this;
            r0 = 1
            r1.<init>(r2, r0)
            r1.f13614d = r3
            r1.f13615e = r4
            return
    }

    @Override // Nj.C1733x0
    public final void K(java.lang.Object r1) {
            r0 = this;
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            java.lang.Thread r0 = r0.f13614d
            boolean r1 = kotlin.jvm.internal.l.c(r1, r0)
            if (r1 != 0) goto Lf
            java.util.concurrent.locks.LockSupport.unpark(r0)
        Lf:
            return
    }
}
