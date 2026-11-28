package com.apple.android.music.mediaapi.models.internals;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0087\b\u0018\u0000 )2\u00020\u0001:\u0002*)B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005B-\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0004\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u001c\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001aJ\u0010\u0010\u001e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u001aR\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010%\u001a\u0004\b\t\u0010&\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "", "", "timestamp", "<init>", "(Ljava/lang/String;)V", "", "seen0", "", "isInvalidated", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;ZLfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/internals/Timestamp;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Date;", "toDate", "()Ljava/util/Date;", "component1", "()Ljava/lang/String;", "copy", "(Ljava/lang/String;)Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTimestamp", "Z", "()Z", "setInvalidated", "(Z)V", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class Timestamp {
    public static final com.apple.android.music.mediaapi.models.internals.Timestamp.Companion Companion = null;
    private boolean isInvalidated;
    private final java.lang.String timestamp;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/internals/Timestamp$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/internals/Timestamp;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.internals.Timestamp> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer r0 = com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.internals.Timestamp$Companion r0 = new com.apple.android.music.mediaapi.models.internals.Timestamp$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.internals.Timestamp.Companion = r0
            return
    }

    public /* synthetic */ Timestamp(int r2, java.lang.String r3, boolean r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 1
            r0 = 1
            if (r0 != r5) goto L15
            r1.<init>()
            r1.timestamp = r3
            r2 = r2 & 2
            if (r2 != 0) goto L12
            r2 = 0
            r1.isInvalidated = r2
            return
        L12:
            r1.isInvalidated = r4
            return
        L15:
            com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer r1 = com.apple.android.music.mediaapi.models.internals.Timestamp$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public Timestamp(java.lang.String r1) {
            r0 = this;
            r0.<init>()
            r0.timestamp = r1
            return
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.internals.Timestamp copy$default(com.apple.android.music.mediaapi.models.internals.Timestamp r0, java.lang.String r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.lang.String r1 = r0.timestamp
        L6:
            com.apple.android.music.mediaapi.models.internals.Timestamp r0 = r0.copy(r1)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.internals.Timestamp r3, ek.b r4, p088dk.e r5) {
            fk.o0 r0 = fk.o0.f58340a
            java.lang.String r1 = r3.timestamp
            r2 = 0
            r4.Z(r5, r2, r0, r1)
            boolean r0 = r4.u0(r5)
            if (r0 == 0) goto Lf
            goto L13
        Lf:
            boolean r0 = r3.isInvalidated
            if (r0 == 0) goto L19
        L13:
            boolean r3 = r3.isInvalidated
            r0 = 1
            r4.y(r5, r0, r3)
        L19:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.timestamp
            return r0
    }

    public final com.apple.android.music.mediaapi.models.internals.Timestamp copy(java.lang.String r1) {
            r0 = this;
            com.apple.android.music.mediaapi.models.internals.Timestamp r0 = new com.apple.android.music.mediaapi.models.internals.Timestamp
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.mediaapi.models.internals.Timestamp
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.internals.Timestamp r4 = (com.apple.android.music.mediaapi.models.internals.Timestamp) r4
            java.lang.String r3 = r3.timestamp
            java.lang.String r4 = r4.timestamp
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.lang.String getTimestamp() {
            r0 = this;
            java.lang.String r0 = r0.timestamp
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.lang.String r0 = r0.timestamp
            if (r0 != 0) goto L6
            r0 = 0
            return r0
        L6:
            int r0 = r0.hashCode()
            return r0
    }

    public final boolean isInvalidated() {
            r0 = this;
            boolean r0 = r0.isInvalidated
            return r0
    }

    public final void setInvalidated(boolean r1) {
            r0 = this;
            r0.isInvalidated = r1
            return
    }

    public final java.util.Date toDate() throws java.lang.Exception {
            r3 = this;
            java.lang.String r0 = r3.timestamp     // Catch: java.lang.Exception -> L7
            java.util.Date r3 = p515z9.a.a(r0)     // Catch: java.lang.Exception -> L7
            return r3
        L7:
            r0 = move-exception
            java.lang.Exception r1 = new java.lang.Exception
            java.lang.String r3 = r3.timestamp
            java.lang.String r2 = "the timestamp string is NOT a valid ISO date string: "
            java.lang.String r3 = A.b.e(r2, r3)
            r1.<init>(r3, r0)
            throw r1
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.String r2 = r2.timestamp
            java.lang.String r0 = "Timestamp(timestamp="
            java.lang.String r1 = ")"
            java.lang.String r2 = F9.j.c(r0, r2, r1)
            return r2
    }
}
