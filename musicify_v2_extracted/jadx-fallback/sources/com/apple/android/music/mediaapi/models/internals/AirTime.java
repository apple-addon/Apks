package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u0000 ,2\u00020\u0001:\u0002-,B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001dJ(\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\u001dJ\u0010\u0010\"\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010)\u001a\u0004\b+\u0010\u001d¨\u0006."}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AirTime;", "Ljava/io/Serializable;", "", "start", "end", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/AirTime;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Date;", "getStartTime", "()Ljava/util/Date;", "getEndTime", "Lcom/apple/android/music/model/AirTime;", "toDataModelAirTime", "()Lcom/apple/android/music/model/AirTime;", "component1", "()Ljava/lang/String;", "component2", "copy", "(Ljava/lang/String;Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/AirTime;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStart", "getEnd", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class AirTime implements java.io.Serializable {
    public static final com.apple.android.music.mediaapi.models.internals.AirTime.Companion Companion = null;
    private final java.lang.String end;
    private final java.lang.String start;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/AirTime$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/AirTime;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.AirTime> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.AirTime$$serializer r0 = com.apple.android.music.mediaapi.models.internals.AirTime$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.AirTime$Companion r0 = new com.apple.android.music.mediaapi.models.internals.AirTime$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.AirTime.Companion = r0
            return
    }

    public AirTime() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ AirTime(int r2, java.lang.String r3, java.lang.String r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.start = r0
            goto Ld
        Lb:
            r1.start = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.end = r0
            return
        L14:
            r1.end = r4
            return
    }

    public AirTime(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.end = r2
            return
    }

    public /* synthetic */ AirTime(java.lang.String r2, java.lang.String r3, int r4, kotlin.jvm.internal.C5263g r5) {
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

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.AirTime copy$default(com.apple.android.music.mediaapi.models.internals.AirTime r0, java.lang.String r1, java.lang.String r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.start
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.String r2 = r0.end
        Lc:
            com.apple.android.music.mediaapi.models.internals.AirTime r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.AirTime r3, ek.b r4, p088dk.e r5) {
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L7
            goto Lb
        L7:
            java.lang.String r0 = r3.start
            if (r0 == 0) goto L13
        Lb:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.start
            r2 = 0
            r4.Z(r5, r2, r0, r1)
        L13:
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto L1a
            goto L1e
        L1a:
            java.lang.String r0 = r3.end
            if (r0 == 0) goto L26
        L1e:
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r3 = r3.end
            r1 = 1
            r4.Z(r5, r1, r0, r3)
        L26:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.start
            return r0
    }

    public final java.lang.String component2() {
            r0 = this;
            java.lang.String r0 = r0.end
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.AirTime copy(java.lang.String r1, java.lang.String r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.AirTime r0 = new com.apple.android.music.mediaapi.models.internals.AirTime
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.AirTime
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.AirTime r5 = (com.apple.android.music.mediaapi.models.internals.AirTime) r5
            java.lang.String r1 = r4.start
            java.lang.String r3 = r5.start
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r4 = r4.end
            java.lang.String r5 = r5.end
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getEnd() {
            r0 = this;
            java.lang.String r0 = r0.end
            return r0
    }

    public final java.util.Date getEndTime() throws java.lang.Exception {
            r3 = this;
            java.lang.String r0 = r3.end     // Catch: java.lang.Exception -> L7
            java.util.Date r3 = p515z9.a.a(r0)     // Catch: java.lang.Exception -> L7
            return r3
        L7:
            r0 = move-exception
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r3 = r3.end
            java.lang.String r2 = "the end string is NOT a valid ISO date string: "
            java.lang.String r3 = A.b.e(r2, r3)
            r1.<init>(r3, r0)
            throw r1
    }

    public final java.lang.String getStart() {
            r0 = this;
            java.lang.String r0 = r0.start
            return r0
    }

    public final java.util.Date getStartTime() throws java.lang.Exception {
            r3 = this;
            java.lang.String r0 = r3.start     // Catch: java.lang.Exception -> L7
            java.util.Date r3 = p515z9.a.a(r0)     // Catch: java.lang.Exception -> L7
            return r3
        L7:
            r0 = move-exception
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r3 = r3.start
            java.lang.String r2 = "the start string is NOT a valid ISO date string: "
            java.lang.String r3 = A.b.e(r2, r3)
            r1.<init>(r3, r0)
            throw r1
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.start
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r2.end
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public final com.apple.android.music.model.AirTime toDataModelAirTime() {
            r2 = this;
            com.apple.android.music.model.AirTime r0 = new com.apple.android.music.model.AirTime
            java.lang.String r1 = r2.start
            java.lang.String r2 = r2.end
            r0.<init>(r1, r2)
            return r0
    }

    public java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.start
            java.lang.String r4 = r4.end
            java.lang.String r1 = "AirTime(start="
            java.lang.String r2 = ", end="
            java.lang.String r3 = ")"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }
}
