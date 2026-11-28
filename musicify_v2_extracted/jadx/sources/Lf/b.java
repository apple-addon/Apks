package Lf;

import Kf.n;
import Kf.o;
import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface b extends IInterface {

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Me.b implements b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f11733f = 0;

        /* JADX INFO: renamed from: Lf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0102a extends Me.a implements b {
            @Override // Lf.b
            public final void E2(String str, Bundle bundle, n nVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.play.agesignals.protocol.IAgeSignalsService");
                parcelObtain.writeString(str);
                int i10 = Me.c.f12457a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(nVar);
                try {
                    this.f12456f.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // Lf.b
            public final void r2(String str, Bundle bundle, o oVar) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.play.agesignals.protocol.IAgeSignalsService");
                parcelObtain.writeString(str);
                int i10 = Me.c.f12457a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(oVar);
                try {
                    this.f12456f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    void E2(String str, Bundle bundle, n nVar) throws RemoteException;

    void r2(String str, Bundle bundle, o oVar) throws RemoteException;
}
