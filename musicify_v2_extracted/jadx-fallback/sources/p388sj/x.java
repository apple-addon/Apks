package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class x extends Hi.AbstractC1206e {
    public final p348qj.C6251n l;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final Yi.r f75798x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p388sj.a f75799y;

    public x(p348qj.C6251n r11, Yi.r r12, int r13) {
            r10 = this;
            java.lang.String r0 = "c"
            kotlin.jvm.internal.l.g(r11, r0)
            qj.l r0 = r11.f74461a
            tj.c r2 = r0.f74441a
            Fi.g$a$a r4 = Fi.g.a.f4448a
            int r1 = r12.f27361e
            aj.c r3 = r11.f74462b
            dj.f r5 = p348qj.F.b(r3, r1)
            Yi.r$c r1 = r12.f27363g
            java.lang.String r3 = "getVariance(...)"
            kotlin.jvm.internal.l.f(r1, r3)
            int[] r3 = qj.I.a.f74403c
            int r1 = r1.ordinal()
            r1 = r3[r1]
            r3 = 1
            if (r1 == r3) goto L38
            r3 = 2
            if (r1 == r3) goto L35
            r3 = 3
            if (r1 != r3) goto L2f
            uj.p0 r1 = p426uj.p0.INVARIANT
        L2d:
            r6 = r1
            goto L3b
        L2f:
            ai.n r10 = new ai.n
            r10.<init>()
            throw r10
        L35:
            uj.p0 r1 = p426uj.p0.OUT_VARIANCE
            goto L2d
        L38:
            uj.p0 r1 = p426uj.p0.IN_VARIANCE
            goto L2d
        L3b:
            boolean r7 = r12.f27362f
            Ei.e0$a r9 = Ei.e0.a.f3436a
            Ei.k r3 = r11.f74463c
            r1 = r10
            r8 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            r1.l = r11
            r1.f75798x = r12
            sj.a r10 = new sj.a
            tj.c r11 = r0.f74441a
            Bi.q r12 = new Bi.q
            r13 = 1
            r12.<init>(r1, r13)
            r10.<init>(r11, r12)
            r1.f75799y = r10
            return
    }

    @Override // Hi.AbstractC1215n
    public final void N0(p426uj.AbstractC6333z r3) {
            r2 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "There should be no cycles for deserialized type parameters, but found for: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
    }

    @Override // Hi.AbstractC1215n
    public final java.util.List<p426uj.AbstractC6333z> O0() {
            r6 = this;
            qj.n r0 = r6.l
            aj.g r1 = r0.f74464d
            Yi.r r2 = r6.f75798x
            java.lang.String r3 = "<this>"
            kotlin.jvm.internal.l.g(r2, r3)
            java.util.List<Yi.p> r3 = r2.f27364h
            r4 = r3
            java.util.Collection r4 = (java.util.Collection) r4
            boolean r4 = r4.isEmpty()
            if (r4 != 0) goto L17
            goto L18
        L17:
            r3 = 0
        L18:
            r4 = 10
            if (r3 != 0) goto L4d
            java.util.List<java.lang.Integer> r2 = r2.f27365j
            java.lang.String r3 = "getUpperBoundIdList(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = p042bi.p.A(r2, r4)
            r3.<init>(r5)
            java.util.Iterator r2 = r2.iterator()
        L32:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto L4d
            java.lang.Object r5 = r2.next()
            java.lang.Integer r5 = (java.lang.Integer) r5
            kotlin.jvm.internal.l.d(r5)
            int r5 = r5.intValue()
            Yi.p r5 = r1.a(r5)
            r3.add(r5)
            goto L32
        L4d:
            boolean r1 = r3.isEmpty()
            if (r1 == 0) goto L60
            Bi.m r6 = p232kj.d.e(r6)
            uj.H r6 = r6.n()
            java.util.List r6 = Bd.c.l(r6)
            return r6
        L60:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r6 = new java.util.ArrayList
            int r1 = p042bi.p.A(r3, r4)
            r6.<init>(r1)
            java.util.Iterator r1 = r3.iterator()
        L6f:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L85
            java.lang.Object r2 = r1.next()
            Yi.p r2 = (Yi.p) r2
            qj.N r3 = r0.f74468h
            uj.z r2 = r3.g(r2)
            r6.add(r2)
            goto L6f
        L85:
            return r6
    }

    @Override // Ck.b0, Fi.a
    public final Fi.g getAnnotations() {
            r0 = this;
            sj.a r0 = r0.f75799y
            return r0
    }
}
