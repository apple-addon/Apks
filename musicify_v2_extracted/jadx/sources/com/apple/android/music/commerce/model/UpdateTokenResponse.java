package com.apple.android.music.commerce.model;

import Hd.a;
import Hd.b;
import com.apple.android.music.figarometrics.events.Event;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR:\u0010\r\u001a\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000ej\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u000f\u0018\u0001`\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", Event.EVENT_TYPE, "", "getEventType", "()Ljava/lang/String;", "setEventType", "(Ljava/lang/String;)V", "skuType", "getSkuType", "setSkuType", "metrics", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "getMetrics", "()Ljava/util/HashMap;", "setMetrics", "(Ljava/util/HashMap;)V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateTokenResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String eventType;
    private HashMap<String, Object> metrics;
    private String skuType;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateTokenResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "toUpdateTokenResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateTokenResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final UpdateTokenResponse toUpdateTokenResponse(f<? extends Response> fVar) {
            return (UpdateTokenResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), UpdateTokenResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final HashMap<String, Object> getMetrics() {
        return this.metrics;
    }

    public final String getSkuType() {
        return this.skuType;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setMetrics(HashMap<String, Object> map) {
        this.metrics = map;
    }

    public final void setSkuType(String str) {
        this.skuType = str;
    }
}
