package p815p9;

import androidx.room.AbstractC9505x;
import com.apple.android.music.mediaapi.cache.MediaApiCache_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p152H1.C1865a;
import p707j5.C19311j;
import p790o5.InterfaceC21050a;
import p899ue.C23512a;

/* JADX INFO: renamed from: p9.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21543j extends AbstractC9505x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ MediaApiCache_Impl f69879a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21543j(MediaApiCache_Impl mediaApiCache_Impl) {
        super(5, "eac697c005f5bee97e6bf50de12f65db", "42b610f1f5587bba8be0c92991b3219a");
        this.f69879a = mediaApiCache_Impl;
    }

    @Override // androidx.room.AbstractC9505x
    public final void createAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `cached_entity` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `data` TEXT, `dataSize` INTEGER, `customPath` TEXT, PRIMARY KEY(`id`, `type`))", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_cached_entity_customPath` ON `cached_entity` (`customPath`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `cached_recommendation` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `parentId` TEXT NOT NULL, `index` INTEGER NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `parentExpiration` INTEGER, `parentMeta` TEXT, `data` TEXT, `dataSize` INTEGER, PRIMARY KEY(`id`, `type`, `parentId`))", connection);
        C1865a.m3094j("CREATE INDEX IF NOT EXISTS `index_cached_recommendation_parentId` ON `cached_recommendation` (`parentId`)", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'eac697c005f5bee97e6bf50de12f65db')", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void dropAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("DROP TABLE IF EXISTS `cached_entity`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `cached_recommendation`", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onCreate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onOpen(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        this.f69879a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onPostMigrate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onPreMigrate(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        C23512a.m29827g(connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final AbstractC9505x.a onValidateSchema(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("id", new C19311j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap.put("type", new C19311j.a(2, "type", "TEXT", null, true, 1));
        linkedHashMap.put("urlParamsHash", new C19311j.a(0, "urlParamsHash", "INTEGER", null, true, 1));
        linkedHashMap.put("expiration", new C19311j.a(0, "expiration", "INTEGER", null, false, 1));
        linkedHashMap.put("data", new C19311j.a(0, "data", "TEXT", null, false, 1));
        linkedHashMap.put("dataSize", new C19311j.a(0, "dataSize", "INTEGER", null, false, 1));
        linkedHashMap.put("customPath", new C19311j.a(0, "customPath", "TEXT", null, false, 1));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.add(new C19311j.d("index_cached_entity_customPath", false, C0354c.m568l("customPath"), C0354c.m568l("ASC")));
        C19311j c19311j = new C19311j("cached_entity", linkedHashMap, linkedHashSet, linkedHashSet2);
        C19311j c19311jM25641a = C19311j.b.m25641a("cached_entity", connection);
        if (!c19311j.equals(c19311jM25641a)) {
            return new AbstractC9505x.a(false, "cached_entity(com.apple.android.music.mediaapi.cache.CachedEntity).\n Expected:\n" + c19311j + "\n Found:\n" + c19311jM25641a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("id", new C19311j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap2.put("type", new C19311j.a(2, "type", "TEXT", null, true, 1));
        linkedHashMap2.put("parentId", new C19311j.a(3, "parentId", "TEXT", null, true, 1));
        linkedHashMap2.put("index", new C19311j.a(0, "index", "INTEGER", null, true, 1));
        linkedHashMap2.put("urlParamsHash", new C19311j.a(0, "urlParamsHash", "INTEGER", null, true, 1));
        linkedHashMap2.put("expiration", new C19311j.a(0, "expiration", "INTEGER", null, false, 1));
        linkedHashMap2.put("parentExpiration", new C19311j.a(0, "parentExpiration", "INTEGER", null, false, 1));
        linkedHashMap2.put("parentMeta", new C19311j.a(0, "parentMeta", "TEXT", null, false, 1));
        linkedHashMap2.put("data", new C19311j.a(0, "data", "TEXT", null, false, 1));
        linkedHashMap2.put("dataSize", new C19311j.a(0, "dataSize", "INTEGER", null, false, 1));
        LinkedHashSet linkedHashSet3 = new LinkedHashSet();
        LinkedHashSet linkedHashSet4 = new LinkedHashSet();
        linkedHashSet4.add(new C19311j.d("index_cached_recommendation_parentId", false, C0354c.m568l("parentId"), C0354c.m568l("ASC")));
        C19311j c19311j2 = new C19311j("cached_recommendation", linkedHashMap2, linkedHashSet3, linkedHashSet4);
        C19311j c19311jM25641a2 = C19311j.b.m25641a("cached_recommendation", connection);
        if (c19311j2.equals(c19311jM25641a2)) {
            return new AbstractC9505x.a(true, null);
        }
        return new AbstractC9505x.a(false, "cached_recommendation(com.apple.android.music.mediaapi.cache.CachedRecommendation).\n Expected:\n" + c19311j2 + "\n Found:\n" + c19311jM25641a2);
    }
}
