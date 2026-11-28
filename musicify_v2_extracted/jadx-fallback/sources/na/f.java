package na;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.pushclient.ChannelDatabase_Impl f65802a;

    public f(com.apple.android.music.pushclient.ChannelDatabase_Impl r3) {
            r2 = this;
            r2.f65802a = r3
            java.lang.String r3 = "56546d9a9b5d52dcbfd17bc6b2fc083d"
            r0 = 1
            java.lang.String r1 = "1915644011ed8ac1143f9ba028397784"
            r2.<init>(r0, r1, r3)
            return
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `channel_subscriptions` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `replayCount` INTEGER, PRIMARY KEY(`environment`, `appId`, `channelId`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `channel_checkpoints` (`environment` TEXT NOT NULL, `appId` TEXT NOT NULL, `channelId` TEXT NOT NULL, `checkpoint` INTEGER NOT NULL, PRIMARY KEY(`environment`, `appId`, `channelId`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `channel_sequence` (`environment` TEXT NOT NULL, `sequenceNumber` INTEGER NOT NULL, PRIMARY KEY(`environment`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1915644011ed8ac1143f9ba028397784')"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS `channel_subscriptions`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `channel_checkpoints`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `channel_sequence`"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void onCreate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.room.x
    public final void onOpen(p295o5.a r2) {
            r1 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r2, r0)
            com.apple.android.music.pushclient.ChannelDatabase_Impl r1 = r1.f65802a
            r1.internalInitInvalidationTracker(r2)
            return
    }

    @Override // androidx.room.x
    public final void onPostMigrate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            return
    }

    @Override // androidx.room.x
    public final void onPreMigrate(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            p423ue.a.g(r1)
            return
    }

    @Override // androidx.room.x
    public final androidx.room.x.a onValidateSchema(p295o5.a r20) {
            r19 = this;
            r0 = r20
            java.lang.String r1 = "connection"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r2 = new j5.j$a
            r7 = 1
            r3 = 1
            java.lang.String r4 = "environment"
            java.lang.String r5 = "TEXT"
            r6 = 0
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "environment"
            r1.put(r3, r2)
            j5.j$a r4 = new j5.j$a
            r9 = 1
            r5 = 2
            java.lang.String r6 = "appId"
            java.lang.String r7 = "TEXT"
            r8 = 0
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r2 = "appId"
            r1.put(r2, r4)
            j5.j$a r5 = new j5.j$a
            r6 = 3
            java.lang.String r7 = "channelId"
            java.lang.String r8 = "TEXT"
            r9 = 0
            r11 = 1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.String r4 = "channelId"
            r1.put(r4, r5)
            j5.j$a r6 = new j5.j$a
            r11 = 0
            r7 = 0
            java.lang.String r8 = "replayCount"
            java.lang.String r9 = "INTEGER"
            r10 = 0
            r12 = 1
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.lang.String r5 = "replayCount"
            r1.put(r5, r6)
            java.util.LinkedHashSet r5 = new java.util.LinkedHashSet
            r5.<init>()
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            j5.j r7 = new j5.j
            java.lang.String r8 = "channel_subscriptions"
            r7.<init>(r8, r1, r5, r6)
            j5.j r1 = j5.j.b.a(r8, r0)
            boolean r5 = r7.equals(r1)
            java.lang.String r6 = "\n Found:\n"
            r8 = 0
            if (r5 != 0) goto L8b
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "channel_subscriptions(com.apple.android.music.pushclient.ChannelSubscriptionEntity).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r7)
            r2.append(r6)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r8, r1)
            return r0
        L8b:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r9 = new j5.j$a
            r14 = 1
            r10 = 1
            java.lang.String r11 = "environment"
            java.lang.String r12 = "TEXT"
            r13 = 0
            r15 = 1
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r1.put(r3, r9)
            j5.j$a r10 = new j5.j$a
            r11 = 2
            java.lang.String r12 = "appId"
            java.lang.String r13 = "TEXT"
            r14 = 0
            r16 = 1
            r10.<init>(r11, r12, r13, r14, r15, r16)
            r1.put(r2, r10)
            j5.j$a r11 = new j5.j$a
            r12 = 3
            java.lang.String r13 = "channelId"
            java.lang.String r14 = "TEXT"
            r15 = 0
            r17 = 1
            r11.<init>(r12, r13, r14, r15, r16, r17)
            r1.put(r4, r11)
            j5.j$a r12 = new j5.j$a
            r13 = 0
            java.lang.String r14 = "checkpoint"
            java.lang.String r15 = "INTEGER"
            r16 = 0
            r18 = 1
            r12.<init>(r13, r14, r15, r16, r17, r18)
            java.lang.String r2 = "checkpoint"
            r1.put(r2, r12)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j r5 = new j5.j
            java.lang.String r7 = "channel_checkpoints"
            r5.<init>(r7, r1, r2, r4)
            j5.j r1 = j5.j.b.a(r7, r0)
            boolean r2 = r5.equals(r1)
            if (r2 != 0) goto L108
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "channel_checkpoints(com.apple.android.music.pushclient.ChannelCheckpointEntity).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r5)
            r2.append(r6)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r8, r1)
            return r0
        L108:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r9 = new j5.j$a
            r14 = 1
            r10 = 1
            java.lang.String r11 = "environment"
            java.lang.String r12 = "TEXT"
            r13 = 0
            r15 = 1
            r9.<init>(r10, r11, r12, r13, r14, r15)
            r1.put(r3, r9)
            j5.j$a r10 = new j5.j$a
            r11 = 0
            java.lang.String r12 = "sequenceNumber"
            java.lang.String r13 = "INTEGER"
            r14 = 0
            r16 = 1
            r10.<init>(r11, r12, r13, r14, r15, r16)
            java.lang.String r2 = "sequenceNumber"
            r1.put(r2, r10)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            j5.j r4 = new j5.j
            java.lang.String r5 = "channel_sequence"
            r4.<init>(r5, r1, r2, r3)
            j5.j r0 = j5.j.b.a(r5, r0)
            boolean r1 = r4.equals(r0)
            if (r1 != 0) goto L164
            androidx.room.x$a r1 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "channel_sequence(com.apple.android.music.pushclient.ChannelSequenceEntity).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r4)
            r2.append(r6)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r8, r0)
            return r1
        L164:
            androidx.room.x$a r0 = new androidx.room.x$a
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }
}
