package p014Ae;

import android.os.IInterface;
import android.os.RemoteException;
import ve.InterfaceC23743a;

/* JADX INFO: renamed from: Ae.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC0131c extends IInterface {
    boolean getBooleanFlagValue(String str, boolean z10, int i10) throws RemoteException;

    int getIntFlagValue(String str, int i10, int i11) throws RemoteException;

    long getLongFlagValue(String str, long j10, int i10) throws RemoteException;

    String getStringFlagValue(String str, String str2, int i10) throws RemoteException;

    void init(InterfaceC23743a interfaceC23743a) throws RemoteException;
}
