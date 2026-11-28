package Nj;

/* JADX INFO: renamed from: Nj.w0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC1731w0 extends Uj.m implements Nj.InterfaceC1688a0, Nj.InterfaceC1712m0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Nj.C1733x0 f13664d;

    public AbstractC1731w0() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // Nj.InterfaceC1712m0
    public final Nj.B0 b() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // Nj.InterfaceC1688a0
    public final void dispose() {
            r5 = this;
            Nj.x0 r0 = r5.h()
        L4:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = Nj.C1733x0.f13666a
            java.lang.Object r2 = r1.get(r0)
            boolean r3 = r2 instanceof Nj.AbstractC1731w0
            if (r3 == 0) goto L21
            if (r2 == r5) goto L11
            goto L6c
        L11:
            Nj.d0 r3 = Nj.y0.f13685g
        L13:
            boolean r4 = r1.compareAndSet(r0, r2, r3)
            if (r4 == 0) goto L1a
            goto L6c
        L1a:
            java.lang.Object r4 = r1.get(r0)
            if (r4 == r2) goto L13
            goto L4
        L21:
            boolean r0 = r2 instanceof Nj.InterfaceC1712m0
            if (r0 == 0) goto L6c
            Nj.m0 r2 = (Nj.InterfaceC1712m0) r2
            Nj.B0 r0 = r2.b()
            if (r0 == 0) goto L6c
        L2d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = Uj.m.f22943a
            java.lang.Object r1 = r0.get(r5)
            boolean r2 = r1 instanceof Uj.s
            if (r2 == 0) goto L3c
            Uj.s r1 = (Uj.s) r1
            Uj.m r5 = r1.f22959a
            return
        L3c:
            if (r1 != r5) goto L41
            Uj.m r1 = (Uj.m) r1
            return
        L41:
            java.lang.String r2 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode"
            kotlin.jvm.internal.l.e(r1, r2)
            r2 = r1
            Uj.m r2 = (Uj.m) r2
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r3 = Uj.m.f22945c
            java.lang.Object r4 = r3.get(r2)
            Uj.s r4 = (Uj.s) r4
            if (r4 != 0) goto L5b
            Uj.s r4 = new Uj.s
            r4.<init>(r2)
            r3.set(r2, r4)
        L5b:
            boolean r3 = r0.compareAndSet(r5, r1, r4)
            if (r3 == 0) goto L65
            r2.d()
            return
        L65:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L5b
            goto L2d
        L6c:
            return
    }

    public Nj.InterfaceC1721r0 getParent() {
            r0 = this;
            Nj.x0 r0 = r0.h()
            return r0
    }

    public final Nj.C1733x0 h() {
            r0 = this;
            Nj.x0 r0 = r0.f13664d
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "job"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public abstract boolean i();

    @Override // Nj.InterfaceC1712m0
    public final boolean isActive() {
            r0 = this;
            r0 = 1
            return r0
    }

    public abstract void j(java.lang.Throwable r1);

    @Override // Uj.m
    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.Class r1 = r2.getClass()
            java.lang.String r1 = r1.getSimpleName()
            r0.append(r1)
            r1 = 64
            r0.append(r1)
            java.lang.String r1 = Nj.K.e(r2)
            r0.append(r1)
            java.lang.String r1 = "[job@"
            r0.append(r1)
            Nj.x0 r2 = r2.h()
            java.lang.String r2 = Nj.K.e(r2)
            r0.append(r2)
            r2 = 93
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
