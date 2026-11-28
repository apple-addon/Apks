package com.apple.mediaservices.amskit.accounts;

import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB'\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\rB\u001d\b\u0016\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\f\u001a\u00060\nj\u0002`\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "", "username", "(Ljava/lang/String;)V", AccountProperties.AltDSID, "Lai/z;", "Lcom/apple/mediaservices/amskit/accounts/DSID;", AccountProperties.DSID, "(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/g;)V", "(JLjava/lang/String;Lkotlin/jvm/internal/g;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getAltDSID", "()Ljava/lang/String;", "getDsid-s-VKNKU", "()J", "getUsername", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AccountIdentity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final AccountIdentityImpl native;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;", "", "<init>", "()V", "empty", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "local", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final AccountIdentity empty() {
            return new AccountIdentity(AccountIdentityImpl.INSTANCE.getEmptyAccountIdentity());
        }

        public final AccountIdentity local() {
            return new AccountIdentity(AccountIdentityImpl.INSTANCE.getLocalAccountIdentity());
        }

        private Companion() {
        }
    }

    public /* synthetic */ AccountIdentity(long j10, String str, C19976g c19976g) {
        this(j10, str);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        AccountIdentity accountIdentity = other instanceof AccountIdentity ? (AccountIdentity) other : null;
        if (accountIdentity == null) {
            return false;
        }
        return C19981l.m26521c(this.native, accountIdentity.native);
    }

    public final String getAltDSID() {
        return this.native.getAltDSID();
    }

    /* JADX INFO: renamed from: getDsid-s-VKNKU, reason: not valid java name */
    public final long m32503getDsidsVKNKU() {
        return this.native.getDSID();
    }

    /* JADX INFO: renamed from: getNative$AMSKit_fullRelease, reason: from getter */
    public final AccountIdentityImpl getNative() {
        return this.native;
    }

    public final String getUsername() {
        return this.native.getUsername();
    }

    public /* synthetic */ AccountIdentity(String str, long j10, String str2, C19976g c19976g) {
        this(str, j10, str2);
    }

    public AccountIdentity(AccountIdentityImpl accountIdentityImpl) {
        C19981l.m26525g(accountIdentityImpl, "native");
        this.native = accountIdentityImpl;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AccountIdentity(String str, long j10, String username) {
        this(new AccountIdentityImpl(str, j10, username));
        C19981l.m26525g(username, "username");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    private AccountIdentity(long j10, String username) {
        this(new AccountIdentityImpl(j10, username));
        C19981l.m26525g(username, "username");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AccountIdentity(String username) {
        this(new AccountIdentityImpl(username));
        C19981l.m26525g(username, "username");
    }
}
