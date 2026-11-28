package com.apple.android.music.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u0000 $2\u00020\u0001:\u0002%$B\u001d\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b \u0010!R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\"\u001a\u0004\b#\u0010\u0017¨\u0006&"}, d2 = {"Lcom/apple/android/music/model/LookupUrlsResponse;", "", "", "", "Lcom/apple/android/music/model/UrlVariants;", "results", "<init>", "(Ljava/util/Map;)V", "", "seen0", "Lfk/k0;", "serializationConstructorMarker", "(ILjava/util/Map;Lfk/k0;)V", "self", "Lek/b;", "output", "Ldk/e;", "serialDesc", "", "write$Self$SV_DataModel_release", "(Lcom/apple/android/music/model/LookupUrlsResponse;Lek/b;Ldk/e;)V", "write$Self", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lcom/apple/android/music/model/LookupUrlsResponse;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getResults", "Companion", "$serializer", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@p044bk.h
public final class LookupUrlsResponse {
    private static final p044bk.c<java.lang.Object>[] $childSerializers = null;
    public static final com.apple.android.music.model.LookupUrlsResponse.Companion Companion = null;
    private final java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/model/LookupUrlsResponse$Companion;", "", "<init>", "()V", "Lbk/c;", "Lcom/apple/android/music/model/LookupUrlsResponse;", "serializer", "()Lbk/c;", "SV_DataModel_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final p044bk.c<com.apple.android.music.model.LookupUrlsResponse> serializer() {
                r0 = this;
                com.apple.android.music.model.LookupUrlsResponse$$serializer r0 = com.apple.android.music.model.LookupUrlsResponse$$serializer.INSTANCE
                return r0
        }
    }

    static {
            com.apple.android.music.model.LookupUrlsResponse$Companion r0 = new com.apple.android.music.model.LookupUrlsResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.model.LookupUrlsResponse.Companion = r0
            fk.L r0 = new fk.L
            fk.o0 r1 = fk.o0.f58340a
            com.apple.android.music.model.UrlVariants$$serializer r2 = com.apple.android.music.model.UrlVariants$$serializer.INSTANCE
            r0.<init>(r1, r2)
            r1 = 1
            bk.c[] r1 = new p044bk.c[r1]
            r2 = 0
            r1[r2] = r0
            com.apple.android.music.model.LookupUrlsResponse.$childSerializers = r1
            return
    }

    public LookupUrlsResponse() {
            r2 = this;
            r0 = 0
            r1 = 1
            r2.<init>(r0, r1, r0)
            return
    }

    public /* synthetic */ LookupUrlsResponse(int r1, java.util.Map r2, fk.k0 r3) {
            r0 = this;
            r0.<init>()
            r1 = r1 & 1
            if (r1 != 0) goto Lc
            bi.y r1 = p042bi.y.f36259a
            r0.results = r1
            return
        Lc:
            r0.results = r2
            return
    }

    public LookupUrlsResponse(java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r2) {
            r1 = this;
            java.lang.String r0 = "results"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.results = r2
            return
    }

    public /* synthetic */ LookupUrlsResponse(java.util.Map r1, int r2, kotlin.jvm.internal.C5263g r3) {
            r0 = this;
            r2 = r2 & 1
            if (r2 == 0) goto L6
            bi.y r1 = p042bi.y.f36259a
        L6:
            r0.<init>(r1)
            return
    }

    public static final /* synthetic */ p044bk.c[] access$get$childSerializers$cp() {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.LookupUrlsResponse.$childSerializers
            return r0
    }

    public static /* synthetic */ com.apple.android.music.model.LookupUrlsResponse copy$default(com.apple.android.music.model.LookupUrlsResponse r0, java.util.Map r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto L6
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r1 = r0.results
        L6:
            com.apple.android.music.model.LookupUrlsResponse r0 = r0.copy(r1)
            return r0
    }

    public static final /* synthetic */ void write$Self$SV_DataModel_release(com.apple.android.music.model.LookupUrlsResponse r3, ek.b r4, p088dk.e r5) {
            bk.c<java.lang.Object>[] r0 = com.apple.android.music.model.LookupUrlsResponse.$childSerializers
            boolean r1 = r4.u0(r5)
            if (r1 == 0) goto L9
            goto L13
        L9:
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r1 = r3.results
            bi.y r2 = p042bi.y.f36259a
            boolean r1 = kotlin.jvm.internal.l.c(r1, r2)
            if (r1 != 0) goto L1b
        L13:
            r1 = 0
            r0 = r0[r1]
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r3 = r3.results
            r4.v(r5, r1, r0, r3)
        L1b:
            return
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> component1() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r0 = r0.results
            return r0
    }

    public final com.apple.android.music.model.LookupUrlsResponse copy(java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r1) {
            r0 = this;
            java.lang.String r0 = "results"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.model.LookupUrlsResponse r0 = new com.apple.android.music.model.LookupUrlsResponse
            r0.<init>(r1)
            return r0
    }

    public boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof com.apple.android.music.model.LookupUrlsResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.model.LookupUrlsResponse r4 = (com.apple.android.music.model.LookupUrlsResponse) r4
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r3 = r3.results
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r4 = r4.results
            boolean r3 = kotlin.jvm.internal.l.c(r3, r4)
            if (r3 != 0) goto L17
            return r2
        L17:
            return r0
    }

    public final java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> getResults() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r0 = r0.results
            return r0
    }

    public int hashCode() {
            r0 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r0 = r0.results
            int r0 = r0.hashCode()
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.util.Map<java.lang.String, com.apple.android.music.model.UrlVariants> r2 = r2.results
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "LookupUrlsResponse(results="
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r2 = ")"
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            return r2
    }
}
