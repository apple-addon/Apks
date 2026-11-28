package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/JoinCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class JoinCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.lang.String f38758h = null;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$onCreateView$2$1", f = "JoinCollabUpsellFragment.kt", l = {65}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p308oi.p<Nj.G, kotlin.coroutines.Continuation<? super kotlin.Unit>, java.lang.Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f38759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment f38760b;

        public a(com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment r1, kotlin.coroutines.Continuation<? super com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.a> r2) {
                r0 = this;
                r0.f38760b = r1
                r1 = 2
                r0.<init>(r1, r2)
                return
        }

        @Override // p150gi.a
        public final kotlin.coroutines.Continuation<kotlin.Unit> create(java.lang.Object r1, kotlin.coroutines.Continuation<?> r2) {
                r0 = this;
                com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$a r1 = new com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$a
                com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment r0 = r0.f38760b
                r1.<init>(r0, r2)
                return r1
        }

        @Override // p308oi.p
        public final java.lang.Object invoke(Nj.G r1, kotlin.coroutines.Continuation<? super kotlin.Unit> r2) {
                r0 = this;
                Nj.G r1 = (Nj.G) r1
                kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                kotlin.coroutines.Continuation r0 = r0.create(r1, r2)
                com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$a r0 = (com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.a) r0
                kotlin.Unit r1 = kotlin.Unit.f62964a
                java.lang.Object r0 = r0.invokeSuspend(r1)
                return r0
        }

        @Override // p150gi.a
        public final java.lang.Object invokeSuspend(java.lang.Object r5) {
                r4 = this;
                fi.a r0 = p129fi.a.COROUTINE_SUSPENDED
                int r1 = r4.f38759a
                com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment r2 = r4.f38760b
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
                java.lang.String r5 = com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.f38758h
                q8.d5 r5 = r2.e1()
                r4.f38759a = r3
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
            java.lang.Class<com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment> r0 = com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.class
            java.lang.String r0 = r0.getName()
            java.lang.String r1 = ".IS_ORIENTATION_CHANGE"
            java.lang.String r0 = r0.concat(r1)
            com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.f38758h = r0
            return
    }

    public JoinCollabUpsellFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.social.lightidentity.a
    public final void d1(android.view.View r1, com.apple.android.music.mediaapi.models.SocialProfile r2) {
            r0 = this;
            super.d1(r1, r2)
            android.view.View r1 = r0.getView()
            if (r1 == 0) goto L21
            if (r2 == 0) goto Le
            r2.getTitle()
        Le:
            androidx.databinding.ViewDataBinding r1 = androidx.databinding.g.c(r1)
            q8.d5 r1 = (p338q8.AbstractC5855d5) r1
            if (r1 == 0) goto L21
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r0 = r0.f1()
            java.lang.String r0 = r0.getUpsellMessage()
            r1.q0(r0)
        L21:
            return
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
            if (r6 == 0) goto L2f
            androidx.lifecycle.H r0 = r6.getJoinCollabLiveData()
            if (r0 == 0) goto L2f
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            S.o1 r2 = new S.o1
            r3 = 5
            r2.<init>(r4, r3)
            com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0 r3 = new com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0
            r3.<init>(r2)
            r0.observe(r1, r3)
        L2f:
            r0 = 0
            if (r7 == 0) goto L3c
            java.lang.String r1 = com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.f38758h
            boolean r7 = r7.getBoolean(r1)
            r1 = 1
            if (r7 != r1) goto L3c
            r0 = r1
        L3c:
            if (r6 == 0) goto L55
            androidx.lifecycle.H r6 = r6.getInProgressLiveData()
            if (r6 == 0) goto L55
            androidx.lifecycle.C r7 = r4.getViewLifecycleOwner()
            com.apple.android.music.collection.mediaapi.fragment.J r1 = new com.apple.android.music.collection.mediaapi.fragment.J
            r1.<init>(r0, r4)
            com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0 r4 = new com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment$sam$androidx_lifecycle_Observer$0
            r4.<init>(r1)
            r6.observe(r7, r4)
        L55:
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
            java.lang.String r2 = com.apple.android.music.collection.mediaapi.fragment.JoinCollabUpsellFragment.f38758h
            r3.putBoolean(r2, r0)
            return
    }
}
