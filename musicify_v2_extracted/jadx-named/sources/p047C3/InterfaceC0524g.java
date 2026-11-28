package p047C3;

import android.graphics.Bitmap;
import android.net.Uri;
import p533Zf.InterfaceFutureC8297q;
import p987z3.C25746y;

/* JADX INFO: renamed from: C3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0524g {
    /* JADX INFO: renamed from: a */
    default InterfaceFutureC8297q<Bitmap> mo1016a(C25746y c25746y) {
        byte[] bArr = c25746y.f89120k;
        if (bArr != null) {
            return mo1018c(bArr);
        }
        Uri uri = c25746y.f89123n;
        if (uri != null) {
            return mo1017b(uri);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    InterfaceFutureC8297q<Bitmap> mo1017b(Uri uri);

    /* JADX INFO: renamed from: c */
    InterfaceFutureC8297q<Bitmap> mo1018c(byte[] bArr);
}
