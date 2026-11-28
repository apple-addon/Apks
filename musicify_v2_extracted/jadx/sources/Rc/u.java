package Rc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Ic.k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1884d f17155a = new C1884d();

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(InputStream inputStream, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(InputStream inputStream, int i10, int i11, Ic.i iVar) throws IOException {
        return this.f17155a.b(ImageDecoder.createSource(p103ed.a.b(inputStream)), i10, i11, iVar);
    }
}
