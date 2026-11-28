package com.apple.mediaservices.amskit.accounts;

import com.apple.android.music.player.mediarouter.cast.CastRemoteClient;
import com.apple.mediaservices.amskit.AMSException;
import com.apple.mediaservices.amskit.bindings.Expected;
import com.apple.mediaservices.amskit.bindings.StringVectorUtilsKt;
import com.apple.mediaservices.amskit.bindings.accounts.IAccountProperties;
import com.apple.mediaservices.amskit.bindings.accounts.MediaAccountAdaptor;
import com.apple.mediaservices.amskit.datastorage.AMSAny;
import com.apple.mediaservices.amskit.datastorage.AMSAnyImpl;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMapImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1471t;
import p279N5.C3874b0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B%\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\n\u0010\b\u001a\u00060\tj\u0002`\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\rB\u001b\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\u0004\u0010\u000eJ\u0006\u0010\u0011\u001a\u00020\u0000J\u0006\u0010\u0012\u001a\u00020\tJ\u0006\u0010\u0013\u001a\u00020\u0007J\u000e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u0017\u001a\u00020\u0015J\u0006\u0010\u0018\u001a\u00020\u0015J\u000e\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tJ\u0006\u0010\u001a\u001a\u00020\fJ\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\fJ\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\tJ\u000e\u0010!\u001a\u00020\u001c2\u0006\u0010\"\u001a\u00020\fJ\u0016\u0010#\u001a\u00020\u001c2\u0006\u0010 \u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u001fJ\u000e\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u0007J\u001e\u0010&\u001a\b\u0012\u0004\u0012\u00020\u001c0'2\u0006\u0010(\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tH\u0007J\u0016\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\tJ\u0018\u0010+\u001a\u00020\u001c2\b\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0016\u001a\u00020\tJ\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\t0.J\u0013\u0010/\u001a\u00020\u00152\b\u00100\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u00101\u001a\u00020\tH\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u00062"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/accounts/MediaAccount;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;)V", "accountIdentity", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;", "accountIdentifier", "", "Lcom/apple/mediaservices/amskit/accounts/AccountIdentifier;", "properties", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Ljava/lang/String;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "(Lcom/apple/mediaservices/amskit/accounts/AccountIdentity;Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/accounts/MediaAccountAdaptor;", "copy", "getIdentifier", "getIdentity", "getIsActive", "", "clientIdentifier", "getIsEmpty", "getIsLocal", "getStorefront", "takeModifiedProperties", "clearChanges", "", "getProperties", "getProperty", "Lcom/apple/mediaservices/amskit/datastorage/AMSAny;", "key", "setProperties", "map", "setProperty", "setIdentity", "identity", "setIsActive", "Lcom/apple/mediaservices/amskit/bindings/Expected;", "isActive", "setIsLocal", "isLocal", "setStorefront", CastRemoteClient.STOREFRONT_KEY, "getActiveClients", "", "equals", "other", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class MediaAccount {
    private final MediaAccountAdaptor internal;

    public MediaAccount(MediaAccountAdaptor internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final void clearChanges() throws Exception {
        takeModifiedProperties();
    }

    public final MediaAccount copy() {
        return new MediaAccount(this.internal.clone().toShared());
    }

    public boolean equals(Object other) {
        if (other == this) {
            return true;
        }
        if (other instanceof MediaAccount) {
            return C19981l.m26521c(this.internal, ((MediaAccount) other).internal);
        }
        if (other instanceof AccountIdentity) {
            return this.internal.equals(((AccountIdentity) other).getNative());
        }
        return false;
    }

    public final List<String> getActiveClients() {
        return C1471t.m2521M(StringVectorUtilsKt.asSequence(this.internal.getActiveClients()));
    }

    public final String getIdentifier() {
        return this.internal.getIdentifier();
    }

    public final AccountIdentity getIdentity() {
        return this.internal.getIdentity();
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final MediaAccountAdaptor getInternal() {
        return this.internal;
    }

    public final boolean getIsActive(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        return this.internal.getIsActive(clientIdentifier);
    }

    public final boolean getIsEmpty() {
        return this.internal.getIsEmpty();
    }

    public final boolean getIsLocal() {
        return this.internal.getIsLocal();
    }

    public final AMSAnyMap getProperties() throws Exception {
        MediaAccountAdaptor mediaAccountAdaptor = this.internal;
        IAccountProperties properties = mediaAccountAdaptor.getProperties();
        try {
            AMSAnyMapImpl values = properties.getValues();
            if (mediaAccountAdaptor.getIsLocal() && !mediaAccountAdaptor.getActiveClients().empty()) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            properties.close();
            return values.wrap();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public final AMSAny getProperty(String key) throws Exception {
        C19981l.m26525g(key, "key");
        MediaAccountAdaptor mediaAccountAdaptor = this.internal;
        IAccountProperties properties = mediaAccountAdaptor.getProperties();
        try {
            AMSAnyImpl value = properties.getValue(key);
            if (mediaAccountAdaptor.getIsLocal() && !mediaAccountAdaptor.getActiveClients().empty()) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            properties.close();
            return value.wrap();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public final String getStorefront(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        return this.internal.getStorefront(clientIdentifier);
    }

    public final void setIdentity(AccountIdentity identity) {
        C19981l.m26525g(identity, "identity");
        this.internal.setIdentity(identity.getNative());
    }

    public final Expected<Unit> setIsActive(boolean isActive, String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        if (!isActive || !getIsLocal()) {
            return this.internal.setIsActive(isActive, clientIdentifier).toExpected();
        }
        throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
    }

    public final void setIsLocal(boolean isLocal, String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        if (!isLocal || !getIsActive(clientIdentifier)) {
            this.internal.setIsLocal(isLocal, clientIdentifier);
            return;
        }
        throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
    }

    public final void setProperties(AMSAnyMap map) throws Exception {
        C19981l.m26525g(map, "map");
        MediaAccountAdaptor mediaAccountAdaptor = this.internal;
        IAccountProperties properties = mediaAccountAdaptor.getProperties();
        try {
            properties.setValues(map.getInternal());
            Unit unit = Unit.f64582a;
            if (mediaAccountAdaptor.getIsLocal() && !mediaAccountAdaptor.getActiveClients().empty()) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            properties.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public final void setProperty(String key, AMSAny map) throws Exception {
        C19981l.m26525g(key, "key");
        C19981l.m26525g(map, "map");
        MediaAccountAdaptor mediaAccountAdaptor = this.internal;
        IAccountProperties properties = mediaAccountAdaptor.getProperties();
        try {
            properties.setValue(key, map.getInternal());
            Unit unit = Unit.f64582a;
            if (mediaAccountAdaptor.getIsLocal() && !mediaAccountAdaptor.getActiveClients().empty()) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            properties.close();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public final void setStorefront(String storefront, String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        this.internal.setStorefront(storefront, clientIdentifier);
    }

    public final AMSAnyMap takeModifiedProperties() throws Exception {
        MediaAccountAdaptor mediaAccountAdaptor = this.internal;
        IAccountProperties properties = mediaAccountAdaptor.getProperties();
        try {
            AMSAnyMapImpl aMSAnyMapImplTakeModifiedProperties = properties.takeModifiedProperties();
            if (mediaAccountAdaptor.getIsLocal() && !mediaAccountAdaptor.getActiveClients().empty()) {
                throw new AMSException(AMSException.ErrorCode.invalidAccountState, AMSException.Category.Accounts, "The local account cannot be active", (String) null, (Throwable) null, (AMSAnyMap) null, 56, (C19976g) null);
            }
            properties.close();
            return aMSAnyMapImplTakeModifiedProperties.wrap();
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                C3874b0.m5957b(properties, th2);
                throw th3;
            }
        }
    }

    public String toString() {
        return this.internal.toString();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaAccount(AccountIdentity accountIdentity, String accountIdentifier, AMSAnyMap properties) {
        this(new MediaAccountAdaptor(accountIdentity, accountIdentifier, properties));
        C19981l.m26525g(accountIdentity, "accountIdentity");
        C19981l.m26525g(accountIdentifier, "accountIdentifier");
        C19981l.m26525g(properties, "properties");
    }

    public final boolean getIsLocal(String clientIdentifier) {
        C19981l.m26525g(clientIdentifier, "clientIdentifier");
        return this.internal.getIsLocal(clientIdentifier);
    }

    public /* synthetic */ MediaAccount(AccountIdentity accountIdentity, AMSAnyMap aMSAnyMap, int i10, C19976g c19976g) {
        this(accountIdentity, (i10 & 2) != 0 ? new AMSAnyMap() : aMSAnyMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MediaAccount(AccountIdentity accountIdentity, AMSAnyMap properties) {
        this(new MediaAccountAdaptor(accountIdentity, properties));
        C19981l.m26525g(accountIdentity, "accountIdentity");
        C19981l.m26525g(properties, "properties");
    }
}
