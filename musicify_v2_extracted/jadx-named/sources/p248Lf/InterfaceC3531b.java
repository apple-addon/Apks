package p248Lf;

import android.os.Bundle;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import p228Kf.BinderC3308n;
import p228Kf.BinderC3309o;
import p267Me.BinderC3706b;
import p267Me.C3705a;
import p267Me.C3707c;

/* JADX INFO: renamed from: Lf.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3531b extends IInterface {

    /* JADX INFO: renamed from: Lf.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends BinderC3706b implements InterfaceC3531b {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f11869f = 0;

        /* JADX INFO: renamed from: Lf.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25981a extends C3705a implements InterfaceC3531b {
            @Override // p248Lf.InterfaceC3531b
            /* JADX INFO: renamed from: E2 */
            public final void mo5459E2(String str, Bundle bundle, BinderC3308n binderC3308n) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.play.agesignals.protocol.IAgeSignalsService");
                parcelObtain.writeString(str);
                int i10 = C3707c.f12609a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(binderC3308n);
                try {
                    this.f12608f.transact(2, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p248Lf.InterfaceC3531b
            /* JADX INFO: renamed from: r2 */
            public final void mo5460r2(String str, Bundle bundle, BinderC3309o binderC3309o) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                parcelObtain.writeInterfaceToken("com.google.android.play.agesignals.protocol.IAgeSignalsService");
                parcelObtain.writeString(str);
                int i10 = C3707c.f12609a;
                parcelObtain.writeInt(1);
                bundle.writeToParcel(parcelObtain, 0);
                parcelObtain.writeStrongBinder(binderC3309o);
                try {
                    this.f12608f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }
    }

    /* JADX INFO: renamed from: E2 */
    void mo5459E2(String str, Bundle bundle, BinderC3308n binderC3308n) throws RemoteException;

    /* JADX INFO: renamed from: r2 */
    void mo5460r2(String str, Bundle bundle, BinderC3309o binderC3309o) throws RemoteException;
}
