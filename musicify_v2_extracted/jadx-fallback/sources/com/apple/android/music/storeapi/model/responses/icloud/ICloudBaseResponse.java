package com.apple.android.music.storeapi.model.responses.icloud;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "", "<init>", "()V", "status", "", "getStatus", "()I", "setStatus", "(I)V", "errorNumber", "getErrorNumber", "setErrorNumber", "statusMessage", "", "getStatusMessage", "()Ljava/lang/String;", "setStatusMessage", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "isSuccess", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ICloudBaseResponse {
    public static final com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion Companion = null;
    private int errorNumber;

    @com.google.gson.annotations.SerializedName("status")
    private int status;

    @com.google.gson.annotations.SerializedName("status-message")
    private java.lang.String statusMessage;

    @com.google.gson.annotations.SerializedName("title")
    private java.lang.String title;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "toICloudBaseResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse toICloudBaseResponse(p400tb.f<? extends com.apple.android.music.storeapi.modelprivate.Response> r3) {
                r2 = this;
                java.lang.String r2 = "<this>"
                com.google.gson.Gson r2 = Hd.a.b(r3, r2)
                B extends com.apple.android.music.storeapi.modelprivate.Response r3 = r3.f76211b
                java.lang.Class<com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse> r0 = com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.class
                java.lang.String r1 = "fromJson(...)"
                java.lang.Object r2 = Hd.b.a(r3, r2, r0, r1)
                com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse r2 = (com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse) r2
                return r2
        }
    }

    static {
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion r0 = new com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.storeapi.model.responses.icloud.ICloudBaseResponse.Companion = r0
            return
    }

    public ICloudBaseResponse() {
            r1 = this;
            r1.<init>()
            r0 = -1
            r1.status = r0
            return
    }

    public final int getErrorNumber() {
            r0 = this;
            int r0 = r0.errorNumber
            return r0
    }

    public final int getStatus() {
            r0 = this;
            int r0 = r0.status
            return r0
    }

    public final java.lang.String getStatusMessage() {
            r0 = this;
            java.lang.String r0 = r0.statusMessage
            return r0
    }

    public final java.lang.String getTitle() {
            r0 = this;
            java.lang.String r0 = r0.title
            return r0
    }

    public final boolean isSuccess() {
            r0 = this;
            int r0 = r0.status
            if (r0 != 0) goto L6
            r0 = 1
            return r0
        L6:
            r0 = 0
            return r0
    }

    public final void setErrorNumber(int r1) {
            r0 = this;
            r0.errorNumber = r1
            return
    }

    public final void setStatus(int r1) {
            r0 = this;
            r0.status = r1
            return
    }

    public final void setStatusMessage(java.lang.String r1) {
            r0 = this;
            r0.statusMessage = r1
            return
    }

    public final void setTitle(java.lang.String r1) {
            r0 = this;
            r0.title = r1
            return
    }
}
