package com.apple.android.music.mediaapi.repository.cmd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmdStatus;", "", "<init>", "()V", "Companion", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MediaApiCmdStatus {
    public static final int CMD_COMPLETED = 0;
    public static final int CMD_COMPLETED_WITH_ERRORS = -1;
    public static final com.apple.android.music.mediaapi.repository.cmd.MediaApiCmdStatus.Companion Companion = null;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmdStatus$Companion;", "", "<init>", "()V", "CMD_COMPLETED_WITH_ERRORS", "", "CMD_COMPLETED", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.mediaapi.repository.cmd.MediaApiCmdStatus$Companion r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiCmdStatus$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.mediaapi.repository.cmd.MediaApiCmdStatus.Companion = r0
            return
    }

    public MediaApiCmdStatus() {
            r0 = this;
            r0.<init>()
            return
    }
}
