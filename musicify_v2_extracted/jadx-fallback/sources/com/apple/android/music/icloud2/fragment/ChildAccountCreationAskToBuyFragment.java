package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ChildAccountCreationAskToBuyFragment;", "Lb9/b;", "<init>", "()V", "", "askToBuy", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ChildAccountCreationAskToBuyFragment extends p033b9.AbstractC3088b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43313f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43314e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f43315a;

        public a(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43315a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r4, java.lang.Integer r5) {
                r3 = this;
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                r5 = r5 & 3
                r0 = 2
                if (r5 != r0) goto L19
                boolean r5 = r4.j()
                if (r5 != 0) goto L14
                goto L19
            L14:
                r4.I()
                goto La1
            L19:
                int r5 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r3 = r3.f43315a
                android.os.Bundle r5 = r3.getArguments()
                r0 = 0
                if (r5 == 0) goto L2e
                java.lang.String r1 = "intent_key_family_invitee_under18"
                boolean r5 = r5.containsKey(r1)
                r1 = 1
                if (r5 != r1) goto L2e
                goto L2f
            L2e:
                r1 = r0
            L2f:
                r5 = 0
                java.lang.String r2 = ""
                if (r1 == 0) goto L47
                android.os.Bundle r3 = r3.getArguments()
                if (r3 == 0) goto L41
                java.lang.String r1 = "intent_key_family_invitee_username"
                java.lang.String r3 = r3.getString(r1)
                goto L42
            L41:
                r3 = r5
            L42:
                if (r3 != 0) goto L45
                goto L93
            L45:
                r2 = r3
                goto L93
            L47:
                com.apple.android.music.storeapi.model.responses.icloud.ChildAccount r3 = r3.y1()
                if (r3 != 0) goto L4e
                goto L93
            L4e:
                lb.b r1 = D1.v.e()
                com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r1 = r1.a()
                boolean r1 = r1.shouldSwapNameOrder()
                if (r1 == 0) goto L6c
                java.lang.String r1 = r3.lastName
                if (r1 != 0) goto L61
                r1 = r2
            L61:
                java.lang.String r3 = r3.firstName
                if (r3 != 0) goto L66
                goto L67
            L66:
                r2 = r3
            L67:
                java.lang.String r2 = r1.concat(r2)
                goto L93
            L6c:
                java.lang.String r1 = r3.firstName
                if (r1 != 0) goto L71
                r1 = r2
            L71:
                java.lang.String r3 = r3.lastName
                if (r3 != 0) goto L76
                goto L77
            L76:
                r2 = r3
            L77:
                java.lang.StringBuilder r3 = new java.lang.StringBuilder
                r3.<init>()
                r3.append(r1)
                java.lang.String r1 = " "
                r3.append(r1)
                r3.append(r2)
                java.lang.String r3 = r3.toString()
                java.lang.CharSequence r3 = Gj.A.k0(r3)
                java.lang.String r2 = r3.toString()
            L93:
                java.lang.Object[] r3 = new java.lang.Object[]{r2}
                r1 = 2132017529(0x7f140179, float:1.9673339E38)
                java.lang.String r3 = O1.q.r(r1, r3, r4)
                p011a9.u.a(r0, r5, r3, r4)
            La1:
                kotlin.Unit r3 = kotlin.Unit.f62964a
                return r3
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment f43316a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.Boolean> f43317b;

        public b(com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r1, p506z0.InterfaceC7000t0<java.lang.Boolean> r2) {
                r0 = this;
                r0.<init>()
                r0.f43316a = r1
                r0.f43317b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r8, java.lang.Integer r9) {
                r7 = this;
                r4 = r8
                z0.n r4 = (p506z0.InterfaceC6988n) r4
                java.lang.Number r9 = (java.lang.Number) r9
                int r8 = r9.intValue()
                r8 = r8 & 3
                r9 = 2
                if (r8 != r9) goto L19
                boolean r8 = r4.j()
                if (r8 != 0) goto L15
                goto L19
            L15:
                r4.I()
                goto L62
            L19:
                r8 = 2132019079(0x7f140787, float:1.9676483E38)
                java.lang.String r0 = O1.q.s(r4, r8)
                int r8 = com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment.f43313f
                com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment r8 = r7.f43316a
                z0.C0 r9 = r8.f43314e
                java.lang.Object r9 = r9.getValue()
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                r1 = r9 ^ 1
                r9 = -253753991(0xfffffffff0e00579, float:-5.5465007E29)
                r4.P(r9)
                boolean r9 = r4.O(r8)
                z0.t0<java.lang.Boolean> r7 = r7.f43317b
                boolean r2 = r4.O(r7)
                r9 = r9 | r2
                java.lang.Object r2 = r4.A()
                if (r9 != 0) goto L4d
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r2 != r9) goto L56
            L4d:
                b9.d r2 = new b9.d
                r9 = 0
                r2.<init>(r8, r9, r7)
                r4.t(r2)
            L56:
                r3 = r2
                oi.a r3 = (p308oi.a) r3
                r4.J()
                r2 = 0
                r5 = 0
                r6 = 4
                p011a9.o.a(r0, r1, r2, r3, r4, r5, r6)
            L62:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    public ChildAccountCreationAskToBuyFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43314e = r0
            return
    }

    @Override // p033b9.AbstractC3088b, com.apple.android.music.common.fragment.C3464a
    public final void e1() {
            r0 = this;
            r0.x1()
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r25, int r26) {
            r24 = this;
            r0 = r24
            r10 = r25
            r1 = -1737127132(0xffffffff98758b24, float:-3.1735756E-24)
            r10.P(r1)
            r13 = 0
            java.lang.Object[] r1 = new java.lang.Object[r13]
            r2 = 1429195734(0x552fcbd6, float:1.2080625E13)
            r10.P(r2)
            java.lang.Object r2 = r10.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L24
            Sa.B r2 = new Sa.B
            r4 = 1
            r2.<init>(r4)
            r10.t(r2)
        L24:
            oi.a r2 = (p308oi.a) r2
            r10.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r10, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            r4 = 1429201769(0x552fe369, float:1.2086953E13)
            r10.P(r4)
            boolean r2 = r10.c(r2)
            java.lang.Object r4 = r10.A()
            r14 = 0
            r15 = 1
            if (r2 != 0) goto L4f
            if (r4 != r3) goto Ld0
        L4f:
            java.lang.Object r2 = r1.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            D0.g r3 = new D0.g
            r4 = 2
            r3.<init>(r1, r4)
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.Boolean[] r4 = new java.lang.Boolean[]{r4, r5}
            java.util.List r4 = p042bi.o.t(r4)
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L7c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lc2
            java.lang.Object r6 = r4.next()
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            com.apple.android.music.settings2.model.b$b$g r16 = new com.apple.android.music.settings2.model.b$b$g
            if (r6 == 0) goto L94
            r7 = 2132017531(0x7f14017b, float:1.9673343E38)
            goto L97
        L94:
            r7 = 2132017530(0x7f14017a, float:1.967334E38)
        L97:
            java.lang.String r7 = r0.getString(r7)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            if (r6 != r2) goto La5
            r18 = r15
            goto La7
        La5:
            r18 = r13
        La7:
            b9.c r8 = new b9.c
            r9 = 0
            r8.<init>(r9, r3, r6)
            r19 = 0
            r23 = 28
            r20 = 0
            r21 = 0
            r17 = r7
            r22 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r6 = r16
            r5.add(r6)
            goto L7c
        Lc2:
            com.apple.android.music.settings2.model.b$a r2 = new com.apple.android.music.settings2.model.b$a
            r3 = 59
            r2.<init>(r14, r5, r14, r3)
            java.util.List r4 = Bd.c.l(r2)
            r10.t(r4)
        Ld0:
            java.util.List r4 = (java.util.List) r4
            r10.J()
            O0.i$a r2 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r2 = S.C2062f1.d(r2, r3)
            O0.e r3 = O0.c.a.f14339a
            m1.a0 r3 = S.C2076l.d(r3, r13)
            long r5 = r10.m()
            int r5 = java.lang.Long.hashCode(r5)
            z0.J0 r6 = r10.q()
            O0.i r2 = O0.h.c(r2, r10)
            o1.g$a r7 = p291o1.InterfaceC5563g.f66765I
            r7.getClass()
            o1.E$a r7 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r8 = r10.k()
            if (r8 == 0) goto L181
            r10.G()
            boolean r8 = r10.g()
            if (r8 == 0) goto L10d
            r10.H(r7)
            goto L110
        L10d:
            r10.r()
        L110:
            o1.g$a$c r7 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r7, r10)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r6, r3, r10)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            o1.g$a$b r5 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r10, r3, r5)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r10, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r2, r3, r10)
            ai.t r2 = r0.f35463b
            java.lang.Object r2 = r2.getValue()
            ja.E0 r2 = (p202ja.E0) r2
            r3 = 2132020006(0x7f140b26, float:1.9678363E38)
            java.lang.String r5 = O1.q.s(r10, r3)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$a r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$a
            r3.<init>(r0)
            r6 = -1884107773(0xffffffff8fb2cc03, float:-1.7630738E-29)
            H0.h r8 = H0.i.c(r6, r15, r3, r10)
            com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$b r3 = new com.apple.android.music.icloud2.fragment.ChildAccountCreationAskToBuyFragment$b
            r3.<init>(r0, r1)
            r1 = -1438570462(0xffffffffaa412822, float:-1.7155767E-13)
            H0.h r9 = H0.i.c(r1, r15, r3, r10)
            r6 = 0
            r7 = 0
            r3 = 0
            r1 = r4
            r4 = 0
            r11 = 113246208(0x6c00000, float:7.2222373E-35)
            r12 = 108(0x6c, float:1.51E-43)
            Sb.C2253o2.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = -1236952124(0xffffffffb6459bc4, float:-2.9445955E-6)
            r10.P(r1)
            z0.C0 r0 = r0.f43314e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L177
            Sb.E1.a(r14, r10, r13, r15)
        L177:
            r10.J()
            r10.u()
            r10.J()
            return
        L181:
            Nj.K.g()
            throw r14
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            r0 = 0
            r1.z1(r0)
            super.u1(r2)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            r2.toString()
            r0 = 0
            r1.z1(r0)
            r2.toString()
            return
    }

    public final void z1(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f43314e
            r0.setValue(r1)
            return
    }
}
