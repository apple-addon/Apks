package com.apple.mediaservices.amskit.authentication;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078F@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthContext;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V", "origin", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthContext;", "value", "getOrigin", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "setOrigin", "authContextId", "", "getAuthContextId", "()Ljava/lang/String;", "toAnyMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "toString", "Origin", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AuthContext {
    public static final com.apple.mediaservices.amskit.authentication.AuthContext.Companion Companion = null;
    private final com.apple.mediaservices.amskit.bindings.AuthContext internal;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;", "", "<init>", "()V", "cip", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "token", "", "purchaseOrFreeTrial", "code", "organic", "makeBinding", "Lcom/apple/mediaservices/amskit/bindings/AuthContext;", "origin", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "readOrigin", "binding", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.AuthContext access$makeBinding(com.apple.mediaservices.amskit.authentication.AuthContext.Companion r0, com.apple.mediaservices.amskit.authentication.AuthContext.Origin r1) {
                com.apple.mediaservices.amskit.bindings.AuthContext r0 = r0.makeBinding(r1)
                return r0
        }

        public static final /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthContext.Origin access$readOrigin(com.apple.mediaservices.amskit.authentication.AuthContext.Companion r0, com.apple.mediaservices.amskit.bindings.AuthContext r1) {
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin r0 = r0.readOrigin(r1)
                return r0
        }

        private final com.apple.mediaservices.amskit.bindings.AuthContext makeBinding(com.apple.mediaservices.amskit.authentication.AuthContext.Origin r1) {
                r0 = this;
                boolean r0 = r1 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP
                if (r0 == 0) goto L14
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP r1 = (com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP) r1
                java.lang.String r0 = r1.getToken()
                com.apple.mediaservices.amskit.bindings.AuthContext r0 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makeCIP(r0)
                java.lang.String r1 = "makeCIP(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
            L14:
                boolean r0 = r1 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial
                if (r0 == 0) goto L28
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial r1 = (com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial) r1
                java.lang.String r0 = r1.getCode()
                com.apple.mediaservices.amskit.bindings.AuthContext r0 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makePurchaseOrFreeTrial(r0)
                java.lang.String r1 = "makePurchaseOrFreeTrial(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
            L28:
                boolean r0 = r1 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.Organic
                if (r0 == 0) goto L36
                com.apple.mediaservices.amskit.bindings.AuthContext r0 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makeOrganic()
                java.lang.String r1 = "makeOrganic(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                return r0
            L36:
                ai.n r0 = new ai.n
                r0.<init>()
                throw r0
        }

        private final com.apple.mediaservices.amskit.authentication.AuthContext.Origin readOrigin(com.apple.mediaservices.amskit.bindings.AuthContext r2) {
                r1 = this;
                byte r1 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.getOriginType(r2)
                if (r1 != 0) goto L1e
                com.apple.mediaservices.amskit.bindings.ExpectedAuthContextCIP r1 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.getOriginCIP(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                java.lang.Object r1 = r1.getOrThrow()
                com.apple.mediaservices.amskit.bindings.AuthContext$CIP r1 = (com.apple.mediaservices.amskit.bindings.AuthContext.CIP) r1
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP r2 = new com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP
                java.lang.String r1 = r1.token()
                r2.<init>(r1)
                return r2
            L1e:
                r0 = 1
                if (r1 != r0) goto L39
                com.apple.mediaservices.amskit.bindings.ExpectedAuthContextPurchaseOrFreeTrial r1 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.getOriginPurchaseOrFreeTrial(r2)
                com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
                java.lang.Object r1 = r1.getOrThrow()
                com.apple.mediaservices.amskit.bindings.AuthContext$PurchaseOrFreeTrial r1 = (com.apple.mediaservices.amskit.bindings.AuthContext.PurchaseOrFreeTrial) r1
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial r2 = new com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial
                java.lang.String r1 = r1.code()
                r2.<init>(r1)
                return r2
            L39:
                com.apple.mediaservices.amskit.authentication.AuthContext$Origin$Organic r1 = com.apple.mediaservices.amskit.authentication.AuthContext.Origin.Organic.INSTANCE
                return r1
        }

        public final com.apple.mediaservices.amskit.authentication.AuthContext cip(java.lang.String r2) {
                r1 = this;
                com.apple.mediaservices.amskit.authentication.AuthContext r1 = new com.apple.mediaservices.amskit.authentication.AuthContext
                com.apple.mediaservices.amskit.bindings.AuthContext r2 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makeCIP(r2)
                java.lang.String r0 = "makeCIP(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                r1.<init>(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.authentication.AuthContext organic() {
                r2 = this;
                com.apple.mediaservices.amskit.authentication.AuthContext r2 = new com.apple.mediaservices.amskit.authentication.AuthContext
                com.apple.mediaservices.amskit.bindings.AuthContext r0 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makeOrganic()
                java.lang.String r1 = "makeOrganic(...)"
                kotlin.jvm.internal.l.f(r0, r1)
                r2.<init>(r0)
                return r2
        }

        public final com.apple.mediaservices.amskit.authentication.AuthContext purchaseOrFreeTrial(java.lang.String r2) {
                r1 = this;
                com.apple.mediaservices.amskit.authentication.AuthContext r1 = new com.apple.mediaservices.amskit.authentication.AuthContext
                com.apple.mediaservices.amskit.bindings.AuthContext r2 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.makePurchaseOrFreeTrial(r2)
                java.lang.String r0 = "makePurchaseOrFreeTrial(...)"
                kotlin.jvm.internal.l.f(r2, r0)
                r1.<init>(r2)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "", "CIP", "PurchaseOrFreeTrial", "Organic", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface Origin {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "token", "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class CIP implements com.apple.mediaservices.amskit.authentication.AuthContext.Origin {
            private final java.lang.String token;

            public CIP(java.lang.String r1) {
                    r0 = this;
                    r0.<init>()
                    r0.token = r1
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP copy$default(com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP r0, java.lang.String r1, int r2, java.lang.Object r3) {
                    r2 = r2 & 1
                    if (r2 == 0) goto L6
                    java.lang.String r1 = r0.token
                L6:
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP r0 = r0.copy(r1)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.token
                    return r0
            }

            public final com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP copy(java.lang.String r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP r0 = new com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP
                    r0.<init>(r1)
                    return r0
            }

            public boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$CIP r4 = (com.apple.mediaservices.amskit.authentication.AuthContext.Origin.CIP) r4
                    java.lang.String r3 = r3.token
                    java.lang.String r4 = r4.token
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final java.lang.String getToken() {
                    r0 = this;
                    java.lang.String r0 = r0.token
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    java.lang.String r0 = r0.token
                    if (r0 != 0) goto L6
                    r0 = 0
                    return r0
                L6:
                    int r0 = r0.hashCode()
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "CIP(token="
                    r0.<init>(r1)
                    java.lang.String r2 = r2.token
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Organic implements com.apple.mediaservices.amskit.authentication.AuthContext.Origin {
            public static final com.apple.mediaservices.amskit.authentication.AuthContext.Origin.Organic INSTANCE = null;

            static {
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$Organic r0 = new com.apple.mediaservices.amskit.authentication.AuthContext$Origin$Organic
                    r0.<init>()
                    com.apple.mediaservices.amskit.authentication.AuthContext.Origin.Organic.INSTANCE = r0
                    return
            }

            private Organic() {
                    r0 = this;
                    r0.<init>()
                    return
            }

            public boolean equals(java.lang.Object r2) {
                    r1 = this;
                    r0 = 1
                    if (r1 != r2) goto L4
                    return r0
                L4:
                    boolean r1 = r2 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.Organic
                    if (r1 != 0) goto La
                    r1 = 0
                    return r1
                La:
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    r0 = 1831415150(0x6d292d6e, float:3.272368E27)
                    return r0
            }

            public java.lang.String toString() {
                    r0 = this;
                    java.lang.String r0 = "Organic"
                    return r0
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class PurchaseOrFreeTrial implements com.apple.mediaservices.amskit.authentication.AuthContext.Origin {
            private final java.lang.String code;

            public PurchaseOrFreeTrial(java.lang.String r1) {
                    r0 = this;
                    r0.<init>()
                    r0.code = r1
                    return
            }

            public static /* synthetic */ com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial copy$default(com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial r0, java.lang.String r1, int r2, java.lang.Object r3) {
                    r2 = r2 & 1
                    if (r2 == 0) goto L6
                    java.lang.String r1 = r0.code
                L6:
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial r0 = r0.copy(r1)
                    return r0
            }

            public final java.lang.String component1() {
                    r0 = this;
                    java.lang.String r0 = r0.code
                    return r0
            }

            public final com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial copy(java.lang.String r1) {
                    r0 = this;
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial r0 = new com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial
                    r0.<init>(r1)
                    return r0
            }

            public boolean equals(java.lang.Object r4) {
                    r3 = this;
                    r0 = 1
                    if (r3 != r4) goto L4
                    return r0
                L4:
                    boolean r1 = r4 instanceof com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial
                    r2 = 0
                    if (r1 != 0) goto La
                    return r2
                La:
                    com.apple.mediaservices.amskit.authentication.AuthContext$Origin$PurchaseOrFreeTrial r4 = (com.apple.mediaservices.amskit.authentication.AuthContext.Origin.PurchaseOrFreeTrial) r4
                    java.lang.String r3 = r3.code
                    java.lang.String r4 = r4.code
                    boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
                    if (r3 != 0) goto L17
                    return r2
                L17:
                    return r0
            }

            public final java.lang.String getCode() {
                    r0 = this;
                    java.lang.String r0 = r0.code
                    return r0
            }

            public int hashCode() {
                    r0 = this;
                    java.lang.String r0 = r0.code
                    if (r0 != 0) goto L6
                    r0 = 0
                    return r0
                L6:
                    int r0 = r0.hashCode()
                    return r0
            }

            public java.lang.String toString() {
                    r2 = this;
                    java.lang.StringBuilder r0 = new java.lang.StringBuilder
                    java.lang.String r1 = "PurchaseOrFreeTrial(code="
                    r0.<init>(r1)
                    java.lang.String r2 = r2.code
                    r1 = 41
                    java.lang.String r2 = H.C1151a.f(r0, r2, r1)
                    return r2
            }
        }
    }

    static {
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r0 = new com.apple.mediaservices.amskit.authentication.AuthContext$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.authentication.AuthContext.Companion = r0
            return
    }

    public AuthContext(com.apple.mediaservices.amskit.authentication.AuthContext.Origin r2) {
            r1 = this;
            java.lang.String r0 = "origin"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r0 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
            com.apple.mediaservices.amskit.bindings.AuthContext r2 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion.access$makeBinding(r0, r2)
            r1.<init>(r2)
            return
    }

    public AuthContext(com.apple.mediaservices.amskit.bindings.AuthContext r2) {
            r1 = this;
            java.lang.String r0 = "internal"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.internal = r2
            return
    }

    public final java.lang.String getAuthContextId() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthContext r0 = r0.internal
            org.bytedeco.javacpp.BytePointer r0 = com.apple.mediaservices.amskit.bindings.AndroidAuthContext.getAuthContextId(r0)
            java.lang.String r0 = com.apple.mediaservices.amskit.utils.BytePointerUtilsKt.stringOrEmpty(r0)
            return r0
    }

    public final com.apple.mediaservices.amskit.bindings.AuthContext getInternal$AMSKit_fullRelease() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthContext r0 = r0.internal
            return r0
    }

    public final com.apple.mediaservices.amskit.authentication.AuthContext.Origin getOrigin() {
            r1 = this;
            com.apple.mediaservices.amskit.authentication.AuthContext$Companion r0 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion
            com.apple.mediaservices.amskit.bindings.AuthContext r1 = r1.internal
            com.apple.mediaservices.amskit.authentication.AuthContext$Origin r1 = com.apple.mediaservices.amskit.authentication.AuthContext.Companion.access$readOrigin(r0, r1)
            return r1
    }

    @p020ai.InterfaceC2824d
    public final void setOrigin(com.apple.mediaservices.amskit.authentication.AuthContext.Origin r1) {
            r0 = this;
            java.lang.String r0 = "value"
            kotlin.jvm.internal.l.g(r1, r0)
            ai.o r0 = new ai.o
            r0.<init>()
            throw r0
    }

    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap toAnyMap() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.AuthContext r0 = r0.internal
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.toAnyMap()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AuthContext(origin="
            r0.<init>(r1)
            com.apple.mediaservices.amskit.authentication.AuthContext$Origin r1 = r2.getOrigin()
            r0.append(r1)
            java.lang.String r1 = ", authContextId="
            r0.append(r1)
            java.lang.String r2 = r2.getAuthContextId()
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
