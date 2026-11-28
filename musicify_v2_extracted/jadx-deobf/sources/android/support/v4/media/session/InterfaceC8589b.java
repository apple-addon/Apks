package android.support.v4.media.session;

import android.app.PendingIntent;
import android.net.Uri;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.RatingCompat;
import android.text.TextUtils;
import android.view.KeyEvent;

/* JADX INFO: renamed from: android.support.v4.media.session.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC8589b extends IInterface {
    /* JADX INFO: renamed from: D */
    long mo11124D() throws RemoteException;

    /* JADX INFO: renamed from: D2 */
    void mo11125D2(int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: F2 */
    void mo11126F2() throws RemoteException;

    /* JADX INFO: renamed from: K */
    void mo11127K(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: N */
    void mo11128N(Uri uri, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: S0 */
    boolean mo11129S0(KeyEvent keyEvent) throws RemoteException;

    /* JADX INFO: renamed from: X0 */
    void mo11130X0(RatingCompat ratingCompat, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: X1 */
    void mo11131X1(InterfaceC8588a interfaceC8588a) throws RemoteException;

    /* JADX INFO: renamed from: Z */
    PendingIntent mo11132Z() throws RemoteException;

    /* JADX INFO: renamed from: Z0 */
    void mo11133Z0(MediaDescriptionCompat mediaDescriptionCompat, int i10) throws RemoteException;

    /* JADX INFO: renamed from: a3 */
    void mo11134a3(boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: b2 */
    void mo11135b2(RatingCompat ratingCompat) throws RemoteException;

    /* JADX INFO: renamed from: c0 */
    void mo11136c0() throws RemoteException;

    /* JADX INFO: renamed from: f2 */
    void mo11137f2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    /* JADX INFO: renamed from: g2 */
    boolean mo11138g2() throws RemoteException;

    MediaMetadataCompat getMetadata() throws RemoteException;

    PlaybackStateCompat getPlaybackState() throws RemoteException;

    void getRepeatMode() throws RemoteException;

    void getShuffleMode() throws RemoteException;

    String getTag() throws RemoteException;

    /* JADX INFO: renamed from: h2 */
    void mo11139h2(MediaDescriptionCompat mediaDescriptionCompat) throws RemoteException;

    /* JADX INFO: renamed from: i1 */
    void mo11140i1(int i10) throws RemoteException;

    /* JADX INFO: renamed from: j */
    void mo11141j(float f10) throws RemoteException;

    /* JADX INFO: renamed from: j2 */
    void mo11142j2(String str, Bundle bundle) throws RemoteException;

    void next() throws RemoteException;

    /* JADX INFO: renamed from: o1 */
    void mo11143o1(String str, Bundle bundle, MediaSessionCompat.ResultReceiverWrapper resultReceiverWrapper) throws RemoteException;

    void pause() throws RemoteException;

    void play() throws RemoteException;

    void prepare() throws RemoteException;

    void previous() throws RemoteException;

    /* JADX INFO: renamed from: q0 */
    void mo11144q0(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: q2 */
    void mo11145q2(int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: q3 */
    void mo11146q3() throws RemoteException;

    /* JADX INFO: renamed from: r */
    void mo11147r() throws RemoteException;

    /* JADX INFO: renamed from: r0 */
    Bundle mo11148r0() throws RemoteException;

    void seekTo(long j10) throws RemoteException;

    void setRepeatMode(int i10) throws RemoteException;

    void setShuffleMode(int i10) throws RemoteException;

    void stop() throws RemoteException;

    /* JADX INFO: renamed from: t */
    void mo11149t() throws RemoteException;

    /* JADX INFO: renamed from: u */
    Bundle mo11150u() throws RemoteException;

    /* JADX INFO: renamed from: u0 */
    void mo11151u0(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: v */
    String mo11152v() throws RemoteException;

    /* JADX INFO: renamed from: v0 */
    void mo11153v0(String str, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: v2 */
    CharSequence mo11154v2() throws RemoteException;

    /* JADX INFO: renamed from: v3 */
    ParcelableVolumeInfo mo11155v3() throws RemoteException;

    /* JADX INFO: renamed from: w2 */
    void mo11156w2(InterfaceC8588a interfaceC8588a) throws RemoteException;

    /* JADX INFO: renamed from: x1 */
    void mo11157x1(long j10) throws RemoteException;

    /* JADX INFO: renamed from: z0 */
    void mo11158z0(Uri uri, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: android.support.v4.media.session.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC8589b {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f29693f = 0;

        /* JADX INFO: renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C26086a implements InterfaceC8589b {

            /* JADX INFO: renamed from: f */
            public IBinder f29694f;

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: X1 */
            public final void mo11131X1(InterfaceC8588a interfaceC8588a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC8588a.a) interfaceC8588a);
                    if (!this.f29694f.transact(3, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: Z */
            public final PendingIntent mo11132Z() throws RemoteException {
                throw null;
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f29694f;
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final MediaMetadataCompat getMetadata() throws RemoteException {
                throw null;
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final PlaybackStateCompat getPlaybackState() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f29694f.transact(28, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0 ? PlaybackStateCompat.CREATOR.createFromParcel(parcelObtain2) : null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void pause() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f29694f.transact(18, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void play() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f29694f.transact(13, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            public final void stop() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    if (!this.f29694f.transact(19, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.support.v4.media.session.InterfaceC8589b
            /* JADX INFO: renamed from: w2 */
            public final void mo11156w2(InterfaceC8588a interfaceC8588a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongBinder((InterfaceC8588a.a) interfaceC8588a);
                    if (!this.f29694f.transact(4, parcelObtain, parcelObtain2, 0)) {
                        int i10 = a.f29693f;
                    }
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaSession");
                return true;
            }
            InterfaceC8588a interfaceC8588a = null;
            InterfaceC8588a interfaceC8588a2 = null;
            switch (i10) {
                case 1:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11143o1(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? MediaSessionCompat.ResultReceiverWrapper.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 2:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo11129S0 = mo11129S0(parcel.readInt() != 0 ? (KeyEvent) KeyEvent.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo11129S0 ? 1 : 0);
                    return true;
                case 3:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    IBinder strongBinder = parcel.readStrongBinder();
                    if (strongBinder != null) {
                        IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC8588a)) {
                            InterfaceC8588a.a.C26085a c26085a = new InterfaceC8588a.a.C26085a();
                            c26085a.f29692f = strongBinder;
                            interfaceC8588a2 = c26085a;
                        } else {
                            interfaceC8588a2 = (InterfaceC8588a) iInterfaceQueryLocalInterface;
                        }
                    }
                    mo11131X1(interfaceC8588a2);
                    parcel2.writeNoException();
                    return true;
                case 4:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    IBinder strongBinder2 = parcel.readStrongBinder();
                    if (strongBinder2 != null) {
                        IInterface iInterfaceQueryLocalInterface2 = strongBinder2.queryLocalInterface("android.support.v4.media.session.IMediaControllerCallback");
                        if (iInterfaceQueryLocalInterface2 == null || !(iInterfaceQueryLocalInterface2 instanceof InterfaceC8588a)) {
                            InterfaceC8588a.a.C26085a c26085a2 = new InterfaceC8588a.a.C26085a();
                            c26085a2.f29692f = strongBinder2;
                            interfaceC8588a = c26085a2;
                        } else {
                            interfaceC8588a = (InterfaceC8588a) iInterfaceQueryLocalInterface2;
                        }
                    }
                    mo11156w2(interfaceC8588a);
                    parcel2.writeNoException();
                    return true;
                case 5:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    boolean zMo11138g2 = mo11138g2();
                    parcel2.writeNoException();
                    parcel2.writeInt(zMo11138g2 ? 1 : 0);
                    return true;
                case 6:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String strMo11152v = mo11152v();
                    parcel2.writeNoException();
                    parcel2.writeString(strMo11152v);
                    return true;
                case 7:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    String tag = getTag();
                    parcel2.writeNoException();
                    parcel2.writeString(tag);
                    return true;
                case 8:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PendingIntent pendingIntentMo11132Z = mo11132Z();
                    parcel2.writeNoException();
                    if (pendingIntentMo11132Z == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    pendingIntentMo11132Z.writeToParcel(parcel2, 1);
                    return true;
                case 9:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    long jMo11124D = mo11124D();
                    parcel2.writeNoException();
                    parcel2.writeLong(jMo11124D);
                    return true;
                case 10:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    ParcelableVolumeInfo parcelableVolumeInfoMo11155v3 = mo11155v3();
                    parcel2.writeNoException();
                    if (parcelableVolumeInfoMo11155v3 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    parcelableVolumeInfoMo11155v3.writeToParcel(parcel2, 1);
                    return true;
                case 11:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int i12 = parcel.readInt();
                    int i13 = parcel.readInt();
                    parcel.readString();
                    mo11145q2(i12, i13);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    int i14 = parcel.readInt();
                    int i15 = parcel.readInt();
                    parcel.readString();
                    mo11125D2(i14, i15);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    play();
                    parcel2.writeNoException();
                    return true;
                case 14:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11151u0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 15:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11153v0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 16:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11158z0(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 17:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11157x1(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 18:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    pause();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    stop();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    next();
                    parcel2.writeNoException();
                    return true;
                case 21:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    previous();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11126F2();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11149t();
                    parcel2.writeNoException();
                    return true;
                case 24:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    seekTo(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11135b2(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 26:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11127K(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 27:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    MediaMetadataCompat metadata = getMetadata();
                    parcel2.writeNoException();
                    if (metadata == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    parcel2.writeBundle(metadata.f29615a);
                    return true;
                case 28:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    PlaybackStateCompat playbackState = getPlaybackState();
                    parcel2.writeNoException();
                    if (playbackState == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    playbackState.writeToParcel(parcel2, 1);
                    return true;
                case 29:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeTypedList(null);
                    return true;
                case 30:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    CharSequence charSequenceMo11154v2 = mo11154v2();
                    parcel2.writeNoException();
                    if (charSequenceMo11154v2 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    TextUtils.writeToParcel(charSequenceMo11154v2, parcel2, 1);
                    return true;
                case 31:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleMo11150u = mo11150u();
                    parcel2.writeNoException();
                    if (bundleMo11150u == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    bundleMo11150u.writeToParcel(parcel2, 1);
                    return true;
                case 32:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 33:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    prepare();
                    parcel2.writeNoException();
                    return true;
                case 34:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11144q0(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 35:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11142j2(parcel.readString(), parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 36:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11128N(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 37:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 38:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 39:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setRepeatMode(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 40:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel.readInt();
                    parcel2.writeNoException();
                    return true;
                case 41:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11139h2(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 42:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11133Z0(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 43:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11137f2(parcel.readInt() != 0 ? MediaDescriptionCompat.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 44:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11140i1(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 46:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11134a3(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 47:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    parcel2.writeNoException();
                    parcel2.writeInt(0);
                    return true;
                case 48:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    setShuffleMode(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 49:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11141j(parcel.readFloat());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    Bundle bundleMo11148r0 = mo11148r0();
                    parcel2.writeNoException();
                    if (bundleMo11148r0 == null) {
                        parcel2.writeInt(0);
                        return true;
                    }
                    parcel2.writeInt(1);
                    bundleMo11148r0.writeToParcel(parcel2, 1);
                    return true;
                case 51:
                    parcel.enforceInterface("android.support.v4.media.session.IMediaSession");
                    mo11130X0(parcel.readInt() != 0 ? RatingCompat.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (Bundle) Bundle.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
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
