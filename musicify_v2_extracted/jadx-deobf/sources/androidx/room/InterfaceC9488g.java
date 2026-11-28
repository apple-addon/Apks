package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9488g extends IInterface {

    /* JADX INFO: renamed from: a */
    public static final String f34261a = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', '.');

    /* JADX INFO: renamed from: d0 */
    void mo13850d0(String[] strArr) throws RemoteException;

    /* JADX INFO: renamed from: androidx.room.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC9488g {

        /* JADX INFO: renamed from: androidx.room.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26109a implements InterfaceC9488g {

            /* JADX INFO: renamed from: f */
            public IBinder f34262f;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f34262f;
            }

            @Override // androidx.room.InterfaceC9488g
            /* JADX INFO: renamed from: d0 */
            public final void mo13850d0(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC9488g.f34261a);
                    parcelObtain.writeStringArray(strArr);
                    this.f34262f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC9488g.f34261a;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            if (i10 != 1) {
                return super.onTransact(i10, parcel, parcel2, i11);
            }
            ((C9496o.a) this).mo13850d0(parcel.createStringArray());
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
