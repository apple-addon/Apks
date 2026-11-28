package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\u000e\u0010\u0005\u001a\u00020\u00048\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/ICloudMemberEnterPasswordFragment;", "Lb9/Z;", "<init>", "()V", "", "password", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ICloudMemberEnterPasswordFragment extends p033b9.Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43428e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p506z0.C0 f43429d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.q<S.A, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f43430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0<java.lang.String> f43431b;

        public a(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1, p506z0.InterfaceC7000t0<java.lang.String> r2) {
                r0 = this;
                r0.<init>()
                r0.f43430a = r1
                r0.f43431b = r2
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(S.A r31, p506z0.InterfaceC6988n r32, java.lang.Integer r33) {
                r30 = this;
                r0 = r30
                r1 = r31
                S.A r1 = (S.A) r1
                r2 = r32
                z0.n r2 = (p506z0.InterfaceC6988n) r2
                r3 = r33
                java.lang.Number r3 = (java.lang.Number) r3
                int r3 = r3.intValue()
                java.lang.String r4 = "$this$FlowScaffold"
                kotlin.jvm.internal.l.g(r1, r4)
                r1 = r3 & 17
                r3 = 16
                if (r1 != r3) goto L29
                boolean r1 = r2.j()
                if (r1 != 0) goto L24
                goto L29
            L24:
                r2.I()
                goto L10c
            L29:
                int r1 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1 = r0.f43430a
                boolean r3 = r1.y1()
                java.lang.String r4 = ""
                if (r3 == 0) goto L51
                r3 = 2124072825(0x7e9ac779, float:1.0286842E38)
                r2.P(r3)
                java.lang.String r3 = r1.x1()
                if (r3 != 0) goto L42
                r3 = r4
            L42:
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r5 = 2132017533(0x7f14017d, float:1.9673347E38)
                java.lang.String r3 = O1.q.r(r5, r3, r2)
                r2.J()
                goto L7a
            L51:
                r3 = 2124200731(0x7e9cbb1b, float:1.0416554E38)
                r2.P(r3)
                android.os.Bundle r3 = r1.getArguments()
                if (r3 == 0) goto L65
                java.lang.String r5 = "key_intent_contact_display_name"
                java.lang.String r3 = r3.getString(r5)
                if (r3 != 0) goto L69
            L65:
                java.lang.String r3 = r1.x1()
            L69:
                if (r3 != 0) goto L6c
                r3 = r4
            L6c:
                java.lang.Object[] r3 = new java.lang.Object[]{r3}
                r5 = 2132018343(0x7f1404a7, float:1.967499E38)
                java.lang.String r3 = O1.q.r(r5, r3, r2)
                r2.J()
            L7a:
                r5 = 0
                r6 = 0
                p011a9.u.a(r5, r6, r3, r2)
                O0.i$a r3 = O0.i.a.f14365a
                r5 = 2131165414(0x7f0700e6, float:1.7945044E38)
                float r5 = E1.M.f(r2, r5)
                r7 = 2131166477(0x7f07050d, float:1.79472E38)
                float r7 = E1.M.f(r2, r7)
                O0.i r3 = S.O0.g(r3, r5, r7)
                java.lang.String r5 = r1.x1()
                if (r5 != 0) goto L9a
                goto L9b
            L9a:
                r4 = r5
            L9b:
                z0.E1 r5 = Rb.n.f17010e
                java.lang.Object r5 = r2.y(r5)
                bc.g r5 = (p036bc.g) r5
                g8.a r5 = r5.f35710n
                z1.X r22 = r5.d(r2)
                z0.E1 r5 = Rb.n.f17009d
                java.lang.Object r5 = r2.y(r5)
                bc.a r5 = (p036bc.a) r5
                long r7 = r5.f35667z
                r25 = 0
                r26 = 131064(0x1fff8, float:1.8366E-40)
                r5 = r6
                r8 = r7
                r6 = 0
                r23 = r2
                r2 = r4
                r28 = r8
                r9 = r5
                r4 = r28
                r8 = 0
                r10 = r9
                r9 = 0
                r11 = r10
                r10 = 0
                r13 = r11
                r11 = 0
                r14 = r13
                r13 = 0
                r15 = r14
                r14 = 0
                r17 = r15
                r15 = 0
                r18 = r17
                r17 = 0
                r19 = r18
                r18 = 0
                r20 = r19
                r19 = 0
                r21 = r20
                r20 = 0
                r24 = r21
                r21 = 0
                r27 = r24
                r24 = 0
                p446w0.S5.b(r2, r3, r4, r6, r8, r9, r10, r11, r13, r14, r15, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
                r2 = r23
                boolean r3 = r1.y1()
                if (r3 != 0) goto L10c
                com.apple.android.music.icloud2.fragment.l r3 = new com.apple.android.music.icloud2.fragment.l
                z0.t0<java.lang.String> r0 = r0.f43431b
                r3.<init>(r1, r0)
                r0 = -694344634(0xffffffffd69d2446, float:-8.638956E13)
                r1 = 1
                H0.h r0 = H0.i.c(r0, r1, r3, r2)
                r3 = 48
                r5 = 0
                p011a9.s.a(r5, r0, r2, r3, r1)
            L10c:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$validatePassword$1", f = "ICloudMemberEnterPasswordFragment.kt", l = {135}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f43432a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f43433b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43434c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ java.lang.String f43435d;

        /* JADX INFO: compiled from: MusicApp */
        public static final class a<T> implements Qj.InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment f43436a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ java.lang.String f43437b;

            public a(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1, java.lang.String r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f43436a = r1
                    r0.f43437b = r2
                    return
            }

            @Override // Qj.InterfaceC1833h
            public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
                    r7 = this;
                    r9 = 1
                    com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r8 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse) r8
                    int r0 = com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.f43428e
                    com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r0 = r7.f43436a
                    r1 = 0
                    r0.z1(r1)
                    if (r8 == 0) goto L40
                    boolean r8 = r8.isAuthenticated()
                    if (r8 != r9) goto L40
                    O4.w r1 = E1.M.g(r0)
                    android.os.Bundle r3 = new android.os.Bundle
                    android.os.Bundle r8 = r0.getArguments()
                    if (r8 != 0) goto L24
                    android.os.Bundle r8 = new android.os.Bundle
                    r8.<init>()
                L24:
                    r3.<init>(r8)
                    java.lang.String r8 = "key_is_icloud_enter_password_confirm_activity"
                    r3.putBoolean(r8, r9)
                    java.lang.String r8 = "key_intent_inline_contact_pwd"
                    java.lang.String r7 = r7.f43437b
                    r3.putString(r8, r7)
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    r2 = 2131362767(0x7f0a03cf, float:1.8345324E38)
                    r6 = 12
                    r4 = 0
                    r5 = 0
                    M9.p.p(r1, r2, r3, r4, r5, r6)
                    goto L50
                L40:
                    r7 = 2132018359(0x7f1404b7, float:1.9675022E38)
                    java.lang.String r7 = r0.getString(r7)
                    Ba.k0 r8 = new Ba.k0
                    r8.<init>(r9)
                    r9 = 0
                    r0.w1(r9, r7, r8)
                L50:
                    kotlin.Unit r7 = kotlin.Unit.f62964a
                    return r7
            }
        }

        public b(com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r1, java.lang.String r2, java.lang.String r3, kotlin.coroutines.Continuation<? super com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.b> r4) {
                r0 = this;
                r0.f43433b = r1
                r0.f43434c = r2
                r0.f43435d = r3
                r1 = 2
                r0.<init>(r1, r4)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b r3 = new com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b
                java.lang.String r0 = r2.f43434c
                java.lang.String r1 = r2.f43435d
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r2 = r2.f43433b
                r3.<init>(r2, r0, r1, r4)
                return r3
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b r0 = (com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                r5 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r5.f43432a
                r2 = 1
                if (r1 == 0) goto L15
                if (r1 != r2) goto Ld
                p020ai.r.b(r6)
                goto L34
            Ld:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L15:
                p020ai.r.b(r6)
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment r6 = r5.f43433b
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r6.t1()
                java.lang.String r3 = r5.f43434c
                java.lang.String r4 = r5.f43435d
                Qj.g r1 = r1.validateAppleId(r3, r4)
                com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b$a r3 = new com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b$a
                r3.<init>(r6, r4)
                r5.f43432a = r2
                java.lang.Object r5 = r1.collect(r3, r5)
                if (r5 != r0) goto L34
                return r0
            L34:
                kotlin.Unit r5 = kotlin.Unit.f62964a
                return r5
        }
    }

    public ICloudMemberEnterPasswordFragment() {
            r1 = this;
            r1.<init>()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            z0.C0 r0 = C4.f.h(r0)
            r1.f43429d = r0
            return
    }

    public final void A1(java.lang.String r5) {
            r4 = this;
            z0.C0 r0 = r4.f43429d
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lf
            goto L37
        Lf:
            java.lang.String r0 = r4.x1()
            if (r0 == 0) goto L37
            int r1 = r5.length()
            if (r1 != 0) goto L1c
            goto L37
        L1c:
            r1 = 1
            r4.z1(r1)
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            java.lang.String r2 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            androidx.lifecycle.x r1 = E.a.g(r1)
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b r2 = new com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$b
            r3 = 0
            r2.<init>(r4, r0, r5, r3)
            r4 = 3
            Nj.C1699g.c(r1, r3, r3, r2, r4)
        L37:
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void e1() {
            r0 = this;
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
            Ck.i0 r0 = new Ck.i0
            r1 = 3
            r0.<init>(r2, r1)
            L0.a.f(r3, r4, r0)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r13, int r14) {
            r12 = this;
            r0 = -2043128528(0xffffffff86385530, float:-3.466914E-35)
            r13.P(r0)
            r0 = 0
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r2 = 1342369125(0x5002ed65, float:8.786384E9)
            r13.P(r2)
            java.lang.Object r2 = r13.A()
            z0.n$a$a r3 = p506z0.InterfaceC6988n.a.f86081a
            if (r2 != r3) goto L20
            Rb.i r2 = new Rb.i
            r4 = 3
            r2.<init>(r4)
            r13.t(r2)
        L20:
            oi.a r2 = (p308oi.a) r2
            r13.J()
            r4 = 48
            java.lang.Object r1 = L0.d.d(r1, r2, r13, r4)
            z0.t0 r1 = (p506z0.InterfaceC7000t0) r1
            r2 = 2132017528(0x7f140178, float:1.9673337E38)
            java.lang.String r4 = O1.q.s(r13, r2)
            z0.C0 r2 = r12.f43429d
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r6 = r2.booleanValue()
            boolean r2 = r12.y1()
            if (r2 == 0) goto L4a
            r2 = 2132018036(0x7f140374, float:1.9674367E38)
            goto L4d
        L4a:
            r2 = 2132019079(0x7f140787, float:1.9676483E38)
        L4d:
            java.lang.String r2 = O1.q.s(r13, r2)
            r5 = 1342378963(0x500313d3, float:8.796458E9)
            r13.P(r5)
            r5 = r14 & 14
            r5 = r5 ^ 6
            r7 = 1
            r8 = 4
            if (r5 <= r8) goto L65
            boolean r5 = r13.O(r12)
            if (r5 != 0) goto L69
        L65:
            r14 = r14 & 6
            if (r14 != r8) goto L6a
        L69:
            r0 = r7
        L6a:
            boolean r14 = r13.O(r1)
            r14 = r14 | r0
            java.lang.Object r0 = r13.A()
            if (r14 != 0) goto L77
            if (r0 != r3) goto L80
        L77:
            Sa.c0 r0 = new Sa.c0
            r14 = 1
            r0.<init>(r12, r14, r1)
            r13.t(r0)
        L80:
            oi.a r0 = (p308oi.a) r0
            r13.J()
            r14 = r7
            a9.i r7 = new a9.i
            r7.<init>(r2, r14, r0)
            com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$a r0 = new com.apple.android.music.icloud2.fragment.ICloudMemberEnterPasswordFragment$a
            r0.<init>(r12, r1)
            r12 = 1607962954(0x5fd7914a, float:3.1066556E19)
            H0.h r8 = H0.i.c(r12, r14, r0, r13)
            r11 = 18
            r5 = 0
            r10 = 196608(0x30000, float:2.75506E-40)
            r9 = r13
            p011a9.m.a(r4, r5, r6, r7, r8, r9, r10, r11)
            r9.J()
            return
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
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
            r0 = 0
            r1.z1(r0)
            r2.toString()
            return
    }

    public final java.lang.String x1() {
            r1 = this;
            android.os.Bundle r1 = r1.getArguments()
            if (r1 == 0) goto Ld
            java.lang.String r0 = "key_intent_invitee_emailid"
            java.lang.String r1 = r1.getString(r0)
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public final boolean y1() {
            r2 = this;
            android.os.Bundle r2 = r2.getArguments()
            r0 = 0
            if (r2 == 0) goto L11
            java.lang.String r1 = "key_is_icloud_enter_password_confirm_activity"
            boolean r2 = r2.getBoolean(r1)
            r1 = 1
            if (r2 != r1) goto L11
            return r1
        L11:
            return r0
    }

    public final void z1(boolean r1) {
            r0 = this;
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r1)
            z0.C0 r0 = r0.f43429d
            r0.setValue(r1)
            return
    }
}
