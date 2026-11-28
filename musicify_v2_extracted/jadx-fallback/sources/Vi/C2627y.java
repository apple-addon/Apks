package Vi;

/* JADX INFO: renamed from: Vi.y, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2627y implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24339a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24340b;

    public /* synthetic */ C2627y(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24339a = r2
            r0.f24340b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f24339a
            switch(r0) {
                case 0: goto L5c;
                default: goto L5;
            }
        L5:
            uj.f$a r5 = (p426uj.AbstractC6314f.a) r5
            java.lang.String r0 = "supertypes"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f24340b
            uj.f r4 = (p426uj.AbstractC6314f) r4
            Ei.e0 r0 = r4.k()
            Hi.a r1 = new Hi.a
            r2 = 3
            r1.<init>(r4, r2)
            Ri.s r2 = new Ri.s
            r3 = 1
            r2.<init>(r4, r3)
            java.util.Collection<uj.z> r3 = r5.f77048a
            r0.a(r4, r3, r1, r2)
            boolean r0 = r3.isEmpty()
            r1 = 0
            if (r0 == 0) goto L3f
            uj.z r0 = r4.h()
            if (r0 == 0) goto L37
            java.util.List r0 = Bd.c.l(r0)
            goto L38
        L37:
            r0 = r1
        L38:
            if (r0 != 0) goto L3c
            bi.x r0 = p042bi.x.f36258a
        L3c:
            r3 = r0
            java.util.Collection r3 = (java.util.Collection) r3
        L3f:
            boolean r0 = r3 instanceof java.util.List
            if (r0 == 0) goto L46
            r1 = r3
            java.util.List r1 = (java.util.List) r1
        L46:
            if (r1 != 0) goto L4e
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.List r1 = p042bi.v.M0(r3)
        L4e:
            java.util.List r4 = r4.m(r1)
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r4, r0)
            r5.f77049b = r4
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
        L5c:
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0, r0, r0, r0}
            java.lang.Object r4 = r4.f24340b
            java.lang.String r4 = (java.lang.String) r4
            r5.a(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
