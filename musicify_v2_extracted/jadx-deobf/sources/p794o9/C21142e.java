package p794o9;

import androidx.room.AbstractC9505x;
import com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p707j5.C19311j;
import p790o5.InterfaceC21050a;
import p899ue.C23512a;

/* JADX INFO: renamed from: o9.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C21142e extends AbstractC9505x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AudioAnalysisCache_Impl f68779a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21142e(AudioAnalysisCache_Impl audioAnalysisCache_Impl) {
        super(4, "b2a7fe596d5e4aba7fc9ea344ce36302", "b1fbb3de5661bc1d2f66d8d51d4fdb39");
        this.f68779a = audioAnalysisCache_Impl;
    }

    @Override // androidx.room.AbstractC9505x
    public final void createAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `CachedAudioAnalysis` (`id` TEXT NOT NULL, `json_value` TEXT NOT NULL, `source` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `hasFades` INTEGER NOT NULL, PRIMARY KEY(`id`))", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b2a7fe596d5e4aba7fc9ea344ce36302')", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void dropAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("DROP TABLE IF EXISTS `CachedAudioAnalysis`", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onCreate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onOpen(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        this.f68779a.internalInitInvalidationTracker(connection);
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
        linkedHashMap.put("json_value", new C19311j.a(0, "json_value", "TEXT", null, true, 1));
        linkedHashMap.put("source", new C19311j.a(0, "source", "INTEGER", null, true, 1));
        linkedHashMap.put("timestamp", new C19311j.a(0, "timestamp", "INTEGER", null, true, 1));
        linkedHashMap.put("hasFades", new C19311j.a(0, "hasFades", "INTEGER", null, true, 1));
        C19311j c19311j = new C19311j("CachedAudioAnalysis", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        C19311j c19311jM25641a = C19311j.b.m25641a("CachedAudioAnalysis", connection);
        if (c19311j.equals(c19311jM25641a)) {
            return new AbstractC9505x.a(true, null);
        }
        return new AbstractC9505x.a(false, "CachedAudioAnalysis(com.apple.android.music.mediaapi.audioanalysis.cache.CachedAudioAnalysis).\n Expected:\n" + c19311j + "\n Found:\n" + c19311jM25641a);
    }
}
