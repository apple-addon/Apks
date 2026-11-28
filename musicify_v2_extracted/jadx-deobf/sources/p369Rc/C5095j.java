package p369Rc;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5095j extends AbstractC5091f {

    /* JADX INFO: renamed from: b */
    public static final byte[] f17330b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(InterfaceC2361f.f7667a);

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(f17330b);
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        Paint paint = C5082B.f17302a;
        if (bitmap.getWidth() > i10 || bitmap.getHeight() > i11) {
            Log.isLoggable("TransformationUtils", 2);
            return C5082B.m7372b(interfaceC3493b, bitmap, i10, i11);
        }
        Log.isLoggable("TransformationUtils", 2);
        return bitmap;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        return obj instanceof C5095j;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return -670243078;
    }
}
