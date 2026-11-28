package com.apple.android.music.mediaapi.repository.cmd;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001:\u0001\bB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd;", "", "cmdType", "Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "<init>", "(Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;)V", "getCmdType", "()Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "CmdType", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class MediaApiCmd {
    private final com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType cmdType;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/apple/android/music/mediaapi/repository/cmd/MediaApiCmd$CmdType;", "", "type", "", "<init>", "(Ljava/lang/String;II)V", "QUERY", "SV_MediaApi_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final enum CmdType extends java.lang.Enum<com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType> {
        private static final /* synthetic */ p169hi.a $ENTRIES = null;
        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType[] $VALUES = null;
        public static final com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType QUERY = null;

        private static final /* synthetic */ com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType[] $values() {
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType r0 = com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.QUERY
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType[] r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType[]{r0}
                return r0
        }

        static {
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType r0 = new com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType
                r1 = 1
                java.lang.String r2 = "QUERY"
                r3 = 0
                r0.<init>(r2, r3, r1)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.QUERY = r0
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType[] r0 = $values()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.$VALUES = r0
                hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.$ENTRIES = r0
                return
        }

        private CmdType(java.lang.String r1, int r2, int r3) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public static p169hi.a<com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType> getEntries() {
                hi.a r0 = com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.$ENTRIES
                return r0
        }

        public static com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType valueOf(java.lang.String r1) {
                java.lang.Class<com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType> r0 = com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.class
                java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType r1 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType) r1
                return r1
        }

        public static com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType[] values() {
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType[] r0 = com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType.$VALUES
                java.lang.Object r0 = r0.clone()
                com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType[] r0 = (com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType[]) r0
                return r0
        }
    }

    public MediaApiCmd(com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType r2) {
            r1 = this;
            java.lang.String r0 = "cmdType"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.cmdType = r2
            return
    }

    public final com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd.CmdType getCmdType() {
            r0 = this;
            com.apple.android.music.mediaapi.repository.cmd.MediaApiCmd$CmdType r0 = r0.cmdType
            return r0
    }
}
