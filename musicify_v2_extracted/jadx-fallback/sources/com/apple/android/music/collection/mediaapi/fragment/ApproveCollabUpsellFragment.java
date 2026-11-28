package com.apple.android.music.collection.mediaapi.fragment;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f38657j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel f38658h;

    public ApproveCollabUpsellFragment() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.social.lightidentity.a, androidx.fragment.app.ComponentCallbacksC2867o
    public final android.view.View onCreateView(android.view.LayoutInflater r5, android.view.ViewGroup r6, android.os.Bundle r7) {
            r4 = this;
            java.lang.String r0 = "inflater"
            kotlin.jvm.internal.l.g(r5, r0)
            android.view.View r5 = super.onCreateView(r5, r6, r7)
            r6 = 1
            r4.showLoader(r6)
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel r6 = r4.f1()
            java.lang.String r7 = "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel"
            kotlin.jvm.internal.l.e(r6, r7)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r6 = (com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel) r6
            r4.f38658h = r6
            r6 = 2131363474(0x7f0a0692, float:1.8346758E38)
            android.view.View r6 = r5.findViewById(r6)
            android.view.ViewStub r6 = (android.view.ViewStub) r6
            kotlin.jvm.internal.F r7 = new kotlin.jvm.internal.F
            r7.<init>()
            com.apple.android.music.collection.mediaapi.fragment.q r0 = new com.apple.android.music.collection.mediaapi.fragment.q
            r0.<init>(r7, r4)
            r6.setOnInflateListener(r0)
            com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel r0 = r4.f38658h
            if (r0 == 0) goto L4c
            androidx.lifecycle.MutableLiveData r0 = r0.getRefreshLiveData()
            if (r0 == 0) goto L4c
            androidx.lifecycle.C r1 = r4.getViewLifecycleOwner()
            D1.y r2 = new D1.y
            r3 = 1
            r2.<init>(r4, r3, r7)
            com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0 r7 = new com.apple.android.music.collection.mediaapi.fragment.ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0
            r7.<init>(r2)
            r0.observe(r1, r7)
        L4c:
            r7 = 2131558765(0x7f0d016d, float:1.8742855E38)
            r6.setLayoutResource(r7)
            r6.inflate()
            r6 = 2131362466(0x7f0a02a2, float:1.8344713E38)
            android.view.View r6 = r5.findViewById(r6)
            r7 = 8
            r6.setVisibility(r7)
            r6 = 2131362013(0x7f0a00dd, float:1.8343795E38)
            android.view.View r6 = r5.findViewById(r6)
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            com.apple.android.music.collection.mediaapi.fragment.r r7 = new com.apple.android.music.collection.mediaapi.fragment.r
            r0 = 0
            r7.<init>(r4, r0)
            r6.setOnClickListener(r7)
            r6 = 2131362529(0x7f0a02e1, float:1.8344841E38)
            android.view.View r6 = r5.findViewById(r6)
            com.apple.android.music.common.views.CustomTextButton r6 = (com.apple.android.music.common.views.CustomTextButton) r6
            com.apple.android.music.collection.mediaapi.fragment.s r7 = new com.apple.android.music.collection.mediaapi.fragment.s
            r7.<init>(r4, r0)
            r6.setOnClickListener(r7)
            return r5
    }
}
