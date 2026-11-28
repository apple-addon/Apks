package com.apple.mediaservices.amskit.authentication;

import ai.C8537n;
import ai.C8538o;
import ai.InterfaceC8527d;
import com.apple.mediaservices.amskit.bindings.AndroidAuthContext;
import com.apple.mediaservices.amskit.datastorage.AMSAnyMap;
import com.apple.mediaservices.amskit.utils.BytePointerUtilsKt;
import com.apple.mediaservices.amsuikit.pageview.MVPDLinkQueryParameters;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p150H.C1787a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00172\u00020\u0001:\u0002\u0016\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\u0006\u0010\u0013\u001a\u00020\u0014J\b\u0010\u0015\u001a\u00020\u0010H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR$\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00078F@GX\u0086\u000e¢\u0006\f\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\bR\u0011\u0010\u000f\u001a\u00020\u00108F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0018"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext;", "", "internal", "Lcom/apple/mediaservices/amskit/bindings/AuthContext;", "<init>", "(Lcom/apple/mediaservices/amskit/bindings/AuthContext;)V", TtmlNode.ATTR_TTS_ORIGIN, "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "(Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;)V", "getInternal$AMSKit_fullRelease", "()Lcom/apple/mediaservices/amskit/bindings/AuthContext;", "value", "getOrigin", "()Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "setOrigin", "authContextId", "", "getAuthContextId", "()Ljava/lang/String;", "toAnyMap", "Lcom/apple/mediaservices/amskit/datastorage/AMSAnyMap;", "toString", "Origin", "Companion", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class AuthContext {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final com.apple.mediaservices.amskit.bindings.AuthContext internal;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\b\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u0007J\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\fH\u0002¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Companion;", "", "<init>", "()V", "cip", "Lcom/apple/mediaservices/amskit/authentication/AuthContext;", MVPDLinkQueryParameters.TOKEN, "", "purchaseOrFreeTrial", "code", "organic", "makeBinding", "Lcom/apple/mediaservices/amskit/bindings/AuthContext;", TtmlNode.ATTR_TTS_ORIGIN, "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "readOrigin", "binding", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final com.apple.mediaservices.amskit.bindings.AuthContext makeBinding(Origin origin) {
            if (origin instanceof Origin.CIP) {
                com.apple.mediaservices.amskit.bindings.AuthContext authContextMakeCIP = AndroidAuthContext.makeCIP(((Origin.CIP) origin).getToken());
                C19981l.m26524f(authContextMakeCIP, "makeCIP(...)");
                return authContextMakeCIP;
            }
            if (origin instanceof Origin.PurchaseOrFreeTrial) {
                com.apple.mediaservices.amskit.bindings.AuthContext authContextMakePurchaseOrFreeTrial = AndroidAuthContext.makePurchaseOrFreeTrial(((Origin.PurchaseOrFreeTrial) origin).getCode());
                C19981l.m26524f(authContextMakePurchaseOrFreeTrial, "makePurchaseOrFreeTrial(...)");
                return authContextMakePurchaseOrFreeTrial;
            }
            if (!(origin instanceof Origin.Organic)) {
                throw new C8537n();
            }
            com.apple.mediaservices.amskit.bindings.AuthContext authContextMakeOrganic = AndroidAuthContext.makeOrganic();
            C19981l.m26524f(authContextMakeOrganic, "makeOrganic(...)");
            return authContextMakeOrganic;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Origin readOrigin(com.apple.mediaservices.amskit.bindings.AuthContext binding) {
            byte originType = AndroidAuthContext.getOriginType(binding);
            if (originType == 0) {
                return new Origin.CIP(AndroidAuthContext.getOriginCIP(binding).toExpected().getOrThrow().token());
            }
            return originType == 1 ? new Origin.PurchaseOrFreeTrial(AndroidAuthContext.getOriginPurchaseOrFreeTrial(binding).toExpected().getOrThrow().code()) : Origin.Organic.INSTANCE;
        }

        public final AuthContext cip(String token) {
            com.apple.mediaservices.amskit.bindings.AuthContext authContextMakeCIP = AndroidAuthContext.makeCIP(token);
            C19981l.m26524f(authContextMakeCIP, "makeCIP(...)");
            return new AuthContext(authContextMakeCIP);
        }

        public final AuthContext organic() {
            com.apple.mediaservices.amskit.bindings.AuthContext authContextMakeOrganic = AndroidAuthContext.makeOrganic();
            C19981l.m26524f(authContextMakeOrganic, "makeOrganic(...)");
            return new AuthContext(authContextMakeOrganic);
        }

        public final AuthContext purchaseOrFreeTrial(String code) {
            com.apple.mediaservices.amskit.bindings.AuthContext authContextMakePurchaseOrFreeTrial = AndroidAuthContext.makePurchaseOrFreeTrial(code);
            C19981l.m26524f(authContextMakePurchaseOrFreeTrial, "makePurchaseOrFreeTrial(...)");
            return new AuthContext(authContextMakePurchaseOrFreeTrial);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "", "CIP", "PurchaseOrFreeTrial", "Organic", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public interface Origin {

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$CIP;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", MVPDLinkQueryParameters.TOKEN, "", "<init>", "(Ljava/lang/String;)V", "getToken", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class CIP implements Origin {
            private final String token;

            public CIP(String str) {
                this.token = str;
            }

            public static /* synthetic */ CIP copy$default(CIP cip, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = cip.token;
                }
                return cip.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getToken() {
                return this.token;
            }

            public final CIP copy(String token) {
                return new CIP(token);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof CIP) && C19981l.m26521c(this.token, ((CIP) other).token);
            }

            public final String getToken() {
                return this.token;
            }

            public int hashCode() {
                String str = this.token;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return C1787a.m3020f(new StringBuilder("CIP(token="), this.token, ')');
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$Organic;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class Organic implements Origin {
            public static final Organic INSTANCE = new Organic();

            private Organic() {
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof Organic);
            }

            public int hashCode() {
                return 1831415150;
            }

            public String toString() {
                return "Organic";
            }
        }

        /* JADX INFO: compiled from: MusicApp */
        @Metadata(m26486d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m26487d2 = {"Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin$PurchaseOrFreeTrial;", "Lcom/apple/mediaservices/amskit/authentication/AuthContext$Origin;", "code", "", "<init>", "(Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AMSKit_fullRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
        public static final /* data */ class PurchaseOrFreeTrial implements Origin {
            private final String code;

            public PurchaseOrFreeTrial(String str) {
                this.code = str;
            }

            public static /* synthetic */ PurchaseOrFreeTrial copy$default(PurchaseOrFreeTrial purchaseOrFreeTrial, String str, int i10, Object obj) {
                if ((i10 & 1) != 0) {
                    str = purchaseOrFreeTrial.code;
                }
                return purchaseOrFreeTrial.copy(str);
            }

            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getCode() {
                return this.code;
            }

            public final PurchaseOrFreeTrial copy(String code) {
                return new PurchaseOrFreeTrial(code);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof PurchaseOrFreeTrial) && C19981l.m26521c(this.code, ((PurchaseOrFreeTrial) other).code);
            }

            public final String getCode() {
                return this.code;
            }

            public int hashCode() {
                String str = this.code;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            public String toString() {
                return C1787a.m3020f(new StringBuilder("PurchaseOrFreeTrial(code="), this.code, ')');
            }
        }
    }

    public AuthContext(com.apple.mediaservices.amskit.bindings.AuthContext internal) {
        C19981l.m26525g(internal, "internal");
        this.internal = internal;
    }

    public final String getAuthContextId() {
        return BytePointerUtilsKt.stringOrEmpty(AndroidAuthContext.getAuthContextId(this.internal));
    }

    /* JADX INFO: renamed from: getInternal$AMSKit_fullRelease, reason: from getter */
    public final com.apple.mediaservices.amskit.bindings.AuthContext getInternal() {
        return this.internal;
    }

    public final Origin getOrigin() {
        return INSTANCE.readOrigin(this.internal);
    }

    @InterfaceC8527d
    public final void setOrigin(Origin value) {
        C19981l.m26525g(value, "value");
        throw new C8538o();
    }

    public final AMSAnyMap toAnyMap() {
        return this.internal.toAnyMap().wrap();
    }

    public String toString() {
        return "AuthContext(origin=" + getOrigin() + ", authContextId=" + getAuthContextId() + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AuthContext(Origin origin) {
        this(INSTANCE.makeBinding(origin));
        C19981l.m26525g(origin, "origin");
    }
}
