package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001b2\u00020\u0001:\u0001\u001bB5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÆ\u0003J<\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0001HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00032\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0005\u0010\u000bR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u001c"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "", "isAuthenticated", "", "valid", "isUnder18", "status", "<init>", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;)V", "()Z", "getValid", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getStatus", "()Ljava/lang/Object;", "component1", "component2", "component3", "component4", "copy", "(ZLjava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Object;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "equals", "other", "hashCode", "", "toString", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppleIdValidityResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("isAuthenticated")
    private final boolean isAuthenticated;

    @com.google.gson.annotations.SerializedName("isUnder18")
    private final java.lang.Boolean isUnder18;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("valid")
    private final java.lang.Boolean valid;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "toAppleIdValidityResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/AppleIdValidityResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse toAppleIdValidityResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse.Companion = r0
            return
    }

    public AppleIdValidityResponse() {
            r7 = this;
            r5 = 15
            r6 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    public AppleIdValidityResponse(boolean r1, java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Object r4) {
            r0 = this;
            r0.<init>()
            r0.isAuthenticated = r1
            r0.valid = r2
            r0.isUnder18 = r3
            r0.status = r4
            return
    }

    public /* synthetic */ AppleIdValidityResponse(boolean r2, java.lang.Boolean r3, java.lang.Boolean r4, java.lang.Object r5, int r6, kotlin.jvm.internal.C5263g r7) {
            r1 = this;
            r7 = r6 & 1
            if (r7 == 0) goto L5
            r2 = 0
        L5:
            r7 = r6 & 2
            r0 = 0
            if (r7 == 0) goto Lb
            r3 = r0
        Lb:
            r7 = r6 & 4
            if (r7 == 0) goto L10
            r4 = r0
        L10:
            r6 = r6 & 8
            if (r6 == 0) goto L15
            r5 = r0
        L15:
            r1.<init>(r2, r3, r4, r5)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse copy$default(com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r0, boolean r1, java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Object r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            boolean r1 = r0.isAuthenticated
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Lc
            java.lang.Boolean r2 = r0.valid
        Lc:
            r6 = r5 & 4
            if (r6 == 0) goto L12
            java.lang.Boolean r3 = r0.isUnder18
        L12:
            r5 = r5 & 8
            if (r5 == 0) goto L18
            java.lang.Object r4 = r0.status
        L18:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r0 = r0.copy(r1, r2, r3, r4)
            return r0
    }

    public final boolean component1() {
            r0 = this;
            boolean r0 = r0.isAuthenticated
            return r0
    }

    public final java.lang.Boolean component2() {
            r0 = this;
            java.lang.Boolean r0 = r0.valid
            return r0
    }

    public final java.lang.Boolean component3() {
            r0 = this;
            java.lang.Boolean r0 = r0.isUnder18
            return r0
    }

    public final java.lang.Object component4() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse copy(boolean r1, java.lang.Boolean r2, java.lang.Boolean r3, java.lang.Object r4) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r0 = new com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse r5 = (com.apple.android.music.storeapi.model.responses.icloud.AppleIdValidityResponse) r5
            boolean r1 = r4.isAuthenticated
            boolean r3 = r5.isAuthenticated
            if (r1 == r3) goto L13
            return r2
        L13:
            java.lang.Boolean r1 = r4.valid
            java.lang.Boolean r3 = r5.valid
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            java.lang.Boolean r1 = r4.isUnder18
            java.lang.Boolean r3 = r5.isUnder18
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.Object r4 = r4.status
            java.lang.Object r5 = r5.status
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L34
            return r2
        L34:
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final java.lang.Boolean getValid() {
            r0 = this;
            java.lang.Boolean r0 = r0.valid
            return r0
    }

    public int hashCode() {
            r3 = this;
            boolean r0 = r3.isAuthenticated
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.valid
            r2 = 0
            if (r1 != 0) goto Lf
            r1 = r2
            goto L13
        Lf:
            int r1 = r1.hashCode()
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.isUnder18
            if (r1 != 0) goto L1c
            r1 = r2
            goto L20
        L1c:
            int r1 = r1.hashCode()
        L20:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Object r3 = r3.status
            if (r3 != 0) goto L28
            goto L2c
        L28:
            int r2 = r3.hashCode()
        L2c:
            int r0 = r0 + r2
            return r0
    }

    public final boolean isAuthenticated() {
            r0 = this;
            boolean r0 = r0.isAuthenticated
            return r0
    }

    public final java.lang.Boolean isUnder18() {
            r0 = this;
            java.lang.Boolean r0 = r0.isUnder18
            return r0
    }

    public java.lang.String toString() {
            r5 = this;
            boolean r0 = r5.isAuthenticated
            java.lang.Boolean r1 = r5.valid
            java.lang.Boolean r2 = r5.isUnder18
            java.lang.Object r5 = r5.status
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "AppleIdValidityResponse(isAuthenticated="
            r3.<init>(r4)
            r3.append(r0)
            java.lang.String r0 = ", valid="
            r3.append(r0)
            r3.append(r1)
            java.lang.String r0 = ", isUnder18="
            r3.append(r0)
            r3.append(r2)
            java.lang.String r0 = ", status="
            r3.append(r0)
            r3.append(r5)
            java.lang.String r5 = ")"
            r3.append(r5)
            java.lang.String r5 = r3.toString()
            return r5
    }
}
