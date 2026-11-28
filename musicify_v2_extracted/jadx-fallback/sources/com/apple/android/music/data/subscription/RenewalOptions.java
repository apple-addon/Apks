package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class RenewalOptions implements java.io.Serializable {
    private java.lang.String adamId;
    private java.lang.String buyParams;
    private java.lang.String displayName;
    private boolean isDiscounted;
    private boolean isFreeTrial;
    private boolean isSalableSelected;
    private boolean isSharable;
    private boolean isStudent;
    private java.lang.String period;
    private java.lang.String price;
    private java.lang.String salableAdamId;
    private java.lang.String trialOfferPeriod;
    private java.lang.String trialPeriod;
    private java.lang.String trialPrice;

    public RenewalOptions() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getAdamId() {
            r1 = this;
            java.lang.String r0 = r1.salableAdamId
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.String r1 = r1.adamId
            return r1
    }

    public java.lang.String getBuyParams() {
            r0 = this;
            java.lang.String r0 = r0.buyParams
            return r0
    }

    public java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public java.lang.String getPeriod() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public java.lang.String getPrice() {
            r0 = this;
            java.lang.String r0 = r0.price
            return r0
    }

    public java.lang.String getTrialOfferPeriod() {
            r0 = this;
            java.lang.String r0 = r0.trialOfferPeriod
            return r0
    }

    public java.lang.String getTrialPeriod() {
            r0 = this;
            java.lang.String r0 = r0.trialPeriod
            return r0
    }

    public java.lang.String getTrialPrice() {
            r0 = this;
            java.lang.String r0 = r0.trialPrice
            return r0
    }

    public boolean isDiscounted() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public boolean isFreeTrial() {
            r0 = this;
            boolean r0 = r0.isFreeTrial
            return r0
    }

    public boolean isSalableSelected() {
            r0 = this;
            boolean r0 = r0.isSalableSelected
            return r0
    }

    public boolean isStudent() {
            r0 = this;
            boolean r0 = r0.isStudent
            return r0
    }

    public void setBuyParams(java.lang.String r1) {
            r0 = this;
            r0.buyParams = r1
            return
    }

    public void setDisplayName(java.lang.String r1) {
            r0 = this;
            r0.displayName = r1
            return
    }

    public void setPeriod(java.lang.String r1) {
            r0 = this;
            r0.period = r1
            return
    }

    public void setPrice(java.lang.String r1) {
            r0 = this;
            r0.price = r1
            return
    }

    public void setSalableSelected(boolean r1) {
            r0 = this;
            r0.isSalableSelected = r1
            return
    }
}
