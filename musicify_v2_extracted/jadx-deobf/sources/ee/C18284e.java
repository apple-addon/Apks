package ee;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.cast.C16698a;
import com.google.android.gms.internal.cast.C16717c0;

/* JADX INFO: renamed from: ee.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18284e extends C16698a implements InterfaceC18286g {
    @Override // ee.InterfaceC18286g
    /* JADX INFO: renamed from: W */
    public final Bitmap mo24300W(Uri uri) throws RemoteException {
        Parcel parcelM20487s = m20487s();
        C16717c0.m20495b(parcelM20487s, uri);
        Parcel parcelM20484A = m20484A(parcelM20487s, 1);
        Bitmap bitmap = (Bitmap) C16717c0.m20494a(parcelM20484A, Bitmap.CREATOR);
        parcelM20484A.recycle();
        return bitmap;
    }
}
