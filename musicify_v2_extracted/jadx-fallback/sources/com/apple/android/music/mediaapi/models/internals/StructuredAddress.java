package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\"!BO\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nBW\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0019\u001a\u0004\b\u001c\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0019\u001a\u0004\b\u001e\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0019\u001a\u0004\b\u001f\u0010\u001bR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0019\u001a\u0004\b \u0010\u001b¨\u0006#"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;", "Ljava/io/Serializable;", "", "address", "country", "countryIsoCode", "region", "city", "postCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;Lek/b;Ldk/e;)V", "write$Self", "Ljava/lang/String;", "getAddress", "()Ljava/lang/String;", "getCountry", "getCountryIsoCode", "getRegion", "getCity", "getPostCode", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class StructuredAddress implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.StructuredAddress.Companion Companion = null;
    private final java.lang.String address;
    private final java.lang.String city;
    private final java.lang.String country;
    private final java.lang.String countryIsoCode;
    private final java.lang.String postCode;
    private final java.lang.String region;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/StructuredAddress;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.StructuredAddress> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.StructuredAddress$$serializer r0 = com.apple.android.music.mediaapi.models.internals.StructuredAddress$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.StructuredAddress$Companion r0 = new com.apple.android.music.mediaapi.models.internals.StructuredAddress$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.StructuredAddress.Companion = r0
            return
    }

    public StructuredAddress() {
            r9 = this;
            r7 = 63
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r0 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ StructuredAddress(int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, fk.k0 r9) {
            r1 = this;
            r1.<init>()
            r9 = r2 & 1
            r0 = 0
            if (r9 != 0) goto Lb
            r1.address = r0
            goto Ld
        Lb:
            r1.address = r3
        Ld:
            r3 = r2 & 2
            if (r3 != 0) goto L14
            r1.country = r0
            goto L16
        L14:
            r1.country = r4
        L16:
            r3 = r2 & 4
            if (r3 != 0) goto L1d
            r1.countryIsoCode = r0
            goto L1f
        L1d:
            r1.countryIsoCode = r5
        L1f:
            r3 = r2 & 8
            if (r3 != 0) goto L26
            r1.region = r0
            goto L28
        L26:
            r1.region = r6
        L28:
            r3 = r2 & 16
            if (r3 != 0) goto L2f
            r1.city = r0
            goto L31
        L2f:
            r1.city = r7
        L31:
            r2 = r2 & 32
            if (r2 != 0) goto L38
            r1.postCode = r0
            return
        L38:
            r1.postCode = r8
            return
    }

    public StructuredAddress(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            r0 = this;
            r0.<init>()
            r0.address = r1
            r0.country = r2
            r0.countryIsoCode = r3
            r0.region = r4
            r0.city = r5
            r0.postCode = r6
            return
    }

    public /* synthetic */ StructuredAddress(java.lang.String r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8, kotlin.jvm.internal.C5263g r9) {
            r1 = this;
            r9 = r8 & 1
            r0 = 0
            if (r9 == 0) goto L6
            r2 = r0
        L6:
            r9 = r8 & 2
            if (r9 == 0) goto Lb
            r3 = r0
        Lb:
            r9 = r8 & 4
            if (r9 == 0) goto L10
            r4 = r0
        L10:
            r9 = r8 & 8
            if (r9 == 0) goto L15
            r5 = r0
        L15:
            r9 = r8 & 16
            if (r9 == 0) goto L1a
            r6 = r0
        L1a:
            r8 = r8 & 32
            if (r8 == 0) goto L1f
            r7 = r0
        L1f:
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.StructuredAddress r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.address
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.address
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.country
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.country
            r2 = 1
            r4.Z(r5, r2, r0, r1)
        L26:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L2d
            goto L31
        L2d:
            java.lang.String r0 = r3.countryIsoCode
            if (r0 == 0) goto L39
        L31:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.countryIsoCode
            r2 = 2
            r4.Z(r5, r2, r0, r1)
        L39:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L40
            goto L44
        L40:
            java.lang.String r0 = r3.region
            if (r0 == 0) goto L4c
        L44:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.region
            r2 = 3
            r4.Z(r5, r2, r0, r1)
        L4c:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L53
            goto L57
        L53:
            java.lang.String r0 = r3.city
            if (r0 == 0) goto L5f
        L57:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.city
            r2 = 4
            r4.Z(r5, r2, r0, r1)
        L5f:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L66
            goto L6a
        L66:
            java.lang.String r0 = r3.postCode
            if (r0 == 0) goto L72
        L6a:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.postCode
            r1 = 5
            r4.Z(r5, r1, r0, r3)
        L72:
            return
    }

    public final java.lang.String getAddress() {
            r0 = this;
            java.lang.String r0 = r0.address
            return r0
    }

    public final java.lang.String getCity() {
            r0 = this;
            java.lang.String r0 = r0.city
            return r0
    }

    public final java.lang.String getCountry() {
            r0 = this;
            java.lang.String r0 = r0.country
            return r0
    }

    public final java.lang.String getCountryIsoCode() {
            r0 = this;
            java.lang.String r0 = r0.countryIsoCode
            return r0
    }

    public final java.lang.String getPostCode() {
            r0 = this;
            java.lang.String r0 = r0.postCode
            return r0
    }

    public final java.lang.String getRegion() {
            r0 = this;
            java.lang.String r0 = r0.region
            return r0
    }
}
