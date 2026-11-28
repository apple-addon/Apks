package p369Rc;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;
import p183Ic.C2364i;
import p183Ic.InterfaceC2366k;
import p225Kc.InterfaceC3281v;

/* JADX INFO: renamed from: Rc.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5108w implements InterfaceC2366k<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a */
    public final C5099n f17377a;

    public C5108w(C5099n c5099n) {
        this.f17377a = c5099n;
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: a */
    public final boolean mo3734a(ParcelFileDescriptor parcelFileDescriptor, C2364i c2364i) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
        String str = Build.MANUFACTURER;
        return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor2.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // p183Ic.InterfaceC2366k
    /* JADX INFO: renamed from: b */
    public final InterfaceC3281v<Bitmap> mo3735b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, C2364i c2364i) throws IOException {
        C5099n c5099n = this.f17377a;
        return c5099n.m7396a(new InterfaceC5105t.c(parcelFileDescriptor, c5099n.f17354d, c5099n.f17353c), i10, i11, c2364i, C5099n.f17348k);
    }
}
