package Hi;

/* JADX INFO: renamed from: Hi.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1208g implements p308oi.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6496a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f6497b;

    public /* synthetic */ C1208g(java.lang.Object r1, int r2) {
            r0 = this;
            r0.f6496a = r2
            r0.f6497b = r1
            r0.<init>()
            return
    }

    @Override // p308oi.a
    public final java.lang.Object invoke() {
            r25 = this;
            r0 = r25
            java.lang.Object r1 = r0.f6497b
            int r0 = r0.f6496a
            switch(r0) {
                case 0: goto L1f;
                default: goto L9;
            }
        L9:
            yi.y r1 = (p503yi.C6951y) r1
            Ei.e r0 = r1.B()
            nj.l r0 = r0.j0()
            java.lang.String r2 = "getStaticScope(...)"
            kotlin.jvm.internal.l.f(r0, r2)
            yi.E$c r2 = yi.E.c.INHERITED
            java.util.Collection r0 = r1.r(r0, r2)
            return r0
        L1f:
            r3 = r1
            Hi.j r3 = (Hi.AbstractC1211j) r3
            r3.getClass()
            r0 = r3
            sj.w r0 = (p388sj.w) r0
            Ei.e r1 = r0.r()
            bi.x r9 = p042bi.x.f36258a
            if (r1 != 0) goto L32
            goto L191
        L32:
            java.util.Collection r1 = r1.f()
            java.lang.String r2 = "getConstructors(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>()
            java.util.Iterator r11 = r1.iterator()
        L46:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto L190
            java.lang.Object r1 = r11.next()
            r12 = r1
            Ei.d r12 = (Ei.InterfaceC1071d) r12
            Hi.b0$a r1 = Hi.b0.f6474k0
            kotlin.jvm.internal.l.d(r12)
            r1.getClass()
            tj.c r2 = r3.f6505e
            java.lang.String r1 = "storageManager"
            kotlin.jvm.internal.l.g(r2, r1)
            Ei.e r1 = r0.r()
            if (r1 != 0) goto L6a
            r14 = 0
            goto L73
        L6a:
            uj.H r1 = r0.H()
            uj.k0 r1 = p426uj.k0.d(r1)
            r14 = r1
        L73:
            if (r14 != 0) goto L7a
        L75:
            r24 = r0
            r13 = 0
            goto L17f
        L7a:
            Ei.d r4 = r12.b(r14)
            if (r4 != 0) goto L81
            goto L75
        L81:
            Hi.b0 r15 = new Hi.b0
            Fi.g r6 = r12.getAnnotations()
            Ei.b$a r7 = r12.getKind()
            java.lang.String r1 = "getKind(...)"
            kotlin.jvm.internal.l.f(r7, r1)
            Ei.b0 r8 = r3.h()
            java.lang.String r1 = "getSource(...)"
            kotlin.jvm.internal.l.f(r8, r1)
            r5 = 0
            r1 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            java.util.List r15 = r12.g()
            if (r15 == 0) goto L188
            r18 = 0
            r19 = 0
            r17 = 0
            r16 = r14
            r14 = r1
            java.util.ArrayList r20 = Hi.D.P0(r14, r15, r16, r17, r18, r19)
            r15 = r14
            r1 = r16
            if (r20 != 0) goto Lb7
            goto L75
        Lb7:
            uj.z r2 = r4.getReturnType()
            uj.o0 r2 = r2.K0()
            uj.H r2 = L0.a.r(r2)
            uj.H r4 = r0.m()
            uj.H r21 = p426uj.L.c(r2, r4)
            Ei.X r2 = r12.L()
            Fi.g$a$a r4 = Fi.g.a.f4448a
            if (r2 == 0) goto Le4
            uj.z r2 = r2.getType()
            uj.p0 r5 = p426uj.p0.INVARIANT
            uj.z r2 = r1.h(r2, r5)
            Hi.W r2 = p151gj.g.h(r15, r2, r4)
            r16 = r2
            goto Le6
        Le4:
            r16 = 0
        Le6:
            Ei.e r2 = r0.r()
            if (r2 == 0) goto L16c
            java.util.List r5 = r12.w0()
            java.lang.String r6 = "getContextReceiverParameters(...)"
            kotlin.jvm.internal.l.f(r5, r6)
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.ArrayList r6 = new java.util.ArrayList
            r7 = 10
            int r7 = p042bi.p.A(r5, r7)
            r6.<init>(r7)
            java.util.Iterator r5 = r5.iterator()
            r7 = 0
        L107:
            boolean r8 = r5.hasNext()
            if (r8 == 0) goto L167
            java.lang.Object r8 = r5.next()
            int r12 = r7 + 1
            if (r7 < 0) goto L161
            Ei.X r8 = (Ei.X) r8
            uj.z r14 = r8.getType()
            r25 = 0
            uj.p0 r13 = p426uj.p0.INVARIANT
            uj.z r13 = r1.h(r14, r13)
            oj.f r8 = r8.getValue()
            java.lang.String r14 = "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver"
            kotlin.jvm.internal.l.e(r8, r14)
            oj.e r8 = (p309oj.e) r8
            dj.f r8 = r8.a()
            Hi.W r14 = new Hi.W
            r24 = r0
            oj.a r0 = new oj.a
            r0.<init>(r2, r13, r8)
            Gj.n r8 = p087dj.g.f56907a
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r13 = p087dj.g.f56908b
            r8.append(r13)
            r13 = 95
            r8.append(r13)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            dj.f r7 = p087dj.f.o(r7)
            r14.<init>(r2, r0, r4, r7)
            r6.add(r14)
            r7 = r12
            r0 = r24
            goto L107
        L161:
            r25 = 0
            p042bi.o.z()
            throw r25
        L167:
            r18 = r6
        L169:
            r24 = r0
            goto L16f
        L16c:
            r18 = r9
            goto L169
        L16f:
            java.util.List r19 = r3.n()
            Ei.B r22 = Ei.B.FINAL
            r17 = 0
            Ei.p r0 = r3.f6506f
            r23 = r0
            r15.Q0(r16, r17, r18, r19, r20, r21, r22, r23)
            r13 = r15
        L17f:
            if (r13 == 0) goto L184
            r10.add(r13)
        L184:
            r0 = r24
            goto L46
        L188:
            r25 = 0
            r0 = 28
            Hi.D.I0(r0)
            throw r25
        L190:
            r9 = r10
        L191:
            return r9
    }
}
