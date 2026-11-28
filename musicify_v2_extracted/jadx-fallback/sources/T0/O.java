package T0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class O extends kotlin.jvm.internal.n implements p308oi.l<p252m1.InterfaceC5445g.a, java.lang.Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T0.J f20701a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ T0.J f20702b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ T0.J f20703c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f20704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ T0.C2350s.b f20705e;

    public O(T0.J r1, T0.J r2, T0.J r3, int r4, T0.C2350s.b r5) {
            r0 = this;
            r0.f20701a = r1
            r0.f20702b = r2
            r0.f20703c = r3
            r0.f20704d = r4
            r0.f20705e = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // p308oi.l
    public final java.lang.Boolean invoke(p252m1.InterfaceC5445g.a r4) {
            r3 = this;
            m1.g$a r4 = (p252m1.InterfaceC5445g.a) r4
            T0.J r0 = r3.f20702b
            o1.q0 r1 = p291o1.C5571k.h(r0)
            T0.r r1 = r1.getFocusOwner()
            T0.J r1 = r1.f()
            T0.J r2 = r3.f20701a
            if (r2 == r1) goto L17
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            return r3
        L17:
            T0.s$b r1 = r3.f20705e
            T0.J r2 = r3.f20703c
            int r3 = r3.f20704d
            boolean r3 = T0.N.f(r0, r2, r3, r1)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r3)
            if (r3 != 0) goto L30
            boolean r3 = r4.a()
            if (r3 != 0) goto L2e
            goto L30
        L2e:
            r3 = 0
            return r3
        L30:
            return r0
    }
}
