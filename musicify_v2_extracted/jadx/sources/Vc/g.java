package Vc;

import Ic.k;
import Kc.v;
import Rc.C1885e;
import android.graphics.Bitmap;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g implements k<Gc.a, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Lc.b f24152a;

    public g(Lc.b bVar) {
        this.f24152a = bVar;
    }

    @Override // Ic.k
    public final /* bridge */ /* synthetic */ boolean a(Gc.a aVar, Ic.i iVar) throws IOException {
        return true;
    }

    @Override // Ic.k
    public final v<Bitmap> b(Gc.a aVar, int i10, int i11, Ic.i iVar) throws IOException {
        return C1885e.d(this.f24152a, aVar.a());
    }
}
