package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC3317s implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39279a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39280b;

    public /* synthetic */ ViewOnClickListenerC3317s(Object obj, int i10) {
        this.f39279a = i10;
        this.f39280b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f39280b;
        switch (this.f39279a) {
            case 0:
                JoinSocialSessionModel.INSTANCE.getClass();
                String str = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                ApproveCollabUpsellFragment approveCollabUpsellFragment = (ApproveCollabUpsellFragment) obj;
                Bundle arguments = approveCollabUpsellFragment.getArguments();
                kotlin.jvm.internal.l.d(arguments);
                arguments.putBoolean("action_approve_collaborator", false);
                ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f38658h;
                arguments.putString("key_profile_id", approveCollabUpsellViewModel != null ? approveCollabUpsellViewModel.getInviteeSocialProfileId() : null);
                ExtensionsKt.w(approveCollabUpsellFragment);
                Unit unit = Unit.f62964a;
                p221k8.V.d(arguments, approveCollabUpsellFragment, str);
                break;
            default:
                ((EmojiBar) obj).onEmojiBarEmojiSelectedLiveData.postValue("MORE_EMOJIS_ICON");
                break;
        }
    }
}
