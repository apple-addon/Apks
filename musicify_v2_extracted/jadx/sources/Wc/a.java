package Wc;

import Ic.i;
import Kc.v;
import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements c<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap.CompressFormat f24988a = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f24989b = 100;

    @Override // Wc.c
    public final v<byte[]> b(v<Bitmap> vVar, i iVar) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        vVar.get().compress(this.f24988a, this.f24989b, byteArrayOutputStream);
        vVar.b();
        return new Sc.b(byteArrayOutputStream.toByteArray());
    }
}
