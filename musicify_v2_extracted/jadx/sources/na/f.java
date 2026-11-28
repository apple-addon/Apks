package na;

import androidx.room.x;
import com.apple.android.music.pushclient.ChannelDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.l;
import p197j5.j;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ChannelDatabase_Impl f65802a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(ChannelDatabase_Impl channelDatabase_Impl) {
        super(1, "1915644011ed8ac1143f9ba028397784", "56546d9a9b5d52dcbfd17bc6b2fc083d");
        this.f65802a = channelDatabase_Impl;
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a connection) {
        l.g(connection, "connection");
        H1.a.j("CREATE TABLE IF NOT EXISTS `channel_subscriptions` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `replayCount` INTEGER, PRIMARY KEY(`environment`, `appId`, `channelId`))", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `channel_checkpoints` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `checkpoint` INTEGER NOT NULL, PRIMARY KEY(`environment`, `appId`, `channelId`))", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS `channel_sequence` (`environment` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, PRIMARY KEY(`environment`))", connection);
        H1.a.j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        H1.a.j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1915644011ed8ac1143f9ba028397784')", connection);
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a connection) {
        l.g(connection, "connection");
        H1.a.j("DROP TABLE IF EXISTS `channel_subscriptions`", connection);
        H1.a.j("DROP TABLE IF EXISTS `channel_checkpoints`", connection);
        H1.a.j("DROP TABLE IF EXISTS `channel_sequence`", connection);
    }

    @Override // androidx.room.x
    public final void onCreate(p295o5.a connection) {
        l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onOpen(p295o5.a connection) throws Exception {
        l.g(connection, "connection");
        this.f65802a.internalInitInvalidationTracker(connection);
    }

    @Override // androidx.room.x
    public final void onPostMigrate(p295o5.a connection) {
        l.g(connection, "connection");
    }

    @Override // androidx.room.x
    public final void onPreMigrate(p295o5.a connection) throws Exception {
        l.g(connection, "connection");
        p423ue.a.g(connection);
    }

    @Override // androidx.room.x
    public final x.a onValidateSchema(p295o5.a connection) throws Exception {
        l.g(connection, "connection");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("environment", new j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap.put("appId", new j.a(2, "appId", "TEXT", null, true, 1));
        linkedHashMap.put("channelId", new j.a(3, "channelId", "TEXT", null, true, 1));
        linkedHashMap.put("replayCount", new j.a(0, "replayCount", "INTEGER", null, false, 1));
        j jVar = new j("channel_subscriptions", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        j jVarA = j.b.a("channel_subscriptions", connection);
        if (!jVar.equals(jVarA)) {
            return new x.a(false, "channel_subscriptions(com.apple.android.music.pushclient.ChannelSubscriptionEntity).\n Expected:\n" + jVar + "\n Found:\n" + jVarA);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("environment", new j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap2.put("appId", new j.a(2, "appId", "TEXT", null, true, 1));
        linkedHashMap2.put("channelId", new j.a(3, "channelId", "TEXT", null, true, 1));
        linkedHashMap2.put("checkpoint", new j.a(0, "checkpoint", "INTEGER", null, true, 1));
        j jVar2 = new j("channel_checkpoints", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        j jVarA2 = j.b.a("channel_checkpoints", connection);
        if (!jVar2.equals(jVarA2)) {
            return new x.a(false, "channel_checkpoints(com.apple.android.music.pushclient.ChannelCheckpointEntity).\n Expected:\n" + jVar2 + "\n Found:\n" + jVarA2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("environment", new j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap3.put("sequenceNumber", new j.a(0, "sequenceNumber", "INTEGER", null, true, 1));
        j jVar3 = new j("channel_sequence", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        j jVarA3 = j.b.a("channel_sequence", connection);
        if (jVar3.equals(jVarA3)) {
            return new x.a(true, null);
        }
        return new x.a(false, "channel_sequence(com.apple.android.music.pushclient.ChannelSequenceEntity).\n Expected:\n" + jVar3 + "\n Found:\n" + jVarA3);
    }
}
