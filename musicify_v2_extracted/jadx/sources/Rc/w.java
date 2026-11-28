package Rc;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w implements Ic.k<ParcelFileDescriptor, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f17158a;

    public w(n nVar) {
        this.f17158a = nVar;
    }

    @Override // Ic.k
    public final boolean a(ParcelFileDescriptor parcelFileDescriptor, Ic.i iVar) throws IOException {
        ParcelFileDescriptor parcelFileDescriptor2 = parcelFileDescriptor;
        String str = Build.MANUFACTURER;
        return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor2.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
    }

    @Override // Ic.k
    public final Kc.v<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i10, int i11, Ic.i iVar) throws IOException {
        n nVar = this.f17158a;
        return nVar.a(new t.c(parcelFileDescriptor, nVar.f17135d, nVar.f17134c), i10, i11, iVar, n.f17130k);
    }
}
