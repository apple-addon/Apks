package com.apple.android.music.social.lightidentity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/social/lightidentity/a;", "Landroidx/fragment/app/DialogFragment;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class a extends androidx.fragment.app.DialogFragment {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f50287g = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public p338q8.AbstractC5855d5 f50288a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p338q8.AbstractC5942i7 f50289b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f50290c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Sb.C2279s1 f50291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public android.widget.Toast f50292e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final androidx.lifecycle.d0 f50293f;

    /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$2", f = "JoinSocialSessionFragment.kt", l = {146, 153, 154}, m = "invokeSuspend")
    public static final class C0606a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public com.apple.android.music.social.lightidentity.a f50294a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.PersonalSocialProfile f50295b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public com.apple.android.music.mediaapi.models.SocialProfile f50296c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f50297d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f50298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.a f50299f;

        /* JADX INFO: renamed from: com.apple.android.music.social.lightidentity.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0607a implements android.text.TextWatcher {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ com.apple.android.music.social.lightidentity.a f50300a;

            public C0607a(com.apple.android.music.social.lightidentity.a r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f50300a = r1
                    return
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(android.text.Editable r1) {
                    r0 = this;
                    if (r1 == 0) goto L1e
                    java.lang.CharSequence r1 = Gj.A.k0(r1)
                    java.lang.String r1 = r1.toString()
                    com.apple.android.music.social.lightidentity.a r0 = r0.f50300a
                    q8.d5 r0 = r0.e1()
                    int r1 = r1.length()
                    if (r1 <= 0) goto L18
                    r1 = 1
                    goto L19
                L18:
                    r1 = 0
                L19:
                    com.apple.android.music.common.views.CustomTextButton r0 = r0.f72122a0
                    r0.setEnabled(r1)
                L1e:
                    return
            }

            @Override // android.text.TextWatcher
            public final void beforeTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                    r0 = this;
                    return
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(java.lang.CharSequence r1, int r2, int r3, int r4) {
                    r0 = this;
                    return
            }
        }

        public C0606a(com.apple.android.music.social.lightidentity.a r1, kotlin.coroutines.Continuation<? super com.apple.android.music.social.lightidentity.a.C0606a> r2) {
                r0 = this;
                r0.f50299f = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.social.lightidentity.a$a r1 = new com.apple.android.music.social.lightidentity.a$a
                com.apple.android.music.social.lightidentity.a r0 = r0.f50299f
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.lightidentity.a$a r0 = (com.apple.android.music.social.lightidentity.a.C0606a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r16) {
                r15 = this;
                fi.a r1 = p129fi.a.COROUTINE_SUSPENDED
                int r2 = r15.f50298e
                com.apple.android.music.social.lightidentity.a r3 = r15.f50299f
                r4 = 3
                r5 = 2
                r6 = 0
                r7 = 1
                if (r2 == 0) goto L3f
                if (r2 == r7) goto L39
                if (r2 == r5) goto L2a
                if (r2 != r4) goto L22
                int r1 = r15.f50297d
                com.apple.android.music.mediaapi.models.SocialProfile r2 = r15.f50296c
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r3 = r15.f50295b
                com.apple.android.music.social.lightidentity.a r0 = r15.f50294a
                p020ai.r.b(r16)
                r8 = r0
                r0 = r16
                goto Lac
            L22:
                java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
                java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
                r0.<init>(r1)
                throw r0
            L2a:
                int r2 = r15.f50297d
                com.apple.android.music.mediaapi.models.SocialProfile r3 = r15.f50296c
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r5 = r15.f50295b
                com.apple.android.music.social.lightidentity.a r8 = r15.f50294a
                p020ai.r.b(r16)
                r9 = r5
                r5 = r16
                goto L90
            L39:
                p020ai.r.b(r16)
                r2 = r16
                goto L4f
            L3f:
                p020ai.r.b(r16)
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2 = r3.f1()
                r15.f50298e = r7
                java.lang.Object r2 = r2.checkSocialProfile(r15)
                if (r2 != r1) goto L4f
                goto La8
            L4f:
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r2 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r2
                if (r2 == 0) goto Ld5
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r8 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r8 = r8.getHasAcceptedTerms()
                boolean r9 = com.apple.android.music.social.lightidentity.a.g1(r2)
                r8.set(r9)
                com.apple.android.music.mediaapi.models.SocialProfile r8 = r2.getSocialProfile()
                if (r8 == 0) goto L78
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r9 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r9 = r9.getHasAcceptedTerms()
                boolean r9 = r9.get()
                if (r9 == 0) goto L78
                r9 = r7
                goto L79
            L78:
                r9 = r6
            L79:
                r15.f50294a = r3
                r15.f50295b = r2
                r15.f50296c = r8
                r15.f50297d = r9
                r15.f50298e = r5
                java.lang.Object r5 = p202ja.T0.f(r15)
                if (r5 != r1) goto L8a
                goto La8
            L8a:
                r14 = r9
                r9 = r2
                r2 = r14
                r14 = r8
                r8 = r3
                r3 = r14
            L90:
                java.lang.Boolean r5 = (java.lang.Boolean) r5
                boolean r5 = r5.booleanValue()
                if (r5 != 0) goto Lbd
                r15.f50294a = r8
                r15.f50295b = r9
                r15.f50296c = r3
                r15.f50297d = r2
                r15.f50298e = r4
                java.lang.Object r0 = p202ja.T0.g(r15)
                if (r0 != r1) goto La9
            La8:
                return r1
            La9:
                r1 = r2
                r2 = r3
                r3 = r9
            Lac:
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto Lb8
                r9 = r3
                r3 = r2
                r2 = r1
                goto Lbd
            Lb8:
                r13 = r2
                r11 = r3
                r12 = r6
            Lbb:
                r9 = r8
                goto Lc2
            Lbd:
                r1 = r2
                r13 = r3
                r12 = r7
                r11 = r9
                goto Lbb
            Lc2:
                androidx.fragment.app.t r0 = r9.getActivity()
                if (r0 == 0) goto Ld5
                if (r1 == 0) goto Lcc
                r10 = r7
                goto Lcd
            Lcc:
                r10 = r6
            Lcd:
                bb.e r8 = new bb.e
                r8.<init>(r9, r10, r11, r12, r13)
                r0.runOnUiThread(r8)
            Ld5:
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.social.lightidentity.JoinSocialSessionFragment$onCreateView$3$1", f = "JoinSocialSessionFragment.kt", l = {241, 244}, m = "invokeSuspend")
    public static final class b extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f50301a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public /* synthetic */ java.lang.Object f50302b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.a f50303c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ kotlin.jvm.internal.B f50304d;

        public b(com.apple.android.music.social.lightidentity.a r1, kotlin.jvm.internal.B r2, kotlin.coroutines.Continuation<? super com.apple.android.music.social.lightidentity.a.b> r3) {
                r0 = this;
                r0.f50303c = r1
                r0.f50304d = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r3, kotlin.coroutines.Continuation<?> r4) {
                r2 = this;
                com.apple.android.music.social.lightidentity.a$b r0 = new com.apple.android.music.social.lightidentity.a$b
                com.apple.android.music.social.lightidentity.a r1 = r2.f50303c
                kotlin.jvm.internal.B r2 = r2.f50304d
                r0.<init>(r1, r2, r4)
                r0.f50302b = r3
                return r0
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.social.lightidentity.a$b r0 = (com.apple.android.music.social.lightidentity.a.b) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r9) {
                r8 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r8.f50301a
                kotlin.jvm.internal.B r2 = r8.f50304d
                com.apple.android.music.social.lightidentity.a r3 = r8.f50303c
                r4 = 2
                r5 = 0
                r6 = 1
                if (r1 == 0) goto L2a
                if (r1 == r6) goto L22
                if (r1 != r4) goto L1a
                java.lang.Object r8 = r8.f50302b
                Nj.G r8 = (Nj.G) r8
                p020ai.r.b(r9)
                goto L9a
            L1a:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r9)
                throw r8
            L22:
                java.lang.Object r1 = r8.f50302b
                Nj.G r1 = (Nj.G) r1
                p020ai.r.b(r9)
                goto L3d
            L2a:
                p020ai.r.b(r9)
                java.lang.Object r9 = r8.f50302b
                r1 = r9
                Nj.G r1 = (Nj.G) r1
                r8.f50302b = r1
                r8.f50301a = r6
                java.lang.Object r9 = p202ja.T0.f(r8)
                if (r9 != r0) goto L3d
                goto L99
            L3d:
                java.lang.Boolean r9 = (java.lang.Boolean) r9
                boolean r9 = r9.booleanValue()
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r7 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r7 = r7.getHasAcceptedTerms()
                r7.get()
                if (r9 == 0) goto L8b
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r9 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r9 = r9.getHasAcceptedTerms()
                boolean r9 = r9.get()
                if (r9 != 0) goto L5f
                goto L8b
            L5f:
                boolean r8 = r2.f62965a
                if (r8 == 0) goto L6c
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r8 = r3.f1()
                r8.createLiteProfile()
                goto Lf6
            L6c:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r8 = r3.f1()
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r9 = r3.f1()
                java.lang.String r9 = r9.getUserName()
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r3.f1()
                com.apple.android.music.mediaapi.models.SocialProfile r0 = r0.getSocialProfile()
                if (r0 == 0) goto L86
                java.lang.String r5 = r0.getId()
            L86:
                r8.proceedWithSession(r9, r5)
                goto Lf6
            L8b:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r9 = r3.f1()
                r8.f50302b = r1
                r8.f50301a = r4
                java.lang.Object r9 = r9.checkSocialProfile(r8)
                if (r9 != r0) goto L9a
            L99:
                return r0
            L9a:
                com.apple.android.music.mediaapi.models.PersonalSocialProfile r9 = (com.apple.android.music.mediaapi.models.PersonalSocialProfile) r9
                if (r9 == 0) goto Lef
                com.apple.android.music.mediaapi.models.SocialProfile r8 = r9.getSocialProfile()
                if (r8 == 0) goto La5
                goto La6
            La5:
                r6 = 0
            La6:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.getHasAcceptedTerms()
                boolean r1 = com.apple.android.music.social.lightidentity.a.g1(r9)
                r0.set(r1)
                p202ja.T0.l(r6)
                boolean r0 = r2.f62965a
                if (r0 != 0) goto Le7
                if (r6 == 0) goto Le7
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r3.f1()
                java.util.concurrent.atomic.AtomicBoolean r0 = r0.getHasAcceptedTerms()
                boolean r0 = r0.get()
                if (r0 != 0) goto Lcd
                goto Le7
            Lcd:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r3.f1()
                com.apple.android.music.mediaapi.models.internals.Attributes r9 = r9.getAttributes()
                if (r9 == 0) goto Ldc
                java.lang.String r9 = r9.getName()
                goto Ldd
            Ldc:
                r9 = r5
            Ldd:
                if (r8 == 0) goto Le3
                java.lang.String r5 = r8.getId()
            Le3:
                r0.proceedWithSession(r9, r5)
                goto Lf6
            Le7:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r8 = r3.f1()
                r8.createLiteProfile()
                goto Lf6
            Lef:
                com.apple.android.music.social.lightidentity.JoinSocialSessionModel r8 = r3.f1()
                r8.createLiteProfile()
            Lf6:
                kotlin.Unit r8 = kotlin.Unit.f62964a
                return r8
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.a f50305a;

        public c(com.apple.android.music.social.lightidentity.a r1) {
                r0 = this;
                r0.<init>()
                r0.f50305a = r1
                return
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a
        public final void a() {
                r3 = this;
                com.apple.android.music.social.lightidentity.a r3 = r3.f50305a
                androidx.fragment.app.t r0 = r3.getActivity()
                if (r0 == 0) goto L11
                bb.h r1 = new bb.h
                r2 = 0
                r1.<init>(r3, r2)
                r0.runOnUiThread(r1)
            L11:
                return
        }

        @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel.a
        public final void b() {
                r3 = this;
                com.apple.android.music.social.lightidentity.a r3 = r3.f50305a
                androidx.fragment.app.t r0 = r3.getActivity()
                if (r0 == 0) goto L11
                S1.N r1 = new S1.N
                r2 = 1
                r1.<init>(r3, r2)
                r0.runOnUiThread(r1)
            L11:
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.a f50306a;

        public d(com.apple.android.music.social.lightidentity.a r1) {
                r0 = this;
                r0.f50306a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.social.lightidentity.a r0 = r0.f50306a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.social.lightidentity.a.d f50307a;

        public e(com.apple.android.music.social.lightidentity.a.d r1) {
                r0 = this;
                r0.f50307a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.social.lightidentity.a$d r0 = r0.f50307a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50308a;

        public f(p020ai.k r1) {
                r0 = this;
                r0.f50308a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f50308a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f50309a;

        public g(p020ai.k r1) {
                r0 = this;
                r0.f50309a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f50309a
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

    public a() {
            r5 = this;
            r5.<init>()
            F7.f r0 = new F7.f
            r1 = 4
            r0.<init>(r5, r1)
            com.apple.android.music.social.lightidentity.a$d r1 = new com.apple.android.music.social.lightidentity.a$d
            r1.<init>(r5)
            ai.m r2 = p020ai.m.NONE
            com.apple.android.music.social.lightidentity.a$e r3 = new com.apple.android.music.social.lightidentity.a$e
            r3.<init>(r1)
            ai.k r1 = p020ai.l.a(r2, r3)
            kotlin.jvm.internal.H r2 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.social.lightidentity.JoinSocialSessionModel> r3 = com.apple.android.music.social.lightidentity.JoinSocialSessionModel.class
            vi.d r2 = r2.b(r3)
            com.apple.android.music.social.lightidentity.a$f r3 = new com.apple.android.music.social.lightidentity.a$f
            r3.<init>(r1)
            com.apple.android.music.social.lightidentity.a$g r4 = new com.apple.android.music.social.lightidentity.a$g
            r4.<init>(r1)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r2, r3, r4, r0)
            r5.f50293f = r0
            return
    }

    public static boolean g1(com.apple.android.music.mediaapi.models.PersonalSocialProfile r3) {
            com.apple.android.music.mediaapi.models.internals.Attributes r0 = r3.getAttributes()
            r1 = 0
            if (r0 == 0) goto L14
            java.lang.String[] r0 = r0.getAcceptedTerms()
            if (r0 == 0) goto L14
            java.lang.String r2 = "displayName"
            boolean r0 = p042bi.n.N(r0, r2)
            goto L15
        L14:
            r0 = r1
        L15:
            if (r0 == 0) goto L2f
            com.apple.android.music.mediaapi.models.internals.Attributes r3 = r3.getAttributes()
            if (r3 == 0) goto L2a
            java.lang.String[] r3 = r3.getAcceptedTerms()
            if (r3 == 0) goto L2a
            java.lang.String r0 = "collaboration"
            boolean r3 = p042bi.n.N(r3, r0)
            goto L2b
        L2a:
            r3 = r1
        L2b:
            if (r3 == 0) goto L2f
            r3 = 1
            return r3
        L2f:
            return r1
    }

    public void d1(android.view.View r1, com.apple.android.music.mediaapi.models.SocialProfile r2) {
            r0 = this;
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r1 = r0.f1()
            r1.getUserName()
            if (r2 == 0) goto Lc
            r2.getTitle()
        Lc:
            q8.d5 r1 = r0.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r0.f1()
            java.lang.String r0 = r0.getUserName()
            r2 = 0
            if (r0 == 0) goto L2c
            java.lang.CharSequence r0 = Gj.A.k0(r0)
            java.lang.String r0 = r0.toString()
            if (r0 == 0) goto L2c
            int r0 = r0.length()
            if (r0 <= 0) goto L2c
            r2 = 1
        L2c:
            com.apple.android.music.common.views.CustomTextButton r0 = r1.f72122a0
            r0.setEnabled(r2)
            return
    }

    public final p338q8.AbstractC5855d5 e1() {
            r0 = this;
            q8.d5 r0 = r0.f50288a
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.l.m(r0)
            r0 = 0
            throw r0
    }

    public final com.apple.android.music.social.lightidentity.JoinSocialSessionModel f1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f50293f
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = (com.apple.android.music.social.lightidentity.JoinSocialSessionModel) r0
            return r0
    }

    @Override // androidx.fragment.app.DialogFragment
    public final int getTheme() {
            r0 = this;
            r0 = 2132083057(0x7f150171, float:1.9806246E38)
            return r0
    }

    public final void h1() {
            r3 = this;
            boolean r0 = r3.isAdded()
            if (r0 == 0) goto L20
            android.content.Context r0 = r3.getContext()
            if (r0 == 0) goto L20
            android.widget.Toast r1 = r3.f50292e
            if (r1 == 0) goto L13
            r1.cancel()
        L13:
            r1 = 2132019663(0x7f1409cf, float:1.9677667E38)
            r2 = 0
            android.widget.Toast r0 = android.widget.Toast.makeText(r0, r1, r2)
            r0.show()
            r3.f50292e = r0
        L20:
            return
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r8) {
            r7 = this;
            super.onCreate(r8)
            bb.a r3 = new bb.a
            r8 = 0
            r3.<init>(r7, r8)
            I.A0 r4 = new I.A0
            r8 = 3
            r4.<init>(r7, r8)
            bb.b r5 = new bb.b
            r8 = 0
            r5.<init>(r7, r8)
            java.lang.String r1 = "temp_photo_upload.png"
            r2 = 0
            r6 = 2
            r0 = r7
            Sb.s1 r7 = Sb.C2266q1.a(r0, r1, r2, r3, r4, r5, r6)
            r0.f50291d = r7
            return
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public android.view.View onCreateView(android.view.LayoutInflater r4, android.view.ViewGroup r5, android.os.Bundle r6) {
            r3 = this;
            r6 = 0
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r3.f1()
            android.os.Bundle r1 = r3.getArguments()
            java.util.Map r0 = r0.parseArguments(r1)
            q8.W2 r1 = androidx.databinding.g.f30585b
            r2 = 2131558995(0x7f0d0253, float:1.8743322E38)
            androidx.databinding.ViewDataBinding r4 = androidx.databinding.g.d(r4, r2, r5, r6, r1)
            q8.d5 r4 = (p338q8.AbstractC5855d5) r4
            java.lang.String r5 = "<set-?>"
            kotlin.jvm.internal.l.g(r4, r5)
            r3.f50288a = r4
            q8.d5 r4 = r3.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            java.lang.String r5 = r5.getUpsellTitle(r0)
            r4.r0(r5)
            q8.d5 r4 = r3.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            java.lang.String r5 = r5.getUpsellMessage()
            r4.q0(r5)
            q8.d5 r4 = r3.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            java.lang.String r5 = r5.getUpsellButtonLabel()
            r4.o0(r5)
            q8.d5 r4 = r3.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            int r5 = r5.getUpsellTopImage()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.s0(r5)
            q8.d5 r4 = r3.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            java.lang.String r5 = r5.getLoaderDisplayText()
            r4.p0(r5)
            q8.d5 r4 = r3.e1()
            bb.c r5 = new bb.c
            r5.<init>(r3, r6)
            android.widget.ImageView r4 = r4.f72119X
            r4.setOnClickListener(r5)
            com.apple.android.music.social.lightidentity.a$c r4 = new com.apple.android.music.social.lightidentity.a$c
            r4.<init>(r3)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r5 = r3.f1()
            r5.setCallbacks(r4)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r4 = r3.f1()
            boolean r4 = r4.checkForSelfIdentity()
            r5 = 0
            if (r4 == 0) goto Lc0
            androidx.lifecycle.C r4 = r3.getViewLifecycleOwner()
            java.lang.String r0 = "getViewLifecycleOwner(...)"
            kotlin.jvm.internal.l.f(r4, r0)
            androidx.lifecycle.x r4 = E.a.g(r4)
            Xj.c r0 = Nj.Y.f13596a
            Xj.b r0 = Xj.b.f26480b
            com.apple.android.music.social.lightidentity.a$a r1 = new com.apple.android.music.social.lightidentity.a$a
            r1.<init>(r3, r5)
            r2 = 2
            Nj.C1699g.c(r4, r0, r5, r1, r2)
            q8.d5 r4 = r3.e1()
            bb.d r0 = new bb.d
            r0.<init>(r3, r6)
            com.apple.android.music.common.views.CustomTextButton r4 = r4.f72122a0
            r4.setOnClickListener(r0)
        Lc0:
            q8.d5 r4 = r3.e1()
            com.apple.android.music.common.views.CustomTextView r4 = r4.f72126e0
            java.lang.String r0 = "subtitle"
            kotlin.jvm.internal.l.f(r4, r0)
            r0 = 12
            com.apple.android.music.utils.i1.q(r4, r5, r5, r6, r0)
            q8.d5 r3 = r3.e1()
            android.view.View r3 = r3.f30564d
            java.lang.String r4 = "getRoot(...)"
            kotlin.jvm.internal.l.f(r3, r4)
            return r3
    }

    @Override // androidx.fragment.app.ComponentCallbacksC2867o
    public final void onResume() {
            r3 = this;
            super.onResume()
            android.app.Dialog r0 = r3.getDialog()
            if (r0 == 0) goto L34
            r1 = 0
            r0.setCanceledOnTouchOutside(r1)
            android.view.Window r0 = r0.getWindow()
            if (r0 == 0) goto L34
            androidx.fragment.app.t r3 = r3.getActivity()
            boolean r3 = com.apple.android.music.utils.f1.j(r3)
            r2 = -1
            if (r3 == 0) goto L20
            r3 = -2
            goto L21
        L20:
            r3 = r2
        L21:
            r0.setLayout(r3, r2)
            r3 = 80
            r0.setGravity(r3)
            android.view.WindowManager$LayoutParams r3 = r0.getAttributes()
            r3.x = r1
            r3.y = r1
            r0.setAttributes(r3)
        L34:
            return
    }

    public final void showLoader(boolean r5) {
            r4 = this;
            q8.d5 r0 = r4.e1()
            r1 = 0
            r2 = 8
            if (r5 == 0) goto Lb
            r3 = r2
            goto Lc
        Lb:
            r3 = r1
        Lc:
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f72122a0
            r0.setVisibility(r3)
            q8.d5 r4 = r4.e1()
            if (r5 == 0) goto L18
            goto L19
        L18:
            r1 = r2
        L19:
            android.widget.LinearLayout r4 = r4.f72120Y
            r4.setVisibility(r1)
            return
    }
}
