package com.apple.android.music.data.emoji.p584db;

import ai.C8535l;
import ai.InterfaceC8534k;
import androidx.room.AbstractC9505x;
import androidx.room.C9491j;
import ci.C10366i;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao;
import com.apple.android.music.data.emoji.p584db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.p584db.entities.EmojiClass;
import com.apple.android.music.data.emoji.p584db.entities.EmojiGroupClass;
import com.apple.android.music.data.emoji.p584db.entities.EmojiRecentlyUsedClass;
import com.apple.android.music.data.emoji.p584db.entities.EmojiSubGroupClass;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19966H;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0319i;
import p035Bd.C0354c;
import p040Bi.C0414e;
import p116F7.C1329l;
import p116F7.C1330m;
import p129G.C1477b;
import p152H1.C1865a;
import p279N5.C3874b0;
import p298O4.C4388u;
import p666h5.AbstractC18874a;
import p707j5.C19307f;
import p707j5.C19310i;
import p707j5.C19311j;
import p790o5.InterfaceC21050a;
import p790o5.InterfaceC21052c;
import p899ue.C23512a;
import vi.InterfaceC23815d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m26486d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, m26487d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;", "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "<init>", "()V", "Landroidx/room/x;", "createOpenDelegate", "()Landroidx/room/x;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "", "clearAllTables", "", "Lvi/d;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lh5/a;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "emojiGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "emojiSubGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "emojiDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "emojiRecentlyUsedDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Lai/k;", "_emojiGroupDao", "Lai/k;", "_emojiSubGroupDao", "_emojiDao", "_emojiRecentlyUsedDao", "app_fuseRelease"}, m26488k = 1, m26489mv = {2, 1, 0}, m26491xi = 48)
public final class EmojiDatabase_Impl extends EmojiDatabase {
    public static final int $stable = 8;
    private final InterfaceC8534k<EmojiDao> _emojiDao;
    private final InterfaceC8534k<EmojiRecentlyUsedDao> _emojiRecentlyUsedDao;
    private final InterfaceC8534k<EmojiGroupDao> _emojiGroupDao = C8535l.m11031b(new C0319i(this, 4));
    private final InterfaceC8534k<EmojiSubGroupDao> _emojiSubGroupDao = C8535l.m11031b(new C4388u(this, 3));

