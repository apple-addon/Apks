package p369Rc;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import java.io.IOException;
import java.io.InputStream;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;
import p622ed.C18268a;

/* JADX INFO: renamed from: Rc.u */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5106u implements InterfaceC2366k<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C5089d f17374a = new C5089d();

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final /* bridge */ /* synthetic */ boolean mo3734a(InputStream inputStream, C2364i c2364i) throws IOException {
        return true;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(InputStream inputStream, int i10, int i11, C2364i c2364i) throws IOException {
        return this.f17374a.mo3735b(ImageDecoder.createSource(C18268a.m24279b(inputStream)), i10, i11, c2364i);
    }
}
