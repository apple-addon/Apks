package com.apple.android.music.commerce.model;

import android.os.Bundle;
import com.apple.android.music.storeapi.modelprivate.Response;
import kotlin.Metadata;
import kotlin.jvm.internal.C19976g;
import p163Hd.C1938a;
import p163Hd.C1939b;
import p199J7.C2851c;
import p883tb.C23313f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR$\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00148\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010\u001c\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0006\"\u0004\b\u001f\u0010 R$\u0010\"\u001a\u0004\u0018\u00010!8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'¨\u0006)"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "", "<init>", "()V", "", "getUserPresentableError", "()Ljava/lang/String;", "Landroid/os/Bundle;", "getErrorAsBundle", "()Landroid/os/Bundle;", "", "hasError", "()Z", "Ljava/lang/Integer;", "responseCode", "Ljava/lang/Integer;", "getResponseCode", "()Ljava/lang/Integer;", "setResponseCode", "(Ljava/lang/Integer;)V", "", "LJ7/c;", "errors", "[LJ7/c;", "getErrors", "()[LJ7/c;", "setErrors", "([LJ7/c;)V", "error", "Ljava/lang/String;", "getError", "setError", "(Ljava/lang/String;)V", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "dialog", "Lcom/apple/android/music/commerce/model/ErrorDialog;", "getDialog", "()Lcom/apple/android/music/commerce/model/ErrorDialog;", "setDialog", "(Lcom/apple/android/music/commerce/model/ErrorDialog;)V", "Companion", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public class CommerceBaseResponse {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private ErrorDialog dialog;
    private String error;
    private C2851c[] errors;
    private Integer responseCode;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(m26486d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u0006*\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/commerce/model/CommerceBaseResponse$Companion;", "", "<init>", "()V", "Ltb/f;", "Lcom/apple/android/music/storeapi/modelprivate/Response;", "Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "toCommerceBaseResponse", "(Ltb/f;)Lcom/apple/android/music/commerce/model/CommerceBaseResponse;", "StoreApi_musicRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C19976g c19976g) {
            this();
        }

        public final CommerceBaseResponse toCommerceBaseResponse(C23313f<? extends Response> c23313f) {
            return (CommerceBaseResponse) C1939b.m3236a(c23313f.f77956b, C1938a.m3232b(c23313f, "<this>"), CommerceBaseResponse.class, "fromJson(...)");
        }

        private Companion() {
        }
    }

    public final ErrorDialog getDialog() {
        return this.dialog;
    }

    public final String getError() {
        return this.error;
    }

    public final Bundle getErrorAsBundle() {
        if (getUserPresentableError() == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        bundle.putString("dialog_message", getUserPresentableError());
        return bundle;
    }

    public final C2851c[] getErrors() {
        return this.errors;
    }

    public final Integer getResponseCode() {
        return this.responseCode;
    }

    public String getUserPresentableError() {
        return this.error;
    }

    public final boolean hasError() {
        if (this.error == null) {
            C2851c[] c2851cArr = this.errors;
            if (c2851cArr != null) {
                if (!(c2851cArr.length == 0)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void setDialog(ErrorDialog errorDialog) {
        this.dialog = errorDialog;
    }

    public final void setError(String str) {
        this.error = str;
    }

    public final void setErrors(C2851c[] c2851cArr) {
        this.errors = c2851cArr;
    }

    public final void setResponseCode(Integer num) {
        this.responseCode = num;
    }
}
