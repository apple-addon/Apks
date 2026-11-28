package Oa;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public SQLiteDatabase f14905b;

    public h(Context context) {
        this.f14904a = context;
    }

    public final SQLiteDatabase a() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabase = this.f14905b;
                if (sQLiteDatabase != null) {
                    if (sQLiteDatabase.isOpen()) {
                        return this.f14905b;
                    }
                    this.f14905b = null;
                }
                synchronized (h.class) {
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase = this.f14904a.openOrCreateDatabase("showsmoviesratings.db", 0, null);
                        sQLiteDatabaseOpenOrCreateDatabase.disableWriteAheadLogging();
                        if (sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 1) {
                            sQLiteDatabaseOpenOrCreateDatabase.close();
                            Context context = this.f14904a;
                            try {
                                InputStream inputStreamOpen = context.getAssets().open("showsmoviesratings.db");
                                FileOutputStream fileOutputStream = new FileOutputStream(context.getDatabasePath("showsmoviesratings.db"));
                                byte[] bArr = new byte[1024];
                                while (true) {
                                    int i10 = inputStreamOpen.read(bArr);
                                    if (i10 <= 0) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, i10);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                inputStreamOpen.close();
                            } catch (IOException unused) {
                            }
                            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openDatabase(this.f14904a.getDatabasePath("showsmoviesratings.db").getPath(), null, 0);
                            sQLiteDatabaseOpenOrCreateDatabase.disableWriteAheadLogging();
                            sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                        }
                        this.f14905b = sQLiteDatabaseOpenOrCreateDatabase;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                return sQLiteDatabaseOpenOrCreateDatabase;
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }
}
