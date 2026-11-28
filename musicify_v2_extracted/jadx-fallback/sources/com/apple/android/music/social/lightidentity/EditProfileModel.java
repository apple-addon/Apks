package com.apple.android.music.social.lightidentity;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00052\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J \u0010\n\u001a\u0004\u0018\u00010\u00062\u0014\u0010\u000b\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005H\u0016J\b\u0010\f\u001a\u00020\u0006H\u0016J\n\u0010\r\u001a\u0004\u0018\u00010\u0006H\u0016J\n\u0010\u000e\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u000f\u001a\u00020\u0006H\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u001c\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0006H\u0016J\b\u0010\u0016\u001a\u00020\u0006H\u0016¨\u0006\u0017"}, d2 = {"Lcom/apple/android/music/social/lightidentity/EditProfileModel;", "Lcom/apple/android/music/social/lightidentity/JoinSocialSessionModel;", "<init>", "()V", "parseArguments", "", "", "", "bundle", "Landroid/os/Bundle;", "getUpsellTitle", "dataInfo", "getUpsellMessage", "getUpsellButtonLabel", "getUpsellWarningMessage", "getLoaderDisplayText", "getUpsellTopImage", "", "proceedWithSession", "", "socialProfileName", "socialProfileId", "getUpsellHeader", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EditProfileModel extends com.apple.android.music.social.lightidentity.JoinSocialSessionModel {
    public static final int $stable = 0;

    public EditProfileModel() {
            r0 = this;
            r0.<init>()
            return
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getLoaderDisplayText() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            r1 = 2132018733(0x7f14062d, float:1.967578E38)
            java.lang.String r0 = "getString(...)"
            java.lang.String r1 = J3.r.e(r1, r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellButtonLabel() {
            r1 = this;
            com.apple.android.music.AppleMusicApplication r1 = com.apple.android.music.AppleMusicApplication.f37873Q
            android.content.Context r1 = com.apple.android.music.AppleMusicApplication.a.a()
            r0 = 2132018073(0x7f140399, float:1.9674442E38)
            java.lang.String r1 = r1.getString(r0)
            return r1
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellHeader() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellMessage() {
            r0 = this;
            java.lang.String r0 = ""
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellTitle(java.util.Map<java.lang.String, ? extends java.lang.Object> r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public int getUpsellTopImage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.lang.String getUpsellWarningMessage() {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public java.util.Map<java.lang.String, java.lang.Object> parseArguments(android.os.Bundle r1) {
            r0 = this;
            r0 = 0
            return r0
    }

    @Override // com.apple.android.music.social.lightidentity.JoinSocialSessionModel
    public void proceedWithSession(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.social.lightidentity.JoinSocialSessionModel$a r0 = r0.getCallbacks()
            if (r0 == 0) goto L9
            r0.a()
        L9:
            return
    }
}
