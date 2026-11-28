package com.apple.android.music.storeapi.modelprivate;

import bi.C10083v;
import com.apple.android.music.storeapi.model.Bag;
import com.apple.android.music.storeapi.stores.BagInMemoryStore;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import lb.C20306a;
import p067D1.C0767v;
import p149Gj.C1732w;
import p306Oc.C4446c;
import p558b0.C9581A;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0002,-B\u0011\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010'\u001a\u00020(H\u0016J\u0013\u0010)\u001a\u00020\u00182\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010+\u001a\u00020\u0007H\u0016R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001e\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0011\u0010#\u001a\u00020$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006."}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "", "builder", "Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;", "<init>", "(Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;)V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "accountId", "", "getAccountId", "()Ljava/lang/Long;", "setAccountId", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "type", "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "getType", "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "setType", "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V", "customBag", "", "getCustomBag", "()Ljava/lang/Boolean;", "setCustomBag", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "storeIdentifier", "getStoreIdentifier", "()Ljava/lang/String;", "setStoreIdentifier", "(Ljava/lang/String;)V", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "hashCode", "", "equals", "other", "toString", "Companion", "Builder", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class BagKey {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String TAG;
    private Long accountId;
    private Boolean customBag;
    private String storeIdentifier;
    private BagInMemoryStore.Type type;
    private final Headers varyHeaders;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010$\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0005J\u000e\u0010&\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\fJ\u000e\u0010'\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0012J\u000e\u0010(\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u0019J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010%\u001a\u00020\u001fJ\u0006\u0010*\u001a\u00020+R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\n\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0080\u000e¢\u0006\u0010\n\u0002\u0010\u0017\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006,"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey$Builder;", "", "<init>", "()V", "accountId", "", "getAccountId$StoreApi_musicRelease", "()Ljava/lang/Long;", "setAccountId$StoreApi_musicRelease", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "type", "Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "getType$StoreApi_musicRelease", "()Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;", "setType$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/stores/BagInMemoryStore$Type;)V", "customBag", "", "getCustomBag$StoreApi_musicRelease", "()Ljava/lang/Boolean;", "setCustomBag$StoreApi_musicRelease", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "storeIdentifier", "", "getStoreIdentifier$StoreApi_musicRelease", "()Ljava/lang/String;", "setStoreIdentifier$StoreApi_musicRelease", "(Ljava/lang/String;)V", "varyHeaders", "Lcom/apple/android/music/storeapi/modelprivate/Headers;", "getVaryHeaders$StoreApi_musicRelease", "()Lcom/apple/android/music/storeapi/modelprivate/Headers;", "setVaryHeaders$StoreApi_musicRelease", "(Lcom/apple/android/music/storeapi/modelprivate/Headers;)V", "setAccountId", "value", "setType", "setCustomBag", "setStoreIdentifier", "setVaryHeaders", "build", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Builder {
        private Long accountId;
        private Boolean customBag;
        private String storeIdentifier;
        private BagInMemoryStore.Type type;
        private Headers varyHeaders = new Headers();

        public final BagKey build() {
            return new BagKey(this);
        }

        /* JADX INFO: renamed from: getAccountId$StoreApi_musicRelease, reason: from getter */
        public final Long getAccountId() {
            return this.accountId;
        }

        /* JADX INFO: renamed from: getCustomBag$StoreApi_musicRelease, reason: from getter */
        public final Boolean getCustomBag() {
            return this.customBag;
        }

        /* JADX INFO: renamed from: getStoreIdentifier$StoreApi_musicRelease, reason: from getter */
        public final String getStoreIdentifier() {
            return this.storeIdentifier;
        }

        /* JADX INFO: renamed from: getType$StoreApi_musicRelease, reason: from getter */
        public final BagInMemoryStore.Type getType() {
            return this.type;
        }

        /* JADX INFO: renamed from: getVaryHeaders$StoreApi_musicRelease, reason: from getter */
        public final Headers getVaryHeaders() {
            return this.varyHeaders;
        }

        public final Builder setAccountId(long value) {
            this.accountId = Long.valueOf(value);
            return this;
        }

        public final void setAccountId$StoreApi_musicRelease(Long l) {
            this.accountId = l;
        }

        public final Builder setCustomBag(boolean value) {
            this.customBag = Boolean.valueOf(value);
            return this;
        }

        public final void setCustomBag$StoreApi_musicRelease(Boolean bool) {
            this.customBag = bool;
        }

        public final Builder setStoreIdentifier(String value) {
            C19981l.m26525g(value, "value");
            this.storeIdentifier = value;
            return this;
        }

        public final void setStoreIdentifier$StoreApi_musicRelease(String str) {
            this.storeIdentifier = str;
        }

        public final Builder setType(BagInMemoryStore.Type value) {
            C19981l.m26525g(value, "value");
            this.type = value;
            return this;
        }

        public final void setType$StoreApi_musicRelease(BagInMemoryStore.Type type) {
            this.type = type;
        }

        public final Builder setVaryHeaders(Headers value) {
            C19981l.m26525g(value, "value");
            this.varyHeaders.putAll(value);
            return this;
        }

        public final void setVaryHeaders$StoreApi_musicRelease(Headers headers) {
            C19981l.m26525g(headers, "<set-?>");
            this.varyHeaders = headers;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007J\u0006\u0010\b\u001a\u00020\u0005¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/storeapi/modelprivate/BagKey$Companion;", "", "<init>", "()V", "fromBag", "Lcom/apple/android/music/storeapi/modelprivate/BagKey;", "bag", "Lcom/apple/android/music/storeapi/model/Bag;", "fromCurrent", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final BagKey fromBag(Bag bag) {
            C19981l.m26525g(bag, "bag");
            return new Builder().setAccountId(bag.getAccountIdentifier()).setType(BagInMemoryStore.Type.Prod).setCustomBag(false).setStoreIdentifier(bag.getStoreFrontIdentifier()).setVaryHeaders(bag.getVaryHeaders()).build();
        }

        public final BagKey fromCurrent() {
            String strM26799k;
            Headers headers = new Headers();
            try {
                strM26799k = C0767v.m1394e().m26799k();
            } catch (Exception unused) {
                strM26799k = null;
            }
            if (strM26799k != null) {
                headers.set(AppleHeaderName.XAppleStoreFront, strM26799k);
            }
            C4446c.m6770h();
            headers.set(AppleHeaderName.UserAgent, C20306a.m26775j());
            Builder customBag = new Builder().setAccountId(0L).setType(BagInMemoryStore.Type.Prod).setCustomBag(false);
            if (strM26799k != null) {
                customBag.setStoreIdentifier(strM26799k);
            }
            return customBag.setVaryHeaders(headers).build();
        }

        private Companion() {
        }
    }

    public BagKey(Builder builder) {
        C19981l.m26525g(builder, "builder");
        this.TAG = "BagKey";
        Headers headers = new Headers();
        this.varyHeaders = headers;
        this.accountId = builder.getAccountId();
        this.type = builder.getType();
        this.customBag = builder.getCustomBag();
        this.storeIdentifier = builder.getStoreIdentifier();
        headers.putAll(builder.getVaryHeaders());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence hashCode$lambda$0(Pair it) {
        C19981l.m26525g(it, "it");
        return "{it.first}{it.second}";
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    public boolean equals(Object other) {
        boolean z10;
        if (other != null && (other instanceof BagKey)) {
            BagKey bagKey = (BagKey) other;
            if (!C19981l.m26521c(bagKey.accountId, this.accountId) || !C19981l.m26521c(bagKey.customBag, this.customBag) || !C1732w.m2980y(bagKey.storeIdentifier, this.storeIdentifier, true) || bagKey.type != this.type) {
                toString();
                bagKey.toString();
                return false;
            }
            for (Pair<? extends String, ? extends Object> pair : this.varyHeaders) {
                String first = pair.getFirst();
                Object second = pair.getSecond();
                boolean z11 = false;
                for (Pair<? extends String, ? extends Object> pair2 : bagKey.varyHeaders) {
                    boolean z12 = C1732w.m2975t(pair2.getFirst(), first) == 0;
                    if (z12) {
                        Object second2 = pair2.getSecond();
                        String str = second2 instanceof String ? (String) second2 : null;
                        if (str != null) {
                            C19981l.m26523e(second, "null cannot be cast to non-null type kotlin.String");
                            if (C1732w.m2975t(str, (String) second) == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                        } else {
                            z10 = false;
                        }
                        Object second3 = pair2.getSecond();
                        Objects.toString(second);
                        Objects.toString(second3);
                    } else {
                        z10 = false;
                    }
                    if (z12 && !z10) {
                        z11 = true;
                    }
                }
                if (z11) {
                }
            }
            return true;
        }
        return false;
    }

    public final Long getAccountId() {
        return this.accountId;
    }

    public final Boolean getCustomBag() {
        return this.customBag;
    }

    public final String getStoreIdentifier() {
        return this.storeIdentifier;
    }

    public final BagInMemoryStore.Type getType() {
        return this.type;
    }

    public final Headers getVaryHeaders() {
        return this.varyHeaders;
    }

    public int hashCode() {
        return Objects.hash(this.accountId, this.customBag, this.storeIdentifier, this.type, C10083v.m14454j0(this.varyHeaders, null, null, null, new C9581A(5), 31));
    }

    public final void setAccountId(Long l) {
        this.accountId = l;
    }

    public final void setCustomBag(Boolean bool) {
        this.customBag = bool;
    }

    public final void setStoreIdentifier(String str) {
        this.storeIdentifier = str;
    }

    public final void setType(BagInMemoryStore.Type type) {
        this.type = type;
    }

    public String toString() {
        return super.toString() + " accountId: " + this.accountId + " type: " + this.type + " customBag: " + this.customBag + " storeIdentifier: " + this.storeIdentifier + " varyHeaders: " + this.varyHeaders;
    }
}
