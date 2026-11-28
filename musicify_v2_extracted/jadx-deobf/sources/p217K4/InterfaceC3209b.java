package p217K4;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: K4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC3209b extends IInterface {
    /* JADX INFO: renamed from: O1 */
    void mo5046O1(InterfaceC3208a interfaceC3208a) throws RemoteException;

    C3204C getPlaybackState() throws RemoteException;

    int getRepeatMode() throws RemoteException;

    int getShuffleMode() throws RemoteException;

    /* JADX INFO: renamed from: n1 */
    void mo5047n1(InterfaceC3208a interfaceC3208a) throws RemoteException;

    /* JADX INFO: renamed from: r */
    boolean mo5048r() throws RemoteException;

    /* JADX INFO: renamed from: K4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC3209b {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f10657f = 0;

        /* JADX INFO: renamed from: K4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25977a implements InterfaceC3209b {

            /* JADX INFO: renamed from: f */
            public IBinder f10658f;

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: O1 */
            public final void mo5046O1(InterfaceC3208a interfaceC3208a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC3208a.a) interfaceC3208a);
                    if (!this.f10658f.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f10658f;
            }

            @Override // p217K4.InterfaceC3209b
            public final C3204C getPlaybackState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10658f.transact(28, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? C3204C.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3209b
            public final int getRepeatMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10658f.transact(37, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3209b
            public final int getShuffleMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10658f.transact(47, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: n1 */
            public final void mo5047n1(InterfaceC3208a interfaceC3208a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC3208a.a) interfaceC3208a);
                    if (!this.f10658f.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // p217K4.InterfaceC3209b
            /* JADX INFO: renamed from: r */
            public final boolean mo5048r() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10658f.transact(45, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10657f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            Bundle bundle;
            InterfaceC3208a interfaceC3208a = null;
            bundle = null;
            Bundle bundle2 = null;
            InterfaceC3208a interfaceC3208a2 = null;
            if (i10 == 3) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC3208a)) {
                        InterfaceC3208a.a.C25976a c25976a = new InterfaceC3208a.a.C25976a();
                        c25976a.f10656f = strongBinder;
                        interfaceC3208a = c25976a;
                    } else {
                        interfaceC3208a = (InterfaceC3208a) iInterfaceQueryLocalInterface;
                    }
                }
                ((C3202A.d.a) this).mo5046O1(interfaceC3208a);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 4) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC3208a)) {
                        InterfaceC3208a.a.C25976a c25976a2 = new InterfaceC3208a.a.C25976a();
                        c25976a2.f10656f = strongBinder2;
                        interfaceC3208a2 = c25976a2;
                    } else {
                        interfaceC3208a2 = (InterfaceC3208a) iInterfaceQueryLocalInterface2;
                    }
                }
                ((C3202A.d.a) this).mo5047n1(interfaceC3208a2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 28) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                C3204C playbackState = ((C3202A.d.a) this).getPlaybackState();
                parcel2.getClass();
                parcel2.writeNoException();
                if (playbackState == null) {
                    parcel2.writeInt(0);
                    return true;
                }
                parcel2.writeInt(1);
                playbackState.writeToParcel(parcel2, 1);
                return true;
            }
            if (i10 == 37) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int repeatMode = ((C3202A.d.a) this).getRepeatMode();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(repeatMode);
                return true;
            }
            if (i10 == 45) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ((C3202A.d.a) this).mo5048r();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            }
            if (i10 == 47) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int shuffleMode = ((C3202A.d.a) this).getShuffleMode();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(shuffleMode);
                return true;
            }
            if (i10 != 50) {
                if (i10 != 1598968902) {
                    return super.onTransact(i10, parcel, parcel2, i11);
                }
                parcel2.getClass();
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
            C3202A.d dVar = ((C3202A.d.a) this).f10611g.get();
            if (dVar != null && (bundle = dVar.f10603e) != null) {
                bundle2 = new Bundle(bundle);
            }
            parcel2.getClass();
            parcel2.writeNoException();
            if (bundle2 == null) {
                parcel2.writeInt(0);
                return true;
            }
            parcel2.writeInt(1);
            bundle2.writeToParcel(parcel2, 1);
            return true;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
