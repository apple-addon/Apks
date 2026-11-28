package com.apple.mediaservices.amskit.bag;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u001fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\r0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00180\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\u0016\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0017J\b\u0010\u001e\u001a\u00020\u0016H\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\u000e¨\u0006 "}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagImpl;", "Lcom/apple/mediaservices/amskit/bag/Bag;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/IBag;)V", "getBag", "()Lcom/apple/mediaservices/amskit/bindings/IBag;", "expiry", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "getExpiry", "()Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "isExpired", "", "()Z", "arrayForKey", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyVector;", "key", "", "boolForKey", "dictionaryForKey", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "doubleForKey", "", "intForKey", "", "stringForKey", "urlForKey", "Ljava/net/URL;", "getUnderlyingMap", "Helpers", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BagImpl implements com.apple.mediaservices.amskit.bag.Bag {
    private final com.apple.mediaservices.amskit.bindings.IBag bag;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/library/src/main/cpp/BagUtils.hpp"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\rH\u0087 ¨\u0006\u000e"}, d2 = {"Lcom/apple/mediaservices/amskit/bag/BagImpl$Helpers;", "", "<init>", "()V", "bagFromString", "Lcom/apple/mediaservices/amskit/bindings/ExpectedBagService;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "bundleInfo", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "json", "", "expirationTimePoint", "Lcom/apple/mediaservices/amskit/bindings/Chrono$TimePoint;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Helpers {
        public static final com.apple.mediaservices.amskit.bag.BagImpl.Helpers INSTANCE = null;

        static {
                com.apple.mediaservices.amskit.bag.BagImpl$Helpers r0 = new com.apple.mediaservices.amskit.bag.BagImpl$Helpers
                r0.<init>()
                com.apple.mediaservices.amskit.bag.BagImpl.Helpers.INSTANCE = r0
                return
        }

        private Helpers() {
                r0 = this;
                r0.<init>()
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        public static final native com.apple.mediaservices.amskit.bindings.ExpectedBagService bagFromString(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1, java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Chrono.TimePoint r3);
    }

    public BagImpl(com.apple.mediaservices.amskit.bindings.IBag r2) {
            r1 = this;
            java.lang.String r0 = "bag"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.bag = r2
            return
    }

    public static /* synthetic */ java.net.URL a(com.apple.mediaservices.amskit.bindings.AMSURL r0) {
            java.net.URL r0 = urlForKey$lambda$2(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyVector arrayForKey$lambda$0(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = r0.wrap()
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyMap b(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = dictionaryForKey$lambda$1(r0)
            return r0
    }

    public static /* synthetic */ com.apple.mediaservices.amskit.datastorage.AMSAnyVector c(com.apple.mediaservices.amskit.datastorage.AMSAnyVectorImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyVector r0 = arrayForKey$lambda$0(r0)
            return r0
    }

    private static final com.apple.mediaservices.amskit.datastorage.AMSAnyMap dictionaryForKey$lambda$1(com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0) {
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    private static final java.net.URL urlForKey$lambda$2(com.apple.mediaservices.amskit.bindings.AMSURL r1) {
            java.lang.String r1 = r1.getStringRepresentation()
            java.net.URL r0 = new java.net.URL
            r0.<init>(r1)
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyVector> arrayForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyVectorImpl r1 = r1.getVectorValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            X.c r2 = new X.c
            r0 = 3
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<java.lang.Boolean> boolForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedBoolean r1 = r1.getBoolValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<com.apple.mediaservices.amskit.datastorage.AMSAnyMap> dictionaryForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedAMSAnyMapImpl r1 = r1.getMapValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            Sa.D r2 = new Sa.D
            r0 = 4
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<java.lang.Double> doubleForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedDouble r1 = r1.getDoubleValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    public final com.apple.mediaservices.amskit.bindings.IBag getBag() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IBag r0 = r0.bag
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Chrono.TimePoint getExpiry() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.Chrono$TimePoint r1 = r1.getExpirationTimePoint()
            java.lang.String r0 = "getExpirationTimePoint(...)"
            kotlin.jvm.internal.l.f(r1, r0)
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.datastorage.AMSAnyMap getUnderlyingMap() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IBag r0 = r0.bag
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl$SPtr r0 = r0.getUnderlyingMap()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r0 = r0.get()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMap r0 = r0.wrap()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<java.lang.Long> intForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedLong r1 = r1.getIntValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public boolean isExpired() {
            r0 = this;
            com.apple.mediaservices.amskit.bindings.IBag r0 = r0.bag
            boolean r0 = r0.getIsExpired()
            return r0
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<java.lang.String> stringForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedString r1 = r1.getStringValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            return r1
    }

    @Override // com.apple.mediaservices.amskit.bag.Bag
    public com.apple.mediaservices.amskit.bindings.Expected<java.net.URL> urlForKey(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.mediaservices.amskit.bindings.IBag r1 = r1.bag
            com.apple.mediaservices.amskit.bindings.ExpectedAMSURL r1 = r1.getURLValueForKey(r2)
            com.apple.mediaservices.amskit.bindings.Expected r1 = r1.toExpected()
            Sa.C r2 = new Sa.C
            r0 = 4
            r2.<init>(r0)
            com.apple.mediaservices.amskit.bindings.Expected r1 = com.apple.mediaservices.amskit.bindings.ExpectedKt.map(r1, r2)
            return r1
    }
}
