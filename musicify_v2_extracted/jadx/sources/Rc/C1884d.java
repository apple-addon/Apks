package Rc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import java.io.IOException;

/* JADX INFO: renamed from: Rc.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1884d implements Ic.k<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.c f17106a = new Lc.c();

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(ImageDecoder.Source source, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final C1885e b(ImageDecoder.Source source, int i10, int i11, Ic.i iVar) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new Qc.a(i10, i11, iVar));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            bitmapDecodeBitmap.getWidth();
            bitmapDecodeBitmap.getHeight();
        }
        return new C1885e(this.f17106a, bitmapDecodeBitmap);
    }
}
