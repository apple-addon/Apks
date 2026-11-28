package bb;

import android.os.Bundle;
import androidx.lifecycle.AbstractC9159b0;
import androidx.lifecycle.C9165e0;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.collection.mediaapi.viewmodel.ApproveCollabUpsellViewModel;
import com.apple.android.music.collection.mediaapi.viewmodel.CollabJoinSessionViewModel;
import com.apple.android.music.shareplay.SharePlayJoinSessionModel;
import com.apple.android.music.social.lightidentity.EditProfileModel;
import com.apple.android.music.social.lightidentity.JoinSocialSessionModel;

/* JADX INFO: renamed from: bb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C9915i extends C9165e0.a {

    /* JADX INFO: renamed from: e */
    public final Bundle f36160e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9915i(Bundle bundle) {
        super(AppleMusicApplication.C10541a.m15195c());
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        this.f36160e = bundle;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0045  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // androidx.lifecycle.C9165e0.a, androidx.lifecycle.C9165e0.d, androidx.lifecycle.C9165e0.c
    /* JADX INFO: renamed from: a */
    public final <T extends AbstractC9159b0> T mo12234a(Class<T> cls) {
        Class<T> cls2;
        String string;
        Bundle bundle = this.f36160e;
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
        return (T) super.mo12234a(cls2);
    }
}
