package com.apple.android.music.social.lightidentity;

import android.os.Bundle;
import com.apple.android.music.AppleMusicApplication;
import com.apple.android.music.R;
import java.util.Map;
import kotlin.Metadata;
import p195J3.C2521r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J \u0010\n\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/android/music/social/lightidentity/EditProfileModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "parseArguments", "", "", "", "bundle", "Landroid/os/Bundle;", "getUpsellTitle", "dataInfo", "getUpsellMessage", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "getUpsellTopImage", "", "proceedWithSession", "", "socialProfileName", "socialProfileId", "getUpsellHeader", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EditProfileModel extends JoinSocialSessionModel {
    public static final int $stable = 0;

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getLoaderDisplayText() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return C2521r.m4026e(R.string.loading, "getString(...)");
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellButtonLabel() {
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f38470Q;
        return AppleMusicApplication.C10541a.m15193a().getString(R.string.continue_button);
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellHeader() {
        return "";
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellMessage() {
        return "";
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellTitle(Map<String, ? extends Object> dataInfo) {
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
        return 0;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public String getUpsellWarningMessage() {
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public Map<String, Object> parseArguments(Bundle bundle) {
        return null;
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(String socialProfileName, String socialProfileId) {
        JoinSocialSessionModel.InterfaceC15214a callbacks = getCallbacks();
        if (callbacks != null) {
            callbacks.mo19156a();
        }
    }
}
