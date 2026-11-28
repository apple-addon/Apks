package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000 \u000b2\u00020\u0001:\u0013\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001dR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0016\u0010\u0006\u001a\u00060\u0007j\u0002`\bX¦\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n\u0082\u0001\u0012\u001e\u001f !\"#$%&'()*+,-./ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u00060À\u0006\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "getValue", "()I", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "Lcom/apple/mediaservices/amskit/AMSErrorCategory;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "Companion", "Generic", "Accounts", "Bag", "Network", "MediaAPI", "JNI", "FairPlay", "Dialog", "Compression", "Data", "Metrics", "Apple", "IdMS", "Purchase", "ChannelLink", "WebContainer", "ICloud", "AgeAssurance", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Apple;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Bag;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Compression;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Data;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Dialog;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$FairPlay;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$ICloud;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$JNI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Metrics;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;", "Lcom/apple/mediaservices/amskit/AMSErrorCode$WebContainer;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AMSErrorCode {
    public static final com.apple.mediaservices.amskit.AMSErrorCode.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Accounts;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NoAccount", "AuthenticationFailed", "SaveAccountFailed", "FetchAccountImageFailed", "UnderlyingAppleError", "MismatchAccount", "UnsupportedRegion", "AcceptPrivacyFailed", "MismatchAccountIdentifier", "InvalidAccountState", "MismatchAccountDSID", "CommerceAuthenticationFailed", "LogoutFailed", "AccountRemoveFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Accounts extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Accounts> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Accounts[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts AcceptPrivacyFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts AccountRemoveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts AuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts CommerceAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts FetchAccountImageFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts InvalidAccountState = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts LogoutFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts MismatchAccount = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts MismatchAccountDSID = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts MismatchAccountIdentifier = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts NoAccount = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts SaveAccountFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts UnderlyingAppleError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Accounts UnsupportedRegion = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Accounts[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.NoAccount
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r1 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AuthenticationFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r2 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.SaveAccountFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r3 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.FetchAccountImageFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r4 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.UnderlyingAppleError
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r5 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccount
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r6 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.UnsupportedRegion
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r7 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AcceptPrivacyFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r8 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccountIdentifier
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r9 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.InvalidAccountState
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r10 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccountDSID
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r11 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.CommerceAuthenticationFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r12 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.LogoutFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r13 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AccountRemoveFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Accounts[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 100
                java.lang.String r2 = "NoAccount"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.NoAccount = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 101(0x65, float:1.42E-43)
                java.lang.String r2 = "AuthenticationFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 102(0x66, float:1.43E-43)
                java.lang.String r2 = "SaveAccountFailed"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.SaveAccountFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 103(0x67, float:1.44E-43)
                java.lang.String r2 = "FetchAccountImageFailed"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.FetchAccountImageFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 104(0x68, float:1.46E-43)
                java.lang.String r2 = "UnderlyingAppleError"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.UnderlyingAppleError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 106(0x6a, float:1.49E-43)
                java.lang.String r2 = "MismatchAccount"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccount = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 107(0x6b, float:1.5E-43)
                java.lang.String r2 = "UnsupportedRegion"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.UnsupportedRegion = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 108(0x6c, float:1.51E-43)
                java.lang.String r2 = "AcceptPrivacyFailed"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AcceptPrivacyFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 109(0x6d, float:1.53E-43)
                java.lang.String r2 = "MismatchAccountIdentifier"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccountIdentifier = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 110(0x6e, float:1.54E-43)
                java.lang.String r2 = "InvalidAccountState"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.InvalidAccountState = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 111(0x6f, float:1.56E-43)
                java.lang.String r2 = "MismatchAccountDSID"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.MismatchAccountDSID = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 112(0x70, float:1.57E-43)
                java.lang.String r2 = "CommerceAuthenticationFailed"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.CommerceAuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 113(0x71, float:1.58E-43)
                java.lang.String r2 = "LogoutFailed"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.LogoutFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Accounts
                r1 = 114(0x72, float:1.6E-43)
                java.lang.String r2 = "AccountRemoveFailed"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.AccountRemoveFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Accounts.$ENTRIES = r0
                return
        }

        private Accounts(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Accounts> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Accounts valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Accounts> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Accounts) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Accounts[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Accounts[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Accounts[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Accounts
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$AgeAssurance;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "CheckAgeMismatchFailed", "GetAgeSignalsFailed", "GetAppleAgeSignalsFailed", "ExternalAgeSignalsProviderFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum AgeAssurance extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance CheckAgeMismatchFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance ExternalAgeSignalsProviderFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance GetAgeSignalsFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance GetAppleAgeSignalsFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r0 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.CheckAgeMismatchFailed
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r1 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.GetAgeSignalsFailed
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r2 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.GetAppleAgeSignalsFailed
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r3 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r0 = new com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance
                r1 = 1700(0x6a4, float:2.382E-42)
                java.lang.String r2 = "CheckAgeMismatchFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.CheckAgeMismatchFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r0 = new com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance
                r1 = 1701(0x6a5, float:2.384E-42)
                java.lang.String r2 = "GetAgeSignalsFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.GetAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r0 = new com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance
                r1 = 1702(0x6a6, float:2.385E-42)
                java.lang.String r2 = "GetAppleAgeSignalsFailed"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.GetAppleAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r0 = new com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance
                r1 = 1703(0x6a7, float:2.386E-42)
                java.lang.String r2 = "ExternalAgeSignalsProviderFailed"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.ExternalAgeSignalsProviderFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.$ENTRIES = r0
                return
        }

        private AgeAssurance(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance> r0 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance r1 = (com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$AgeAssurance[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.AgeAssurance
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Apple;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "WrappedNsError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Apple extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Apple> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Apple[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Apple WrappedNsError = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Apple[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Apple r0 = com.apple.mediaservices.amskit.AMSErrorCode.Apple.WrappedNsError
                com.apple.mediaservices.amskit.AMSErrorCode$Apple[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Apple[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Apple r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Apple
                r1 = 1100(0x44c, float:1.541E-42)
                java.lang.String r2 = "WrappedNsError"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Apple.WrappedNsError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Apple[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Apple.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Apple.$ENTRIES = r0
                return
        }

        private Apple(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Apple> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Apple.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Apple valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Apple> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Apple.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Apple r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Apple) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Apple[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Apple[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Apple.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Apple[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Apple[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Apple
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u0013"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Bag;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "InvalidValue", "KeyValueTypeMismatch", "LoadFailed", "ValueMissing", "CreateBagSnapshotFailed", "StorefrontMissing", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Bag extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Bag> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Bag[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag CreateBagSnapshotFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag InvalidValue = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag KeyValueTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag LoadFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag StorefrontMissing = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Bag ValueMissing = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Bag[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.InvalidValue
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r1 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.KeyValueTypeMismatch
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r2 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.LoadFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r3 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.ValueMissing
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r4 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.CreateBagSnapshotFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r5 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.StorefrontMissing
                com.apple.mediaservices.amskit.AMSErrorCode$Bag[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Bag[]{r0, r1, r2, r3, r4, r5}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 200(0xc8, float:2.8E-43)
                java.lang.String r2 = "InvalidValue"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.InvalidValue = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 202(0xca, float:2.83E-43)
                java.lang.String r2 = "KeyValueTypeMismatch"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.KeyValueTypeMismatch = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 203(0xcb, float:2.84E-43)
                java.lang.String r2 = "LoadFailed"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.LoadFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 204(0xcc, float:2.86E-43)
                java.lang.String r2 = "ValueMissing"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.ValueMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 205(0xcd, float:2.87E-43)
                java.lang.String r2 = "CreateBagSnapshotFailed"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.CreateBagSnapshotFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Bag
                r1 = 206(0xce, float:2.89E-43)
                java.lang.String r2 = "StorefrontMissing"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.StorefrontMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Bag[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Bag.$ENTRIES = r0
                return
        }

        private Bag(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Bag> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Bag valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Bag> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Bag r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Bag) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Bag[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Bag[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Bag[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Bag[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Bag
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00118VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$ChannelLink;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ChannelLinkFailed", "ChannelLinkParamsMissing", "ProductCodeMissing", "InlineAuthenticationFailed", "AccountMissing", "ChannelLinkInvalidBody", "ChannelLinkServerError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ChannelLink extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink AccountMissing = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink ChannelLinkFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink ChannelLinkInvalidBody = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink ChannelLinkParamsMissing = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink ChannelLinkServerError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink InlineAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink ProductCodeMissing = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkFailed
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r1 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkParamsMissing
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r2 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ProductCodeMissing
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r3 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.InlineAuthenticationFailed
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r4 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.AccountMissing
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r5 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkInvalidBody
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r6 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkServerError
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink[]{r0, r1, r2, r3, r4, r5, r6}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1400(0x578, float:1.962E-42)
                java.lang.String r2 = "ChannelLinkFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1401(0x579, float:1.963E-42)
                java.lang.String r2 = "ChannelLinkParamsMissing"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkParamsMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1402(0x57a, float:1.965E-42)
                java.lang.String r2 = "ProductCodeMissing"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ProductCodeMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1403(0x57b, float:1.966E-42)
                java.lang.String r2 = "InlineAuthenticationFailed"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.InlineAuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1404(0x57c, float:1.967E-42)
                java.lang.String r2 = "AccountMissing"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.AccountMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1405(0x57d, float:1.969E-42)
                java.lang.String r2 = "ChannelLinkInvalidBody"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkInvalidBody = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink
                r1 = 1406(0x57e, float:1.97E-42)
                java.lang.String r2 = "ChannelLinkServerError"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.ChannelLinkServerError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.$ENTRIES = r0
                return
        }

        private ChannelLink(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink> r0 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink r1 = (com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$ChannelLink[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\n\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000b\u001a\u00020\u0006R\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Companion;", "", "<init>", "()V", "entries", "", "", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "getEntries", "()Ljava/util/Map;", "fromInt", "code", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Companion $$INSTANCE = null;
        private static final java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.AMSErrorCode> entries = null;

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Companion r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Companion
                r0.<init>()
                com.apple.mediaservices.amskit.AMSErrorCode.Companion.$$INSTANCE = r0
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.getEntries()
                hi.a r1 = com.apple.mediaservices.amskit.AMSErrorCode.Accounts.getEntries()
                hi.a r2 = com.apple.mediaservices.amskit.AMSErrorCode.Bag.getEntries()
                hi.a r3 = com.apple.mediaservices.amskit.AMSErrorCode.Network.getEntries()
                hi.a r4 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.getEntries()
                hi.a r5 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.getEntries()
                hi.a r6 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.getEntries()
                hi.a r7 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.getEntries()
                hi.a r8 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.getEntries()
                hi.a r9 = com.apple.mediaservices.amskit.AMSErrorCode.Data.getEntries()
                hi.a r10 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.getEntries()
                hi.a r11 = com.apple.mediaservices.amskit.AMSErrorCode.Apple.getEntries()
                hi.a r12 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.getEntries()
                hi.a r13 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.getEntries()
                hi.a r14 = com.apple.mediaservices.amskit.AMSErrorCode.ChannelLink.getEntries()
                hi.a r15 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.getEntries()
                hi.a r16 = com.apple.mediaservices.amskit.AMSErrorCode.ICloud.getEntries()
                hi.a r17 = com.apple.mediaservices.amskit.AMSErrorCode.AgeAssurance.getEntries()
                r18 = r0
                r0 = 18
                hi.a[] r0 = new p169hi.a[r0]
                r19 = r0
                r0 = 0
                r19[r0] = r18
                r18 = 1
                r19[r18] = r1
                r1 = 2
                r19[r1] = r2
                r1 = 3
                r19[r1] = r3
                r1 = 4
                r19[r1] = r4
                r1 = 5
                r19[r1] = r5
                r1 = 6
                r19[r1] = r6
                r1 = 7
                r19[r1] = r7
                r1 = 8
                r19[r1] = r8
                r1 = 9
                r19[r1] = r9
                r1 = 10
                r19[r1] = r10
                r1 = 11
                r19[r1] = r11
                r1 = 12
                r19[r1] = r12
                r1 = 13
                r19[r1] = r13
                r1 = 14
                r19[r1] = r14
                r1 = 15
                r19[r1] = r15
                r1 = 16
                r19[r1] = r16
                r1 = 17
                r19[r1] = r17
                Fj.i r1 = p042bi.n.L(r19)
                Fj.o r2 = new Fj.o
                r2.<init>(r0)
                Fj.f r0 = Fj.p.v(r1, r2)
                java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
                r1.<init>()
                Fj.f$a r2 = new Fj.f$a
                r2.<init>(r0)
            Laf:
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lc8
                java.lang.Object r0 = r2.next()
                r3 = r0
                com.apple.mediaservices.amskit.AMSErrorCode r3 = (com.apple.mediaservices.amskit.AMSErrorCode) r3
                int r3 = r3.getValue()
                java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
                r1.put(r3, r0)
                goto Laf
            Lc8:
                com.apple.mediaservices.amskit.AMSErrorCode.Companion.entries = r1
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final com.apple.mediaservices.amskit.AMSErrorCode fromInt(int r1) {
                r0 = this;
                java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.AMSErrorCode> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Companion.entries
                java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
                java.lang.Object r0 = r0.get(r1)
                com.apple.mediaservices.amskit.AMSErrorCode r0 = (com.apple.mediaservices.amskit.AMSErrorCode) r0
                return r0
        }

        public final java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.AMSErrorCode> getEntries() {
                r0 = this;
                java.util.Map<java.lang.Integer, com.apple.mediaservices.amskit.AMSErrorCode> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Companion.entries
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000b\u001a\u00020\f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000ej\u0002\b\tj\u0002\b\n¨\u0006\u000f"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Compression;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "BufferTooSmall", "Unknown", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Compression extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Compression> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Compression[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Compression BufferTooSmall = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Compression Unknown = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Compression[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Compression r0 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.BufferTooSmall
                com.apple.mediaservices.amskit.AMSErrorCode$Compression r1 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.Unknown
                com.apple.mediaservices.amskit.AMSErrorCode$Compression[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Compression[]{r0, r1}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Compression r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Compression
                r1 = 800(0x320, float:1.121E-42)
                java.lang.String r2 = "BufferTooSmall"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Compression.BufferTooSmall = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Compression r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Compression
                r1 = 899(0x383, float:1.26E-42)
                java.lang.String r2 = "Unknown"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Compression.Unknown = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Compression[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Compression.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Compression.$ENTRIES = r0
                return
        }

        private Compression(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Compression> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Compression valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Compression> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Compression r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Compression) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Compression[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Compression[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Compression.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Compression[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Compression[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Compression
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\r\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Data;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "SaveValueFailed", "GetValueFailed", "DataTypeMismatch", "DatabaseError", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Data extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Data> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Data[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Data DataTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Data DatabaseError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Data GetValueFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Data SaveValueFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Data[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Data r0 = com.apple.mediaservices.amskit.AMSErrorCode.Data.SaveValueFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Data r1 = com.apple.mediaservices.amskit.AMSErrorCode.Data.GetValueFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Data r2 = com.apple.mediaservices.amskit.AMSErrorCode.Data.DataTypeMismatch
                com.apple.mediaservices.amskit.AMSErrorCode$Data r3 = com.apple.mediaservices.amskit.AMSErrorCode.Data.DatabaseError
                com.apple.mediaservices.amskit.AMSErrorCode$Data[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Data[]{r0, r1, r2, r3}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Data r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Data
                r1 = 900(0x384, float:1.261E-42)
                java.lang.String r2 = "SaveValueFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Data.SaveValueFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Data r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Data
                r1 = 901(0x385, float:1.263E-42)
                java.lang.String r2 = "GetValueFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Data.GetValueFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Data r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Data
                r1 = 902(0x386, float:1.264E-42)
                java.lang.String r2 = "DataTypeMismatch"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Data.DataTypeMismatch = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Data r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Data
                r1 = 903(0x387, float:1.265E-42)
                java.lang.String r2 = "DatabaseError"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Data.DatabaseError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Data[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Data.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Data.$ENTRIES = r0
                return
        }

        private Data(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Data> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Data.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Data valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Data> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Data.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Data r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Data) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Data[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Data[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Data.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Data[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Data[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Data
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u000e\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u0012"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Dialog;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "NoUrlProvider", "NoDefaultAction", "DialogInterrupt", "DialogActionNotFound", "Unknown", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Dialog extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Dialog> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Dialog[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Dialog DialogActionNotFound = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Dialog DialogInterrupt = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Dialog NoDefaultAction = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Dialog NoUrlProvider = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Dialog Unknown = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Dialog[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.NoUrlProvider
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r1 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.NoDefaultAction
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r2 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.DialogInterrupt
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r3 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.DialogActionNotFound
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r4 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.Unknown
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Dialog[]{r0, r1, r2, r3, r4}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Dialog
                r1 = 700(0x2bc, float:9.81E-43)
                java.lang.String r2 = "NoUrlProvider"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.NoUrlProvider = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Dialog
                r1 = 701(0x2bd, float:9.82E-43)
                java.lang.String r2 = "NoDefaultAction"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.NoDefaultAction = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Dialog
                r1 = 702(0x2be, float:9.84E-43)
                java.lang.String r2 = "DialogInterrupt"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.DialogInterrupt = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Dialog
                r1 = 703(0x2bf, float:9.85E-43)
                java.lang.String r2 = "DialogActionNotFound"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.DialogActionNotFound = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Dialog
                r1 = 799(0x31f, float:1.12E-42)
                java.lang.String r2 = "Unknown"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.Unknown = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Dialog.$ENTRIES = r0
                return
        }

        private Dialog(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Dialog> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Dialog valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Dialog> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Dialog) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Dialog[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Dialog.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Dialog[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Dialog[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Dialog
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010-\u001a\u00020.8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b/\u00100j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u00061"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$FairPlay;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MescalInitFailed", "MescalPrepareExchangeFailed", "MescalExchangeFailed", "MescalSignFailed", "MescalFailed", "GetHWInfoFailed", "MescalFetchCertificateFailed", "MescalResetFailed", "MescalSignPayloadFailed", "MescalSessionFailed", "AnisetteNotSupported", "ADISynchronizeFailed", "AnisetteSyncMachineFailed", "AnisetteProvisioningErase", "AnisetteProvisioningEnd", "AnisetteDeviceSupportInfo", "AnisetteOTPRequest", "AnisetteProvisioningStart", "AnisetteGetGUID", "AnisetteProvisioning", "FailedImportKeyBag", "FailedKeyBagSyncData", "FailedKeyBagInit", "FailedKeyBagNotSupported", "FailedFPDIAttrInit", "FailedFPDIAttrSetAttestationMode", "FailedFPDIAttrSetContextStashingPolicy", "FailedFPDICreate", "FailedFPDIInit", "FailedFPDISetup", "FailedFPDISign", "FailedFPDIDestroyAllContexts", "FailedFPDIConfigParse", "FailedFPDIInitNetworkError", "FailedFPDISetupNetworkError", "FailedFPDILoad", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum FairPlay extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.FairPlay> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.FairPlay[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay ADISynchronizeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteDeviceSupportInfo = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteGetGUID = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteOTPRequest = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteProvisioning = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteProvisioningEnd = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteProvisioningErase = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteProvisioningStart = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay AnisetteSyncMachineFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIAttrInit = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIAttrSetAttestationMode = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIAttrSetContextStashingPolicy = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIConfigParse = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDICreate = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIDestroyAllContexts = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIInit = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDIInitNetworkError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDILoad = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDISetup = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDISetupNetworkError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedFPDISign = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedImportKeyBag = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedKeyBagInit = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedKeyBagNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay FailedKeyBagSyncData = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay GetHWInfoFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalFetchCertificateFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalPrepareExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalResetFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalSessionFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalSignFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.FairPlay MescalSignPayloadFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.FairPlay[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r1 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalInitFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r2 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalPrepareExchangeFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r3 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalExchangeFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r4 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSignFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r5 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r6 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.GetHWInfoFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r7 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalFetchCertificateFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r8 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalResetFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r9 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSignPayloadFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r10 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSessionFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r11 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r12 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.ADISynchronizeFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r13 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteSyncMachineFailed
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r14 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningErase
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r15 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningEnd
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r16 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteDeviceSupportInfo
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r17 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteOTPRequest
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r18 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningStart
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r19 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteGetGUID
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r20 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioning
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r21 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedImportKeyBag
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r22 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagSyncData
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r23 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagInit
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r24 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r25 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrInit
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r26 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrSetAttestationMode
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r27 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrSetContextStashingPolicy
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r28 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDICreate
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r29 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIInit
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r30 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISetup
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r31 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISign
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r32 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIDestroyAllContexts
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r33 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIConfigParse
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r34 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIInitNetworkError
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r35 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISetupNetworkError
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r36 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDILoad
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.FairPlay[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 600(0x258, float:8.41E-43)
                java.lang.String r2 = "MescalInitFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalInitFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 601(0x259, float:8.42E-43)
                java.lang.String r2 = "MescalPrepareExchangeFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalPrepareExchangeFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 602(0x25a, float:8.44E-43)
                java.lang.String r2 = "MescalExchangeFailed"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalExchangeFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 603(0x25b, float:8.45E-43)
                java.lang.String r2 = "MescalSignFailed"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSignFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 604(0x25c, float:8.46E-43)
                java.lang.String r2 = "MescalFailed"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 605(0x25d, float:8.48E-43)
                java.lang.String r2 = "GetHWInfoFailed"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.GetHWInfoFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 606(0x25e, float:8.49E-43)
                java.lang.String r2 = "MescalFetchCertificateFailed"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalFetchCertificateFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 607(0x25f, float:8.5E-43)
                java.lang.String r2 = "MescalResetFailed"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalResetFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 608(0x260, float:8.52E-43)
                java.lang.String r2 = "MescalSignPayloadFailed"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSignPayloadFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 609(0x261, float:8.53E-43)
                java.lang.String r2 = "MescalSessionFailed"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.MescalSessionFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 650(0x28a, float:9.11E-43)
                java.lang.String r2 = "AnisetteNotSupported"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 651(0x28b, float:9.12E-43)
                java.lang.String r2 = "ADISynchronizeFailed"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.ADISynchronizeFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 652(0x28c, float:9.14E-43)
                java.lang.String r2 = "AnisetteSyncMachineFailed"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteSyncMachineFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 653(0x28d, float:9.15E-43)
                java.lang.String r2 = "AnisetteProvisioningErase"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningErase = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 654(0x28e, float:9.16E-43)
                java.lang.String r2 = "AnisetteProvisioningEnd"
                r3 = 14
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningEnd = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 655(0x28f, float:9.18E-43)
                java.lang.String r2 = "AnisetteDeviceSupportInfo"
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteDeviceSupportInfo = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 656(0x290, float:9.19E-43)
                java.lang.String r2 = "AnisetteOTPRequest"
                r3 = 16
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteOTPRequest = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 657(0x291, float:9.2E-43)
                java.lang.String r2 = "AnisetteProvisioningStart"
                r3 = 17
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioningStart = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 658(0x292, float:9.22E-43)
                java.lang.String r2 = "AnisetteGetGUID"
                r3 = 18
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteGetGUID = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 659(0x293, float:9.23E-43)
                java.lang.String r2 = "AnisetteProvisioning"
                r3 = 19
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.AnisetteProvisioning = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 660(0x294, float:9.25E-43)
                java.lang.String r2 = "FailedImportKeyBag"
                r3 = 20
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedImportKeyBag = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 661(0x295, float:9.26E-43)
                java.lang.String r2 = "FailedKeyBagSyncData"
                r3 = 21
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagSyncData = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 662(0x296, float:9.28E-43)
                java.lang.String r2 = "FailedKeyBagInit"
                r3 = 22
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagInit = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 663(0x297, float:9.29E-43)
                java.lang.String r2 = "FailedKeyBagNotSupported"
                r3 = 23
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedKeyBagNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 670(0x29e, float:9.39E-43)
                java.lang.String r2 = "FailedFPDIAttrInit"
                r3 = 24
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrInit = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 671(0x29f, float:9.4E-43)
                java.lang.String r2 = "FailedFPDIAttrSetAttestationMode"
                r3 = 25
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrSetAttestationMode = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 672(0x2a0, float:9.42E-43)
                java.lang.String r2 = "FailedFPDIAttrSetContextStashingPolicy"
                r3 = 26
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIAttrSetContextStashingPolicy = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 673(0x2a1, float:9.43E-43)
                java.lang.String r2 = "FailedFPDICreate"
                r3 = 27
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDICreate = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 674(0x2a2, float:9.44E-43)
                java.lang.String r2 = "FailedFPDIInit"
                r3 = 28
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIInit = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 675(0x2a3, float:9.46E-43)
                java.lang.String r2 = "FailedFPDISetup"
                r3 = 29
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISetup = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 676(0x2a4, float:9.47E-43)
                java.lang.String r2 = "FailedFPDISign"
                r3 = 30
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISign = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 677(0x2a5, float:9.49E-43)
                java.lang.String r2 = "FailedFPDIDestroyAllContexts"
                r3 = 31
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIDestroyAllContexts = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 678(0x2a6, float:9.5E-43)
                java.lang.String r2 = "FailedFPDIConfigParse"
                r3 = 32
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIConfigParse = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 679(0x2a7, float:9.51E-43)
                java.lang.String r2 = "FailedFPDIInitNetworkError"
                r3 = 33
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDIInitNetworkError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 680(0x2a8, float:9.53E-43)
                java.lang.String r2 = "FailedFPDISetupNetworkError"
                r3 = 34
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDISetupNetworkError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r0 = new com.apple.mediaservices.amskit.AMSErrorCode$FairPlay
                r1 = 681(0x2a9, float:9.54E-43)
                java.lang.String r2 = "FailedFPDILoad"
                r3 = 35
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.FailedFPDILoad = r0
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.$ENTRIES = r0
                return
        }

        private FairPlay(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.FairPlay> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.FairPlay valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$FairPlay> r0 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay r1 = (com.apple.mediaservices.amskit.AMSErrorCode.FairPlay) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.FairPlay[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.FairPlay.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$FairPlay[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.FairPlay[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Fairplay
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u001f\u001a\u00020 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Generic;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "Ok", "Unknown", "Cancelled", "InconsistentState", "InvalidArgument", "InvalidType", "NoBag", "NoProvider", "NotFound", "NotSupported", "Timeout", "UserCancelled", "FailedToGetDeviceId", "ValueMissing", "OutOfMemory", "Busy", "Exists", "IoError", "PatternMatchingFailed", "PermissionDenied", "FileSystemError", "PlayServicesUnavailable", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Generic extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Generic> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Generic[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Busy = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Cancelled = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Exists = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic FailedToGetDeviceId = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic FileSystemError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic InconsistentState = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic InvalidArgument = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic InvalidType = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic IoError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic NoBag = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic NoProvider = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic NotFound = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic NotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Ok = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic OutOfMemory = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic PatternMatchingFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic PermissionDenied = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic PlayServicesUnavailable = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Timeout = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic Unknown = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic UserCancelled = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Generic ValueMissing = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Generic[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Ok
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r2 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Unknown
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r3 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Cancelled
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r4 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.InconsistentState
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r5 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.InvalidArgument
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r6 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.InvalidType
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r7 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NoBag
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r8 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NoProvider
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r9 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotFound
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r10 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r11 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Timeout
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r12 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r13 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.FailedToGetDeviceId
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r14 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.ValueMissing
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r15 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.OutOfMemory
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r16 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Busy
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r17 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.Exists
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r18 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.IoError
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r19 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.PatternMatchingFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r20 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.PermissionDenied
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r21 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.FileSystemError
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r22 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.PlayServicesUnavailable
                com.apple.mediaservices.amskit.AMSErrorCode$Generic[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Generic[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Ok"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Ok = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Unknown"
                r2 = 1
                r3 = 999(0x3e7, float:1.4E-42)
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Unknown = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Cancelled"
                r3 = 2
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Cancelled = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "InconsistentState"
                r2 = 3
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.InconsistentState = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "InvalidArgument"
                r3 = 4
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.InvalidArgument = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "InvalidType"
                r2 = 5
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.InvalidType = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "NoBag"
                r3 = 6
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.NoBag = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "NoProvider"
                r2 = 7
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.NoProvider = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "NotFound"
                r3 = 8
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotFound = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "NotSupported"
                r2 = 9
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.NotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Timeout"
                r3 = 10
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Timeout = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "UserCancelled"
                r2 = 11
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.UserCancelled = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "FailedToGetDeviceId"
                r3 = 12
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.FailedToGetDeviceId = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "ValueMissing"
                r2 = 13
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.ValueMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "OutOfMemory"
                r3 = 14
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.OutOfMemory = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Busy"
                r2 = 15
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Busy = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "Exists"
                r3 = 16
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.Exists = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "IoError"
                r2 = 17
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.IoError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "PatternMatchingFailed"
                r3 = 18
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.PatternMatchingFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "PermissionDenied"
                r2 = 19
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.PermissionDenied = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "FileSystemError"
                r3 = 20
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.FileSystemError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Generic
                java.lang.String r1 = "PlayServicesUnavailable"
                r2 = 21
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.PlayServicesUnavailable = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Generic[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Generic.$ENTRIES = r0
                return
        }

        private Generic(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Generic> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Generic valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Generic> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Generic r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Generic) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Generic[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Generic[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Generic.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Generic[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Generic[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$ICloud;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "AuthenticationFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum ICloud extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.ICloud> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.ICloud[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.ICloud AuthenticationFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.ICloud[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud r0 = com.apple.mediaservices.amskit.AMSErrorCode.ICloud.AuthenticationFailed
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.ICloud[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud r0 = new com.apple.mediaservices.amskit.AMSErrorCode$ICloud
                r1 = 1600(0x640, float:2.242E-42)
                java.lang.String r2 = "AuthenticationFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.ICloud.AuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.ICloud.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.ICloud.$ENTRIES = r0
                return
        }

        private ICloud(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.ICloud> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.ICloud.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.ICloud valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$ICloud> r0 = com.apple.mediaservices.amskit.AMSErrorCode.ICloud.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud r1 = (com.apple.mediaservices.amskit.AMSErrorCode.ICloud) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.ICloud[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.ICloud.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$ICloud[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.ICloud[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.ICloud
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010#\u001a\u00020$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"¨\u0006'"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$IdMS;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ConfigFailed", "SrpInitFailed", "SrpCompleteFailed", "M2Mismatch", "IdmsResponseError", "IdmsAccountLoginFailed", "FetchUserInfoFailed", "HeartBeatFailed", "IdmsUpgradeFailed", "SecondaryAuthFailed", "ConfigValueMissing", "IdmsAccountCKLoginFailed", "CanCreateProfileFailed", "IdmsServiceError", "BackoffInfoMissing", "BackoffInfoMalformed", "BootstrapFailed", "UpgradeTokenFailed", "BackfillTokensFailed", "MissingPETToken", "SrpCompleteParseFailed", "SrpInitParseFailed", "SrpSPDDecodeFailed", "ValueMissing", "MissingTokenHeaders", "SignOutFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum IdMS extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.IdMS> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.IdMS[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS BackfillTokensFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS BackoffInfoMalformed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS BackoffInfoMissing = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS BootstrapFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS CanCreateProfileFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS ConfigFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS ConfigValueMissing = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS FetchUserInfoFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS HeartBeatFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS IdmsAccountCKLoginFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS IdmsAccountLoginFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS IdmsResponseError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS IdmsServiceError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS IdmsUpgradeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS M2Mismatch = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS MissingPETToken = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS MissingTokenHeaders = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SecondaryAuthFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SignOutFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SrpCompleteFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SrpCompleteParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SrpInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SrpInitParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS SrpSPDDecodeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS UpgradeTokenFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.IdMS ValueMissing = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.IdMS[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r1 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ConfigFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r2 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpInitFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r3 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpCompleteFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r4 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.M2Mismatch
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r5 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsResponseError
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r6 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsAccountLoginFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r7 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.FetchUserInfoFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r8 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.HeartBeatFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r9 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsUpgradeFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r10 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SecondaryAuthFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r11 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ConfigValueMissing
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r12 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsAccountCKLoginFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r13 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.CanCreateProfileFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r14 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsServiceError
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r15 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackoffInfoMissing
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r16 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackoffInfoMalformed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r17 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BootstrapFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r18 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.UpgradeTokenFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r19 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackfillTokensFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r20 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.MissingPETToken
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r21 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpCompleteParseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r22 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpInitParseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r23 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpSPDDecodeFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r24 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ValueMissing
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r25 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.MissingTokenHeaders
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r26 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SignOutFailed
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.IdMS[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1200(0x4b0, float:1.682E-42)
                java.lang.String r2 = "ConfigFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ConfigFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1201(0x4b1, float:1.683E-42)
                java.lang.String r2 = "SrpInitFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpInitFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1202(0x4b2, float:1.684E-42)
                java.lang.String r2 = "SrpCompleteFailed"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpCompleteFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1203(0x4b3, float:1.686E-42)
                java.lang.String r2 = "M2Mismatch"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.M2Mismatch = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1204(0x4b4, float:1.687E-42)
                java.lang.String r2 = "IdmsResponseError"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsResponseError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1205(0x4b5, float:1.689E-42)
                java.lang.String r2 = "IdmsAccountLoginFailed"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsAccountLoginFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1206(0x4b6, float:1.69E-42)
                java.lang.String r2 = "FetchUserInfoFailed"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.FetchUserInfoFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1207(0x4b7, float:1.691E-42)
                java.lang.String r2 = "HeartBeatFailed"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.HeartBeatFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1208(0x4b8, float:1.693E-42)
                java.lang.String r2 = "IdmsUpgradeFailed"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsUpgradeFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1209(0x4b9, float:1.694E-42)
                java.lang.String r2 = "SecondaryAuthFailed"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SecondaryAuthFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1210(0x4ba, float:1.696E-42)
                java.lang.String r2 = "ConfigValueMissing"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ConfigValueMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1211(0x4bb, float:1.697E-42)
                java.lang.String r2 = "IdmsAccountCKLoginFailed"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsAccountCKLoginFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1212(0x4bc, float:1.698E-42)
                java.lang.String r2 = "CanCreateProfileFailed"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.CanCreateProfileFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1213(0x4bd, float:1.7E-42)
                java.lang.String r2 = "IdmsServiceError"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.IdmsServiceError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1214(0x4be, float:1.701E-42)
                java.lang.String r2 = "BackoffInfoMissing"
                r3 = 14
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackoffInfoMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1215(0x4bf, float:1.703E-42)
                java.lang.String r2 = "BackoffInfoMalformed"
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackoffInfoMalformed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1216(0x4c0, float:1.704E-42)
                java.lang.String r2 = "BootstrapFailed"
                r3 = 16
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BootstrapFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1217(0x4c1, float:1.705E-42)
                java.lang.String r2 = "UpgradeTokenFailed"
                r3 = 17
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.UpgradeTokenFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1218(0x4c2, float:1.707E-42)
                java.lang.String r2 = "BackfillTokensFailed"
                r3 = 18
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.BackfillTokensFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1219(0x4c3, float:1.708E-42)
                java.lang.String r2 = "MissingPETToken"
                r3 = 19
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.MissingPETToken = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1220(0x4c4, float:1.71E-42)
                java.lang.String r2 = "SrpCompleteParseFailed"
                r3 = 20
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpCompleteParseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1221(0x4c5, float:1.711E-42)
                java.lang.String r2 = "SrpInitParseFailed"
                r3 = 21
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpInitParseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1222(0x4c6, float:1.712E-42)
                java.lang.String r2 = "SrpSPDDecodeFailed"
                r3 = 22
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SrpSPDDecodeFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1223(0x4c7, float:1.714E-42)
                java.lang.String r2 = "ValueMissing"
                r3 = 23
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.ValueMissing = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1224(0x4c8, float:1.715E-42)
                java.lang.String r2 = "MissingTokenHeaders"
                r3 = 24
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.MissingTokenHeaders = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r0 = new com.apple.mediaservices.amskit.AMSErrorCode$IdMS
                r1 = 1225(0x4c9, float:1.717E-42)
                java.lang.String r2 = "SignOutFailed"
                r3 = 25
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.SignOutFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.IdMS.$ENTRIES = r0
                return
        }

        private IdMS(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.IdMS> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.IdMS valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$IdMS> r0 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS r1 = (com.apple.mediaservices.amskit.AMSErrorCode.IdMS) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.IdMS[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.IdMS.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$IdMS[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.IdMS[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Idms
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\"\u001a\u00020#8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010%j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006&"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$JNI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "JniError", "MakeMediaTokenFailed", "UnknownExceptionType", "AndroidErrnoException", "JniCallObjectMethodFailed", "JniCallVoidMethodFailed", "JniCallBooleanMethodFailed", "JniCallLongMethodFailed", "JniStaticObjectMethodFailed", "JniFindClassFailed", "JniGetFieldIdFailed", "JniGetStaticFieldFailed", "JniGetLongFieldFailed", "JniGetIntFieldFailed", "JniFindObjectFieldFailed", "JniFindStaticObjectFieldFailed", "JniFindStaticObjectFieldNullableFailed", "JniGetObjectFieldFailed", "JniGetStaticObjectFieldFailed", "JniGetObjectFieldNullableFailed", "JniGetMethodIdFailed", "JniGetObjectClass", "JniGetStaticMethodID", "JniNewObjectFailed", "JniGetStringArrayFieldFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum JNI extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.JNI> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.JNI[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI AndroidErrnoException = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniCallBooleanMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniCallLongMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniCallObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniCallVoidMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniFindClassFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniFindObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniFindStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniFindStaticObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetFieldIdFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetIntFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetLongFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetMethodIdFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetObjectClass = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetStaticFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetStaticMethodID = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniGetStringArrayFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniNewObjectFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI JniStaticObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI MakeMediaTokenFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.JNI UnknownExceptionType = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.JNI[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r1 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniError
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r2 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.MakeMediaTokenFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r3 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.UnknownExceptionType
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r4 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.AndroidErrnoException
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r5 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallObjectMethodFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r6 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallVoidMethodFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r7 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallBooleanMethodFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r8 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallLongMethodFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r9 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniStaticObjectMethodFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r10 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindClassFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r11 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetFieldIdFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r12 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r13 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetLongFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r14 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetIntFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r15 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindObjectFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r16 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindStaticObjectFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r17 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindStaticObjectFieldNullableFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r18 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r19 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticObjectFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r20 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectFieldNullableFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r21 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetMethodIdFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r22 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectClass
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r23 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticMethodID
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r24 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniNewObjectFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r25 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStringArrayFieldFailed
                com.apple.mediaservices.amskit.AMSErrorCode$JNI[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.JNI[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 500(0x1f4, float:7.0E-43)
                java.lang.String r2 = "JniError"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 501(0x1f5, float:7.02E-43)
                java.lang.String r2 = "MakeMediaTokenFailed"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.MakeMediaTokenFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 502(0x1f6, float:7.03E-43)
                java.lang.String r2 = "UnknownExceptionType"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.UnknownExceptionType = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 503(0x1f7, float:7.05E-43)
                java.lang.String r2 = "AndroidErrnoException"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.AndroidErrnoException = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 554(0x22a, float:7.76E-43)
                java.lang.String r2 = "JniCallObjectMethodFailed"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallObjectMethodFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 555(0x22b, float:7.78E-43)
                java.lang.String r2 = "JniCallVoidMethodFailed"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallVoidMethodFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 556(0x22c, float:7.79E-43)
                java.lang.String r2 = "JniCallBooleanMethodFailed"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallBooleanMethodFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 557(0x22d, float:7.8E-43)
                java.lang.String r2 = "JniCallLongMethodFailed"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniCallLongMethodFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 558(0x22e, float:7.82E-43)
                java.lang.String r2 = "JniStaticObjectMethodFailed"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniStaticObjectMethodFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 559(0x22f, float:7.83E-43)
                java.lang.String r2 = "JniFindClassFailed"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindClassFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 560(0x230, float:7.85E-43)
                java.lang.String r2 = "JniGetFieldIdFailed"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetFieldIdFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 561(0x231, float:7.86E-43)
                java.lang.String r2 = "JniGetStaticFieldFailed"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 562(0x232, float:7.88E-43)
                java.lang.String r2 = "JniGetLongFieldFailed"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetLongFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 563(0x233, float:7.89E-43)
                java.lang.String r2 = "JniGetIntFieldFailed"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetIntFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 564(0x234, float:7.9E-43)
                java.lang.String r2 = "JniFindObjectFieldFailed"
                r3 = 14
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 565(0x235, float:7.92E-43)
                java.lang.String r2 = "JniFindStaticObjectFieldFailed"
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 566(0x236, float:7.93E-43)
                java.lang.String r2 = "JniFindStaticObjectFieldNullableFailed"
                r3 = 16
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniFindStaticObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 567(0x237, float:7.95E-43)
                java.lang.String r2 = "JniGetObjectFieldFailed"
                r3 = 17
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 568(0x238, float:7.96E-43)
                java.lang.String r2 = "JniGetStaticObjectFieldFailed"
                r3 = 18
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 569(0x239, float:7.97E-43)
                java.lang.String r2 = "JniGetObjectFieldNullableFailed"
                r3 = 19
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 570(0x23a, float:7.99E-43)
                java.lang.String r2 = "JniGetMethodIdFailed"
                r3 = 20
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetMethodIdFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 571(0x23b, float:8.0E-43)
                java.lang.String r2 = "JniGetObjectClass"
                r3 = 21
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetObjectClass = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 572(0x23c, float:8.02E-43)
                java.lang.String r2 = "JniGetStaticMethodID"
                r3 = 22
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStaticMethodID = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 573(0x23d, float:8.03E-43)
                java.lang.String r2 = "JniNewObjectFailed"
                r3 = 23
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniNewObjectFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$JNI
                r1 = 574(0x23e, float:8.04E-43)
                java.lang.String r2 = "JniGetStringArrayFieldFailed"
                r3 = 24
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniGetStringArrayFieldFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$JNI[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.JNI.$ENTRIES = r0
                return
        }

        private JNI(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.JNI> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.JNI valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$JNI> r0 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$JNI r1 = (com.apple.mediaservices.amskit.AMSErrorCode.JNI) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.JNI[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$JNI[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$JNI[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.JNI[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0014\u001a\u00020\u00158VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0017j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$MediaAPI;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "MediaTokenServiceDisabled", "MediaTokenExpired", "MediaTokenRequestThrottled", "MediaTokenInvalid", "MediaBuildURLFailed", "MediaResourceNotFound", "MediaTokenLoadFailed", "MediaTokenSaveFailed", "NoStorefront", "ParseTokenFailed", "MediaTokenFetchFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum MediaAPI extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaBuildURLFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaResourceNotFound = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenExpired = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenFetchFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenInvalid = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenLoadFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenRequestThrottled = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenSaveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI MediaTokenServiceDisabled = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI NoStorefront = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI ParseTokenFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenServiceDisabled
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r1 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenExpired
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r2 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenRequestThrottled
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r3 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenInvalid
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r4 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaBuildURLFailed
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r5 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaResourceNotFound
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r6 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenLoadFailed
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r7 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenSaveFailed
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r8 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.NoStorefront
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r9 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.ParseTokenFailed
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r10 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenFetchFailed
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 400(0x190, float:5.6E-43)
                java.lang.String r2 = "MediaTokenServiceDisabled"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenServiceDisabled = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 401(0x191, float:5.62E-43)
                java.lang.String r2 = "MediaTokenExpired"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenExpired = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 402(0x192, float:5.63E-43)
                java.lang.String r2 = "MediaTokenRequestThrottled"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenRequestThrottled = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 403(0x193, float:5.65E-43)
                java.lang.String r2 = "MediaTokenInvalid"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenInvalid = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 404(0x194, float:5.66E-43)
                java.lang.String r2 = "MediaBuildURLFailed"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaBuildURLFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 405(0x195, float:5.68E-43)
                java.lang.String r2 = "MediaResourceNotFound"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaResourceNotFound = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 406(0x196, float:5.69E-43)
                java.lang.String r2 = "MediaTokenLoadFailed"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenLoadFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 407(0x197, float:5.7E-43)
                java.lang.String r2 = "MediaTokenSaveFailed"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenSaveFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 408(0x198, float:5.72E-43)
                java.lang.String r2 = "NoStorefront"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.NoStorefront = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 409(0x199, float:5.73E-43)
                java.lang.String r2 = "ParseTokenFailed"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.ParseTokenFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r0 = new com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI
                r1 = 410(0x19a, float:5.75E-43)
                java.lang.String r2 = "MediaTokenFetchFailed"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.MediaTokenFetchFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.$ENTRIES = r0
                return
        }

        private MediaAPI(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI> r0 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI r1 = (com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$MediaAPI[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.MediaAPI[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.MediaAPI
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Metrics;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "EnqueueEventFailed", "MetricsDbError", "InvalidMetricsIdentifier", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Metrics extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Metrics> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Metrics[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Metrics EnqueueEventFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Metrics InvalidMetricsIdentifier = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Metrics MetricsDbError = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Metrics[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r0 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.EnqueueEventFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r1 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.MetricsDbError
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r2 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.InvalidMetricsIdentifier
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Metrics[]{r0, r1, r2}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Metrics
                r1 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r2 = "EnqueueEventFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Metrics.EnqueueEventFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Metrics
                r1 = 1001(0x3e9, float:1.403E-42)
                java.lang.String r2 = "MetricsDbError"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Metrics.MetricsDbError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Metrics
                r1 = 1002(0x3ea, float:1.404E-42)
                java.lang.String r2 = "InvalidMetricsIdentifier"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Metrics.InvalidMetricsIdentifier = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Metrics.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Metrics.$ENTRIES = r0
                return
        }

        private Metrics(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Metrics> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Metrics valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Metrics> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Metrics) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Metrics[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Metrics.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Metrics[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Metrics[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Metrics
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0017\u001a\u00020\u00188VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u001b"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Network;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "InvalidRequest", "InvalidResponse", "UnknownContentType", "BodyNotObjectType", "FinanceError", "MaxRetryCount", "NotTrusted", "FailedToConnect", "InvalidBody", "MissingSignedActionHeaders", "MissingSignedActionField", "MissingRedirectHeaderValue", "NetworkInitFailed", "TryAgainLater", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Network extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Network> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Network[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network BodyNotObjectType = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network FailedToConnect = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network FinanceError = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network InvalidBody = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network InvalidRequest = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network InvalidResponse = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network MaxRetryCount = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network MissingRedirectHeaderValue = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network MissingSignedActionField = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network MissingSignedActionHeaders = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network NetworkInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network NotTrusted = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network TryAgainLater = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Network UnknownContentType = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Network[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidRequest
                com.apple.mediaservices.amskit.AMSErrorCode$Network r1 = com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidResponse
                com.apple.mediaservices.amskit.AMSErrorCode$Network r2 = com.apple.mediaservices.amskit.AMSErrorCode.Network.UnknownContentType
                com.apple.mediaservices.amskit.AMSErrorCode$Network r3 = com.apple.mediaservices.amskit.AMSErrorCode.Network.BodyNotObjectType
                com.apple.mediaservices.amskit.AMSErrorCode$Network r4 = com.apple.mediaservices.amskit.AMSErrorCode.Network.FinanceError
                com.apple.mediaservices.amskit.AMSErrorCode$Network r5 = com.apple.mediaservices.amskit.AMSErrorCode.Network.MaxRetryCount
                com.apple.mediaservices.amskit.AMSErrorCode$Network r6 = com.apple.mediaservices.amskit.AMSErrorCode.Network.NotTrusted
                com.apple.mediaservices.amskit.AMSErrorCode$Network r7 = com.apple.mediaservices.amskit.AMSErrorCode.Network.FailedToConnect
                com.apple.mediaservices.amskit.AMSErrorCode$Network r8 = com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidBody
                com.apple.mediaservices.amskit.AMSErrorCode$Network r9 = com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingSignedActionHeaders
                com.apple.mediaservices.amskit.AMSErrorCode$Network r10 = com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingSignedActionField
                com.apple.mediaservices.amskit.AMSErrorCode$Network r11 = com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingRedirectHeaderValue
                com.apple.mediaservices.amskit.AMSErrorCode$Network r12 = com.apple.mediaservices.amskit.AMSErrorCode.Network.NetworkInitFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Network r13 = com.apple.mediaservices.amskit.AMSErrorCode.Network.TryAgainLater
                com.apple.mediaservices.amskit.AMSErrorCode$Network[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Network[]{r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 300(0x12c, float:4.2E-43)
                java.lang.String r2 = "InvalidRequest"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidRequest = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 301(0x12d, float:4.22E-43)
                java.lang.String r2 = "InvalidResponse"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidResponse = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 302(0x12e, float:4.23E-43)
                java.lang.String r2 = "UnknownContentType"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.UnknownContentType = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 303(0x12f, float:4.25E-43)
                java.lang.String r2 = "BodyNotObjectType"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.BodyNotObjectType = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 305(0x131, float:4.27E-43)
                java.lang.String r2 = "FinanceError"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.FinanceError = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 306(0x132, float:4.29E-43)
                java.lang.String r2 = "MaxRetryCount"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.MaxRetryCount = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 309(0x135, float:4.33E-43)
                java.lang.String r2 = "NotTrusted"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.NotTrusted = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 310(0x136, float:4.34E-43)
                java.lang.String r2 = "FailedToConnect"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.FailedToConnect = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 311(0x137, float:4.36E-43)
                java.lang.String r2 = "InvalidBody"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.InvalidBody = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 312(0x138, float:4.37E-43)
                java.lang.String r2 = "MissingSignedActionHeaders"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingSignedActionHeaders = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 313(0x139, float:4.39E-43)
                java.lang.String r2 = "MissingSignedActionField"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingSignedActionField = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 314(0x13a, float:4.4E-43)
                java.lang.String r2 = "MissingRedirectHeaderValue"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.MissingRedirectHeaderValue = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 315(0x13b, float:4.41E-43)
                java.lang.String r2 = "NetworkInitFailed"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.NetworkInitFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Network
                r1 = 316(0x13c, float:4.43E-43)
                java.lang.String r2 = "TryAgainLater"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.TryAgainLater = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Network[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Network.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Network.$ENTRIES = r0
                return
        }

        private Network(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Network> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Network.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Network valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Network> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Network.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Network r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Network) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Network[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Network[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Network.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Network[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Network[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Network
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\u000b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rj\u0002\b\t¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$Purchase;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "PurchaseFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Purchase extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.Purchase> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Purchase[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.Purchase PurchaseFailed = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.Purchase[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase r0 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.Purchase[]{r0}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase r0 = new com.apple.mediaservices.amskit.AMSErrorCode$Purchase
                r1 = 1300(0x514, float:1.822E-42)
                java.lang.String r2 = "PurchaseFailed"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.Purchase.PurchaseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.Purchase.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.Purchase.$ENTRIES = r0
                return
        }

        private Purchase(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.Purchase> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Purchase valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$Purchase> r0 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase r1 = (com.apple.mediaservices.amskit.AMSErrorCode.Purchase) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.Purchase[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.Purchase.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$Purchase[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.Purchase[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.Purchase
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0081\u0002\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010!\u001a\u00020\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b ¨\u0006%"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSErrorCode$WebContainer;", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "UsePrimaryKeychainNotSupported", "IncludeAuthKitTokensNotSupported", "IncludeiCloudTokensNotSupported", "RequiresCellularAccessNotSupported", "MescalNotSupported", "FailedToGetJSAccount", "FailedToGetAccountFromDSID", "FailedToGetAccountFromContext", "FeatureNotSupported", "NetworkActionParseFailed", "NetworkActionRunFailed", "NetworkActionInvalidHeader", "NetworkActionInvalidMethod", "NetworkActionInvalidUrl", "NetworkActionExecuteFailed", "NetworkActionParseResultFailed", "MetricsActionFailedToEnqueueMetrics", "InvalidPageModel", "FetchMetricsIdentifierActionParseFailed", "FetchMetricsIdentifierActionRunFailed", "FetchMetricsIdentifierActionInvalidArgument", "FetchMetricsIdentifierActionMissingProvider", "DialogActionParseFailed", "ResolveFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum WebContainer extends java.lang.Enum<com.apple.mediaservices.amskit.AMSErrorCode.WebContainer> implements com.apple.mediaservices.amskit.AMSErrorCode {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.WebContainer[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer DialogActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FailedToGetAccountFromContext = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FailedToGetAccountFromDSID = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FailedToGetJSAccount = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FeatureNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FetchMetricsIdentifierActionInvalidArgument = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FetchMetricsIdentifierActionMissingProvider = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FetchMetricsIdentifierActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer FetchMetricsIdentifierActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer IncludeAuthKitTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer IncludeiCloudTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer InvalidPageModel = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer MescalNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer MetricsActionFailedToEnqueueMetrics = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionExecuteFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionInvalidHeader = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionInvalidMethod = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionInvalidUrl = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionParseResultFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer NetworkActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer RequiresCellularAccessNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer ResolveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSErrorCode.WebContainer UsePrimaryKeychainNotSupported = null;
        private final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSErrorCode.WebContainer[] $values() {
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r1 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.UsePrimaryKeychainNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r2 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.IncludeAuthKitTokensNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r3 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.IncludeiCloudTokensNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r4 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.RequiresCellularAccessNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r5 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.MescalNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r6 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetJSAccount
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r7 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetAccountFromDSID
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r8 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetAccountFromContext
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r9 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FeatureNotSupported
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r10 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionParseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r11 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionRunFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r12 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidHeader
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r13 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidMethod
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r14 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidUrl
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r15 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionExecuteFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r16 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionParseResultFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r17 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.MetricsActionFailedToEnqueueMetrics
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r18 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.InvalidPageModel
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r19 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionParseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r20 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionRunFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r21 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionInvalidArgument
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r22 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionMissingProvider
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r23 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.DialogActionParseFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r24 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.ResolveFailed
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer[] r0 = new com.apple.mediaservices.amskit.AMSErrorCode.WebContainer[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1500(0x5dc, float:2.102E-42)
                java.lang.String r2 = "UsePrimaryKeychainNotSupported"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.UsePrimaryKeychainNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1501(0x5dd, float:2.103E-42)
                java.lang.String r2 = "IncludeAuthKitTokensNotSupported"
                r3 = 1
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.IncludeAuthKitTokensNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1502(0x5de, float:2.105E-42)
                java.lang.String r2 = "IncludeiCloudTokensNotSupported"
                r3 = 2
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.IncludeiCloudTokensNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1503(0x5df, float:2.106E-42)
                java.lang.String r2 = "RequiresCellularAccessNotSupported"
                r3 = 3
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.RequiresCellularAccessNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1504(0x5e0, float:2.108E-42)
                java.lang.String r2 = "MescalNotSupported"
                r3 = 4
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.MescalNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1505(0x5e1, float:2.109E-42)
                java.lang.String r2 = "FailedToGetJSAccount"
                r3 = 5
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetJSAccount = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1506(0x5e2, float:2.11E-42)
                java.lang.String r2 = "FailedToGetAccountFromDSID"
                r3 = 6
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetAccountFromDSID = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1507(0x5e3, float:2.112E-42)
                java.lang.String r2 = "FailedToGetAccountFromContext"
                r3 = 7
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FailedToGetAccountFromContext = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1508(0x5e4, float:2.113E-42)
                java.lang.String r2 = "FeatureNotSupported"
                r3 = 8
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FeatureNotSupported = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1510(0x5e6, float:2.116E-42)
                java.lang.String r2 = "NetworkActionParseFailed"
                r3 = 9
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1511(0x5e7, float:2.117E-42)
                java.lang.String r2 = "NetworkActionRunFailed"
                r3 = 10
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionRunFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1512(0x5e8, float:2.119E-42)
                java.lang.String r2 = "NetworkActionInvalidHeader"
                r3 = 11
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidHeader = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1513(0x5e9, float:2.12E-42)
                java.lang.String r2 = "NetworkActionInvalidMethod"
                r3 = 12
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidMethod = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1514(0x5ea, float:2.122E-42)
                java.lang.String r2 = "NetworkActionInvalidUrl"
                r3 = 13
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionInvalidUrl = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1515(0x5eb, float:2.123E-42)
                java.lang.String r2 = "NetworkActionExecuteFailed"
                r3 = 14
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionExecuteFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1516(0x5ec, float:2.124E-42)
                java.lang.String r2 = "NetworkActionParseResultFailed"
                r3 = 15
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.NetworkActionParseResultFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1517(0x5ed, float:2.126E-42)
                java.lang.String r2 = "MetricsActionFailedToEnqueueMetrics"
                r3 = 16
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.MetricsActionFailedToEnqueueMetrics = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1518(0x5ee, float:2.127E-42)
                java.lang.String r2 = "InvalidPageModel"
                r3 = 17
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.InvalidPageModel = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1519(0x5ef, float:2.129E-42)
                java.lang.String r2 = "FetchMetricsIdentifierActionParseFailed"
                r3 = 18
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1520(0x5f0, float:2.13E-42)
                java.lang.String r2 = "FetchMetricsIdentifierActionRunFailed"
                r3 = 19
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionRunFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1521(0x5f1, float:2.131E-42)
                java.lang.String r2 = "FetchMetricsIdentifierActionInvalidArgument"
                r3 = 20
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionInvalidArgument = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1522(0x5f2, float:2.133E-42)
                java.lang.String r2 = "FetchMetricsIdentifierActionMissingProvider"
                r3 = 21
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.FetchMetricsIdentifierActionMissingProvider = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1523(0x5f3, float:2.134E-42)
                java.lang.String r2 = "DialogActionParseFailed"
                r3 = 22
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.DialogActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r0 = new com.apple.mediaservices.amskit.AMSErrorCode$WebContainer
                r1 = 1524(0x5f4, float:2.136E-42)
                java.lang.String r2 = "ResolveFailed"
                r3 = 23
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.ResolveFailed = r0
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer[] r0 = $values()
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.$ENTRIES = r0
                return
        }

        private WebContainer(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSErrorCode.WebContainer> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.WebContainer valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSErrorCode$WebContainer> r0 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer r1 = (com.apple.mediaservices.amskit.AMSErrorCode.WebContainer) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSErrorCode.WebContainer[] values() {
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer[] r0 = com.apple.mediaservices.amskit.AMSErrorCode.WebContainer.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSErrorCode$WebContainer[] r0 = (com.apple.mediaservices.amskit.AMSErrorCode.WebContainer[]) r0
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r0 = this;
                com.apple.mediaservices.amskit.AMSException$Category r0 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
                return r0
        }

        @Override // com.apple.mediaservices.amskit.AMSErrorCode
        public int getValue() {
                r0 = this;
                int r0 = r0.value
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.AMSErrorCode$Companion r0 = com.apple.mediaservices.amskit.AMSErrorCode.Companion.$$INSTANCE
            com.apple.mediaservices.amskit.AMSErrorCode.Companion = r0
            return
    }

    com.apple.mediaservices.amskit.AMSException.Category getCategory();

    int getValue();
}
