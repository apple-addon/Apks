package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB\u0011\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB'\b\u0016\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\rB\u001d\b\u0016\u0012\n\u0010\f\u001a\u00060\nj\u0002`\u000b\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\t\u001a\u0004\u0018\u00010\u00068F¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\f\u001a\u00060\nj\u0002`\u000b8F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\u0007\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "native", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "", "username", "(Ljava/lang/String;)V", "altDSID", "Lai/z;", "Lcom/apple/mediaservices/amskit/accounts/DSID;", "dsid", "(Ljava/lang/String;JLjava/lang/String;Lkotlin/jvm/internal/g;)V", "(JLjava/lang/String;Lkotlin/jvm/internal/g;)V", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getNative$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getAltDSID", "()Ljava/lang/String;", "getDsid-s-VKNKU", "()J", "getUsername", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountIdentity {
    public static final com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion Companion = null;

    /* JADX INFO: renamed from: native, reason: not valid java name */
    private final com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl f6native;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\u0006\u0010\u0006\u001a\u00020\u0005¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountIdentity$Companion;", "", "<init>", "()V", "empty", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "local", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.accounts.AccountIdentity empty() {
                r1 = this;
                com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = r0.getEmptyAccountIdentity()
                r1.<init>(r0)
                return r1
        }

        public final com.apple.mediaservices.amskit.accounts.AccountIdentity local() {
                r1 = this;
                com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl.Companion
                com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = r0.getLocalAccountIdentity()
                r1.<init>(r0)
                return r1
        }
    }

    static {
            com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion r0 = new com.apple.mediaservices.amskit.accounts.AccountIdentity$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.accounts.AccountIdentity.Companion = r0
            return
    }

    private AccountIdentity(long r2, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r4, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
            r0.<init>(r2, r4)
            r1.<init>(r0)
            return
    }

    public /* synthetic */ AccountIdentity(long r1, java.lang.String r3, kotlin.jvm.internal.C5263g r4) {
            r0 = this;
            r0.<init>(r1, r3)
            return
    }

    public AccountIdentity(com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2) {
            r1 = this;
            java.lang.String r0 = "native"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f6native = r2
            return
    }

    public AccountIdentity(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
            r0.<init>(r2)
            r1.<init>(r0)
            return
    }

    private AccountIdentity(java.lang.String r2, long r3, java.lang.String r5) {
            r1 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.l.g(r5, r0)
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = new com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
            r0.<init>(r2, r3, r5)
            r1.<init>(r0)
            return
    }

    public /* synthetic */ AccountIdentity(java.lang.String r1, long r2, java.lang.String r4, kotlin.jvm.internal.C5263g r5) {
            r0 = this;
            r0.<init>(r1, r2, r4)
            return
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.accounts.AccountIdentity
            if (r0 == 0) goto Lb
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = (com.apple.mediaservices.amskit.accounts.AccountIdentity) r2
            goto Lc
        Lb:
            r2 = 0
        Lc:
            if (r2 != 0) goto L10
            r1 = 0
            return r1
        L10:
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = r1.f6native
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.f6native
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            return r1
    }

    public final java.lang.String getAltDSID() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = r0.f6native
            java.lang.String r0 = r0.getAltDSID()
            return r0
    }

    /* JADX INFO: renamed from: getDsid-s-VKNKU, reason: not valid java name */
    public final long m198getDsidsVKNKU() {
            r2 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.f6native
            long r0 = r2.getDSID()
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getNative$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = r0.f6native
            return r0
    }

    public final java.lang.String getUsername() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r0 = r0.f6native
            java.lang.String r0 = r0.getUsername()
            return r0
    }
}
