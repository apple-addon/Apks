package Zj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class k extends Uj.v<Zj.k> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ java.util.concurrent.atomic.AtomicReferenceArray f28627e;

    public k(long r1, Zj.k r3, int r4) {
            r0 = this;
            r0.<init>(r1, r3, r4)
            java.util.concurrent.atomic.AtomicReferenceArray r1 = new java.util.concurrent.atomic.AtomicReferenceArray
            int r2 = Zj.j.f28626f
            r1.<init>(r2)
            r0.f28627e = r1
            return
    }

    @Override // Uj.v
    public final int g() {
            r0 = this;
            int r0 = Zj.j.f28626f
            return r0
    }

    @Override // Uj.v
    public final void h(int r2, p108ei.e r3) {
            r1 = this;
            Uj.y r3 = Zj.j.f28625e
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r1.f28627e
            r0.set(r2, r3)
            r1.i()
            return
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "SemaphoreSegment[id="
            r0.<init>(r1)
            long r1 = r3.f22962c
            r0.append(r1)
            java.lang.String r1 = ", hashCode="
            r0.append(r1)
            int r3 = r3.hashCode()
            r0.append(r3)
            r3 = 93
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
