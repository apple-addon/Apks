package na;

import androidx.room.AbstractC9505x;
import com.apple.android.music.pushclient.ChannelDatabase_Impl;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.C19981l;
import p152H1.C1865a;
import p707j5.C19311j;
import p790o5.InterfaceC21050a;
import p899ue.C23512a;

/* JADX INFO: renamed from: na.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20776f extends AbstractC9505x {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ChannelDatabase_Impl f67458a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20776f(ChannelDatabase_Impl channelDatabase_Impl) {
        super(1, "1915644011ed8ac1143f9ba028397784", "56546d9a9b5d52dcbfd17bc6b2fc083d");
        this.f67458a = channelDatabase_Impl;
    }

    @Override // androidx.room.AbstractC9505x
    public final void createAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `channel_subscriptions` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `replayCount` INTEGER, PRIMARY KEY(`environment`, `appId`, `channelId`))", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `channel_checkpoints` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `checkpoint` INTEGER NOT NULL, PRIMARY KEY(`environment`, `appId`, `channelId`))", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS `channel_sequence` (`environment` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, PRIMARY KEY(`environment`))", connection);
        C1865a.m3094j("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)", connection);
        C1865a.m3094j("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1915644011ed8ac1143f9ba028397784')", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void dropAllTables(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
        C1865a.m3094j("DROP TABLE IF EXISTS `channel_subscriptions`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `channel_checkpoints`", connection);
        C1865a.m3094j("DROP TABLE IF EXISTS `channel_sequence`", connection);
    }

    @Override // androidx.room.AbstractC9505x
    public final void onCreate(InterfaceC21050a connection) {
        C19981l.m26525g(connection, "connection");
    }

    @Override // androidx.room.AbstractC9505x
    public final void onOpen(InterfaceC21050a connection) throws Exception {
        C19981l.m26525g(connection, "connection");
        this.f67458a.internalInitInvalidationTracker(connection);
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
        linkedHashMap.put("environment", new C19311j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap.put("appId", new C19311j.a(2, "appId", "TEXT", null, true, 1));
        linkedHashMap.put("channelId", new C19311j.a(3, "channelId", "TEXT", null, true, 1));
        linkedHashMap.put("replayCount", new C19311j.a(0, "replayCount", "INTEGER", null, false, 1));
        C19311j c19311j = new C19311j("channel_subscriptions", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
        C19311j c19311jM25641a = C19311j.b.m25641a("channel_subscriptions", connection);
        if (!c19311j.equals(c19311jM25641a)) {
            return new AbstractC9505x.a(false, "channel_subscriptions(com.apple.android.music.pushclient.ChannelSubscriptionEntity).\n Expected:\n" + c19311j + "\n Found:\n" + c19311jM25641a);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("environment", new C19311j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap2.put("appId", new C19311j.a(2, "appId", "TEXT", null, true, 1));
        linkedHashMap2.put("channelId", new C19311j.a(3, "channelId", "TEXT", null, true, 1));
        linkedHashMap2.put("checkpoint", new C19311j.a(0, "checkpoint", "INTEGER", null, true, 1));
        C19311j c19311j2 = new C19311j("channel_checkpoints", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
        C19311j c19311jM25641a2 = C19311j.b.m25641a("channel_checkpoints", connection);
        if (!c19311j2.equals(c19311jM25641a2)) {
            return new AbstractC9505x.a(false, "channel_checkpoints(com.apple.android.music.pushclient.ChannelCheckpointEntity).\n Expected:\n" + c19311j2 + "\n Found:\n" + c19311jM25641a2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        linkedHashMap3.put("environment", new C19311j.a(1, "environment", "TEXT", null, true, 1));
        linkedHashMap3.put("sequenceNumber", new C19311j.a(0, "sequenceNumber", "INTEGER", null, true, 1));
        C19311j c19311j3 = new C19311j("channel_sequence", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
        C19311j c19311jM25641a3 = C19311j.b.m25641a("channel_sequence", connection);
        if (c19311j3.equals(c19311jM25641a3)) {
            return new AbstractC9505x.a(true, null);
        }
        return new AbstractC9505x.a(false, "channel_sequence(com.apple.android.music.pushclient.ChannelSequenceEntity).\n Expected:\n" + c19311j3 + "\n Found:\n" + c19311jM25641a3);
    }
}
