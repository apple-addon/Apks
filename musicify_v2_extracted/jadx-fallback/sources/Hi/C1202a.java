package Hi;

/* JADX INFO: renamed from: Hi.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1202a implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6468b;

    public /* synthetic */ C1202a(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6467a = r2
            r0.f6468b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            int r0 = r5.f6467a
            switch(r0) {
                case 0: goto L8e;
                case 1: goto L50;
                case 2: goto L40;
                default: goto L5;
            }
        L5:
            uj.Y r6 = (p426uj.Y) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r5 = r5.f6468b
            uj.f r5 = (p426uj.AbstractC6314f) r5
            r5.getClass()
            boolean r5 = r6 instanceof p426uj.AbstractC6314f
            if (r5 == 0) goto L1b
            r5 = r6
            uj.f r5 = (p426uj.AbstractC6314f) r5
            goto L1c
        L1b:
            r5 = 0
        L1c:
            if (r5 == 0) goto L34
            tj.i<uj.f$a> r6 = r5.f77047b
            java.lang.Object r6 = r6.invoke()
            uj.f$a r6 = (p426uj.AbstractC6314f.a) r6
            java.util.Collection<uj.z> r6 = r6.f77048a
            r0 = 0
            java.util.Collection r5 = r5.i(r0)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r5 = p042bi.v.u0(r5, r6)
            goto L3d
        L34:
            java.util.Collection r5 = r6.b()
            java.lang.String r6 = "getSupertypes(...)"
            kotlin.jvm.internal.l.f(r5, r6)
        L3d:
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            return r5
        L40:
            dj.f r6 = (p087dj.f) r6
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r5 = r5.f6468b
            Ri.v r5 = (Ri.C2042v) r5
            java.util.ArrayList r5 = r5.N(r6)
            return r5
        L50:
            Ui.x r6 = (Ui.x) r6
            java.lang.String r0 = "typeParameter"
            kotlin.jvm.internal.l.g(r6, r0)
            java.lang.Object r5 = r5.f6468b
            Qi.j r5 = (Qi.j) r5
            java.util.LinkedHashMap r0 = r5.f15914d
            java.lang.Object r0 = r0.get(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L8c
            int r0 = r0.intValue()
            Ri.V r1 = new Ri.V
            Qi.i r2 = r5.f15911a
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            Qi.i r3 = new Qi.i
            Qi.c r4 = r2.f15907a
            java.lang.Object r2 = r2.f15909c
            r3.<init>(r4, r5, r2)
            Ei.l r2 = r5.f15912b
            Fi.g r4 = r2.getAnnotations()
            Qi.i r3 = D1.c.g(r3, r4)
            int r5 = r5.f15913c
            int r5 = r5 + r0
            r1.<init>(r3, r6, r5, r2)
            goto L8d
        L8c:
            r1 = 0
        L8d:
            return r1
        L8e:
            vj.g r6 = (vj.g) r6
            java.lang.Object r5 = r5.f6468b
            H.h0 r5 = (H.C1166h0) r5
            java.lang.Object r5 = r5.f5804b
            Hi.d r5 = (Hi.AbstractC1205d) r5
            r6.f(r5)
            tj.i<uj.H> r5 = r5.f6484b
            java.lang.Object r5 = r5.invoke()
            uj.H r5 = (p426uj.H) r5
            return r5
    }
}
