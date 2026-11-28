package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ApproveCollabUpsellFragment extends com.apple.android.music.social.lightidentity.a {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ int f38657j = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ApproveCollabUpsellViewModel f38658h;

    @Override // com.apple.android.music.social.lightidentity.a, androidx.fragment.app.ComponentCallbacksC2867o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        MutableLiveData<Boolean> refreshLiveData;
        kotlin.jvm.internal.l.g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        showLoader(true);
        JoinSocialSessionModel joinSocialSessionModelF1 = f1();
        kotlin.jvm.internal.l.e(joinSocialSessionModelF1, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel");
        this.f38658h = (ApproveCollabUpsellViewModel) joinSocialSessionModelF1;
        ViewStub viewStub = (ViewStub) viewOnCreateView.findViewById(R.id.insert_dynamic_interactive_view);
        final kotlin.jvm.internal.F f10 = new kotlin.jvm.internal.F();
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.q
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.databinding.ViewDataBinding] */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                SocialProfile socialProfile;
                SocialProfile socialProfile2;
                ?? A2 = androidx.databinding.g.a(view);
                kotlin.jvm.internal.F f11 = f10;
                f11.f62969a = A2;
                p338q8.I1 i10 = (p338q8.I1) A2;
                ApproveCollabUpsellFragment approveCollabUpsellFragment = this;
                String imageUrl = null;
                if (i10 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f38658h;
                    i10.setTitle((approveCollabUpsellViewModel == null || (socialProfile2 = approveCollabUpsellViewModel.getSocialProfile()) == null) ? null : socialProfile2.getTitle());
                }
                p338q8.I1 i11 = (p338q8.I1) f11.f62969a;
                if (i11 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel2 = approveCollabUpsellFragment.f38658h;
                    if (approveCollabUpsellViewModel2 != null && (socialProfile = approveCollabUpsellViewModel2.getSocialProfile()) != null) {
                        imageUrl = socialProfile.getImageUrl();
                    }
                    i11.setImageUrl(imageUrl);
                }
            }
        });
        ApproveCollabUpsellViewModel approveCollabUpsellViewModel = this.f38658h;
        if (approveCollabUpsellViewModel != null && (refreshLiveData = approveCollabUpsellViewModel.getRefreshLiveData()) != null) {
            refreshLiveData.observe(getViewLifecycleOwner(), new ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new D1.y(this, 1, f10)));
        }
        viewStub.setLayoutResource(R.layout.collab_upsell_insert_approve_collaborator);
        viewStub.inflate();
        viewOnCreateView.findViewById(R.id.connecting_loader).setVisibility(8);
        ((CustomTextButton) viewOnCreateView.findViewById(R.id.approve_btn)).setOnClickListener(new r(this, 0));
        ((CustomTextButton) viewOnCreateView.findViewById(R.id.decline_btn)).setOnClickListener(new ViewOnClickListenerC3317s(this, 0));
        return viewOnCreateView;
    }
}
