package com.apple.android.music.playback.player.mediasource;

import bi.C10083v;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.gms.internal.measurement.C17167h0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import kotlin.jvm.internal.C19981l;
import p118F9.C1365k;
import p149Gj.C1731v;
import p149Gj.C1732w;
import p679hi.InterfaceC18961a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 #2\u00020\u0001:\u0003#$%B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0015\u001a\u00020\u0007J\u0006\u0010\u0016\u001a\u00020\u0007J\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0019\u001a\u00020\u0012J\u0006\u0010\u001a\u001a\u00020\u0007J\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u001cJ\u0006\u0010\u001d\u001a\u00020\fJ\u0006\u0010\u001e\u001a\u00020\u0007J\u0016\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bJ\u0016\u0010 \u001a\u0004\u0018\u00010!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\f0\u001cR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00050\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "", "<init>", "()V", "_error", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "_cancelsPurchaseBatch", "", "_isPartial", "_invalidateURLBags", "_metrics", "", "", "_items", "", "Lcom/apple/android/music/playback/player/mediasource/PurchaseItem;", "_itemErrors", "", "", "_didRequestPermission", "_permissionRequestIdentifier", "cancelsPurchaseBatch", "didRequestPermission", "error", "errorForItemIdentifier", "itemIdentifier", "isPartial", "items", "", "permissionRequestIdentifier", "shouldInvalidateURLBags", "metrics", "assetForFlavor", "Lcom/apple/android/music/playback/player/mediasource/PurchaseAsset;", "desiredFlavorTypes", "Companion", "ErrorCode", "StoreErrorCondition", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class PurchaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final String TAG = "PurchaseResponse";
    private boolean _cancelsPurchaseBatch;
    private boolean _didRequestPermission;
    private StoreErrorCondition _error;
    private boolean _invalidateURLBags;
    private boolean _isPartial;
    private final Map<Long, StoreErrorCondition> _itemErrors;
    private final List<PurchaseItem> _items;
    private Map<String, ? extends Object> _metrics;
    private String _permissionRequestIdentifier;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u0006\u001a\u00020\u00072\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\tJ\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u000e\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0005J9\u0010\u000f\u001a\u0004\u0018\u00010\u00012\u0014\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\t2\u0012\u0010\u0011\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u0012\"\u00020\u0005H\u0002¢\u0006\u0002\u0010\u0013J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$Companion;", "", "<init>", "()V", "TAG", "", "fromProtocolDictionary", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse;", "protocolDictionary", "", "fromError", "error", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "fromPermissionRequest", "permissionRequestIdentifier", "firstValueForKeys", "dictionary", "keys", "", "(Ljava/util/Map;[Ljava/lang/String;)Ljava/lang/Object;", "longValueForAny", "", "value", "boolValueForAny", "", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        private final boolean boolValueForAny(Object value) {
            if (value instanceof Boolean) {
                return ((Boolean) value).booleanValue();
            }
            if (value instanceof Number) {
                return ((Number) value).intValue() != 0;
            }
            if (value instanceof String) {
                return C1732w.m2980y((String) value, "true", true) || C19981l.m26521c(value, "1");
            }
            return false;
        }

        private final Object firstValueForKeys(Map<String, ? extends Object> dictionary, String... keys) {
            for (String str : keys) {
                Object obj = dictionary.get(str);
                if (obj != null) {
                    return obj;
                }
            }
            return null;
        }

        private final long longValueForAny(Object value) {
            if (value instanceof Long) {
                return ((Number) value).longValue();
            }
            if (value instanceof Integer) {
                return ((Number) value).intValue();
            }
            if (!(value instanceof String)) {
                if (value instanceof Number) {
                    return ((Number) value).longValue();
                }
                return 0L;
            }
            Long lM2968r = C1731v.m2968r((String) value);
            if (lM2968r != null) {
                return lM2968r.longValue();
            }
            return 0L;
        }

        public final PurchaseResponse fromError(StoreErrorCondition error) {
            C19981l.m26525g(error, "error");
            PurchaseResponse purchaseResponse = new PurchaseResponse(null);
            purchaseResponse._error = error;
            purchaseResponse._cancelsPurchaseBatch = false;
            ErrorCode code = error.getCode();
            error.getDescription();
            error.getExtErrorCode();
            Objects.toString(code);
            return purchaseResponse;
        }

        public final PurchaseResponse fromPermissionRequest(String permissionRequestIdentifier) {
            C19981l.m26525g(permissionRequestIdentifier, "permissionRequestIdentifier");
            PurchaseResponse purchaseResponse = new PurchaseResponse(null);
            purchaseResponse._didRequestPermission = true;
            purchaseResponse._error = null;
            purchaseResponse._permissionRequestIdentifier = permissionRequestIdentifier;
            purchaseResponse._cancelsPurchaseBatch = false;
            return purchaseResponse;
        }

        public final PurchaseResponse fromProtocolDictionary(Map<String, ? extends Object> protocolDictionary) {
            PurchaseResponse purchaseResponse = new PurchaseResponse(null);
            if (protocolDictionary == null) {
                purchaseResponse._error = new StoreErrorCondition(ErrorCode.UNKNOWN, "Unknown error", 0L);
                return purchaseResponse;
            }
            if (protocolDictionary.containsKey("metrics")) {
                Object obj = protocolDictionary.get("metrics");
                purchaseResponse._metrics = obj instanceof Map ? (Map) obj : null;
            }
            purchaseResponse._cancelsPurchaseBatch = boolValueForAny(protocolDictionary.get("cancel-purchase-batch"));
            purchaseResponse._isPartial = boolValueForAny(protocolDictionary.get("trigger-download"));
            purchaseResponse._invalidateURLBags = boolValueForAny(protocolDictionary.get("invalidate-url-bags"));
            long jLongValueForAny = longValueForAny(protocolDictionary.get("failureType"));
            boolean unused = purchaseResponse._cancelsPurchaseBatch;
            if (jLongValueForAny != 0 || purchaseResponse._cancelsPurchaseBatch) {
                purchaseResponse._error = new StoreErrorCondition(ErrorCode.ITUNES_STORE_ERROR, "iTunesStoreError", jLongValueForAny);
            }
            Object objFirstValueForKeys = firstValueForKeys(protocolDictionary, "items", "songList");
            List list = objFirstValueForKeys instanceof List ? (List) objFirstValueForKeys : null;
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof Map) {
                        Map map = next != null ? (Map) next : null;
                        if (map != null) {
                            purchaseResponse._items.add(new PurchaseItem(map));
                        }
                    }
                }
            }
            return purchaseResponse;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", "", "<init>", "(Ljava/lang/String;I)V", "UNKNOWN", "ITUNES_STORE_ERROR", "PLATFORM", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public enum ErrorCode {
        UNKNOWN,
        ITUNES_STORE_ERROR,
        PLATFORM;

        private static final /* synthetic */ InterfaceC18961a $ENTRIES = C17167h0.m21477e(values());

        public static InterfaceC18961a<ErrorCode> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J)\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, m26487d2 = {"Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$StoreErrorCondition;", "", "code", "Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", AMSException.ErrorDescription, "", "extErrorCode", "", "<init>", "(Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;Ljava/lang/String;J)V", "getCode", "()Lcom/apple/android/music/playback/player/mediasource/PurchaseResponse$ErrorCode;", "getDescription", "()Ljava/lang/String;", "getExtErrorCode", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final /* data */ class StoreErrorCondition {
        private final ErrorCode code;
        private final String description;
        private final long extErrorCode;

        public StoreErrorCondition(ErrorCode code, String str, long j10) {
            C19981l.m26525g(code, "code");
            this.code = code;
            this.description = str;
            this.extErrorCode = j10;
        }

        public static /* synthetic */ StoreErrorCondition copy$default(StoreErrorCondition storeErrorCondition, ErrorCode errorCode, String str, long j10, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                errorCode = storeErrorCondition.code;
            }
            if ((i10 & 2) != 0) {
                str = storeErrorCondition.description;
            }
            if ((i10 & 4) != 0) {
                j10 = storeErrorCondition.extErrorCode;
            }
            return storeErrorCondition.copy(errorCode, str, j10);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ErrorCode getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final long getExtErrorCode() {
            return this.extErrorCode;
        }

        public final StoreErrorCondition copy(ErrorCode code, String description, long extErrorCode) {
            C19981l.m26525g(code, "code");
            return new StoreErrorCondition(code, description, extErrorCode);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StoreErrorCondition)) {
                return false;
            }
            StoreErrorCondition storeErrorCondition = (StoreErrorCondition) other;
            return this.code == storeErrorCondition.code && C19981l.m26521c(this.description, storeErrorCondition.description) && this.extErrorCode == storeErrorCondition.extErrorCode;
        }

        public final ErrorCode getCode() {
            return this.code;
        }

        public final String getDescription() {
            return this.description;
        }

        public final long getExtErrorCode() {
            return this.extErrorCode;
        }

        public int hashCode() {
            int iHashCode = this.code.hashCode() * 31;
            String str = this.description;
            return Long.hashCode(this.extErrorCode) + ((iHashCode + (str == null ? 0 : str.hashCode())) * 31);
        }

        public String toString() {
            ErrorCode errorCode = this.code;
            String str = this.description;
            long j10 = this.extErrorCode;
            StringBuilder sb2 = new StringBuilder("StoreErrorCondition(code=");
            sb2.append(errorCode);
            sb2.append(", description=");
            sb2.append(str);
            sb2.append(", extErrorCode=");
            return C1365k.m2298b(j10, ")", sb2);
        }
    }

    public /* synthetic */ PurchaseResponse(C19976g c19976g) {
        this();
    }

    public final PurchaseAsset assetForFlavor(List<String> desiredFlavorTypes) {
        C19981l.m26525g(desiredFlavorTypes, "desiredFlavorTypes");
        PurchaseItem purchaseItem = (PurchaseItem) C10083v.m14448d0(this._items);
        if (purchaseItem == null) {
            return null;
        }
        Iterator<String> it = desiredFlavorTypes.iterator();
        while (it.hasNext()) {
            PurchaseAsset purchaseAssetAssetForFlavor = purchaseItem.assetForFlavor(it.next());
            if (purchaseAssetAssetForFlavor != null) {
                return purchaseAssetAssetForFlavor;
            }
        }
        return (PurchaseAsset) C10083v.m14448d0(purchaseItem.assets());
    }

    /* JADX INFO: renamed from: cancelsPurchaseBatch, reason: from getter */
    public final boolean get_cancelsPurchaseBatch() {
        return this._cancelsPurchaseBatch;
    }

    /* JADX INFO: renamed from: didRequestPermission, reason: from getter */
    public final boolean get_didRequestPermission() {
        return this._didRequestPermission;
    }

    /* JADX INFO: renamed from: error, reason: from getter */
    public final StoreErrorCondition get_error() {
        return this._error;
    }

    public final StoreErrorCondition errorForItemIdentifier(long itemIdentifier) {
        return this._itemErrors.get(Long.valueOf(itemIdentifier));
    }

    /* JADX INFO: renamed from: isPartial, reason: from getter */
    public final boolean get_isPartial() {
        return this._isPartial;
    }

    public final List<PurchaseItem> items() {
        return this._items;
    }

    public final Map<String, Object> metrics() {
        return this._metrics;
    }

    /* JADX INFO: renamed from: permissionRequestIdentifier, reason: from getter */
    public final String get_permissionRequestIdentifier() {
        return this._permissionRequestIdentifier;
    }

    /* JADX INFO: renamed from: shouldInvalidateURLBags, reason: from getter */
    public final boolean get_invalidateURLBags() {
        return this._invalidateURLBags;
    }

    private PurchaseResponse() {
        this._items = new ArrayList();
        this._itemErrors = new LinkedHashMap();
        this._permissionRequestIdentifier = "";
    }
}
