package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment;", "Lb9/d0;", "<init>", "()V", "a", "Lcom/apple/android/music/icloud2/fragment/IcloudMemberInviteOptionsFragment$a;", "selected", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class IcloudMemberInviteOptionsFragment extends p033b9.d0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f43438f = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p506z0.C0 f43439e;

    /* JADX INFO: compiled from: MusicApp */
    public static final enum a extends java.lang.Enum<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a[] $VALUES = null;
        public static final com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a ENTER_PASSWORD = null;
        public static final com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a SEND_EMAIL = null;

        static {
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r0 = new com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a
                java.lang.String r1 = "SEND_EMAIL"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.SEND_EMAIL = r0
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r1 = new com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a
                java.lang.String r2 = "ENTER_PASSWORD"
                r3 = 1
                r1.<init>(r2, r3)
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.ENTER_PASSWORD = r1
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a[] r0 = new com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a[]{r0, r1}
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.$ENTRIES = r0
                return
        }

        public a() {
                r0 = this;
                r0 = 0
                throw r0
        }

        public static p169hi.a<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a> a() {
                hi.a r0 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.$ENTRIES
                return r0
        }

        public static com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a> r0 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r1 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r1
                return r1
        }

        public static com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a[] values() {
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a[] r0 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a[] r0 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment f43440a;

        public b(com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f43440a = r1
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r3, java.lang.Integer r4) {
                r2 = this;
                z0.n r3 = (p506z0.InterfaceC6988n) r3
                java.lang.Number r4 = (java.lang.Number) r4
                int r4 = r4.intValue()
                r4 = r4 & 3
                r0 = 2
                if (r4 != r0) goto L18
                boolean r4 = r3.j()
                if (r4 != 0) goto L14
                goto L18
            L14:
                r3.I()
                goto L4d
            L18:
                int r4 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.f43438f
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r2 = r2.f43440a
                android.os.Bundle r4 = r2.getArguments()
                r0 = 0
                if (r4 == 0) goto L2b
                java.lang.String r1 = "key_intent_contact_display_name"
                java.lang.String r4 = r4.getString(r1)
                if (r4 != 0) goto L3a
            L2b:
                android.os.Bundle r2 = r2.getArguments()
                if (r2 == 0) goto L39
                java.lang.String r4 = "key_intent_invitee_emailid"
                java.lang.String r2 = r2.getString(r4)
                r4 = r2
                goto L3a
            L39:
                r4 = r0
            L3a:
                if (r4 != 0) goto L3e
                java.lang.String r4 = ""
            L3e:
                java.lang.Object[] r2 = new java.lang.Object[]{r4}
                r4 = 2132018518(0x7f140556, float:1.9675345E38)
                java.lang.String r2 = O1.q.r(r4, r2, r3)
                r4 = 0
                p011a9.u.a(r4, r0, r2, r3)
            L4d:
                kotlin.Unit r2 = kotlin.Unit.f62964a
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment f43441a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a> f43442b;

        public c(com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r1, p506z0.InterfaceC7000t0<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a> r2) {
                r0 = this;
                r0.<init>()
                r0.f43441a = r1
                r0.f43442b = r2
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
                goto L53
            L19:
                r8 = 2132019079(0x7f140787, float:1.9676483E38)
                java.lang.String r0 = O1.q.s(r4, r8)
                r8 = -1838422365(0xffffffff926be6a3, float:-7.4437207E-28)
                r4.P(r8)
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment r8 = r7.f43441a
                boolean r9 = r4.O(r8)
                z0.t0<com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a> r7 = r7.f43442b
                boolean r1 = r4.O(r7)
                r9 = r9 | r1
                java.lang.Object r1 = r4.A()
                if (r9 != 0) goto L3d
                z0.n$a$a r9 = p506z0.InterfaceC6988n.a.f86081a
                if (r1 != r9) goto L46
            L3d:
                K.k0 r1 = new K.k0
                r9 = 1
                r1.<init>(r8, r9, r7)
                r4.t(r1)
            L46:
                r3 = r1
                oi.a r3 = (p308oi.a) r3
                r4.J()
                r5 = 0
                r6 = 6
                r1 = 0
                r2 = 0
                p011a9.o.a(r0, r1, r2, r3, r4, r5, r6)
            L53:
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43443a = null;

        static {
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a[] r0 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r1 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.SEND_EMAIL     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r1 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.ENTER_PASSWORD     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.d.f43443a = r0
                return
        }
    }

    public IcloudMemberInviteOptionsFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43439e = r0
            return
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r3, android.os.Bundle r4) {
            r2 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onViewCreated(r3, r4)
            androidx.fragment.app.t r3 = r2.requireActivity()
            e.y r3 = r3.m0()
            androidx.lifecycle.C r4 = r2.getViewLifecycleOwner()
            Fj.n r0 = new Fj.n
            r1 = 2
            r0.<init>(r2, r1)
            L0.a.f(r3, r4, r0)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r25, int r26) {
            r24 = this;
            r0 = r24
            r10 = r25
            r1 = -1908583316(0xffffffff8e3d546c, float:-2.3336696E-30)
            r10.P(r1)
            r13 = 0
            java.lang.Object[] r1 = new java.lang.Object[r13]
            r2 = -55026244(0xfffffffffcb85dbc, float:-7.65827E36)
            r10.P(r2)
            java.lang.Object r2 = r10.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L24
            Ck.v0 r2 = new Ck.v0
            r4 = 6
            r2.<init>(r4)
            r10.t(r2)
        L24:
            oi.a r2 = (p308oi.a) r2
            r10.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r10, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r2 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r2
            r4 = -55019622(0xfffffffffcb8779a, float:-7.6624674E36)
            r10.P(r4)
            boolean r2 = r10.O(r2)
            java.lang.Object r4 = r10.A()
            r14 = 0
            r15 = 1
            if (r2 != 0) goto L4b
            if (r4 != r3) goto Lcb
        L4b:
            java.lang.Object r2 = r1.getValue()
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r2 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r2
            Vb.B r3 = new Vb.B
            r4 = 2
            r3.<init>(r1, r4)
            hi.a r4 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a.a()
            java.util.ArrayList r5 = new java.util.ArrayList
            r6 = 10
            int r6 = p042bi.p.A(r4, r6)
            r5.<init>(r6)
            java.util.Iterator r4 = r4.iterator()
        L6a:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Lbd
            java.lang.Object r6 = r4.next()
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$a r6 = (com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.a) r6
            com.apple.android.music.settings2.model.b$b$g r16 = new com.apple.android.music.settings2.model.b$b$g
            int[] r7 = com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment.d.f43443a
            int r8 = r6.ordinal()
            r7 = r7[r8]
            if (r7 == r15) goto L8f
            r8 = 2
            if (r7 != r8) goto L89
            r7 = 2132017797(0x7f140285, float:1.9673883E38)
            goto L92
        L89:
            ai.n r0 = new ai.n
            r0.<init>()
            throw r0
        L8f:
            r7 = 2132017800(0x7f140288, float:1.9673889E38)
        L92:
            java.lang.String r7 = r0.getString(r7)
            java.lang.String r8 = "getString(...)"
            kotlin.jvm.internal.l.f(r7, r8)
            if (r6 != r2) goto La0
            r18 = r15
            goto La2
        La0:
            r18 = r13
        La2:
            androidx.work.impl.utils.b r8 = new androidx.work.impl.utils.b
            r9 = 2
            r8.<init>(r3, r9, r6)
            r19 = 0
            r23 = 28
            r20 = 0
            r21 = 0
            r17 = r7
            r22 = r8
            r16.<init>(r17, r18, r19, r20, r21, r22, r23)
            r6 = r16
            r5.add(r6)
            goto L6a
        Lbd:
            com.apple.android.music.settings2.model.b$a r2 = new com.apple.android.music.settings2.model.b$a
            r3 = 59
            r2.<init>(r14, r5, r14, r3)
            java.util.List r4 = Bd.c.l(r2)
            r10.t(r4)
        Lcb:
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
            if (r8 == 0) goto L17c
            r10.G()
            boolean r8 = r10.g()
            if (r8 == 0) goto L108
            r10.H(r7)
            goto L10b
        L108:
            r10.r()
        L10b:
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
            r3 = 2132017528(0x7f140178, float:1.9673337E38)
            java.lang.String r5 = O1.q.s(r10, r3)
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$b r3 = new com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$b
            r3.<init>(r0)
            r6 = -1992791925(0xffffffff8938688b, float:-2.219735E-33)
            H0.h r8 = H0.i.c(r6, r15, r3, r10)
            com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$c r3 = new com.apple.android.music.icloud2.fragment.IcloudMemberInviteOptionsFragment$c
            r3.<init>(r0, r1)
            r1 = 1414137834(0x544a07ea, float:3.4708647E12)
            H0.h r9 = H0.i.c(r1, r15, r3, r10)
            r6 = 0
            r7 = 0
            r3 = 0
            r1 = r4
            r4 = 0
            r11 = 113246208(0x6c00000, float:7.2222373E-35)
            r12 = 108(0x6c, float:1.51E-43)
            Sb.C2253o2.a(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            r1 = -1315285705(0xffffffffb19a5537, float:-4.4916777E-9)
            r10.P(r1)
            z0.C0 r0 = r0.f43439e
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L172
            Sb.E1.a(r14, r10, r13, r15)
        L172:
            r10.J()
            r10.u()
            r10.J()
            return
        L17c:
            Nj.K.g()
            throw r14
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r3) {
            r2 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r2.f43439e
            r1.setValue(r0)
            super.u1(r3)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r1 = r1.f43439e
            r1.setValue(r0)
            r2.toString()
            return
    }
}
