package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class Plan implements java.io.Serializable {
    private java.lang.String agreedToPrice;
    private java.lang.String displayName;
    private java.lang.String expirationDate;
    private java.lang.String expirationDateFormattedInShortMonthDayYear;
    private long expirationTimestamp;
    private boolean inGracePeriod;
    private boolean isDiscounted;
    private java.lang.String paidPrice;
    private java.lang.String period;
    private java.lang.String salableAdamId;
    private java.lang.String trialOfferPeriod;
    private java.lang.String trialPeriod;

    public Plan() {
            r0 = this;
            r0.<init>()
            return
    }

    public java.lang.String getAgreedToPrice() {
            r0 = this;
            java.lang.String r0 = r0.agreedToPrice
            return r0
    }

    public java.lang.String getDisplayName() {
            r0 = this;
            java.lang.String r0 = r0.displayName
            return r0
    }

    public java.lang.String getExpirationDate() {
            r0 = this;
            java.lang.String r0 = r0.expirationDate
            return r0
    }

    public java.lang.String getExpirationDateFormattedInShortMonthDayYear() {
            r0 = this;
            java.lang.String r0 = r0.expirationDateFormattedInShortMonthDayYear
            return r0
    }

    public long getExpirationTimestamp() {
            r2 = this;
            long r0 = r2.expirationTimestamp
            return r0
    }

    public java.lang.String getPaidPrice() {
            r0 = this;
            java.lang.String r0 = r0.paidPrice
            return r0
    }

    public java.lang.String getPeriod() {
            r0 = this;
            java.lang.String r0 = r0.period
            return r0
    }

    public java.lang.String getSalableAdamId() {
            r0 = this;
            java.lang.String r0 = r0.salableAdamId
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

    public boolean isDiscounted() {
            r0 = this;
            boolean r0 = r0.isDiscounted
            return r0
    }

    public boolean isInGracePeriod() {
            r0 = this;
            boolean r0 = r0.inGracePeriod
            return r0
    }

    public void setExpirationTimestamp(long r1) {
            r0 = this;
            r0.expirationTimestamp = r1
            return
    }
}
