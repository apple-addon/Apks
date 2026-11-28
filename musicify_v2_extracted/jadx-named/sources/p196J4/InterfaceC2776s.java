package p196J4;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: J4.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2776s extends IInterface {
    /* JADX INFO: renamed from: R1 */
    void mo4484R1(InterfaceC2764q interfaceC2764q, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: J4.s$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC2776s {

        /* JADX INFO: renamed from: J4.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25970a implements InterfaceC2776s {

            /* JADX INFO: renamed from: f */
            public IBinder f9100f;

            @Override // p196J4.InterfaceC2776s
            /* JADX INFO: renamed from: R1 */
            public final void mo4484R1(InterfaceC2764q interfaceC2764q, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSessionService");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(1);
                    bundle.writeToParcel(parcelObtain, 0);
                    this.f9100f.transact(3001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f9100f;
            }
        }

        /* JADX INFO: renamed from: s */
        public static InterfaceC2776s m4615s(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSessionService");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2776s)) {
                return (InterfaceC2776s) iInterfaceQueryLocalInterface;
            }
            C25970a c25970a = new C25970a();
            c25970a.f9100f = iBinder;
            return c25970a;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaSessionService");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaSessionService");
                return true;
            }
            if (i10 != 3001) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            ((AbstractServiceC2732k3.b) this).mo4484R1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), (Bundle) (parcel.readInt() != 0 ? Bundle.CREATOR.createFromParcel(parcel) : null));
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
