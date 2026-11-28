package p371Re;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.internal.measurement.C17055S;
import java.util.List;

/* JADX INFO: renamed from: Re.X */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C5227X extends C17055S implements InterfaceC5217V {
    @Override // p371Re.InterfaceC5217V
    /* JADX INFO: renamed from: H2 */
    public final void mo7631H2(List<C5187O3> list) throws RemoteException {
        Parcel parcelM21268s = m21268s();
        parcelM21268s.writeTypedList(list);
        m21266M3(parcelM21268s);
    }
}
