package p299o9;

import androidx.room.x;
import com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p197j5.j;
import p295o5.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AudioAnalysisCache_Impl f67105a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AudioAnalysisCache_Impl audioAnalysisCache_Impl) {
        super(4, "b2a7fe596d5e4aba7fc9ea344ce36302", "b1fbb3de5661bc1d2f66d8d51d4fdb39");
        this.f67105a = audioAnalysisCache_Impl;
    }

    @Override // androidx.room.x
    public final void createAllTables(a connection) {
        l.g(connection, "connection");
        H1.a.j("CREATE TABLE IF NOT EXISTS `CachedAudioAnalysis` (`id` TEXT NOT NULL, `json_value` TEXT NOT NULL, `source` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `hasFades` INTEGER NOT NULL, PRIMARY KEY(`id`))", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b2a7fe596d5e4aba7fc9ea344ce36302')", connection);
    }

    @Override // androidx.room.x
    public final void dropAllTables(a connection) {
        l.g(connection, "connection");
        H1.a.j("DROP TABLE IF EXISTS `CachedAudioAnalysis`", connection);
    }

    @Override // androidx.room.x
    public final void onCreate(a connection) {
        l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onOpen(a connection) throws Exception {
        l.g(connection, "connection");
        this.f67105a.internalInitInvalidationTracker(connection);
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
        linkedHashMap.put("id", new j.a(1, "id", "TEXT", null, true, 1));
        linkedHashMap.put("json_value", new j.a(0, "json_value", "TEXT", null, true, 1));
        linkedHashMap.put("source", new j.a(0, "source", "INTEGER", null, true, 1));
        linkedHashMap.put("timestamp", new j.a(0, "timestamp", "INTEGER", null, true, 1));
        linkedHashMap.put("hasFades", new j.a(0, "hasFades", "INTEGER", null, true, 1));
        j jVar = new j("CachedAudioAnalysis", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        j jVarA = j.b.a("CachedAudioAnalysis", connection);
        if (jVar.equals(jVarA)) {
            return new x.a(true, null);
        }
        return new x.a(false, "CachedAudioAnalysis(com.apple.android.music.mediaapi.audioanalysis.cache.CachedAudioAnalysis).\n Expected:\n" + jVar + "\n Found:\n" + jVarA);
    }
}
