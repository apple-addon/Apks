package com.apple.android.music.storeapi.model.responses;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ$\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "", "token", "", "expiryInSeconds", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getToken", "()Ljava/lang/String;", "getExpiryInSeconds", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "equals", "", "other", "hashCode", "", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CastAuthV2 {
    public static final com.apple.android.music.storeapi.model.responses.CastAuthV2.Companion Companion = null;
    private final java.lang.Long expiryInSeconds;
    private final java.lang.String token;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/CastAuthV2$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "toCastAuthV2", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/CastAuthV2;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.CastAuthV2 toCastAuthV2(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.CastAuthV2> r0 = com.apple.android.music.storeapi.model.responses.CastAuthV2.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.CastAuthV2 r2 = (com.apple.android.music.storeapi.model.responses.CastAuthV2) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.CastAuthV2$Companion r0 = new com.apple.android.music.storeapi.model.responses.CastAuthV2$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.CastAuthV2.Companion = r0
            return
    }

    public CastAuthV2(java.lang.String r2, java.lang.Long r3) {
            r1 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.token = r2
            r1.expiryInSeconds = r3
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.CastAuthV2 copy$default(com.apple.android.music.storeapi.model.responses.CastAuthV2 r0, java.lang.String r1, java.lang.Long r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            java.lang.String r1 = r0.token
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Long r2 = r0.expiryInSeconds
        Lc:
            com.apple.android.music.storeapi.model.responses.CastAuthV2 r0 = r0.copy(r1, r2)
            return r0
    }

    public final java.lang.String component1() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public final java.lang.Long component2() {
            r0 = this;
            java.lang.Long r0 = r0.expiryInSeconds
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.CastAuthV2 copy(java.lang.String r1, java.lang.Long r2) {
            r0 = this;
            java.lang.String r0 = "token"
            kotlin.jvm.internal.l.g(r1, r0)
            com.apple.android.music.storeapi.model.responses.CastAuthV2 r0 = new com.apple.android.music.storeapi.model.responses.CastAuthV2
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.CastAuthV2
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.CastAuthV2 r5 = (com.apple.android.music.storeapi.model.responses.CastAuthV2) r5
            java.lang.String r1 = r4.token
            java.lang.String r3 = r5.token
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Long r4 = r4.expiryInSeconds
            java.lang.Long r5 = r5.expiryInSeconds
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.Long getExpiryInSeconds() {
            r0 = this;
            java.lang.Long r0 = r0.expiryInSeconds
            return r0
    }

    public final java.lang.String getToken() {
            r0 = this;
            java.lang.String r0 = r0.token
            return r0
    }

    public int hashCode() {
            r1 = this;
            java.lang.String r0 = r1.token
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.Long r1 = r1.expiryInSeconds
            if (r1 != 0) goto Le
            r1 = 0
            goto L12
        Le:
            int r1 = r1.hashCode()
        L12:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r3 = this;
            java.lang.String r0 = r3.token
            java.lang.Long r3 = r3.expiryInSeconds
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CastAuthV2(token="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", expiryInSeconds="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
