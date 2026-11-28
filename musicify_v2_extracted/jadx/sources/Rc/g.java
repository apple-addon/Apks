package Rc;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements Ic.k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f17109a;

    public g(n nVar) {
        this.f17109a = nVar;
    }

    @Override // Ic.k
    public final boolean a(ByteBuffer byteBuffer, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(ByteBuffer byteBuffer, int i10, int i11, Ic.i iVar) throws IOException {
        n nVar = this.f17109a;
        return nVar.a(new t.a(byteBuffer, nVar.f17135d, nVar.f17134c), i10, i11, iVar, n.f17130k);
    }
}
