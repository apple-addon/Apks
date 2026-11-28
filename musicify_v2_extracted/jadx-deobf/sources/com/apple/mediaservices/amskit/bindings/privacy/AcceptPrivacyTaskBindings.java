package com.apple.mediaservices.amskit.bindings.privacy;

import com.apple.mediaservices.amskit.bindings.BagService;
import com.apple.mediaservices.amskit.bindings.Session;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amskit.device.AMSStableIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Privacy/AcceptPrivacyTask.hpp"})
@Namespace("AMSCore")
@Metadata(m26486d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÁ\u0002\u0018\u00002\u00020\u0001:\u0001\u0017B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J;\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\r2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J'\u0010\u0010\u001a\u00020\u00112\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J'\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u000e\u001a\u00020\u000fH\u0087 J\u001d\u0010\u0014\u001a\u00020\u00132\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\u0015\u001a\u00020\u0016H\u0087 ¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "accept", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "session", "Lcom/apple/mediaservices/amskit/bindings/Session;", AMSStableIdentifier.COLUMN_IDENTIFIER, "", "account", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "syncOption", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;", "privacyProvider", "Lcom/apple/mediaservices/amskit/bindings/privacy/IPrivacyProviderBindings;", "getNeedsAcceptance", "", "getStatus", "", "merge", "acknowledgementData", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "SyncOption", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"AcceptPrivacyTask"})
public final class AcceptPrivacyTaskBindings extends Pointer {
    public static final AcceptPrivacyTaskBindings INSTANCE = new AcceptPrivacyTaskBindings();

    private AcceptPrivacyTaskBindings() {
    }

    @ByVal
    public static final native UnitTask accept(@ByVal Session session, @StdString String identifier, @SharedPtr MediaAccountAdaptor account, @ByVal SyncOption syncOption, @SharedPtr IPrivacyProviderBindings privacyProvider);

    public static final native boolean getNeedsAcceptance(@StdString String identifier, @ByRef MediaAccountAdaptor account, @ByRef @Const IPrivacyProviderBindings privacyProvider);

    @Cast({"jint"})
    public static final native int getStatus(@StdString String identifier, @ByRef MediaAccountAdaptor account, @ByRef @Const IPrivacyProviderBindings privacyProvider);

    @Cast({"jint"})
    public static final native int merge(@ByRef MediaAccountAdaptor account, @ByRef @Const AMSAnyMapImpl acknowledgementData);

    /* JADX INFO: compiled from: MusicApp */
    @Platform
    @Namespace("::AMSCore::AcceptPrivacyTask")
    @Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u000b\fB\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 J\u0013\u0010\t\u001a\u00020\n2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0082 ¨\u0006\r"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption;", "Lorg/bytedeco/javacpp/Pointer;", "noSync", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;)V", "sync", "Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;", "(Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;)V", "allocate", "", "NoSync", "Sync", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class SyncOption extends Pointer {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\b2\f\b\u0001\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004H\u0082 ¨\u0006\t"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$NoSync;", "Lorg/bytedeco/javacpp/Pointer;", "accountClientIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/ClientIdentifier;", "<init>", "(Ljava/lang/String;)V", "allocate", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class NoSync extends Pointer {
            public NoSync(String accountClientIdentifier) {
                C19981l.m26525g(accountClientIdentifier, "accountClientIdentifier");
                allocate(accountClientIdentifier);
            }

            private final native void allocate(@StdString String accountClientIdentifier);
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0003H\u0082 ¨\u0006\b"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/privacy/AcceptPrivacyTaskBindings$SyncOption$Sync;", "Lorg/bytedeco/javacpp/Pointer;", "bagService", "Lcom/apple/mediaservices/amskit/bindings/BagService;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/BagService;)V", "allocate", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final class Sync extends Pointer {
            public Sync(BagService bagService) {
                C19981l.m26525g(bagService, "bagService");
                allocate(bagService);
            }

            private final native void allocate(@ByVal BagService bagService);
        }

        public SyncOption(NoSync noSync) {
            C19981l.m26525g(noSync, "noSync");
            allocate(noSync);
        }

        private final native void allocate(@ByVal NoSync noSync);

        private final native void allocate(@ByVal Sync sync);

        public SyncOption(Sync sync) {
            C19981l.m26525g(sync, "sync");
            allocate(sync);
        }
    }
}
