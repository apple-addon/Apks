package Bi;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1470a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f1471b;

    public /* synthetic */ q(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f1470a = r2
            r0.f1471b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r4 = this;
            int r0 = r4.f1470a
            switch(r0) {
                case 0: goto L88;
                case 1: goto L71;
                case 2: goto L63;
                default: goto L5;
            }
        L5:
            java.lang.Object r4 = r4.f1471b
            yi.p r4 = (p503yi.AbstractC6943p) r4
            boolean r0 = r4.isSuspend()
            r1 = 0
            if (r0 == 0) goto L58
            zi.h r0 = r4.n()
            java.util.List r0 = r0.b()
            java.lang.Object r0 = p042bi.v.m0(r0)
            boolean r2 = r0 instanceof java.lang.reflect.ParameterizedType
            if (r2 == 0) goto L23
            java.lang.reflect.ParameterizedType r0 = (java.lang.reflect.ParameterizedType) r0
            goto L24
        L23:
            r0 = r1
        L24:
            if (r0 == 0) goto L2b
            java.lang.reflect.Type r2 = r0.getRawType()
            goto L2c
        L2b:
            r2 = r1
        L2c:
            java.lang.Class<kotlin.coroutines.Continuation> r3 = kotlin.coroutines.Continuation.class
            boolean r2 = kotlin.jvm.internal.l.c(r2, r3)
            if (r2 == 0) goto L58
            java.lang.reflect.Type[] r0 = r0.getActualTypeArguments()
            java.lang.String r2 = "getActualTypeArguments(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            java.lang.Object r0 = p042bi.n.f0(r0)
            boolean r2 = r0 instanceof java.lang.reflect.WildcardType
            if (r2 == 0) goto L48
            java.lang.reflect.WildcardType r0 = (java.lang.reflect.WildcardType) r0
            goto L49
        L48:
            r0 = r1
        L49:
            if (r0 == 0) goto L58
            java.lang.reflect.Type[] r0 = r0.getLowerBounds()
            if (r0 == 0) goto L58
            java.lang.Object r0 = p042bi.n.Q(r0)
            r1 = r0
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
        L58:
            if (r1 != 0) goto L62
            zi.h r4 = r4.n()
            java.lang.reflect.Type r1 = r4.getReturnType()
        L62:
            return r1
        L63:
            uj.f$a r0 = new uj.f$a
            java.lang.Object r4 = r4.f1471b
            uj.f r4 = (p426uj.AbstractC6314f) r4
            java.util.Collection r4 = r4.g()
            r0.<init>(r4)
            return r0
        L71:
            java.lang.Object r4 = r4.f1471b
            sj.x r4 = (p388sj.x) r4
            qj.n r0 = r4.l
            qj.l r1 = r0.f74461a
            qj.d<Fi.b, ij.g<?>> r1 = r1.f74445e
            Yi.r r4 = r4.f75798x
            aj.c r0 = r0.f74462b
            java.util.ArrayList r4 = r1.k(r4, r0)
            java.util.List r4 = p042bi.v.M0(r4)
            return r4
        L88:
            dj.c r0 = Bi.s.f1485i
            java.lang.Object r4 = r4.f1471b
            Hi.N r4 = (Hi.N) r4
            Ei.P r4 = r4.o0(r0)
            nj.l r4 = r4.l()
            return r4
    }
}
