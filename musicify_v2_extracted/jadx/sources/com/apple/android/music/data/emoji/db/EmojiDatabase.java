package com.apple.android.music.data.emoji.db;

import android.content.Context;
import androidx.room.C2985t;
import androidx.room.w;
import com.apple.android.music.data.emoji.db.dao.EmojiDao;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao;
import kotlin.Metadata;
import kotlin.jvm.internal.C5263g;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "Landroidx/room/w;", "<init>", "()V", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "emojiGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "emojiSubGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "emojiDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "emojiRecentlyUsedDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EmojiDatabase extends w {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE;
    private static final String EMOJI_DATABASE_NAME = "emoji.db";
    private static final String TAG;
    private static volatile EmojiDatabase instance;

    /* JADX INFO: compiled from: MusicApp */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "instance", "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "EMOJI_DATABASE_NAME", "get", "context", "Landroid/content/Context;", "recreateDatabase", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(C5263g c5263g) {
            this();
        }

        public final synchronized EmojiDatabase get(Context context) {
            EmojiDatabase emojiDatabase;
            try {
                l.g(context, "context");
                emojiDatabase = EmojiDatabase.instance;
                if (emojiDatabase == null) {
                    synchronized (this) {
                        Context applicationContext = context.getApplicationContext();
                        l.f(applicationContext, "getApplicationContext(...)");
                        emojiDatabase = (EmojiDatabase) C2985t.a(applicationContext, EmojiDatabase.class, EmojiDatabase.EMOJI_DATABASE_NAME).b();
                        EmojiDatabase.instance = emojiDatabase;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return emojiDatabase;
        }

        public final synchronized void recreateDatabase(Context context) {
            try {
                l.g(context, "context");
                EmojiDatabase emojiDatabase = EmojiDatabase.instance;
                if (emojiDatabase != null) {
                    emojiDatabase.close();
                }
                context.deleteDatabase(EmojiDatabase.EMOJI_DATABASE_NAME);
                EmojiDatabase.instance = null;
                EmojiDatabase.instance = get(context);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        private Companion() {
        }
    }

    static {
        Companion companion = new Companion(null);
        INSTANCE = companion;
        TAG = companion.getClass().getSimpleName();
    }

    public abstract EmojiDao emojiDao();

    public abstract EmojiGroupDao emojiGroupDao();

    public abstract EmojiRecentlyUsedDao emojiRecentlyUsedDao();

    public abstract EmojiSubGroupDao emojiSubGroupDao();
}
