package com.apple.android.music.storeapi.model.responses.p000private;

import A6.m;
import Hd.a;
import Hd.b;
import I3.C1283d;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "", "results", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "failure", "", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;Ljava/lang/Integer;)V", "getResults", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "getFailure", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "equals", "", "other", "hashCode", "toString", "", "DeviceLink", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final /* data */ class DeviceLinkResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Integer failure;
    private final DeviceLink results;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "toDeviceLinkResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final DeviceLinkResponse toDeviceLinkResponse(f<? extends Response> fVar) {
            return (DeviceLinkResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), DeviceLinkResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "", "code", "", "validator", "qrCode", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getValidator", "getQrCode", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class DeviceLink {
        private final String code;

        @SerializedName("qr-code")
        private final String qrCode;
        private final String url;
        private final String validator;

        public DeviceLink(String str, String str2, String str3, String str4) {
            this.code = str;
            this.validator = str2;
            this.qrCode = str3;
            this.url = str4;
        }

        public static /* synthetic */ DeviceLink copy$default(DeviceLink deviceLink, String str, String str2, String str3, String str4, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                str = deviceLink.code;
            }
            if ((i10 & 2) != 0) {
                str2 = deviceLink.validator;
            }
            if ((i10 & 4) != 0) {
                str3 = deviceLink.qrCode;
            }
            if ((i10 & 8) != 0) {
                str4 = deviceLink.url;
            }
            return deviceLink.copy(str, str2, str3, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getCode() {
            return this.code;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getValidator() {
            return this.validator;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getQrCode() {
            return this.qrCode;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getUrl() {
            return this.url;
        }

        public final DeviceLink copy(String code, String validator, String qrCode, String url) {
            return new DeviceLink(code, validator, qrCode, url);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DeviceLink)) {
                return false;
            }
            DeviceLink deviceLink = (DeviceLink) other;
            return l.c(this.code, deviceLink.code) && l.c(this.validator, deviceLink.validator) && l.c(this.qrCode, deviceLink.qrCode) && l.c(this.url, deviceLink.url);
        }

        public final String getCode() {
            return this.code;
        }

        public final String getQrCode() {
            return this.qrCode;
        }

        public final String getUrl() {
            return this.url;
        }

        public final String getValidator() {
            return this.validator;
        }

        public int hashCode() {
            String str = this.code;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.validator;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.qrCode;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.url;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        public String toString() {
            String str = this.code;
            String str2 = this.validator;
            return C1283d.e(m.b("DeviceLink(code=", str, ", validator=", str2, ", qrCode="), this.qrCode, ", url=", this.url, ")");
        }
    }

    public DeviceLinkResponse(DeviceLink deviceLink, Integer num) {
        this.results = deviceLink;
        this.failure = num;
    }

    public static /* synthetic */ DeviceLinkResponse copy$default(DeviceLinkResponse deviceLinkResponse, DeviceLink deviceLink, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            deviceLink = deviceLinkResponse.results;
        }
        if ((i10 & 2) != 0) {
            num = deviceLinkResponse.failure;
        }
        return deviceLinkResponse.copy(deviceLink, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final DeviceLink getResults() {
        return this.results;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getFailure() {
        return this.failure;
    }

    public final DeviceLinkResponse copy(DeviceLink results, Integer failure) {
        return new DeviceLinkResponse(results, failure);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DeviceLinkResponse)) {
            return false;
        }
        DeviceLinkResponse deviceLinkResponse = (DeviceLinkResponse) other;
        return l.c(this.results, deviceLinkResponse.results) && l.c(this.failure, deviceLinkResponse.failure);
    }

    public final Integer getFailure() {
        return this.failure;
    }

    public final DeviceLink getResults() {
        return this.results;
    }

    public int hashCode() {
        DeviceLink deviceLink = this.results;
        int iHashCode = (deviceLink == null ? 0 : deviceLink.hashCode()) * 31;
        Integer num = this.failure;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "DeviceLinkResponse(results=" + this.results + ", failure=" + this.failure + ")";
    }
}
