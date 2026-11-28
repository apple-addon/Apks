package p035bb;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.e0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.shareplay.SharePlayJoinSessionModel;
import com.apple.android.music.social.lightidentity.EditProfileModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class i extends e0.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Bundle f35613e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Bundle bundle) {
        super(AppleMusicApplication.a.c());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        this.f35613e = bundle;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.e0.a, androidx.lifecycle.e0.d, androidx.lifecycle.e0.c
    public final <T extends b0> T a(Class<T> cls) {
        Class<T> cls2;
        String string;
        Bundle bundle = this.f35613e;
        if (bundle != null && bundle.containsKey("intent_key_open_share_play_dialog_path")) {
            cls2 = SharePlayJoinSessionModel.class;
        } else if (bundle == null || !bundle.containsKey("intent_key_edit_profile")) {
            cls2 = JoinSocialSessionModel.class;
            if (bundle != null && (string = bundle.getString("collab_upsell_type")) != null) {
                switch (string.hashCode()) {
                    case -1397811245:
                        if (string.equals("INVITATION_UPSELL")) {
                            cls2 = CollabJoinSessionViewModel.class;
                        }
                        break;
                    case -1362400369:
                        if (string.equals("APPROVE_COLLAB_REQUEST")) {
                            cls2 = ApproveCollabUpsellViewModel.class;
                        }
                        break;
                    case 1159299616:
                        if (string.equals("JOIN_UPSELL_OPENINVITATION")) {
                            cls2 = CollabJoinSessionViewModel.class;
                        }
                        break;
                    case 2092408404:
                        if (string.equals("JOIN_UPSELL_CLOSEINVITATION")) {
                            cls2 = CollabJoinSessionViewModel.class;
                        }
                        break;
                }
            }
        } else {
            cls2 = EditProfileModel.class;
        }
        return (T) super.a(cls2);
    }
}
