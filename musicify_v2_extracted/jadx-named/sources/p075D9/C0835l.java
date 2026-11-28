package p075D9;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Trace;
import com.apple.android.medialibrary.results.SVMediaError;
import com.apple.android.mediaservices.utils.C10530b;
import com.apple.android.music.common.views.C12152p0;
import com.apple.android.music.medialibrary.actions.RemoveOfflineAvailableMLAction;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import p083Dh.InterfaceC0873e;
import p083Dh.InterfaceC0875g;
import p259M6.C3651d;
import pg.C21639a;
import pg.C21660v;
import pg.InterfaceC21642d;

/* JADX INFO: renamed from: D9.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C0835l implements InterfaceC0873e, InterfaceC21642d, InterfaceC0875g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object f2819a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2820b;

    public /* synthetic */ C0835l(RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction, boolean z10, C3651d c3651d) {
        this.f2819a = removeOfflineAvailableMLAction;
        this.f2820b = c3651d;
    }

    @Override // p083Dh.InterfaceC0873e
    public void accept(Object obj) {
        SVMediaError sVMediaError = (SVMediaError) obj;
        RemoveOfflineAvailableMLAction removeOfflineAvailableMLAction = (RemoveOfflineAvailableMLAction) this.f2819a;
        removeOfflineAvailableMLAction.getClass();
        if (sVMediaError.code() == SVMediaError.EnumC10513a.NoError) {
            removeOfflineAvailableMLAction.mo1479c();
            return;
        }
        removeOfflineAvailableMLAction.mo1477a();
        removeOfflineAvailableMLAction.m16893q(removeOfflineAvailableMLAction.f46647g, "RemoveOfflineAvailableMLAction1111 There was an error while trying to clear the item downloaded state  of an entity with type " + ((C3651d) this.f2820b).m5648c() + " and ERROR is " + sVMediaError.code());
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008f  */
    @Override // p083Dh.InterfaceC0875g
    /* JADX INFO: renamed from: apply */
    public Object mo32311apply(Object obj) throws Throwable {
        FileOutputStream fileOutputStream;
        int i10 = C12152p0.f43835d;
        C12152p0 c12152p0 = (C12152p0) this.f2819a;
        c12152p0.getClass();
        FileOutputStream fileOutputStream2 = null;
        if (!((Boolean) obj).booleanValue()) {
            return new C10530b(null);
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(c12152p0.getMeasuredWidth(), c12152p0.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
        c12152p0.draw(new Canvas(bitmapCreateBitmap));
        File file = new File(((Context) this.f2820b).getExternalFilesDir(null).getAbsolutePath() + "/" + c12152p0.getBitmapName());
        Thread.currentThread().getName();
        file.getAbsolutePath();
        try {
            fileOutputStream = new FileOutputStream(file);
            try {
                try {
                    bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    C10530b c10530b = new C10530b(file);
                    fileOutputStream.close();
                    return c10530b;
                } catch (FileNotFoundException unused) {
                    C10530b c10530b2 = new C10530b(null);
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    return c10530b2;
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

    @Override // pg.InterfaceC21642d
    /* JADX INFO: renamed from: c */
    public Object mo135c(C21660v c21660v) {
        String str = (String) this.f2819a;
        C21639a c21639a = (C21639a) this.f2820b;
        try {
            Trace.beginSection(str);
            return c21639a.f70251f.mo135c(c21660v);
        } finally {
            Trace.endSection();
        }
    }

    public /* synthetic */ C0835l(Object obj, Object obj2) {
        this.f2819a = obj;
        this.f2820b = obj2;
    }
}
