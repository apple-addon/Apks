package com.apple.mediaservices.amskit.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0016B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata;", "", "type", "Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "identity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;)V", "getType", "()Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "getIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Type", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AccountChangedMetadata {
    private final com.apple.mediaservices.amskit.accounts.AccountIdentity identity;
    private final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type type;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/mediaservices/amskit/accounts/AccountChangedMetadata$Type;", "", "<init>", "(Ljava/lang/String;I)V", "Added", "Modified", "Removed", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Type extends java.lang.Enum<com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type Added = null;
        public static final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type Modified = null;
        public static final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type Removed = null;

        private static final /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type[] $values() {
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Added
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r1 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Modified
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r2 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Removed
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type[] r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type
                java.lang.String r1 = "Added"
                r2 = 0
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Added = r0
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type
                java.lang.String r1 = "Modified"
                r2 = 1
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Modified = r0
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type
                java.lang.String r1 = "Removed"
                r2 = 2
                r0.<init>(r1, r2)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.Removed = r0
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type[] r0 = $values()
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.$ENTRIES = r0
                return
        }

        private Type(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type> r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r1 = (com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type[] values() {
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type[] r0 = com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type[] r0 = (com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type[]) r0
                return r0
        }
    }

    public AccountChangedMetadata(com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type r2, com.apple.mediaservices.amskit.accounts.AccountIdentity r3) {
            r1 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "identity"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            r1.type = r2
            r1.identity = r3
            return
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.accounts.AccountChangedMetadata copy$default(com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r0, com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type r1, com.apple.mediaservices.amskit.accounts.AccountIdentity r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r1 = r0.type
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r0.identity
        Lc:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type component1() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = r0.type
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountIdentity component2() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = r0.identity
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata copy(com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type r1, com.apple.mediaservices.amskit.accounts.AccountIdentity r2) {
            r0 = this;
            java.lang.String r0 = "type"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "identity"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r0 = new com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.mediaservices.amskit.accounts.AccountChangedMetadata
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata r5 = (com.apple.mediaservices.amskit.accounts.AccountChangedMetadata) r5
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r1 = r4.type
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r3 = r5.type
            if (r1 == r3) goto L13
            return r2
        L13:
            com.apple.mediaservices.amskit.accounts.AccountIdentity r4 = r4.identity
            com.apple.mediaservices.amskit.accounts.AccountIdentity r5 = r5.identity
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L1e
            return r2
        L1e:
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountIdentity getIdentity() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = r0.identity
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountChangedMetadata.Type getType() {
            r0 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = r0.type
            return r0
    }

    public int hashCode() {
            r1 = this;
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r0 = r1.type
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            com.apple.mediaservices.amskit.accounts.AccountIdentity r1 = r1.identity
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AccountChangedMetadata(type="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.accounts.AccountChangedMetadata$Type r1 = r2.type
            r0.append(r1)
            java.lang.String r1 = ", identity="
            r0.append(r1)
            com.apple.mediaservices.amskit.accounts.AccountIdentity r2 = r2.identity
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
