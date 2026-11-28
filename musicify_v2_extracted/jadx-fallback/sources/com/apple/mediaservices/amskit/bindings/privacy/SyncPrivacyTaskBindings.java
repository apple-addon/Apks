package com.apple.mediaservices.amskit.bindings.privacy;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Privacy/SyncPrivacyTask.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("AMSCore")
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 ¨\u0006\u0010"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/SyncPrivacyTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "sync", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"SyncPrivacyTask"})
public final class SyncPrivacyTaskBindings extends org.bytedeco.javacpp.Pointer {
    public static final com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings INSTANCE = null;

    static {
            com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings r0 = new com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings
            r0.<init>()
            com.apple.mediaservices.amskit.bindings.privacy.SyncPrivacyTaskBindings.INSTANCE = r0
            return
    }

    private SyncPrivacyTaskBindings() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask sync(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.BagService r2);

    @org.bytedeco.javacpp.annotation.ByVal
    public static final native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask sync(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.Session r0, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @org.bytedeco.javacpp.annotation.SharedPtr("AMSCore::IBag") com.apple.mediaservices.amskit.bindings.IBag r2, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"const AMSCore::IBundleInfo*"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.BundleInfoWrapper r3);
}
