package Rc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class h implements Ic.k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1884d f17110a = new C1884d();

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(ByteBuffer byteBuffer, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, Ic.i iVar) throws IOException {
        return this.f17110a.b(ImageDecoder.createSource(byteBuffer), i10, i11, iVar);
    }
}
