package com.apple.android.music.storeapi.model.responses.p000private;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "", "results", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "failure", "", "<init>", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;Ljava/lang/Integer;)V", "getResults", "()Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "getFailure", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;Ljava/lang/Integer;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "equals", "", "other", "hashCode", "toString", "", "DeviceLink", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DeviceLinkResponse {
    public static final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.Companion Companion = null;
    private final java.lang.Integer failure;
    private final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink results;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "toDeviceLinkResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse toDeviceLinkResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse> r0 = com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse r2 = (com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse) r2
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/private/DeviceLinkResponse$DeviceLink;", "", "code", "", "validator", "qrCode", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getValidator", "getQrCode", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class DeviceLink {
        private final java.lang.String code;

        @com.google.gson.annotations.SerializedName("qr-code")
        private final java.lang.String qrCode;
        private final java.lang.String url;
        private final java.lang.String validator;

        public DeviceLink(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                r0.<init>()
                r0.code = r1
                r0.validator = r2
                r0.qrCode = r3
                r0.url = r4
                return
        }

        public static /* synthetic */ com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink copy$default(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink r0, java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4, int r5, java.lang.Object r6) {
                r6 = r5 & 1
                if (r6 == 0) goto L6
                java.lang.String r1 = r0.code
            L6:
                r6 = r5 & 2
                if (r6 == 0) goto Lc
                java.lang.String r2 = r0.validator
            Lc:
                r6 = r5 & 4
                if (r6 == 0) goto L12
                java.lang.String r3 = r0.qrCode
            L12:
                r5 = r5 & 8
                if (r5 == 0) goto L18
                java.lang.String r4 = r0.url
            L18:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = r0.copy(r1, r2, r3, r4)
                return r0
        }

        public final java.lang.String component1() {
                r0 = this;
                java.lang.String r0 = r0.code
                return r0
        }

        public final java.lang.String component2() {
                r0 = this;
                java.lang.String r0 = r0.validator
                return r0
        }

        public final java.lang.String component3() {
                r0 = this;
                java.lang.String r0 = r0.qrCode
                return r0
        }

        public final java.lang.String component4() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink copy(java.lang.String r1, java.lang.String r2, java.lang.String r3, java.lang.String r4) {
                r0 = this;
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink
                r0.<init>(r1, r2, r3, r4)
                return r0
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r5 = (com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink) r5
                java.lang.String r1 = r4.code
                java.lang.String r3 = r5.code
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L17
                return r2
            L17:
                java.lang.String r1 = r4.validator
                java.lang.String r3 = r5.validator
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L22
                return r2
            L22:
                java.lang.String r1 = r4.qrCode
                java.lang.String r3 = r5.qrCode
                boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
                if (r1 != 0) goto L2d
                return r2
            L2d:
                java.lang.String r4 = r4.url
                java.lang.String r5 = r5.url
                boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
                if (r4 != 0) goto L38
                return r2
            L38:
                return r0
        }

        public final java.lang.String getCode() {
                r0 = this;
                java.lang.String r0 = r0.code
                return r0
        }

        public final java.lang.String getQrCode() {
                r0 = this;
                java.lang.String r0 = r0.qrCode
                return r0
        }

        public final java.lang.String getUrl() {
                r0 = this;
                java.lang.String r0 = r0.url
                return r0
        }

        public final java.lang.String getValidator() {
                r0 = this;
                java.lang.String r0 = r0.validator
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.code
                r1 = 0
                if (r0 != 0) goto L7
                r0 = r1
                goto Lb
            L7:
                int r0 = r0.hashCode()
            Lb:
                int r0 = r0 * 31
                java.lang.String r2 = r3.validator
                if (r2 != 0) goto L13
                r2 = r1
                goto L17
            L13:
                int r2 = r2.hashCode()
            L17:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r2 = r3.qrCode
                if (r2 != 0) goto L20
                r2 = r1
                goto L24
            L20:
                int r2 = r2.hashCode()
            L24:
                int r0 = r0 + r2
                int r0 = r0 * 31
                java.lang.String r3 = r3.url
                if (r3 != 0) goto L2c
                goto L30
            L2c:
                int r1 = r3.hashCode()
            L30:
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r6 = this;
                java.lang.String r0 = r6.code
                java.lang.String r1 = r6.validator
                java.lang.String r2 = r6.qrCode
                java.lang.String r6 = r6.url
                java.lang.String r3 = "DeviceLink(code="
                java.lang.String r4 = ", validator="
                java.lang.String r5 = ", qrCode="
                java.lang.StringBuilder r0 = A6.m.b(r3, r0, r4, r1, r5)
                java.lang.String r1 = ", url="
                java.lang.String r3 = ")"
                java.lang.String r6 = I3.C1283d.e(r0, r2, r1, r6, r3)
                return r6
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse.Companion = r0
            return
    }

    public DeviceLinkResponse(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink r1, java.lang.Integer r2) {
            r0 = this;
            r0.<init>()
            r0.results = r1
            r0.failure = r2
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse copy$default(com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse r0, com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink r1, java.lang.Integer r2, int r3, java.lang.Object r4) {
            r4 = r3 & 1
            if (r4 == 0) goto L6
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r1 = r0.results
        L6:
            r3 = r3 & 2
            if (r3 == 0) goto Lc
            java.lang.Integer r2 = r0.failure
        Lc:
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse r0 = r0.copy(r1, r2)
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink component1() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = r0.results
            return r0
    }

    public final java.lang.Integer component2() {
            r0 = this;
            java.lang.Integer r0 = r0.failure
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse copy(com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink r1, java.lang.Integer r2) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse r0 = new com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse
            r0.<init>(r1, r2)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse r5 = (com.apple.android.music.storeapi.model.responses.p000private.DeviceLinkResponse) r5
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r1 = r4.results
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r3 = r5.results
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Integer r4 = r4.failure
            java.lang.Integer r5 = r5.failure
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L22
            return r2
        L22:
            return r0
    }

    public final java.lang.Integer getFailure() {
            r0 = this;
            java.lang.Integer r0 = r0.failure
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse.DeviceLink getResults() {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = r0.results
            return r0
    }

    public int hashCode() {
            r2 = this;
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = r2.results
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            int r0 = r0 * 31
            java.lang.Integer r2 = r2.failure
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
            com.apple.android.music.storeapi.model.responses.private.DeviceLinkResponse$DeviceLink r0 = r3.results
            java.lang.Integer r3 = r3.failure
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "DeviceLinkResponse(results="
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ", failure="
            r1.append(r0)
            r1.append(r3)
            java.lang.String r3 = ")"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            return r3
    }
}
