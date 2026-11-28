package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9489h extends IInterface {

    /* JADX INFO: renamed from: b */
    public static final String f34263b = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    /* JADX INFO: renamed from: D1 */
    void mo13824D1(int i10, String[] strArr) throws RemoteException;

    /* JADX INFO: renamed from: H3 */
    void mo13825H3(InterfaceC9488g interfaceC9488g, int i10) throws RemoteException;

    /* JADX INFO: renamed from: u2 */
    int mo13826u2(InterfaceC9488g interfaceC9488g, String str) throws RemoteException;

    /* JADX INFO: renamed from: androidx.room.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC9489h {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f34264f = 0;

        /* JADX INFO: renamed from: androidx.room.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26110a implements InterfaceC9489h {

            /* JADX INFO: renamed from: f */
            public IBinder f34265f;

            @Override // androidx.room.InterfaceC9489h
            /* JADX INFO: renamed from: D1 */
            public final void mo13824D1(int i10, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC9489h.f34263b);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f34265f.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC9489h
            /* JADX INFO: renamed from: H3 */
            public final void mo13825H3(InterfaceC9488g interfaceC9488g, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC9489h.f34263b);
                    parcelObtain.writeStrongInterface(interfaceC9488g);
                    parcelObtain.writeInt(i10);
                    this.f34265f.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f34265f;
            }

            @Override // androidx.room.InterfaceC9489h
            /* JADX INFO: renamed from: u2 */
            public final int mo13826u2(InterfaceC9488g interfaceC9488g, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC9489h.f34263b);
                    parcelObtain.writeStrongInterface(interfaceC9488g);
                    parcelObtain.writeString(str);
                    this.f34265f.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            String str = InterfaceC9489h.f34263b;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            InterfaceC9488g interfaceC9488g = null;
            InterfaceC9488g interfaceC9488g2 = null;
            if (i10 == 1) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC9488g.f34261a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC9488g)) {
                        InterfaceC9488g.a.C26109a c26109a = new InterfaceC9488g.a.C26109a();
                        c26109a.f34262f = strongBinder;
                        interfaceC9488g = c26109a;
                    } else {
                        interfaceC9488g = (InterfaceC9488g) iInterfaceQueryLocalInterface;
                    }
                }
                int iMo13826u2 = ((MultiInstanceInvalidationService.BinderC9471a) this).mo13826u2(interfaceC9488g, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iMo13826u2);
                return true;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                ((MultiInstanceInvalidationService.BinderC9471a) this).mo13824D1(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(InterfaceC9488g.f34261a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC9488g)) {
                    InterfaceC9488g.a.C26109a c26109a2 = new InterfaceC9488g.a.C26109a();
                    c26109a2.f34262f = strongBinder2;
                    interfaceC9488g2 = c26109a2;
                } else {
                    interfaceC9488g2 = (InterfaceC9488g) iInterfaceQueryLocalInterface2;
                }
            }
            ((MultiInstanceInvalidationService.BinderC9471a) this).mo13825H3(interfaceC9488g2, parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
