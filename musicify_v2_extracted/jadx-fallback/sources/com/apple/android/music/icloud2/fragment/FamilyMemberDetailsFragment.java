package com.apple.android.music.icloud2.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\b²\u0006\f\u0010\u0005\u001a\u00020\u00048\nX\u008a\u0084\u0002²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002"}, d2 = {"Lcom/apple/android/music/icloud2/fragment/FamilyMemberDetailsFragment;", "Lb9/Z;", "<init>", "()V", "Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$c;", "state", "", "finished", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class FamilyMemberDetailsFragment extends p033b9.Z {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f43384e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.lifecycle.d0 f43385d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$ScreenContent$1$1", f = "FamilyMemberDetailsFragment.kt", l = {}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment f43386a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p506z0.InterfaceC7000t0 f43387b;

        public a(com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1, p506z0.InterfaceC7000t0 r2, kotlin.coroutines.Continuation r3) {
                r0 = this;
                r0.f43386a = r1
                r0.f43387b = r2
                r1 = 2
                r0.<init>(r1, r3)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r2, kotlin.coroutines.Continuation<?> r3) {
                r1 = this;
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a r2 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a
                z0.t0 r0 = r1.f43387b
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1 = r1.f43386a
                r2.<init>(r1, r0, r3)
                return r2
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a r0 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r2) {
                r1 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                p020ai.r.b(r2)
                z0.t0 r2 = r1.f43387b
                int r0 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
                java.lang.Object r2 = r2.getValue()
                java.lang.Boolean r2 = (java.lang.Boolean) r2
                boolean r2 = r2.booleanValue()
                if (r2 == 0) goto L1a
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1 = r1.f43386a
                r1.finish()
            L1a:
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class b extends kotlin.jvm.internal.C5267k implements p308oi.p<com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.d, java.lang.Boolean, kotlin.Unit> {
        @Override // p308oi.p
        public final kotlin.Unit invoke(com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.d r2, java.lang.Boolean r3) {
                r1 = this;
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$d r2 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.d) r2
                java.lang.Boolean r3 = (java.lang.Boolean) r3
                boolean r3 = r3.booleanValue()
                java.lang.String r0 = "p0"
                kotlin.jvm.internal.l.g(r2, r0)
                java.lang.Object r1 = r1.receiver
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r1
                int r0 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = r1.x1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r1 = r1.t1()
                r0.setToggle(r1, r2, r3)
                kotlin.Unit r1 = kotlin.Unit.f62964a
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c extends kotlin.jvm.internal.C5267k implements p308oi.l<com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b, kotlin.Unit> {
        @Override // p308oi.l
        public final kotlin.Unit invoke(com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b r14) {
                r13 = this;
                r0 = 1
                r1 = 3
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r14 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b) r14
                java.lang.String r2 = "p0"
                kotlin.jvm.internal.l.g(r14, r2)
                java.lang.Object r13 = r13.receiver
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r13 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r13
                int r2 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
                r13.getClass()
                int[] r2 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.e.f43388a
                int r3 = r14.ordinal()
                r2 = r2[r3]
                r3 = 6
                r4 = 0
                r5 = 2132017813(0x7f140295, float:1.9673915E38)
                java.lang.String r6 = "getString(...)"
                if (r2 == r0) goto Lbf
                r7 = 2
                if (r2 == r7) goto L79
                if (r2 == r1) goto L36
                r0 = 4
                if (r2 == r0) goto L129
                r0 = 5
                if (r2 != r0) goto L30
                goto L129
            L30:
                ai.n r13 = new ai.n
                r13.<init>()
                throw r13
            L36:
                r2 = r0
                com.apple.android.music.ui.modal.V r0 = new com.apple.android.music.ui.modal.V
                r1 = 2132018498(0x7f140542, float:1.9675304E38)
                java.lang.String r1 = r13.getString(r1)
                r7 = 2132018497(0x7f140541, float:1.9675302E38)
                java.lang.String r7 = r13.getString(r7)
                com.apple.android.music.ui.modal.V$b r8 = new com.apple.android.music.ui.modal.V$b
                java.lang.String r5 = r13.getString(r5)
                kotlin.jvm.internal.l.f(r5, r6)
                r8.<init>(r5, r4, r3)
                com.apple.android.music.ui.modal.V$b r3 = new com.apple.android.music.ui.modal.V$b
                r4 = 2132018496(0x7f140540, float:1.96753E38)
                java.lang.String r4 = r13.getString(r4)
                kotlin.jvm.internal.l.f(r4, r6)
                R5.a r5 = new R5.a
                r5.<init>(r13, r2, r14)
                r3.<init>(r4, r2, r5)
                com.apple.android.music.ui.modal.V$b[] r2 = new com.apple.android.music.ui.modal.V.b[]{r8, r3}
                java.util.List r3 = p042bi.o.t(r2)
                r4 = 0
                r5 = 56
                r2 = r7
                r0.<init>(r1, r2, r3, r4, r5)
                r4 = r0
                goto L129
            L79:
                r2 = r0
                r0 = r1
                com.apple.android.music.ui.modal.V r1 = new com.apple.android.music.ui.modal.V
                r7 = 2132018517(0x7f140555, float:1.9675343E38)
                java.lang.String r7 = r13.getString(r7)
                r8 = 2132018516(0x7f140554, float:1.967534E38)
                java.lang.String r8 = r13.getString(r8)
                com.apple.android.music.ui.modal.V$b r9 = new com.apple.android.music.ui.modal.V$b
                r10 = 2132018515(0x7f140553, float:1.9675339E38)
                java.lang.String r10 = r13.getString(r10)
                kotlin.jvm.internal.l.f(r10, r6)
                Gj.m r11 = new Gj.m
                r11.<init>(r13, r0, r14)
                r9.<init>(r10, r2, r11)
                com.apple.android.music.ui.modal.V$b r0 = new com.apple.android.music.ui.modal.V$b
                java.lang.String r2 = r13.getString(r5)
                kotlin.jvm.internal.l.f(r2, r6)
                r0.<init>(r2, r4, r3)
                com.apple.android.music.ui.modal.V$b[] r0 = new com.apple.android.music.ui.modal.V.b[]{r9, r0}
                java.util.List r4 = p042bi.o.t(r0)
                com.apple.android.music.ui.modal.V$a r5 = com.apple.android.music.ui.modal.V.a.HORIZONTAL
                r6 = 48
                r2 = r7
                r3 = r8
                r1.<init>(r2, r3, r4, r5, r6)
                r4 = r1
                goto L129
            Lbf:
                r12 = r1
                r1 = r0
                r0 = r12
                com.apple.android.music.ui.modal.V r2 = new com.apple.android.music.ui.modal.V
                r7 = 2132018503(0x7f140547, float:1.9675314E38)
                java.lang.String r7 = r13.getString(r7)
                android.os.Bundle r8 = r13.getArguments()
                if (r8 == 0) goto Ld8
                java.lang.String r9 = "key_family_member_details"
                java.io.Serializable r8 = r8.getSerializable(r9)
                goto Ld9
            Ld8:
                r8 = r4
            Ld9:
                boolean r9 = r8 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
                if (r9 == 0) goto Le0
                com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r8 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r8
                goto Le1
            Le0:
                r8 = r4
            Le1:
                if (r8 == 0) goto Le8
                java.lang.String r8 = r8.getFirstName()
                goto Le9
            Le8:
                r8 = r4
            Le9:
                if (r8 != 0) goto Led
                java.lang.String r8 = ""
            Led:
                java.lang.Object[] r8 = new java.lang.Object[]{r8}
                r9 = 2132018502(0x7f140546, float:1.9675312E38)
                java.lang.String r8 = r13.getString(r9, r8)
                com.apple.android.music.ui.modal.V$b r9 = new com.apple.android.music.ui.modal.V$b
                java.lang.String r5 = r13.getString(r5)
                kotlin.jvm.internal.l.f(r5, r6)
                r9.<init>(r5, r4, r3)
                com.apple.android.music.ui.modal.V$b r3 = new com.apple.android.music.ui.modal.V$b
                r4 = 2132018501(0x7f140545, float:1.967531E38)
                java.lang.String r4 = r13.getString(r4)
                kotlin.jvm.internal.l.f(r4, r6)
                Ck.E r5 = new Ck.E
                r5.<init>(r13, r0, r14)
                r3.<init>(r4, r1, r5)
                com.apple.android.music.ui.modal.V$b[] r0 = new com.apple.android.music.ui.modal.V.b[]{r9, r3}
                java.util.List r5 = p042bi.o.t(r0)
                r6 = 0
                r3 = r7
                r7 = 56
                r4 = r8
                r2.<init>(r3, r4, r5, r6, r7)
                r4 = r2
            L129:
                if (r4 != 0) goto L137
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = r13.x1()
                com.apple.android.music.common.viewmodel.FamilyViewModel r13 = r13.t1()
                r0.performAction(r13, r14)
                goto L13a
            L137:
                r13.showAlertDialog(r4)
            L13a:
                kotlin.Unit r13 = kotlin.Unit.f62964a
                return r13
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class d extends kotlin.jvm.internal.C5267k implements p308oi.a<kotlin.Unit> {
        @Override // p308oi.a
        public final kotlin.Unit invoke() {
                r4 = this;
                java.lang.Object r4 = r4.receiver
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r4 = (com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment) r4
                int r0 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f43384e
                com.apple.android.music.common.viewmodel.FamilyViewModel r0 = r4.t1()
                java.lang.String r0 = r0.getBAG_VALUE_CHILDTRANSFER_LEARN_MORE()
                android.content.Intent r1 = new android.content.Intent
                android.content.Context r2 = r4.requireContext()
                java.lang.Class<com.apple.android.music.common.activity.StaticHtmlActivity> r3 = com.apple.android.music.common.activity.StaticHtmlActivity.class
                r1.<init>(r2, r3)
                java.lang.String r2 = "settings_detail_page_type"
                r1.putExtra(r2, r0)
                java.lang.String r2 = "key_webview_url"
                r1.putExtra(r2, r0)
                r4.startActivity(r1)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f43388a = null;

        static {
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b[] r0 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r1 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.REMOVE_FROM_FAMILY     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r1 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.STOP_SHARING     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r1 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.LEAVE_FAMILY     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r1 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.REMOVE_INVITE     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$b r1 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.b.RESEND_INVITE     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.e.f43388a = r0
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends kotlin.jvm.internal.n implements p308oi.a<androidx.fragment.app.ComponentCallbacksC2867o> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment f43389a;

        public f(com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1) {
                r0 = this;
                r0.f43389a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.fragment.app.ComponentCallbacksC2867o invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r0 = r0.f43389a
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class g extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.g0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f f43390a;

        public g(com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.f r1) {
                r0 = this;
                r0.f43390a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.g0 invoke() {
                r0 = this;
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$f r0 = r0.f43390a
                java.lang.Object r0 = r0.invoke()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class h extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.f0> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43391a;

        public h(p020ai.k r1) {
                r0 = this;
                r0.f43391a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.f0 invoke() {
                r0 = this;
                java.lang.Object r0 = r0.f43391a
                java.lang.Object r0 = r0.getValue()
                androidx.lifecycle.g0 r0 = (androidx.lifecycle.g0) r0
                androidx.lifecycle.f0 r0 = r0.getViewModelStore()
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class i extends kotlin.jvm.internal.n implements p308oi.a<p374s3.a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43392a;

        public i(p020ai.k r1) {
                r0 = this;
                r0.f43392a = r1
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final p374s3.a invoke() {
                r1 = this;
                java.lang.Object r1 = r1.f43392a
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
    public static final class j extends kotlin.jvm.internal.n implements p308oi.a<androidx.lifecycle.e0.c> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment f43393a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ java.lang.Object f43394b;

        public j(com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r1, p020ai.k r2) {
                r0 = this;
                r0.f43393a = r1
                r0.f43394b = r2
                r1 = 0
                r0.<init>(r1)
                return
        }

        @Override // p308oi.a
        public final androidx.lifecycle.e0.c invoke() {
                r2 = this;
                java.lang.Object r0 = r2.f43394b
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
                com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment r2 = r2.f43393a
                androidx.lifecycle.e0$c r2 = r2.getDefaultViewModelProviderFactory()
                java.lang.String r0 = "defaultViewModelProviderFactory"
                kotlin.jvm.internal.l.f(r2, r0)
                return r2
        }
    }

    public FamilyMemberDetailsFragment() {
            r5 = this;
            r5.<init>()
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$f r0 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$f
            r0.<init>(r5)
            ai.m r1 = p020ai.m.NONE
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$g r2 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$g
            r2.<init>(r0)
            ai.k r0 = p020ai.l.a(r1, r2)
            kotlin.jvm.internal.H r1 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel> r2 = com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.class
            vi.d r1 = r1.b(r2)
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$h r2 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$h
            r2.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$i r3 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$i
            r3.<init>(r0)
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$j r4 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$j
            r4.<init>(r5, r0)
            androidx.lifecycle.d0 r0 = androidx.fragment.app.a0.a(r5, r1, r2, r3, r4)
            r5.f43385d = r0
            return
    }

    @Override // com.apple.android.music.common.fragment.C3464a
    public final void e1() {
            r0 = this;
            return
    }

    @Override // com.apple.android.music.common.BaseActivityFragment, com.apple.android.music.common.fragment.C3464a, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onCreate(android.os.Bundle r1) {
            r0 = this;
            super.onCreate(r1)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r1 = r0.x1()
            android.os.Bundle r0 = r0.getArguments()
            r1.initialize(r0)
            return
    }

    @Override // p033b9.Z
    public final void s1(p506z0.InterfaceC6988n r16, int r17) {
            r15 = this;
            r9 = r16
            r0 = 722516738(0x2b10bb02, float:5.14186E-13)
            r9.P(r0)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = r15.x1()
            Qj.x0 r0 = r0.getState()
            z0.t0 r12 = p333q3.b.c(r0, r9)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = r15.x1()
            Qj.x0 r0 = r0.getFinished()
            z0.t0 r0 = p333q3.b.c(r0, r9)
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r1.booleanValue()
            r3 = -1408771488(0xffffffffac07da60, float:-1.9305876E-12)
            r9.P(r3)
            boolean r3 = r9.O(r0)
            boolean r4 = r9.C(r15)
            r3 = r3 | r4
            java.lang.Object r4 = r9.A()
            z0.n$a$a r5 = p506z0.InterfaceC6988n.a.f86081a
            r13 = 0
            if (r3 != 0) goto L43
            if (r4 != r5) goto L4b
        L43:
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a r4 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$a
            r4.<init>(r15, r0, r13)
            r9.t(r4)
        L4b:
            oi.p r4 = (p308oi.p) r4
            r9.J()
            p506z0.V.g(r1, r4, r9)
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.c) r0
            java.util.List<com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e> r0 = r0.f43518a
            r1 = -1408763369(0xffffffffac07fa17, float:-1.9323482E-12)
            r9.P(r1)
            boolean r0 = r9.O(r0)
            java.lang.Object r1 = r9.A()
            if (r0 != 0) goto L6d
            if (r1 != r5) goto Lac
        L6d:
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r7 = r15.x1()
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.c) r0
            java.util.List<com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$e> r8 = r0.f43518a
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$b r0 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$b
            java.lang.String r5 = "onToggleChanged(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberToggle;Z)V"
            r6 = 0
            r1 = 2
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment> r3 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.class
            java.lang.String r4 = "onToggleChanged"
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r10 = r0
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$c r0 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$c
            java.lang.String r5 = "confirmAction(Lcom/apple/android/music/icloud2/model/FamilyMemberDetailsViewModel$MemberAction;)V"
            r6 = 0
            r1 = 1
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment> r3 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.class
            java.lang.String r4 = "confirmAction"
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r11 = r0
            com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$d r0 = new com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment$d
            java.lang.String r5 = "showChildTransferLearnMore()V"
            r6 = 0
            r1 = 0
            java.lang.Class<com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment> r3 = com.apple.android.music.icloud2.fragment.FamilyMemberDetailsFragment.class
            java.lang.String r4 = "showChildTransferLearnMore"
            r2 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.util.List r1 = r7.getPreferenceItems(r8, r10, r11, r0)
            r9.t(r1)
        Lac:
            r0 = r1
            java.util.List r0 = (java.util.List) r0
            r9.J()
            O0.i$a r1 = O0.i.a.f14365a
            r3 = 1065353216(0x3f800000, float:1.0)
            O0.i r1 = S.C2062f1.d(r1, r3)
            O0.e r3 = O0.c.a.f14339a
            r14 = 0
            m1.a0 r3 = S.C2076l.d(r3, r14)
            long r4 = r9.m()
            int r4 = java.lang.Long.hashCode(r4)
            z0.J0 r5 = r9.q()
            O0.i r1 = O0.h.c(r1, r9)
            o1.g$a r6 = p291o1.InterfaceC5563g.f66765I
            r6.getClass()
            o1.E$a r6 = p291o1.InterfaceC5563g.a.f66767b
            z0.c r7 = r9.k()
            if (r7 == 0) goto L174
            r9.G()
            boolean r7 = r9.g()
            if (r7 == 0) goto Leb
            r9.H(r6)
            goto Lee
        Leb:
            r9.r()
        Lee:
            o1.g$a$c r6 = p291o1.InterfaceC5563g.a.f66771f
            p506z0.H1.c(r3, r6, r9)
            o1.g$a$e r3 = p291o1.InterfaceC5563g.a.f66770e
            p506z0.H1.c(r5, r3, r9)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r4)
            o1.g$a$b r4 = p291o1.InterfaceC5563g.a.f66772g
            p506z0.H1.a(r9, r3, r4)
            o1.g$a$a r3 = p291o1.InterfaceC5563g.a.f66773h
            p506z0.H1.b(r9, r3)
            o1.g$a$d r3 = p291o1.InterfaceC5563g.a.f66769d
            p506z0.H1.c(r1, r3, r9)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r1 = r15.x1()
            ja.E0 r1 = r1.getSettingsManager()
            android.os.Bundle r3 = r15.getArguments()
            if (r3 == 0) goto L120
            java.lang.String r4 = "key_family_member_details"
            java.io.Serializable r3 = r3.getSerializable(r4)
            goto L121
        L120:
            r3 = r13
        L121:
            boolean r4 = r3 instanceof com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember
            if (r4 == 0) goto L128
            com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember r3 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudFamilyMember) r3
            goto L129
        L128:
            r3 = r13
        L129:
            if (r3 == 0) goto L13d
            lb.b r2 = D1.v.e()
            com.apple.android.music.storeapi.stores.interfaces.AccountStoreInterface r2 = r2.a()
            boolean r2 = r2.shouldSwapNameOrder()
            java.lang.String r2 = p055c9.c.a(r3, r2)
        L13b:
            r4 = r2
            goto L14a
        L13d:
            r3 = 2132017528(0x7f140178, float:1.9673337E38)
            java.lang.String r2 = r15.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.l.f(r2, r3)
            goto L13b
        L14a:
            r7 = 0
            r8 = 0
            r2 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r10 = 0
            r11 = 492(0x1ec, float:6.9E-43)
            Sb.C2253o2.a(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            r0 = -532466830(0xffffffffe0433372, float:-5.6262846E19)
            r9.P(r0)
            java.lang.Object r0 = r12.getValue()
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel$c r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel.c) r0
            boolean r0 = r0.f43519b
            if (r0 == 0) goto L16a
            r0 = 1
            Sb.E1.a(r13, r9, r14, r0)
        L16a:
            r9.J()
            r9.u()
            r9.J()
            return
        L174:
            Nj.K.g()
            throw r13
    }

    @Override // p033b9.Z
    public final void u1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = r1.x1()
            r0.onRequestFailed()
            super.u1(r2)
            return
    }

    @Override // p033b9.Z
    public final void v1(com.apple.android.music.common.viewmodel.a r2) {
            r1 = this;
            java.lang.String r0 = "error"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r1 = r1.x1()
            r1.onRequestFailed()
            r2.toString()
            return
    }

    public final com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel x1() {
            r0 = this;
            androidx.lifecycle.d0 r0 = r0.f43385d
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel r0 = (com.apple.android.music.icloud2.model.FamilyMemberDetailsViewModel) r0
            return r0
    }
}
