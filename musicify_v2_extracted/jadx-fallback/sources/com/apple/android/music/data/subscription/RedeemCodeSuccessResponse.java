package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RedeemCodeSuccessResponse extends Z6.c {

    @com.google.gson.annotations.Expose
    public java.lang.String customizedThankYouPageURL;

    @com.google.gson.annotations.Expose
    public java.lang.String postRedemptionRedirectURL;

    @com.google.gson.annotations.Expose
    public com.apple.android.music.data.subscription.RedeemCodeSuccessResponse.RedeemedCredit redeemedCredit;

    @com.google.gson.annotations.Expose
    public com.apple.android.music.data.subscription.RedeemCodeSuccessResponse.PlacardData thankYouAMCData;

    @com.google.gson.annotations.Expose
    public com.apple.android.music.data.subscription.RedeemCodeSuccessResponse.TotalCredit totalCredit;

    /* JADX INFO: compiled from: MusicApp */
    public class PlacardData {

        @com.google.gson.annotations.Expose
        public java.lang.String explanation;
        final /* synthetic */ com.apple.android.music.data.subscription.RedeemCodeSuccessResponse this$0;

        @com.google.gson.annotations.Expose
        public java.lang.String title;

        @com.google.gson.annotations.Expose
        public java.lang.String tyPlacard;

        public PlacardData(com.apple.android.music.data.subscription.RedeemCodeSuccessResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class RedeemedCredit {

        @com.google.gson.annotations.Expose
        public java.lang.Boolean isAMCCard;
        final /* synthetic */ com.apple.android.music.data.subscription.RedeemCodeSuccessResponse this$0;

        @com.google.gson.annotations.Expose
        public java.lang.String totalCredit;

        public RedeemedCredit(com.apple.android.music.data.subscription.RedeemCodeSuccessResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class TotalCredit {
        final /* synthetic */ com.apple.android.music.data.subscription.RedeemCodeSuccessResponse this$0;

        @com.google.gson.annotations.Expose
        public java.lang.String totalCredit;

        public TotalCredit(com.apple.android.music.data.subscription.RedeemCodeSuccessResponse r1) {
                r0 = this;
                r0.this$0 = r1
                r0.<init>()
                return
        }
    }

    public RedeemCodeSuccessResponse() {
            r0 = this;
            r0.<init>()
            return
    }
}
