package K4;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* JADX INFO: renamed from: K4.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1622b extends IInterface {
    void O1(InterfaceC1621a interfaceC1621a) throws RemoteException;

    C getPlaybackState() throws RemoteException;

    int getRepeatMode() throws RemoteException;

    int getShuffleMode() throws RemoteException;

    void n1(InterfaceC1621a interfaceC1621a) throws RemoteException;

    boolean r() throws RemoteException;

    /* JADX INFO: renamed from: K4.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC1622b {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f10535f = 0;

        /* JADX INFO: renamed from: K4.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0090a implements InterfaceC1622b {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f10536f;

            @Override // K4.InterfaceC1622b
            public final void O1(InterfaceC1621a interfaceC1621a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC1621a.AbstractBinderC0088a) interfaceC1621a);
                    if (!this.f10536f.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f10536f;
            }

            @Override // K4.InterfaceC1622b
            public final C getPlaybackState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10536f.transact(28, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? C.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1622b
            public final int getRepeatMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10536f.transact(37, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1622b
            public final int getShuffleMode() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10536f.transact(47, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1622b
            public final void n1(InterfaceC1621a interfaceC1621a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC1621a.AbstractBinderC0088a) interfaceC1621a);
                    if (!this.f10536f.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // K4.InterfaceC1622b
            public final boolean r() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f10536f.transact(45, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f10535f;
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
            InterfaceC1621a interfaceC1621a = null;
            bundle = null;
            Bundle bundle2 = null;
            InterfaceC1621a interfaceC1621a2 = null;
            if (i10 == 3) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder = parcel.readStrongBinder();
                if (strongBinder != null) {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1621a)) {
                        InterfaceC1621a.AbstractBinderC0088a.C0089a c0089a = new InterfaceC1621a.AbstractBinderC0088a.C0089a();
                        c0089a.f10534f = strongBinder;
                        interfaceC1621a = c0089a;
                    } else {
                        interfaceC1621a = (InterfaceC1621a) iInterfaceQueryLocalInterface;
                    }
                }
                ((A.d.a) this).O1(interfaceC1621a);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 4) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                IBinder strongBinder2 = parcel.readStrongBinder();
                if (strongBinder2 != null) {
                    IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                    if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC1621a)) {
                        InterfaceC1621a.AbstractBinderC0088a.C0089a c0089a2 = new InterfaceC1621a.AbstractBinderC0088a.C0089a();
                        c0089a2.f10534f = strongBinder2;
                        interfaceC1621a2 = c0089a2;
                    } else {
                        interfaceC1621a2 = (InterfaceC1621a) iInterfaceQueryLocalInterface2;
                    }
                }
                ((A.d.a) this).n1(interfaceC1621a2);
                parcel2.getClass();
                parcel2.writeNoException();
                return true;
            }
            if (i10 == 28) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                C playbackState = ((A.d.a) this).getPlaybackState();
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
                int repeatMode = ((A.d.a) this).getRepeatMode();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(repeatMode);
                return true;
            }
            if (i10 == 45) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                ((A.d.a) this).r();
                parcel2.getClass();
                parcel2.writeNoException();
                parcel2.writeInt(0);
                return true;
            }
            if (i10 == 47) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                int shuffleMode = ((A.d.a) this).getShuffleMode();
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
            A.d dVar = ((A.d.a) this).f10490g.get();
            if (dVar != null && (bundle = dVar.f10483e) != null) {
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
