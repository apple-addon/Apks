package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyInfoFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyInfoViewModel$c;", "state", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyInfoFragment extends p033b9.Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43360e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43361d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f43362a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43363b;

        public a(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f43362a = r1
                r0.f43363b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r11, java.lang.Integer r12) {
                r10 = this;
                z0.n r11 = (p506z0.InterfaceC6988n) r11
                java.lang.Number r12 = (java.lang.Number) r12
                int r12 = r12.intValue()
                r12 = r12 & 3
                r0 = 2
                if (r12 != r0) goto L19
                boolean r12 = r11.j()
                if (r12 != 0) goto L14
                goto L19
            L14:
                r11.I()
                goto L106
            L19:
                O0.i$a r12 = O0.i.a.f14365a
                S.e$l r0 = S.C2057e.f18733c
                O0.e$a r1 = O0.c.a.f14350m
                r2 = 0
                S.z r0 = S.C2099x.a(r0, r1, r11, r2)
                long r3 = r11.m()
                int r1 = java.lang.Long.hashCode(r3)
                z0.J0 r3 = r11.q()
                O0.i r12 = O0.h.c(r12, r11)
                o1.g$a r4 = p291o1.InterfaceC5563g.f66765I
                r4.getClass()
                o1.E$a r4 = p291o1.InterfaceC5563g.a.f66767b
                z0.c r5 = r11.k()
                if (r5 == 0) goto L109
                r11.G()
                boolean r5 = r11.g()
                if (r5 == 0) goto L4e
                r11.H(r4)
                goto L51
            L4e:
                r11.r()
            L51:
                o1.g$a$c r4 = p291o1.InterfaceC5563g.a.f66771f
                p506z0.H1.c(r0, r4, r11)
                o1.g$a$e r0 = p291o1.InterfaceC5563g.a.f66770e
                p506z0.H1.c(r3, r0, r11)
                java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
                o1.g$a$b r1 = p291o1.InterfaceC5563g.a.f66772g
                p506z0.H1.a(r11, r0, r1)
                o1.g$a$a r0 = p291o1.InterfaceC5563g.a.f66773h
                p506z0.H1.b(r11, r0)
                o1.g$a$d r0 = p291o1.InterfaceC5563g.a.f66769d
                p506z0.H1.c(r12, r0, r11)
                int r12 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                z0.t0 r12 = r10.f43363b
                java.lang.Object r0 = r12.getValue()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
                c9.e r0 = r0.f43500b
                r1 = 433592857(0x19d81a19, float:2.2344417E-23)
                r11.P(r1)
                z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r5 = r10.f43362a
                if (r0 != 0) goto L87
                goto Lbb
            L87:
                java.lang.Object r10 = r12.getValue()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r10 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r10
                boolean r10 = r10.f43505g
                r12 = 1930581346(0x73125562, float:1.1593736E31)
                r11.P(r12)
                boolean r12 = r11.C(r5)
                java.lang.Object r3 = r11.A()
                if (r12 != 0) goto La1
                if (r3 != r1) goto Lb1
            La1:
                com.apple.android.music.icloud2.fragment.h r3 = new com.apple.android.music.icloud2.fragment.h
                java.lang.String r8 = "showPaymentInformation()V"
                r9 = 0
                r4 = 0
                java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyInfoFragment> r6 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.class
                java.lang.String r7 = "showPaymentInformation"
                r3.<init>(r4, r5, r6, r7, r8, r9)
                r11.t(r3)
            Lb1:
                vi.g r3 = (p445vi.g) r3
                r11.J()
                oi.a r3 = (p308oi.a) r3
                p033b9.L.b(r0, r10, r3, r11, r2)
            Lbb:
                r11.J()
                r10 = 433609074(0x19d85972, float:2.2370003E-23)
                r11.P(r10)
                android.os.Bundle r10 = r5.getArguments()
                if (r10 == 0) goto L100
                java.lang.String r12 = com.apple.android.music.utils.G.f51108e
                boolean r10 = r10.getBoolean(r12, r2)
                r12 = 1
                if (r10 != r12) goto L100
                r10 = 433611155(0x19d86193, float:2.2373286E-23)
                r11.P(r10)
                boolean r10 = r11.C(r5)
                java.lang.Object r12 = r11.A()
                if (r10 != 0) goto Le5
                if (r12 != r1) goto Lf6
            Le5:
                com.apple.android.music.icloud2.fragment.i r3 = new com.apple.android.music.icloud2.fragment.i
                java.lang.String r8 = "finish()V"
                r9 = 0
                r4 = 0
                java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyInfoFragment> r6 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.class
                java.lang.String r7 = "finish"
                r3.<init>(r4, r5, r6, r7, r8, r9)
                r11.t(r3)
                r12 = r3
            Lf6:
                vi.g r12 = (p445vi.g) r12
                r11.J()
                oi.a r12 = (p308oi.a) r12
                p033b9.L.a(r12, r11, r2)
            L100:
                r11.J()
                r11.u()
            L106:
                kotlin.Unit r10 = kotlin.Unit.f62964a
                return r10
            L109:
                Nj.K.g()
                r10 = 0
                throw r10
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.icloud2.model.a.b, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(com.apple.android.music.icloud2.model.a.b r8) {
                r7 = this;
                com.apple.android.music.icloud2.model.a$b r8 = (com.apple.android.music.icloud2.model.a.b) r8
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.Object r7 = r7.receiver
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r7 = (com.apple.android.music.icloud2.fragment.FamilyInfoFragment) r7
                int r0 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r7.z1()
                Qj.x0 r0 = r0.getState()
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
                O4.w r1 = E1.M.g(r7)
                android.os.Bundle r3 = r7.y1(r0)
                float r7 = p033b9.L.f35434a
                java.util.List<com.apple.android.music.icloud2.model.a> r7 = r0.f43499a
                java.lang.Iterable r7 = (java.lang.Iterable) r7
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>()
                java.util.Iterator r7 = r7.iterator()
            L32:
                boolean r2 = r7.hasNext()
                if (r2 == 0) goto L44
                java.lang.Object r2 = r7.next()
                boolean r4 = r2 instanceof com.apple.android.music.icloud2.model.a.b
                if (r4 == 0) goto L32
                r0.add(r2)
                goto L32
            L44:
                boolean r7 = r0.isEmpty()
                if (r7 == 0) goto L4b
                goto L67
            L4b:
                java.util.Iterator r7 = r0.iterator()
            L4f:
                boolean r0 = r7.hasNext()
                if (r0 == 0) goto L67
                java.lang.Object r0 = r7.next()
                com.apple.android.music.icloud2.model.a$b r0 = (com.apple.android.music.icloud2.model.a.b) r0
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r0 = r0.f43583f
                com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = r0.getAgeClassification()
                com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r2 = com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType.CHILD
                if (r0 != r2) goto L4f
                r7 = 1
                goto L68
            L67:
                r7 = 0
            L68:
                java.lang.String r0 = "intent_key_family_has_u13"
                r3.putBoolean(r0, r7)
                java.lang.String r7 = "key_family_member_details"
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = r8.f43583f
                r3.putSerializable(r7, r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                r2 = 2131362766(0x7f0a03ce, float:1.8345322E38)
                r6 = 12
                r4 = 0
                r5 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.icloud2.model.a.c, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(com.apple.android.music.icloud2.model.a.c r8) {
                r7 = this;
                com.apple.android.music.icloud2.model.a$c r8 = (com.apple.android.music.icloud2.model.a.c) r8
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r8, r0)
                java.lang.Object r7 = r7.receiver
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r7 = (com.apple.android.music.icloud2.fragment.FamilyInfoFragment) r7
                int r0 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r7.z1()
                Qj.x0 r0 = r0.getState()
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
                O4.w r1 = E1.M.g(r7)
                android.os.Bundle r3 = r7.y1(r0)
                java.lang.String r7 = "key_family_pending_member_details"
                com.apple.android.music.storeapi.model.responses.icloud.InvitationsFromFamily r8 = r8.f43587d
                r3.putSerializable(r7, r8)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                r2 = 2131362766(0x7f0a03ce, float:1.8345322E38)
                r6 = 12
                r4 = 0
                r5 = 0
                M9.p.p(r1, r2, r3, r4, r5, r6)
                kotlin.Unit r7 = kotlin.Unit.f62964a
                return r7
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r14 = this;
                java.lang.Object r14 = r14.receiver
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r14 = (com.apple.android.music.icloud2.fragment.FamilyInfoFragment) r14
                int r0 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.f43360e
                com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r14.z1()
                Qj.x0 r0 = r0.getState()
                java.lang.Object r0 = r0.getValue()
                com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
                boolean r1 = r0.f43502d
                if (r1 != 0) goto L43
                java.lang.Boolean r1 = java.lang.Boolean.TRUE
                java.lang.Boolean r2 = r0.f43503e
                boolean r1 = kotlin.jvm.internal.l.c(r2, r1)
                if (r1 == 0) goto L23
                goto L43
            L23:
                O4.w r2 = E1.M.g(r14)
                java.lang.Boolean r14 = java.lang.Boolean.FALSE
                kotlin.Pair r0 = new kotlin.Pair
                java.lang.String r1 = "intent_key_is_create_child_id"
                r0.<init>(r1, r14)
                kotlin.Pair[] r14 = new kotlin.Pair[]{r0}
                android.os.Bundle r4 = p352r2.c.a(r14)
                r3 = 2131362763(0x7f0a03cb, float:1.8345316E38)
                r7 = 12
                r5 = 0
                r6 = 0
                M9.p.p(r2, r3, r4, r5, r6, r7)
                goto L66
            L43:
                O4.w r8 = E1.M.g(r14)
                java.lang.String r14 = com.apple.android.music.utils.G.f51107d
                boolean r0 = r0.f43502d
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                kotlin.Pair r1 = new kotlin.Pair
                r1.<init>(r14, r0)
                kotlin.Pair[] r14 = new kotlin.Pair[]{r1}
                android.os.Bundle r10 = p352r2.c.a(r14)
                r9 = 2131362752(0x7f0a03c0, float:1.8345293E38)
                r13 = 12
                r11 = 0
                r12 = 0
                M9.p.p(r8, r9, r10, r11, r12, r13)
            L66:
                kotlin.Unit r14 = kotlin.Unit.f62964a
                return r14
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f43364a;

        public e(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1) {
                r0 = this;
                r0.f43364a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r0 = r0.f43364a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment.e f43365a;

        public f(com.apple.android.music.icloud2.fragment.FamilyInfoFragment.e r1) {
                r0 = this;
                r0.f43365a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment$e r0 = r0.f43365a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43366a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f43366a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43366a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43367a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f43367a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43367a
                java.lang.Object r1 = r1.getValue()
                androidx.lifecycle.g0 r1 = (androidx.lifecycle.g0) r1
                boolean r0 = r1 instanceof androidx.lifecycle.InterfaceC2919q
                if (r0 == 0) goto Lf
                androidx.lifecycle.q r1 = (androidx.lifecycle.InterfaceC2919q) r1
                goto L10
            Lf:
                r1 = 0
            L10:
                if (r1 == 0) goto L17
                s3.a r1 = r1.getDefaultViewModelCreationExtras()
                return r1
            L17:
                s3.a$a r1 = p374s3.a.C0822a.f75177b
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyInfoFragment f43368a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43369b;

        public i(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43368a = r1
                r0.f43369b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43369b
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                boolean r1 = r0 instanceof androidx.lifecycle.InterfaceC2919q
                if (r1 == 0) goto Lf
                androidx.lifecycle.q r0 = (androidx.lifecycle.InterfaceC2919q) r0
                goto L10
            Lf:
                r0 = 0
            L10:
                if (r0 == 0) goto L1a
                androidx.lifecycle.e0$c r0 = r0.getDefaultViewModelProviderFactory()
                if (r0 != 0) goto L19
                goto L1a
            L19:
                return r0
            L1a:
                com.apple.android.music.icloud2.fragment.FamilyInfoFragment r2 = r2.f43368a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public FamilyInfoFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$e r0 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$e
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$f r2 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$f
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.icloud2.model.FamilyInfoViewModel> r2 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$g r2 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$g
            r2.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$h r3 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$h
            r3.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$i r4 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$i
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43361d = r0
            return
    }

    public static final java.lang.Object x1(com.apple.android.music.icloud2.fragment.FamilyInfoFragment r6, com.apple.android.music.icloud2.model.FamilyInfoViewModel.b r7, p150gi.c r8) {
            r6.getClass()
            boolean r0 = r8 instanceof p033b9.I
            if (r0 == 0) goto L16
            r0 = r8
            b9.I r0 = (p033b9.I) r0
            int r1 = r0.f35429d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f35429d = r1
            goto L1b
        L16:
            b9.I r0 = new b9.I
            r0.<init>(r6, r8)
        L1b:
            java.lang.Object r8 = r0.f35427b
            fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
            int r2 = r0.f35429d
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment r6 = r0.f35426a
            p020ai.r.b(r8)
            goto L5f
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            p020ai.r.b(r8)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$c r8 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.c.f43498a
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 != 0) goto La5
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$a r8 = com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.a.f43495a
            boolean r8 = kotlin.jvm.internal.l.c(r7, r8)
            if (r8 == 0) goto L8b
            ja.a1 r7 = p202ja.a1.f60659a
            r0.f35426a = r6
            r0.f35429d = r3
            r7.getClass()
            ja.E0 r7 = p202ja.a1.j()
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            O2.e$a<java.lang.Boolean> r2 = p202ja.a1.f60680x
            java.lang.Object r8 = r7.e(r2, r8, r0)
            if (r8 != r1) goto L5f
            return r1
        L5f:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto L87
            O4.w r0 = E1.M.g(r6)
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "key_navigate_to_family_info"
            r7.<init>(r8, r6)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r7}
            android.os.Bundle r2 = p352r2.c.a(r6)
            r1 = 2131362769(0x7f0a03d1, float:1.8345328E38)
            r5 = 12
            r3 = 0
            r4 = 0
            M9.p.p(r0, r1, r2, r3, r4, r5)
            goto La5
        L87:
            r6.finish()
            goto La5
        L8b:
            boolean r8 = r7 instanceof com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.C0522b
            if (r8 == 0) goto L9f
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$b$b r7 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.b.C0522b) r7
            java.lang.String r8 = r7.f43496a
            G5.h r0 = new G5.h
            r1 = 3
            r0.<init>(r1)
            java.lang.String r7 = r7.f43497b
            r6.w1(r8, r7, r0)
            goto La5
        L9f:
            ai.n r6 = new ai.n
            r6.<init>()
            throw r6
        La5:
            kotlin.Unit r6 = kotlin.Unit.f62964a
            return r6
    }

    @Override // p033b9.Z, com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onViewCreated(android.view.View r4, android.os.Bundle r5) {
            r3 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.l.g(r4, r0)
            super.onViewCreated(r4, r5)
            androidx.fragment.app.G r4 = r3.getParentFragmentManager()
            androidx.lifecycle.C r5 = r3.getViewLifecycleOwner()
            C2.h r0 = new C2.h
            r0.<init>(r3)
            java.lang.String r1 = "requestkey_verifyCVV"
            r4.h0(r1, r5, r0)
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            java.lang.String r5 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.x r4 = E.a.g(r4)
            b9.G r0 = new b9.G
            r1 = 0
            r0.<init>(r3, r1)
            r2 = 3
            Nj.C1699g.c(r4, r1, r1, r0, r2)
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            kotlin.jvm.internal.l.f(r4, r5)
            androidx.lifecycle.x r4 = E.a.g(r4)
            b9.H r5 = new b9.H
            r5.<init>(r3, r1)
            Nj.C1699g.c(r4, r1, r1, r5, r2)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r21, int r22) {
            r20 = this;
            r9 = r21
            r0 = 1349481188(0x506f72e4, float:1.6069136E10)
            r9.P(r0)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r20.z1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r12 = p333q3.b.c(r0, r9)
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
            java.util.List<com.apple.android.music.icloud2.model.a> r0 = r0.f43499a
            r1 = -602908611(0xffffffffdc10583d, float:-1.6251766E17)
            r9.P(r1)
            boolean r0 = r9.O(r0)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L30
            z0.n$a$a r0 = p506z0.InterfaceC6988n.a.f86081a
            if (r1 != r0) goto L73
        L30:
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = r20.z1()
            java.lang.Object r1 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r1 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r1
            java.util.List<com.apple.android.music.icloud2.model.a> r1 = r1.f43499a
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$b r2 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$b
            java.lang.String r7 = "openMemberDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$Member;)V"
            r8 = 0
            r3 = 1
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyInfoFragment> r5 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.class
            java.lang.String r6 = "openMemberDetails"
            r4 = r20
            r2.<init>(r3, r4, r5, r6, r7, r8)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$c r13 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$c
            java.lang.String r18 = "openPendingInviteDetails(Lcom/apple/android/music/icloud2/model/FamilyListItem$PendingInvite;)V"
            r19 = 0
            r14 = 1
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyInfoFragment> r16 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.class
            java.lang.String r17 = "openPendingInviteDetails"
            r15 = r20
            r13.<init>(r14, r15, r16, r17, r18, r19)
            r3 = r13
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$d r13 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$d
            java.lang.String r18 = "onAddMemberClicked()V"
            r19 = 0
            r14 = 0
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyInfoFragment> r16 = com.apple.android.music.icloud2.fragment.FamilyInfoFragment.class
            java.lang.String r17 = "onAddMemberClicked"
            r15 = r20
            r13.<init>(r14, r15, r16, r17, r18, r19)
            java.util.List r1 = r0.getPreferenceItems(r1, r2, r3, r13)
            r9.t(r1)
        L73:
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            r9.J()
            O0.i$a r1 = O0.i.a.f14365a
            r2 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r2)
            O0.e r2 = O0.c.a.f14339a
            r13 = 0
            m1.a0 r2 = S.C2076l.d(r2, r13)
            long r3 = r9.m()
            int r3 = java.lang.Long.hashCode(r3)
            z0.J0 r4 = r9.q()
            O0.i r1 = O0.h.c(r1, r9)
            o1.g$a r5 = p291o1.InterfaceC5563g.f66765I
            r5.getClass()
            o1.E$a r5 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r6 = r9.k()
            r14 = 0
            if (r6 == 0) goto L11a
            r9.G()
            boolean r6 = r9.g()
            if (r6 == 0) goto Lb3
            r9.H(r5)
            goto Lb6
        Lb3:
            r9.r()
        Lb6:
            o1.g$a$c r5 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r2, r5, r9)
            o1.g$a$e r2 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r4, r2, r9)
            java.lang.Integer r2 = java.lang.Integer.valueOf(r3)
            o1.g$a$b r3 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r2, r3)
            o1.g$a$a r2 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r2)
            o1.g$a$d r2 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r2, r9)
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r1 = r20.z1()
            ja.E0 r1 = r1.getSettingsManager()
            r2 = 2132019570(0x7f140972, float:1.9677479E38)
            java.lang.String r4 = O1.q.s(r9, r2)
            com.apple.android.music.icloud2.fragment.FamilyInfoFragment$a r2 = new com.apple.android.music.icloud2.fragment.FamilyInfoFragment$a
            r15 = r20
            r2.<init>(r15, r12)
            r3 = 1742517986(0x67dcb6e2, float:2.0845884E24)
            r15 = 1
            H0.h r8 = H0.i.c(r3, r15, r2, r9)
            r6 = 0
            r7 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r10 = 100663296(0x6000000, float:2.4074124E-35)
            r11 = 236(0xec, float:3.31E-43)
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = -417494950(0xffffffffe71d885a, float:-7.439268E23)
            r9.P(r0)
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel.c) r0
            boolean r0 = r0.f43501c
            if (r0 == 0) goto L110
            Sb.E1.a(r14, r9, r13, r15)
        L110:
            r9.J()
            r9.u()
            r9.J()
            return
        L11a:
            Nj.K.g()
            throw r14
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            boolean r0 = r2 instanceof com.apple.android.music.common.viewmodel.a.c
            if (r0 == 0) goto Ld
            r1.finish()
            return
        Ld:
            boolean r0 = r2 instanceof com.apple.android.music.common.viewmodel.a.f
            if (r0 == 0) goto L12
            return
        L12:
            super.u1(r2)
            return
    }

    public final android.os.Bundle y1(com.apple.android.music.icloud2.model.FamilyInfoViewModel.c r8) {
            r7 = this;
            long r0 = J3.F.b()
            java.util.List<com.apple.android.music.icloud2.model.a> r2 = r8.f43499a
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L11:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L23
            java.lang.Object r4 = r2.next()
            boolean r5 = r4 instanceof com.apple.android.music.icloud2.model.a.b
            if (r5 == 0) goto L11
            r3.add(r4)
            goto L11
        L23:
            java.util.Iterator r2 = r3.iterator()
        L27:
            boolean r3 = r2.hasNext()
            r4 = 0
            if (r3 == 0) goto L3c
            java.lang.Object r3 = r2.next()
            r5 = r3
            com.apple.android.music.icloud2.model.a$b r5 = (com.apple.android.music.icloud2.model.a.b) r5
            long r5 = r5.f43578a
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 != 0) goto L27
            goto L3d
        L3c:
            r3 = r4
        L3d:
            com.apple.android.music.icloud2.model.a$b r3 = (com.apple.android.music.icloud2.model.a.b) r3
            if (r3 == 0) goto L4a
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r0 = r3.f43583f
            if (r0 == 0) goto L4a
            com.apple.android.music.storeapi.model.responses.icloud.ICloudMemberType r0 = r0.getAgeClassification()
            goto L4b
        L4a:
            r0 = r4
        L4b:
            com.apple.android.music.common.viewmodel.FamilyViewModel r7 = r7.t1()
            java.lang.Long r7 = r7.getOrganizerDsid()
            if (r7 == 0) goto L5a
            long r1 = r7.longValue()
            goto L5c
        L5a:
            r1 = 0
        L5c:
            java.lang.Long r7 = java.lang.Long.valueOf(r1)
            kotlin.Pair r1 = new kotlin.Pair
            java.lang.String r2 = "key_icloud_is_family_organizer_dsid"
            r1.<init>(r2, r7)
            java.lang.String r7 = com.apple.android.music.utils.G.f51107d
            boolean r8 = r8.f43502d
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            kotlin.Pair r2 = new kotlin.Pair
            r2.<init>(r7, r8)
            if (r0 == 0) goto L7a
            java.lang.String r4 = r0.name()
        L7a:
            if (r4 != 0) goto L7e
            java.lang.String r4 = ""
        L7e:
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r8 = "key_intent_viewing_member_ageclassififcation"
            r7.<init>(r8, r4)
            kotlin.Pair[] r7 = new kotlin.Pair[]{r1, r2, r7}
            android.os.Bundle r7 = p352r2.c.a(r7)
            return r7
    }

    public final com.apple.android.music.icloud2.model.FamilyInfoViewModel z1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43361d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.FamilyInfoViewModel r0 = (com.apple.android.music.icloud2.model.FamilyInfoViewModel) r0
            return r0
    }
}
