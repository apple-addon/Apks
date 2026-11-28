package com.apple.android.music.collection.mediaapi.fragment;

import android.os.Bundle;
import android.view.View;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.player.viewmodel.EmojiBar;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;
import com.apple.android.music.utils.ExtensionsKt;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p731k8.C19754V;

/* JADX INFO: renamed from: com.apple.android.music.collection.mediaapi.fragment.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ViewOnClickListenerC11020s implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f40457a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f40458b;

    public /* synthetic */ ViewOnClickListenerC11020s(Object obj, int i10) {
        this.f40457a = i10;
        this.f40458b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f40458b;
        switch (this.f40457a) {
            case 0:
                JoinSocialSessionModel.INSTANCE.getClass();
                String str = JoinSocialSessionModel.KEY_UPSELL_API_RESULT;
                ApproveCollabUpsellFragment approveCollabUpsellFragment = (ApproveCollabUpsellFragment) obj;
                Bundle arguments = approveCollabUpsellFragment.getArguments();
                C19981l.m26522d(arguments);
                arguments.putBoolean("action_approve_collaborator", false);
                ApproveCollabUpsellViewModel approveCollabUpsellViewModel = approveCollabUpsellFragment.f39829h;
                arguments.putString("key_profile_id", approveCollabUpsellViewModel != null ? approveCollabUpsellViewModel.getInviteeSocialProfileId() : null);
                ExtensionsKt.m19317w(approveCollabUpsellFragment);
                Unit unit = Unit.f64582a;
                C19754V.m26291d(arguments, approveCollabUpsellFragment, str);
                break;
            default:
                ((EmojiBar) obj).onEmojiBarEmojiSelectedLiveData.postValue("MORE_EMOJIS_ICON");
                break;
        }
    }
}
