package p319p9;

import Bd.c;
import androidx.room.x;
import com.apple.android.music.mediaapi.cache.MediaApiCache_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p295o5.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MediaApiCache_Impl f68192a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(MediaApiCache_Impl mediaApiCache_Impl) {
        super(5, "eac697c005f5bee97e6bf50de12f65db", "42b610f1f5587bba8be0c92991b3219a");
        this.f68192a = mediaApiCache_Impl;
    }

    @Override // androidx.room.x
    public final void createAllTables(a connection) {
        l.g(connection, "connection");
        H1.a.j("CREATE TABLE IF NOT EXISTS `cached_entity` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `data` TEXT, `dataSize` INTEGER, `customPath` TEXT, PRIMARY KEY(`id`, `type`))", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_cached_entity_customPath` ON `cached_entity` (`customPath`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `cached_recommendation` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `parentId` TEXT NOT NULL, `index` INTEGER NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `parentExpiration` INTEGER, `parentMeta` TEXT, `data` TEXT, `dataSize` INTEGER, PRIMARY KEY(`id`, `type`, `parentId`))", connection);
        H1.a.j("CREATE INDEX IF NOT EXISTS `index_cached_recommendation_parentId` ON `cached_recommendation` (`parentId`)", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'eac697c005f5bee97e6bf50de12f65db')", connection);
    }

    @Override // androidx.room.x
    public final void dropAllTables(a connection) {
        l.g(connection, "connection");
        H1.a.j("DROP TABLE IF EXISTS `cached_entity`", connection);
        H1.a.j("DROP TABLE IF EXISTS `cached_recommendation`", connection);
    }

    @Override // androidx.room.x
    public final void onCreate(a connection) {
        l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onOpen(a connection) throws Exception {
        l.g(connection, "connection");
        this.f68192a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.x
    public final void onPostMigrate(a connection) {
        l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onPreMigrate(a connection) throws Exception {
        l.g(connection, "connection");
        p423ue.a.g(connection);
    }

    @Override // androidx.room.x
    public final x.a onValidateSchema(a connection) throws Exception {
        l.g(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new j5.j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap.put("type", new j5.j.a(2, "type", "TEXT", null, true, 1));
        linkedHashMap.put("urlParamsHash", new j5.j.a(0, "urlParamsHash", "INTEGER", null, true, 1));
        linkedHashMap.put("expiration", new j5.j.a(0, "expiration", "INTEGER", null, false, 1));
        linkedHashMap.put("data", new j5.j.a(0, "data", "TEXT", null, false, 1));
        linkedHashMap.put("dataSize", new j5.j.a(0, "dataSize", "INTEGER", null, false, 1));
        linkedHashMap.put("customPath", new j5.j.a(0, "customPath", "TEXT", null, false, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new j5.j.d("index_cached_entity_customPath", false, c.l("customPath"), c.l("ASC")));
        p197j5.j jVar = new p197j5.j("cached_entity", linkedHashMap, linkedHashSet, linkedHashSet2);
        p197j5.j jVarA = j5.j.b.a("cached_entity", connection);
        if (!jVar.equals(jVarA)) {
            return new x.a(false, "cached_entity(com.apple.android.music.mediaapi.cache.CachedEntity).\n Expected:\n" + jVar + "\n Found:\n" + jVarA);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new j5.j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap2.put("type", new j5.j.a(2, "type", "TEXT", null, true, 1));
        linkedHashMap2.put("parentId", new j5.j.a(3, "parentId", "TEXT", null, true, 1));
        linkedHashMap2.put("index", new j5.j.a(0, "index", "INTEGER", null, true, 1));
        linkedHashMap2.put("urlParamsHash", new j5.j.a(0, "urlParamsHash", "INTEGER", null, true, 1));
        linkedHashMap2.put("expiration", new j5.j.a(0, "expiration", "INTEGER", null, false, 1));
        linkedHashMap2.put("parentExpiration", new j5.j.a(0, "parentExpiration", "INTEGER", null, false, 1));
        linkedHashMap2.put("parentMeta", new j5.j.a(0, "parentMeta", "TEXT", null, false, 1));
        linkedHashMap2.put("data", new j5.j.a(0, "data", "TEXT", null, false, 1));
        linkedHashMap2.put("dataSize", new j5.j.a(0, "dataSize", "INTEGER", null, false, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new j5.j.d("index_cached_recommendation_parentId", false, c.l("parentId"), c.l("ASC")));
        p197j5.j jVar2 = new p197j5.j("cached_recommendation", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        p197j5.j jVarA2 = j5.j.b.a("cached_recommendation", connection);
        if (jVar2.equals(jVarA2)) {
            return new x.a(true, null);
        }
        return new x.a(false, "cached_recommendation(com.apple.android.music.mediaapi.cache.CachedRecommendation).\n Expected:\n" + jVar2 + "\n Found:\n" + jVarA2);
    }
}
