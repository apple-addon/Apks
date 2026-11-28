package Nj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G0<T> extends Nj.AbstractC1731w0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Nj.C1733x0.a f13565e;

    public G0(Nj.C1733x0.a r1) {
            r0 = this;
            r0.<init>()
            r0.f13565e = r1
            return
    }

    @Override // Nj.AbstractC1731w0
    public final boolean i() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.AbstractC1731w0
    public final void j(java.lang.Throwable r2) {
            r1 = this;
            Nj.x0 r2 = r1.h()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Nj.C1733x0.f13666a
            java.lang.Object r2 = r0.get(r2)
            boolean r0 = r2 instanceof Nj.C1726u
            Nj.x0$a r1 = r1.f13565e
            if (r0 == 0) goto L1c
            Nj.u r2 = (Nj.C1726u) r2
            java.lang.Throwable r2 = r2.f13662a
            ai.q$a r2 = p020ai.r.a(r2)
            r1.resumeWith(r2)
            return
        L1c:
            java.lang.Object r2 = Nj.y0.a(r2)
            r1.resumeWith(r2)
            return
    }
}
