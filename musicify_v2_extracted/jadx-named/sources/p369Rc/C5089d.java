package p369Rc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p245Lc.C3494c;
import p348Qc.C4784a;

/* JADX INFO: renamed from: Rc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5089d implements InterfaceC2366k<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C3494c f17324a = new C3494c();

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(ImageDecoder.Source source, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C5090e mo3735b(ImageDecoder.Source source, int i10, int i11, C2364i c2364i) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new C4784a(i10, i11, c2364i));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new C5090e(this.f17324a, bitmapDecodeBitmap);
    }
}
