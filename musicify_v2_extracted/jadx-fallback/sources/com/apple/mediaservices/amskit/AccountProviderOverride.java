package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "", "accountProvider", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V", "getAccountProvider", "()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "getAccountChangedSubject", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountProviderOverride {
    private final com.apple.mediaservices.amskit.accounts.AccountChangedSubject accountChangedSubject;
    private final com.apple.mediaservices.amskit.accounts.IAccountProvider accountProvider;

    public AccountProviderOverride(com.apple.mediaservices.amskit.accounts.IAccountProvider r2, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r3) {
            r1 = this;
            java.lang.String r0 = "accountProvider"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "accountChangedSubject"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.accountProvider = r2
            r1.accountChangedSubject = r3
            return
    }

    public /* synthetic */ AccountProviderOverride(com.apple.mediaservices.amskit.accounts.IAccountProvider r1, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2, int r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r3 = r3 & 2
            if (r3 == 0) goto L9
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2 = new com.apple.mediaservices.amskit.accounts.AccountChangedSubject
            r2.<init>()
        L9:
            r0.<init>(r1, r2)
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.AccountProviderOverride copy$default(com.apple.mediaservices.amskit.AccountProviderOverride r0, com.apple.mediaservices.amskit.accounts.IAccountProvider r1, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = r0.accountProvider
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2 = r0.accountChangedSubject
        Lc:
            com.apple.mediaservices.amskit.AccountProviderOverride r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.IAccountProvider component1() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.IAccountProvider r0 = r0.accountProvider
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountChangedSubject component2() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r0 = r0.accountChangedSubject
            return r0
    }

    public final com.apple.mediaservices.amskit.AccountProviderOverride copy(com.apple.mediaservices.amskit.accounts.IAccountProvider r1, com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2) {
            r0 = this;
            java.lang.String r0 = "accountProvider"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "accountChangedSubject"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.AccountProviderOverride r0 = new com.apple.mediaservices.amskit.AccountProviderOverride
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.AccountProviderOverride
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.AccountProviderOverride r5 = (com.apple.mediaservices.amskit.AccountProviderOverride) r5
            com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = r4.accountProvider
            com.apple.mediaservices.amskit.accounts.IAccountProvider r3 = r5.accountProvider
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r4 = r4.accountChangedSubject
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r5 = r5.accountChangedSubject
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountChangedSubject getAccountChangedSubject() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r0 = r0.accountChangedSubject
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.IAccountProvider getAccountProvider() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.IAccountProvider r0 = r0.accountProvider
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.accounts.IAccountProvider r0 = r1.accountProvider
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r1 = r1.accountChangedSubject
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccountProviderOverride(accountProvider="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.accounts.IAccountProvider r1 = r2.accountProvider
            r0.append(r1)
            java.lang.String r1 = ", accountChangedSubject="
            r0.append(r1)
            com.apple.mediaservices.amskit.accounts.AccountChangedSubject r2 = r2.accountChangedSubject
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
