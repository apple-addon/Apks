package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "userPresentableErrorMessage", "", "getUserPresentableErrorMessage", "()Ljava/lang/String;", "setUserPresentableErrorMessage", "(Ljava/lang/String;)V", "errorMessageKey", "getErrorMessageKey", "setErrorMessageKey", "status", "", "getStatus", "()I", "setStatus", "(I)V", "getUserPresentableError", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpdateUnidaysStatusResponse extends com.apple.android.music.commerce.model.CommerceBaseResponse {
    public static final com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse.Companion Companion = null;
    private java.lang.String errorMessageKey;
    private int status;
    private java.lang.String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "toUpdateUnidaysStatusResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse toUpdateUnidaysStatusResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse> r0 = com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse r2 = (com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse$Companion r0 = new com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.UpdateUnidaysStatusResponse.Companion = r0
            return
    }

    public UpdateUnidaysStatusResponse() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.status = r0
            return
    }

    public final java.lang.String getErrorMessageKey() {
            r0 = this;
            java.lang.String r0 = r0.errorMessageKey
            return r0
    }

    public final int getStatus() {
            r0 = this;
            int r0 = r0.status
            return r0
    }

    @Override // com.apple.android.music.commerce.model.CommerceBaseResponse
    public java.lang.String getUserPresentableError() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public final java.lang.String getUserPresentableErrorMessage() {
            r0 = this;
            java.lang.String r0 = r0.userPresentableErrorMessage
            return r0
    }

    public final void setErrorMessageKey(java.lang.String r1) {
            r0 = this;
            r0.errorMessageKey = r1
            return
    }

    public final void setStatus(int r1) {
            r0 = this;
            r0.status = r1
            return
    }

    public final void setUserPresentableErrorMessage(java.lang.String r1) {
            r0 = this;
            r0.userPresentableErrorMessage = r1
            return
    }
}
