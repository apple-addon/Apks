package com.apple.android.music.playback.model;

import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p195J3.C2495e;
import p195J3.C2505j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0003R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0005R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0005¨\u0006\u0013"}, m26487d2 = {"Lcom/apple/android/music/playback/model/UnhandledDialogException;", "Ljava/io/IOException;", "dialogInfo", "", "<init>", "(Ljava/lang/String;)V", "dialogTitle", "getDialogTitle", "()Ljava/lang/String;", "setDialogTitle", "dialogMessage", "getDialogMessage", "setDialogMessage", "dialogKind", "getDialogKind", "setDialogKind", "getReadableDialogText", "getFormattedDialogText", "Companion", "SV_MediaPlayback_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class UnhandledDialogException extends IOException {
    private static final String TAG = "UnhandledDialogException";
    private String dialogKind;
    private String dialogMessage;
    private String dialogTitle;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnhandledDialogException(String dialogInfo) {
        super(dialogInfo);
        C19981l.m26525g(dialogInfo, "dialogInfo");
        this.dialogTitle = "";
        this.dialogMessage = "";
        this.dialogKind = "";
        List listM2870a0 = C1708A.m2870a0(C1708A.m2866W(C1708A.m2865V(C1708A.m2865V(dialogInfo, "UnhandledDialogException: "), "{"), "}"), new String[]{"}, {"}, 6);
        if (listM2870a0.size() != 3) {
            return;
        }
        this.dialogTitle = (String) listM2870a0.get(0);
        this.dialogMessage = (String) listM2870a0.get(1);
        this.dialogKind = (String) listM2870a0.get(2);
    }

    public final String getDialogKind() {
        return this.dialogKind;
    }

    public final String getDialogMessage() {
        return this.dialogMessage;
    }

    public final String getDialogTitle() {
        return this.dialogTitle;
    }

    public final String getFormattedDialogText() {
        return C2505j.m3999e("title: {", this.dialogTitle, "}, message: {", this.dialogMessage, "}");
    }

    public final String getReadableDialogText() {
        return C2495e.m3980a(this.dialogTitle, " ", this.dialogMessage);
    }

    public final void setDialogKind(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.dialogKind = str;
    }

    public final void setDialogMessage(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.dialogMessage = str;
    }

    public final void setDialogTitle(String str) {
        C19981l.m26525g(str, "<set-?>");
        this.dialogTitle = str;
    }
}
