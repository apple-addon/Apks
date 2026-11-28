package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 '2\u00020\u0001:\u0002('B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0018\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J.\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0017J\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010#\u001a\u0004\b$\u0010\u0017R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010%\u001a\u0004\b&\u0010\u0019¨\u0006)"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "", "", "reason", "", "suggestedHandles", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/ErrorMeta;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getReason", "Ljava/util/List;", "getSuggestedHandles", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ErrorMeta {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.ErrorMeta.Companion Companion = null;
    private final java.lang.String reason;
    private final java.util.List<java.lang.String> suggestedHandles;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ErrorMeta$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/ErrorMeta;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.ErrorMeta> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.ErrorMeta$$serializer r0 = com.apple.android.music.mediaapi.models.ErrorMeta$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.ErrorMeta$Companion r0 = new com.apple.android.music.mediaapi.models.ErrorMeta$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.ErrorMeta.Companion = r0
            fk.e r0 = new fk.e
            fk.o0 r2 = fk.o0.f58340a
            r0.<init>(r2)
            r2 = 2
            bk.c[] r2 = new p044bk.c[r2]
            r3 = 0
            r2[r3] = r1
            r1 = 1
            r2[r1] = r0
            com.apple.android.music.mediaapi.models.ErrorMeta.$childSerializers = r2
            return
    }

    public ErrorMeta() {
            r2 = this;
            r0 = 0
            r1 = 3
            r2.<init>(r0, r0, r1, r0)
            return
    }

    public /* synthetic */ ErrorMeta(int r2, java.lang.String r3, java.util.List r4, fk.k0 r5) {
            r1 = this;
            r1.<init>()
            r5 = r2 & 1
            r0 = 0
            if (r5 != 0) goto Lb
            r1.reason = r0
            goto Ld
        Lb:
            r1.reason = r3
        Ld:
            r2 = r2 & 2
            if (r2 != 0) goto L14
            r1.suggestedHandles = r0
            return
        L14:
            r1.suggestedHandles = r4
            return
    }

    public ErrorMeta(java.lang.String r1, java.util.List<java.lang.String> r2) {
            r0 = this;
            r0.<init>()
            r0.reason = r1
            r0.suggestedHandles = r2
            return
    }

    public /* synthetic */ ErrorMeta(java.lang.String r2, java.util.List r3, int r4, kotlin.jvm.internal.C5263g r5) {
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

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.ErrorMeta.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.mediaapi.models.ErrorMeta copy$default(com.apple.android.music.mediaapi.models.ErrorMeta r0, java.lang.String r1, java.util.List r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.reason
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.util.List<java.lang.String> r2 = r0.suggestedHandles
        Lc:
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = r0.copy(r1, r2)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.ErrorMeta r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.ErrorMeta.$childSerializers
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L9
            goto Ld
        L9:
            java.lang.String r1 = r4.reason
            if (r1 == 0) goto L15
        Ld:
            fk.o0 r1 = fk.o0.f58340a
            java.lang.String r2 = r4.reason
            r3 = 0
            r5.Z(r6, r3, r1, r2)
        L15:
            boolean r1 = r5.u0(r6)
            if (r1 == 0) goto L1c
            goto L20
        L1c:
            java.util.List<java.lang.String> r1 = r4.suggestedHandles
            if (r1 == 0) goto L28
        L20:
            r1 = 1
            r0 = r0[r1]
            java.util.List<java.lang.String> r4 = r4.suggestedHandles
            r5.Z(r6, r1, r0, r4)
        L28:
            return
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public final java.util.List<java.lang.String> component2() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.suggestedHandles
            return r0
    }

    public final com.apple.android.music.mediaapi.models.ErrorMeta copy(java.lang.String r1, java.util.List<java.lang.String> r2) {
            r0 = this;
            com.apple.android.music.mediaapi.models.ErrorMeta r0 = new com.apple.android.music.mediaapi.models.ErrorMeta
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.mediaapi.models.ErrorMeta
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.mediaapi.models.ErrorMeta r5 = (com.apple.android.music.mediaapi.models.ErrorMeta) r5
            java.lang.String r1 = r4.reason
            java.lang.String r3 = r5.reason
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.util.List<java.lang.String> r4 = r4.suggestedHandles
            java.util.List<java.lang.String> r5 = r5.suggestedHandles
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.String getReason() {
            r0 = this;
            java.lang.String r0 = r0.reason
            return r0
    }

    public final java.util.List<java.lang.String> getSuggestedHandles() {
            r0 = this;
            java.util.List<java.lang.String> r0 = r0.suggestedHandles
            return r0
    }

    public int hashCode() {
            r2 = this;
            java.lang.String r0 = r2.reason
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.util.List<java.lang.String> r2 = r2.suggestedHandles
            if (r2 != 0) goto L12
            goto L16
        L12:
            int r1 = r2.hashCode()
        L16:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.reason
            java.util.List<java.lang.String> r3 = r3.suggestedHandles
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "ErrorMeta(reason="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", suggestedHandles="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
