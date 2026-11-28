package com.apple.mediaservices.amskit.bindings;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Android/Java/AndroidBundleInfo.hpp"})
@org.bytedeco.javacpp.annotation.Name({"AMSCore::IBundleInfo"})
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u0000 \u00102\u00020\u0001:\u0002\u000f\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\u0007H\u0087 J\t\u0010\t\u001a\u00020\u0007H\u0087 J\t\u0010\n\u001a\u00020\u0007H\u0087 J\t\u0010\u000b\u001a\u00020\u0007H\u0087 J\t\u0010\f\u001a\u00020\u0007H\u0087 J\t\u0010\r\u001a\u00020\u000eH\u0087 ¨\u0006\u0011"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "toAndroidBundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "getAccountClientIdentifier", "", "getIdentifier", "getBundleIdentifierForMetrics", "getMediaAPIClientIdentifier", "getName", "getVersion", "getBagProfile", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "BagProfile", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BundleInfoWrapper extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b\t\u0010\u0007¨\u0006\u000b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "name", "", "getName", "()Ljava/lang/String;", "version", "getVersion", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class BagProfile extends org.bytedeco.javacpp.Pointer {
        public static final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion Companion = null;

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0083 ¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile$Companion;", "", "<init>", "()V", "first", "", "bagProfile", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$BagProfile;", "second", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

            public static final /* synthetic */ java.lang.String access$first(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion r0, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r1) {
                    java.lang.String r0 = r0.first(r1)
                    return r0
            }

            public static final /* synthetic */ java.lang.String access$second(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion r0, com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r1) {
                    java.lang.String r0 = r0.second(r1)
                    return r0
            }

            @org.bytedeco.javacpp.annotation.Name({"get<0>"})
            @org.bytedeco.javacpp.annotation.Namespace("::std")
            @org.bytedeco.javacpp.annotation.StdString
            private final java.lang.String first(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r1) {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.access$first(r1)
                    return r0
            }

            @org.bytedeco.javacpp.annotation.Name({"get<1>"})
            @org.bytedeco.javacpp.annotation.Namespace("::std")
            @org.bytedeco.javacpp.annotation.StdString
            private final java.lang.String second(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r1) {
                    r0 = this;
                    java.lang.String r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.access$second(r1)
                    return r0
            }
        }

        static {
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$BagProfile$Companion r0 = new com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$BagProfile$Companion
                r1 = 0
                r0.<init>(r1)
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion = r0
                return
        }

        public BagProfile() {
                r0 = this;
                r0.<init>()
                return
        }

        public static final /* synthetic */ java.lang.String access$first(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r0) {
                java.lang.String r0 = first(r0)
                return r0
        }

        public static final /* synthetic */ java.lang.String access$second(com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r0) {
                java.lang.String r0 = second(r0)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"get<0>"})
        @org.bytedeco.javacpp.annotation.Namespace("::std")
        @org.bytedeco.javacpp.annotation.StdString
        private static final native java.lang.String first(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r0);

        @org.bytedeco.javacpp.annotation.Name({"get<1>"})
        @org.bytedeco.javacpp.annotation.Namespace("::std")
        @org.bytedeco.javacpp.annotation.StdString
        private static final native java.lang.String second(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile r0);

        public final java.lang.String getName() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$BagProfile$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion
                java.lang.String r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion.access$first(r0, r1)
                return r1
        }

        public final java.lang.String getVersion() {
                r1 = this;
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$BagProfile$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion
                java.lang.String r1 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile.Companion.access$second(r0, r1)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007J\u0011\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086\u0002JI\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\n2\f\b\u0001\u0010\u000f\u001a\u00060\nj\u0002`\u0010H\u0083 J]\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\f\u001a\u00020\n2\b\b\u0001\u0010\r\u001a\u00020\n2\b\b\u0001\u0010\u000e\u001a\u00020\n2\b\b\u0001\u0010\u0011\u001a\u00020\n2\b\b\u0001\u0010\u0012\u001a\u00020\n2\f\b\u0001\u0010\u000f\u001a\u00060\nj\u0002`\u0010H\u0083 J\t\u0010\u0013\u001a\u00020\u0014H\u0083 J\u000e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0016H\u0007J\t\u0010\u0017\u001a\u00020\nH\u0087 ¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "androidBundleInfo", "Lcom/apple/mediaservices/amskit/AndroidBundleInfo;", "invoke", "identifier", "", "bundleIdentifierForMetrics", "mediaAPIClientIdentifier", "name", "version", "accountClientIdentifier", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "bagProfile", "bagVersion", "getKnownClientIdentifiersImpl", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getKnownClientIdentifiers", "", "getClientIdentifierAppStore", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Name({"getKnownClientIdentifiers"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::AndroidBundleInfo")
        private final com.apple.mediaservices.amskit.bindings.StringVector getKnownClientIdentifiersImpl() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StringVector r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.access$getKnownClientIdentifiersImpl()
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
        @org.bytedeco.javacpp.annotation.Namespace("")
        @org.bytedeco.javacpp.annotation.SharedPtr
        private final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r6) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.access$make(r1, r2, r3, r4, r5, r6)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
        @org.bytedeco.javacpp.annotation.Namespace("")
        @org.bytedeco.javacpp.annotation.SharedPtr
        private final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r6, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r7, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r8) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.access$make(r1, r2, r3, r4, r5, r6, r7, r8)
                return r0
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.NoOffset
        @org.bytedeco.javacpp.annotation.Name({"ClientIdentifierAppStore"})
        @org.bytedeco.javacpp.annotation.StdString
        @org.bytedeco.javacpp.annotation.ValueGetter
        public final java.lang.String getClientIdentifierAppStore() {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.getClientIdentifierAppStore()
                return r0
        }

        public final java.util.List<java.lang.String> getKnownClientIdentifiers() {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.StringVector r0 = r0.getKnownClientIdentifiersImpl()
                Fj.i r0 = com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt.asSequence(r0)
                java.util.List r0 = Fj.t.M(r0)
                return r0
        }

        public final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper invoke(com.apple.mediaservices.amskit.AndroidBundleInfo r2) {
                r1 = this;
                java.lang.String r0 = "androidBundleInfo"
                kotlin.jvm.internal.l.g(r2, r0)
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r1.make(r2)
                return r1
        }

        public final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(com.apple.mediaservices.amskit.AndroidBundleInfo r18) {
                r17 = this;
                java.lang.String r0 = "androidBundleInfo"
                r1 = r18
                kotlin.jvm.internal.l.g(r1, r0)
                com.apple.mediaservices.amskit.AndroidBundleInfo$BagProfile r0 = r1.getBagProfile()
                java.lang.String r2 = "getAccountClientIdentifier(...)"
                java.lang.String r3 = "getVersion(...)"
                java.lang.String r4 = "getName(...)"
                java.lang.String r5 = "getMediaAPIClientIdentifier(...)"
                java.lang.String r6 = "getBundleIdentifierForMetrics(...)"
                java.lang.String r7 = "getIdentifier(...)"
                if (r0 == 0) goto L5a
                java.lang.String r9 = r1.getIdentifier()
                kotlin.jvm.internal.l.f(r9, r7)
                java.lang.String r10 = r1.getBundleIdentifierForMetrics()
                kotlin.jvm.internal.l.f(r10, r6)
                java.lang.String r11 = r1.getMediaAPIClientIdentifier()
                kotlin.jvm.internal.l.f(r11, r5)
                java.lang.String r12 = r1.getName()
                kotlin.jvm.internal.l.f(r12, r4)
                java.lang.String r13 = r1.getVersion()
                kotlin.jvm.internal.l.f(r13, r3)
                java.lang.String r14 = r0.name
                java.lang.String r3 = "name"
                kotlin.jvm.internal.l.f(r14, r3)
                java.lang.String r15 = r0.version
                java.lang.String r0 = "version"
                kotlin.jvm.internal.l.f(r15, r0)
                java.lang.String r0 = r1.getAccountClientIdentifier()
                kotlin.jvm.internal.l.f(r0, r2)
                r8 = r17
                r16 = r0
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = r8.make(r9, r10, r11, r12, r13, r14, r15, r16)
                return r0
            L5a:
                java.lang.String r0 = r1.getIdentifier()
                kotlin.jvm.internal.l.f(r0, r7)
                java.lang.String r7 = r1.getBundleIdentifierForMetrics()
                kotlin.jvm.internal.l.f(r7, r6)
                java.lang.String r6 = r1.getMediaAPIClientIdentifier()
                kotlin.jvm.internal.l.f(r6, r5)
                java.lang.String r5 = r1.getName()
                kotlin.jvm.internal.l.f(r5, r4)
                r4 = r6
                java.lang.String r6 = r1.getVersion()
                kotlin.jvm.internal.l.f(r6, r3)
                java.lang.String r1 = r1.getAccountClientIdentifier()
                kotlin.jvm.internal.l.f(r1, r2)
                r2 = r0
                r3 = r7
                r7 = r1
                r1 = r17
                com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = r1.make(r2, r3, r4, r5, r6, r7)
                return r0
        }
    }


    static {
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = new com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion = r0
            return
    }

    public BundleInfoWrapper() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.StringVector access$getKnownClientIdentifiersImpl() {
            com.apple.mediaservices.amskit.bindings.StringVector r0 = getKnownClientIdentifiersImpl()
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper access$make(java.lang.String r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5) {
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = make(r0, r1, r2, r3, r4, r5)
            return r0
    }

    public static final /* synthetic */ com.apple.mediaservices.amskit.bindings.BundleInfoWrapper access$make(java.lang.String r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7) {
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r0 = make(r0, r1, r2, r3, r4, r5, r6, r7)
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoOffset
    @org.bytedeco.javacpp.annotation.Name({"ClientIdentifierAppStore"})
    @org.bytedeco.javacpp.annotation.StdString
    @org.bytedeco.javacpp.annotation.ValueGetter
    public static final native java.lang.String getClientIdentifierAppStore();

    public static final java.util.List<java.lang.String> getKnownClientIdentifiers() {
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            java.util.List r0 = r0.getKnownClientIdentifiers()
            return r0
    }

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"getKnownClientIdentifiers"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::AndroidBundleInfo")
    private static final native com.apple.mediaservices.amskit.bindings.StringVector getKnownClientIdentifiersImpl();

    public static final com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(com.apple.mediaservices.amskit.AndroidBundleInfo r1) {
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$Companion r0 = com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.Companion
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r1 = r0.make(r1)
            return r1
    }

    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @org.bytedeco.javacpp.annotation.SharedPtr
    private static final native com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r5);

    @org.bytedeco.javacpp.annotation.Name({"std::make_shared<AMSCore::AndroidBundleInfo>", ""})
    @org.bytedeco.javacpp.annotation.Namespace("")
    @org.bytedeco.javacpp.annotation.SharedPtr
    private static final native com.apple.mediaservices.amskit.bindings.BundleInfoWrapper make(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r3, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r4, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r5, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r6, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r7);

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getAccountClientIdentifier();

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.BundleInfoWrapper.BagProfile getBagProfile();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getBundleIdentifierForMetrics();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getIdentifier();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getMediaAPIClientIdentifier();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getName();

    @org.bytedeco.javacpp.annotation.StdString
    public final native java.lang.String getVersion();

    public final com.apple.mediaservices.amskit.AndroidBundleInfo toAndroidBundleInfo() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$toAndroidBundleInfo$1 r0 = new com.apple.mediaservices.amskit.bindings.BundleInfoWrapper$toAndroidBundleInfo$1
            r0.<init>(r1)
            return r0
    }
}
