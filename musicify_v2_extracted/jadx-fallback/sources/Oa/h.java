package Oa;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public android.database.sqlite.SQLiteDatabase f14905b;

    public h(android.content.Context r1) {
            r0 = this;
            r0.<init>()
            r0.f14904a = r1
            return
    }

    public final android.database.sqlite.SQLiteDatabase a() {
            r8 = this;
            monitor-enter(r8)
            android.database.sqlite.SQLiteDatabase r0 = r8.f14905b     // Catch: java.lang.Throwable -> Lf
            r1 = 0
            if (r0 == 0) goto L15
            boolean r0 = r0.isOpen()     // Catch: java.lang.Throwable -> Lf
            if (r0 != 0) goto L11
            r8.f14905b = r1     // Catch: java.lang.Throwable -> Lf
            goto L15
        Lf:
            r0 = move-exception
            goto L7a
        L11:
            android.database.sqlite.SQLiteDatabase r0 = r8.f14905b     // Catch: java.lang.Throwable -> Lf
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lf
            return r0
        L15:
            java.lang.Class<Oa.h> r0 = Oa.h.class
            monitor-enter(r0)     // Catch: java.lang.Throwable -> Lf
            android.content.Context r2 = r8.f14904a     // Catch: java.lang.Throwable -> L71
            java.lang.String r3 = "showsmoviesratings.db"
            r4 = 0
            android.database.sqlite.SQLiteDatabase r2 = r2.openOrCreateDatabase(r3, r4, r1)     // Catch: java.lang.Throwable -> L71
            r2.disableWriteAheadLogging()     // Catch: java.lang.Throwable -> L71
            int r3 = r2.getVersion()     // Catch: java.lang.Throwable -> L71
            r5 = 1
            if (r3 == r5) goto L73
            r2.close()     // Catch: java.lang.Throwable -> L71
            android.content.Context r2 = r8.f14904a     // Catch: java.lang.Throwable -> L71
            java.lang.String r3 = "showsmoviesratings.db"
            android.content.res.AssetManager r6 = r2.getAssets()     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            java.io.InputStream r6 = r6.open(r3)     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            java.io.File r2 = r2.getDatabasePath(r3)     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            r7.<init>(r2)     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
        L47:
            int r3 = r6.read(r2)     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            if (r3 <= 0) goto L51
            r7.write(r2, r4, r3)     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            goto L47
        L51:
            r7.flush()     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            r7.close()     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
            r6.close()     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L71
        L5a:
            android.content.Context r2 = r8.f14904a     // Catch: java.lang.Throwable -> L71
            java.lang.String r3 = "showsmoviesratings.db"
            java.io.File r2 = r2.getDatabasePath(r3)     // Catch: java.lang.Throwable -> L71
            java.lang.String r2 = r2.getPath()     // Catch: java.lang.Throwable -> L71
            android.database.sqlite.SQLiteDatabase r2 = android.database.sqlite.SQLiteDatabase.openDatabase(r2, r1, r4)     // Catch: java.lang.Throwable -> L71
            r2.disableWriteAheadLogging()     // Catch: java.lang.Throwable -> L71
            r2.setVersion(r5)     // Catch: java.lang.Throwable -> L71
            goto L73
        L71:
            r1 = move-exception
            goto L78
        L73:
            r8.f14905b = r2     // Catch: java.lang.Throwable -> L71
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L71
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lf
            return r2
        L78:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L71
            throw r1     // Catch: java.lang.Throwable -> Lf
        L7a:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lf
            throw r0
    }
}
