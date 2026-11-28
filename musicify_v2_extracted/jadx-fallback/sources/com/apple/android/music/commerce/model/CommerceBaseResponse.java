package com.apple.android.music.commerce.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "", "<init>", "()V", "", "getUserPresentableError", "()Ljava/lang/String;", "Landroid/os/Bundle;", "getErrorAsBundle", "()Landroid/os/Bundle;", "", "hasError", "()Z", "Ljava/lang/Integer;", "responseCode", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "", "LJ7/c;", "errors", "[LJ7/c;", "getErrors", "()[LJ7/c;", "setErrors", "([LJ7/c;)V", "error", "Ljava/lang/String;", "getError", "setError", "(Ljava/lang/String;)V", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "dialog", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "getDialog", "()Lcom/apple/android/music/commerce/model/ErrorDialog;", "setDialog", "(Lcom/apple/android/music/commerce/model/ErrorDialog;)V", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class CommerceBaseResponse {
    public static final com.apple.android.music.commerce.model.CommerceBaseResponse.Companion Companion = null;
    private com.apple.android.music.commerce.model.ErrorDialog dialog;
    private java.lang.String error;
    private J7.c[] errors;
    private java.lang.Integer responseCode;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "toCommerceBaseResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.commerce.model.CommerceBaseResponse toCommerceBaseResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.commerce.model.CommerceBaseResponse> r0 = com.apple.android.music.commerce.model.CommerceBaseResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.commerce.model.CommerceBaseResponse r2 = (com.apple.android.music.commerce.model.CommerceBaseResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.commerce.model.CommerceBaseResponse$Companion r0 = new com.apple.android.music.commerce.model.CommerceBaseResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.commerce.model.CommerceBaseResponse.Companion = r0
            return
    }

    public CommerceBaseResponse() {
            r0 = this;
            r0.<init>()
            return
    }

    public final com.apple.android.music.commerce.model.ErrorDialog getDialog() {
            r0 = this;
            com.apple.android.music.commerce.model.ErrorDialog r0 = r0.dialog
            return r0
    }

    public final java.lang.String getError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final android.os.Bundle getErrorAsBundle() {
            r2 = this;
            java.lang.String r0 = r2.getUserPresentableError()
            if (r0 == 0) goto L15
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.lang.String r1 = "dialog_message"
            java.lang.String r2 = r2.getUserPresentableError()
            r0.putString(r1, r2)
            return r0
        L15:
            r2 = 0
            return r2
    }

    public final J7.c[] getErrors() {
            r0 = this;
            J7.c[] r0 = r0.errors
            return r0
    }

    public final java.lang.Integer getResponseCode() {
            r0 = this;
            java.lang.Integer r0 = r0.responseCode
            return r0
    }

    public java.lang.String getUserPresentableError() {
            r0 = this;
            java.lang.String r0 = r0.error
            return r0
    }

    public final boolean hasError() {
            r2 = this;
            java.lang.String r0 = r2.error
            r1 = 1
            if (r0 != 0) goto L15
            J7.c[] r2 = r2.errors
            r0 = 0
            if (r2 == 0) goto L14
            int r2 = r2.length
            if (r2 != 0) goto Lf
            r2 = r1
            goto L10
        Lf:
            r2 = r0
        L10:
            r2 = r2 ^ r1
            if (r2 != r1) goto L14
            goto L15
        L14:
            return r0
        L15:
            return r1
    }

    public final void setDialog(com.apple.android.music.commerce.model.ErrorDialog r1) {
            r0 = this;
            r0.dialog = r1
            return
    }

    public final void setError(java.lang.String r1) {
            r0 = this;
            r0.error = r1
            return
    }

    public final void setErrors(J7.c[] r1) {
            r0 = this;
            r0.errors = r1
            return
    }

    public final void setResponseCode(java.lang.Integer r1) {
            r0 = this;
            r0.responseCode = r1
            return
    }
}
