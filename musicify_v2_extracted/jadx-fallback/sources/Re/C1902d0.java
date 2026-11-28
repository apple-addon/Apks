package Re;

/* JADX INFO: renamed from: Re.d0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C1902d0 extends com.google.android.gms.internal.measurement.AbstractC4567b0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Re.C1907e0 f17796a;

    public C1902d0(Re.C1907e0 r1, android.content.Context r2) {
            r0 = this;
            r0.f17796a = r1
            java.lang.String r1 = "google_app_measurement_local.db"
            r0.<init>(r2, r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final android.database.sqlite.SQLiteDatabase getWritableDatabase() throws android.database.sqlite.SQLiteException {
            r4 = this;
            android.database.sqlite.SQLiteDatabase r4 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L5 android.database.sqlite.SQLiteDatabaseLockedException -> L40
            return r4
        L5:
            Re.e0 r0 = r4.f17796a
            Re.m0 r1 = r0.j()
            java.lang.String r2 = "Opening the local database failed, dropping and recreating it"
            Re.o0 r1 = r1.f17991f
            r1.b(r2)
            Re.R0 r1 = r0.f18141a
            android.content.Context r1 = r1.f17583a
            java.lang.String r2 = "google_app_measurement_local.db"
            java.io.File r1 = r1.getDatabasePath(r2)
            boolean r1 = r1.delete()
            if (r1 != 0) goto L2d
            Re.m0 r1 = r0.j()
            java.lang.String r3 = "Failed to delete corrupted local db file"
            Re.o0 r1 = r1.f17991f
            r1.a(r2, r3)
        L2d:
            android.database.sqlite.SQLiteDatabase r4 = super.getWritableDatabase()     // Catch: android.database.sqlite.SQLiteException -> L32
            return r4
        L32:
            r4 = move-exception
            Re.m0 r0 = r0.j()
            java.lang.String r1 = "Failed to open local database. Events will bypass local storage"
            Re.o0 r0 = r0.f17991f
            r0.a(r4, r1)
            r4 = 0
            return r4
        L40:
            r4 = move-exception
            throw r4
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            Re.e0 r0 = r0.f17796a
            Re.m0 r0 = r0.j()
            Re.C2000x.b(r0, r1)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onDowngrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onOpen(android.database.sqlite.SQLiteDatabase r7) {
            r6 = this;
            Re.e0 r6 = r6.f17796a
            Re.m0 r0 = r6.j()
            java.lang.String[] r5 = Re.C1907e0.f17808e
            java.lang.String r2 = "messages"
            java.lang.String r3 = "create table if not exists messages ( type INTEGER NOT NULL, entry BLOB NOT NULL)"
            java.lang.String r4 = "type,entry"
            r1 = r7
            Re.C2000x.c(r0, r1, r2, r3, r4, r5)
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }
}
