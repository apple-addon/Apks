package p299o9;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class e extends androidx.room.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl f67105a;

    public e(com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl r3) {
            r2 = this;
            r2.f67105a = r3
            java.lang.String r3 = "b1fbb3de5661bc1d2f66d8d51d4fdb39"
            r0 = 4
            java.lang.String r1 = "b2a7fe596d5e4aba7fc9ea344ce36302"
            r2.<init>(r0, r1, r3)
            return
    }

    @Override // androidx.room.x
    public final void createAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS `CachedAudioAnalysis` (`id` TEXT NOT NULL, `json_value` TEXT NOT NULL, `source` INTEGER NOT NULL, `timestamp` INTEGER NOT NULL, `hasFades` INTEGER NOT NULL, PRIMARY KEY(`id`))"
            H1.a.j(r0, r1)
            java.lang.String r0 = "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"
            H1.a.j(r0, r1)
            java.lang.String r0 = "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'b2a7fe596d5e4aba7fc9ea344ce36302')"
            H1.a.j(r0, r1)
            return
    }

    @Override // androidx.room.x
    public final void dropAllTables(p295o5.a r1) {
            r0 = this;
            java.lang.String r0 = "connection"
            kotlin.jvm.internal.l.g(r1, r0)
            java.lang.String r0 = "DROP TABLE IF EXISTS `CachedAudioAnalysis`"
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
            com.apple.android.music.mediaapi.audioanalysis.cache.AudioAnalysisCache_Impl r1 = r1.f67105a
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
    public final androidx.room.x.a onValidateSchema(p295o5.a r13) {
            r12 = this;
            java.lang.String r12 = "connection"
            kotlin.jvm.internal.l.g(r13, r12)
            java.util.LinkedHashMap r12 = new java.util.LinkedHashMap
            r12.<init>()
            j5.j$a r0 = new j5.j$a
            r5 = 1
            r1 = 1
            java.lang.String r2 = "id"
            java.lang.String r3 = "TEXT"
            r4 = 0
            r6 = 1
            r0.<init>(r1, r2, r3, r4, r5, r6)
            java.lang.String r1 = "id"
            r12.put(r1, r0)
            j5.j$a r2 = new j5.j$a
            r7 = 1
            r3 = 0
            java.lang.String r4 = "json_value"
            java.lang.String r5 = "TEXT"
            r6 = 0
            r8 = 1
            r2.<init>(r3, r4, r5, r6, r7, r8)
            java.lang.String r0 = "json_value"
            r12.put(r0, r2)
            j5.j$a r3 = new j5.j$a
            r4 = 0
            java.lang.String r5 = "source"
            java.lang.String r6 = "INTEGER"
            r7 = 0
            r9 = 1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.lang.String r0 = "source"
            r12.put(r0, r3)
            j5.j$a r4 = new j5.j$a
            r5 = 0
            java.lang.String r6 = "timestamp"
            java.lang.String r7 = "INTEGER"
            r8 = 0
            r10 = 1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            java.lang.String r0 = "timestamp"
            r12.put(r0, r4)
            j5.j$a r5 = new j5.j$a
            r6 = 0
            java.lang.String r7 = "hasFades"
            java.lang.String r8 = "INTEGER"
            r9 = 0
            r11 = 1
            r5.<init>(r6, r7, r8, r9, r10, r11)
            java.lang.String r0 = "hasFades"
            r12.put(r0, r5)
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            j5.j r2 = new j5.j
            java.lang.String r3 = "CachedAudioAnalysis"
            r2.<init>(r3, r12, r0, r1)
            j5.j r12 = j5.j.b.a(r3, r13)
            boolean r13 = r2.equals(r12)
            if (r13 != 0) goto L99
            androidx.room.x$a r13 = new androidx.room.x$a
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CachedAudioAnalysis(com.apple.android.music.mediaapi.audioanalysis.cache.CachedAudioAnalysis).\n Expected:\n"
            r0.<init>(r1)
            r0.append(r2)
            java.lang.String r1 = "\n Found:\n"
            r0.append(r1)
            r0.append(r12)
            java.lang.String r12 = r0.toString()
            r0 = 0
            r13.<init>(r0, r12)
            return r13
        L99:
            androidx.room.x$a r12 = new androidx.room.x$a
            r13 = 1
            r0 = 0
            r12.<init>(r13, r0)
            return r12
    }
}
