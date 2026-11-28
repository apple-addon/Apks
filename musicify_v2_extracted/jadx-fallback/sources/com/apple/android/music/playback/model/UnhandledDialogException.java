package com.apple.android.music.playback.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0010\u001a\u00020\u0003J\u0006\u0010\u0011\u001a\u00020\u0003R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0005R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\u0005R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\u0005¨\u0006\u0013"}, d2 = {"Lcom/apple/android/music/playback/model/UnhandledDialogException;", "Ljava/io/IOException;", "dialogInfo", "", "<init>", "(Ljava/lang/String;)V", "dialogTitle", "getDialogTitle", "()Ljava/lang/String;", "setDialogTitle", "dialogMessage", "getDialogMessage", "setDialogMessage", "dialogKind", "getDialogKind", "setDialogKind", "getReadableDialogText", "getFormattedDialogText", "Companion", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UnhandledDialogException extends java.io.IOException {
    public static final com.apple.android.music.playback.model.UnhandledDialogException.Companion Companion = null;
    private static final java.lang.String TAG = null;
    private java.lang.String dialogKind;
    private java.lang.String dialogMessage;
    private java.lang.String dialogTitle;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/apple/android/music/playback/model/UnhandledDialogException$Companion;", "", "<init>", "()V", "TAG", "", "SV_MediaPlayback_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
    }

    static {
            com.apple.android.music.playback.model.UnhandledDialogException$Companion r0 = new com.apple.android.music.playback.model.UnhandledDialogException$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.playback.model.UnhandledDialogException.Companion = r0
            java.lang.String r0 = "UnhandledDialogException"
            com.apple.android.music.playback.model.UnhandledDialogException.TAG = r0
            return
    }

    public UnhandledDialogException(java.lang.String r3) {
            r2 = this;
            java.lang.String r0 = "dialogInfo"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>(r3)
            java.lang.String r0 = ""
            r2.dialogTitle = r0
            r2.dialogMessage = r0
            r2.dialogKind = r0
            java.lang.String r0 = "UnhandledDialogException: "
            java.lang.String r3 = Gj.A.V(r3, r0)
            java.lang.String r0 = "{"
            java.lang.String r3 = Gj.A.V(r3, r0)
            java.lang.String r0 = "}"
            java.lang.String r3 = Gj.A.W(r3, r0)
            java.lang.String r0 = "}, {"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1 = 6
            java.util.List r3 = Gj.A.a0(r3, r0, r1)
            int r0 = r3.size()
            r1 = 3
            if (r0 == r1) goto L35
            return
        L35:
            r0 = 0
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.dialogTitle = r0
            r0 = 1
            java.lang.Object r0 = r3.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            r2.dialogMessage = r0
            r0 = 2
            java.lang.Object r3 = r3.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            r2.dialogKind = r3
            return
    }

    public final java.lang.String getDialogKind() {
            r0 = this;
            java.lang.String r0 = r0.dialogKind
            return r0
    }

    public final java.lang.String getDialogMessage() {
            r0 = this;
            java.lang.String r0 = r0.dialogMessage
            return r0
    }

    public final java.lang.String getDialogTitle() {
            r0 = this;
            java.lang.String r0 = r0.dialogTitle
            return r0
    }

    public final java.lang.String getFormattedDialogText() {
            r4 = this;
            java.lang.String r0 = r4.dialogTitle
            java.lang.String r4 = r4.dialogMessage
            java.lang.String r1 = "title: {"
            java.lang.String r2 = "}, message: {"
            java.lang.String r3 = "}"
            java.lang.String r4 = J3.C1344j.e(r1, r0, r2, r4, r3)
            return r4
    }

    public final java.lang.String getReadableDialogText() {
            r2 = this;
            java.lang.String r0 = r2.dialogTitle
            java.lang.String r2 = r2.dialogMessage
            java.lang.String r1 = " "
            java.lang.String r2 = J3.C1334e.a(r0, r1, r2)
            return r2
    }

    public final void setDialogKind(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dialogKind = r2
            return
    }

    public final void setDialogMessage(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dialogMessage = r2
            return
    }

    public final void setDialogTitle(java.lang.String r2) {
            r1 = this;
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.dialogTitle = r2
            return
    }
}
