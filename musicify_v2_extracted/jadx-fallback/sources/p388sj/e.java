package p388sj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f75714a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f75715b;

    public /* synthetic */ e(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f75714a = r2
            r0.f75715b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r14 = this;
            int r0 = r14.f75714a
            switch(r0) {
                case 0: goto L26;
                default: goto L5;
            }
        L5:
            java.lang.Object r14 = r14.f75715b
            yi.a0$c r14 = (yi.a0.c) r14
            yi.a0 r0 = r14.w()
            Ei.U r0 = r0.x()
            Ei.W r0 = r0.e()
            if (r0 != 0) goto L25
            yi.a0 r14 = r14.w()
            Ei.U r14 = r14.x()
            Fi.g$a$a r0 = Fi.g.a.f4448a
            Hi.V r0 = p151gj.g.d(r14, r0)
        L25:
            return r0
        L26:
            java.lang.Object r14 = r14.f75715b
            r2 = r14
            sj.j r2 = (p388sj.j) r2
            boolean r14 = r2.isInline()
            r7 = 0
            if (r14 != 0) goto L3a
            boolean r14 = r2.q()
            if (r14 != 0) goto L3a
            goto L235
        L3a:
            qj.n r14 = r2.f75739x
            aj.c r8 = r14.f74462b
            r9 = 1
            sj.m r0 = new sj.m
            java.lang.String r5 = "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;"
            r6 = 0
            r1 = 1
            java.lang.Class<sj.j> r3 = p388sj.j.class
            java.lang.String r4 = "getValueClassPropertyType"
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "<this>"
            Yi.b r3 = r2.f75733e
            kotlin.jvm.internal.l.g(r3, r1)
            java.lang.String r1 = "nameResolver"
            kotlin.jvm.internal.l.g(r8, r1)
            aj.g r1 = r14.f74464d
            java.util.List<java.lang.Integer> r4 = r3.f27051b0
            int r4 = r4.size()
            java.lang.String r5 = "p0"
            qj.N r14 = r14.f74468h
            if (r4 <= 0) goto L16b
            java.util.List<java.lang.Integer> r0 = r3.f27051b0
            java.lang.String r4 = "getMultiFieldValueClassUnderlyingNameList(...)"
            kotlin.jvm.internal.l.f(r0, r4)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r4 = new java.util.ArrayList
            r6 = 10
            int r10 = p042bi.p.A(r0, r6)
            r4.<init>(r10)
            java.util.Iterator r0 = r0.iterator()
        L7e:
            boolean r10 = r0.hasNext()
            if (r10 == 0) goto L99
            java.lang.Object r10 = r0.next()
            java.lang.Integer r10 = (java.lang.Integer) r10
            kotlin.jvm.internal.l.d(r10)
            int r10 = r10.intValue()
            dj.f r10 = p348qj.F.b(r8, r10)
            r4.add(r10)
            goto L7e
        L99:
            java.util.List<java.lang.Integer> r0 = r3.f27057e0
            int r0 = r0.size()
            java.util.List<Yi.p> r10 = r3.f27055d0
            int r10 = r10.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r10 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r11 = new kotlin.Pair
            r11.<init>(r0, r10)
            int r0 = r4.size()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r10 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)
            kotlin.Pair r13 = new kotlin.Pair
            r13.<init>(r0, r12)
            boolean r0 = r11.equals(r13)
            if (r0 == 0) goto Lfb
            java.util.List<java.lang.Integer> r0 = r3.f27057e0
            java.lang.String r3 = "getMultiFieldValueClassUnderlyingTypeIdList(...)"
            kotlin.jvm.internal.l.f(r0, r3)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.ArrayList r3 = new java.util.ArrayList
            int r8 = p042bi.p.A(r0, r6)
            r3.<init>(r8)
            java.util.Iterator r0 = r0.iterator()
        Le0:
            boolean r8 = r0.hasNext()
            if (r8 == 0) goto L114
            java.lang.Object r8 = r0.next()
            java.lang.Integer r8 = (java.lang.Integer) r8
            kotlin.jvm.internal.l.d(r8)
            int r8 = r8.intValue()
            Yi.p r8 = r1.a(r8)
            r3.add(r8)
            goto Le0
        Lfb:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            int r1 = r4.size()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            kotlin.Pair r10 = new kotlin.Pair
            r10.<init>(r0, r1)
            boolean r0 = r11.equals(r10)
            if (r0 == 0) goto L148
            java.util.List<Yi.p> r3 = r3.f27055d0
        L114:
            kotlin.jvm.internal.l.d(r3)
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            int r1 = p042bi.p.A(r3, r6)
            r0.<init>(r1)
            java.util.Iterator r1 = r3.iterator()
        L126:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L13d
            java.lang.Object r3 = r1.next()
            Yi.p r3 = (Yi.p) r3
            kotlin.jvm.internal.l.g(r3, r5)
            uj.H r3 = r14.d(r3, r9)
            r0.add(r3)
            goto L126
        L13d:
            Ei.E r14 = new Ei.E
            java.util.ArrayList r0 = p042bi.v.U0(r4, r0)
            r14.<init>(r0)
            goto L1ce
        L148:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "class "
            r0.<init>(r1)
            int r1 = r3.f27056e
            dj.f r1 = p348qj.F.b(r8, r1)
            r0.append(r1)
            java.lang.String r1 = " has illegal multi-field value class representation"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L16b:
            int r4 = r3.f27052c
            r5 = 8
            r4 = r4 & r5
            if (r4 != r5) goto L1cd
            int r4 = r3.f27047Y
            dj.f r4 = p348qj.F.b(r8, r4)
            int r5 = r3.f27052c
            r6 = r5 & 16
            r10 = 16
            if (r6 != r10) goto L183
            Yi.p r1 = r3.f27048Z
            goto L190
        L183:
            r6 = 32
            r5 = r5 & r6
            if (r5 != r6) goto L18f
            int r5 = r3.f27049a0
            Yi.p r1 = r1.a(r5)
            goto L190
        L18f:
            r1 = r7
        L190:
            if (r1 == 0) goto L198
            uj.H r14 = r14.d(r1, r9)
            if (r14 != 0) goto L1a0
        L198:
            java.lang.Object r14 = r0.invoke(r4)
            xj.g r14 = (p484xj.g) r14
            if (r14 == 0) goto L1a7
        L1a0:
            Ei.w r0 = new Ei.w
            r0.<init>(r4, r14)
            r14 = r0
            goto L1ce
        L1a7:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "cannot determine underlying type for value class "
            r0.<init>(r1)
            int r1 = r3.f27056e
            dj.f r1 = p348qj.F.b(r8, r1)
            r0.append(r1)
            java.lang.String r1 = " with property "
            r0.append(r1)
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L1cd:
            r14 = r7
        L1ce:
            if (r14 == 0) goto L1d2
            r7 = r14
            goto L235
        L1d2:
            aj.a r14 = r2.f75734f
            r0 = 5
            boolean r14 = r14.a(r9, r0, r9)
            if (r14 != 0) goto L235
            Ei.d r14 = r2.F()
            if (r14 == 0) goto L21d
            java.util.List r14 = r14.g()
            java.lang.String r0 = "getValueParameters(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            java.lang.Object r14 = p042bi.v.b0(r14)
            Ei.n0 r14 = (Ei.n0) r14
            dj.f r14 = r14.getName()
            java.lang.String r0 = "getName(...)"
            kotlin.jvm.internal.l.f(r14, r0)
            uj.H r0 = r2.n0(r14)
            if (r0 == 0) goto L205
            Ei.w r7 = new Ei.w
            r7.<init>(r14, r0)
            goto L235
        L205:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Value class has no underlying property: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L21d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Inline class has no primary constructor: "
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r0 = r0.toString()
            r14.<init>(r0)
            throw r14
        L235:
            return r7
    }
}
