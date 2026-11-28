package K4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: K4.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1621a extends IInterface {
    void l1(int i10) throws RemoteException;

    void n3(C c10) throws RemoteException;

    void onRepeatModeChanged(int i10) throws RemoteException;

    /* JADX INFO: renamed from: K4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractBinderC0088a extends Binder implements InterfaceC1621a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f10533f = 0;

        /* JADX INFO: renamed from: K4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0089a implements InterfaceC1621a {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f10534f;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f10534f;
            }

            @Override // K4.InterfaceC1621a
            public final void l1(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (!this.f10534f.transact(12, parcelObtain, null, 1)) {
                        int i11 = AbstractBinderC0088a.f10533f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1621a
            public final void n3(C c10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(1);
                    c10.writeToParcel(parcelObtain, 0);
                    if (!this.f10534f.transact(3, parcelObtain, null, 1)) {
                        int i10 = AbstractBinderC0088a.f10533f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1621a
            public final void onRepeatModeChanged(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (!this.f10534f.transact(9, parcelObtain, null, 1)) {
                        int i11 = AbstractBinderC0088a.f10533f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 3) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                ((x.a.BinderC0093a) this).n3(parcel.readInt() != 0 ? C.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i10 == 9) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                ((x.a.BinderC0093a) this).onRepeatModeChanged(parcel.readInt());
                return true;
            }
            if (i10 == 1598968902) {
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    boolean z10 = parcel.readInt() != 0;
                    x.a aVar = ((x.a.BinderC0093a) this).f10655g.get();
                    if (aVar != null) {
                        aVar.m(11, Boolean.valueOf(z10));
                    }
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    ((x.a.BinderC0093a) this).l1(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    x.a aVar2 = ((x.a.BinderC0093a) this).f10655g.get();
                    if (aVar2 != null) {
                        aVar2.m(13, null);
                        return true;
                    }
                    return true;
                default:
                    return super.onTransact(i10, parcel, parcel2, i11);
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
