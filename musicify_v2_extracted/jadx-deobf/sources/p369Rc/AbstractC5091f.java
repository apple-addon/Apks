package p369Rc;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.ComponentCallbacks2C16267c;
import p025B3.C0230b;
import p183Ic.InterfaceC2368m;
import p225Kc.InterfaceC3281v;
import p245Lc.InterfaceC3493b;
import p622ed.C18279l;

/* JADX INFO: renamed from: Rc.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5091f implements InterfaceC2368m<Bitmap> {
    @Override // p183Ic.InterfaceC2368m
    /* JADX INFO: renamed from: a */
    public final InterfaceC3281v<Bitmap> mo3730a(Context context, InterfaceC3281v<Bitmap> interfaceC3281v, int i10, int i11) {
        if (!C18279l.m24296i(i10, i11)) {
            throw new IllegalArgumentException(C0230b.m479a("Cannot apply transformation on width: ", i10, " or height: ", i11, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
        }
        InterfaceC3493b interfaceC3493b = ComponentCallbacks2C16267c.m20091a(context).f53758a;
        Bitmap bitmap = interfaceC3281v.get();
        if (i10 == Integer.MIN_VALUE) {
            i10 = bitmap.getWidth();
        }
        if (i11 == Integer.MIN_VALUE) {
            i11 = bitmap.getHeight();
        }
        Bitmap bitmapMo7379c = mo7379c(interfaceC3493b, bitmap, i10, i11);
        return bitmap.equals(bitmapMo7379c) ? interfaceC3281v : C5090e.m7378d(interfaceC3493b, bitmapMo7379c);
    }

    /* JADX INFO: renamed from: c */
    public abstract Bitmap mo7379c(InterfaceC3493b interfaceC3493b, Bitmap bitmap, int i10, int i11);
}
