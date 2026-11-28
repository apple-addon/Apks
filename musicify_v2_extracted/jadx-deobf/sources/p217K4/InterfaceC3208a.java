package p217K4;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: K4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3208a extends IInterface {
    /* JADX INFO: renamed from: l1 */
    void mo5060l1(int i10) throws RemoteException;

    /* JADX INFO: renamed from: n3 */
    void mo5061n3(C3204C c3204c) throws RemoteException;

    void onRepeatModeChanged(int i10) throws RemoteException;

    /* JADX INFO: renamed from: K4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC3208a {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f10655f = 0;

        /* JADX INFO: renamed from: K4.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25976a implements InterfaceC3208a {

            /* JADX INFO: renamed from: f */
            public IBinder f10656f;

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f10656f;
            }

            @Override // p217K4.InterfaceC3208a
            /* JADX INFO: renamed from: l1 */
            public final void mo5060l1(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (!this.f10656f.transact(12, parcelObtain, null, 1)) {
                        int i11 = a.f10655f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3208a
            /* JADX INFO: renamed from: n3 */
            public final void mo5061n3(C3204C c3204c) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(1);
                    c3204c.writeToParcel(parcelObtain, 0);
                    if (!this.f10656f.transact(3, parcelObtain, null, 1)) {
                        int i10 = a.f10655f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3208a
            public final void onRepeatModeChanged(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(i10);
                    if (!this.f10656f.transact(9, parcelObtain, null, 1)) {
                        int i11 = a.f10655f;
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
                ((C3231x.a.BinderC25978a) this).mo5061n3(parcel.readInt() != 0 ? C3204C.CREATOR.createFromParcel(parcel) : null);
                return true;
            }
            if (i10 == 9) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                ((C3231x.a.BinderC25978a) this).onRepeatModeChanged(parcel.readInt());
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
                    C3231x.a aVar = ((C3231x.a.BinderC25978a) this).f10777g.get();
                    if (aVar != null) {
                        aVar.m5085m(11, Boolean.valueOf(z10));
                    }
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    ((C3231x.a.BinderC25978a) this).mo5060l1(parcel.readInt());
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    C3231x.a aVar2 = ((C3231x.a.BinderC25978a) this).f10777g.get();
                    if (aVar2 != null) {
                        aVar2.m5085m(13, null);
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
