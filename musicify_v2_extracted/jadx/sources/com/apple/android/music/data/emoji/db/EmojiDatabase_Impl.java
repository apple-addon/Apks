package com.apple.android.music.data.emoji.db;

import Ba.C0966i;
import Bd.c;
import Bi.e;
import F7.m;
import G.b;
import N5.b0;
import O4.C1810u;
import androidx.room.C2976j;
import androidx.room.x;
import com.apple.android.music.data.emoji.db.dao.EmojiDao;
import com.apple.android.music.data.emoji.db.dao.EmojiDao_Impl;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao;
import com.apple.android.music.data.emoji.db.dao.EmojiGroupDao_Impl;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao;
import com.apple.android.music.data.emoji.db.dao.EmojiRecentlyUsedDao_Impl;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao;
import com.apple.android.music.data.emoji.db.dao.EmojiSubGroupDao_Impl;
import com.apple.android.music.data.emoji.db.entities.EmojiClass;
import com.apple.android.music.data.emoji.db.entities.EmojiGroupClass;
import com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsedClass;
import com.apple.android.music.data.emoji.db.entities.EmojiSubGroupClass;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.H;
import p020ai.k;
import p020ai.l;
import p157h5.a;
import p197j5.f;
import p197j5.i;
import p197j5.j;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0014¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J)\u0010\u000f\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\r0\u000e0\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r0\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J1\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u000e2\u001a\u0010\u0015\u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00120\r\u0012\u0004\u0012\u00020\u00120\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$R\u001a\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00190%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010(\u001a\b\u0012\u0004\u0012\u00020\u001c0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b(\u0010'R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u001f0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010'R\u001a\u0010*\u001a\b\u0012\u0004\u0012\u00020\"0%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010'¨\u0006+"}, d2 = {"Lcom/apple/android/music/data/emoji/db/EmojiDatabase_Impl;", "Lcom/apple/android/music/data/emoji/db/EmojiDatabase;", "<init>", "()V", "Landroidx/room/x;", "createOpenDelegate", "()Landroidx/room/x;", "Landroidx/room/j;", "createInvalidationTracker", "()Landroidx/room/j;", "", "clearAllTables", "", "Lvi/d;", "", "getRequiredTypeConverterClasses", "()Ljava/util/Map;", "", "", "getRequiredAutoMigrationSpecClasses", "()Ljava/util/Set;", "autoMigrationSpecs", "Lh5/a;", "createAutoMigrations", "(Ljava/util/Map;)Ljava/util/List;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "emojiGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "emojiSubGroupDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiSubGroupDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "emojiDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiDao;", "Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "emojiRecentlyUsedDao", "()Lcom/apple/android/music/data/emoji/db/dao/EmojiRecentlyUsedDao;", "Lai/k;", "_emojiGroupDao", "Lai/k;", "_emojiSubGroupDao", "_emojiDao", "_emojiRecentlyUsedDao", "app_fuseRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class EmojiDatabase_Impl extends EmojiDatabase {
    public static final int $stable = 8;
    private final k<EmojiDao> _emojiDao;
    private final k<EmojiRecentlyUsedDao> _emojiRecentlyUsedDao;
    private final k<EmojiGroupDao> _emojiGroupDao = l.b(new C0966i(this, 4));
    private final k<EmojiSubGroupDao> _emojiSubGroupDao = l.b(new C1810u(this, 3));

    public EmojiDatabase_Impl() {
        int i10 = 6;
        this._emojiDao = l.b(new F7.l(this, i10));
        this._emojiRecentlyUsedDao = l.b(new m(this, i10));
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

    @Override // androidx.room.w
    public void clearAllTables() {
        performClear(false, EmojiGroupClass.TABLE_NAME, EmojiSubGroupClass.TABLE_NAME, EmojiClass.TABLE_NAME, EmojiClass.FTS_TABLE_NAME, EmojiRecentlyUsedClass.TABLE_NAME);
    }

    @Override // androidx.room.w
    public List<a> createAutoMigrations(Map<d<Object>, Object> autoMigrationSpecs) {
        kotlin.jvm.internal.l.g(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // androidx.room.w
    public C2976j createInvalidationTracker() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(EmojiClass.FTS_TABLE_NAME, EmojiClass.TABLE_NAME);
        return new C2976j(this, linkedHashMap, new LinkedHashMap(), EmojiGroupClass.TABLE_NAME, EmojiSubGroupClass.TABLE_NAME, EmojiClass.TABLE_NAME, EmojiClass.FTS_TABLE_NAME, EmojiRecentlyUsedClass.TABLE_NAME);
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public EmojiDao emojiDao() {
        return this._emojiDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public EmojiGroupDao emojiGroupDao() {
        return this._emojiGroupDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public EmojiRecentlyUsedDao emojiRecentlyUsedDao() {
        return this._emojiRecentlyUsedDao.getValue();
    }

    @Override // com.apple.android.music.data.emoji.db.EmojiDatabase
    public EmojiSubGroupDao emojiSubGroupDao() {
        return this._emojiSubGroupDao.getValue();
    }

    @Override // androidx.room.w
    public Set<d<Object>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.w
    public Map<d<?>, List<d<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        H h3 = G.f62970a;
        linkedHashMap.put(h3.b(EmojiGroupDao.class), EmojiGroupDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(h3.b(EmojiSubGroupDao.class), EmojiSubGroupDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(h3.b(EmojiDao.class), EmojiDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(h3.b(EmojiRecentlyUsedDao.class), EmojiRecentlyUsedDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // androidx.room.w
    public x createOpenDelegate() {
        return new x() { // from class: com.apple.android.music.data.emoji.db.EmojiDatabase_Impl$createOpenDelegate$_openDelegate$1
            {
                super(1, "e60449237467840479d3f65490ce9fd7", "86b285399239a065da9d808cc3f4a2e3");
            }

            @Override // androidx.room.x
            public void createAllTables(p295o5.a connection) {
                kotlin.jvm.internal.l.g(connection, "connection");
                H1.a.j("CREATE TABLE IF NOT EXISTS `emoji_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `name` TEXT NOT NULL)", connection);
                H1.a.j("CREATE TABLE IF NOT EXISTS `emoji_sub_group` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `name` TEXT NOT NULL)", connection);
                H1.a.j("CREATE TABLE IF NOT EXISTS `emoji` (`id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, `code_point` TEXT NOT NULL, `emoji_group_id` INTEGER NOT NULL, `emoji_subgroup_id` INTEGER NOT NULL, `status` TEXT NOT NULL, `name` TEXT NOT NULL, `has_variation` INTEGER NOT NULL, `variation_of_emoji_id` INTEGER NOT NULL)", connection);
                H1.a.j("CREATE INDEX IF NOT EXISTS `index_emoji_code_point` ON `emoji` (`code_point`)", connection);
                H1.a.j("CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                H1.a.j("CREATE TABLE IF NOT EXISTS `emoji_recently_used` (`emoji_code_point` TEXT NOT NULL, `first_time_used_in_millis` INTEGER NOT NULL, `last_time_used_in_millis` INTEGER NOT NULL, PRIMARY KEY(`emoji_code_point`))", connection);
                H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
                H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'e60449237467840479d3f65490ce9fd7')", connection);
            }

            @Override // androidx.room.x
            public void dropAllTables(p295o5.a connection) {
                kotlin.jvm.internal.l.g(connection, "connection");
                H1.a.j("DROP TABLE IF EXISTS `emoji_group`", connection);
                H1.a.j("DROP TABLE IF EXISTS `emoji_sub_group`", connection);
                H1.a.j("DROP TABLE IF EXISTS `emoji`", connection);
                H1.a.j("DROP TABLE IF EXISTS `emoji_fts`", connection);
                H1.a.j("DROP TABLE IF EXISTS `emoji_recently_used`", connection);
            }

            @Override // androidx.room.x
            public void onCreate(p295o5.a connection) {
                kotlin.jvm.internal.l.g(connection, "connection");
            }

            @Override // androidx.room.x
            public void onOpen(p295o5.a connection) throws Exception {
                kotlin.jvm.internal.l.g(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.x
            public void onPostMigrate(p295o5.a connection) {
                kotlin.jvm.internal.l.g(connection, "connection");
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_UPDATE BEFORE UPDATE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_BEFORE_DELETE BEFORE DELETE ON `emoji` BEGIN DELETE FROM `emoji_fts` WHERE `docid`=OLD.`rowid`; END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_UPDATE AFTER UPDATE ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
                H1.a.j("CREATE TRIGGER IF NOT EXISTS room_fts_content_sync_emoji_fts_AFTER_INSERT AFTER INSERT ON `emoji` BEGIN INSERT INTO `emoji_fts`(`docid`, `name`) VALUES (NEW.`rowid`, NEW.`name`); END", connection);
            }

            @Override // androidx.room.x
            public void onPreMigrate(p295o5.a connection) throws Exception {
                kotlin.jvm.internal.l.g(connection, "connection");
                p423ue.a.g(connection);
            }

            @Override // androidx.room.x
            public x.a onValidateSchema(p295o5.a connection) throws Exception {
                kotlin.jvm.internal.l.g(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap.put("name", new j.a(0, "name", "TEXT", null, true, 1));
                j jVar = new j(EmojiGroupClass.TABLE_NAME, linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                j jVarA = j.b.a(EmojiGroupClass.TABLE_NAME, connection);
                if (!jVar.equals(jVarA)) {
                    return new x.a(false, "emoji_group(com.apple.android.music.data.emoji.db.entities.EmojiGroup).\n Expected:\n" + jVar + "\n Found:\n" + jVarA);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap2.put("emoji_group_id", new j.a(0, "emoji_group_id", "INTEGER", null, true, 1));
                linkedHashMap2.put("name", new j.a(0, "name", "TEXT", null, true, 1));
                j jVar2 = new j(EmojiSubGroupClass.TABLE_NAME, linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                j jVarA2 = j.b.a(EmojiSubGroupClass.TABLE_NAME, connection);
                if (!jVar2.equals(jVarA2)) {
                    return new x.a(false, "emoji_sub_group(com.apple.android.music.data.emoji.db.entities.EmojiSubGroup).\n Expected:\n" + jVar2 + "\n Found:\n" + jVarA2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("id", new j.a(1, "id", "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_CODE_POINT, new j.a(0, EmojiClass.COLUMN_EMOJI_CODE_POINT, "TEXT", null, true, 1));
                linkedHashMap3.put("emoji_group_id", new j.a(0, "emoji_group_id", "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_SUBGROUP_ID, new j.a(0, EmojiClass.COLUMN_EMOJI_SUBGROUP_ID, "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_STATUS, new j.a(0, EmojiClass.COLUMN_EMOJI_STATUS, "TEXT", null, true, 1));
                linkedHashMap3.put("name", new j.a(0, "name", "TEXT", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_EMOJI_HAS_VARIATION, new j.a(0, EmojiClass.COLUMN_EMOJI_HAS_VARIATION, "INTEGER", null, true, 1));
                linkedHashMap3.put(EmojiClass.COLUMN_VARIATION_OF, new j.a(0, EmojiClass.COLUMN_VARIATION_OF, "INTEGER", null, true, 1));
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                LinkedHashSet linkedHashSet2 = new LinkedHashSet();
                linkedHashSet2.add(new j.d("index_emoji_code_point", false, c.l(EmojiClass.COLUMN_EMOJI_CODE_POINT), c.l("ASC")));
                j jVar3 = new j(EmojiClass.TABLE_NAME, linkedHashMap3, linkedHashSet, linkedHashSet2);
                j jVarA3 = j.b.a(EmojiClass.TABLE_NAME, connection);
                if (!jVar3.equals(jVarA3)) {
                    return new x.a(false, "emoji(com.apple.android.music.data.emoji.db.entities.Emoji).\n Expected:\n" + jVar3 + "\n Found:\n" + jVarA3);
                }
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                linkedHashSet3.add("name");
                f fVar = new f(linkedHashSet3, i.a("CREATE VIRTUAL TABLE IF NOT EXISTS `emoji_fts` USING FTS4(`name` TEXT NOT NULL, content=`emoji`)"));
                p064ci.i iVar = new p064ci.i();
                p295o5.c cVarJ0 = connection.J0("PRAGMA table_info(`emoji_fts`)");
                try {
                    if (cVarJ0.H0()) {
                        int iC = e.c(cVarJ0, "name");
                        do {
                            iVar.add(cVarJ0.y0(iC));
                        } while (cVarJ0.H0());
                    }
                    Unit unit = Unit.f62964a;
                    cVarJ0.close();
                    p064ci.i iVarE = b.e(iVar);
                    p295o5.c cVarJ1 = connection.J0("SELECT * FROM sqlite_master WHERE `name` = 'emoji_fts'");
                    try {
                        String strY0 = cVarJ1.H0() ? cVarJ1.y0(e.c(cVarJ1, "sql")) : "";
                        cVarJ1.close();
                        f fVar2 = new f(iVarE, i.a(strY0));
                        if (!fVar.equals(fVar2)) {
                            return new x.a(false, "emoji_fts(com.apple.android.music.data.emoji.db.entities.EmojiFts).\n Expected:\n" + fVar + "\n Found:\n" + fVar2);
                        }
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_CODE_POINT, new j.a(1, EmojiRecentlyUsedClass.COLUMN_EMOJI_CODE_POINT, "TEXT", null, true, 1));
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_FIRST_TIME_USED, new j.a(0, EmojiRecentlyUsedClass.COLUMN_EMOJI_FIRST_TIME_USED, "INTEGER", null, true, 1));
                        linkedHashMap4.put(EmojiRecentlyUsedClass.COLUMN_EMOJI_LAST_TIME_USED, new j.a(0, EmojiRecentlyUsedClass.COLUMN_EMOJI_LAST_TIME_USED, "INTEGER", null, true, 1));
                        j jVar4 = new j(EmojiRecentlyUsedClass.TABLE_NAME, linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                        j jVarA4 = j.b.a(EmojiRecentlyUsedClass.TABLE_NAME, connection);
                        if (jVar4.equals(jVarA4)) {
                            return new x.a(true, null);
                        }
                        return new x.a(false, "emoji_recently_used(com.apple.android.music.data.emoji.db.entities.EmojiRecentlyUsed).\n Expected:\n" + jVar4 + "\n Found:\n" + jVarA4);
                    } catch (Throwable th2) {
                        try {
                            throw th2;
                        } catch (Throwable th3) {
                            b0.b(cVarJ1, th2);
                            throw th3;
                        }
                    }
                } catch (Throwable th4) {
                    try {
                        throw th4;
                    } catch (Throwable th5) {
                        b0.b(cVarJ0, th4);
                        throw th5;
                    }
                }
            }
        };
    }
}
