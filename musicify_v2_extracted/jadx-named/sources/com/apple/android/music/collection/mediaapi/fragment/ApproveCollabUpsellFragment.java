package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.databinding.C8878g;
import androidx.lifecycle.MutableLiveData;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.common.views.CustomTextButton;
import com.apple.android.music.mediaapi.models.SocialProfile;
import com.apple.android.music.social.lightidentity.C15221a;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import kotlin.Metadata;
import kotlin.jvm.internal.C19964F;
import kotlin.jvm.internal.C19981l;
import p067D1.C0770y;
import p829q8.AbstractC22007I1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m26487d2 = {"Lcom/apple/android/music/collection/mediaapi/fragment/ApproveCollabUpsellFragment;", "Lcom/apple/android/music/social/lightidentity/a;", "<init>", "()V", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class ApproveCollabUpsellFragment extends C15221a {

    /* JADX INFO: renamed from: j */
    public static final /* synthetic */ int f39828j = 0;

    /* JADX INFO: renamed from: h */
    public ApproveCollabUpsellViewModel f39829h;

    @Override // com.apple.android.music.social.lightidentity.C15221a, androidx.fragment.app.ComponentCallbacksC9028o
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        MutableLiveData<Boolean> refreshLiveData;
        C19981l.m26525g(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        showLoader(true);
        JoinSocialSessionModel joinSocialSessionModelM19160f1 = m19160f1();
        C19981l.m26523e(joinSocialSessionModelM19160f1, "null cannot be cast to non-null type com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel");
        this.f39829h = (ApproveCollabUpsellViewModel) joinSocialSessionModelM19160f1;
        ViewStub viewStub = (ViewStub) viewOnCreateView.findViewById(R.id.insert_dynamic_interactive_view);
        final C19964F c19964f = new C19964F();
        viewStub.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.apple.android.music.collection.mediaapi.fragment.q
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [T, androidx.databinding.ViewDataBinding] */
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub2, View view) {
                SocialProfile socialProfile;
                SocialProfile socialProfile2;
                ?? M11712a = C8878g.m11712a(view);
                C19964F c19964f2 = c19964f;
                c19964f2.f64587a = M11712a;
                AbstractC22007I1 abstractC22007I1 = (AbstractC22007I1) M11712a;
                ApproveCollabUpsellFragment approveCollabUpsellFragment = this;
                String imageUrl = null;
                if (abstractC22007I1 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f39829h;
                    abstractC22007I1.setTitle((approveCollabUpsellViewModel == null || (socialProfile2 = approveCollabUpsellViewModel.getSocialProfile()) == null) ? null : socialProfile2.getTitle());
                }
                AbstractC22007I1 abstractC22007I2 = (AbstractC22007I1) c19964f2.f64587a;
                if (abstractC22007I2 != null) {
                    ApproveCollabUpsellViewModel approveCollabUpsellViewModel2 = approveCollabUpsellFragment.f39829h;
                    if (approveCollabUpsellViewModel2 != null && (socialProfile = approveCollabUpsellViewModel2.getSocialProfile()) != null) {
                        imageUrl = socialProfile.getImageUrl();
                    }
                    abstractC22007I2.setImageUrl(imageUrl);
                }
            }
        });
        ApproveCollabUpsellViewModel approveCollabUpsellViewModel = this.f39829h;
        if (approveCollabUpsellViewModel != null && (refreshLiveData = approveCollabUpsellViewModel.getRefreshLiveData()) != null) {
            refreshLiveData.observe(getViewLifecycleOwner(), new ApproveCollabUpsellFragment$sam$androidx_lifecycle_Observer$0(new C0770y(this, 1, c19964f)));
        }
        viewStub.setLayoutResource(R.layout.collab_upsell_insert_approve_collaborator);
        viewStub.inflate();
        viewOnCreateView.findViewById(R.id.connecting_loader).setVisibility(8);
        ((CustomTextButton) viewOnCreateView.findViewById(R.id.approve_btn)).setOnClickListener(new ViewOnClickListenerC11017r(this, 0));
        ((CustomTextButton) viewOnCreateView.findViewById(R.id.decline_btn)).setOnClickListener(new ViewOnClickListenerC11020s(this, 0));
        return viewOnCreateView;
    }
}
