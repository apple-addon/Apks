package Rc;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;

/* JADX INFO: renamed from: Rc.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1883c implements Ic.l<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Ic.h<Integer> f17103b = Ic.h.a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Ic.h<Bitmap.CompressFormat> f17104c = new Ic.h<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, Ic.h.f7589e);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.g f17105a;

    public C1883c(Lc.g gVar) {
        this.f17105a = gVar;
    }

    @Override // Ic.l
    public final Ic.c b(Ic.i iVar) {
        return Ic.c.TRANSFORMED;
    }

    @Override // Ic.d
    public final boolean c(Object obj, File file, Ic.i iVar) throws Throwable {
        boolean z10;
        Bitmap bitmap = (Bitmap) ((Kc.v) obj).get();
        Ic.h<Bitmap.CompressFormat> hVar = f17104c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) iVar.c(hVar);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i10 = p103ed.h.f57232a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) iVar.c(f17103b)).intValue();
        OutputStream cVar = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    Lc.g gVar = this.f17105a;
                    if (gVar != null) {
                        try {
                            cVar = new com.bumptech.glide.load.data.c(fileOutputStream, gVar);
                        } catch (IOException unused) {
                            cVar = fileOutputStream;
                            Log.isLoggable("BitmapEncoder", 3);
                            if (cVar != null) {
                                try {
                                    cVar.close();
                                } catch (IOException unused2) {
                                }
                            }
                            z10 = false;
                        } catch (Throwable th2) {
                            th = th2;
                            cVar = fileOutputStream;
                            if (cVar != null) {
                                try {
                                    cVar.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        cVar = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, cVar);
                    cVar.close();
                    try {
                        cVar.close();
                    } catch (IOException unused4) {
                    }
                    z10 = true;
                } catch (Throwable th3) {
                    throw th3;
                }
            } catch (IOException unused5) {
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Objects.toString(compressFormat);
                p103ed.l.c(bitmap);
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(iVar.c(hVar));
                bitmap.hasAlpha();
            }
            return z10;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
