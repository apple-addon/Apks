package Le;

import android.location.Location;
import android.os.IInterface;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface h extends IInterface {
    void A1(s sVar) throws RemoteException;

    void U0(z zVar) throws RemoteException;

    @Deprecated
    Location l() throws RemoteException;

    Location w0(String str) throws RemoteException;
}
