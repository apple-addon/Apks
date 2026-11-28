package com.apple.mediaservices.amskit.accounts;

import com.google.android.gms.internal.measurement.C17167h0;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "", "type", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "identity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "getType", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "getIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Type", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class AccountChangedMetadata {
    private final AccountIdentity identity;
    private final Type type;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Added", "Modified", "Removed", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum Type {
        Added,
        Modified,
        Removed;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<Type> getEntries() {
            return $ENTRIES;
        }
    }

    public AccountChangedMetadata(Type type, AccountIdentity identity) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(identity, "identity");
        this.type = type;
        this.identity = identity;
    }

    public static /* synthetic */ AccountChangedMetadata copy$default(AccountChangedMetadata accountChangedMetadata, Type type, AccountIdentity accountIdentity, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            type = accountChangedMetadata.type;
        }
        if ((i10 & 2) != 0) {
            accountIdentity = accountChangedMetadata.identity;
        }
        return accountChangedMetadata.copy(type, accountIdentity);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Type getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final AccountIdentity getIdentity() {
        return this.identity;
    }

    public final AccountChangedMetadata copy(Type type, AccountIdentity identity) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(identity, "identity");
        return new AccountChangedMetadata(type, identity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AccountChangedMetadata)) {
            return false;
        }
        AccountChangedMetadata accountChangedMetadata = (AccountChangedMetadata) other;
        return this.type == accountChangedMetadata.type && C19981l.m26521c(this.identity, accountChangedMetadata.identity);
    }

    public final AccountIdentity getIdentity() {
        return this.identity;
    }

    public final Type getType() {
        return this.type;
    }

    public int hashCode() {
        return this.identity.hashCode() + (this.type.hashCode() * 31);
    }

    public String toString() {
        return "AccountChangedMetadata(type=" + this.type + ", identity=" + this.identity + ')';
    }
}
