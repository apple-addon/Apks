package com.apple.android.music.commerce.model;

import Hd.a;
import Hd.b;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u0007\"\u0004\b\u000f\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "customizedThankYouPageURL", "", "getCustomizedThankYouPageURL", "()Ljava/lang/String;", "setCustomizedThankYouPageURL", "(Ljava/lang/String;)V", "postRedemptionRedirectURL", "getPostRedemptionRedirectURL", "setPostRedemptionRedirectURL", "userPresentableErrorMessage", "getUserPresentableErrorMessage", "setUserPresentableErrorMessage", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class RedeemCodeSrvResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String customizedThankYouPageURL;
    private String postRedemptionRedirectURL;
    private String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;", "toRedeemCodeSrvResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/RedeemCodeSrvResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final RedeemCodeSrvResponse toRedeemCodeSrvResponse(f<? extends Response> fVar) {
            return (RedeemCodeSrvResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), RedeemCodeSrvResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final String getCustomizedThankYouPageURL() {
        return this.customizedThankYouPageURL;
    }

    public final String getPostRedemptionRedirectURL() {
        return this.postRedemptionRedirectURL;
    }

    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public final void setCustomizedThankYouPageURL(String str) {
        this.customizedThankYouPageURL = str;
    }

    public final void setPostRedemptionRedirectURL(String str) {
        this.postRedemptionRedirectURL = str;
    }

    public final void setUserPresentableErrorMessage(String str) {
        this.userPresentableErrorMessage = str;
    }
}
