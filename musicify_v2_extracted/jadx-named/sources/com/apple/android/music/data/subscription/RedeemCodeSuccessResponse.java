package com.apple.android.music.data.subscription;

import com.google.gson.annotations.Expose;
import p524Z6.C8236c;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RedeemCodeSuccessResponse extends C8236c {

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
