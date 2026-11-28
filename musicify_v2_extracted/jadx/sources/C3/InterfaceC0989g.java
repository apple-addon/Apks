package C3;

import android.graphics.Bitmap;
import android.net.Uri;

/* JADX INFO: renamed from: C3.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0989g {
    default Zf.q<Bitmap> a(p509z3.y yVar) {
        byte[] bArr = yVar.f87179k;
        if (bArr != null) {
            return c(bArr);
        }
        Uri uri = yVar.f87181n;
        if (uri != null) {
            return b(uri);
        }
        return null;
    }

    Zf.q<Bitmap> b(Uri uri);

    Zf.q<Bitmap> c(byte[] bArr);
}
