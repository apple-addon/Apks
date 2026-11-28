package com.apple.mediaservices.amskit.bindings;

import com.apple.mediaservices.amskit.accounts.AccountProperties;
import com.apple.mediaservices.amskit.bindings.accounts.AccountIdentityImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import org.bytedeco.javacpp.Pointer;
import org.bytedeco.javacpp.annotation.ByVal;
import org.bytedeco.javacpp.annotation.Const;
import org.bytedeco.javacpp.annotation.Name;
import org.bytedeco.javacpp.annotation.Namespace;
import org.bytedeco.javacpp.annotation.Platform;
import org.bytedeco.javacpp.annotation.SharedPtr;
import org.bytedeco.javacpp.annotation.StdString;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Platform(include = {"AMSKit/Core/Metrics/MetricsIdentifierKey.hpp"})
@Namespace("::AMSCore")
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0001\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\t\u0010\u0004\u001a\u00020\u0005H\u0087 ¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "Lorg/bytedeco/javacpp/Pointer;", "<init>", "()V", "buildKey", "", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
@Name({"MetricsIdentifierKey"})
public final class MetricsIdentifierKeyBinding extends Pointer {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\u0004\u001a\u00020\u00052\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\b\u001a\u00020\t2\b\b\u0001\u0010\n\u001a\u00020\u000b2\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\tH\u0087 J1\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\r\u001a\u00020\t2\b\b\u0001\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\n\b\u0001\u0010\f\u001a\u0004\u0018\u00010\tH\u0087 ¨\u0006\u0012"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding$Companion;", "", "<init>", "()V", "make", "Lcom/apple/mediaservices/amskit/bindings/MetricsIdentifierKeyBinding;", "bag", "Lcom/apple/mediaservices/amskit/bindings/IBag;", "bagNamespace", "", "accountIdentity", "Lcom/apple/mediaservices/amskit/bindings/accounts/AccountIdentityImpl;", "clientDomain", "bagDomain", "resetInterval", "Lcom/apple/mediaservices/amskit/bindings/Chrono$Seconds;", AccountProperties.DSID, "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        @ByVal
        public final MetricsIdentifierKeyBinding make(@Const @SharedPtr IBag bag, @StdString String bagNamespace, @ByVal AccountIdentityImpl accountIdentity, @StdString @OptionalStringAdapter String clientDomain) {
            return MetricsIdentifierKeyBinding.make(bag, bagNamespace, accountIdentity, clientDomain);
        }

        private Companion() {
        }

        @ByVal
        public final MetricsIdentifierKeyBinding make(@StdString String bagDomain, @ByVal Chrono.Seconds resetInterval, long dsid, @StdString @OptionalStringAdapter String clientDomain) {
            return MetricsIdentifierKeyBinding.make(bagDomain, resetInterval, dsid, clientDomain);
        }
    }

    @ByVal
    public static final native MetricsIdentifierKeyBinding make(@Const @SharedPtr IBag iBag, @StdString String str, @ByVal AccountIdentityImpl accountIdentityImpl, @StdString @OptionalStringAdapter String str2);

    @ByVal
    public static final native MetricsIdentifierKeyBinding make(@StdString String str, @ByVal Chrono.Seconds seconds, long j10, @StdString @OptionalStringAdapter String str2);

    @StdString
    public final native String buildKey();
}
