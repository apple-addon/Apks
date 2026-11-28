package com.apple.android.music.storeapi.model.responses.icloud;

import Hd.a;
import Hd.b;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0016\u001a\u00020\u0017R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\n\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0013\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012¨\u0006\u0019"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "", "<init>", "()V", EmojiClass.COLUMN_EMOJI_STATUS, "", "getStatus", "()I", "setStatus", "(I)V", "errorNumber", "getErrorNumber", "setErrorNumber", "statusMessage", "", "getStatusMessage", "()Ljava/lang/String;", "setStatusMessage", "(Ljava/lang/String;)V", "title", "getTitle", "setTitle", "isSuccess", "", "Companion", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class ICloudBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private int errorNumber;

    @SerializedName(EmojiClass.COLUMN_EMOJI_STATUS)
    private int status = -1;

    @SerializedName("status-message")
    private String statusMessage;

    @SerializedName("title")
    private String title;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "toICloudBaseResponse", "(Ltb/f;)Lcom/apple/android/music/storeapi/model/responses/icloud/ICloudBaseResponse;", "StoreApi_musicRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final ICloudBaseResponse toICloudBaseResponse(f<? extends Response> fVar) {
            return (ICloudBaseResponse) b.a(fVar.f76211b, a.b(fVar, "<this>"), ICloudBaseResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final int getErrorNumber() {
        return this.errorNumber;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getStatusMessage() {
        return this.statusMessage;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isSuccess() {
        return this.status == 0;
    }

    public final void setErrorNumber(int i10) {
        this.errorNumber = i10;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public final void setStatusMessage(String str) {
        this.statusMessage = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
