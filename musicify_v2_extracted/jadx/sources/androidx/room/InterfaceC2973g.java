package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2973g extends IInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f33746a = "androidx$room$IMultiInstanceInvalidationCallback".replace('$', '.');

    void d0(String[] strArr) throws RemoteException;

    /* JADX INFO: renamed from: androidx.room.g$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC2973g {

        /* JADX INFO: renamed from: androidx.room.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0401a implements InterfaceC2973g {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f33747f;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f33747f;
            }

            @Override // androidx.room.InterfaceC2973g
            public final void d0(String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2973g.f33746a);
                    parcelObtain.writeStringArray(strArr);
                    this.f33747f.transact(1, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC2973g.f33746a;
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
            ((C2981o.a) this).d0(parcel.createStringArray());
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
