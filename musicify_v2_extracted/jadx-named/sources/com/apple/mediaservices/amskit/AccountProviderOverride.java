package com.apple.mediaservices.amskit;

import com.apple.mediaservices.amskit.accounts.AccountChangedSubject;
import com.apple.mediaservices.amskit.accounts.IAccountProvider;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/AccountProviderOverride;", "", "accountProvider", "Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "accountChangedSubject", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;)V", "getAccountProvider", "()Lcom/apple/mediaservices/amskit/accounts/IAccountProvider;", "getAccountChangedSubject", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedSubject;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountProviderOverride {
    private final AccountChangedSubject accountChangedSubject;
    private final IAccountProvider accountProvider;

    public AccountProviderOverride(IAccountProvider accountProvider, AccountChangedSubject accountChangedSubject) {
        C19981l.m26525g(accountProvider, "accountProvider");
        C19981l.m26525g(accountChangedSubject, "accountChangedSubject");
        this.accountProvider = accountProvider;
        this.accountChangedSubject = accountChangedSubject;
    }

    public static /* synthetic */ AccountProviderOverride copy$default(AccountProviderOverride accountProviderOverride, IAccountProvider iAccountProvider, AccountChangedSubject accountChangedSubject, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            iAccountProvider = accountProviderOverride.accountProvider;
        }
        if ((i10 & 2) != 0) {
            accountChangedSubject = accountProviderOverride.accountChangedSubject;
        }
        return accountProviderOverride.copy(iAccountProvider, accountChangedSubject);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final IAccountProvider getAccountProvider() {
        return this.accountProvider;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccountChangedSubject getAccountChangedSubject() {
        return this.accountChangedSubject;
    }

    public final AccountProviderOverride copy(IAccountProvider accountProvider, AccountChangedSubject accountChangedSubject) {
        C19981l.m26525g(accountProvider, "accountProvider");
        C19981l.m26525g(accountChangedSubject, "accountChangedSubject");
        return new AccountProviderOverride(accountProvider, accountChangedSubject);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountProviderOverride)) {
            return false;
        }
        AccountProviderOverride accountProviderOverride = (AccountProviderOverride) other;
        return C19981l.m26521c(this.accountProvider, accountProviderOverride.accountProvider) && C19981l.m26521c(this.accountChangedSubject, accountProviderOverride.accountChangedSubject);
    }

    public final AccountChangedSubject getAccountChangedSubject() {
        return this.accountChangedSubject;
    }

    public final IAccountProvider getAccountProvider() {
        return this.accountProvider;
    }

    public int hashCode() {
        return this.accountChangedSubject.hashCode() + (this.accountProvider.hashCode() * 31);
    }

    public String toString() {
        return "AccountProviderOverride(accountProvider=" + this.accountProvider + ", accountChangedSubject=" + this.accountChangedSubject + ')';
    }

    public /* synthetic */ AccountProviderOverride(IAccountProvider iAccountProvider, AccountChangedSubject accountChangedSubject, int i10, C19976g c19976g) {
        this(iAccountProvider, (i10 & 2) != 0 ? new AccountChangedSubject() : accountChangedSubject);
    }
}
