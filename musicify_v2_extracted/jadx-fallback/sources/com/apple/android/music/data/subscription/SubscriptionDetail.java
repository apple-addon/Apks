package com.apple.android.music.data.subscription;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public class SubscriptionDetail extends com.apple.android.music.data.subscription.Subscription2 {
    private com.apple.android.music.data.subscription.ChannelInfo channelInfo;
    private com.apple.android.music.data.subscription.Plan nextPlan;
    private java.util.List<com.apple.android.music.data.subscription.RenewalOptions> renewalOptions;

    public SubscriptionDetail() {
            r0 = this;
            r0.<init>()
            return
    }

    public com.apple.android.music.data.subscription.ChannelInfo getChannelInfo() {
            r0 = this;
            com.apple.android.music.data.subscription.ChannelInfo r0 = r0.channelInfo
            return r0
    }

    public com.apple.android.music.data.subscription.RenewalOptions getCurrentRenewalOptions() {
            r2 = this;
            java.util.List<com.apple.android.music.data.subscription.RenewalOptions> r2 = r2.renewalOptions
            java.util.Iterator r2 = r2.iterator()
        L6:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L19
            java.lang.Object r0 = r2.next()
            com.apple.android.music.data.subscription.RenewalOptions r0 = (com.apple.android.music.data.subscription.RenewalOptions) r0
            boolean r1 = r0.isSalableSelected()
            if (r1 == 0) goto L6
            return r0
        L19:
            r2 = 0
            return r2
    }

    @Override // com.apple.android.music.data.subscription.Subscription2
    public java.lang.String getExpirationDate() {
            r1 = this;
            java.lang.String r0 = super.getExpirationDate()
            if (r0 == 0) goto Lb
            java.lang.String r1 = super.getExpirationDate()
            return r1
        Lb:
            com.apple.android.music.data.subscription.Plan r1 = r1.getLatestPlan()
            java.lang.String r1 = r1.getExpirationDateFormattedInShortMonthDayYear()
            return r1
    }

    public com.apple.android.music.data.subscription.Plan getNextPlan() {
            r0 = this;
            com.apple.android.music.data.subscription.Plan r0 = r0.nextPlan
            return r0
    }

    public java.util.List<com.apple.android.music.data.subscription.RenewalOptions> getRenewalOptions() {
            r2 = this;
            boolean r0 = r2.isServiceTypeBundle()
            if (r0 == 0) goto L33
            java.util.List<com.apple.android.music.data.subscription.RenewalOptions> r0 = r2.renewalOptions
            if (r0 == 0) goto L31
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L31
            java.util.List<com.apple.android.music.data.subscription.RenewalOptions> r2 = r2.renewalOptions
            java.util.Iterator r2 = r2.iterator()
        L16:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.next()
            com.apple.android.music.data.subscription.RenewalOptions r0 = (com.apple.android.music.data.subscription.RenewalOptions) r0
            boolean r1 = r0.isSalableSelected()
            if (r1 == 0) goto L16
            com.apple.android.music.data.subscription.RenewalOptions[] r2 = new com.apple.android.music.data.subscription.RenewalOptions[]{r0}
            java.util.List r2 = java.util.Arrays.asList(r2)
            return r2
        L31:
            r2 = 0
            return r2
        L33:
            java.util.List<com.apple.android.music.data.subscription.RenewalOptions> r2 = r2.renewalOptions
            return r2
    }

    public boolean isServiceTypeBundle() {
            r2 = this;
            java.lang.String r0 = "bundle"
            java.lang.String r1 = r2.getServiceType()
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L1f
            com.apple.android.music.data.subscription.SubscriptionTypes r0 = com.apple.android.music.data.subscription.SubscriptionTypes.APPLEONE
            java.lang.String r0 = r0.getTypeString()
            java.lang.String r2 = r2.getServiceType()
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L1d
            goto L1f
        L1d:
            r2 = 0
            return r2
        L1f:
            r2 = 1
            return r2
    }

    public boolean isServiceTypeMusic() {
            r2 = this;
            java.lang.String r0 = "music"
            java.lang.String r1 = r2.getServiceType()
            boolean r0 = r0.equalsIgnoreCase(r1)
            if (r0 != 0) goto L1b
            java.lang.String r0 = "AppleMusic"
            java.lang.String r2 = r2.getServiceType()
            boolean r2 = r0.equalsIgnoreCase(r2)
            if (r2 == 0) goto L19
            goto L1b
        L19:
            r2 = 0
            return r2
        L1b:
            r2 = 1
            return r2
    }

    public void setRenewalOptions(java.util.List<com.apple.android.music.data.subscription.RenewalOptions> r1) {
            r0 = this;
            r0.renewalOptions = r1
            return
    }
}
