package p024b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class V0<T> implements Qj.InterfaceC1833h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F.H<Q.j> f34417a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p024b0.W0 f34418b;

    public V0(F.H<Q.j> r1, p024b0.W0 r2) {
            r0 = this;
            r0.<init>()
            r0.f34417a = r1
            r0.f34418b = r2
            return
    }

    @Override // Qj.InterfaceC1833h
    public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
            r5 = this;
            Q.j r6 = (Q.j) r6
            boolean r7 = r6 instanceof Q.g
            F.H<Q.j> r0 = r5.f34417a
            if (r7 != 0) goto L41
            boolean r7 = r6 instanceof Q.d
            if (r7 != 0) goto L41
            boolean r7 = r6 instanceof Q.m.b
            if (r7 == 0) goto L11
            goto L41
        L11:
            boolean r7 = r6 instanceof Q.h
            if (r7 == 0) goto L1d
            Q.h r6 = (Q.h) r6
            Q.g r6 = r6.f15569a
            r0.k(r6)
            goto L44
        L1d:
            boolean r7 = r6 instanceof Q.e
            if (r7 == 0) goto L29
            Q.e r6 = (Q.e) r6
            Q.d r6 = r6.f15563a
            r0.k(r6)
            goto L44
        L29:
            boolean r7 = r6 instanceof Q.m.c
            if (r7 == 0) goto L35
            Q.m$c r6 = (Q.m.c) r6
            Q.m$b r6 = r6.f15578a
            r0.k(r6)
            goto L44
        L35:
            boolean r7 = r6 instanceof Q.m.a
            if (r7 == 0) goto L44
            Q.m$a r6 = (Q.m.a) r6
            Q.m$b r6 = r6.f15576a
            r0.k(r6)
            goto L44
        L41:
            r0.g(r6)
        L44:
            java.lang.Object[] r6 = r0.f3526a
            int r7 = r0.f3527b
            r0 = 0
            r1 = r0
        L4a:
            b0.W0 r2 = r5.f34418b
            if (r0 >= r7) goto L72
            r3 = r6[r0]
            Q.j r3 = (Q.j) r3
            boolean r4 = r3 instanceof Q.g
            if (r4 == 0) goto L5c
            r2.getClass()
            r1 = r1 | 2
            goto L6f
        L5c:
            boolean r4 = r3 instanceof Q.d
            if (r4 == 0) goto L66
            r2.getClass()
            r1 = r1 | 1
            goto L6f
        L66:
            boolean r3 = r3 instanceof Q.m.b
            if (r3 == 0) goto L6f
            r2.getClass()
            r1 = r1 | 4
        L6f:
            int r0 = r0 + 1
            goto L4a
        L72:
            z0.A0 r5 = r2.f34426b
            r5.f(r1)
            kotlin.Unit r5 = kotlin.Unit.f62964a
            return r5
    }
}
