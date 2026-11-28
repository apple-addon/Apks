package com.apple.mediaservices.amskit.bindings.privacy;

import com.apple.mediaservices.amskit.bindings.BagService;
import com.apple.mediaservices.amskit.bindings.BundleInfoWrapper;
import com.apple.mediaservices.amskit.bindings.IBag;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorTask;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Privacy/SyncPrivacyTask.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0087 J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 ¨\u0006\u0010"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/SyncPrivacyTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "sync", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bundleInfoWrapper", "Lcom/apple/mediaservices/amskit/bindings/BundleInfoWrapper;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"SyncPrivacyTask"})
public final class SyncPrivacyTaskBindings extends Pointer {
    public static final SyncPrivacyTaskBindings INSTANCE = new SyncPrivacyTaskBindings();

    private SyncPrivacyTaskBindings() {
    }

    @ByVal
    public static final native MediaAccountAdaptorTask sync(@ByVal Session session, @ByVal @SharedPtr MediaAccountAdaptor account, @ByVal BagService bagService);

    @ByVal
    public static final native MediaAccountAdaptorTask sync(@ByVal Session session, @ByVal @SharedPtr MediaAccountAdaptor account, @Cast({"", "std::shared_ptr<AMSCore::IBag>"}) @SharedPtr("AMSCore::IBag") IBag bag, @ByVal @Cast({"const AMSCore::IBundleInfo*"}) @SharedPtr BundleInfoWrapper bundleInfoWrapper);
}
