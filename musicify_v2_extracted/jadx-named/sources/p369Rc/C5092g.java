package p369Rc;

import android.graphics.Bitmap;
import java.io.IOException;
import java.nio.ByteBuffer;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Rc.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5092g implements InterfaceC2366k<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C5099n f17327a;

    public C5092g(C5099n c5099n) {
        this.f17327a = c5099n;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(ByteBuffer byteBuffer, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(ByteBuffer byteBuffer, int i10, int i11, C2364i c2364i) throws IOException {
        C5099n c5099n = this.f17327a;
        return c5099n.m7396a(new InterfaceC5105t.a(byteBuffer, c5099n.f17354d, c5099n.f17353c), i10, i11, c2364i, C5099n.f17348k);
    }
}
