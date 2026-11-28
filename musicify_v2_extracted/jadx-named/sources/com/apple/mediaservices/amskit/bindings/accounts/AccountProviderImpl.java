package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask;
import com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask;
import com.apple.mediaservices.amskit.bindings.UnitTask;
import kotlin.Metadata;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.MemberGetter;
import org.bytedeco.javacpp.annotation.MemberSetter;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.NoException;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdMove;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.Virtual;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/AccountProvider.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0005H\u0097 J\u0013\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0097 J\t\u0010\u0012\u001a\u00020\u0013H\u0097 J\u0013\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0087 J\u0013\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u0005H\u0097 J\u001d\u0010\u001b\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u001c\u001a\u00020\u001dH\u0097 ¨\u0006\u001f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "createMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "identity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getActiveOrLocalMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "clientIdentifier", "", "getActiveMediaAccount", "getCookieProvider", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "account", "getLocalMediaAccount", "getMediaAccount", "getMediaAccounts", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "observe", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observer", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "removeAccount", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "iMediaAccount", "saveAccount", "option", "", "AccountChangedMetadata", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IAccountProvider"})
public class AccountProviderImpl extends Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @Namespace("::AMSCore")
    @Metadata(m26486d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "type", "", "identity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    @Name({"AccountChangedMetadata"})
    public static final class AccountChangedMetadata extends Pointer {
        public AccountChangedMetadata() {
            allocate();
        }

        private final native void allocate();

        @ByVal
        @MemberGetter
        public final native AccountIdentityImpl identity();

        @MemberSetter
        public final native void identity(@ByVal AccountIdentityImpl identity);

        @Cast({"int"})
        @MemberGetter
        public final native int type();

        @MemberSetter
        public final native void type(@Cast({"AMSCore::AccountChangedMetadata::Type"}) int type);
    }

    @SharedPtr
    public final native MediaAccountAdaptor createMediaAccount(@ByVal AccountIdentityImpl identity);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native MediaAccountAdaptorUptrTask getActiveMediaAccount(@Cast({"", "AMSCore::IBundleInfo::ClientIdentifier"}) @StdString String clientIdentifier);

    @ByVal
    @Name({"getActiveOrLocalMediaAccount"})
    public native MediaAccountAdaptorUptrTask getActiveOrLocalMediaAccount(@ByVal @StdString String clientIdentifier);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native HTTPCookieProviderImplTask getCookieProvider(@Cast({"", "std::shared_ptr<const AMSCore::IMediaAccount>"}) @SharedPtr("const AMSCore::IMediaAccount") MediaAccountAdaptor account);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native MediaAccountAdaptorUptrTask getLocalMediaAccount(@Cast({"", "AMSCore::IBundleInfo::ClientIdentifier"}) @StdString String clientIdentifier);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native MediaAccountAdaptorUptrTask getMediaAccount(@ByVal AccountIdentityImpl identity);

    @ByVal
    @Virtual(true)
    @StdMove
    @Name({"getMediaAccounts"})
    public native IMediaAccountVectorTask getMediaAccounts();

    @ByVal
    @StdMove
    @NoException(true)
    public final native ObserverToken observe(@Cast({"AMSCore::IAccountProvider::Observer"}) AccountProviderObserverCallback observer);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native UnitTask removeAccount(@ByVal @Cast({"", "std::shared_ptr<const AMSCore::IMediaAccount>"}) @SharedPtr("const ::AMSCore::IMediaAccount") MediaAccountAdaptor iMediaAccount);

    @ByVal
    @NoException(true)
    @Virtual(true)
    @StdMove
    public native UnitTask saveAccount(@ByVal @Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @SharedPtr MediaAccountAdaptor iMediaAccount, @ByVal @Cast({"AMSCore::AccountSaveOption", "AMSCore::AccountSaveOption"}) byte option);
}
