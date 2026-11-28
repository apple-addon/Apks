package Vi;

/* JADX INFO: renamed from: Vi.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2606c implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f24299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f24300b;

    public /* synthetic */ C2606c(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f24299a = r2
            r0.f24300b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.l
    public final java.lang.Object invoke(java.lang.Object r12) {
            r11 = this;
            int r0 = r11.f24299a
            switch(r0) {
                case 0: goto L16;
                default: goto L5;
            }
        L5:
            X0.e r12 = (X0.e) r12
            java.lang.String r0 = "$this$record"
            kotlin.jvm.internal.l.g(r12, r0)
            java.lang.Object r11 = r11.f24300b
            Y0.e r11 = (Y0.e) r11
            Y0.g.a(r12, r11)
            kotlin.Unit r11 = kotlin.Unit.f62964a
            return r11
        L16:
            vj.r r0 = vj.r.f77928a
            Vi.d$a r12 = (Vi.AbstractC2607d.a) r12
            java.lang.String r1 = "it"
            kotlin.jvm.internal.l.g(r12, r1)
            java.lang.Object r11 = r11.f24300b
            Vi.d r11 = (Vi.AbstractC2607d) r11
            r1 = r11
            Vi.a0 r1 = (Vi.a0) r1
            boolean r1 = r1.f24295e
            r2 = 0
            xj.f r3 = r12.f24302a
            if (r1 == 0) goto L62
            if (r3 == 0) goto L62
            java.lang.String r1 = "$receiver"
            kotlin.jvm.internal.l.g(r3, r1)
            boolean r1 = r3 instanceof p426uj.AbstractC6333z
            if (r1 == 0) goto L3f
            boolean r1 = r3 instanceof Si.i
            r4 = 1
            if (r1 != r4) goto L62
            goto L131
        L3f:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "ClassicTypeSystemContext couldn't handle: "
            r11.<init>(r12)
            r11.append(r3)
            java.lang.String r12 = ", "
            r11.append(r12)
            java.lang.Class r12 = r3.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r11 = J3.C1330c.c(r0, r12, r11)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L62:
            if (r3 == 0) goto L131
            uj.Y r1 = r0.p0(r3)
            if (r1 == 0) goto L131
            boolean r4 = r1 instanceof p426uj.Y
            if (r4 == 0) goto L10e
            uj.Y r1 = (p426uj.Y) r1
            java.util.List r1 = r1.getParameters()
            java.lang.String r4 = "getParameters(...)"
            kotlin.jvm.internal.l.f(r1, r4)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.lang.String r4 = "$receiver"
            kotlin.jvm.internal.l.g(r3, r4)
            boolean r4 = r3 instanceof p426uj.AbstractC6333z
            if (r4 == 0) goto Leb
            uj.z r3 = (p426uj.AbstractC6333z) r3
            java.util.List r3 = r3.y()
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.Iterator r4 = r1.iterator()
            java.util.Iterator r5 = r3.iterator()
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r1 = p042bi.p.A(r1, r7)
            int r3 = p042bi.p.A(r3, r7)
            int r1 = java.lang.Math.min(r1, r3)
            r6.<init>(r1)
        La7:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Le9
            boolean r1 = r5.hasNext()
            if (r1 == 0) goto Le9
            java.lang.Object r1 = r4.next()
            java.lang.Object r3 = r5.next()
            xj.j r3 = (p484xj.j) r3
            xj.l r1 = (p484xj.l) r1
            uj.o0 r3 = vj.b.a.o(r0, r3)
            Ni.x r7 = r12.f24303b
            if (r3 != 0) goto Lcd
            Vi.d$a r3 = new Vi.d$a
            r3.<init>(r2, r7, r1)
            goto Le5
        Lcd:
            Vi.d$a r8 = new Vi.d$a
            r11.getClass()
            r9 = r11
            Vi.a0 r9 = (Vi.a0) r9
            Ni.c r9 = r9.e()
            Fi.g r10 = r3.getAnnotations()
            Ni.x r7 = r9.b(r7, r10)
            r8.<init>(r3, r7, r1)
            r3 = r8
        Le5:
            r6.add(r3)
            goto La7
        Le9:
            r2 = r6
            goto L131
        Leb:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "ClassicTypeSystemContext couldn't handle: "
            r11.<init>(r12)
            r11.append(r3)
            java.lang.String r12 = ", "
            r11.append(r12)
            java.lang.Class r12 = r3.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r11 = J3.C1330c.c(r0, r12, r11)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L10e:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "ClassicTypeSystemContext couldn't handle: "
            r11.<init>(r12)
            r11.append(r1)
            java.lang.String r12 = ", "
            r11.append(r12)
            java.lang.Class r12 = r1.getClass()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.String r11 = J3.C1330c.c(r0, r12, r11)
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L131:
            return r2
    }
}
