package com.apple.android.music.storeapi.model.responses.connect;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u0000 '2\u00020\u0001:\u0001'Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0001\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0004HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0001HÆ\u0003Jg\u0010!\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0004HÖ\u0001J\t\u0010&\u001a\u00020\u0006HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f¨\u0006("}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "", "status", "errorNumber", "", "errorMessage", "", "errorMessageKey", "message", "userPresentableErrorMessage", "code", "dialog", "<init>", "(Ljava/lang/Object;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V", "getStatus", "()Ljava/lang/Object;", "getErrorNumber", "()I", "getErrorMessage", "()Ljava/lang/String;", "getErrorMessageKey", "getMessage", "getUserPresentableErrorMessage", "getCode", "getDialog", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BaseResponse {
    public static final com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion Companion = null;

    @com.google.gson.annotations.SerializedName("code")
    private final java.lang.Object code;

    @com.google.gson.annotations.SerializedName("dialog")
    private final java.lang.Object dialog;

    @com.google.gson.annotations.SerializedName("errorMessage")
    private final java.lang.String errorMessage;

    @com.google.gson.annotations.SerializedName("errorMessageKey")
    private final java.lang.String errorMessageKey;

    @com.google.gson.annotations.SerializedName("errorNumber")
    private final int errorNumber;

    @com.google.gson.annotations.SerializedName("message")
    private final java.lang.String message;

    @com.google.gson.annotations.SerializedName("status")
    private final java.lang.Object status;

    @com.google.gson.annotations.SerializedName("userPresentableErrorMessage")
    private final java.lang.String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "toBaseResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/connect/BaseResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.connect.BaseResponse toBaseResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.connect.BaseResponse> r0 = com.apple.android.music.storeapi.model.responses.connect.BaseResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.connect.BaseResponse r2 = (com.apple.android.music.storeapi.model.responses.connect.BaseResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.connect.BaseResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse.Companion = r0
            return
    }

    public BaseResponse() {
            r11 = this;
            r9 = 255(0xff, float:3.57E-43)
            r10 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r0 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return
    }

    public BaseResponse(java.lang.Object r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Object r7, java.lang.Object r8) {
            r0 = this;
            r0.<init>()
            r0.status = r1
            r0.errorNumber = r2
            r0.errorMessage = r3
            r0.errorMessageKey = r4
            r0.message = r5
            r0.userPresentableErrorMessage = r6
            r0.code = r7
            r0.dialog = r8
            return
    }

    public /* synthetic */ BaseResponse(java.lang.Object r2, int r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.Object r8, java.lang.Object r9, int r10, kotlin.jvm.internal.C5263g r11) {
            r1 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L6
            r2 = r0
        L6:
            r11 = r10 & 2
            if (r11 == 0) goto Lb
            r3 = 0
        Lb:
            r11 = r10 & 4
            if (r11 == 0) goto L10
            r4 = r0
        L10:
            r11 = r10 & 8
            if (r11 == 0) goto L15
            r5 = r0
        L15:
            r11 = r10 & 16
            if (r11 == 0) goto L1a
            r6 = r0
        L1a:
            r11 = r10 & 32
            if (r11 == 0) goto L1f
            r7 = r0
        L1f:
            r11 = r10 & 64
            if (r11 == 0) goto L24
            r8 = r0
        L24:
            r10 = r10 & 128(0x80, float:1.8E-43)
            if (r10 == 0) goto L29
            r9 = r0
        L29:
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public static /* synthetic */ com.apple.android.music.storeapi.model.responses.connect.BaseResponse copy$default(com.apple.android.music.storeapi.model.responses.connect.BaseResponse r0, java.lang.Object r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Object r7, java.lang.Object r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            java.lang.Object r1 = r0.status
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            int r2 = r0.errorNumber
        Lc:
            r10 = r9 & 4
            if (r10 == 0) goto L12
            java.lang.String r3 = r0.errorMessage
        L12:
            r10 = r9 & 8
            if (r10 == 0) goto L18
            java.lang.String r4 = r0.errorMessageKey
        L18:
            r10 = r9 & 16
            if (r10 == 0) goto L1e
            java.lang.String r5 = r0.message
        L1e:
            r10 = r9 & 32
            if (r10 == 0) goto L24
            java.lang.String r6 = r0.userPresentableErrorMessage
        L24:
            r10 = r9 & 64
            if (r10 == 0) goto L2a
            java.lang.Object r7 = r0.code
        L2a:
            r9 = r9 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L30
            java.lang.Object r8 = r0.dialog
        L30:
            r9 = r7
            r10 = r8
            r7 = r5
            r8 = r6
            r5 = r3
            r6 = r4
            r3 = r1
            r4 = r2
            r2 = r0
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r0 = r2.copy(r3, r4, r5, r6, r7, r8, r9, r10)
            return r0
    }

    public final java.lang.Object component1() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final int component2() {
            r0 = this;
            int r0 = r0.errorNumber
            return r0
    }

    public final java.lang.String component3() {
            r0 = this;
            java.lang.String r0 = r0.errorMessage
            return r0
    }

    public final java.lang.String component4() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public final java.lang.String component5() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.String component6() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public final java.lang.Object component7() {
            r0 = this;
            java.lang.Object r0 = r0.code
            return r0
    }

    public final java.lang.Object component8() {
            r0 = this;
            java.lang.Object r0 = r0.dialog
            return r0
    }

    public final com.apple.android.music.storeapi.model.responses.connect.BaseResponse copy(java.lang.Object r1, int r2, java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.Object r7, java.lang.Object r8) {
            r0 = this;
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r0 = new com.apple.android.music.storeapi.model.responses.connect.BaseResponse
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof com.apple.android.music.storeapi.model.responses.connect.BaseResponse
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            com.apple.android.music.storeapi.model.responses.connect.BaseResponse r5 = (com.apple.android.music.storeapi.model.responses.connect.BaseResponse) r5
            java.lang.Object r1 = r4.status
            java.lang.Object r3 = r5.status
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            int r1 = r4.errorNumber
            int r3 = r5.errorNumber
            if (r1 == r3) goto L1e
            return r2
        L1e:
            java.lang.String r1 = r4.errorMessage
            java.lang.String r3 = r5.errorMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L29
            return r2
        L29:
            java.lang.String r1 = r4.errorMessageKey
            java.lang.String r3 = r5.errorMessageKey
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L34
            return r2
        L34:
            java.lang.String r1 = r4.message
            java.lang.String r3 = r5.message
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L3f
            return r2
        L3f:
            java.lang.String r1 = r4.userPresentableErrorMessage
            java.lang.String r3 = r5.userPresentableErrorMessage
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L4a
            return r2
        L4a:
            java.lang.Object r1 = r4.code
            java.lang.Object r3 = r5.code
            boolean r1 = kotlin.jvm.internal.l.c(r1, r3)
            if (r1 != 0) goto L55
            return r2
        L55:
            java.lang.Object r4 = r4.dialog
            java.lang.Object r5 = r5.dialog
            boolean r4 = kotlin.jvm.internal.l.c(r4, r5)
            if (r4 != 0) goto L60
            return r2
        L60:
            return r0
    }

    public final java.lang.Object getCode() {
            r0 = this;
            java.lang.Object r0 = r0.code
            return r0
    }

    public final java.lang.Object getDialog() {
            r0 = this;
            java.lang.Object r0 = r0.dialog
            return r0
    }

    public final java.lang.String getErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.errorMessage
            return r0
    }

    public final java.lang.String getErrorMessageKey() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public final int getErrorNumber() {
            r0 = this;
            int r0 = r0.errorNumber
            return r0
    }

    public final java.lang.String getMessage() {
            r0 = this;
            java.lang.String r0 = r0.message
            return r0
    }

    public final java.lang.Object getStatus() {
            r0 = this;
            java.lang.Object r0 = r0.status
            return r0
    }

    public final java.lang.String getUserPresentableErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public int hashCode() {
            r4 = this;
            java.lang.Object r0 = r4.status
            r1 = 0
            if (r0 != 0) goto L7
            r0 = r1
            goto Lb
        L7:
            int r0 = r0.hashCode()
        Lb:
            r2 = 31
            int r0 = r0 * r2
            int r3 = r4.errorNumber
            int r0 = I.W.a(r3, r0, r2)
            java.lang.String r3 = r4.errorMessage
            if (r3 != 0) goto L1a
            r3 = r1
            goto L1e
        L1a:
            int r3 = r3.hashCode()
        L1e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.errorMessageKey
            if (r3 != 0) goto L26
            r3 = r1
            goto L2a
        L26:
            int r3 = r3.hashCode()
        L2a:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.message
            if (r3 != 0) goto L32
            r3 = r1
            goto L36
        L32:
            int r3 = r3.hashCode()
        L36:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.String r3 = r4.userPresentableErrorMessage
            if (r3 != 0) goto L3e
            r3 = r1
            goto L42
        L3e:
            int r3 = r3.hashCode()
        L42:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.Object r3 = r4.code
            if (r3 != 0) goto L4a
            r3 = r1
            goto L4e
        L4a:
            int r3 = r3.hashCode()
        L4e:
            int r0 = r0 + r3
            int r0 = r0 * r2
            java.lang.Object r4 = r4.dialog
            if (r4 != 0) goto L55
            goto L59
        L55:
            int r1 = r4.hashCode()
        L59:
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r9 = this;
            java.lang.Object r0 = r9.status
            int r1 = r9.errorNumber
            java.lang.String r2 = r9.errorMessage
            java.lang.String r3 = r9.errorMessageKey
            java.lang.String r4 = r9.message
            java.lang.String r5 = r9.userPresentableErrorMessage
            java.lang.Object r6 = r9.code
            java.lang.Object r9 = r9.dialog
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "BaseResponse(status="
            r7.<init>(r8)
            r7.append(r0)
            java.lang.String r0 = ", errorNumber="
            r7.append(r0)
            r7.append(r1)
            java.lang.String r0 = ", errorMessage="
            r7.append(r0)
            java.lang.String r0 = ", errorMessageKey="
            java.lang.String r1 = ", message="
            G4.A.c(r7, r2, r0, r3, r1)
            java.lang.String r0 = ", userPresentableErrorMessage="
            java.lang.String r1 = ", code="
            G4.A.c(r7, r4, r0, r5, r1)
            r7.append(r6)
            java.lang.String r0 = ", dialog="
            r7.append(r0)
            r7.append(r9)
            java.lang.String r9 = ")"
            r7.append(r9)
            java.lang.String r9 = r7.toString()
            return r9
    }
}
