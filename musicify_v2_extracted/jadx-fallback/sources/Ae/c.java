package Ae;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface c extends android.os.IInterface {
    boolean getBooleanFlagValue(java.lang.String r1, boolean r2, int r3) throws android.os.RemoteException;

    int getIntFlagValue(java.lang.String r1, int r2, int r3) throws android.os.RemoteException;

    long getLongFlagValue(java.lang.String r1, long r2, int r4) throws android.os.RemoteException;

    java.lang.String getStringFlagValue(java.lang.String r1, java.lang.String r2, int r3) throws android.os.RemoteException;

    void init(p441ve.a r1) throws android.os.RemoteException;
}
