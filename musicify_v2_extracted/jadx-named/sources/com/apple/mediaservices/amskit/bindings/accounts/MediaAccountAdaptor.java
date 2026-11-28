package com.apple.mediaservices.amskit.bindings.accounts;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.accounts.AccountIdentity;
import com.apple.mediaservices.amskit.bindings.ExpectedUnit;
import com.apple.mediaservices.amskit.bindings.IMediaAccountVector;
import com.apple.mediaservices.amskit.bindings.OptionalStringAdapter;
import com.apple.mediaservices.amskit.bindings.StringVector;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import com.apple.mediaservices.amsuikit.pageview.CarrierLinkQueryParameters;
import com.google.firebase.messaging.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByRef;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Cast;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;
import org.bytedeco.javacpp.annotation.UniquePtr;
import p279N5.C3874b0;
import p803oi.InterfaceC21233l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Accounts/MediaAccount.hpp", "AMSKit/Android/library/src/main/cpp/AccountsAdaptor.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 C2\u00020\u0001:\u0001CB%\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nB\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\u000bB\t\b\u0016¢\u0006\u0004\b\t\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rH\u0087 ¢\u0006\u0004\b\u000e\u0010\u000fJ\r\u0010\u0010\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0015H\u0086 ¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0015H\u0086 ¢\u0006\u0004\b\u001a\u0010\u0019J\u0018\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b\u001a\u0010\u0017J\u0010\u0010\u001c\u001a\u00020\u001bH\u0087 ¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010\u001e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 H\u0087 ¢\u0006\u0004\b!\u0010\"J-\u0010&\u001a\u00028\u0000\"\u0004\b\u0000\u0010#2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00028\u00000$H\u0086\bø\u0001\u0000¢\u0006\u0004\b&\u0010'J\u001a\u0010+\u001a\u00020*2\b\b\u0001\u0010)\u001a\u00020(H\u0086 ¢\u0006\u0004\b+\u0010,J\"\u0010/\u001a\u00020.2\u0006\u0010-\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0087 ¢\u0006\u0004\b/\u00100J\"\u00101\u001a\u00020*2\u0006\u0010-\u001a\u00020\u00152\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b1\u00102J&\u00104\u001a\u00020*2\n\b\u0001\u00103\u001a\u0004\u0018\u00010\u00042\b\b\u0001\u0010\u0014\u001a\u00020\u0004H\u0086 ¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\u00152\b\u00107\u001a\u0004\u0018\u000106H\u0096\u0002¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0004H\u0016¢\u0006\u0004\b:\u0010\u0011J2\u0010=\u001a\u00020*2\b\b\u0001\u0010;\u001a\u00020(2\f\b\u0001\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\b\b\u0001\u0010\b\u001a\u00020<H\u0083 ¢\u0006\u0004\b=\u0010>J$\u0010=\u001a\u00020*2\b\b\u0001\u0010;\u001a\u00020(2\b\b\u0001\u0010\b\u001a\u00020<H\u0083 ¢\u0006\u0004\b=\u0010?J\u0010\u0010=\u001a\u00020*H\u0083 ¢\u0006\u0004\b=\u0010\fJ\u0010\u0010@\u001a\u00020\u0004H\u0083 ¢\u0006\u0004\b@\u0010\u0011J\u0010\u0010A\u001a\u00020(H\u0083 ¢\u0006\u0004\bA\u0010B\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006D"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "Lorg/bytedeco/javacpp/Pointer;", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentity", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "accountIdentifier", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "properties", "<init>", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "()V", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "clone", "()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "getIdentifier", "()Ljava/lang/String;", "getIdentity", "()Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "clientIdentifier", "", "getIsActive", "(Ljava/lang/String;)Z", "getIsEmpty", "()Z", "getIsLocal", "Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getActiveClients", "()Lcom/apple/mediaservices/amskit/bindings/StringVector;", "getStorefront", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;", "getProperties", "()Lcom/apple/mediaservices/amskit/bindings/accounts/IAccountProperties;", "T", "Lkotlin/Function1;", "cb", "withProperties", "(Loi/l;)Ljava/lang/Object;", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "identity", "", "setIdentity", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;)V", "isActive", "Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "setIsActive", "(ZLjava/lang/String;)Lcom/apple/mediaservices/amskit/bindings/ExpectedUnit;", "setIsLocal", "(ZLjava/lang/String;)V", CastRemoteClient.STOREFRONT_KEY, "setStorefront", "(Ljava/lang/String;Ljava/lang/String;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "toString", "accountIdentityImpl", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;", "allocate", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "(Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMapImpl;)V", "getIdentifierImpl", "getIdentityImpl", "()Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"IMediaAccount"})
public final class MediaAccountAdaptor extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0007H\u0087 J\u001d\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\b\b\u0001\u0010\f\u001a\u00020\u0007H\u0087 J\u001d\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u0005H\u0083 J\u001d\u0010\r\u001a\u00020\u000e2\b\b\u0001\u0010\u000f\u001a\u00020\u00052\b\b\u0001\u0010\u0010\u001a\u00020\u0011H\u0083 J\u0013\u0010\u0012\u001a\u00020\u00132\b\b\u0001\u0010\u000f\u001a\u00020\u0005H\u0083 ¨\u0006\u0014"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor$Companion;", "", "<init>", "()V", Constants.MessagePayloadKeys.FROM, "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "uptr", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptorUptr;", "addToVector", "", "vec", "Lcom/apple/mediaservices/amskit/bindings/IMediaAccountVector;", "ptr", "isEqual", "", CarrierLinkQueryParameters.ADAM_ID, "b", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Cast({"bool"})
        @Name({"operator=="})
        @Namespace("")
        public final boolean isEqual(@ByRef MediaAccountAdaptor a10, @ByRef AccountIdentityImpl b10) {
            return MediaAccountAdaptor.isEqual(a10, b10);
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Name({"toString"})
        @Namespace("::AMSCore")
        @StdString
        public final String toString(@ByRef MediaAccountAdaptor a10) {
            return MediaAccountAdaptor.toString(a10);
        }

        @Namespace("::AMSCore")
        public final void addToVector(@ByRef IMediaAccountVector vec, @UniquePtr MediaAccountAdaptorUptr ptr) {
            MediaAccountAdaptor.addToVector(vec, ptr);
        }

        @ByVal
        @Namespace("::AMSCore")
        @SharedPtr("AMSCore::IMediaAccount")
        @Name({"uniqueToShared<AMSCore::IMediaAccount>"})
        public final MediaAccountAdaptor from(@UniquePtr("AMSCore::IMediaAccount") MediaAccountAdaptorUptr uptr) {
            return MediaAccountAdaptor.from(uptr);
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Cast({"bool"})
        @Name({"operator=="})
        @Namespace("")
        public final boolean isEqual(@ByRef MediaAccountAdaptor a10, @ByRef MediaAccountAdaptor b10) {
            return MediaAccountAdaptor.isEqual(a10, b10);
        }
    }

    public MediaAccountAdaptor(AccountIdentity accountIdentity, String accountIdentifier, AMSAnyMap properties) {
        C19981l.m26525g(accountIdentity, "accountIdentity");
        C19981l.m26525g(accountIdentifier, "accountIdentifier");
        C19981l.m26525g(properties, "properties");
        allocate(accountIdentity.getNative(), accountIdentifier, properties.getInternal());
    }

    @Namespace("::AMSCore")
    public static final native void addToVector(@ByRef IMediaAccountVector iMediaAccountVector, @UniquePtr MediaAccountAdaptorUptr mediaAccountAdaptorUptr);

    @Name({"AMSCore::makeMediaAccount"})
    @SharedPtr
    private final native void allocate();

    @Name({"AMSCore::makeMediaAccount"})
    @SharedPtr
    private final native void allocate(@ByVal AccountIdentityImpl accountIdentityImpl, @ByVal AMSAnyMapImpl properties);

    @Name({"AMSCore::makeMediaAccount"})
    @SharedPtr
    private final native void allocate(@ByVal AccountIdentityImpl accountIdentityImpl, @ByVal @StdString String accountIdentifier, @ByVal AMSAnyMapImpl properties);

    @ByVal
    @Namespace("::AMSCore")
    @SharedPtr("AMSCore::IMediaAccount")
    @Name({"uniqueToShared<AMSCore::IMediaAccount>"})
    public static final native MediaAccountAdaptor from(@UniquePtr("AMSCore::IMediaAccount") MediaAccountAdaptorUptr mediaAccountAdaptorUptr);

    @Name({"getIdentifier"})
    @StdString
    private final native String getIdentifierImpl();

    @ByVal
    @Name({"getIdentity"})
    private final native AccountIdentityImpl getIdentityImpl();

    /* JADX INFO: Access modifiers changed from: private */
    @Cast({"bool"})
    @Name({"operator=="})
    @Namespace("")
    public static final native boolean isEqual(@ByRef MediaAccountAdaptor mediaAccountAdaptor, @ByRef AccountIdentityImpl accountIdentityImpl);

    /* JADX INFO: Access modifiers changed from: private */
    @Cast({"bool"})
    @Name({"operator=="})
    @Namespace("")
    public static final native boolean isEqual(@ByRef MediaAccountAdaptor mediaAccountAdaptor, @ByRef MediaAccountAdaptor mediaAccountAdaptor2);

    /* JADX INFO: Access modifiers changed from: private */
    @Name({"toString"})
    @Namespace("::AMSCore")
    @StdString
    public static final native String toString(@ByRef MediaAccountAdaptor mediaAccountAdaptor);

    @UniquePtr
    public final native MediaAccountAdaptorUptr clone();

    @Override // org.bytedeco.javacpp.Pointer
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (other instanceof MediaAccountAdaptor) {
            return INSTANCE.isEqual(this, (MediaAccountAdaptor) other);
        }
        if (other instanceof AccountIdentityImpl) {
            return INSTANCE.isEqual(this, (AccountIdentityImpl) other);
        }
        return false;
    }

    @ByVal
    public final native StringVector getActiveClients();

    public final String getIdentifier() {
        return getIdentifierImpl();
    }

    public final AccountIdentity getIdentity() {
        return new AccountIdentity(getIdentityImpl());
    }

    public final native boolean getIsActive(String clientIdentifier);

    public final native boolean getIsEmpty();

    public final native boolean getIsLocal();

    public final native boolean getIsLocal(String clientIdentifier);

    @ByRef
    public final native IAccountProperties getProperties();

    @ByVal
    @OptionalStringAdapter
    public final native String getStorefront(String clientIdentifier);

    public final native void setIdentity(@ByVal AccountIdentityImpl identity);

    @ByVal
    public final native ExpectedUnit setIsActive(boolean isActive, @StdString String clientIdentifier);

    public final native void setIsLocal(boolean isActive, @StdString String clientIdentifier);

    public final native void setStorefront(@OptionalStringAdapter String storefront, @StdString String clientIdentifier);

    @Override // org.bytedeco.javacpp.Pointer, java.lang.CharSequence
    public String toString() {
        return INSTANCE.toString(this);
    }

    public final <T> T withProperties(InterfaceC21233l<? super IAccountProperties, ? extends T> cb2) {
        C19981l.m26525g(cb2, "cb");
        IAccountProperties properties = getProperties();
        try {
            T tInvoke = cb2.invoke(properties);
            if (!(!getIsLocal() || getActiveClients().empty())) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            C3874b0.m5957b(properties, null);
            return tInvoke;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public MediaAccountAdaptor(AccountIdentity accountIdentity, AMSAnyMap properties) {
        C19981l.m26525g(accountIdentity, "accountIdentity");
        C19981l.m26525g(properties, "properties");
        allocate(accountIdentity.getNative(), properties.getInternal());
    }

    public MediaAccountAdaptor() {
        allocate();
    }
}
