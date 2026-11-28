package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/StartCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class StartCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f39027h = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$onCreateView$3$1", f = "StartCollabUpsellFragment.kt", l = {87}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f39028a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment f39029b;

        public a(com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.a> r2) {
                r0 = this;
                r0.f39029b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$a r1 = new com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$a
                com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment r0 = r0.f39029b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$a r0 = (com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f39028a
                com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment r2 = r4.f39029b
                r3 = 1
                if (r1 == 0) goto L17
                if (r1 != r3) goto Lf
                p020ai.r.b(r5)
                goto L29
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r5)
                throw r4
            L17:
                p020ai.r.b(r5)
                java.lang.String r5 = com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.f39027h
                q8.d5 r5 = r2.e1()
                r4.f39028a = r3
                java.lang.Object r4 = com.apple.android.music.common.views.G.e(r5, r4)
                if (r4 != r0) goto L29
                return r0
            L29:
                com.apple.android.medialibrary.library.MediaLibrary r4 = com.apple.android.medialibrary.library.a.d0()
                if (r4 == 0) goto L36
                com.apple.android.medialibrary.library.a r4 = (com.apple.android.medialibrary.library.a) r4
                boolean r4 = r4.isReady()
                goto L37
            L36:
                r4 = 0
            L37:
                r2.showLoader(r4)
                kotlin.Unit r4 = kotlin.Unit.f62964a
                return r4
        }
    }

    static {
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment> r1 = com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.class
            vi.d r0 = r0.b(r1)
            r0.i()
            java.lang.String r0 = r1.getName()
            java.lang.String r1 = ".IS_ORIENTATION_CHANGE"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.f39027h = r0
            return
    }

    public StartCollabUpsellFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // androidx.fragment.app.DialogFragment
    public final android.app.Dialog onCreateDialog(android.os.Bundle r2) {
            r1 = this;
            android.app.Dialog r2 = super.onCreateDialog(r2)
            java.lang.String r0 = "onCreateDialog(...)"
            kotlin.jvm.internal.l.f(r2, r0)
            com.apple.android.music.collection.mediaapi.fragment.j2 r0 = new com.apple.android.music.collection.mediaapi.fragment.j2
            r0.<init>(r1)
            r2.setOnKeyListener(r0)
            return r2
    }

    @Override // com.apple.android.music.social.lightidentity.a, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            android.view.View r5 = super.onCreateView(r5, r6, r7)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r6 = r4.f1()
            boolean r0 = r6 instanceof com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel
            if (r0 == 0) goto L14
            com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel r6 = (com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel) r6
            goto L15
        L14:
            r6 = 0
        L15:
            if (r6 == 0) goto L1a
            r6.checkUsersAge()
        L1a:
            if (r6 == 0) goto L34
            androidx.lifecycle.H r0 = r6.getStartCollabLiveData()
            if (r0 == 0) goto L34
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            U5.V r2 = new U5.V
            r3 = 4
            r2.<init>(r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
        L34:
            q8.d5 r0 = r4.e1()
            com.apple.android.music.common.views.CustomTextButton r0 = r0.f72122a0
            r1 = 0
            r0.setEnabled(r1)
            q8.d5 r0 = r4.e1()
            androidx.databinding.p r0 = r0.f72125d0
            java.lang.String r2 = "optionalViewstub"
            kotlin.jvm.internal.l.f(r0, r2)
            com.apple.android.music.collection.mediaapi.fragment.h2 r2 = new com.apple.android.music.collection.mediaapi.fragment.h2
            r2.<init>(r6, r4)
            android.view.ViewStub r3 = r0.f30594a
            if (r3 == 0) goto L54
            r0.f30597d = r2
        L54:
            boolean r2 = r0.a()
            if (r2 != 0) goto L7a
            android.view.ViewStub r2 = r0.f30594a
            if (r2 == 0) goto L64
            r3 = 2131558766(0x7f0d016e, float:1.8742857E38)
            r2.setLayoutResource(r3)
        L64:
            android.view.ViewStub r0 = r0.f30594a
            if (r0 == 0) goto L6b
            r0.inflate()
        L6b:
            q8.d5 r0 = r4.e1()
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r2 = r4.f1()
            java.lang.String r2 = r2.getUpsellWarningMessage()
            r0.t0(r2)
        L7a:
            r0 = 2131362466(0x7f0a02a2, float:1.8344713E38)
            android.view.View r0 = r5.findViewById(r0)
            r2 = 8
            r0.setVisibility(r2)
            if (r7 == 0) goto L92
            java.lang.String r0 = com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.f39027h
            boolean r7 = r7.getBoolean(r0)
            r0 = 1
            if (r7 != r0) goto L92
            r1 = r0
        L92:
            if (r6 == 0) goto Lab
            androidx.lifecycle.H r6 = r6.getInProgressLiveData()
            if (r6 == 0) goto Lab
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.i2 r0 = new com.apple.android.music.collection.mediaapi.fragment.i2
            r0.<init>(r1, r4)
            com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r0)
            r6.observe(r7, r4)
        Lab:
            return r5
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.ComponentCallbacksC2867o
    public final void onSaveInstanceState(android.os.Bundle r3) {
            r2 = this;
            java.lang.String r0 = "outState"
            kotlin.jvm.internal.l.g(r3, r0)
            super.onSaveInstanceState(r3)
            androidx.fragment.app.t r2 = r2.getActivity()
            r0 = 0
            if (r2 == 0) goto L17
            boolean r2 = r2.isChangingConfigurations()
            r1 = 1
            if (r2 != r1) goto L17
            r0 = r1
        L17:
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.StartCollabUpsellFragment.f39027h
            r3.putBoolean(r2, r0)
            return
    }
}
