package Re;

import android.os.Bundle;
import android.os.IInterface;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface U extends IInterface {
    void B0(long j10, String str, String str2, String str3) throws RemoteException;

    List<O3> C(k4 k4Var, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: C, reason: collision with other method in class */
    void mo6C(k4 k4Var, Bundle bundle) throws RemoteException;

    void C2(G g10, k4 k4Var) throws RemoteException;

    List<C1926i> E0(String str, String str2, String str3) throws RemoteException;

    List<i4> E3(String str, String str2, boolean z10, k4 k4Var) throws RemoteException;

    void G3(k4 k4Var, U3 u9, InterfaceC1887a0 interfaceC1887a0) throws RemoteException;

    void J(k4 k4Var, C1916g c1916g) throws RemoteException;

    List<C1926i> J3(String str, String str2, k4 k4Var) throws RemoteException;

    void K2(k4 k4Var) throws RemoteException;

    void K3(k4 k4Var) throws RemoteException;

    C1946m L0(k4 k4Var) throws RemoteException;

    void M0(i4 i4Var, k4 k4Var) throws RemoteException;

    void Q(k4 k4Var) throws RemoteException;

    void V2(k4 k4Var) throws RemoteException;

    List<i4> b0(String str, String str2, String str3, boolean z10) throws RemoteException;

    void k3(k4 k4Var) throws RemoteException;

    void l0(k4 k4Var) throws RemoteException;

    byte[] m3(G g10, String str) throws RemoteException;

    void o2(C1926i c1926i, k4 k4Var) throws RemoteException;

    void r3(k4 k4Var) throws RemoteException;

    String x0(k4 k4Var) throws RemoteException;

    void y1(k4 k4Var, Bundle bundle, V v9) throws RemoteException;
}
