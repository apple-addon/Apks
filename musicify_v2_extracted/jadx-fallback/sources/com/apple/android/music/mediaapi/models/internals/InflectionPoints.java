package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0000\n\u0002\b\u000b\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00029:B/\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tB?\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\r\u0010\u001b\u001a\u00020\u0018¢\u0006\u0004\b\u001b\u0010\u001aJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\r\u0010\u001f\u001a\u00020\u001c¢\u0006\u0004\b\u001f\u0010\u001eJ\r\u0010 \u001a\u00020\u001c¢\u0006\u0004\b \u0010\u001eJ\u0015\u0010\"\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u001c¢\u0006\u0004\b\"\u0010#J\r\u0010$\u001a\u00020\u0014¢\u0006\u0004\b$\u0010%J\u0012\u0010&\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010'J\u0018\u0010)\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b)\u0010*J:\u0010+\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010'J\u0010\u0010.\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00102\u001a\u00020\u001c2\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010'R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00104\u001a\u0004\b6\u0010'R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u00107\u001a\u0004\b8\u0010*¨\u0006;"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "Ljava/io/Serializable;", "", "start", "end", "", "Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "points", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Date;", "getStartTime", "()Ljava/util/Date;", "getEndTime", "", "isLive", "()Z", "isExpired", "isUpcoming", "invalidateExpiredPoint", "isDirty", "(Z)Z", "invalidate", "()V", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getStart", "getEnd", "Ljava/util/List;", "getPoints", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class InflectionPoints implements java.io.Serializable {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.internals.InflectionPoints.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private final java.lang.String end;
    private final java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> points;
    private final java.lang.String start;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001c\u0010\n\u001a\n \t*\u0004\u0018\u00010\b0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/InflectionPoints;", "serializer", "()Lbk/c;", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.InflectionPoints> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer r0 = com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.InflectionPoints$Companion r0 = new com.apple.android.music.mediaapi.models.internals.InflectionPoints$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.InflectionPoints.Companion = r0
            fk.e r0 = new fk.e
            com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer r2 = com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer.INSTANCE
            r0.<init>(r2)
            r2 = 3
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r3 = 1
            r2[r3] = r1
            r1 = 2
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.internals.InflectionPoints.$childSerializers = r2
            java.lang.String r0 = "InflectionPoints"
            com.apple.android.music.mediaapi.models.internals.InflectionPoints.TAG = r0
            return
    }

    public /* synthetic */ InflectionPoints(int r3, java.lang.String r4, java.lang.String r5, java.util.List r6, fk.k0 r7) {
            r2 = this;
            r7 = r3 & 4
            r0 = 0
            r1 = 4
            if (r1 != r7) goto L1e
            r2.<init>()
            r7 = r3 & 1
            if (r7 != 0) goto L10
            r2.start = r0
            goto L12
        L10:
            r2.start = r4
        L12:
            r3 = r3 & 2
            if (r3 != 0) goto L19
            r2.end = r0
            goto L1b
        L19:
            r2.end = r5
        L1b:
            r2.points = r6
            return
        L1e:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer r2 = com.apple.android.music.mediaapi.models.internals.InflectionPoints$$serializer.INSTANCE
            dk.e r2 = r2.getDescriptor()
            Ji.e.h(r3, r1, r2)
            throw r0
    }

    public InflectionPoints(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r3) {
            r0 = this;
            r0.<init>()
            r0.start = r1
            r0.end = r2
            r0.points = r3
            return
    }

    public /* synthetic */ InflectionPoints(java.lang.String r2, java.lang.String r3, java.util.List r4, int r5, kotlin.jvm.internal.C5263g r6) {
            r1 = this;
            r6 = r5 & 1
            r0 = 0
            if (r6 == 0) goto L6
            r2 = r0
        L6:
            r5 = r5 & 2
            if (r5 == 0) goto Lb
            r3 = r0
        Lb:
            r1.<init>(r2, r3, r4)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.InflectionPoints.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.InflectionPoints copy$default(com.apple.android.music.mediaapi.models.internals.InflectionPoints r0, java.lang.String r1, java.lang.String r2, java.util.List r3, int r4, java.lang.Object r5) {
            r5 = r4 & 1
            if (r5 == 0) goto L6
            java.lang.String r1 = r0.start
        L6:
            r5 = r4 & 2
            if (r5 == 0) goto Lc
            java.lang.String r2 = r0.end
        Lc:
            r4 = r4 & 4
            if (r4 == 0) goto L12
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r3 = r0.points
        L12:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r0 = r0.copy(r1, r2, r3)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.InflectionPoints r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.internals.InflectionPoints.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.start
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.start
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.lang.String r1 = r4.end
            if (r1 == 0) goto L28
        L20:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.end
            r3 = 1
            r5.Z(r6, r3, r1, r2)
        L28:
            r1 = 2
            r0 = r0[r1]
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r4 = r4.points
            r5.Z(r6, r1, r0, r4)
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

    public final java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> component3() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r0 = r0.points
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.InflectionPoints copy(java.lang.String r1, java.lang.String r2, java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r3) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r0 = new com.apple.android.music.mediaapi.models.internals.InflectionPoints
            r0.<init>(r1, r2, r3)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.internals.InflectionPoints
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.InflectionPoints r5 = (com.apple.android.music.mediaapi.models.internals.InflectionPoints) r5
            java.lang.String r1 = r4.start
            java.lang.String r3 = r5.start
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.String r1 = r4.end
            java.lang.String r3 = r5.end
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r4 = r4.points
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r5 = r5.points
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L2d
            return r2
        L2d:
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

    public final java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> getPoints() {
            r0 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r0 = r0.points
            return r0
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
            r3 = this;
            java.lang.String r0 = r3.start
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.String r2 = r3.end
            if (r2 != 0) goto L13
            r2 = r1
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r0 = r0 + r2
            int r0 = r0 * 31
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r3 = r3.points
            if (r3 != 0) goto L1f
            goto L23
        L1f:
            int r1 = r3.hashCode()
        L23:
            int r0 = r0 + r1
            return r0
    }

    public final void invalidate() {
            r2 = this;
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r2 = r2.points
            if (r2 == 0) goto L1b
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
        La:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L1b
            java.lang.Object r0 = r2.next()
            com.apple.android.music.mediaapi.models.internals.Timestamp r0 = (com.apple.android.music.mediaapi.models.internals.Timestamp) r0
            r1 = 1
            r0.setInvalidated(r1)
            goto La
        L1b:
            return
    }

    public final boolean isDirty(boolean r7) {
            r6 = this;
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            r1 = 3
            java.text.DateFormat r1 = java.text.DateFormat.getDateTimeInstance(r1, r1)
            r2 = 0
            boolean r3 = r6.isExpired()     // Catch: java.lang.Exception -> L19
            if (r3 == 0) goto L19
            java.util.Date r3 = r6.getEndTime()     // Catch: java.lang.Exception -> L19
            r1.format(r3)     // Catch: java.lang.Exception -> L19
            return r2
        L19:
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r6 = r6.points
            if (r6 == 0) goto L5c
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L23:
            boolean r3 = r6.hasNext()
            if (r3 == 0) goto L5c
            java.lang.Object r3 = r6.next()
            com.apple.android.music.mediaapi.models.internals.Timestamp r3 = (com.apple.android.music.mediaapi.models.internals.Timestamp) r3
            boolean r4 = r3.isInvalidated()     // Catch: java.lang.Exception -> L58
            if (r4 != 0) goto L23
            java.util.Date r4 = r3.toDate()     // Catch: java.lang.Exception -> L58
            boolean r4 = r0.before(r4)     // Catch: java.lang.Exception -> L58
            if (r4 != 0) goto L23
            r4 = 1
            if (r7 == 0) goto L4d
            java.util.Date r5 = r3.toDate()     // Catch: java.lang.Exception -> L58
            r1.format(r5)     // Catch: java.lang.Exception -> L58
            r3.setInvalidated(r4)     // Catch: java.lang.Exception -> L58
            goto L57
        L4d:
            r1.format(r0)     // Catch: java.lang.Exception -> L58
            java.util.Date r5 = r3.toDate()     // Catch: java.lang.Exception -> L58
            r1.format(r5)     // Catch: java.lang.Exception -> L58
        L57:
            return r4
        L58:
            r3.getTimestamp()
            goto L23
        L5c:
            return r2
    }

    public final boolean isExpired() throws java.lang.Exception {
            r1 = this;
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.util.Date r1 = r1.getEndTime()
            boolean r1 = r0.after(r1)
            return r1
    }

    public final boolean isLive() throws java.lang.Exception {
            r2 = this;
            java.util.Date r0 = r2.getStartTime()
            java.util.Date r2 = r2.getEndTime()
            java.util.Date r1 = new java.util.Date
            r1.<init>()
            boolean r0 = r1.before(r0)
            if (r0 != 0) goto L1b
            boolean r2 = r1.after(r2)
            if (r2 != 0) goto L1b
            r2 = 1
            return r2
        L1b:
            r2 = 0
            return r2
    }

    public final boolean isUpcoming() throws java.lang.Exception {
            r1 = this;
            java.util.Date r0 = new java.util.Date
            r0.<init>()
            java.util.Date r1 = r1.getStartTime()
            boolean r1 = r0.before(r1)
            return r1
    }

    public java.lang.String toString() {
            r5 = this;
            java.lang.String r0 = r5.start
            java.lang.String r1 = r5.end
            java.util.List<com.apple.android.music.mediaapi.models.internals.Timestamp> r5 = r5.points
            java.lang.String r2 = "InflectionPoints(start="
            java.lang.String r3 = ", end="
            java.lang.String r4 = ", points="
            java.lang.StringBuilder r0 = A6.m.b(r2, r0, r3, r1, r4)
            java.lang.String r1 = ")"
            java.lang.String r5 = G4.I.b(r0, r5, r1)
            return r5
    }
}
