package com.apple.mediaservices.amskit.bindings.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Privacy/AcceptPrivacyTask.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J'\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J'\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\u001d\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0016H\u0087 ¨\u0006\u0018"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "accept", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "identifier", "", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "syncOption", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;", "privacyProvider", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "getNeedsAcceptance", "", "getStatus", "", "merge", "acknowledgementData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "SyncOption", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"AcceptPrivacyTask"})
public final class AcceptPrivacyTaskBindings extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings INSTANCE = null;

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Platform
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore::AcceptPrivacyTask")
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 ¨\u0006\r"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;", "Lorg/bytedeco/javacpp/Pointer;", "noSync", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V", "sync", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;", "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V", "allocate", "", "NoSync", "Sync", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class SyncOption extends org.bytedeco.javacpp.Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\f\b\u0001\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0082 ¨\u0006\t"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;", "Lorg/bytedeco/javacpp/Pointer;", "accountClientIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "<init>", "(Ljava/lang/String;)V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class NoSync extends org.bytedeco.javacpp.Pointer {
            public NoSync(java.lang.String r2) {
                    r1 = this;
                    java.lang.String r0 = "accountClientIdentifier"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.allocate(r2)
                    return
            }

            private final native void allocate(@org.bytedeco.javacpp.annotation.StdString java.lang.String r1);
        }

        /* JADX INFO: compiled from: MusicApp */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 ¨\u0006\b"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;", "Lorg/bytedeco/javacpp/Pointer;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "allocate", "", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
        public static final class Sync extends org.bytedeco.javacpp.Pointer {
            public Sync(com.apple.mediaservices.amskit.bindings.BagService r2) {
                    r1 = this;
                    java.lang.String r0 = "bagService"
                    kotlin.jvm.internal.l.g(r2, r0)
                    r1.<init>()
                    r1.allocate(r2)
                    return
            }

            private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r1);
        }

        public SyncOption(com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.SyncOption.NoSync r2) {
                r1 = this;
                java.lang.String r0 = "noSync"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        public SyncOption(com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.SyncOption.Sync r2) {
                r1 = this;
                java.lang.String r0 = "sync"
                kotlin.jvm.internal.l.g(r2, r0)
                r1.<init>()
                r1.allocate(r2)
                return
        }

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.SyncOption.NoSync r1);

        private final native void allocate(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.SyncOption.Sync r1);
    }

    static {
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings r0 = new com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.INSTANCE = r0
            return
    }

    private AcceptPrivacyTaskBindings() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.UnitTask accept(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.StdString java.lang.String r1, @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r2, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.privacy.AcceptPrivacyTaskBindings.SyncOption r3, @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings r4);

    public static final native boolean getNeedsAcceptance(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings r2);

    @org.bytedeco.javacpp.annotation.Cast({"jint"})
    public static final native int getStatus(@org.bytedeco.javacpp.annotation.StdString java.lang.String r0, @org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.bindings.privacy.IPrivacyProviderBindings r2);

    @org.bytedeco.javacpp.annotation.Cast({"jint"})
    public static final native int merge(@org.bytedeco.javacpp.annotation.ByRef com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r0, @org.bytedeco.javacpp.annotation.ByRef @org.bytedeco.javacpp.annotation.Const com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl r1);
}
