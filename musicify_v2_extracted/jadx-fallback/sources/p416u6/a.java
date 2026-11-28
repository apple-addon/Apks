package p416u6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends android.database.sqlite.SQLiteOpenHelper {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f76477b = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public android.content.Context f76478a;

    public final void a() throws java.lang.Exception {
            r6 = this;
            java.lang.String r0 = "Resources.zip"
            android.content.Context r6 = r6.f76478a
            java.io.File r1 = r6.getFilesDir()
            java.lang.String r1 = r1.getAbsolutePath()
            android.content.res.AssetManager r2 = r6.getAssets()     // Catch: java.io.IOException -> L1c
            r2.toString()     // Catch: java.io.IOException -> L1c
            android.content.res.AssetManager r2 = r6.getAssets()     // Catch: java.io.IOException -> L1c
            java.io.InputStream r0 = r2.open(r0)     // Catch: java.io.IOException -> L1c
            goto L1d
        L1c:
            r0 = 0
        L1d:
            android.content.res.AssetManager r6 = r6.getAssets()
            r6.toString()
            r6 = 1024(0x400, float:1.435E-42)
            byte[] r6 = new byte[r6]
            java.io.File r2 = new java.io.File
            r2.<init>(r1)
            boolean r3 = r2.exists()
            if (r3 != 0) goto L36
            r2.mkdir()
        L36:
            java.util.zip.ZipInputStream r2 = new java.util.zip.ZipInputStream
            java.io.BufferedInputStream r3 = new java.io.BufferedInputStream
            r3.<init>(r0)
            r2.<init>(r3)
            java.util.zip.ZipEntry r0 = r2.getNextEntry()
        L44:
            if (r0 == 0) goto L88
            java.lang.String r3 = r0.getName()
            boolean r0 = r0.isDirectory()
            if (r0 == 0) goto L55
            java.util.zip.ZipEntry r0 = r2.getNextEntry()
            goto L44
        L55:
            java.io.File r0 = new java.io.File
            java.lang.StringBuilder r4 = G3.f.c(r1)
            java.lang.String r5 = java.io.File.separator
            java.lang.String r3 = J3.B.a(r4, r5, r3)
            r0.<init>(r3)
            java.io.File r3 = new java.io.File
            java.lang.String r4 = r0.getParent()
            r3.<init>(r4)
            r3.mkdirs()
            java.io.FileOutputStream r3 = new java.io.FileOutputStream
            r3.<init>(r0)
        L75:
            int r0 = r2.read(r6)
            if (r0 <= 0) goto L80
            r4 = 0
            r3.write(r6, r4, r0)
            goto L75
        L80:
            r3.close()
            java.util.zip.ZipEntry r0 = r2.getNextEntry()
            goto L44
        L88:
            r2.closeEntry()
            r2.close()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @android.annotation.TargetApi(16)
    public final void onOpen(android.database.sqlite.SQLiteDatabase r1) {
            r0 = this;
            super.onOpen(r1)
            r1.enableWriteAheadLogging()
            return
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(android.database.sqlite.SQLiteDatabase r1, int r2, int r3) {
            r0 = this;
            return
    }
}
