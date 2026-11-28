package com.apple.android.music.data.emoji.p584db.entities;

import kotlin.Metadata;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\t"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/entities/EmojiRecentlyUsedClass;", "", "<init>", "()V", "TABLE_NAME", "", "COLUMN_EMOJI_CODE_POINT", "COLUMN_EMOJI_FIRST_TIME_USED", "COLUMN_EMOJI_LAST_TIME_USED", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiRecentlyUsedClass {
    public static final int $stable = 0;
    public static final String COLUMN_EMOJI_CODE_POINT = "emoji_code_point";
    public static final String COLUMN_EMOJI_FIRST_TIME_USED = "first_time_used_in_millis";
    public static final String COLUMN_EMOJI_LAST_TIME_USED = "last_time_used_in_millis";
    public static final EmojiRecentlyUsedClass INSTANCE = new EmojiRecentlyUsedClass();
    public static final String TABLE_NAME = "emoji_recently_used";

    private EmojiRecentlyUsedClass() {
    }
}
