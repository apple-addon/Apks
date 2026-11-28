package com.apple.android.music.data.subscription;

import Z6.c;
import com.google.gson.annotations.Expose;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RedeemCodeSuccessResponse extends c {

    @Expose
    public String customizedThankYouPageURL;

    @Expose
    public String postRedemptionRedirectURL;

    @Expose
    public RedeemedCredit redeemedCredit;

    @Expose
    public PlacardData thankYouAMCData;

    @Expose
    public TotalCredit totalCredit;

    /* JADX INFO: compiled from: MusicApp */
    public class PlacardData {

        @Expose
        public String explanation;

        @Expose
        public String title;

        @Expose
        public String tyPlacard;

        public PlacardData() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class RedeemedCredit {

        @Expose
        public Boolean isAMCCard;

        @Expose
        public String totalCredit;

        public RedeemedCredit() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public class TotalCredit {

        @Expose
        public String totalCredit;

        public TotalCredit() {
        }
    }
}
