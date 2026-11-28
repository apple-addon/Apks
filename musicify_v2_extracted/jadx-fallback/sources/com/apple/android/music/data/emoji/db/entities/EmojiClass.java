package com.apple.android.music.data.emoji.db.entities;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiClass;", "", "<init>", "()V", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiClass {
    public static final int $stable = 0;
    public static final java.lang.String COLUMN_EMOJI_CODE_POINT = "code_point";
    public static final java.lang.String COLUMN_EMOJI_GROUP_ID = "emoji_group_id";
    public static final java.lang.String COLUMN_EMOJI_HAS_VARIATION = "has_variation";
    public static final java.lang.String COLUMN_EMOJI_NAME = "name";
    public static final java.lang.String COLUMN_EMOJI_STATUS = "status";
    public static final java.lang.String COLUMN_EMOJI_SUBGROUP_ID = "emoji_subgroup_id";
    public static final java.lang.String COLUMN_ID = "id";
    public static final java.lang.String COLUMN_VARIATION_OF = "variation_of_emoji_id";
    public static final com.apple.android.music.data.emoji.db.entities.EmojiClass.Companion Companion = null;
    public static final java.lang.String FTS_TABLE_NAME = "emoji_fts";
    public static final java.lang.String TABLE_NAME = "emoji";

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiClass$Companion;", "", "<init>", "()V", "TABLE_NAME", "", "FTS_TABLE_NAME", "COLUMN_ID", "COLUMN_EMOJI_CODE_POINT", "COLUMN_EMOJI_GROUP_ID", "COLUMN_EMOJI_SUBGROUP_ID", "COLUMN_EMOJI_NAME", "COLUMN_EMOJI_STATUS", "COLUMN_EMOJI_HAS_VARIATION", "COLUMN_VARIATION_OF", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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
            com.apple.android.music.data.emoji.db.entities.EmojiClass$Companion r0 = new com.apple.android.music.data.emoji.db.entities.EmojiClass$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.entities.EmojiClass.Companion = r0
            return
    }

    public EmojiClass() {
            r0 = this;
            r0.<init>()
            return
    }
}
