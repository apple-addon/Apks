package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.collection.mediaapi.controller.PlaylistPageController;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39273b;

    public /* synthetic */ r(Object obj, int i10) {
        this.f39272a = i10;
        this.f39273b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39273b;
        switch (this.f39272a) {
            case 0:
                JoinSocialSessionModel.INSTANCE.getClass();
                String str = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                ApproveCollabUpsellFragment approveCollabUpsellFragment = (ApproveCollabUpsellFragment) obj;
                Bundle arguments = approveCollabUpsellFragment.getArguments();
                kotlin.jvm.internal.l.d(arguments);
                arguments.putBoolean("action_approve_collaborator", true);
                ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f38658h;
                arguments.putString("key_profile_id", approveCollabUpsellViewModel != null ? approveCollabUpsellViewModel.getInviteeSocialProfileId() : null);
                ExtensionsKt.w(approveCollabUpsellFragment);
                Unit unit = Unit.f62964a;
                p221k8.V.d(arguments, approveCollabUpsellFragment, str);
                break;
            default:
                PlaylistPageController.addFooterModel$lambda$111$lambda$110$lambda$109$lambda$108((PlaylistPageController) obj, view);
                break;
        }
    }
}
