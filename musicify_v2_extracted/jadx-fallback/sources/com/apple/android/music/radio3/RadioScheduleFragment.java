package com.apple.android.music.radio3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/radio3/RadioScheduleFragment;", "LYb/i;", "<init>", "()V", "Lcom/apple/android/music/radio3/e;", "uiState", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RadioScheduleFragment extends Yb.i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f48281d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public java.lang.String f48282a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.d0 f48283b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p300oa.n f48284c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p308oi.p<p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioScheduleFragment f48285a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f48286b;

        public a(com.apple.android.music.radio3.RadioScheduleFragment r1, p506z0.InterfaceC7000t0 r2) {
                r0 = this;
                r0.<init>()
                r0.f48285a = r1
                r0.f48286b = r2
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(p506z0.InterfaceC6988n r9, java.lang.Integer r10) {
                r8 = this;
                r5 = r9
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r10 = (java.lang.Number) r10
                int r9 = r10.intValue()
                r9 = r9 & 3
                r10 = 2
                if (r9 != r10) goto L19
                boolean r9 = r5.j()
                if (r9 != 0) goto L15
                goto L19
            L15:
                r5.I()
                goto L36
            L19:
                int r9 = com.apple.android.music.radio3.RadioScheduleFragment.f48281d
                z0.t0 r9 = r8.f48286b
                java.lang.Object r9 = r9.getValue()
                com.apple.android.music.radio3.e r9 = (com.apple.android.music.radio3.e) r9
                com.apple.android.music.radio3.RadioScheduleFragment r8 = r8.f48285a
                r10 = 0
                r8.t1(r9, r5, r10)
                Ba.C r0 = Ba.C.f988a
                r6 = 24576(0x6000, float:3.4438E-41)
                r7 = 15
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                r0.a(r1, r2, r3, r4, r5, r6, r7)
            L36:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements p506z0.Q {
        @Override // p506z0.Q
        public final void dispose() {
                r0 = this;
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioScheduleFragment f48287a;

        public c(com.apple.android.music.radio3.RadioScheduleFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48287a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                U.d r9 = (U.InterfaceC2404d) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$item"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L21
                boolean r9 = r5.j()
                if (r9 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L60
            L21:
                O0.i$a r9 = O0.i.a.f14365a
                z0.E1 r10 = Rb.n.f17008c
                java.lang.Object r10 = r5.y(r10)
                bc.l r10 = (p036bc.l) r10
                float r10 = r10.f35817b
                r11 = 0
                r0 = 2
                O0.i r0 = S.O0.h(r9, r10, r11, r0)
                com.apple.android.music.radio3.RadioScheduleFragment r8 = r8.f48287a
                android.os.Bundle r8 = r8.getArguments()
                if (r8 == 0) goto L42
                java.lang.String r9 = "titleOfPage"
                java.lang.String r8 = r8.getString(r9)
                goto L43
            L42:
                r8 = 0
            L43:
                r9 = -1238038255(0xffffffffb6350911, float:-2.697638E-6)
                r5.P(r9)
                if (r8 != 0) goto L52
                r8 = 2132019288(0x7f140858, float:1.9676907E38)
                java.lang.String r8 = O1.q.s(r5, r8)
            L52:
                r1 = r8
                r5.J()
                r6 = 384(0x180, float:5.38E-43)
                r7 = 24
                r2 = 1
                r3 = 0
                r4 = 0
                Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L60:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements p308oi.q<U.InterfaceC2404d, p506z0.InterfaceC6988n, java.lang.Integer, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioScheduleFragment f48288a;

        public d(com.apple.android.music.radio3.RadioScheduleFragment r1) {
                r0 = this;
                r0.<init>()
                r0.f48288a = r1
                return
        }

        @Override // p308oi.q
        public final kotlin.Unit invoke(U.InterfaceC2404d r9, p506z0.InterfaceC6988n r10, java.lang.Integer r11) {
                r8 = this;
                U.d r9 = (U.InterfaceC2404d) r9
                r5 = r10
                z0.n r5 = (p506z0.InterfaceC6988n) r5
                java.lang.Number r11 = (java.lang.Number) r11
                int r10 = r11.intValue()
                java.lang.String r11 = "$this$item"
                kotlin.jvm.internal.l.g(r9, r11)
                r9 = r10 & 17
                r10 = 16
                if (r9 != r10) goto L21
                boolean r9 = r5.j()
                if (r9 != 0) goto L1d
                goto L21
            L1d:
                r5.I()
                goto L60
            L21:
                O0.i$a r9 = O0.i.a.f14365a
                z0.E1 r10 = Rb.n.f17008c
                java.lang.Object r10 = r5.y(r10)
                bc.l r10 = (p036bc.l) r10
                float r10 = r10.f35817b
                r11 = 0
                r0 = 2
                O0.i r0 = S.O0.h(r9, r10, r11, r0)
                com.apple.android.music.radio3.RadioScheduleFragment r8 = r8.f48288a
                android.os.Bundle r8 = r8.getArguments()
                if (r8 == 0) goto L42
                java.lang.String r9 = "titleOfPage"
                java.lang.String r8 = r8.getString(r9)
                goto L43
            L42:
                r8 = 0
            L43:
                r9 = -1084284375(0xffffffffbf5f2229, float:-0.871615)
                r5.P(r9)
                if (r8 != 0) goto L52
                r8 = 2132019288(0x7f140858, float:1.9676907E38)
                java.lang.String r8 = O1.q.s(r5, r8)
            L52:
                r1 = r8
                r5.J()
                r6 = 384(0x180, float:5.38E-43)
                r7 = 24
                r2 = 1
                r3 = 0
                r4 = 0
                Sb.T3.a(r0, r1, r2, r3, r4, r5, r6, r7)
            L60:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioScheduleFragment f48289a;

        public e(com.apple.android.music.radio3.RadioScheduleFragment r1) {
                r0 = this;
                r0.f48289a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.radio3.RadioScheduleFragment r0 = r0.f48289a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.radio3.RadioScheduleFragment.e f48290a;

        public f(com.apple.android.music.radio3.RadioScheduleFragment.e r1) {
                r0 = this;
                r0.f48290a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.radio3.RadioScheduleFragment$e r0 = r0.f48290a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48291a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f48291a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f48291a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f48292a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f48292a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f48292a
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

    public RadioScheduleFragment() {
            r5 = this;
            r5.<init>()
            N5.P r0 = new N5.P
            r1 = 11
            r0.<init>(r5, r1)
            com.apple.android.music.radio3.RadioScheduleFragment$e r1 = new com.apple.android.music.radio3.RadioScheduleFragment$e
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.radio3.RadioScheduleFragment$f r3 = new com.apple.android.music.radio3.RadioScheduleFragment$f
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.radio3.LiveRadioShowViewModel> r3 = com.apple.android.music.radio3.LiveRadioShowViewModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.radio3.RadioScheduleFragment$g r3 = new com.apple.android.music.radio3.RadioScheduleFragment$g
            r3.<init>(r1)
            com.apple.android.music.radio3.RadioScheduleFragment$h r4 = new com.apple.android.music.radio3.RadioScheduleFragment$h
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f48283b = r0
            oa.n r0 = new oa.n
            r0.<init>()
            r5.f48284c = r0
            return
    }

    @Override // Yb.f
    public final void PageContent(p506z0.InterfaceC6988n r4, int r5) {
            r3 = this;
            r5 = 2048106281(0x7a139f29, float:1.9162395E35)
            r4.P(r5)
            androidx.lifecycle.d0 r5 = r3.f48283b
            java.lang.Object r5 = r5.getValue()
            com.apple.android.music.radio3.LiveRadioShowViewModel r5 = (com.apple.android.music.radio3.LiveRadioShowViewModel) r5
            Qj.x0 r5 = r5.getScheduleUiStateFlow()
            z0.t0 r5 = p333q3.b.c(r5, r4)
            mh.w r0 = Gj.f.m(r4)
            z0.E1 r1 = Rb.n.f17013h
            oa.n r2 = r3.f48284c
            z0.P0 r1 = r1.b(r2)
            z0.E1 r2 = Rb.n.f17007b
            z0.P0 r0 = r2.b(r0)
            z0.P0[] r0 = new p506z0.P0[]{r1, r0}
            com.apple.android.music.radio3.RadioScheduleFragment$a r1 = new com.apple.android.music.radio3.RadioScheduleFragment$a
            r1.<init>(r3, r5)
            r3 = -411532695(0xffffffffe7788269, float:-1.1735525E24)
            r5 = 1
            H0.h r3 = H0.i.c(r3, r5, r1, r4)
            r5 = 56
            p506z0.F.b(r0, r3, r4, r5)
            r4.J()
            return
    }

    @Override // Yb.i
    public final Zb.g getLockupFactory() {
            r0 = this;
            oa.n r0 = r0.f48284c
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageId() {
            r1 = this;
            androidx.lifecycle.d0 r1 = r1.f48283b
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.radio3.LiveRadioShowViewModel r1 = (com.apple.android.music.radio3.LiveRadioShowViewModel) r1
            Qj.x0 r1 = r1.getScheduleUiStateFlow()
            java.lang.Object r1 = r1.getValue()
            com.apple.android.music.radio3.e r1 = (com.apple.android.music.radio3.e) r1
            boolean r0 = r1 instanceof com.apple.android.music.radio3.e.c
            if (r0 == 0) goto L1f
            com.apple.android.music.radio3.e$c r1 = (com.apple.android.music.radio3.e.c) r1
            com.apple.android.music.mediaapi.models.MediaEntity r1 = r1.f48316a
            java.lang.String r1 = r1.getId()
            return r1
        L1f:
            r1 = 0
            return r1
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final java.lang.String getMetricPageType() {
            r0 = this;
            java.lang.String r0 = "Schedule"
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, N8.q
    public final boolean isMetricImpressionEnabled() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r2) {
            r1 = this;
            super.onCreate(r2)
            android.os.Bundle r2 = r1.getArguments()
            if (r2 == 0) goto L10
            java.lang.String r0 = "key_id"
            java.lang.String r2 = r2.getString(r0)
            goto L11
        L10:
            r2 = 0
        L11:
            r1.f48282a = r2
            return
    }

    @Override // Yb.i
    public final void onLockupClicked(int r8, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r9, android.os.Bundle r10) {
            r7 = this;
            java.lang.String r0 = "entities"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.Object r0 = r9.get(r8)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            java.util.Map r0 = r0.getRelationships()
            if (r0 == 0) goto L28
            java.lang.String r1 = "curator"
            java.lang.Object r0 = r0.get(r1)
            com.apple.android.music.mediaapi.models.internals.Relationship r0 = (com.apple.android.music.mediaapi.models.internals.Relationship) r0
            if (r0 == 0) goto L28
            com.apple.android.music.mediaapi.models.MediaEntity[] r0 = r0.getEntities()
            if (r0 == 0) goto L28
            java.lang.Object r0 = p042bi.n.S(r0)
            com.apple.android.music.mediaapi.models.MediaEntity r0 = (com.apple.android.music.mediaapi.models.MediaEntity) r0
            goto L29
        L28:
            r0 = 0
        L29:
            if (r0 == 0) goto L5f
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r8 = "adamId"
            java.lang.String r9 = r0.getId()
            r3.putString(r8, r9)
            java.lang.String r8 = "url"
            java.lang.String r9 = r0.getUrl()
            r3.putString(r8, r9)
            java.lang.String r8 = "intent_key_content_type"
            r9 = 12
            r3.putInt(r8, r9)
            android.content.Context r8 = r7.getContext()
            if (r8 != 0) goto L50
            return
        L50:
            O4.w r1 = E1.M.g(r7)
            r4 = 0
            r5 = 0
            r2 = 2131362508(0x7f0a02cc, float:1.8344799E38)
            r6 = 12
            M9.p.p(r1, r2, r3, r4, r5, r6)
            return
        L5f:
            java.util.ArrayList r9 = r7.w1(r9)
            super.onLockupClicked(r8, r9, r10)
            return
    }

    public final void t1(com.apple.android.music.radio3.e r9, p506z0.InterfaceC6988n r10, int r11) {
            r8 = this;
            java.lang.String r0 = "uiState"
            kotlin.jvm.internal.l.g(r9, r0)
            r0 = -1379702757(0xffffffffadc3681b, float:-2.2215165E-11)
            z0.q r4 = r10.i(r0)
            boolean r10 = r4.O(r9)
            r0 = 2
            if (r10 == 0) goto L15
            r10 = 4
            goto L16
        L15:
            r10 = r0
        L16:
            r10 = r10 | r11
            boolean r1 = r4.C(r8)
            if (r1 == 0) goto L20
            r1 = 32
            goto L22
        L20:
            r1 = 16
        L22:
            r10 = r10 | r1
            r1 = r10 & 19
            r2 = 18
            if (r1 != r2) goto L35
            boolean r1 = r4.j()
            if (r1 != 0) goto L30
            goto L35
        L30:
            r4.I()
            goto Le5
        L35:
            boolean r1 = r9 instanceof com.apple.android.music.radio3.e.b
            r7 = 0
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L4a
            r10 = -1756898582(0xffffffff9747daea, float:-6.4576676E-25)
            r4.P(r10)
            Sb.E1.a(r3, r4, r7, r2)
            r4.Y(r7)
            goto Le5
        L4a:
            boolean r1 = r9 instanceof com.apple.android.music.radio3.e.a
            if (r1 == 0) goto L61
            r10 = -1756797026(0xffffffff9749679e, float:-6.5077386E-25)
            r4.P(r10)
            r10 = r9
            com.apple.android.music.radio3.e$a r10 = (com.apple.android.music.radio3.e.a) r10
            java.util.List<com.apple.android.music.mediaapi.models.Error> r10 = r10.f48314a
            Sb.C2189f1.d(r10, r3, r4, r7, r0)
            r4.Y(r7)
            goto Le5
        L61:
            boolean r0 = r9 instanceof com.apple.android.music.radio3.e.c
            if (r0 == 0) goto Lf4
            r0 = -1756661091(0xffffffff974b7a9d, float:-6.5747597E-25)
            r4.P(r0)
            r0 = r9
            com.apple.android.music.radio3.e$c r0 = (com.apple.android.music.radio3.e.c) r0
            r1 = -195212570(0xfffffffff45d4ae6, float:-7.0130415E31)
            r4.P(r1)
            boolean r1 = r4.C(r8)
            java.lang.Object r3 = r4.A()
            if (r1 != 0) goto L82
            z0.n$a$a r1 = p506z0.InterfaceC6988n.a.f86081a
            if (r3 != r1) goto L8b
        L82:
            b9.a r3 = new b9.a
            r1 = 7
            r3.<init>(r8, r1)
            r4.t(r3)
        L8b:
            oi.l r3 = (p308oi.l) r3
            r4.Y(r7)
            java.util.List<com.apple.android.music.mediaapi.models.MediaEntity> r0 = r0.f48317b
            p506z0.V.c(r0, r3, r4)
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto Lad
            r10 = -1756386524(0xffffffff974fab24, float:-6.7101317E-25)
            r4.P(r10)
            r2 = 0
            r3 = 0
            r1 = 0
            r5 = 0
            r6 = 7
            Sb.C2189f1.c(r1, r2, r3, r4, r5, r6)
            r4.Y(r7)
            goto Le2
        Lad:
            r1 = -1756309799(0xffffffff9750d6d9, float:-6.74796E-25)
            r4.P(r1)
            android.content.res.Resources r1 = r8.getResources()
            r3 = 2131427435(0x7f0b006b, float:1.8476486E38)
            int r1 = r1.getInteger(r3)
            if (r1 <= r2) goto Ld1
            r2 = -1756167137(0xffffffff9753041f, float:-6.818298E-25)
            r4.P(r2)
            int r10 = r10 << 3
            r10 = r10 & 896(0x380, float:1.256E-42)
            r8.u1(r1, r0, r4, r10)
            r4.Y(r7)
            goto Ldf
        Ld1:
            r1 = -1756063380(0xffffffff9754996c, float:-6.869454E-25)
            r4.P(r1)
            r10 = r10 & 112(0x70, float:1.57E-43)
            r8.v1(r0, r4, r10)
            r4.Y(r7)
        Ldf:
            r4.Y(r7)
        Le2:
            r4.Y(r7)
        Le5:
            z0.S0 r10 = r4.a0()
            if (r10 == 0) goto Lf3
            Q9.o r0 = new Q9.o
            r1 = 2
            r0.<init>(r11, r1, r8, r9)
            r10.f85921d = r0
        Lf3:
            return
        Lf4:
            r8 = -195222551(0xfffffffff45d23e9, float:-7.008215E31)
            ai.n r8 = J3.A.a(r8, r4, r7)
            throw r8
    }

    public final void u1(int r18, java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r19, p506z0.InterfaceC6988n r20, int r21) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r19
            r3 = r21
            r4 = -58721600(0xfffffffffc7ffac0, float:-5.316486E36)
            r5 = r20
            z0.q r14 = r5.i(r4)
            r4 = r3 & 6
            r5 = 4
            if (r4 != 0) goto L21
            boolean r4 = r14.e(r1)
            if (r4 == 0) goto L1e
            r4 = r5
            goto L1f
        L1e:
            r4 = 2
        L1f:
            r4 = r4 | r3
            goto L22
        L21:
            r4 = r3
        L22:
            r6 = r3 & 48
            if (r6 != 0) goto L32
            boolean r6 = r14.C(r2)
            if (r6 == 0) goto L2f
            r6 = 32
            goto L31
        L2f:
            r6 = 16
        L31:
            r4 = r4 | r6
        L32:
            r6 = r3 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L42
            boolean r6 = r14.C(r0)
            if (r6 == 0) goto L3f
            r6 = 256(0x100, float:3.59E-43)
            goto L41
        L3f:
            r6 = 128(0x80, float:1.8E-43)
        L41:
            r4 = r4 | r6
        L42:
            r6 = r4 & 147(0x93, float:2.06E-43)
            r7 = 146(0x92, float:2.05E-43)
            if (r6 != r7) goto L54
            boolean r6 = r14.j()
            if (r6 != 0) goto L4f
            goto L54
        L4f:
            r14.I()
            goto Lc8
        L54:
            O0.i$a r7 = O0.i.a.f14365a
            z0.E1 r6 = Rb.n.f17008c
            java.lang.Object r6 = r14.y(r6)
            bc.l r6 = (p036bc.l) r6
            float r10 = r6.f35817b
            r9 = 0
            r11 = 0
            r8 = 0
            r12 = 11
            O0.i r6 = S.O0.j(r7, r8, r9, r10, r11, r12)
            z0.E1 r8 = Rb.n.f17007b
            java.lang.Object r8 = r14.y(r8)
            mh.w r8 = (p268mh.C5525w) r8
            r9 = 0
            if (r8 == 0) goto L79
            r10 = 6
            O0.i r7 = Gj.f.k(r7, r8, r9, r10)
        L79:
            Sb.v r8 = Sb.C2298v.f20504a
            r8.getClass()
            r8 = 0
            r10 = 384(0x180, float:5.38E-43)
            r11 = 3
            S.T0 r9 = Sb.C2298v.e(r8, r9, r14, r10, r11)
            r10 = 1436747863(0x55a30857, float:2.2407027E13)
            r14.P(r10)
            boolean r10 = r14.C(r0)
            boolean r11 = r14.O(r6)
            r10 = r10 | r11
            r4 = r4 & 14
            if (r4 != r5) goto L9b
            r4 = 1
            goto L9c
        L9b:
            r4 = r8
        L9c:
            r4 = r4 | r10
            boolean r5 = r14.C(r2)
            r4 = r4 | r5
            java.lang.Object r5 = r14.A()
            if (r4 != 0) goto Lac
            z0.n$a$a r4 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != r4) goto Lb4
        Lac:
            Yb.j r5 = new Yb.j
            r5.<init>(r6, r1, r2, r0)
            r14.t(r5)
        Lb4:
            r13 = r5
            oi.l r13 = (p308oi.l) r13
            r14.Y(r8)
            r11 = 0
            r12 = 0
            r6 = 0
            r8 = 0
            r5 = r7
            r7 = r9
            r9 = 0
            r10 = 0
            r15 = 0
            r16 = 506(0x1fa, float:7.09E-43)
            U.C2403c.a(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
        Lc8:
            z0.S0 r4 = r14.a0()
            if (r4 == 0) goto Ld5
            oa.i r5 = new oa.i
            r5.<init>(r0, r1, r2, r3)
            r4.f85921d = r5
        Ld5:
            return
    }

    public final void v1(java.util.List<? extends com.apple.android.music.mediaapi.models.MediaEntity> r15, p506z0.InterfaceC6988n r16, int r17) {
            r14 = this;
            r1 = r15
            r13 = r17
            r0 = 656523285(0x2721c015, float:2.2447366E-15)
            r2 = r16
            z0.q r10 = r2.i(r0)
            boolean r0 = r10.C(r15)
            if (r0 == 0) goto L14
            r0 = 4
            goto L15
        L14:
            r0 = 2
        L15:
            r0 = r0 | r13
            boolean r2 = r10.C(r14)
            if (r2 == 0) goto L1f
            r2 = 32
            goto L21
        L1f:
            r2 = 16
        L21:
            r0 = r0 | r2
            r2 = r0 & 19
            r3 = 18
            if (r2 != r3) goto L34
            boolean r2 = r10.j()
            if (r2 != 0) goto L2f
            goto L34
        L2f:
            r10.I()
            goto Lcd
        L34:
            z0.E1 r2 = Rb.n.f17007b
            java.lang.Object r2 = r10.y(r2)
            mh.w r2 = (p268mh.C5525w) r2
            O0.i$a r3 = O0.i.a.f14365a
            r4 = 0
            if (r2 == 0) goto L46
            r5 = 6
            O0.i r3 = Gj.f.k(r3, r2, r4, r5)
        L46:
            Sb.v r2 = Sb.C2298v.f20504a
            r2.getClass()
            r2 = 0
            r5 = 384(0x180, float:5.38E-43)
            r6 = 3
            S.T0 r9 = Sb.C2298v.e(r2, r4, r10, r5, r6)
            r4 = r0
            r0 = r3
            java.lang.String r3 = r14.f48282a
            r5 = 624670564(0x253bb764, float:1.62818E-16)
            r10.P(r5)
            boolean r5 = r10.C(r14)
            java.lang.Object r7 = r10.A()
            z0.n$a$a r8 = p506z0.InterfaceC6988n.a.f86081a
            if (r5 != 0) goto L6b
            if (r7 != r8) goto L75
        L6b:
            Vb.B r7 = new Vb.B
            r5 = 9
            r7.<init>(r14, r5)
            r10.t(r7)
        L75:
            oi.l r7 = (p308oi.l) r7
            r10.Y(r2)
            r5 = 624655813(0x253b7dc5, float:1.6262277E-16)
            r10.P(r5)
            boolean r5 = r10.C(r14)
            java.lang.Object r11 = r10.A()
            if (r5 != 0) goto L8c
            if (r11 != r8) goto L94
        L8c:
            oa.h r11 = new oa.h
            r11.<init>(r14)
            r10.t(r11)
        L94:
            oi.q r11 = (p308oi.q) r11
            r10.Y(r2)
            r5 = 624665089(0x253ba201, float:1.6274554E-16)
            r10.P(r5)
            boolean r5 = r10.C(r14)
            java.lang.Object r12 = r10.A()
            if (r5 != 0) goto Lab
            if (r12 != r8) goto Lb4
        Lab:
            com.apple.android.music.connect.activity.b r12 = new com.apple.android.music.connect.activity.b
            r5 = 2
            r12.<init>(r14, r5)
            r10.t(r12)
        Lb4:
            oi.p r12 = (p308oi.p) r12
            r10.Y(r2)
            int r2 = r4 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r4 = 221184(0x36000, float:3.09945E-40)
            r2 = r2 | r4
            r5 = 1
            r8 = 0
            r4 = 1
            r6 = r11
            r11 = r2
            r2 = r7
            r7 = r12
            r12 = 256(0x100, float:3.59E-43)
            Sb.K3.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
        Lcd:
            z0.S0 r0 = r10.a0()
            if (r0 == 0) goto Lda
            S.t r2 = new S.t
            r2.<init>(r14, r15, r13)
            r0.f85921d = r2
        Lda:
            return
    }

    public final java.util.ArrayList w1(java.util.List r3) {
            r2 = this;
            androidx.lifecycle.d0 r2 = r2.f48283b
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.radio3.LiveRadioShowViewModel r2 = (com.apple.android.music.radio3.LiveRadioShowViewModel) r2
            Qj.x0 r2 = r2.getScheduleUiStateFlow()
            java.lang.Object r2 = r2.getValue()
            com.apple.android.music.radio3.e r2 = (com.apple.android.music.radio3.e) r2
            boolean r0 = r2 instanceof com.apple.android.music.radio3.e.c
            if (r0 == 0) goto L1b
            com.apple.android.music.radio3.e$c r2 = (com.apple.android.music.radio3.e.c) r2
            com.apple.android.music.mediaapi.models.MediaEntity r2 = r2.f48316a
            goto L1c
        L1b:
            r2 = 0
        L1c:
            java.lang.Iterable r3 = (java.lang.Iterable) r3
            java.util.ArrayList r0 = new java.util.ArrayList
            r1 = 10
            int r1 = p042bi.p.A(r3, r1)
            r0.<init>(r1)
            java.util.Iterator r3 = r3.iterator()
        L2d:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto L41
            java.lang.Object r1 = r3.next()
            com.apple.android.music.mediaapi.models.MediaEntity r1 = (com.apple.android.music.mediaapi.models.MediaEntity) r1
            if (r2 != 0) goto L3c
            goto L3d
        L3c:
            r1 = r2
        L3d:
            r0.add(r1)
            goto L2d
        L41:
            return r0
    }
}
