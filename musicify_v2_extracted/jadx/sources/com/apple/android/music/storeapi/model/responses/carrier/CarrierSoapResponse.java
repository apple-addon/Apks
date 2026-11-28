package com.apple.android.music.storeapi.model.responses.carrier;

import com.apple.android.music.storeapi.modelprivate.Response;
import com.apple.mediaservices.amskit.AMSException;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "", AMSException.ErrorStatusCode, "", TtmlNode.TAG_BODY, "", "<init>", "(ILjava/lang/String;)V", "getStatusCode", "()I", "getBody", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class CarrierSoapResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String body;
    private final int statusCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "toCarrierSoapResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/carrier/CarrierSoapResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final CarrierSoapResponse toCarrierSoapResponse(f<? extends Response> fVar) {
            l.g(fVar, "<this>");
            B b10 = fVar.f76211b;
            return new CarrierSoapResponse(b10.getStatusCode(), b10.bodyAsString());
        }

        private Companion() {
        }
    }

    public CarrierSoapResponse(int i10, String body) {
        l.g(body, "body");
        this.statusCode = i10;
        this.body = body;
    }

    public static /* synthetic */ CarrierSoapResponse copy$default(CarrierSoapResponse carrierSoapResponse, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = carrierSoapResponse.statusCode;
        }
        if ((i11 & 2) != 0) {
            str = carrierSoapResponse.body;
        }
        return carrierSoapResponse.copy(i10, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStatusCode() {
        return this.statusCode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    public final CarrierSoapResponse copy(int statusCode, String body) {
        l.g(body, "body");
        return new CarrierSoapResponse(statusCode, body);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarrierSoapResponse)) {
            return false;
        }
        CarrierSoapResponse carrierSoapResponse = (CarrierSoapResponse) other;
        return this.statusCode == carrierSoapResponse.statusCode && l.c(this.body, carrierSoapResponse.body);
    }

    public final String getBody() {
        return this.body;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public int hashCode() {
        return this.body.hashCode() + (Integer.hashCode(this.statusCode) * 31);
    }

    public String toString() {
        return "CarrierSoapResponse(statusCode=" + this.statusCode + ", body=" + this.body + ")";
    }
}
