package com.apple.android.music.commerce.model;

import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\u0007\"\u0004\b\f\u0010\tR\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "<init>", "()V", "userPresentableErrorMessage", "", "getUserPresentableErrorMessage", "()Ljava/lang/String;", "setUserPresentableErrorMessage", "(Ljava/lang/String;)V", "errorMessageKey", "getErrorMessageKey", "setErrorMessageKey", EmojiClass.COLUMN_EMOJI_STATUS, "", "getStatus", "()I", "setStatus", "(I)V", "getUserPresentableError", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UpdateUnidaysStatusResponse extends CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String errorMessageKey;
    private int status = -1;
    private String userPresentableErrorMessage;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "toUpdateUnidaysStatusResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/UpdateUnidaysStatusResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final UpdateUnidaysStatusResponse toUpdateUnidaysStatusResponse(C23313f<? extends Response> c23313f) {
            return (UpdateUnidaysStatusResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), UpdateUnidaysStatusResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final String getErrorMessageKey() {
        return this.errorMessageKey;
    }

    public final int getStatus() {
        return this.status;
    }

    @Override // com.apple.android.music.commerce.model.CommerceBaseResponse
    /* JADX INFO: renamed from: getUserPresentableError, reason: from getter */
    public String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public final String getUserPresentableErrorMessage() {
        return this.userPresentableErrorMessage;
    }

    public final void setErrorMessageKey(String str) {
        this.errorMessageKey = str;
    }

    public final void setStatus(int i10) {
        this.status = i10;
    }

    public final void setUserPresentableErrorMessage(String str) {
        this.userPresentableErrorMessage = str;
    }
}
