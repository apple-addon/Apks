package com.apple.android.music.data.emoji.remote.model;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/apple/android/music/data/emoji/remote/model/EmojiStatus;", "", "<init>", "(Ljava/lang/String;I)V", "FULLY_QUALIFIED", "MINIMALLY_QUALIFIED", "UNQUALIFIED", "NONE", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final enum EmojiStatus extends java.lang.Enum<com.apple.android.music.data.emoji.remote.model.EmojiStatus> {
    private static final /* synthetic */ p169hi.a $ENTRIES = null;
    private static final /* synthetic */ com.apple.android.music.data.emoji.remote.model.EmojiStatus[] $VALUES = null;
    public static final com.apple.android.music.data.emoji.remote.model.EmojiStatus FULLY_QUALIFIED = null;
    public static final com.apple.android.music.data.emoji.remote.model.EmojiStatus MINIMALLY_QUALIFIED = null;
    public static final com.apple.android.music.data.emoji.remote.model.EmojiStatus NONE = null;
    public static final com.apple.android.music.data.emoji.remote.model.EmojiStatus UNQUALIFIED = null;

    private static final /* synthetic */ com.apple.android.music.data.emoji.remote.model.EmojiStatus[] $values() {
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.FULLY_QUALIFIED
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r1 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.MINIMALLY_QUALIFIED
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r2 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.UNQUALIFIED
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r3 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.NONE
            com.apple.android.music.data.emoji.remote.model.EmojiStatus[] r0 = new com.apple.android.music.data.emoji.remote.model.EmojiStatus[]{r0, r1, r2, r3}
            return r0
    }

    static {
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = new com.apple.android.music.data.emoji.remote.model.EmojiStatus
            java.lang.String r1 = "FULLY_QUALIFIED"
            r2 = 0
            r0.<init>(r1, r2)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.FULLY_QUALIFIED = r0
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = new com.apple.android.music.data.emoji.remote.model.EmojiStatus
            java.lang.String r1 = "MINIMALLY_QUALIFIED"
            r2 = 1
            r0.<init>(r1, r2)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.MINIMALLY_QUALIFIED = r0
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = new com.apple.android.music.data.emoji.remote.model.EmojiStatus
            java.lang.String r1 = "UNQUALIFIED"
            r2 = 2
            r0.<init>(r1, r2)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.UNQUALIFIED = r0
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r0 = new com.apple.android.music.data.emoji.remote.model.EmojiStatus
            java.lang.String r1 = "NONE"
            r2 = 3
            r0.<init>(r1, r2)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.NONE = r0
            com.apple.android.music.data.emoji.remote.model.EmojiStatus[] r0 = $values()
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.$VALUES = r0
            hi.b r0 = com.google.android.gms.internal.measurement.C4609h0.e(r0)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus.$ENTRIES = r0
            return
    }

    private EmojiStatus(java.lang.String r1, int r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    public static p169hi.a<com.apple.android.music.data.emoji.remote.model.EmojiStatus> getEntries() {
            hi.a r0 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.$ENTRIES
            return r0
    }

    public static com.apple.android.music.data.emoji.remote.model.EmojiStatus valueOf(java.lang.String r1) {
            java.lang.Class<com.apple.android.music.data.emoji.remote.model.EmojiStatus> r0 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.class
            java.lang.Enum r1 = java.lang.Enum.valueOf(r0, r1)
            com.apple.android.music.data.emoji.remote.model.EmojiStatus r1 = (com.apple.android.music.data.emoji.remote.model.EmojiStatus) r1
            return r1
    }

    public static com.apple.android.music.data.emoji.remote.model.EmojiStatus[] values() {
            com.apple.android.music.data.emoji.remote.model.EmojiStatus[] r0 = com.apple.android.music.data.emoji.remote.model.EmojiStatus.$VALUES
            java.lang.Object r0 = r0.clone()
            com.apple.android.music.data.emoji.remote.model.EmojiStatus[] r0 = (com.apple.android.music.data.emoji.remote.model.EmojiStatus[]) r0
            return r0
    }
}
