package p319p9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.cache.MediaApiCache_Impl f68192a;

    public j(com.apple.android.music.mediaapi.cache.MediaApiCache_Impl r3) {
            r2 = this;
            r2.f68192a = r3
            java.lang.String r3 = "42b610f1f5587bba8be0c92991b3219a"
            r0 = 5
            java.lang.String r1 = "eac697c005f5bee97e6bf50de12f65db"
            r2.<init>(r0, r1, r3)
            return
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `cached_entity` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `data` TEXT, `dataSize` INTEGER, `customPath` TEXT, PRIMARY KEY(`id`, `type`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_cached_entity_customPath` ON `cached_entity` (`customPath`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `cached_recommendation` (`id` TEXT NOT NULL, `type` TEXT NOT NULL, `parentId` TEXT NOT NULL, `index` INTEGER NOT NULL, `urlParamsHash` INTEGER NOT NULL, `expiration` INTEGER, `parentExpiration` INTEGER, `parentMeta` TEXT, `data` TEXT, `dataSize` INTEGER, PRIMARY KEY(`id`, `type`, `parentId`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE INDEX IF NOT EXISTS `index_cached_recommendation_parentId` ON `cached_recommendation` (`parentId`)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'eac697c005f5bee97e6bf50de12f65db')"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS `cached_entity`"
            H1.a.j(r0, r1)
            java.lang.String r0 = "DROP TABLE IF EXISTS `cached_recommendation`"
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
            com.apple.android.music.mediaapi.cache.MediaApiCache_Impl r1 = r1.f68192a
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
    public final androidx.room.x.a onValidateSchema(p295o5.a r24) {
            r23 = this;
            r0 = r24
            java.lang.String r1 = "connection"
            kotlin.jvm.internal.l.g(r0, r1)
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r2 = new j5.j$a
            r7 = 1
            r3 = 1
            java.lang.String r4 = "id"
            java.lang.String r5 = "TEXT"
            r6 = 0
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r3 = "id"
            r1.put(r3, r2)
            j5.j$a r4 = new j5.j$a
            r9 = 1
            r5 = 2
            java.lang.String r6 = "type"
            java.lang.String r7 = "TEXT"
            r8 = 0
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r2 = "type"
            r1.put(r2, r4)
            j5.j$a r5 = new j5.j$a
            r6 = 0
            java.lang.String r7 = "urlParamsHash"
            java.lang.String r8 = "INTEGER"
            r9 = 0
            r11 = 1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.String r4 = "urlParamsHash"
            r1.put(r4, r5)
            j5.j$a r6 = new j5.j$a
            r11 = 0
            r7 = 0
            java.lang.String r8 = "expiration"
            java.lang.String r9 = "INTEGER"
            r10 = 0
            r12 = 1
            r6.<init>(r7, r8, r9, r10, r11, r12)
            java.lang.String r5 = "expiration"
            r1.put(r5, r6)
            j5.j$a r7 = new j5.j$a
            r12 = 0
            r8 = 0
            java.lang.String r9 = "data"
            java.lang.String r10 = "TEXT"
            r11 = 0
            r13 = 1
            r7.<init>(r8, r9, r10, r11, r12, r13)
            java.lang.String r6 = "data"
            r1.put(r6, r7)
            j5.j$a r8 = new j5.j$a
            r13 = 0
            r9 = 0
            java.lang.String r10 = "dataSize"
            java.lang.String r11 = "INTEGER"
            r12 = 0
            r14 = 1
            r8.<init>(r9, r10, r11, r12, r13, r14)
            java.lang.String r7 = "dataSize"
            r1.put(r7, r8)
            j5.j$a r9 = new j5.j$a
            r14 = 0
            r10 = 0
            java.lang.String r11 = "customPath"
            java.lang.String r12 = "TEXT"
            r13 = 0
            r15 = 1
            r9.<init>(r10, r11, r12, r13, r14, r15)
            java.lang.String r8 = "customPath"
            r1.put(r8, r9)
            java.util.LinkedHashSet r9 = new java.util.LinkedHashSet
            r9.<init>()
            java.util.LinkedHashSet r10 = new java.util.LinkedHashSet
            r10.<init>()
            j5.j$d r11 = new j5.j$d
            java.util.List r8 = Bd.c.l(r8)
            java.lang.String r12 = "ASC"
            java.util.List r13 = Bd.c.l(r12)
            java.lang.String r14 = "index_cached_entity_customPath"
            r15 = 0
            r11.<init>(r14, r15, r8, r13)
            r10.add(r11)
            j5.j r8 = new j5.j
            java.lang.String r11 = "cached_entity"
            r8.<init>(r11, r1, r9, r10)
            j5.j r1 = j5.j.b.a(r11, r0)
            boolean r9 = r8.equals(r1)
            java.lang.String r10 = "\n Found:\n"
            if (r9 != 0) goto Ld5
            androidx.room.x$a r0 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "cached_entity(com.apple.android.music.mediaapi.cache.CachedEntity).\n Expected:\n"
            r2.<init>(r3)
            r2.append(r8)
            r2.append(r10)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r15, r1)
            return r0
        Ld5:
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            j5.j$a r16 = new j5.j$a
            r21 = 1
            r17 = 1
            java.lang.String r18 = "id"
            java.lang.String r19 = "TEXT"
            r20 = 0
            r22 = 1
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r8 = r16
            r1.put(r3, r8)
            j5.j$a r16 = new j5.j$a
            r17 = 2
            java.lang.String r18 = "type"
            java.lang.String r19 = "TEXT"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r3 = r16
            r1.put(r2, r3)
            j5.j$a r16 = new j5.j$a
            r17 = 3
            java.lang.String r18 = "parentId"
            java.lang.String r19 = "TEXT"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r3 = "parentId"
            r1.put(r3, r2)
            j5.j$a r16 = new j5.j$a
            r17 = 0
            java.lang.String r18 = "index"
            java.lang.String r19 = "INTEGER"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r8 = "index"
            r1.put(r8, r2)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "urlParamsHash"
            java.lang.String r19 = "INTEGER"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            r1.put(r4, r2)
            j5.j$a r16 = new j5.j$a
            r21 = 0
            java.lang.String r18 = "expiration"
            java.lang.String r19 = "INTEGER"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            r1.put(r5, r2)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "parentExpiration"
            java.lang.String r19 = "INTEGER"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r4 = "parentExpiration"
            r1.put(r4, r2)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "parentMeta"
            java.lang.String r19 = "TEXT"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            java.lang.String r4 = "parentMeta"
            r1.put(r4, r2)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "data"
            java.lang.String r19 = "TEXT"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            r1.put(r6, r2)
            j5.j$a r16 = new j5.j$a
            java.lang.String r18 = "dataSize"
            java.lang.String r19 = "INTEGER"
            r16.<init>(r17, r18, r19, r20, r21, r22)
            r2 = r16
            r1.put(r7, r2)
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            java.util.LinkedHashSet r4 = new java.util.LinkedHashSet
            r4.<init>()
            j5.j$d r5 = new j5.j$d
            java.util.List r3 = Bd.c.l(r3)
            java.util.List r6 = Bd.c.l(r12)
            java.lang.String r7 = "index_cached_recommendation_parentId"
            r5.<init>(r7, r15, r3, r6)
            r4.add(r5)
            j5.j r3 = new j5.j
            java.lang.String r5 = "cached_recommendation"
            r3.<init>(r5, r1, r2, r4)
            j5.j r0 = j5.j.b.a(r5, r0)
            boolean r1 = r3.equals(r0)
            if (r1 != 0) goto L1c5
            androidx.room.x$a r1 = new androidx.room.x$a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "cached_recommendation(com.apple.android.music.mediaapi.cache.CachedRecommendation).\n Expected:\n"
            r2.<init>(r4)
            r2.append(r3)
            r2.append(r10)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r15, r0)
            return r1
        L1c5:
            androidx.room.x$a r0 = new androidx.room.x$a
            r1 = 1
            r2 = 0
            r0.<init>(r1, r2)
            return r0
    }
}
