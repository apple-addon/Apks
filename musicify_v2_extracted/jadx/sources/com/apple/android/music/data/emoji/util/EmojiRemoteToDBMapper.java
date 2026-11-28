package com.apple.android.music.data.emoji.util;

import com.apple.android.music.data.emoji.db.entities.EmojiGroup;
import com.apple.android.music.data.emoji.remote.model.EmojiWebResult;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\b¨\u0006\t"}, d2 = {"Lcom/apple/android/music/data/emoji/util/EmojiRemoteToDBMapper;", "", "<init>", "()V", "mapWebResultToDB", "", "Lcom/apple/android/music/data/emoji/db/entities/EmojiGroup;", "emojiWebResult", "Lcom/apple/android/music/data/emoji/remote/model/EmojiWebResult;", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiRemoteToDBMapper {
    public static final int $stable = 0;
    public static final EmojiRemoteToDBMapper INSTANCE = new EmojiRemoteToDBMapper();

    private EmojiRemoteToDBMapper() {
    }

    public final List<EmojiGroup> mapWebResultToDB(EmojiWebResult emojiWebResult) {
        l.g(emojiWebResult, "emojiWebResult");
        return new ArrayList();
    }
}
