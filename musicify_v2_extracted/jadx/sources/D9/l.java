package D9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Trace;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.music.common.views.p0;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import p326pg.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class l implements Dh.e, p326pg.d, Dh.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f2817a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2818b;

    public /* synthetic */ l(RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction, boolean z10, M6.d dVar) {
        this.f2817a = removeOfflineAvailableMLAction;
        this.f2818b = dVar;
    }

    @Override // Dh.e
    public void accept(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2817a;
        removeOfflineAvailableMLAction.getClass();
        if (sVMediaError.code() == SVMediaError.a.NoError) {
            removeOfflineAvailableMLAction.c();
            return;
        }
        removeOfflineAvailableMLAction.a();
        removeOfflineAvailableMLAction.q(removeOfflineAvailableMLAction.f45406g, "RemoveOfflineAvailableMLAction1111 There was an error while trying to clear the item downloaded state  of an entity with type " + ((M6.d) this.f2818b).c() + " and ERROR is " + sVMediaError.code());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    @Override // Dh.g
    /* JADX INFO: renamed from: apply */
    public Object mo3apply(Object obj) throws Throwable {
        FileOutputStream fileOutputStream;
        int i10 = p0.f42629d;
        p0 p0Var = (p0) this.f2817a;
        p0Var.getClass();
        FileOutputStream fileOutputStream2 = null;
        if (!((Boolean) obj).booleanValue()) {
            return new com.apple.android.mediaservices.utils.b(null);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(p0Var.getMeasuredWidth(), p0Var.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        p0Var.draw(new Canvas(bitmapCreateBitmap));
        File file = new File(((Context) this.f2818b).getExternalFilesDir(null).getAbsolutePath() + "/" + p0Var.getBitmapName());
        Thread.currentThread().getName();
        file.getAbsolutePath();
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    com.apple.android.mediaservices.utils.b bVar = new com.apple.android.mediaservices.utils.b(file);
                    fileOutputStream.close();
                    return bVar;
                } catch (FileNotFoundException unused) {
                    com.apple.android.mediaservices.utils.b bVar2 = new com.apple.android.mediaservices.utils.b(null);
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return bVar2;
                }
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    fileOutputStream2.close();
                }
                throw th;
            }
        } catch (FileNotFoundException unused2) {
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
            throw th;
        }
    }

    @Override // p326pg.d
    public Object c(v vVar) {
        String str = (String) this.f2817a;
        p326pg.a aVar = (p326pg.a) this.f2818b;
        try {
            Trace.beginSection(str);
            return aVar.f68560f.c(vVar);
        } finally {
            Trace.endSection();
        }
    }

    public /* synthetic */ l(Object obj, Object obj2) {
        this.f2817a = obj;
        this.f2818b = obj2;
    }
}
