package com.apple.android.music.data.emoji.db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "Landroidx/room/w;", "<init>", "()V", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "emojiGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "emojiSubGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "emojiDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "emojiRecentlyUsedDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Companion", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class EmojiDatabase extends androidx.room.w {
    public static final int $stable = 0;
    public static final com.apple.android.music.data.emoji.db.EmojiDatabase.Companion Companion = null;
    private static final java.lang.String EMOJI_DATABASE_NAME = "emoji.db";
    private static final java.lang.String TAG = null;
    private static volatile com.apple.android.music.data.emoji.db.EmojiDatabase instance;

    /* JADX INFO: compiled from: MusicApp */
    @kotlin.Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\rJ\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\rR\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase$Companion;", "", "<init>", "()V", "TAG", "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "instance", "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "EMOJI_DATABASE_NAME", "get", "context", "Landroid/content/Context;", "recreateDatabase", "", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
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

        public final synchronized com.apple.android.music.data.emoji.db.EmojiDatabase get(android.content.Context r3) {
                r2 = this;
                monitor-enter(r2)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r3, r0)     // Catch: java.lang.Throwable -> L2a
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.access$getInstance$cp()     // Catch: java.lang.Throwable -> L2a
                if (r0 != 0) goto L2f
                monitor-enter(r2)     // Catch: java.lang.Throwable -> L2a
                android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L2c
                java.lang.String r0 = "getApplicationContext(...)"
                kotlin.jvm.internal.l.f(r3, r0)     // Catch: java.lang.Throwable -> L2c
                java.lang.Class<com.apple.android.music.data.emoji.db.EmojiDatabase> r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.class
                java.lang.String r1 = "emoji.db"
                androidx.room.w$a r3 = androidx.room.C2985t.a(r3, r0, r1)     // Catch: java.lang.Throwable -> L2c
                androidx.room.w r3 = r3.b()     // Catch: java.lang.Throwable -> L2c
                r0 = r3
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = (com.apple.android.music.data.emoji.db.EmojiDatabase) r0     // Catch: java.lang.Throwable -> L2c
                com.apple.android.music.data.emoji.db.EmojiDatabase.access$setInstance$cp(r0)     // Catch: java.lang.Throwable -> L2c
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                goto L2f
            L2a:
                r3 = move-exception
                goto L31
            L2c:
                r3 = move-exception
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                throw r3     // Catch: java.lang.Throwable -> L2a
            L2f:
                monitor-exit(r2)
                return r0
            L31:
                monitor-exit(r2)     // Catch: java.lang.Throwable -> L2a
                throw r3
        }

        public final synchronized void recreateDatabase(android.content.Context r2) {
                r1 = this;
                monitor-enter(r1)
                java.lang.String r0 = "context"
                kotlin.jvm.internal.l.g(r2, r0)     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.data.emoji.db.EmojiDatabase r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.access$getInstance$cp()     // Catch: java.lang.Throwable -> L10
                if (r0 == 0) goto L12
                r0.close()     // Catch: java.lang.Throwable -> L10
                goto L12
            L10:
                r2 = move-exception
                goto L24
            L12:
                java.lang.String r0 = "emoji.db"
                r2.deleteDatabase(r0)     // Catch: java.lang.Throwable -> L10
                r0 = 0
                com.apple.android.music.data.emoji.db.EmojiDatabase.access$setInstance$cp(r0)     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.data.emoji.db.EmojiDatabase r2 = r1.get(r2)     // Catch: java.lang.Throwable -> L10
                com.apple.android.music.data.emoji.db.EmojiDatabase.access$setInstance$cp(r2)     // Catch: java.lang.Throwable -> L10
                monitor-exit(r1)
                return
            L24:
                monitor-exit(r1)     // Catch: java.lang.Throwable -> L10
                throw r2
        }
    }

    static {
            com.apple.android.music.data.emoji.db.EmojiDatabase$Companion r0 = new com.apple.android.music.data.emoji.db.EmojiDatabase$Companion
            r1 = 0
            r0.<init>(r1)
            com.apple.android.music.data.emoji.db.EmojiDatabase.Companion = r0
            java.lang.Class r0 = r0.getClass()
            java.lang.String r0 = r0.getSimpleName()
            com.apple.android.music.data.emoji.db.EmojiDatabase.TAG = r0
            return
    }

    public EmojiDatabase() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ com.apple.android.music.data.emoji.db.EmojiDatabase access$getInstance$cp() {
            com.apple.android.music.data.emoji.db.EmojiDatabase r0 = com.apple.android.music.data.emoji.db.EmojiDatabase.instance
            return r0
    }

    public static final /* synthetic */ void access$setInstance$cp(com.apple.android.music.data.emoji.db.EmojiDatabase r0) {
            com.apple.android.music.data.emoji.db.EmojiDatabase.instance = r0
            return
    }

    public abstract com.apple.android.music.data.emoji.db.dao.EmojiDao emojiDao();

    public abstract com.apple.android.music.data.emoji.db.dao.EmojiGroupDao emojiGroupDao();

    public abstract com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao emojiRecentlyUsedDao();

    public abstract com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao emojiSubGroupDao();
}
