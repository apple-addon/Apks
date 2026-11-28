package com.apple.mediaservices.amskit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0016\u0018\u0000 \"2\u00060\u0001j\u0002`\u0002:\u0003 !\"B;\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rBE\b\u0012\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0011BE\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0013B;\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0010\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0014BE\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0016BC\b\u0017\u0012\u0006\u0010\u000e\u001a\u00020\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0018\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\u0019J\b\u0010\u001f\u001a\u00020\u0006H\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\u00020\u00158\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0012\u001a\u00020\u00068FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u001d\u0010\u001e¨\u0006#"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "amsErrorCode", "Lcom/apple/mediaservices/amskit/AMSErrorCode;", "errorMessage", "", "errorChain", "cause", "", "userInfo", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "<init>", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "errorCode", "intErrorCode", "", "(Lcom/apple/mediaservices/amskit/AMSErrorCode;ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "category", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "(Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;Lcom/apple/mediaservices/amskit/AMSException$Category;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getErrorCode$annotations", "()V", "getCategory$annotations", "getCategory", "()Ljava/lang/String;", "toString", "ErrorCode", "Category", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class AMSException extends java.lang.RuntimeException {
    public static final java.lang.String AndroidErrnoCode = "Errno";
    public static final java.lang.String AppleNSErrorCode = "nsErrorCode";
    public static final java.lang.String AppleNSErrorDomain = "nsErrorDomain";
    public static final java.lang.String AppleNSErrorUserInfo = "nsErrorUserInfo";
    public static final com.apple.mediaservices.amskit.AMSException.Companion Companion = null;
    public static final java.lang.String CryptoErrorCode = "cryptoErrorCode";
    public static final java.lang.String EngagementPresented = "engagementPresented";
    public static final java.lang.String ErrorDescription = "description";
    public static final java.lang.String ErrorFailureReason = "failureReason";
    public static final java.lang.String ErrorStatusCode = "statusCode";
    public static final java.lang.String ErrorURL = "url";
    public static final java.lang.String FairPlayErrorCCode = "CCode";
    public static final java.lang.String HTTPResponseBody = "httpBody";
    public static final java.lang.String HTTPResponseCode = "httpCode";
    public static final java.lang.String IdMSServerResponseMessage = "idms_em";
    public static final java.lang.String IdMSServerResponseStatusCode = "idms_ec";
    public static final java.lang.String MediaAPIErrorDescriptionMap = "MediaAPIErrorDescriptionMap";
    public static final java.lang.String ServerErrorCode = "serverErrorCode";
    public final com.apple.mediaservices.amskit.AMSErrorCode amsErrorCode;
    public final java.lang.String errorChain;
    public final long errorCode;
    public final com.apple.mediaservices.amskit.datastorage.AMSAnyMap userInfo;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException$Category;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Generic", "Bag", "Network", "Accounts", "MediaAPI", "Jni", "Fairplay", "Dialog", "Compression", "Data", "Metrics", "Apple", "Idms", "Purchase", "ChannelLink", "WebContainer", "ICloud", "AgeAssurance", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum Category extends java.lang.Enum<com.apple.mediaservices.amskit.AMSException.Category> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSException.Category[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Accounts = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category AgeAssurance = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Apple = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Bag = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category ChannelLink = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Compression = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Data = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Dialog = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Fairplay = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Generic = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category ICloud = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Idms = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Jni = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category MediaAPI = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Metrics = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Network = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category Purchase = null;
        public static final com.apple.mediaservices.amskit.AMSException.Category WebContainer = null;
        public final java.lang.String value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSException.Category[] $values() {
                com.apple.mediaservices.amskit.AMSException$Category r1 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                com.apple.mediaservices.amskit.AMSException$Category r2 = com.apple.mediaservices.amskit.AMSException.Category.Bag
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Network
                com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Accounts
                com.apple.mediaservices.amskit.AMSException$Category r5 = com.apple.mediaservices.amskit.AMSException.Category.MediaAPI
                com.apple.mediaservices.amskit.AMSException$Category r6 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                com.apple.mediaservices.amskit.AMSException$Category r7 = com.apple.mediaservices.amskit.AMSException.Category.Fairplay
                com.apple.mediaservices.amskit.AMSException$Category r8 = com.apple.mediaservices.amskit.AMSException.Category.Dialog
                com.apple.mediaservices.amskit.AMSException$Category r9 = com.apple.mediaservices.amskit.AMSException.Category.Compression
                com.apple.mediaservices.amskit.AMSException$Category r10 = com.apple.mediaservices.amskit.AMSException.Category.Data
                com.apple.mediaservices.amskit.AMSException$Category r11 = com.apple.mediaservices.amskit.AMSException.Category.Metrics
                com.apple.mediaservices.amskit.AMSException$Category r12 = com.apple.mediaservices.amskit.AMSException.Category.Apple
                com.apple.mediaservices.amskit.AMSException$Category r13 = com.apple.mediaservices.amskit.AMSException.Category.Idms
                com.apple.mediaservices.amskit.AMSException$Category r14 = com.apple.mediaservices.amskit.AMSException.Category.Purchase
                com.apple.mediaservices.amskit.AMSException$Category r15 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
                com.apple.mediaservices.amskit.AMSException$Category r16 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
                com.apple.mediaservices.amskit.AMSException$Category r17 = com.apple.mediaservices.amskit.AMSException.Category.ICloud
                com.apple.mediaservices.amskit.AMSException$Category r18 = com.apple.mediaservices.amskit.AMSException.Category.AgeAssurance
                com.apple.mediaservices.amskit.AMSException$Category[] r0 = new com.apple.mediaservices.amskit.AMSException.Category[]{r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18}
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                com.apple.mediaservices.amskit.bindings.Error$Companion r1 = com.apple.mediaservices.amskit.bindings.Error.Companion
                java.lang.String r2 = r1.generic()
                java.lang.String r3 = "Generic"
                r4 = 0
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Generic = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.bag()
                java.lang.String r3 = "Bag"
                r4 = 1
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Bag = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.network()
                java.lang.String r3 = "Network"
                r4 = 2
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Network = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.accounts()
                java.lang.String r3 = "Accounts"
                r4 = 3
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Accounts = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.mediaAPI()
                java.lang.String r3 = "MediaAPI"
                r4 = 4
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.MediaAPI = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.jni()
                java.lang.String r3 = "Jni"
                r4 = 5
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Jni = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.fairplay()
                java.lang.String r3 = "Fairplay"
                r4 = 6
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Fairplay = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.dialog()
                java.lang.String r3 = "Dialog"
                r4 = 7
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Dialog = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.compression()
                java.lang.String r3 = "Compression"
                r4 = 8
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Compression = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.data()
                java.lang.String r3 = "Data"
                r4 = 9
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Data = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.metrics()
                java.lang.String r3 = "Metrics"
                r4 = 10
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Metrics = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.apple()
                java.lang.String r3 = "Apple"
                r4 = 11
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Apple = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.idms()
                java.lang.String r3 = "Idms"
                r4 = 12
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Idms = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.purchase()
                java.lang.String r3 = "Purchase"
                r4 = 13
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.Purchase = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.channelLink()
                java.lang.String r3 = "ChannelLink"
                r4 = 14
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.ChannelLink = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.webContainer()
                java.lang.String r3 = "WebContainer"
                r4 = 15
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.WebContainer = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r2 = r1.icloud()
                java.lang.String r3 = "ICloud"
                r4 = 16
                r0.<init>(r3, r4, r2)
                com.apple.mediaservices.amskit.AMSException.Category.ICloud = r0
                com.apple.mediaservices.amskit.AMSException$Category r0 = new com.apple.mediaservices.amskit.AMSException$Category
                java.lang.String r1 = r1.ageAssurance()
                java.lang.String r2 = "AgeAssurance"
                r3 = 17
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.Category.AgeAssurance = r0
                com.apple.mediaservices.amskit.AMSException$Category[] r0 = $values()
                com.apple.mediaservices.amskit.AMSException.Category.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSException.Category.$ENTRIES = r0
                return
        }

        private Category(java.lang.String r1, int r2, java.lang.String r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSException.Category> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSException.Category.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSException.Category valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSException$Category> r0 = com.apple.mediaservices.amskit.AMSException.Category.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSException$Category r1 = (com.apple.mediaservices.amskit.AMSException.Category) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSException.Category[] values() {
                com.apple.mediaservices.amskit.AMSException$Category[] r0 = com.apple.mediaservices.amskit.AMSException.Category.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSException$Category[] r0 = (com.apple.mediaservices.amskit.AMSException.Category[]) r0
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0011\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException$Companion;", "", "<init>", "()V", "FairPlayErrorCCode", "", "HTTPResponseCode", "HTTPResponseBody", "CryptoErrorCode", "ServerErrorCode", "ErrorStatusCode", "ErrorURL", "ErrorDescription", "ErrorFailureReason", "EngagementPresented", "AndroidErrnoCode", "AppleNSErrorCode", "AppleNSErrorDomain", "AppleNSErrorUserInfo", "IdMSServerResponseStatusCode", "IdMSServerResponseMessage", "MediaAPIErrorDescriptionMap", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001b\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0003\bÑ\u0001\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0087\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0015\u0010Ô\u0001\u001a\u00030Õ\u00018F¢\u0006\b\u001a\u0006\bÖ\u0001\u0010×\u0001j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bPj\u0002\bQj\u0002\bRj\u0002\bSj\u0002\bTj\u0002\bUj\u0002\bVj\u0002\bWj\u0002\bXj\u0002\bYj\u0002\bZj\u0002\b[j\u0002\b\\j\u0002\b]j\u0002\b^j\u0002\b_j\u0002\b`j\u0002\baj\u0002\bbj\u0002\bcj\u0002\bdj\u0002\bej\u0002\bfj\u0002\bgj\u0002\bhj\u0002\bij\u0002\bjj\u0002\bkj\u0002\blj\u0002\bmj\u0002\bnj\u0002\boj\u0002\bpj\u0002\bqj\u0002\brj\u0002\bsj\u0002\btj\u0002\buj\u0002\bvj\u0002\bwj\u0002\bxj\u0002\byj\u0002\bzj\u0002\b{j\u0002\b|j\u0002\b}j\u0002\b~j\u0002\b\u007fj\u0003\b\u0080\u0001j\u0003\b\u0081\u0001j\u0003\b\u0082\u0001j\u0003\b\u0083\u0001j\u0003\b\u0084\u0001j\u0003\b\u0085\u0001j\u0003\b\u0086\u0001j\u0003\b\u0087\u0001j\u0003\b\u0088\u0001j\u0003\b\u0089\u0001j\u0003\b\u008a\u0001j\u0003\b\u008b\u0001j\u0003\b\u008c\u0001j\u0003\b\u008d\u0001j\u0003\b\u008e\u0001j\u0003\b\u008f\u0001j\u0003\b\u0090\u0001j\u0003\b\u0091\u0001j\u0003\b\u0092\u0001j\u0003\b\u0093\u0001j\u0003\b\u0094\u0001j\u0003\b\u0095\u0001j\u0003\b\u0096\u0001j\u0003\b\u0097\u0001j\u0003\b\u0098\u0001j\u0003\b\u0099\u0001j\u0003\b\u009a\u0001j\u0003\b\u009b\u0001j\u0003\b\u009c\u0001j\u0003\b\u009d\u0001j\u0003\b\u009e\u0001j\u0003\b\u009f\u0001j\u0003\b \u0001j\u0003\b¡\u0001j\u0003\b¢\u0001j\u0003\b£\u0001j\u0003\b¤\u0001j\u0003\b¥\u0001j\u0003\b¦\u0001j\u0003\b§\u0001j\u0003\b¨\u0001j\u0003\b©\u0001j\u0003\bª\u0001j\u0003\b«\u0001j\u0003\b¬\u0001j\u0003\b\u00ad\u0001j\u0003\b®\u0001j\u0003\b¯\u0001j\u0003\b°\u0001j\u0003\b±\u0001j\u0003\b²\u0001j\u0003\b³\u0001j\u0003\b´\u0001j\u0003\bµ\u0001j\u0003\b¶\u0001j\u0003\b·\u0001j\u0003\b¸\u0001j\u0003\b¹\u0001j\u0003\bº\u0001j\u0003\b»\u0001j\u0003\b¼\u0001j\u0003\b½\u0001j\u0003\b¾\u0001j\u0003\b¿\u0001j\u0003\bÀ\u0001j\u0003\bÁ\u0001j\u0003\bÂ\u0001j\u0003\bÃ\u0001j\u0003\bÄ\u0001j\u0003\bÅ\u0001j\u0003\bÆ\u0001j\u0003\bÇ\u0001j\u0003\bÈ\u0001j\u0003\bÉ\u0001j\u0003\bÊ\u0001j\u0003\bË\u0001j\u0003\bÌ\u0001j\u0003\bÍ\u0001j\u0003\bÎ\u0001j\u0003\bÏ\u0001j\u0003\bÐ\u0001j\u0003\bÑ\u0001j\u0003\bÒ\u0001j\u0003\bÓ\u0001¨\u0006Ø\u0001"}, d2 = {"Lcom/apple/mediaservices/amskit/AMSException$ErrorCode;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "ok", "unknown", "cancelled", "inconsistentState", "invalidArgument", "invalidType", "noBag", "noProvider", "notFound", "notSupported", "timeout", "userCancelled", "failedToGetDeviceId", "valueMissing", "outOfMemory", "busy", "exists", "ioError", "patternMatchingFailed", "permissionDenied", "fileSystemError", "playServicesUnavailable", "noAccount", "authenticationFailed", "saveAccountFailed", "fetchAccountImageFailed", "underlyingAppleError", "mismatchAccount", "unsupportedRegion", "acceptPrivacyFailed", "mismatchAccountIdentifier", "invalidAccountState", "mismatchAccountDSID", "commerceAuthenticationFailed", "logoutFailed", "accountRemoveFailed", "invalidValue", "keyValueTypeMismatch", "loadFailed", "bagValueMissing", "createBagSnapshotFailed", "storefrontMissing", "invalidRequest", "invalidResponse", "unknownContentType", "bodyNotObjectType", "financeError", "maxRetryCount", "notTrusted", "failedToConnect", "invalidBody", "missingSignedActionHeaders", "missingSignedActionField", "missingRedirectHeaderValue", "networkInitFailed", "tryAgainLater", "mediaTokenServiceDisabled", "mediaTokenExpired", "mediaTokenRequestThrottled", "mediaTokenInvalid", "mediaBuildURLFailed", "mediaResourceNotFound", "mediaTokenLoadFailed", "mediaTokenSaveFailed", "noStorefront", "parseTokenFailed", "mediaTokenFetchFailed", "jniError", "makeMediaTokenFailed", "unknownExceptionType", "androidErrnoException", "jniCallObjectMethodFailed", "jniCallVoidMethodFailed", "jniCallBooleanMethodFailed", "jniCallLongMethodFailed", "jniStaticObjectMethodFailed", "jniFindClassFailed", "jniGetFieldIdFailed", "jniGetStaticFieldFailed", "jniGetLongFieldFailed", "jniGetIntFieldFailed", "jniFindObjectFieldFailed", "jniFindStaticObjectFieldFailed", "jniFindStaticObjectFieldNullableFailed", "jniGetObjectFieldFailed", "jniGetStaticObjectFieldFailed", "jniGetObjectFieldNullableFailed", "jniGetMethodIdFailed", "jniGetObjectClass", "jniGetStaticMethodID", "jniNewObjectFailed", "jniGetStringArrayFieldFailed", "mescalInitFailed", "mescalPrepareExchangeFailed", "mescalExchangeFailed", "mescalSignFailed", "mescalFailed", "getHWInfoFailed", "mescalFetchCertificateFailed", "mescalResetFailed", "mescalSignPayloadFailed", "mescalSessionFailed", "anisetteNotSupported", "ADISynchronizeFailed", "anisetteSyncMachineFailed", "anisetteProvisioningErase", "anisetteProvisioningEnd", "anisetteDeviceSupportInfo", "anisetteOTPRequest", "anisetteProvisioningStart", "anisetteGetGUID", "anisetteProvisioning", "failedImportKeyBag", "failedKeyBagSyncData", "failedKeyBagInit", "failedKeyBagNotSupported", "failedFPDIAttrInit", "failedFPDIAttrSetAttestationMode", "failedFPDIAttrSetContextStashingPolicy", "failedFPDICreate", "failedFPDIInit", "failedFPDISetup", "failedFPDISign", "failedFPDIDestroyAllContexts", "failedFPDIConfigParse", "failedFPDIInitNetworkError", "failedFPDISetupNetworkError", "failedFPDILoad", "noUrlProvider", "noDefaultAction", "dialogInterrupt", "dialogActionNotFound", "dialogUnknown", "bufferTooSmall", "compressionUnknown", "saveValueFailed", "getValueFailed", "dataTypeMismatch", "databaseError", "enqueueEventFailed", "metricsDbError", "invalidMetricsIdentifier", "wrappedNsError", "configFailed", "srpInitFailed", "srpCompleteFailed", "m2Mismatch", "idmsResponseError", "idmsAccountLoginFailed", "fetchUserInfoFailed", "heartBeatFailed", "idmsUpgradeFailed", "secondaryAuthFailed", "configValueMissing", "idmsAccountCKLoginFailed", "canCreateProfileFailed", "idmsServiceError", "backoffInfoMissing", "backoffInfoMalformed", "bootstrapFailed", "upgradeTokenFailed", "backfillTokensFailed", "missingPETToken", "srpCompleteParseFailed", "srpInitParseFailed", "srpSPDDecodeFailed", "idmsBagValueMissing", "missingTokenHeaders", "signOutFailed", "purchaseFailed", "channelLinkFailed", "channelLinkParamsMissing", "productCodeMissing", "inlineAuthenticationFailed", "accountMissing", "channelLinkInvalidBody", "channelLinkServerError", "usePrimaryKeychainNotSupported", "includeAuthKitTokensNotSupported", "includeiCloudTokensNotSupported", "requiresCellularAccessNotSupported", "mescalNotSupported", "failedToGetJSAccount", "failedToGetAccountFromDSID", "failedToGetAccountFromContext", "featureNotSupported", "networkActionParseFailed", "networkActionRunFailed", "networkActionInvalidHeader", "networkActionInvalidMethod", "networkActionInvalidUrl", "networkActionExecuteFailed", "networkActionParseResultFailed", "metricsActionFailedToEnqueueMetrics", "invalidPageModel", "fetchMetricsIdentifierActionParseFailed", "fetchMetricsIdentifierActionRunFailed", "fetchMetricsIdentifierActionInvalidArgument", "fetchMetricsIdentifierActionMissingProvider", "dialogActionParseFailed", "resolveFailed", "icloudAuthenticationFailed", "checkAgeMismatchFailed", "getAgeSignalsFailed", "getAppleAgeSignalsFailed", "externalAgeSignalsProviderFailed", "category", "Lcom/apple/mediaservices/amskit/AMSException$Category;", "getCategory", "()Lcom/apple/mediaservices/amskit/AMSException$Category;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @p020ai.InterfaceC2824d
    public static final enum ErrorCode extends java.lang.Enum<com.apple.mediaservices.amskit.AMSException.ErrorCode> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSException.ErrorCode[] $VALUES = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode ADISynchronizeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode acceptPrivacyFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode accountMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode accountRemoveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode androidErrnoException = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteDeviceSupportInfo = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteGetGUID = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteOTPRequest = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteProvisioning = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteProvisioningEnd = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteProvisioningErase = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteProvisioningStart = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode anisetteSyncMachineFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode authenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode backfillTokensFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode backoffInfoMalformed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode backoffInfoMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode bagValueMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode bodyNotObjectType = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode bootstrapFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode bufferTooSmall = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode busy = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode canCreateProfileFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode cancelled = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode channelLinkFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode channelLinkInvalidBody = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode channelLinkParamsMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode channelLinkServerError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode checkAgeMismatchFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode commerceAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode compressionUnknown = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode configFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode configValueMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode createBagSnapshotFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode dataTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode databaseError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode dialogActionNotFound = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode dialogActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode dialogInterrupt = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode dialogUnknown = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode enqueueEventFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode exists = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode externalAgeSignalsProviderFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIAttrInit = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIAttrSetAttestationMode = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIAttrSetContextStashingPolicy = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIConfigParse = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDICreate = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIDestroyAllContexts = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIInit = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDIInitNetworkError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDILoad = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDISetup = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDISetupNetworkError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedFPDISign = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedImportKeyBag = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedKeyBagInit = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedKeyBagNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedKeyBagSyncData = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedToConnect = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedToGetAccountFromContext = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedToGetAccountFromDSID = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedToGetDeviceId = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode failedToGetJSAccount = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode featureNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchAccountImageFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchMetricsIdentifierActionInvalidArgument = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchMetricsIdentifierActionMissingProvider = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchMetricsIdentifierActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchMetricsIdentifierActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fetchUserInfoFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode fileSystemError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode financeError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode getAgeSignalsFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode getAppleAgeSignalsFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode getHWInfoFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode getValueFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode heartBeatFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode icloudAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsAccountCKLoginFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsAccountLoginFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsBagValueMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsResponseError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsServiceError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode idmsUpgradeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode includeAuthKitTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode includeiCloudTokensNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode inconsistentState = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode inlineAuthenticationFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidAccountState = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidArgument = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidBody = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidMetricsIdentifier = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidPageModel = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidRequest = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidResponse = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidType = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode invalidValue = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode ioError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniCallBooleanMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniCallLongMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniCallObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniCallVoidMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniFindClassFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniFindObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniFindStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniFindStaticObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetFieldIdFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetIntFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetLongFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetMethodIdFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetObjectClass = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetObjectFieldNullableFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetStaticFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetStaticMethodID = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetStaticObjectFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniGetStringArrayFieldFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniNewObjectFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode jniStaticObjectMethodFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode keyValueTypeMismatch = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode loadFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode logoutFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode m2Mismatch = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode makeMediaTokenFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode maxRetryCount = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaBuildURLFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaResourceNotFound = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenExpired = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenFetchFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenInvalid = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenLoadFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenRequestThrottled = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenSaveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mediaTokenServiceDisabled = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalFetchCertificateFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalPrepareExchangeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalResetFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalSessionFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalSignFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mescalSignPayloadFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode metricsActionFailedToEnqueueMetrics = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode metricsDbError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mismatchAccount = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mismatchAccountDSID = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode mismatchAccountIdentifier = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode missingPETToken = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode missingRedirectHeaderValue = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode missingSignedActionField = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode missingSignedActionHeaders = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode missingTokenHeaders = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionExecuteFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionInvalidHeader = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionInvalidMethod = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionInvalidUrl = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionParseResultFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkActionRunFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode networkInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noAccount = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noBag = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noDefaultAction = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noProvider = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noStorefront = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode noUrlProvider = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode notFound = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode notSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode notTrusted = null;

        /* JADX INFO: renamed from: ok, reason: collision with root package name */
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode f51795ok = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode outOfMemory = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode parseTokenFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode patternMatchingFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode permissionDenied = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode playServicesUnavailable = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode productCodeMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode purchaseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode requiresCellularAccessNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode resolveFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode saveAccountFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode saveValueFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode secondaryAuthFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode signOutFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode srpCompleteFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode srpCompleteParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode srpInitFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode srpInitParseFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode srpSPDDecodeFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode storefrontMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode timeout = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode tryAgainLater = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode underlyingAppleError = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode unknown = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode unknownContentType = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode unknownExceptionType = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode unsupportedRegion = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode upgradeTokenFailed = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode usePrimaryKeychainNotSupported = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode userCancelled = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode valueMissing = null;
        public static final com.apple.mediaservices.amskit.AMSException.ErrorCode wrappedNsError = null;
        public final int value;

        private static final /* synthetic */ com.apple.mediaservices.amskit.AMSException.ErrorCode[] $values() {
                r0 = 206(0xce, float:2.89E-43)
                com.apple.mediaservices.amskit.AMSException$ErrorCode[] r0 = new com.apple.mediaservices.amskit.AMSException.ErrorCode[r0]
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.f51795ok
                r2 = 0
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unknown
                r2 = 1
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.cancelled
                r2 = 2
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState
                r2 = 3
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument
                r2 = 4
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidType
                r2 = 5
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noBag
                r2 = 6
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noProvider
                r2 = 7
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notFound
                r2 = 8
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported
                r2 = 9
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.timeout
                r2 = 10
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled
                r2 = 11
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetDeviceId
                r2 = 12
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing
                r2 = 13
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.outOfMemory
                r2 = 14
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.busy
                r2 = 15
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.exists
                r2 = 16
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.ioError
                r2 = 17
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.patternMatchingFailed
                r2 = 18
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.permissionDenied
                r2 = 19
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fileSystemError
                r2 = 20
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.playServicesUnavailable
                r2 = 21
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noAccount
                r2 = 22
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.authenticationFailed
                r2 = 23
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.saveAccountFailed
                r2 = 24
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchAccountImageFailed
                r2 = 25
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.underlyingAppleError
                r2 = 26
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccount
                r2 = 27
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unsupportedRegion
                r2 = 28
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.acceptPrivacyFailed
                r2 = 29
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountIdentifier
                r2 = 30
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidAccountState
                r2 = 31
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountDSID
                r2 = 32
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.commerceAuthenticationFailed
                r2 = 33
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.logoutFailed
                r2 = 34
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.accountRemoveFailed
                r2 = 35
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidValue
                r2 = 36
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.keyValueTypeMismatch
                r2 = 37
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.loadFailed
                r2 = 38
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.bagValueMissing
                r2 = 39
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.createBagSnapshotFailed
                r2 = 40
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.storefrontMissing
                r2 = 41
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidRequest
                r2 = 42
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidResponse
                r2 = 43
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unknownContentType
                r2 = 44
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.bodyNotObjectType
                r2 = 45
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.financeError
                r2 = 46
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.maxRetryCount
                r2 = 47
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.notTrusted
                r2 = 48
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToConnect
                r2 = 49
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidBody
                r2 = 50
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.missingSignedActionHeaders
                r2 = 51
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.missingSignedActionField
                r2 = 52
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.missingRedirectHeaderValue
                r2 = 53
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkInitFailed
                r2 = 54
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.tryAgainLater
                r2 = 55
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenServiceDisabled
                r2 = 56
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenExpired
                r2 = 57
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenRequestThrottled
                r2 = 58
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenInvalid
                r2 = 59
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaBuildURLFailed
                r2 = 60
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaResourceNotFound
                r2 = 61
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenLoadFailed
                r2 = 62
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenSaveFailed
                r2 = 63
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noStorefront
                r2 = 64
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.parseTokenFailed
                r2 = 65
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenFetchFailed
                r2 = 66
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError
                r2 = 67
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.makeMediaTokenFailed
                r2 = 68
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.unknownExceptionType
                r2 = 69
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.androidErrnoException
                r2 = 70
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallObjectMethodFailed
                r2 = 71
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallVoidMethodFailed
                r2 = 72
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallBooleanMethodFailed
                r2 = 73
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallLongMethodFailed
                r2 = 74
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniStaticObjectMethodFailed
                r2 = 75
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindClassFailed
                r2 = 76
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetFieldIdFailed
                r2 = 77
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticFieldFailed
                r2 = 78
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetLongFieldFailed
                r2 = 79
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetIntFieldFailed
                r2 = 80
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindObjectFieldFailed
                r2 = 81
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindStaticObjectFieldFailed
                r2 = 82
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindStaticObjectFieldNullableFailed
                r2 = 83
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectFieldFailed
                r2 = 84
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticObjectFieldFailed
                r2 = 85
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectFieldNullableFailed
                r2 = 86
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetMethodIdFailed
                r2 = 87
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectClass
                r2 = 88
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticMethodID
                r2 = 89
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniNewObjectFailed
                r2 = 90
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStringArrayFieldFailed
                r2 = 91
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalInitFailed
                r2 = 92
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalPrepareExchangeFailed
                r2 = 93
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalExchangeFailed
                r2 = 94
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSignFailed
                r2 = 95
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalFailed
                r2 = 96
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.getHWInfoFailed
                r2 = 97
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalFetchCertificateFailed
                r2 = 98
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalResetFailed
                r2 = 99
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSignPayloadFailed
                r2 = 100
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSessionFailed
                r2 = 101(0x65, float:1.42E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteNotSupported
                r2 = 102(0x66, float:1.43E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.ADISynchronizeFailed
                r2 = 103(0x67, float:1.44E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteSyncMachineFailed
                r2 = 104(0x68, float:1.46E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningErase
                r2 = 105(0x69, float:1.47E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningEnd
                r2 = 106(0x6a, float:1.49E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteDeviceSupportInfo
                r2 = 107(0x6b, float:1.5E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteOTPRequest
                r2 = 108(0x6c, float:1.51E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningStart
                r2 = 109(0x6d, float:1.53E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteGetGUID
                r2 = 110(0x6e, float:1.54E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioning
                r2 = 111(0x6f, float:1.56E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedImportKeyBag
                r2 = 112(0x70, float:1.57E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagSyncData
                r2 = 113(0x71, float:1.58E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagInit
                r2 = 114(0x72, float:1.6E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagNotSupported
                r2 = 115(0x73, float:1.61E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrInit
                r2 = 116(0x74, float:1.63E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrSetAttestationMode
                r2 = 117(0x75, float:1.64E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrSetContextStashingPolicy
                r2 = 118(0x76, float:1.65E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDICreate
                r2 = 119(0x77, float:1.67E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIInit
                r2 = 120(0x78, float:1.68E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISetup
                r2 = 121(0x79, float:1.7E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISign
                r2 = 122(0x7a, float:1.71E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIDestroyAllContexts
                r2 = 123(0x7b, float:1.72E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIConfigParse
                r2 = 124(0x7c, float:1.74E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIInitNetworkError
                r2 = 125(0x7d, float:1.75E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISetupNetworkError
                r2 = 126(0x7e, float:1.77E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDILoad
                r2 = 127(0x7f, float:1.78E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noUrlProvider
                r2 = 128(0x80, float:1.8E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.noDefaultAction
                r2 = 129(0x81, float:1.81E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogInterrupt
                r2 = 130(0x82, float:1.82E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogActionNotFound
                r2 = 131(0x83, float:1.84E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogUnknown
                r2 = 132(0x84, float:1.85E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.bufferTooSmall
                r2 = 133(0x85, float:1.86E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.compressionUnknown
                r2 = 134(0x86, float:1.88E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.saveValueFailed
                r2 = 135(0x87, float:1.89E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.getValueFailed
                r2 = 136(0x88, float:1.9E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.dataTypeMismatch
                r2 = 137(0x89, float:1.92E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.databaseError
                r2 = 138(0x8a, float:1.93E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.enqueueEventFailed
                r2 = 139(0x8b, float:1.95E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.metricsDbError
                r2 = 140(0x8c, float:1.96E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidMetricsIdentifier
                r2 = 141(0x8d, float:1.98E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.wrappedNsError
                r2 = 142(0x8e, float:1.99E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.configFailed
                r2 = 143(0x8f, float:2.0E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.srpInitFailed
                r2 = 144(0x90, float:2.02E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.srpCompleteFailed
                r2 = 145(0x91, float:2.03E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.m2Mismatch
                r2 = 146(0x92, float:2.05E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsResponseError
                r2 = 147(0x93, float:2.06E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsAccountLoginFailed
                r2 = 148(0x94, float:2.07E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchUserInfoFailed
                r2 = 149(0x95, float:2.09E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.heartBeatFailed
                r2 = 150(0x96, float:2.1E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsUpgradeFailed
                r2 = 151(0x97, float:2.12E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.secondaryAuthFailed
                r2 = 152(0x98, float:2.13E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.configValueMissing
                r2 = 153(0x99, float:2.14E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsAccountCKLoginFailed
                r2 = 154(0x9a, float:2.16E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.canCreateProfileFailed
                r2 = 155(0x9b, float:2.17E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsServiceError
                r2 = 156(0x9c, float:2.19E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.backoffInfoMissing
                r2 = 157(0x9d, float:2.2E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.backoffInfoMalformed
                r2 = 158(0x9e, float:2.21E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.bootstrapFailed
                r2 = 159(0x9f, float:2.23E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.upgradeTokenFailed
                r2 = 160(0xa0, float:2.24E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.backfillTokensFailed
                r2 = 161(0xa1, float:2.26E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.missingPETToken
                r2 = 162(0xa2, float:2.27E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.srpCompleteParseFailed
                r2 = 163(0xa3, float:2.28E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.srpInitParseFailed
                r2 = 164(0xa4, float:2.3E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.srpSPDDecodeFailed
                r2 = 165(0xa5, float:2.31E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsBagValueMissing
                r2 = 166(0xa6, float:2.33E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.missingTokenHeaders
                r2 = 167(0xa7, float:2.34E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.signOutFailed
                r2 = 168(0xa8, float:2.35E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.purchaseFailed
                r2 = 169(0xa9, float:2.37E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkFailed
                r2 = 170(0xaa, float:2.38E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkParamsMissing
                r2 = 171(0xab, float:2.4E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.productCodeMissing
                r2 = 172(0xac, float:2.41E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.inlineAuthenticationFailed
                r2 = 173(0xad, float:2.42E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.accountMissing
                r2 = 174(0xae, float:2.44E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkInvalidBody
                r2 = 175(0xaf, float:2.45E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkServerError
                r2 = 176(0xb0, float:2.47E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.usePrimaryKeychainNotSupported
                r2 = 177(0xb1, float:2.48E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.includeAuthKitTokensNotSupported
                r2 = 178(0xb2, float:2.5E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.includeiCloudTokensNotSupported
                r2 = 179(0xb3, float:2.51E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.requiresCellularAccessNotSupported
                r2 = 180(0xb4, float:2.52E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalNotSupported
                r2 = 181(0xb5, float:2.54E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetJSAccount
                r2 = 182(0xb6, float:2.55E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetAccountFromDSID
                r2 = 183(0xb7, float:2.56E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetAccountFromContext
                r2 = 184(0xb8, float:2.58E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.featureNotSupported
                r2 = 185(0xb9, float:2.59E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionParseFailed
                r2 = 186(0xba, float:2.6E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionRunFailed
                r2 = 187(0xbb, float:2.62E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidHeader
                r2 = 188(0xbc, float:2.63E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidMethod
                r2 = 189(0xbd, float:2.65E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidUrl
                r2 = 190(0xbe, float:2.66E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionExecuteFailed
                r2 = 191(0xbf, float:2.68E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionParseResultFailed
                r2 = 192(0xc0, float:2.69E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.metricsActionFailedToEnqueueMetrics
                r2 = 193(0xc1, float:2.7E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidPageModel
                r2 = 194(0xc2, float:2.72E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionParseFailed
                r2 = 195(0xc3, float:2.73E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionRunFailed
                r2 = 196(0xc4, float:2.75E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionInvalidArgument
                r2 = 197(0xc5, float:2.76E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionMissingProvider
                r2 = 198(0xc6, float:2.77E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogActionParseFailed
                r2 = 199(0xc7, float:2.79E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.resolveFailed
                r2 = 200(0xc8, float:2.8E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.icloudAuthenticationFailed
                r2 = 201(0xc9, float:2.82E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.checkAgeMismatchFailed
                r2 = 202(0xca, float:2.83E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.getAgeSignalsFailed
                r2 = 203(0xcb, float:2.84E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.getAppleAgeSignalsFailed
                r2 = 204(0xcc, float:2.86E-43)
                r0[r2] = r1
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = com.apple.mediaservices.amskit.AMSException.ErrorCode.externalAgeSignalsProviderFailed
                r2 = 205(0xcd, float:2.87E-43)
                r0[r2] = r1
                return r0
        }

        static {
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "ok"
                r2 = 0
                r0.<init>(r1, r2, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.f51795ok = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "unknown"
                r2 = 1
                r3 = 999(0x3e7, float:1.4E-42)
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.unknown = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "cancelled"
                r3 = 2
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.cancelled = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "inconsistentState"
                r2 = 3
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.inconsistentState = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "invalidArgument"
                r3 = 4
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidArgument = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "invalidType"
                r2 = 5
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidType = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "noBag"
                r3 = 6
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noBag = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "noProvider"
                r2 = 7
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noProvider = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "notFound"
                r3 = 8
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.notFound = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "notSupported"
                r2 = 9
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.notSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "timeout"
                r3 = 10
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.timeout = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "userCancelled"
                r2 = 11
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.userCancelled = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "failedToGetDeviceId"
                r3 = 12
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetDeviceId = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "valueMissing"
                r2 = 13
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.valueMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "outOfMemory"
                r3 = 14
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.outOfMemory = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "busy"
                r2 = 15
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.busy = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "exists"
                r3 = 16
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.exists = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "ioError"
                r2 = 17
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.ioError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "patternMatchingFailed"
                r3 = 18
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.patternMatchingFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "permissionDenied"
                r2 = 19
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.permissionDenied = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "fileSystemError"
                r3 = 20
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fileSystemError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "playServicesUnavailable"
                r2 = 21
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.playServicesUnavailable = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "noAccount"
                r2 = 22
                r3 = 100
                r0.<init>(r1, r2, r3)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noAccount = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "authenticationFailed"
                r2 = 23
                r4 = 101(0x65, float:1.42E-43)
                r0.<init>(r1, r2, r4)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.authenticationFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "saveAccountFailed"
                r2 = 24
                r5 = 102(0x66, float:1.43E-43)
                r0.<init>(r1, r2, r5)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.saveAccountFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "fetchAccountImageFailed"
                r2 = 25
                r6 = 103(0x67, float:1.44E-43)
                r0.<init>(r1, r2, r6)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchAccountImageFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "underlyingAppleError"
                r2 = 26
                r7 = 104(0x68, float:1.46E-43)
                r0.<init>(r1, r2, r7)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.underlyingAppleError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "mismatchAccount"
                r2 = 27
                r8 = 106(0x6a, float:1.49E-43)
                r0.<init>(r1, r2, r8)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccount = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "unsupportedRegion"
                r2 = 28
                r9 = 107(0x6b, float:1.5E-43)
                r0.<init>(r1, r2, r9)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.unsupportedRegion = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "acceptPrivacyFailed"
                r2 = 29
                r10 = 108(0x6c, float:1.51E-43)
                r0.<init>(r1, r2, r10)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.acceptPrivacyFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "mismatchAccountIdentifier"
                r2 = 30
                r11 = 109(0x6d, float:1.53E-43)
                r0.<init>(r1, r2, r11)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountIdentifier = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "invalidAccountState"
                r2 = 31
                r12 = 110(0x6e, float:1.54E-43)
                r0.<init>(r1, r2, r12)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidAccountState = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "mismatchAccountDSID"
                r2 = 32
                r13 = 111(0x6f, float:1.56E-43)
                r0.<init>(r1, r2, r13)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mismatchAccountDSID = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "commerceAuthenticationFailed"
                r2 = 33
                r14 = 112(0x70, float:1.57E-43)
                r0.<init>(r1, r2, r14)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.commerceAuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "logoutFailed"
                r2 = 34
                r15 = 113(0x71, float:1.58E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.logoutFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "accountRemoveFailed"
                r2 = 35
                r15 = 114(0x72, float:1.6E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.accountRemoveFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "invalidValue"
                r2 = 36
                r15 = 200(0xc8, float:2.8E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidValue = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "keyValueTypeMismatch"
                r2 = 37
                r15 = 202(0xca, float:2.83E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.keyValueTypeMismatch = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "loadFailed"
                r2 = 38
                r15 = 203(0xcb, float:2.84E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.loadFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "bagValueMissing"
                r2 = 39
                r15 = 204(0xcc, float:2.86E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.bagValueMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "createBagSnapshotFailed"
                r2 = 40
                r15 = 205(0xcd, float:2.87E-43)
                r0.<init>(r1, r2, r15)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.createBagSnapshotFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 206(0xce, float:2.89E-43)
                java.lang.String r2 = "storefrontMissing"
                r15 = 41
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.storefrontMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 300(0x12c, float:4.2E-43)
                java.lang.String r2 = "invalidRequest"
                r15 = 42
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidRequest = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 301(0x12d, float:4.22E-43)
                java.lang.String r2 = "invalidResponse"
                r15 = 43
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidResponse = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 302(0x12e, float:4.23E-43)
                java.lang.String r2 = "unknownContentType"
                r15 = 44
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.unknownContentType = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 303(0x12f, float:4.25E-43)
                java.lang.String r2 = "bodyNotObjectType"
                r15 = 45
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.bodyNotObjectType = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 305(0x131, float:4.27E-43)
                java.lang.String r2 = "financeError"
                r15 = 46
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.financeError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 306(0x132, float:4.29E-43)
                java.lang.String r2 = "maxRetryCount"
                r15 = 47
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.maxRetryCount = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 309(0x135, float:4.33E-43)
                java.lang.String r2 = "notTrusted"
                r15 = 48
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.notTrusted = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 310(0x136, float:4.34E-43)
                java.lang.String r2 = "failedToConnect"
                r15 = 49
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToConnect = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 311(0x137, float:4.36E-43)
                java.lang.String r2 = "invalidBody"
                r15 = 50
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidBody = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 312(0x138, float:4.37E-43)
                java.lang.String r2 = "missingSignedActionHeaders"
                r15 = 51
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.missingSignedActionHeaders = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 313(0x139, float:4.39E-43)
                java.lang.String r2 = "missingSignedActionField"
                r15 = 52
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.missingSignedActionField = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 314(0x13a, float:4.4E-43)
                java.lang.String r2 = "missingRedirectHeaderValue"
                r15 = 53
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.missingRedirectHeaderValue = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 315(0x13b, float:4.41E-43)
                java.lang.String r2 = "networkInitFailed"
                r15 = 54
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkInitFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 316(0x13c, float:4.43E-43)
                java.lang.String r2 = "tryAgainLater"
                r15 = 55
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.tryAgainLater = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 400(0x190, float:5.6E-43)
                java.lang.String r2 = "mediaTokenServiceDisabled"
                r15 = 56
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenServiceDisabled = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 401(0x191, float:5.62E-43)
                java.lang.String r2 = "mediaTokenExpired"
                r15 = 57
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenExpired = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 402(0x192, float:5.63E-43)
                java.lang.String r2 = "mediaTokenRequestThrottled"
                r15 = 58
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenRequestThrottled = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 403(0x193, float:5.65E-43)
                java.lang.String r2 = "mediaTokenInvalid"
                r15 = 59
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenInvalid = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 404(0x194, float:5.66E-43)
                java.lang.String r2 = "mediaBuildURLFailed"
                r15 = 60
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaBuildURLFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 405(0x195, float:5.68E-43)
                java.lang.String r2 = "mediaResourceNotFound"
                r15 = 61
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaResourceNotFound = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 406(0x196, float:5.69E-43)
                java.lang.String r2 = "mediaTokenLoadFailed"
                r15 = 62
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenLoadFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 407(0x197, float:5.7E-43)
                java.lang.String r2 = "mediaTokenSaveFailed"
                r15 = 63
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenSaveFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 408(0x198, float:5.72E-43)
                java.lang.String r2 = "noStorefront"
                r15 = 64
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noStorefront = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 409(0x199, float:5.73E-43)
                java.lang.String r2 = "parseTokenFailed"
                r15 = 65
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.parseTokenFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 410(0x19a, float:5.75E-43)
                java.lang.String r2 = "mediaTokenFetchFailed"
                r15 = 66
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mediaTokenFetchFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 500(0x1f4, float:7.0E-43)
                java.lang.String r2 = "jniError"
                r15 = 67
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 501(0x1f5, float:7.02E-43)
                java.lang.String r2 = "makeMediaTokenFailed"
                r15 = 68
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.makeMediaTokenFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 502(0x1f6, float:7.03E-43)
                java.lang.String r2 = "unknownExceptionType"
                r15 = 69
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.unknownExceptionType = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 503(0x1f7, float:7.05E-43)
                java.lang.String r2 = "androidErrnoException"
                r15 = 70
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.androidErrnoException = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 554(0x22a, float:7.76E-43)
                java.lang.String r2 = "jniCallObjectMethodFailed"
                r15 = 71
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallObjectMethodFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 555(0x22b, float:7.78E-43)
                java.lang.String r2 = "jniCallVoidMethodFailed"
                r15 = 72
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallVoidMethodFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 556(0x22c, float:7.79E-43)
                java.lang.String r2 = "jniCallBooleanMethodFailed"
                r15 = 73
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallBooleanMethodFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 557(0x22d, float:7.8E-43)
                java.lang.String r2 = "jniCallLongMethodFailed"
                r15 = 74
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniCallLongMethodFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 558(0x22e, float:7.82E-43)
                java.lang.String r2 = "jniStaticObjectMethodFailed"
                r15 = 75
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniStaticObjectMethodFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 559(0x22f, float:7.83E-43)
                java.lang.String r2 = "jniFindClassFailed"
                r15 = 76
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindClassFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 560(0x230, float:7.85E-43)
                java.lang.String r2 = "jniGetFieldIdFailed"
                r15 = 77
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetFieldIdFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 561(0x231, float:7.86E-43)
                java.lang.String r2 = "jniGetStaticFieldFailed"
                r15 = 78
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 562(0x232, float:7.88E-43)
                java.lang.String r2 = "jniGetLongFieldFailed"
                r15 = 79
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetLongFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 563(0x233, float:7.89E-43)
                java.lang.String r2 = "jniGetIntFieldFailed"
                r15 = 80
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetIntFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 564(0x234, float:7.9E-43)
                java.lang.String r2 = "jniFindObjectFieldFailed"
                r15 = 81
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 565(0x235, float:7.92E-43)
                java.lang.String r2 = "jniFindStaticObjectFieldFailed"
                r15 = 82
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 566(0x236, float:7.93E-43)
                java.lang.String r2 = "jniFindStaticObjectFieldNullableFailed"
                r15 = 83
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniFindStaticObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 567(0x237, float:7.95E-43)
                java.lang.String r2 = "jniGetObjectFieldFailed"
                r15 = 84
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 568(0x238, float:7.96E-43)
                java.lang.String r2 = "jniGetStaticObjectFieldFailed"
                r15 = 85
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticObjectFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 569(0x239, float:7.97E-43)
                java.lang.String r2 = "jniGetObjectFieldNullableFailed"
                r15 = 86
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectFieldNullableFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 570(0x23a, float:7.99E-43)
                java.lang.String r2 = "jniGetMethodIdFailed"
                r15 = 87
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetMethodIdFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 571(0x23b, float:8.0E-43)
                java.lang.String r2 = "jniGetObjectClass"
                r15 = 88
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetObjectClass = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 572(0x23c, float:8.02E-43)
                java.lang.String r2 = "jniGetStaticMethodID"
                r15 = 89
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStaticMethodID = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 573(0x23d, float:8.03E-43)
                java.lang.String r2 = "jniNewObjectFailed"
                r15 = 90
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniNewObjectFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 574(0x23e, float:8.04E-43)
                java.lang.String r2 = "jniGetStringArrayFieldFailed"
                r15 = 91
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.jniGetStringArrayFieldFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 600(0x258, float:8.41E-43)
                java.lang.String r2 = "mescalInitFailed"
                r15 = 92
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalInitFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 601(0x259, float:8.42E-43)
                java.lang.String r2 = "mescalPrepareExchangeFailed"
                r15 = 93
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalPrepareExchangeFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 602(0x25a, float:8.44E-43)
                java.lang.String r2 = "mescalExchangeFailed"
                r15 = 94
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalExchangeFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 603(0x25b, float:8.45E-43)
                java.lang.String r2 = "mescalSignFailed"
                r15 = 95
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSignFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 604(0x25c, float:8.46E-43)
                java.lang.String r2 = "mescalFailed"
                r15 = 96
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 605(0x25d, float:8.48E-43)
                java.lang.String r2 = "getHWInfoFailed"
                r15 = 97
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.getHWInfoFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 606(0x25e, float:8.49E-43)
                java.lang.String r2 = "mescalFetchCertificateFailed"
                r15 = 98
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalFetchCertificateFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 607(0x25f, float:8.5E-43)
                java.lang.String r2 = "mescalResetFailed"
                r15 = 99
                r0.<init>(r2, r15, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalResetFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                java.lang.String r1 = "mescalSignPayloadFailed"
                r2 = 608(0x260, float:8.52E-43)
                r0.<init>(r1, r3, r2)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSignPayloadFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 609(0x261, float:8.53E-43)
                java.lang.String r2 = "mescalSessionFailed"
                r0.<init>(r2, r4, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalSessionFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 650(0x28a, float:9.11E-43)
                java.lang.String r2 = "anisetteNotSupported"
                r0.<init>(r2, r5, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 651(0x28b, float:9.12E-43)
                java.lang.String r2 = "ADISynchronizeFailed"
                r0.<init>(r2, r6, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.ADISynchronizeFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 652(0x28c, float:9.14E-43)
                java.lang.String r2 = "anisetteSyncMachineFailed"
                r0.<init>(r2, r7, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteSyncMachineFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 653(0x28d, float:9.15E-43)
                java.lang.String r2 = "anisetteProvisioningErase"
                r3 = 105(0x69, float:1.47E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningErase = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 654(0x28e, float:9.16E-43)
                java.lang.String r2 = "anisetteProvisioningEnd"
                r0.<init>(r2, r8, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningEnd = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 655(0x28f, float:9.18E-43)
                java.lang.String r2 = "anisetteDeviceSupportInfo"
                r0.<init>(r2, r9, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteDeviceSupportInfo = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 656(0x290, float:9.19E-43)
                java.lang.String r2 = "anisetteOTPRequest"
                r0.<init>(r2, r10, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteOTPRequest = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 657(0x291, float:9.2E-43)
                java.lang.String r2 = "anisetteProvisioningStart"
                r0.<init>(r2, r11, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioningStart = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 658(0x292, float:9.22E-43)
                java.lang.String r2 = "anisetteGetGUID"
                r0.<init>(r2, r12, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteGetGUID = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 659(0x293, float:9.23E-43)
                java.lang.String r2 = "anisetteProvisioning"
                r0.<init>(r2, r13, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.anisetteProvisioning = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 660(0x294, float:9.25E-43)
                java.lang.String r2 = "failedImportKeyBag"
                r0.<init>(r2, r14, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedImportKeyBag = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 661(0x295, float:9.26E-43)
                java.lang.String r2 = "failedKeyBagSyncData"
                r3 = 113(0x71, float:1.58E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagSyncData = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 662(0x296, float:9.28E-43)
                java.lang.String r2 = "failedKeyBagInit"
                r3 = 114(0x72, float:1.6E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagInit = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 663(0x297, float:9.29E-43)
                java.lang.String r2 = "failedKeyBagNotSupported"
                r3 = 115(0x73, float:1.61E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedKeyBagNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 670(0x29e, float:9.39E-43)
                java.lang.String r2 = "failedFPDIAttrInit"
                r3 = 116(0x74, float:1.63E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrInit = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 671(0x29f, float:9.4E-43)
                java.lang.String r2 = "failedFPDIAttrSetAttestationMode"
                r3 = 117(0x75, float:1.64E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrSetAttestationMode = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 672(0x2a0, float:9.42E-43)
                java.lang.String r2 = "failedFPDIAttrSetContextStashingPolicy"
                r3 = 118(0x76, float:1.65E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIAttrSetContextStashingPolicy = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 673(0x2a1, float:9.43E-43)
                java.lang.String r2 = "failedFPDICreate"
                r3 = 119(0x77, float:1.67E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDICreate = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 674(0x2a2, float:9.44E-43)
                java.lang.String r2 = "failedFPDIInit"
                r3 = 120(0x78, float:1.68E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIInit = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 675(0x2a3, float:9.46E-43)
                java.lang.String r2 = "failedFPDISetup"
                r3 = 121(0x79, float:1.7E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISetup = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 676(0x2a4, float:9.47E-43)
                java.lang.String r2 = "failedFPDISign"
                r3 = 122(0x7a, float:1.71E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISign = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 677(0x2a5, float:9.49E-43)
                java.lang.String r2 = "failedFPDIDestroyAllContexts"
                r3 = 123(0x7b, float:1.72E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIDestroyAllContexts = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 678(0x2a6, float:9.5E-43)
                java.lang.String r2 = "failedFPDIConfigParse"
                r3 = 124(0x7c, float:1.74E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIConfigParse = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 679(0x2a7, float:9.51E-43)
                java.lang.String r2 = "failedFPDIInitNetworkError"
                r3 = 125(0x7d, float:1.75E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDIInitNetworkError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 680(0x2a8, float:9.53E-43)
                java.lang.String r2 = "failedFPDISetupNetworkError"
                r3 = 126(0x7e, float:1.77E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDISetupNetworkError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 681(0x2a9, float:9.54E-43)
                java.lang.String r2 = "failedFPDILoad"
                r3 = 127(0x7f, float:1.78E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedFPDILoad = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 700(0x2bc, float:9.81E-43)
                java.lang.String r2 = "noUrlProvider"
                r3 = 128(0x80, float:1.8E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noUrlProvider = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 701(0x2bd, float:9.82E-43)
                java.lang.String r2 = "noDefaultAction"
                r3 = 129(0x81, float:1.81E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.noDefaultAction = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 702(0x2be, float:9.84E-43)
                java.lang.String r2 = "dialogInterrupt"
                r3 = 130(0x82, float:1.82E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogInterrupt = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 703(0x2bf, float:9.85E-43)
                java.lang.String r2 = "dialogActionNotFound"
                r3 = 131(0x83, float:1.84E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogActionNotFound = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 799(0x31f, float:1.12E-42)
                java.lang.String r2 = "dialogUnknown"
                r3 = 132(0x84, float:1.85E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogUnknown = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 800(0x320, float:1.121E-42)
                java.lang.String r2 = "bufferTooSmall"
                r3 = 133(0x85, float:1.86E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.bufferTooSmall = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 899(0x383, float:1.26E-42)
                java.lang.String r2 = "compressionUnknown"
                r3 = 134(0x86, float:1.88E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.compressionUnknown = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 900(0x384, float:1.261E-42)
                java.lang.String r2 = "saveValueFailed"
                r3 = 135(0x87, float:1.89E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.saveValueFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 901(0x385, float:1.263E-42)
                java.lang.String r2 = "getValueFailed"
                r3 = 136(0x88, float:1.9E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.getValueFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 902(0x386, float:1.264E-42)
                java.lang.String r2 = "dataTypeMismatch"
                r3 = 137(0x89, float:1.92E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.dataTypeMismatch = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 903(0x387, float:1.265E-42)
                java.lang.String r2 = "databaseError"
                r3 = 138(0x8a, float:1.93E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.databaseError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1000(0x3e8, float:1.401E-42)
                java.lang.String r2 = "enqueueEventFailed"
                r3 = 139(0x8b, float:1.95E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.enqueueEventFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1001(0x3e9, float:1.403E-42)
                java.lang.String r2 = "metricsDbError"
                r3 = 140(0x8c, float:1.96E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.metricsDbError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1002(0x3ea, float:1.404E-42)
                java.lang.String r2 = "invalidMetricsIdentifier"
                r3 = 141(0x8d, float:1.98E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidMetricsIdentifier = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1100(0x44c, float:1.541E-42)
                java.lang.String r2 = "wrappedNsError"
                r3 = 142(0x8e, float:1.99E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.wrappedNsError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1200(0x4b0, float:1.682E-42)
                java.lang.String r2 = "configFailed"
                r3 = 143(0x8f, float:2.0E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.configFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1201(0x4b1, float:1.683E-42)
                java.lang.String r2 = "srpInitFailed"
                r3 = 144(0x90, float:2.02E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.srpInitFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1202(0x4b2, float:1.684E-42)
                java.lang.String r2 = "srpCompleteFailed"
                r3 = 145(0x91, float:2.03E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.srpCompleteFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1203(0x4b3, float:1.686E-42)
                java.lang.String r2 = "m2Mismatch"
                r3 = 146(0x92, float:2.05E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.m2Mismatch = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1204(0x4b4, float:1.687E-42)
                java.lang.String r2 = "idmsResponseError"
                r3 = 147(0x93, float:2.06E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsResponseError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1205(0x4b5, float:1.689E-42)
                java.lang.String r2 = "idmsAccountLoginFailed"
                r3 = 148(0x94, float:2.07E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsAccountLoginFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1206(0x4b6, float:1.69E-42)
                java.lang.String r2 = "fetchUserInfoFailed"
                r3 = 149(0x95, float:2.09E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchUserInfoFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1207(0x4b7, float:1.691E-42)
                java.lang.String r2 = "heartBeatFailed"
                r3 = 150(0x96, float:2.1E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.heartBeatFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1208(0x4b8, float:1.693E-42)
                java.lang.String r2 = "idmsUpgradeFailed"
                r3 = 151(0x97, float:2.12E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsUpgradeFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1209(0x4b9, float:1.694E-42)
                java.lang.String r2 = "secondaryAuthFailed"
                r3 = 152(0x98, float:2.13E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.secondaryAuthFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1210(0x4ba, float:1.696E-42)
                java.lang.String r2 = "configValueMissing"
                r3 = 153(0x99, float:2.14E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.configValueMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1211(0x4bb, float:1.697E-42)
                java.lang.String r2 = "idmsAccountCKLoginFailed"
                r3 = 154(0x9a, float:2.16E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsAccountCKLoginFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1212(0x4bc, float:1.698E-42)
                java.lang.String r2 = "canCreateProfileFailed"
                r3 = 155(0x9b, float:2.17E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.canCreateProfileFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1213(0x4bd, float:1.7E-42)
                java.lang.String r2 = "idmsServiceError"
                r3 = 156(0x9c, float:2.19E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsServiceError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1214(0x4be, float:1.701E-42)
                java.lang.String r2 = "backoffInfoMissing"
                r3 = 157(0x9d, float:2.2E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.backoffInfoMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1215(0x4bf, float:1.703E-42)
                java.lang.String r2 = "backoffInfoMalformed"
                r3 = 158(0x9e, float:2.21E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.backoffInfoMalformed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1216(0x4c0, float:1.704E-42)
                java.lang.String r2 = "bootstrapFailed"
                r3 = 159(0x9f, float:2.23E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.bootstrapFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1217(0x4c1, float:1.705E-42)
                java.lang.String r2 = "upgradeTokenFailed"
                r3 = 160(0xa0, float:2.24E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.upgradeTokenFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1218(0x4c2, float:1.707E-42)
                java.lang.String r2 = "backfillTokensFailed"
                r3 = 161(0xa1, float:2.26E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.backfillTokensFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1219(0x4c3, float:1.708E-42)
                java.lang.String r2 = "missingPETToken"
                r3 = 162(0xa2, float:2.27E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.missingPETToken = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1220(0x4c4, float:1.71E-42)
                java.lang.String r2 = "srpCompleteParseFailed"
                r3 = 163(0xa3, float:2.28E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.srpCompleteParseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1221(0x4c5, float:1.711E-42)
                java.lang.String r2 = "srpInitParseFailed"
                r3 = 164(0xa4, float:2.3E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.srpInitParseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1222(0x4c6, float:1.712E-42)
                java.lang.String r2 = "srpSPDDecodeFailed"
                r3 = 165(0xa5, float:2.31E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.srpSPDDecodeFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1223(0x4c7, float:1.714E-42)
                java.lang.String r2 = "idmsBagValueMissing"
                r3 = 166(0xa6, float:2.33E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.idmsBagValueMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1224(0x4c8, float:1.715E-42)
                java.lang.String r2 = "missingTokenHeaders"
                r3 = 167(0xa7, float:2.34E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.missingTokenHeaders = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1225(0x4c9, float:1.717E-42)
                java.lang.String r2 = "signOutFailed"
                r3 = 168(0xa8, float:2.35E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.signOutFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1300(0x514, float:1.822E-42)
                java.lang.String r2 = "purchaseFailed"
                r3 = 169(0xa9, float:2.37E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.purchaseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1400(0x578, float:1.962E-42)
                java.lang.String r2 = "channelLinkFailed"
                r3 = 170(0xaa, float:2.38E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1401(0x579, float:1.963E-42)
                java.lang.String r2 = "channelLinkParamsMissing"
                r3 = 171(0xab, float:2.4E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkParamsMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1402(0x57a, float:1.965E-42)
                java.lang.String r2 = "productCodeMissing"
                r3 = 172(0xac, float:2.41E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.productCodeMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1403(0x57b, float:1.966E-42)
                java.lang.String r2 = "inlineAuthenticationFailed"
                r3 = 173(0xad, float:2.42E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.inlineAuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1404(0x57c, float:1.967E-42)
                java.lang.String r2 = "accountMissing"
                r3 = 174(0xae, float:2.44E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.accountMissing = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1405(0x57d, float:1.969E-42)
                java.lang.String r2 = "channelLinkInvalidBody"
                r3 = 175(0xaf, float:2.45E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkInvalidBody = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1406(0x57e, float:1.97E-42)
                java.lang.String r2 = "channelLinkServerError"
                r3 = 176(0xb0, float:2.47E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.channelLinkServerError = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1500(0x5dc, float:2.102E-42)
                java.lang.String r2 = "usePrimaryKeychainNotSupported"
                r3 = 177(0xb1, float:2.48E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.usePrimaryKeychainNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1501(0x5dd, float:2.103E-42)
                java.lang.String r2 = "includeAuthKitTokensNotSupported"
                r3 = 178(0xb2, float:2.5E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.includeAuthKitTokensNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1502(0x5de, float:2.105E-42)
                java.lang.String r2 = "includeiCloudTokensNotSupported"
                r3 = 179(0xb3, float:2.51E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.includeiCloudTokensNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1503(0x5df, float:2.106E-42)
                java.lang.String r2 = "requiresCellularAccessNotSupported"
                r3 = 180(0xb4, float:2.52E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.requiresCellularAccessNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1504(0x5e0, float:2.108E-42)
                java.lang.String r2 = "mescalNotSupported"
                r3 = 181(0xb5, float:2.54E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.mescalNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1505(0x5e1, float:2.109E-42)
                java.lang.String r2 = "failedToGetJSAccount"
                r3 = 182(0xb6, float:2.55E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetJSAccount = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1506(0x5e2, float:2.11E-42)
                java.lang.String r2 = "failedToGetAccountFromDSID"
                r3 = 183(0xb7, float:2.56E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetAccountFromDSID = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1507(0x5e3, float:2.112E-42)
                java.lang.String r2 = "failedToGetAccountFromContext"
                r3 = 184(0xb8, float:2.58E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.failedToGetAccountFromContext = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1508(0x5e4, float:2.113E-42)
                java.lang.String r2 = "featureNotSupported"
                r3 = 185(0xb9, float:2.59E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.featureNotSupported = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1510(0x5e6, float:2.116E-42)
                java.lang.String r2 = "networkActionParseFailed"
                r3 = 186(0xba, float:2.6E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1511(0x5e7, float:2.117E-42)
                java.lang.String r2 = "networkActionRunFailed"
                r3 = 187(0xbb, float:2.62E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionRunFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1512(0x5e8, float:2.119E-42)
                java.lang.String r2 = "networkActionInvalidHeader"
                r3 = 188(0xbc, float:2.63E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidHeader = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1513(0x5e9, float:2.12E-42)
                java.lang.String r2 = "networkActionInvalidMethod"
                r3 = 189(0xbd, float:2.65E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidMethod = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1514(0x5ea, float:2.122E-42)
                java.lang.String r2 = "networkActionInvalidUrl"
                r3 = 190(0xbe, float:2.66E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionInvalidUrl = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1515(0x5eb, float:2.123E-42)
                java.lang.String r2 = "networkActionExecuteFailed"
                r3 = 191(0xbf, float:2.68E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionExecuteFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1516(0x5ec, float:2.124E-42)
                java.lang.String r2 = "networkActionParseResultFailed"
                r3 = 192(0xc0, float:2.69E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.networkActionParseResultFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1517(0x5ed, float:2.126E-42)
                java.lang.String r2 = "metricsActionFailedToEnqueueMetrics"
                r3 = 193(0xc1, float:2.7E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.metricsActionFailedToEnqueueMetrics = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1518(0x5ee, float:2.127E-42)
                java.lang.String r2 = "invalidPageModel"
                r3 = 194(0xc2, float:2.72E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidPageModel = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1519(0x5ef, float:2.129E-42)
                java.lang.String r2 = "fetchMetricsIdentifierActionParseFailed"
                r3 = 195(0xc3, float:2.73E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1520(0x5f0, float:2.13E-42)
                java.lang.String r2 = "fetchMetricsIdentifierActionRunFailed"
                r3 = 196(0xc4, float:2.75E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionRunFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1521(0x5f1, float:2.131E-42)
                java.lang.String r2 = "fetchMetricsIdentifierActionInvalidArgument"
                r3 = 197(0xc5, float:2.76E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionInvalidArgument = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1522(0x5f2, float:2.133E-42)
                java.lang.String r2 = "fetchMetricsIdentifierActionMissingProvider"
                r3 = 198(0xc6, float:2.77E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.fetchMetricsIdentifierActionMissingProvider = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1523(0x5f3, float:2.134E-42)
                java.lang.String r2 = "dialogActionParseFailed"
                r3 = 199(0xc7, float:2.79E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.dialogActionParseFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1524(0x5f4, float:2.136E-42)
                java.lang.String r2 = "resolveFailed"
                r3 = 200(0xc8, float:2.8E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.resolveFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1600(0x640, float:2.242E-42)
                java.lang.String r2 = "icloudAuthenticationFailed"
                r3 = 201(0xc9, float:2.82E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.icloudAuthenticationFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1700(0x6a4, float:2.382E-42)
                java.lang.String r2 = "checkAgeMismatchFailed"
                r3 = 202(0xca, float:2.83E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.checkAgeMismatchFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1701(0x6a5, float:2.384E-42)
                java.lang.String r2 = "getAgeSignalsFailed"
                r3 = 203(0xcb, float:2.84E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.getAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1702(0x6a6, float:2.385E-42)
                java.lang.String r2 = "getAppleAgeSignalsFailed"
                r3 = 204(0xcc, float:2.86E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.getAppleAgeSignalsFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode r0 = new com.apple.mediaservices.amskit.AMSException$ErrorCode
                r1 = 1703(0x6a7, float:2.386E-42)
                java.lang.String r2 = "externalAgeSignalsProviderFailed"
                r3 = 205(0xcd, float:2.87E-43)
                r0.<init>(r2, r3, r1)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.externalAgeSignalsProviderFailed = r0
                com.apple.mediaservices.amskit.AMSException$ErrorCode[] r0 = $values()
                com.apple.mediaservices.amskit.AMSException.ErrorCode.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.mediaservices.amskit.AMSException.ErrorCode.$ENTRIES = r0
                return
        }

        private ErrorCode(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                r0.value = r3
                return
        }

        public static p169hi.a<com.apple.mediaservices.amskit.AMSException.ErrorCode> getEntries() {
                hi.a r0 = com.apple.mediaservices.amskit.AMSException.ErrorCode.$ENTRIES
                return r0
        }

        public static com.apple.mediaservices.amskit.AMSException.ErrorCode valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.mediaservices.amskit.AMSException$ErrorCode> r0 = com.apple.mediaservices.amskit.AMSException.ErrorCode.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.mediaservices.amskit.AMSException$ErrorCode r1 = (com.apple.mediaservices.amskit.AMSException.ErrorCode) r1
                return r1
        }

        public static com.apple.mediaservices.amskit.AMSException.ErrorCode[] values() {
                com.apple.mediaservices.amskit.AMSException$ErrorCode[] r0 = com.apple.mediaservices.amskit.AMSException.ErrorCode.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.mediaservices.amskit.AMSException$ErrorCode[] r0 = (com.apple.mediaservices.amskit.AMSException.ErrorCode[]) r0
                return r0
        }

        public final com.apple.mediaservices.amskit.AMSException.Category getCategory() {
                r3 = this;
                int r3 = r3.value
                r0 = 999(0x3e7, float:1.4E-42)
                if (r3 != r0) goto L9
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                return r3
            L9:
                r1 = 100
                if (r3 < 0) goto L12
                if (r3 >= r1) goto L12
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                return r3
            L12:
                r2 = 200(0xc8, float:2.8E-43)
                if (r1 > r3) goto L1b
                if (r3 >= r2) goto L1b
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Accounts
                return r3
            L1b:
                r1 = 300(0x12c, float:4.2E-43)
                if (r2 > r3) goto L24
                if (r3 >= r1) goto L24
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Bag
                return r3
            L24:
                r2 = 400(0x190, float:5.6E-43)
                if (r1 > r3) goto L2d
                if (r3 >= r2) goto L2d
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Network
                return r3
            L2d:
                r1 = 500(0x1f4, float:7.0E-43)
                if (r2 > r3) goto L36
                if (r3 >= r1) goto L36
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.MediaAPI
                return r3
            L36:
                r2 = 600(0x258, float:8.41E-43)
                if (r1 > r3) goto L3f
                if (r3 >= r2) goto L3f
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Jni
                return r3
            L3f:
                r1 = 700(0x2bc, float:9.81E-43)
                if (r2 > r3) goto L48
                if (r3 >= r1) goto L48
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Fairplay
                return r3
            L48:
                r2 = 800(0x320, float:1.121E-42)
                if (r1 > r3) goto L51
                if (r3 >= r2) goto L51
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Dialog
                return r3
            L51:
                r1 = 900(0x384, float:1.261E-42)
                if (r2 > r3) goto L5a
                if (r3 >= r1) goto L5a
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Compression
                return r3
            L5a:
                if (r1 > r3) goto L61
                if (r3 >= r0) goto L61
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Data
                return r3
            L61:
                r0 = 1000(0x3e8, float:1.401E-42)
                r1 = 1100(0x44c, float:1.541E-42)
                if (r0 > r3) goto L6c
                if (r3 >= r1) goto L6c
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Metrics
                return r3
            L6c:
                r0 = 1200(0x4b0, float:1.682E-42)
                if (r1 > r3) goto L75
                if (r3 >= r0) goto L75
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Apple
                return r3
            L75:
                r1 = 1300(0x514, float:1.822E-42)
                if (r0 > r3) goto L7e
                if (r3 >= r1) goto L7e
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Idms
                return r3
            L7e:
                r0 = 1400(0x578, float:1.962E-42)
                if (r1 > r3) goto L87
                if (r3 >= r0) goto L87
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Purchase
                return r3
            L87:
                r1 = 1500(0x5dc, float:2.102E-42)
                if (r0 > r3) goto L90
                if (r3 >= r1) goto L90
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.ChannelLink
                return r3
            L90:
                r0 = 1600(0x640, float:2.242E-42)
                if (r1 > r3) goto L99
                if (r3 >= r0) goto L99
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.WebContainer
                return r3
            L99:
                r1 = 1700(0x6a4, float:2.382E-42)
                if (r0 > r3) goto La2
                if (r3 >= r1) goto La2
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.ICloud
                return r3
            La2:
                if (r1 > r3) goto Lab
                r0 = 1800(0x708, float:2.522E-42)
                if (r3 >= r0) goto Lab
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.AgeAssurance
                return r3
            Lab:
                com.apple.mediaservices.amskit.AMSException$Category r3 = com.apple.mediaservices.amskit.AMSException.Category.Generic
                return r3
        }
    }

    static {
            com.apple.mediaservices.amskit.AMSException$Companion r0 = new com.apple.mediaservices.amskit.AMSException$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.AMSException.Companion = r0
            return
    }

    @p020ai.InterfaceC2824d
    public AMSException(int r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.Throwable r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13) {
            r7 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r9, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r10 = "errorChain"
            kotlin.jvm.internal.l.g(r11, r10)
            com.apple.mediaservices.amskit.AMSErrorCode$Companion r10 = com.apple.mediaservices.amskit.AMSErrorCode.Companion
            com.apple.mediaservices.amskit.AMSErrorCode r1 = r10.fromInt(r8)
            r0 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r5 = r12
            r6 = r13
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public /* synthetic */ AMSException(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.Throwable r6, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r1 = this;
            r9 = r8 & 4
            java.lang.String r0 = ""
            if (r9 == 0) goto L7
            r4 = r0
        L7:
            r9 = r8 & 8
            if (r9 == 0) goto Lc
            r5 = r0
        Lc:
            r9 = r8 & 16
            r0 = 0
            if (r9 == 0) goto L12
            r6 = r0
        L12:
            r8 = r8 & 32
            if (r8 == 0) goto L17
            r7 = r0
        L17:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    @p020ai.InterfaceC2824d
    public AMSException(int r9, java.lang.String r10, java.lang.String r11, java.lang.Throwable r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13) {
            r8 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r10, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r11, r0)
            java.lang.String r4 = ""
            r1 = r8
            r2 = r9
            r3 = r10
            r5 = r11
            r6 = r12
            r7 = r13
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ AMSException(int r7, java.lang.String r8, java.lang.String r9, java.lang.Throwable r10, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            java.lang.String r9 = ""
        L6:
            r3 = r9
            r9 = r12 & 8
            r13 = 0
            if (r9 == 0) goto Le
            r4 = r13
            goto Lf
        Le:
            r4 = r10
        Lf:
            r9 = r12 & 16
            if (r9 == 0) goto L18
            r5 = r13
        L14:
            r0 = r6
            r1 = r7
            r2 = r8
            goto L1a
        L18:
            r5 = r11
            goto L14
        L1a:
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @p020ai.InterfaceC2824d
    public AMSException(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8) {
            r1 = this;
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r6, r0)
            int r2 = (int) r2
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ AMSException(long r2, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8, int r9, kotlin.jvm.internal.C5263g r10) {
            r1 = this;
            r10 = r9 & 4
            java.lang.String r0 = ""
            if (r10 == 0) goto L7
            r5 = r0
        L7:
            r10 = r9 & 8
            if (r10 == 0) goto Lc
            r6 = r0
        Lc:
            r10 = r9 & 16
            r0 = 0
            if (r10 == 0) goto L12
            r7 = r0
        L12:
            r9 = r9 & 32
            if (r9 == 0) goto L17
            r8 = r0
        L17:
            r1.<init>(r2, r4, r5, r6, r7, r8)
            return
    }

    private AMSException(com.apple.mediaservices.amskit.AMSErrorCode r3, int r4, java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8) {
            r2 = this;
            if (r3 != 0) goto L5
            com.apple.mediaservices.amskit.AMSErrorCode$JNI r0 = com.apple.mediaservices.amskit.AMSErrorCode.JNI.JniError
            goto L6
        L5:
            r0 = r3
        L6:
            if (r3 != 0) goto L1e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r1 = "Unknown error code "
            r3.<init>(r1)
            r3.append(r4)
            java.lang.String r4 = ": "
            r3.append(r4)
            r3.append(r5)
            java.lang.String r5 = r3.toString()
        L1e:
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r3 = r0
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public /* synthetic */ AMSException(com.apple.mediaservices.amskit.AMSErrorCode r8, int r9, java.lang.String r10, java.lang.String r11, java.lang.Throwable r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r15 = r14 & 8
            if (r15 == 0) goto L6
            java.lang.String r11 = ""
        L6:
            r4 = r11
            r11 = r14 & 16
            r15 = 0
            if (r11 == 0) goto Le
            r5 = r15
            goto Lf
        Le:
            r5 = r12
        Lf:
            r11 = r14 & 32
            if (r11 == 0) goto L19
            r6 = r15
        L14:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            goto L1b
        L19:
            r6 = r13
            goto L14
        L1b:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public AMSException(com.apple.mediaservices.amskit.AMSErrorCode r2, java.lang.String r3, java.lang.String r4, java.lang.Throwable r5, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r6) {
            r1 = this;
            java.lang.String r0 = "amsErrorCode"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>(r3, r5)
            r1.amsErrorCode = r2
            r1.userInfo = r6
            r1.errorChain = r4
            int r2 = r2.getValue()
            long r2 = (long) r2
            r1.errorCode = r2
            return
    }

    public /* synthetic */ AMSException(com.apple.mediaservices.amskit.AMSErrorCode r7, java.lang.String r8, java.lang.String r9, java.lang.Throwable r10, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r11, int r12, kotlin.jvm.internal.C5263g r13) {
            r6 = this;
            r13 = r12 & 4
            if (r13 == 0) goto L6
            java.lang.String r9 = ""
        L6:
            r3 = r9
            r9 = r12 & 8
            r13 = 0
            if (r9 == 0) goto Le
            r4 = r13
            goto Lf
        Le:
            r4 = r10
        Lf:
            r9 = r12 & 16
            if (r9 == 0) goto L18
            r5 = r13
        L14:
            r0 = r6
            r1 = r7
            r2 = r8
            goto L1a
        L18:
            r5 = r11
            goto L14
        L1a:
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @p020ai.InterfaceC2824d
    public AMSException(com.apple.mediaservices.amskit.AMSException.ErrorCode r3, com.apple.mediaservices.amskit.AMSException.Category r4, java.lang.String r5, java.lang.String r6, java.lang.Throwable r7, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r8) {
            r2 = this;
            java.lang.String r0 = "errorCode"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "category"
            kotlin.jvm.internal.l.g(r4, r0)
            java.lang.String r0 = "errorMessage"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r0 = "errorChain"
            kotlin.jvm.internal.l.g(r6, r0)
            int r3 = r3.value
            java.lang.String r4 = r4.value
            r1 = r5
            r5 = r4
            r4 = r1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ AMSException(com.apple.mediaservices.amskit.AMSException.ErrorCode r8, com.apple.mediaservices.amskit.AMSException.Category r9, java.lang.String r10, java.lang.String r11, java.lang.Throwable r12, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r13, int r14, kotlin.jvm.internal.C5263g r15) {
            r7 = this;
            r15 = r14 & 8
            if (r15 == 0) goto L6
            java.lang.String r11 = ""
        L6:
            r4 = r11
            r11 = r14 & 16
            r15 = 0
            if (r11 == 0) goto Le
            r5 = r15
            goto Lf
        Le:
            r5 = r12
        Lf:
            r11 = r14 & 32
            if (r11 == 0) goto L19
            r6 = r15
        L14:
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            goto L1b
        L19:
            r6 = r13
            goto L14
        L1b:
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getCategory$annotations() {
            return
    }

    @p020ai.InterfaceC2824d
    public static /* synthetic */ void getErrorCode$annotations() {
            return
    }

    public final java.lang.String getCategory() {
            r0 = this;
            com.apple.mediaservices.amskit.AMSErrorCode r0 = r0.amsErrorCode
            com.apple.mediaservices.amskit.AMSException$Category r0 = r0.getCategory()
            java.lang.String r0 = r0.value
            return r0
    }

    @Override // java.lang.Throwable
    public java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AMSException("
            r0.<init>(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "errorCode="
            r1.<init>(r2)
            com.apple.mediaservices.amskit.AMSErrorCode r2 = r3.amsErrorCode
            r1.append(r2)
            r2 = 91
            r1.append(r2)
            com.apple.mediaservices.amskit.AMSErrorCode r2 = r3.amsErrorCode
            int r2 = r2.getValue()
            r1.append(r2)
            java.lang.String r2 = "], "
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "category="
            r1.<init>(r2)
            com.apple.mediaservices.amskit.AMSErrorCode r2 = r3.amsErrorCode
            com.apple.mediaservices.amskit.AMSException$Category r2 = r2.getCategory()
            r1.append(r2)
            java.lang.String r2 = ", "
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "message="
            r1.<init>(r2)
            java.lang.String r2 = r3.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r1 = r3.userInfo
            if (r1 == 0) goto L7b
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L7b
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ", userInfo="
            r1.<init>(r2)
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r2 = r3.userInfo
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.append(r1)
        L7b:
            java.lang.String r1 = r3.errorChain
            int r1 = r1.length()
            if (r1 <= 0) goto L96
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ", errorChain="
            r1.<init>(r2)
            java.lang.String r3 = r3.errorChain
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.append(r3)
        L96:
            java.lang.String r3 = ")"
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            return r3
    }
}
