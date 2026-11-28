package com.apple.android.music.pushnotifications;

import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p006A6.C0087m;
import p195J3.C2446B;
import p195J3.C2448C;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m26486d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, m26487d2 = {"Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;", "", "requestBody", "", "geoHashLocation", "guid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequestBody", "()Ljava/lang/String;", "getGeoHashLocation", "getGuid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final /* data */ class ConcertPostNotificationEventData {
    public static final int $stable = 0;
    private final String geoHashLocation;
    private final String guid;
    private final String requestBody;

    public ConcertPostNotificationEventData(String requestBody, String geoHashLocation, String guid) {
        C19981l.m26525g(requestBody, "requestBody");
        C19981l.m26525g(geoHashLocation, "geoHashLocation");
        C19981l.m26525g(guid, "guid");
        this.requestBody = requestBody;
        this.geoHashLocation = geoHashLocation;
        this.guid = guid;
    }

    public static /* synthetic */ ConcertPostNotificationEventData copy$default(ConcertPostNotificationEventData concertPostNotificationEventData, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = concertPostNotificationEventData.requestBody;
        }
        if ((i10 & 2) != 0) {
            str2 = concertPostNotificationEventData.geoHashLocation;
        }
        if ((i10 & 4) != 0) {
            str3 = concertPostNotificationEventData.guid;
        }
        return concertPostNotificationEventData.copy(str, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRequestBody() {
        return this.requestBody;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getGeoHashLocation() {
        return this.geoHashLocation;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    public final ConcertPostNotificationEventData copy(String requestBody, String geoHashLocation, String guid) {
        C19981l.m26525g(requestBody, "requestBody");
        C19981l.m26525g(geoHashLocation, "geoHashLocation");
        C19981l.m26525g(guid, "guid");
        return new ConcertPostNotificationEventData(requestBody, geoHashLocation, guid);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConcertPostNotificationEventData)) {
            return false;
        }
        ConcertPostNotificationEventData concertPostNotificationEventData = (ConcertPostNotificationEventData) other;
        return C19981l.m26521c(this.requestBody, concertPostNotificationEventData.requestBody) && C19981l.m26521c(this.geoHashLocation, concertPostNotificationEventData.geoHashLocation) && C19981l.m26521c(this.guid, concertPostNotificationEventData.guid);
    }

    public final String getGeoHashLocation() {
        return this.geoHashLocation;
    }

    public final String getGuid() {
        return this.guid;
    }

    public final String getRequestBody() {
        return this.requestBody;
    }

    public int hashCode() {
        return this.guid.hashCode() + C2448C.m3853a(this.requestBody.hashCode() * 31, 31, this.geoHashLocation);
    }

    public String toString() {
        String str = this.requestBody;
        String str2 = this.geoHashLocation;
        return C2446B.m3847a(C0087m.m226b("ConcertPostNotificationEventData(requestBody=", str, ", geoHashLocation=", str2, ", guid="), this.guid, ")");
    }
}
