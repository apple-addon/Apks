package p304Oa;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: Oa.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4431h {

    /* JADX INFO: renamed from: a */
    public final Context f15093a;

    /* JADX INFO: renamed from: b */
    public SQLiteDatabase f15094b;

    public C4431h(Context context) {
        this.f15093a = context;
    }

    /* JADX INFO: renamed from: a */
    public final SQLiteDatabase m6749a() {
        SQLiteDatabase sQLiteDatabaseOpenOrCreateDatabase;
        synchronized (this) {
            try {
                SQLiteDatabase sQLiteDatabase = this.f15094b;
                if (sQLiteDatabase != null) {
                    if (sQLiteDatabase.isOpen()) {
                        return this.f15094b;
                    }
                    this.f15094b = null;
                }
                synchronized (C4431h.class) {
                    try {
                        sQLiteDatabaseOpenOrCreateDatabase = this.f15093a.openOrCreateDatabase("showsmoviesratings.db", 0, null);
                        sQLiteDatabaseOpenOrCreateDatabase.disableWriteAheadLogging();
                        if (sQLiteDatabaseOpenOrCreateDatabase.getVersion() != 1) {
                            sQLiteDatabaseOpenOrCreateDatabase.close();
                            Context context = this.f15093a;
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
                            sQLiteDatabaseOpenOrCreateDatabase = SQLiteDatabase.openDatabase(this.f15093a.getDatabasePath("showsmoviesratings.db").getPath(), null, 0);
                            sQLiteDatabaseOpenOrCreateDatabase.disableWriteAheadLogging();
                            sQLiteDatabaseOpenOrCreateDatabase.setVersion(1);
                        }
                        this.f15094b = sQLiteDatabaseOpenOrCreateDatabase;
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
