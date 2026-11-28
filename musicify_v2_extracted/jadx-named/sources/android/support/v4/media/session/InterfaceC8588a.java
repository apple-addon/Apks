package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: renamed from: android.support.v4.media.session.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8588a extends IInterface {
    /* JADX INFO: renamed from: I3 */
    void mo11104I3(PlaybackStateCompat playbackStateCompat) throws RemoteException;

    /* JADX INFO: renamed from: P1 */
    void mo11093P1(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException;

    /* JADX INFO: renamed from: W2 */
    void mo11094W2(CharSequence charSequence) throws RemoteException;

    /* JADX INFO: renamed from: Y0 */
    void mo11095Y0() throws RemoteException;

    /* JADX INFO: renamed from: a1 */
    void mo11096a1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException;

    /* JADX INFO: renamed from: n2 */
    void mo11097n2(Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: p2 */
    void mo11098p2(ArrayList arrayList) throws RemoteException;

    /* JADX INFO: renamed from: android.support.v4.media.session.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC8588a {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f29691f = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26085a implements InterfaceC8588a {

            /* JADX INFO: renamed from: f */
            public IBinder f29692f;

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: I3 */
            public final void mo11104I3(PlaybackStateCompat playbackStateCompat) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (playbackStateCompat != null) {
                        parcelObtain.writeInt(1);
                        playbackStateCompat.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f29692f.transact(3, parcelObtain, null, 1)) {
                        int i10 = a.f29691f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: P1 */
            public final void mo11093P1(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    parcelObtain.writeInt(1);
                    parcelableVolumeInfo.writeToParcel(parcelObtain, 0);
                    if (!this.f29692f.transact(8, parcelObtain, null, 1)) {
                        int i10 = a.f29691f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: Y0 */
            public final void mo11095Y0() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (!this.f29692f.transact(2, parcelObtain, null, 1)) {
                        int i10 = a.f29691f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: a1 */
            public final void mo11096a1(MediaMetadataCompat mediaMetadataCompat) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaControllerCallback");
                    if (mediaMetadataCompat != null) {
                        parcelObtain.writeInt(1);
                        parcelObtain.writeBundle(mediaMetadataCompat.f29615a);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.f29692f.transact(4, parcelObtain, null, 1)) {
                        int i10 = a.f29691f;
                    }
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f29692f;
            }

            @Override // android.support.v4.media.session.InterfaceC8588a
            /* JADX INFO: renamed from: n2 */
            public final void mo11097n2(Bundle bundle) throws RemoteException {
                throw null;
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    String string = parcel.readString();
                    Bundle bundle = parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null;
                    MediaControllerCompat.AbstractC8568a abstractC8568a = ((MediaControllerCompat.AbstractC8568a.c) this).f29635g.get();
                    if (abstractC8568a != null) {
                        abstractC8568a.m11102d(1, string, bundle);
                    }
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11095Y0();
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    ((MediaControllerCompat.AbstractC8568a.c) this).mo11104I3(parcel.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11096a1(parcel.readInt() != 0 ? MediaMetadataCompat.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11098p2(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11094W2(parcel.readInt() != 0 ? (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11097n2(parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    mo11093P1(parcel.readInt() != 0 ? ParcelableVolumeInfo.CREATOR.createFromParcel(parcel) : null);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    int i12 = parcel.readInt();
                    MediaControllerCompat.AbstractC8568a abstractC8568a2 = ((MediaControllerCompat.AbstractC8568a.c) this).f29635g.get();
                    if (abstractC8568a2 != null) {
                        abstractC8568a2.m11102d(9, Integer.valueOf(i12), null);
                        return true;
                    }
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    parcel.readInt();
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    boolean z10 = parcel.readInt() != 0;
                    MediaControllerCompat.AbstractC8568a abstractC8568a3 = ((MediaControllerCompat.AbstractC8568a.c) this).f29635g.get();
                    if (abstractC8568a3 != null) {
                        abstractC8568a3.m11102d(11, Boolean.valueOf(z10), null);
                        return true;
                    }
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    int i13 = parcel.readInt();
                    MediaControllerCompat.AbstractC8568a abstractC8568a4 = ((MediaControllerCompat.AbstractC8568a.c) this).f29635g.get();
                    if (abstractC8568a4 != null) {
                        abstractC8568a4.m11102d(12, Integer.valueOf(i13), null);
                        return true;
                    }
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
                    MediaControllerCompat.AbstractC8568a abstractC8568a5 = ((MediaControllerCompat.AbstractC8568a.c) this).f29635g.get();
                    if (abstractC8568a5 != null) {
                        abstractC8568a5.m11102d(13, null, null);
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
