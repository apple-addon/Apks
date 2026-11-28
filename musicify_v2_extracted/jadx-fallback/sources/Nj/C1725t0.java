package Nj;

/* JADX INFO: renamed from: Nj.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C1725t0 extends Nj.C1733x0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f13660c;

    public C1725t0(Nj.InterfaceC1721r0 r6) {
            r5 = this;
            r0 = 1
            r5.<init>(r0)
            r5.j0(r6)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = Nj.C1733x0.f13667b
            java.lang.Object r1 = r6.get(r5)
            Nj.p r1 = (Nj.InterfaceC1717p) r1
            boolean r2 = r1 instanceof Nj.C1719q
            r3 = 0
            if (r2 == 0) goto L17
            Nj.q r1 = (Nj.C1719q) r1
            goto L18
        L17:
            r1 = r3
        L18:
            r2 = 0
            if (r1 == 0) goto L3b
            Nj.x0 r1 = r1.h()
        L1f:
            boolean r4 = r1.a0()
            if (r4 == 0) goto L26
            goto L3c
        L26:
            java.lang.Object r1 = r6.get(r1)
            Nj.p r1 = (Nj.InterfaceC1717p) r1
            boolean r4 = r1 instanceof Nj.C1719q
            if (r4 == 0) goto L33
            Nj.q r1 = (Nj.C1719q) r1
            goto L34
        L33:
            r1 = r3
        L34:
            if (r1 == 0) goto L3b
            Nj.x0 r1 = r1.h()
            goto L1f
        L3b:
            r0 = r2
        L3c:
            r5.f13660c = r0
            return
    }

    @Override // Nj.C1733x0
    public final boolean a0() {
            r0 = this;
            boolean r0 = r0.f13660c
            return r0
    }

    @Override // Nj.C1733x0
    public final boolean b0() {
            r0 = this;
            r0 = 1
            return r0
    }

    public final boolean z0() {
            r1 = this;
            kotlin.Unit r0 = kotlin.Unit.f62964a
            boolean r1 = r1.m0(r0)
            return r1
    }
}
