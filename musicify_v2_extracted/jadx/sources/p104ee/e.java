package p104ee;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C4352a;
import com.google.android.gms.internal.cast.C4369c0;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e extends C4352a implements g {
    @Override // p104ee.g
    public final Bitmap W(Uri uri) throws RemoteException {
        Parcel parcelS = s();
        C4369c0.b(parcelS, uri);
        Parcel parcelA = A(parcelS, 1);
        Bitmap bitmap = (Bitmap) C4369c0.a(parcelA, Bitmap.CREATOR);
        parcelA.recycle();
        return bitmap;
    }
}
