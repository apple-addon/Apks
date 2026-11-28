package Vi;

/* JADX INFO: renamed from: Vi.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2623u implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24336b;

    public /* synthetic */ C2623u(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24335a = r2
            r0.f24336b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r5) {
            r4 = this;
            int r0 = r4.f24335a
            switch(r0) {
                case 0: goto Lb2;
                case 1: goto L6f;
                default: goto L5;
            }
        L5:
            dj.f r5 = (p087dj.f) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.Object r4 = r4.f24336b
            sj.q$b r4 = (sj.q.b) r4
            java.util.LinkedHashMap r0 = r4.f75762b
            Yi.m$a r1 = Yi.m.f27225X
            java.lang.String r2 = "PARSER"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Object r0 = r0.get(r5)
            byte[] r0 = (byte[]) r0
            sj.q r4 = r4.f75769i
            if (r0 == 0) goto L38
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r0)
            sj.q$b$a r0 = new sj.q$b$a
            r0.<init>(r1, r2, r4)
            Fj.i r0 = Fj.p.w(r0)
            java.util.List r0 = Fj.t.M(r0)
            java.util.Collection r0 = (java.util.Collection) r0
            goto L3a
        L38:
            bi.x r0 = p042bi.x.f36258a
        L3a:
            r1 = r0
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r2 = new java.util.ArrayList
            int r0 = r0.size()
            r2.<init>(r0)
            java.util.Iterator r0 = r1.iterator()
        L4a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L65
            java.lang.Object r1 = r0.next()
            Yi.m r1 = (Yi.m) r1
            qj.n r3 = r4.f75756b
            qj.E r3 = r3.f74469i
            kotlin.jvm.internal.l.d(r1)
            sj.u r1 = r3.f(r1)
            r2.add(r1)
            goto L4a
        L65:
            r4.k(r5, r2)
            java.util.List r4 = B3.h.h(r2)
            java.util.Collection r4 = (java.util.Collection) r4
            return r4
        L6f:
            uj.d0 r5 = (p426uj.d0) r5
            java.lang.String r0 = "it"
            kotlin.jvm.internal.l.g(r5, r0)
            boolean r0 = r5.b()
            if (r0 == 0) goto L7f
            java.lang.String r4 = "*"
            goto Lb1
        L7f:
            uj.z r0 = r5.getType()
            java.lang.String r1 = "getType(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            java.lang.Object r4 = r4.f24336b
            fj.q r4 = (p130fj.q) r4
            java.lang.String r4 = r4.Y(r0)
            uj.p0 r0 = r5.c()
            uj.p0 r1 = p426uj.p0.INVARIANT
            if (r0 != r1) goto L99
            goto Lb1
        L99:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            uj.p0 r5 = r5.c()
            r0.append(r5)
            r5 = 32
            r0.append(r5)
            r0.append(r4)
            java.lang.String r4 = r0.toString()
        Lb1:
            return r4
        Lb2:
            Vi.Z$a$a r5 = (Vi.Z.a.C0253a) r5
            java.lang.String r0 = "$this$function"
            kotlin.jvm.internal.l.g(r5, r0)
            Vi.h r0 = Vi.Q.f24269b
            Vi.h[] r0 = new Vi.C2611h[]{r0}
            java.lang.Object r4 = r4.f24336b
            java.lang.String r4 = (java.lang.String) r4
            r5.b(r4, r0)
            kotlin.Unit r4 = kotlin.Unit.f62964a
            return r4
    }
}
