package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/MediaAccount.hpp", "AMSKit/Android/library/src/main/cpp/AccountsAdaptor.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 C2\u00020\u0001:\u0001CB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bB\t\b\u0016¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0015H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0015H\u0086 ¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u001bH\u0087 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u0087 ¢\u0006\u0004\b!\u0010\"J-\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00028\u00000$H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\b\u0001\u0010)\u001a\u00020(H\u0086 ¢\u0006\u0004\b+\u0010,J\"\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b/\u00100J\"\u00101\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b1\u00102J&\u00104\u001a\u00020*2\n\b\u0001\u00103\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u00152\b\u00107\u001a\u0004\u0018\u000106H\u0096\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u0011J2\u0010=\u001a\u00020*2\b\b\u0001\u0010;\u001a\u00020(2\f\b\u0001\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0001\u0010\b\u001a\u00020<H\u0083 ¢\u0006\u0004\b=\u0010>J$\u0010=\u001a\u00020*2\b\b\u0001\u0010;\u001a\u00020(2\b\b\u0001\u0010\b\u001a\u00020<H\u0083 ¢\u0006\u0004\b=\u0010?J\u0010\u0010=\u001a\u00020*H\u0083 ¢\u0006\u0004\b=\u0010\fJ\u0010\u0010@\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b@\u0010\u0011J\u0010\u0010A\u001a\u00020(H\u0083 ¢\u0006\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006D"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentity", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountIdentifier", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "properties", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "()V", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "clone", "()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "getIdentifier", "()Ljava/lang/String;", "getIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "clientIdentifier", "", "getIsActive", "(Ljava/lang/String;)Z", "getIsEmpty", "()Z", "getIsLocal", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getActiveClients", "()Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getStorefront", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;", "getProperties", "()Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;", "T", "Lkotlin/Function1;", "cb", "withProperties", "(Loi/l;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "", "setIdentity", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "isActive", "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "setIsActive", "(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "setIsLocal", "(ZLjava/lang/String;)V", "storefront", "setStorefront", "(Ljava/lang/String;Ljava/lang/String;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "accountIdentityImpl", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "allocate", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "getIdentifierImpl", "getIdentityImpl", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "Companion", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IMediaAccount"})
public final class MediaAccountAdaptor extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u0007H\u0087 J\u001d\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u0005H\u0083 J\u001d\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0083 J\u0013\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0005H\u0083 ¨\u0006\u0014"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;", "", "<init>", "()V", "from", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "uptr", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "addToVector", "", "vec", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;", "ptr", "isEqual", "", "a", "b", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "toString", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public static final /* synthetic */ boolean access$isEqual(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion r0, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2) {
                boolean r0 = r0.isEqual(r1, r2)
                return r0
        }

        public static final /* synthetic */ boolean access$isEqual(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion r0, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2) {
                boolean r0 = r0.isEqual(r1, r2)
                return r0
        }

        public static final /* synthetic */ java.lang.String access$toString(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion r0, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
                java.lang.String r0 = r0.toString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        @org.bytedeco.javacpp.annotation.Name({"operator=="})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private final boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2) {
                r0 = this;
                boolean r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.access$isEqual(r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Cast({"bool"})
        @org.bytedeco.javacpp.annotation.Name({"operator=="})
        @org.bytedeco.javacpp.annotation.Namespace("")
        private final boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2) {
                r0 = this;
                boolean r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.access$isEqual(r1, r2)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Name({"toString"})
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        @org.bytedeco.javacpp.annotation.StdString
        private final java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
                r0 = this;
                java.lang.String r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.access$toString(r1)
                return r0
        }

        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        public final void addToVector(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IMediaAccountVector r1, @org.bytedeco.javacpp.annotation.UniquePtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r2) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.addToVector(r1, r2)
                return
        }

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
        @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IMediaAccount")
        @org.bytedeco.javacpp.annotation.Name({"uniqueToShared<AMSCore::IMediaAccount>"})
        public final com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor from(@org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::IMediaAccount") com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r1) {
                r0 = this;
                com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.from(r1)
                return r0
        }
    }

    static {
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r0 = new com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion = r0
            return
    }

    public MediaAccountAdaptor() {
            r0 = this;
            r0.<init>()
            r0.allocate()
            return
    }

    public MediaAccountAdaptor(com.apple.mediaservices.amskit.accounts.AccountIdentity r2, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r3) {
            r1 = this;
            java.lang.String r0 = "accountIdentity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "properties"
            kotlin.jvm.internal.l.g(r3, r0)
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3 = r3.getInternal$AMSKit_fullRelease()
            r1.allocate(r2, r3)
            return
    }

    public MediaAccountAdaptor(com.apple.mediaservices.amskit.accounts.AccountIdentity r2, java.lang.String r3, com.apple.mediaservices.amskit.datastorage.AMSAnyMap r4) {
            r1 = this;
            java.lang.String r0 = "accountIdentity"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "accountIdentifier"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "properties"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = r2.getNative$AMSKit_fullRelease()
            com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r4 = r4.getInternal$AMSKit_fullRelease()
            r1.allocate(r2, r3, r4)
            return
    }

    public static final /* synthetic */ boolean access$isEqual(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0, com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1) {
            boolean r0 = isEqual(r0, r1)
            return r0
    }

    public static final /* synthetic */ boolean access$isEqual(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0, com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1) {
            boolean r0 = isEqual(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.String access$toString(com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0) {
            java.lang.String r0 = toString(r0)
            return r0
    }

    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    public static final native void addToVector(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.IMediaAccountVector r0, @org.bytedeco.javacpp.annotation.UniquePtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r1);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::makeMediaAccount"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate();

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::makeMediaAccount"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r2);

    @org.bytedeco.javacpp.annotation.Name({"AMSCore::makeMediaAccount"})
    @org.bytedeco.javacpp.annotation.SharedPtr
    private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r3);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IMediaAccount")
    @org.bytedeco.javacpp.annotation.Name({"uniqueToShared<AMSCore::IMediaAccount>"})
    public static final native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor from(@org.bytedeco.javacpp.annotation.UniquePtr("AMSCore::IMediaAccount") com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr r0);

    @org.bytedeco.javacpp.annotation.Name({"getIdentifier"})
    @org.bytedeco.javacpp.annotation.StdString
    private final native java.lang.String getIdentifierImpl();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"getIdentity"})
    private final native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl getIdentityImpl();

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    @org.bytedeco.javacpp.annotation.Namespace("")
    private static final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.Cast({"bool"})
    @org.bytedeco.javacpp.annotation.Name({"operator=="})
    @org.bytedeco.javacpp.annotation.Namespace("")
    private static final native boolean isEqual(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.Name({"toString"})
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @org.bytedeco.javacpp.annotation.StdString
    private static final native java.lang.String toString(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0);

    @org.bytedeco.javacpp.annotation.UniquePtr
    public final native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptorUptr clone();

    @Override // org.bytedeco.javacpp.Pointer
    public boolean equals(java.lang.Object r2) {
            r1 = this;
            if (r1 != r2) goto L4
            r1 = 1
            return r1
        L4:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor
            if (r0 == 0) goto L11
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2 = (com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor) r2
            boolean r1 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion.access$isEqual(r0, r1, r2)
            return r1
        L11:
            boolean r0 = r2 instanceof com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl
            if (r0 == 0) goto L1e
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r2 = (com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl) r2
            boolean r1 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion.access$isEqual(r0, r1, r2)
            return r1
        L1e:
            r1 = 0
            return r1
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.StringVector getActiveClients();

    public final java.lang.String getIdentifier() {
            r0 = this;
            java.lang.String r0 = r0.getIdentifierImpl()
            return r0
    }

    public final com.apple.mediaservices.amskit.accounts.AccountIdentity getIdentity() {
            r1 = this;
            com.apple.mediaservices.amskit.accounts.AccountIdentity r0 = new com.apple.mediaservices.amskit.accounts.AccountIdentity
            com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1 = r1.getIdentityImpl()
            r0.<init>(r1)
            return r0
    }

    public final native boolean getIsActive(java.lang.String r1);

    public final native boolean getIsEmpty();

    public final native boolean getIsLocal();

    public final native boolean getIsLocal(java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByRef
    public final native com.apple.mediaservices.amskit.bindings.accounts.IAccountProperties getProperties();

    @org.bytedeco.javacpp.annotation.ByVal
    @com.apple.mediaservices.amskit.bindings.OptionalStringAdapter
    public final native java.lang.String getStorefront(java.lang.String r1);

    public final native void setIdentity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    public final native com.apple.mediaservices.amskit.bindings.ExpectedUnit setIsActive(boolean r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    public final native void setIsLocal(boolean r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    public final native void setStorefront(@com.apple.mediaservices.amskit.bindings.OptionalStringAdapter java.lang.String r1, @org.bytedeco.javacpp.annotation.StdString java.lang.String r2);

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public java.lang.String toString() {
            r1 = this;
            com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor$Companion r0 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion
            java.lang.String r1 = com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor.Companion.access$toString(r0, r1)
            return r1
    }

    public final <T> T withProperties(p308oi.l<? super com.apple.mediaservices.amskit.bindings.accounts.IAccountProperties, ? extends T> r12) {
            r11 = this;
            java.lang.String r0 = "cb"
            kotlin.jvm.internal.l.g(r12, r0)
            com.apple.mediaservices.amskit.bindings.accounts.IAccountProperties r1 = r11.getProperties()
            java.lang.Object r12 = r12.invoke(r1)     // Catch: java.lang.Throwable -> L20
            boolean r0 = r11.getIsLocal()     // Catch: java.lang.Throwable -> L20
            if (r0 == 0) goto L23
            com.apple.mediaservices.amskit.bindings.StringVector r11 = r11.getActiveClients()     // Catch: java.lang.Throwable -> L20
            boolean r11 = r11.empty()     // Catch: java.lang.Throwable -> L20
            if (r11 == 0) goto L1e
            goto L23
        L1e:
            r11 = 0
            goto L24
        L20:
            r0 = move-exception
            r11 = r0
            goto L3d
        L23:
            r11 = 1
        L24:
            if (r11 == 0) goto L2b
            r11 = 0
            N5.b0.b(r1, r11)
            return r12
        L2b:
            com.apple.mediaservices.amskit.AMSException r2 = new com.apple.mediaservices.amskit.AMSException     // Catch: java.lang.Throwable -> L20
            com.apple.mediaservices.amskit.AMSException$ErrorCode r3 = com.apple.mediaservices.amskit.AMSException.ErrorCode.invalidAccountState     // Catch: java.lang.Throwable -> L20
            com.apple.mediaservices.amskit.AMSException$Category r4 = com.apple.mediaservices.amskit.AMSException.Category.Accounts     // Catch: java.lang.Throwable -> L20
            java.lang.String r5 = "The local account cannot be active"
            r9 = 56
            r10 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L20
            throw r2     // Catch: java.lang.Throwable -> L20
        L3d:
            throw r11     // Catch: java.lang.Throwable -> L3e
        L3e:
            r0 = move-exception
            r12 = r0
            N5.b0.b(r1, r11)
            throw r12
    }
}