    public EmojiDatabase_Impl() {
        int i10 = 6;
        this._emojiDao = C8535l.m11031b(new C1329l(this, i10));
        this._emojiRecentlyUsedDao = C8535l.m11031b(new C1330m(this, i10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmojiDao_Impl _emojiDao$lambda$2(EmojiDatabase_Impl emojiDatabase_Impl) {
        return new EmojiDao_Impl(emojiDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmojiGroupDao_Impl _emojiGroupDao$lambda$0(EmojiDatabase_Impl emojiDatabase_Impl) {
        return new EmojiGroupDao_Impl(emojiDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmojiRecentlyUsedDao_Impl _emojiRecentlyUsedDao$lambda$3(EmojiDatabase_Impl emojiDatabase_Impl) {
        return new EmojiRecentlyUsedDao_Impl(emojiDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EmojiSubGroupDao_Impl _emojiSubGroupDao$lambda$1(EmojiDatabase_Impl emojiDatabase_Impl) {
        return new EmojiSubGroupDao_Impl(emojiDatabase_Impl);
    }

    @Override // androidx.room.AbstractC9504w
    public void clearAllTables() {
        performClear(false, EmojiGroupClass.TABLE_NAME, EmojiSubGroupClass.TABLE_NAME, EmojiClass.TABLE_NAME, EmojiClass.FTS_TABLE_NAME, EmojiRecentlyUsedClass.TABLE_NAME);
    }

    @Override // androidx.room.AbstractC9504w
    public List<AbstractC18874a> createAutoMigrations(Map<InterfaceC23815d<Object>, Object> autoMigrationSpecs) {
        C19981l.m26525g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.AbstractC9504w
    public C9491j createInvalidationTracker() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EmojiClass.FTS_TABLE_NAME, EmojiClass.TABLE_NAME);
        return new C9491j(this, linkedHashMap, new LinkedHashMap(), EmojiGroupClass.TABLE_NAME, EmojiSubGroupClass.TABLE_NAME, EmojiClass.TABLE_NAME, EmojiClass.FTS_TABLE_NAME, EmojiRecentlyUsedClass.TABLE_NAME);
    }

    @Override // com.apple.android.music.data.emoji.p584db.EmojiDatabase
    public EmojiDao emojiDao() {
        return this._emojiDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.p584db.EmojiDatabase
    public EmojiGroupDao emojiGroupDao() {
        return this._emojiGroupDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.p584db.EmojiDatabase
    public EmojiRecentlyUsedDao emojiRecentlyUsedDao() {
        return this._emojiRecentlyUsedDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.p584db.EmojiDatabase
    public EmojiSubGroupDao emojiSubGroupDao() {
        return this._emojiSubGroupDao.getValue();
    }

    @Override // androidx.room.AbstractC9504w
    public Set<InterfaceC23815d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.AbstractC9504w
    public Map<InterfaceC23815d<?>, List<InterfaceC23815d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C19966H c19966h = C19965G.f64588a;
        linkedHashMap.put(c19966h.mo26494b(EmojiGroupDao.class), EmojiGroupDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(c19966h.mo26494b(EmojiSubGroupDao.class), EmojiSubGroupDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(c19966h.mo26494b(EmojiDao.class), EmojiDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(c19966h.mo26494b(EmojiRecentlyUsedDao.class), EmojiRecentlyUsedDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // androidx.room.AbstractC9504w
    public AbstractC9505x createOpenDelegate() {
        return new AbstractC9505x() { // from class: com.apple.android.music.data.emoji.db.EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "e60449237467840479d3f65490ce9fd7", "86b285399239a065da9d808cc3f4a2e3");
            }

            @Override // androidx.room.AbstractC9505x
            public void createAllTables(InterfaceC21050a connection) {
                C19981l.m26525g(connection, "connection");
                C1865a.m3094j("CREATE TABLE IF NOT EXISTS `emoji_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL)", connection);
                C1865a.m3094j("CREATE TABLE IF NOT EXISTS `emoji_sub_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `name` TEXT NOT NULL)", connection);
                C1865a.m3094j("CREATE TABLE IF NOT EXISTS `emoji` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code_point` TEXT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `emoji_subgroup_id` INTEGER NOT NULL, `status` TEXT NOT NULL, `name` TEXT NOT NULL, `has_variation` INTEGER NOT NULL, `variation_of_emoji_id` INTEGER NOT NULL)", connection);
                C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_emoji_code_point` ON `emoji` (`code_point`)", connection);
                C1865a.m3094j("CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                C1865a.m3094j("CREATE TABLE IF NOT EXISTS `emoji_recently_used` (`emoji_code_point` TEXT NOT NULL, `first_time_used_in_millis` INTEGER NOT NULL, `last_time_used_in_millis` INTEGER NOT NULL, PRIMARY KEY(`emoji_code_point`))", connection);
                C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e60449237467840479d3f65490ce9fd7')", connection);
            }

            @Override // androidx.room.AbstractC9505x
            public void dropAllTables(InterfaceC21050a connection) {
                C19981l.m26525g(connection, "connection");
                C1865a.m3094j("DROP TABLE IF EXISTS `emoji_group`", connection);
                C1865a.m3094j("DROP TABLE IF EXISTS `emoji_sub_group`", connection);
                C1865a.m3094j("DROP TABLE IF EXISTS `emoji`", connection);
                C1865a.m3094j("DROP TABLE IF EXISTS `emoji_fts`", connection);
                C1865a.m3094j("DROP TABLE IF EXISTS `emoji_recently_used`", connection);
            }

            @Override // androidx.room.AbstractC9505x
            public void onCreate(InterfaceC21050a connection) {
                C19981l.m26525g(connection, "connection");
            }

            @Override // androidx.room.AbstractC9505x
            public void onOpen(InterfaceC21050a connection) throws Exception {
                C19981l.m26525g(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.AbstractC9505x
            public void onPostMigrate(InterfaceC21050a connection) {
                C19981l.m26525g(connection, "connection");
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                C1865a.m3094j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
            }

            @Override // androidx.room.AbstractC9505x
            public void onPreMigrate(InterfaceC21050a connection) throws Exception {
                C19981l.m26525g(connection, "connection");
                C23512a.m29827g(connection);
            }

            @Override // androidx.room.AbstractC9505x
            public AbstractC9505x.a onValidateSchema(InterfaceC21050a connection) throws Exception {
                C19981l.m26525g(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new C19311j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap.put("name", new C19311j.a(0, "name", "TEXT", null, true, 1));
                C19311j c19311j = new C19311j(EmojiGroupClass.TABLE_NAME, linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                C19311j c19311jM25641a = C19311j.b.m25641a(EmojiGroupClass.TABLE_NAME, connection);
                if (!c19311j.equals(c19311jM25641a)) {
                    return new AbstractC9505x.a(false, "emoji_group(com.apple.android.music.data.emoji.db.entities.EmojiGroup).\n Expected:\n" + c19311j + "\n Found:\n" + c19311jM25641a);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new C19311j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap2.put("emoji_group_id", new C19311j.a(0, "emoji_group_id", "INTEGER", null, true, 1));
                linkedHashMap2.put("name", new C19311j.a(0, "name", "TEXT", null, true, 1));
                C19311j c19311j2 = new C19311j(EmojiSubGroupClass.TABLE_NAME, linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                C19311j c19311jM25641a2 = C19311j.b.m25641a(EmojiSubGroupClass.TABLE_NAME, connection);
                if (!c19311j2.equals(c19311jM25641a2)) {
                    return new AbstractC9505x.a(false, "emoji_sub_group(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup).\n Expected:\n" + c19311j2 + "\n Found:\n" + c19311jM25641a2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("id", new C19311j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_CODE_POINT, new C19311j.a(0, EmojiClass.COLUMN_EMOJI_CODE_POINT, "TEXT", null, true, 1));
                linkedHashMap3.put("emoji_group_id", new C19311j.a(0, "emoji_group_id", "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_SUBGROUP_ID, new C19311j.a(0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID, "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_STATUS, new C19311j.a(0, EmojiClass.COLUMN_EMOJI_STATUS, "TEXT", null, true, 1));
                linkedHashMap3.put("name", new C19311j.a(0, "name", "TEXT", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_HAS_VARIATION, new C19311j.a(0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION, "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_VARIATION_OF, new C19311j.a(0, EmojiClass.COLUMN_VARIATION_OF, "INTEGER", null, true, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new C19311j.d("index_emoji_code_point", false, C0354c.m568l(EmojiClass.COLUMN_EMOJI_CODE_POINT), C0354c.m568l("ASC")));
                C19311j c19311j3 = new C19311j(EmojiClass.TABLE_NAME, linkedHashMap3, linkedHashSet, linkedHashSet2);
                C19311j c19311jM25641a3 = C19311j.b.m25641a(EmojiClass.TABLE_NAME, connection);
                if (!c19311j3.equals(c19311jM25641a3)) {
                    return new AbstractC9505x.a(false, "emoji(com.apple.android.music.data.emoji.db.entities.Emoji).\n Expected:\n" + c19311j3 + "\n Found:\n" + c19311jM25641a3);
                }
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add("name");
                C19307f c19307f = new C19307f(linkedHashSet3, C19310i.m25638a("CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)"));
                C10366i c10366i = new C10366i();
                InterfaceC21052c interfaceC21052cMo24558J0 = connection.mo24558J0("PRAGMA table_info(`emoji_fts`)");
                try {
                    if (interfaceC21052cMo24558J0.mo13839H0()) {
                        int iM734c = C0414e.m734c(interfaceC21052cMo24558J0, "name");
                        do {
                            c10366i.add(interfaceC21052cMo24558J0.mo13849y0(iM734c));
                        } while (interfaceC21052cMo24558J0.mo13839H0());
                    }
                    Unit unit = Unit.f64582a;
                    interfaceC21052cMo24558J0.close();
                    C10366i c10366iM2531e = C1477b.m2531e(c10366i);
                    InterfaceC21052c interfaceC21052cMo24558J1 = connection.mo24558J0("SELECT * FROM sqlite_master WHERE `name` = 'emoji_fts'");
                    try {
                        String strMo13849y0 = interfaceC21052cMo24558J1.mo13839H0() ? interfaceC21052cMo24558J1.mo13849y0(C0414e.m734c(interfaceC21052cMo24558J1, "sql")) : "";
                        interfaceC21052cMo24558J1.close();
                        C19307f c19307f2 = new C19307f(c10366iM2531e, C19310i.m25638a(strMo13849y0));
                        if (!c19307f.equals(c19307f2)) {
                            return new AbstractC9505x.a(false, "emoji_fts(com.apple.android.music.data.emoji.db.entities.EmojiFts).\n Expected:\n" + c19307f + "\n Found:\n" + c19307f2);
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_CODE_POINT, new C19311j.a(1, EmojiRecentlyUsedClass.COLUMN_EMOJI_CODE_POINT, "TEXT", null, true, 1));
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_FIRST_TIME_USED, new C19311j.a(0, EmojiRecentlyUsedClass.COLUMN_EMOJI_FIRST_TIME_USED, "INTEGER", null, true, 1));
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_LAST_TIME_USED, new C19311j.a(0, EmojiRecentlyUsedClass.COLUMN_EMOJI_LAST_TIME_USED, "INTEGER", null, true, 1));
                        C19311j c19311j4 = new C19311j(EmojiRecentlyUsedClass.TABLE_NAME, linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                        C19311j c19311jM25641a4 = C19311j.b.m25641a(EmojiRecentlyUsedClass.TABLE_NAME, connection);
                        if (c19311j4.equals(c19311jM25641a4)) {
                            return new AbstractC9505x.a(true, null);
                        }
                        return new AbstractC9505x.a(false, "emoji_recently_used(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed).\n Expected:\n" + c19311j4 + "\n Found:\n" + c19311jM25641a4);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            C3874b0.m5957b(interfaceC21052cMo24558J1, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        C3874b0.m5957b(interfaceC21052cMo24558J0, th4);
                        throw th5;
                    }
                }
            }
        };
    }
}
