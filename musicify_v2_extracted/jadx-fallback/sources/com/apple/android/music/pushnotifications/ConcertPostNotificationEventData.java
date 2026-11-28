package com.apple.android.music.pushnotifications;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/apple/android/music/pushnotifications/ConcertPostNotificationEventData;", "", "requestBody", "", "geoHashLocation", "guid", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getRequestBody", "()Ljava/lang/String;", "getGeoHashLocation", "getGuid", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ConcertPostNotificationEventData {
    public static final int $stable = 0;
    private final java.lang.String geoHashLocation;
    private final java.lang.String guid;
    private final java.lang.String requestBody;

    public ConcertPostNotificationEventData(java.lang.String r2, java.lang.String r3, java.lang.String r4) {
            r1 = this;
            java.lang.String r0 = "requestBody"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "geoHashLocation"
            kotlin.jvm.internal.l.g(r3, r0)
            java.lang.String r0 = "guid"
            kotlin.jvm.internal.l.g(r4, r0)
            r1.<init>()
            r1.requestBody = r2
            r1.geoHashLocation = r3
            r1.guid = r4
            return
    }

    public static /* synthetic */ com.apple.android.music.pushnotifications.ConcertPostNotificationEventData copy$default(com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.requestBody
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.geoHashLocation
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.lang.String r3 = r0.guid
        L12:
            com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.requestBody
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.geoHashLocation
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final com.apple.android.music.pushnotifications.ConcertPostNotificationEventData copy(java.lang.String r1, java.lang.String r2, java.lang.String r3) {
            r0 = this;
            java.lang.String r0 = "requestBody"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "geoHashLocation"
            kotlin.jvm.internal.l.g(r2, r0)
            java.lang.String r0 = "guid"
            kotlin.jvm.internal.l.g(r3, r0)
            com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r0 = new com.apple.android.music.pushnotifications.ConcertPostNotificationEventData
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.pushnotifications.ConcertPostNotificationEventData
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.pushnotifications.ConcertPostNotificationEventData r5 = (com.apple.android.music.pushnotifications.ConcertPostNotificationEventData) r5
            java.lang.String r1 = r4.requestBody
            java.lang.String r3 = r5.requestBody
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.geoHashLocation
            java.lang.String r3 = r5.geoHashLocation
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.lang.String r4 = r4.guid
            java.lang.String r5 = r5.guid
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final java.lang.String getGeoHashLocation() {
            r0 = this;
            java.lang.String r0 = r0.geoHashLocation
            return r0
    }

    public final java.lang.String getGuid() {
            r0 = this;
            java.lang.String r0 = r0.guid
            return r0
    }

    public final java.lang.String getRequestBody() {
            r0 = this;
            java.lang.String r0 = r0.requestBody
            return r0
    }

    public int hashCode() {
            r3 = this;
            java.lang.String r0 = r3.requestBody
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.lang.String r2 = r3.geoHashLocation
            int r0 = J3.C.a(r0, r1, r2)
            java.lang.String r3 = r3.guid
            int r3 = r3.hashCode()
            int r3 = r3 + r0
            return r3
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.requestBody
            java.lang.String r1 = r5.geoHashLocation
            java.lang.String r5 = r5.guid
            java.lang.String r2 = "ConcertPostNotificationEventData(requestBody="
            java.lang.String r3 = ", geoHashLocation="
            java.lang.String r4 = ", guid="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = J3.B.a(r0, r5, r1)
            return r5
    }
}
