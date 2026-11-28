package com.apple.android.music.mediaapi.models;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 %2\u00020\u0001:\u0002&%B5\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tBM\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u0002\u0018\u00010\f\u0012\u001a\u0010\u000f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\b\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aR,\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\r\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001eR2\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\f0\u000e8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010!\u0012\u0004\b$\u0010 \u001a\u0004\b\"\u0010#¨\u0006'"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;", "", "", "kind", "reason", "comments", "songId", "artistId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "", "concern", "", "contents", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Ljava/util/List;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_MediaApi_release", "(Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;Lek/b;Ldk/e;)V", "write$Self", "Ljava/util/Map;", "getConcern", "()Ljava/util/Map;", "getConcern$annotations", "()V", "Ljava/util/List;", "getContents", "()Ljava/util/List;", "getContents$annotations", "Companion", "$serializer", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class ReportAConcernRequestBody {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.Companion Companion = null;
    private final java.util.Map<java.lang.String, java.lang.String> concern;
    private final java.util.List<java.util.Map<java.lang.String, java.lang.String>> contents;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/mediaapi/models/ReportAConcernRequestBody;", "serializer", "()Lbk/c;", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.mediaapi.models.ReportAConcernRequestBody> serializer() {
                r0 = this;
                com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$$serializer r0 = com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$Companion r0 = new com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r1 = fk.o0.f58340a
            r0.<init>(r1, r1)
            fk.e r2 = new fk.e
            fk.L r3 = new fk.L
            r3.<init>(r1, r1)
            r2.<init>(r3)
            r1 = 2
            bk.c[] r1 = new p044bk.c[r1]
            r3 = 0
            r1[r3] = r0
            r0 = 1
            r1[r0] = r2
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.$childSerializers = r1
            return
    }

    public /* synthetic */ ReportAConcernRequestBody(int r2, java.util.Map r3, java.util.List r4, fk.k0 r5) {
            r1 = this;
            r5 = r2 & 3
            r0 = 3
            if (r0 != r5) goto Ld
            r1.<init>()
            r1.concern = r3
            r1.contents = r4
            return
        Ld:
            com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$$serializer r1 = com.apple.android.music.mediaapi.models.ReportAConcernRequestBody$$serializer.INSTANCE
            dk.e r1 = r1.getDescriptor()
            Ji.e.h(r2, r0, r1)
            r1 = 0
            throw r1
    }

    public ReportAConcernRequestBody(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            r4 = this;
            java.lang.String r0 = "kind"
            kotlin.jvm.internal.l.g(r5, r0)
            java.lang.String r1 = "reason"
            kotlin.jvm.internal.l.g(r6, r1)
            java.lang.String r2 = "comments"
            kotlin.jvm.internal.l.g(r7, r2)
            r4.<init>()
            kotlin.Pair r3 = new kotlin.Pair
            r3.<init>(r0, r5)
            kotlin.Pair r5 = new kotlin.Pair
            r5.<init>(r1, r6)
            kotlin.Pair r6 = new kotlin.Pair
            r6.<init>(r2, r7)
            kotlin.Pair[] r5 = new kotlin.Pair[]{r3, r5, r6}
            java.util.Map r5 = p042bi.H.s(r5)
            r4.concern = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.lang.String r6 = "type"
            java.lang.String r7 = "id"
            if (r8 == 0) goto L4d
            kotlin.Pair r0 = new kotlin.Pair
            r0.<init>(r7, r8)
            kotlin.Pair r8 = new kotlin.Pair
            java.lang.String r1 = "songs"
            r8.<init>(r6, r1)
            kotlin.Pair[] r8 = new kotlin.Pair[]{r0, r8}
            java.util.Map r8 = p042bi.H.s(r8)
            r5.add(r8)
        L4d:
            if (r9 == 0) goto L66
            kotlin.Pair r8 = new kotlin.Pair
            r8.<init>(r7, r9)
            kotlin.Pair r7 = new kotlin.Pair
            java.lang.String r9 = "credit-artists"
            r7.<init>(r6, r9)
            kotlin.Pair[] r6 = new kotlin.Pair[]{r8, r7}
            java.util.Map r6 = p042bi.H.s(r6)
            r5.add(r6)
        L66:
            r4.contents = r5
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.$childSerializers
            return r0
    }

    public static /* synthetic */ void getConcern$annotations() {
            return
    }

    public static /* synthetic */ void getContents$annotations() {
            return
    }

    public static final /* synthetic */ void write$Self$SV_MediaApi_release(com.apple.android.music.mediaapi.models.ReportAConcernRequestBody r4, ek.b r5, p088dk.e r6) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.mediaapi.models.ReportAConcernRequestBody.$childSerializers
            r1 = 0
            r2 = r0[r1]
            java.util.Map<java.lang.String, java.lang.String> r3 = r4.concern
            r5.v(r6, r1, r2, r3)
            r1 = 1
            r0 = r0[r1]
            java.util.List<java.util.Map<java.lang.String, java.lang.String>> r4 = r4.contents
            r5.v(r6, r1, r0, r4)
            return
    }

    public final java.util.Map<java.lang.String, java.lang.String> getConcern() {
            r0 = this;
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.concern
            return r0
    }

    public final java.util.List<java.util.Map<java.lang.String, java.lang.String>> getContents() {
            r0 = this;
            java.util.List<java.util.Map<java.lang.String, java.lang.String>> r0 = r0.contents
            return r0
    }
}
