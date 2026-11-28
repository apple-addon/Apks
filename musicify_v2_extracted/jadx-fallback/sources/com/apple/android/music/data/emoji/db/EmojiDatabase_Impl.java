package com.apple.android.music.data.emoji.db;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@kotlin.Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;", "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "<init>", "()V", "Landroidx/room/x;", "createOpenDelegate", "()Landroidx/room/x;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "", "clearAllTables", "", "Lvi/d;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lh5/a;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "emojiGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "emojiSubGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "emojiDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "emojiRecentlyUsedDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Lai/k;", "_emojiGroupDao", "Lai/k;", "_emojiSubGroupDao", "_emojiDao", "_emojiRecentlyUsedDao", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiDatabase_Impl extends com.apple.android.music.data.emoji.db.EmojiDatabase {
    public static final int $stable = 8;
    private final p020ai.k<com.apple.android.music.data.emoji.db.dao.EmojiDao> _emojiDao;
    private final p020ai.k<com.apple.android.music.data.emoji.db.dao.EmojiGroupDao> _emojiGroupDao;
    private final p020ai.k<com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao> _emojiRecentlyUsedDao;
    private final p020ai.k<com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao> _emojiSubGroupDao;

    public EmojiDatabase_Impl() {
            r2 = this;
            r2.<init>()
            Ba.i r0 = new Ba.i
            r1 = 4
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2._emojiGroupDao = r0
            O4.u r0 = new O4.u
            r1 = 3
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2._emojiSubGroupDao = r0
            F7.l r0 = new F7.l
            r1 = 6
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2._emojiDao = r0
            F7.m r0 = new F7.m
            r0.<init>(r2, r1)
            ai.t r0 = p020ai.l.b(r0)
            r2._emojiRecentlyUsedDao = r0
            return
    }

    private static final com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl _emojiDao$lambda$2(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r1) {
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = new com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl _emojiGroupDao$lambda$0(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r1) {
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0 = new com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl _emojiRecentlyUsedDao$lambda$3(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r1) {
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r0 = new com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl
            r0.<init>(r1)
            return r0
    }

    private static final com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl _emojiSubGroupDao$lambda$1(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r1) {
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0 = new com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl
            r0.<init>(r1)
            return r0
    }

    public static final /* synthetic */ void access$internalInitInvalidationTracker(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r0, p295o5.a r1) {
            r0.internalInitInvalidationTracker(r1)
            return
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl b(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r0) {
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl r0 = _emojiGroupDao$lambda$0(r0)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl c(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r0) {
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl r0 = _emojiRecentlyUsedDao$lambda$3(r0)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl d(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r0) {
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl r0 = _emojiDao$lambda$2(r0)
            return r0
    }

    public static /* synthetic */ com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl e(com.apple.android.music.data.emoji.db.EmojiDatabase_Impl r0) {
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl r0 = _emojiSubGroupDao$lambda$1(r0)
            return r0
    }

    @Override // androidx.room.w
    public void clearAllTables() {
            r5 = this;
            java.lang.String r0 = "emoji_fts"
            java.lang.String r1 = "emoji_recently_used"
            java.lang.String r2 = "emoji_group"
            java.lang.String r3 = "emoji_sub_group"
            java.lang.String r4 = "emoji"
            java.lang.String[] r0 = new java.lang.String[]{r2, r3, r4, r0, r1}
            r1 = 0
            r5.performClear(r1, r0)
            return
    }

    @Override // androidx.room.w
    public java.util.List<p157h5.a> createAutoMigrations(java.util.Map<p445vi.d<java.lang.Object>, java.lang.Object> r1) {
            r0 = this;
            java.lang.String r0 = "autoMigrationSpecs"
            kotlin.jvm.internal.l.g(r1, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            return r0
    }

    @Override // androidx.room.w
    public androidx.room.C2976j createInvalidationTracker() {
            r8 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            java.lang.String r1 = "emoji_fts"
            java.lang.String r2 = "emoji"
            r0.put(r1, r2)
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            androidx.room.j r4 = new androidx.room.j
            java.lang.String r5 = "emoji_recently_used"
            java.lang.String r6 = "emoji_group"
            java.lang.String r7 = "emoji_sub_group"
            java.lang.String[] r1 = new java.lang.String[]{r6, r7, r2, r1, r5}
            r4.<init>(r8, r0, r3, r1)
            return r4
    }

    @Override // androidx.room.w
    public androidx.room.x createOpenDelegate() {
            r1 = this;
            com.apple.android.music.data.emoji.db.EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1 r0 = new com.apple.android.music.data.emoji.db.EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1
            r0.<init>(r1)
            return r0
    }

    @Override // androidx.room.w
    public /* bridge */ /* synthetic */ androidx.room.y createOpenDelegate() {
            r0 = this;
            androidx.room.x r0 = r0.createOpenDelegate()
            return r0
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public com.apple.android.music.data.emoji.db.dao.EmojiDao emojiDao() {
            r0 = this;
            ai.k<com.apple.android.music.data.emoji.db.dao.EmojiDao> r0 = r0._emojiDao
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.data.emoji.db.dao.EmojiDao r0 = (com.apple.android.music.data.emoji.db.dao.EmojiDao) r0
            return r0
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public com.apple.android.music.data.emoji.db.dao.EmojiGroupDao emojiGroupDao() {
            r0 = this;
            ai.k<com.apple.android.music.data.emoji.db.dao.EmojiGroupDao> r0 = r0._emojiGroupDao
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao r0 = (com.apple.android.music.data.emoji.db.dao.EmojiGroupDao) r0
            return r0
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao emojiRecentlyUsedDao() {
            r0 = this;
            ai.k<com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao> r0 = r0._emojiRecentlyUsedDao
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao r0 = (com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao) r0
            return r0
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao emojiSubGroupDao() {
            r0 = this;
            ai.k<com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao> r0 = r0._emojiSubGroupDao
            java.lang.Object r0 = r0.getValue()
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao r0 = (com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao) r0
            return r0
    }

    @Override // androidx.room.w
    public java.util.Set<p445vi.d<java.lang.Object>> getRequiredAutoMigrationSpecClasses() {
            r0 = this;
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            return r0
    }

    @Override // androidx.room.w
    public java.util.Map<p445vi.d<?>, java.util.List<p445vi.d<?>>> getRequiredTypeConverterClasses() {
            r3 = this;
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            kotlin.jvm.internal.H r0 = kotlin.jvm.internal.G.f62970a
            java.lang.Class<com.apple.android.music.data.emoji.db.dao.EmojiGroupDao> r1 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl$Companion r2 = com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl.Companion
            java.util.List r2 = r2.getRequiredConverters()
            r3.put(r1, r2)
            java.lang.Class<com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao> r1 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl$Companion r2 = com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl.Companion
            java.util.List r2 = r2.getRequiredConverters()
            r3.put(r1, r2)
            java.lang.Class<com.apple.android.music.data.emoji.db.dao.EmojiDao> r1 = com.apple.android.music.data.emoji.db.dao.EmojiDao.class
            vi.d r1 = r0.b(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl$Companion r2 = com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl.Companion
            java.util.List r2 = r2.getRequiredConverters()
            r3.put(r1, r2)
            java.lang.Class<com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao> r1 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao.class
            vi.d r0 = r0.b(r1)
            com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl$Companion r1 = com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl.Companion
            java.util.List r1 = r1.getRequiredConverters()
            r3.put(r0, r1)
            return r3
    }
}
