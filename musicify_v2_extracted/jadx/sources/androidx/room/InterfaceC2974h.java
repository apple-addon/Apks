package androidx.room;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: androidx.room.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2974h extends IInterface {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f33748b = "androidx$room$IMultiInstanceInvalidationService".replace('$', '.');

    void D1(int i10, String[] strArr) throws RemoteException;

    void H3(InterfaceC2973g interfaceC2973g, int i10) throws RemoteException;

    int u2(InterfaceC2973g interfaceC2973g, String str) throws RemoteException;

    /* JADX INFO: renamed from: androidx.room.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC2974h {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f33749f = 0;

        /* JADX INFO: renamed from: androidx.room.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0402a implements InterfaceC2974h {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f33750f;

            @Override // androidx.room.InterfaceC2974h
            public final void D1(int i10, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2974h.f33748b);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStringArray(strArr);
                    this.f33750f.transact(3, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // androidx.room.InterfaceC2974h
            public final void H3(InterfaceC2973g interfaceC2973g, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2974h.f33748b);
                    parcelObtain.writeStrongInterface(interfaceC2973g);
                    parcelObtain.writeInt(i10);
                    this.f33750f.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f33750f;
            }

            @Override // androidx.room.InterfaceC2974h
            public final int u2(InterfaceC2973g interfaceC2973g, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken(InterfaceC2974h.f33748b);
                    parcelObtain.writeStrongInterface(interfaceC2973g);
                    parcelObtain.writeString(str);
                    this.f33750f.transact(1, parcelObtain, parcelObtain2, 0);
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
            String str = InterfaceC2974h.f33748b;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface(str);
            }
            if (i10 == 1598968902) {
                parcel2.writeString(str);
                return true;
            }
            InterfaceC2973g interfaceC2973g = null;
            InterfaceC2973g interfaceC2973g2 = null;
            if (i10 == 1) {
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface(InterfaceC2973g.f33746a);
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC2973g)) {
                        InterfaceC2973g.a.C0401a c0401a = new InterfaceC2973g.a.C0401a();
                        c0401a.f33747f = strongBinder;
                        interfaceC2973g = c0401a;
                    } else {
                        interfaceC2973g = (InterfaceC2973g) iInterfaceQueryLocalInterface;
                    }
                }
                int iU2 = ((MultiInstanceInvalidationService.a) this).u2(interfaceC2973g, parcel.readString());
                parcel2.writeNoException();
                parcel2.writeInt(iU2);
                return true;
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                ((MultiInstanceInvalidationService.a) this).D1(parcel.readInt(), parcel.createStringArray());
                return true;
            }
            IBinder strongBinder2 = parcel.readStrongBinder();
            if (strongBinder2 != null) {
                IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface(InterfaceC2973g.f33746a);
                if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC2973g)) {
                    InterfaceC2973g.a.C0401a c0401a2 = new InterfaceC2973g.a.C0401a();
                    c0401a2.f33747f = strongBinder2;
                    interfaceC2973g2 = c0401a2;
                } else {
                    interfaceC2973g2 = (InterfaceC2973g) iInterfaceQueryLocalInterface2;
                }
            }
            ((MultiInstanceInvalidationService.a) this).H3(interfaceC2973g2, parcel.readInt());
            parcel2.writeNoException();
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
