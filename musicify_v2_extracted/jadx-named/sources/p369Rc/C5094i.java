package p369Rc;

import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import java.security.MessageDigest;
import p183Ic.InterfaceC2361f;
import p245Lc.InterfaceC3493b;

/* JADX INFO: renamed from: Rc.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5094i extends AbstractC5091f {

    /* JADX INFO: renamed from: b */
    public static final byte[] f17329b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(InterfaceC2361f.f7667a);

    @Override // p183Ic.InterfaceC2361f
    /* JADX INFO: renamed from: b */
    public final void mo3729b(MessageDigest messageDigest) {
        messageDigest.update(f17329b);
    }

    @Override // p369Rc.AbstractC5091f
    /* JADX INFO: renamed from: c */
    public final Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11) {
        float width;
        float height;
        Paint paint = C5082B.f17302a;
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Matrix matrix = new Matrix();
        float width2 = 0.0f;
        if (bitmap.getWidth() * i11 > bitmap.getHeight() * i10) {
            width = i11 / bitmap.getHeight();
            width2 = (i10 - (bitmap.getWidth() * width)) * 0.5f;
            height = 0.0f;
        } else {
            width = i10 / bitmap.getWidth();
            height = (i11 - (bitmap.getHeight() * width)) * 0.5f;
        }
        matrix.setScale(width, width);
        matrix.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
        Bitmap bitmapMo5418e = interfaceC3493b.mo5418e(i10, i11, bitmap.getConfig() != null ? bitmap.getConfig() : Bitmap.Config.ARGB_8888);
        bitmapMo5418e.setHasAlpha(bitmap.hasAlpha());
        C5082B.m7371a(bitmap, bitmapMo5418e, matrix);
        return bitmapMo5418e;
    }

    @Override // p183Ic.InterfaceC2361f
    public final boolean equals(Object obj) {
        return obj instanceof C5094i;
    }

    @Override // p183Ic.InterfaceC2361f
    public final int hashCode() {
        return -599754482;
    }
}
