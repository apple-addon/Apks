package p893u6;

import android.annotation.TargetApi;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import p133G3.C1491f;
import p195J3.C2446B;

/* JADX INFO: renamed from: u6.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23422a extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f78225b = 0;

    /* JADX INFO: renamed from: a */
    public Context f78226a;

    /* JADX INFO: renamed from: a */
    public final void m29717a() throws Exception {
        InputStream inputStreamOpen;
        Context context = this.f78226a;
        String absolutePath = context.getFilesDir().getAbsolutePath();
        try {
            context.getAssets().toString();
            inputStreamOpen = context.getAssets().open("Resources.zip");
        } catch (IOException unused) {
            inputStreamOpen = null;
        }
        context.getAssets().toString();
        byte[] bArr = new byte[1024];
        File file = new File(absolutePath);
        if (!file.exists()) {
            file.mkdir();
        }
        ZipInputStream zipInputStream = new ZipInputStream(new BufferedInputStream(inputStreamOpen));
        ZipEntry nextEntry = zipInputStream.getNextEntry();
        while (nextEntry != null) {
            String name = nextEntry.getName();
            if (nextEntry.isDirectory()) {
                nextEntry = zipInputStream.getNextEntry();
            } else {
                File file2 = new File(C2446B.m3847a(C1491f.m2562c(absolutePath), File.separator, name));
                new File(file2.getParent()).mkdirs();
                FileOutputStream fileOutputStream = new FileOutputStream(file2);
                while (true) {
                    int i10 = zipInputStream.read(bArr);
                    if (i10 <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i10);
                    }
                }
                fileOutputStream.close();
                nextEntry = zipInputStream.getNextEntry();
            }
        }
        zipInputStream.closeEntry();
        zipInputStream.close();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    @TargetApi(16)
    public final void onOpen(SQLiteDatabase sQLiteDatabase) {
        super.onOpen(sQLiteDatabase);
        sQLiteDatabase.enableWriteAheadLogging();
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onCreate(SQLiteDatabase sQLiteDatabase) {
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public final void onUpgrade(SQLiteDatabase sQLiteDatabase, int i10, int i11) {
    }
}
