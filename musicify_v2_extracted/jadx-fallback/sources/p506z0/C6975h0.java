package p506z0;

/* JADX INFO: renamed from: z0.h0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6975h0 implements p506z0.InterfaceC6961c1, Nj.D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p108ei.e f86033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> f86034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uj.C2505d f86035c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Nj.J0 f86036d;

    public C6975h0(p108ei.e r1, p308oi.p<? super Nj.G, ? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r2) {
            r0 = this;
            r0.<init>()
            r0.f86033a = r1
            r0.f86034b = r2
            ei.e r1 = r1.plus(r0)
            Uj.d r1 = Nj.H.a(r1)
            r0.f86035c = r1
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void d() {
            r4 = this;
            Nj.J0 r0 = r4.f86036d
            if (r0 == 0) goto L9
            java.lang.String r1 = "Old job was still running!"
            Nj.C1727u0.f(r0, r1)
        L9:
            r0 = 3
            oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> r1 = r4.f86034b
            Uj.d r2 = r4.f86035c
            r3 = 0
            Nj.J0 r0 = Nj.C1699g.c(r2, r3, r3, r1, r0)
            r4.f86036d = r0
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void e() {
            r2 = this;
            Nj.J0 r0 = r2.f86036d
            if (r0 == 0) goto Lc
            z0.j0 r1 = new z0.j0
            r1.<init>()
            r0.Q(r1)
        Lc:
            r0 = 0
            r2.f86036d = r0
            return
    }

    @Override // p506z0.InterfaceC6961c1
    public final void f() {
            r2 = this;
            Nj.J0 r0 = r2.f86036d
            if (r0 == 0) goto Lc
            z0.j0 r1 = new z0.j0
            r1.<init>()
            r0.Q(r1)
        Lc:
            r0 = 0
            r2.f86036d = r0
            return
    }

    @Override // p108ei.e
    public final <R> R fold(R r1, p308oi.p<? super R, ? super ei.e.a, ? extends R> r2) {
            r0 = this;
            java.lang.Object r0 = r2.invoke(r1, r0)
            return r0
    }

    @Override // p108ei.e
    public final <E extends ei.e.a> E get(ei.e.b<E> r1) {
            r0 = this;
            ei.e$a r0 = ei.e.a.C0675a.a(r0, r1)
            return r0
    }

    @Override // ei.e.a
    public final ei.e.b<?> getKey() {
            r0 = this;
            Nj.D$a r0 = Nj.D.a.f13561a
            return r0
    }

    @Override // Nj.D
    public final void handleException(p108ei.e r2, java.lang.Throwable r3) {
            r1 = this;
            N0.h$a r0 = N0.h.f12650b
            ei.e$a r0 = r2.get(r0)
            N0.h r0 = (N0.h) r0
            if (r0 == 0) goto Ld
            r0.e(r1, r3)
        Ld:
            Nj.D$a r0 = Nj.D.a.f13561a
            ei.e r1 = r1.f86033a
            ei.e$a r1 = r1.get(r0)
            Nj.D r1 = (Nj.D) r1
            if (r1 == 0) goto L1d
            r1.handleException(r2, r3)
            return
        L1d:
            throw r3
    }

    @Override // p108ei.e
    public final p108ei.e minusKey(ei.e.b<?> r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.b(r0, r1)
            return r0
    }

    @Override // p108ei.e
    public final p108ei.e plus(p108ei.e r1) {
            r0 = this;
            ei.e r0 = ei.e.a.C0675a.c(r0, r1)
            return r0
    }
}
