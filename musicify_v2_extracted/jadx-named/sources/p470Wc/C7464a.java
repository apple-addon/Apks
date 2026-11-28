package p470Wc;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;
import p183Ic.C2364i;
import p225Kc.InterfaceC3281v;
import p390Sc.C6193b;

/* JADX INFO: renamed from: Wc.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7464a implements InterfaceC7466c<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a */
    public final Bitmap.CompressFormat f25323a = Bitmap.CompressFormat.JPEG;

    /* JADX INFO: renamed from: b */
    public final int f25324b = 100;

    @Override // p470Wc.InterfaceC7466c
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<byte[]> mo2675b(InterfaceC3281v<Bitmap> interfaceC3281v, C2364i c2364i) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        interfaceC3281v.get().compress(this.f25323a, this.f25324b, byteArrayOutputStream);
        interfaceC3281v.mo5162b();
        return new C6193b(byteArrayOutputStream.toByteArray());
    }
}
