package com.apple.mediaservices.amskit.bindings.accounts;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@org.bytedeco.javacpp.annotation.Platform(include = {"AMSKit/Core/Accounts/AccountProvider.hpp"})
@org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\b\u0011\u0018\u00002\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u0013\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\f\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u0005H\u0097 J\u0013\u0010\u0010\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000bH\u0097 J\u0013\u0010\u0011\u001a\u00020\t2\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0097 J\t\u0010\u0012\u001a\u00020\u0013H\u0097 J\u0013\u0010\u0014\u001a\u00020\u00152\b\b\u0001\u0010\u0016\u001a\u00020\u0017H\u0087 J\u0013\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u0005H\u0097 J\u001d\u0010\u001b\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u00052\b\b\u0001\u0010\u001c\u001a\u00020\u001dH\u0097 ¨\u0006\u001f"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "createMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "identity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "getActiveOrLocalMediaAccount", "Lcom/apple/mediaservices/amskit/bindings/MediaAccountAdaptorUptrTask;", "clientIdentifier", "", "getActiveMediaAccount", "getCookieProvider", "Lcom/apple/mediaservices/amskit/bindings/HTTPCookieProviderImplTask;", "account", "getLocalMediaAccount", "getMediaAccount", "getMediaAccounts", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVectorTask;", "observe", "Lcom/apple/mediaservices/amskit/bindings/accounts/ObserverToken;", "observer", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderObserverCallback;", "removeAccount", "Lcom/apple/mediaservices/amskit/bindings/UnitTask;", "iMediaAccount", "saveAccount", "option", "", "AccountChangedMetadata", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@org.bytedeco.javacpp.annotation.Name({"IAccountProvider"})
public class AccountProviderImpl extends org.bytedeco.javacpp.Pointer {

    /* JADX INFO: compiled from: MusicApp */
    @org.bytedeco.javacpp.annotation.Namespace("::AMSCore")
    @kotlin.Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0082 J\u0013\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\u0006\u001a\u00020\u0007H\u0087 J\t\u0010\b\u001a\u00020\tH\u0087 J\u0013\u0010\b\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\tH\u0087 ¨\u0006\n"}, d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/AccountProviderImpl$AccountChangedMetadata;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "allocate", "", "type", "", "identity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "AMSKit_fullRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @org.bytedeco.javacpp.annotation.Name({"AccountChangedMetadata"})
    public static final class AccountChangedMetadata extends org.bytedeco.javacpp.Pointer {
        public AccountChangedMetadata() {
                r0 = this;
                r0.<init>()
                r0.allocate()
                return
        }

        private final native void allocate();

        @org.bytedeco.javacpp.annotation.ByVal
        @org.bytedeco.javacpp.annotation.MemberGetter
        public final native com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl identity();

        @org.bytedeco.javacpp.annotation.MemberSetter
        public final native void identity(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

        @org.bytedeco.javacpp.annotation.Cast({"int"})
        @org.bytedeco.javacpp.annotation.MemberGetter
        public final native int type();

        @org.bytedeco.javacpp.annotation.MemberSetter
        public final native void type(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountChangedMetadata::Type"}) int r1);
    }

    public AccountProviderImpl() {
            r0 = this;
            r0.<init>()
            return
    }

    @org.bytedeco.javacpp.annotation.SharedPtr
    public final native com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor createMediaAccount(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getActiveMediaAccount(@org.bytedeco.javacpp.annotation.Cast({"", "AMSCore::IBundleInfo::ClientIdentifier"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Name({"getActiveOrLocalMediaAccount"})
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getActiveOrLocalMediaAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.HTTPCookieProviderImplTask getCookieProvider(@org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IMediaAccount>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const AMSCore::IMediaAccount") com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getLocalMediaAccount(@org.bytedeco.javacpp.annotation.Cast({"", "AMSCore::IBundleInfo::ClientIdentifier"}) @org.bytedeco.javacpp.annotation.StdString java.lang.String r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.MediaAccountAdaptorUptrTask getMediaAccount(@org.bytedeco.javacpp.annotation.ByVal com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.Name({"getMediaAccounts"})
    public native com.apple.mediaservices.amskit.bindings.IMediaAccountVectorTask getMediaAccounts();

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.StdMove
    @org.bytedeco.javacpp.annotation.NoException(true)
    public final native com.apple.mediaservices.amskit.bindings.accounts.ObserverToken observe(@org.bytedeco.javacpp.annotation.Cast({"AMSCore::IAccountProvider::Observer"}) com.apple.mediaservices.amskit.bindings.accounts.AccountProviderObserverCallback r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask removeAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<const AMSCore::IMediaAccount>"}) @org.bytedeco.javacpp.annotation.SharedPtr("const ::AMSCore::IMediaAccount") com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1);

    @org.bytedeco.javacpp.annotation.ByVal
    @org.bytedeco.javacpp.annotation.NoException(true)
    @org.bytedeco.javacpp.annotation.Virtual(true)
    @org.bytedeco.javacpp.annotation.StdMove
    public native com.apple.mediaservices.amskit.bindings.UnitTask saveAccount(@org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"", "std::shared_ptr<AMSCore::IMediaAccount>"}) @org.bytedeco.javacpp.annotation.SharedPtr com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor r1, @org.bytedeco.javacpp.annotation.ByVal @org.bytedeco.javacpp.annotation.Cast({"AMSCore::AccountSaveOption", "AMSCore::AccountSaveOption"}) byte r2);
}
