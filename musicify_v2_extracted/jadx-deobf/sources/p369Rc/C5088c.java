package p369Rc;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.data.C16284c;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Objects;
import p183Ic.C2363h;
import p183Ic.C2364i;
import p183Ic.EnumC2358c;
import p183Ic.InterfaceC2367l;
import p225Kc.InterfaceC3281v;
import p245Lc.C3498g;
import p622ed.C18275h;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5088c implements InterfaceC2367l<Bitmap> {

    /* JADX INFO: renamed from: b */
    public static final C2363h<Integer> f17321b = C2363h.m3731a(90, "com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality");

    /* JADX INFO: renamed from: c */
    public static final C2363h<Bitmap.CompressFormat> f17322c = new C2363h<>("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat", null, C2363h.f7669e);

    /* JADX INFO: renamed from: a */
    public final C3498g f17323a;

    public C5088c(C3498g c3498g) {
        this.f17323a = c3498g;
    }

    @Override // p183Ic.InterfaceC2367l
    /* JADX INFO: renamed from: b */
    public final EnumC2358c mo2929b(C2364i c2364i) {
        return EnumC2358c.TRANSFORMED;
    }

    @Override // p183Ic.InterfaceC2359d
    /* JADX INFO: renamed from: c */
    public final boolean mo1546c(Object obj, File file, C2364i c2364i) throws Throwable {
        boolean z10;
        Bitmap bitmap = (Bitmap) ((InterfaceC3281v) obj).get();
        C2363h<Bitmap.CompressFormat> c2363h = f17322c;
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) c2364i.m3733c(c2363h);
        if (compressFormat == null) {
            compressFormat = bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
        }
        bitmap.getWidth();
        bitmap.getHeight();
        int i10 = C18275h.f58749a;
        SystemClock.elapsedRealtimeNanos();
        int iIntValue = ((Integer) c2364i.m3733c(f17321b)).intValue();
        OutputStream c16284c = null;
        try {
            try {
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    C3498g c3498g = this.f17323a;
                    if (c3498g != null) {
                        try {
                            c16284c = new C16284c(fileOutputStream, c3498g);
                        } catch (IOException unused) {
                            c16284c = fileOutputStream;
                            Log.isLoggable("BitmapEncoder", 3);
                            if (c16284c != null) {
                                try {
                                    c16284c.close();
                                } catch (IOException unused2) {
                                }
                            }
                            z10 = false;
                        } catch (Throwable th2) {
                            th = th2;
                            c16284c = fileOutputStream;
                            if (c16284c != null) {
                                try {
                                    c16284c.close();
                                } catch (IOException unused3) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        c16284c = fileOutputStream;
                    }
                    bitmap.compress(compressFormat, iIntValue, c16284c);
                    c16284c.close();
                    try {
                        c16284c.close();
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
                C18279l.m24290c(bitmap);
                SystemClock.elapsedRealtimeNanos();
                Objects.toString(c2364i.m3733c(c2363h));
                bitmap.hasAlpha();
            }
            return z10;
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
