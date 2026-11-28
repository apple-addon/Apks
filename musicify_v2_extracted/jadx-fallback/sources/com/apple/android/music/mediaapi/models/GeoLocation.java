package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0002\u001a\u0019B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017¨\u0006\u001b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/GeoLocation;", "Ljava/io/Serializable;", "", "latitude", "longitude", "<init>", "(Ljava/lang/Float;Ljava/lang/Float;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/Float;Ljava/lang/Float;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/GeoLocation;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/Float;", "getLatitude", "()Ljava/lang/Float;", "getLongitude", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class GeoLocation implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.GeoLocation.Companion Companion = null;
    private final java.lang.Float latitude;
    private final java.lang.Float longitude;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/GeoLocation$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/GeoLocation;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.C5263g r1) {
                r0 = this;
                r0.<init>()
                return
        }

        public final p044bk.c<com.apple.android.music.mediaapi.models.GeoLocation> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.GeoLocation$$serializer r0 = com.apple.android.music.mediaapi.models.GeoLocation$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.GeoLocation$Companion r0 = new com.apple.android.music.mediaapi.models.GeoLocation$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.GeoLocation.Companion = r0
            return
    }

    public GeoLocation() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ GeoLocation(int r2, java.lang.Float r3, java.lang.Float r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.latitude = r0
            goto Ld
        Lb:
            r1.latitude = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.longitude = r0
            return
        L14:
            r1.longitude = r4
            return
    }

    public GeoLocation(java.lang.Float r1, java.lang.Float r2) {
            r0 = this;
            r0.<init>()
            r0.latitude = r1
            r0.longitude = r2
            return
    }

    public /* synthetic */ GeoLocation(java.lang.Float r2, java.lang.Float r3, int r4, kotlin.jvm.internal.C5263g r5) {
            r1 = this;
            r5 = r4 & 1
            r0 = 0
            if (r5 == 0) goto L6
            r2 = r0
        L6:
            r4 = r4 & 2
            if (r4 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.GeoLocation r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.Float r0 = r3.latitude
            if (r0 == 0) goto L13
        Lb:
            fk.B r0 = fk.B.f58260a
            java.lang.Float r1 = r3.latitude
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.Float r0 = r3.longitude
            if (r0 == 0) goto L26
        L1e:
            fk.B r0 = fk.B.f58260a
            java.lang.Float r3 = r3.longitude
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.Float getLatitude() {
            r0 = this;
            java.lang.Float r0 = r0.latitude
            return r0
    }

    public final java.lang.Float getLongitude() {
            r0 = this;
            java.lang.Float r0 = r0.longitude
            return r0
    }
}
