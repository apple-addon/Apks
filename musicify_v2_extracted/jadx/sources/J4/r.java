package J4;

import C3.C1005x;
import J3.C1332d;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Surface;
import com.apple.android.music.playback.player.kotlinlease.lease.LeasePlaybackResponse;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface r extends IInterface {

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
            }
        }
    }

    void A2(InterfaceC1449q interfaceC1449q, int i10, boolean z10, int i11) throws RemoteException;

    void B1(InterfaceC1449q interfaceC1449q, int i10, int i11, Bundle bundle) throws RemoteException;

    void B2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, long j10) throws RemoteException;

    void B3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void F(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void F1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void G2(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void H(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void H0(InterfaceC1449q interfaceC1449q, int i10, int i11, long j10) throws RemoteException;

    void H1(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException;

    void I1(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, boolean z10) throws RemoteException;

    void I2(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException;

    void J1(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12, IBinder iBinder) throws RemoteException;

    void K1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, Bundle bundle2, boolean z10) throws RemoteException;

    void L(InterfaceC1449q interfaceC1449q, int i10, Surface surface, int i11, int i12) throws RemoteException;

    void L3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void M(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void N2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException;

    void O(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    void O0(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void P0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    void S(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException;

    void T2(InterfaceC1449q interfaceC1449q, int i10, int i11, Bundle bundle) throws RemoteException;

    void U(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void U2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12, int i13) throws RemoteException;

    void V(InterfaceC1449q interfaceC1449q, int i10, Surface surface) throws RemoteException;

    void X(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void X2(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void Y(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder) throws RemoteException;

    void a0(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException;

    void b1(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void b3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void c1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    void d1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void e0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void e1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    void e3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void f0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void f1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void f3(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, boolean z10) throws RemoteException;

    void g3(InterfaceC1449q interfaceC1449q, int i10, float f10) throws RemoteException;

    void i0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    void j0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void k2(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException;

    void l2(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, int i11, long j10) throws RemoteException;

    void p0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    void p1(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void p3(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException;

    void q1(InterfaceC1449q interfaceC1449q, int i10, int i11, IBinder iBinder) throws RemoteException;

    void s3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void t1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException;

    void t2(InterfaceC1449q interfaceC1449q, int i10, long j10) throws RemoteException;

    void u1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, boolean z10) throws RemoteException;

    void x2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException;

    void y0(InterfaceC1449q interfaceC1449q) throws RemoteException;

    void y2(InterfaceC1449q interfaceC1449q, int i10, float f10) throws RemoteException;

    void z2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements r {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ int f8976f = 0;

        /* JADX INFO: renamed from: J4.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0074a implements r {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f8977f;

            @Override // J4.r
            public final void A2(InterfaceC1449q interfaceC1449q, int i10, boolean z10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3054, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void B1(InterfaceC1449q interfaceC1449q, int i10, int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3030, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void B2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    parcelObtain.writeLong(j10);
                    this.f8977f.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void B3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void F(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3019, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void F1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3040, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void G2(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3026, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void H(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3035, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void H0(InterfaceC1449q interfaceC1449q, int i10, int i11, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f8977f.transact(3039, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void H1(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8977f.transact(3020, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void I1(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(1);
                    this.f8977f.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void I2(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8977f.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void J1(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f8977f.transact(3056, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void K1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, Bundle bundle2, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    b.b(parcelObtain, bundle2);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8977f.transact(LeasePlaybackResponse.LEASE_ERROR_NO_LEASE, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void L(InterfaceC1449q interfaceC1449q, int i10, Surface surface, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, surface);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8977f.transact(3061, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void L3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3047, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void M(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3042, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void N2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8977f.transact(3022, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void O(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3027, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void O0(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3037, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void P0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    b.b(parcelObtain, bundle2);
                    this.f8977f.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void S(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8977f.transact(3051, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void T2(InterfaceC1449q interfaceC1449q, int i10, int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3055, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void U(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3041, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void U2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12, int i13) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.f8977f.transact(3023, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void V(InterfaceC1449q interfaceC1449q, int i10, Surface surface) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, surface);
                    this.f8977f.transact(3044, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void X(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3017, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void X2(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3043, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void Y(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f8977f.transact(3031, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void a0(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8977f.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f8977f;
            }

            @Override // J4.r
            public final void b1(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void b3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(LeasePlaybackResponse.LEASE_ERROR_SLOT, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void c1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3015, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void d1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3024, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void e0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3021, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void e1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3007, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void e3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3046, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void f0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3036, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void f1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3034, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void f3(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    parcelObtain.writeInt(1);
                    this.f8977f.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void g3(InterfaceC1449q interfaceC1449q, int i10, float f10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f8977f.transact(3028, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void i0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3033, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void j0(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3025, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void k2(InterfaceC1449q interfaceC1449q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8977f.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void l2(InterfaceC1449q interfaceC1449q, int i10, IBinder iBinder, int i11, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f8977f.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void p0(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3048, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void p1(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3052, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void p3(InterfaceC1449q interfaceC1449q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f8977f.transact(3053, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void q1(InterfaceC1449q interfaceC1449q, int i10, int i11, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f8977f.transact(3032, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void s3(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3058, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void t1(InterfaceC1449q interfaceC1449q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    this.f8977f.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void t2(InterfaceC1449q interfaceC1449q, int i10, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    this.f8977f.transact(3038, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void u1(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8977f.transact(3057, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void x2(InterfaceC1449q interfaceC1449q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8977f.transact(LeasePlaybackResponse.LEASE_ERROR_ABUSE, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void y0(InterfaceC1449q interfaceC1449q) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    this.f8977f.transact(3045, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void y2(InterfaceC1449q interfaceC1449q, int i10, float f10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f8977f.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.r
            public final void z2(InterfaceC1449q interfaceC1449q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1449q);
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, bundle);
                    this.f8977f.transact(3014, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            C1452q2.e eVarG;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 3002:
                    ((i4) this).y2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3003:
                    ((i4) this).b1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3004:
                    ((i4) this).B3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3005:
                    ((i4) this).t1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3006:
                    ((i4) this).a0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3007:
                    ((i4) this).f3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), true);
                    return true;
                case 3008:
                    ((i4) this).B2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readLong());
                    return true;
                case 3009:
                    ((i4) this).f3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3010:
                    ((i4) this).I1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                    return true;
                case 3011:
                    ((i4) this).I1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                    return true;
                case 3012:
                    ((i4) this).l2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3013:
                    ((i4) this).I2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3014:
                    ((i4) this).z2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3015:
                    ((i4) this).c1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3016:
                    InterfaceC1449q interfaceC1449qS = InterfaceC1449q.a.s(parcel.readStrongBinder());
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ((i4) this).K1(interfaceC1449qS, i12, (Bundle) b.a(parcel, creator), (Bundle) b.a(parcel, creator), false);
                    return true;
                case 3017:
                    ((i4) this).X(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3018:
                    ((i4) this).k2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3019:
                    ((i4) this).F(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3020:
                    ((i4) this).H1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3021:
                    ((i4) this).e0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3022:
                    ((i4) this).N2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3023:
                    ((i4) this).U2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3024:
                    ((i4) this).d1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3025:
                    ((i4) this).j0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3026:
                    ((i4) this).G2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3027:
                    ((i4) this).O(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3028:
                    ((i4) this).g3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3029:
                    InterfaceC1449q interfaceC1449qS2 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                    int i13 = parcel.readInt();
                    Bundle bundle = (Bundle) b.a(parcel, Bundle.CREATOR);
                    i4 i4Var = (i4) this;
                    if (interfaceC1449qS2 != null && bundle != null && (eVarG = i4Var.f8626h.g(interfaceC1449qS2.asBinder())) != null) {
                        try {
                            i4Var.P3(eVarG, i13, 20, new Fd.b(new X3(new I3.G(C7059w.b(eVarG.f8959c, bundle), 3), new J3.C()), 4));
                        } catch (RuntimeException e10) {
                            C1005x.h("Ignoring malformed Bundle for MediaItem", e10);
                        }
                    }
                    return true;
                case 3030:
                    ((i4) this).B1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3031:
                    ((i4) this).Y(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3032:
                    ((i4) this).q1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3033:
                    ((i4) this).i0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3034:
                    ((i4) this).f1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3035:
                    ((i4) this).H(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3036:
                    ((i4) this).f0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3037:
                    ((i4) this).O0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3038:
                    ((i4) this).t2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                    return true;
                case 3039:
                    ((i4) this).H0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3040:
                    ((i4) this).F1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3041:
                    ((i4) this).U(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3042:
                    ((i4) this).M(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3043:
                    ((i4) this).X2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3044:
                    ((i4) this).V(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Surface) b.a(parcel, Surface.CREATOR));
                    return true;
                case 3045:
                    ((i4) this).y0(InterfaceC1449q.a.s(parcel.readStrongBinder()));
                    return true;
                case 3046:
                    ((i4) this).e3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3047:
                    ((i4) this).L3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3048:
                    ((i4) this).p0(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3049:
                    InterfaceC1449q interfaceC1449qS3 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                    int i14 = parcel.readInt();
                    final String string = parcel.readString();
                    Bundle bundle2 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    i4 i4Var2 = (i4) this;
                    if (interfaceC1449qS3 != null && string != null && bundle2 != null) {
                        if (TextUtils.isEmpty(string)) {
                            C1005x.g("setRatingWithMediaId(): Ignoring empty mediaId");
                        } else {
                            try {
                                final p509z3.G gA = p509z3.G.a(bundle2);
                                i4Var2.A(interfaceC1449qS3, i14, null, 40010, new Fd.b(new i4.f() { // from class: J4.I3
                                    @Override // J4.i4.f
                                    public final Object g(G2 g10, C1452q2.e eVar, int i15) {
                                        String str = string;
                                        p509z3.G g11 = gA;
                                        return g10.f8081e.d(g10.f8087k, g10.z(eVar), str, g11);
                                    }
                                }, 4));
                            } catch (RuntimeException e11) {
                                C1005x.h("Ignoring malformed Bundle for Rating", e11);
                            }
                        }
                    }
                    return true;
                case 3050:
                    InterfaceC1449q interfaceC1449qS4 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                    int i15 = parcel.readInt();
                    Bundle bundle3 = (Bundle) b.a(parcel, Bundle.CREATOR);
                    i4 i4Var3 = (i4) this;
                    if (interfaceC1449qS4 != null && bundle3 != null) {
                        try {
                            i4Var3.A(interfaceC1449qS4, i15, null, 40010, new Fd.b(new N0(p509z3.G.a(bundle3), 3), 4));
                        } catch (RuntimeException e12) {
                            C1005x.h("Ignoring malformed Bundle for Rating", e12);
                        }
                    }
                    return true;
                case 3051:
                    ((i4) this).S(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3052:
                    ((i4) this).p1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3053:
                    ((i4) this).p3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3054:
                    ((i4) this).A2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                    return true;
                case 3055:
                    ((i4) this).T2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3056:
                    ((i4) this).J1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3057:
                    ((i4) this).u1(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3058:
                    ((i4) this).s3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_SLOT /* 3059 */:
                    ((i4) this).b3(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_NO_LEASE /* 3060 */:
                    InterfaceC1449q interfaceC1449qS5 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                    int i16 = parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    ((i4) this).K1(interfaceC1449qS5, i16, (Bundle) b.a(parcel, creator2), (Bundle) b.a(parcel, creator2), parcel.readInt() != 0);
                    return true;
                case 3061:
                    ((i4) this).L(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), (Surface) b.a(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_ABUSE /* 3062 */:
                    ((i4) this).x2(InterfaceC1449q.a.s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                default:
                    final A1.a aVarA = null;
                    switch (i10) {
                        case 4001:
                            InterfaceC1449q interfaceC1449qS6 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i17 = parcel.readInt();
                            Bundle bundle4 = (Bundle) b.a(parcel, Bundle.CREATOR);
                            i4 i4Var4 = (i4) this;
                            if (interfaceC1449qS6 != null) {
                                if (bundle4 != null) {
                                    try {
                                        aVarA = A1.a.a(bundle4);
                                    } catch (RuntimeException e13) {
                                        C1005x.h("Ignoring malformed Bundle for LibraryParams", e13);
                                    }
                                }
                                i4Var4.A(interfaceC1449qS6, i17, null, 50000, new H0(new I3.M(aVarA)));
                                break;
                            }
                            return true;
                        case 4002:
                            InterfaceC1449q interfaceC1449qS7 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i18 = parcel.readInt();
                            String string2 = parcel.readString();
                            i4 i4Var5 = (i4) this;
                            if (interfaceC1449qS7 != null) {
                                if (TextUtils.isEmpty(string2)) {
                                    C1005x.g("getItem(): Ignoring empty mediaId");
                                    return true;
                                }
                                i4Var5.A(interfaceC1449qS7, i18, null, 50004, new H0(new P2(string2)));
                                return true;
                            }
                            return true;
                        case 4003:
                            InterfaceC1449q interfaceC1449qS8 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i19 = parcel.readInt();
                            final String string3 = parcel.readString();
                            final int i20 = parcel.readInt();
                            final int i21 = parcel.readInt();
                            Bundle bundle5 = (Bundle) b.a(parcel, Bundle.CREATOR);
                            i4 i4Var6 = (i4) this;
                            if (interfaceC1449qS8 != null) {
                                if (TextUtils.isEmpty(string3)) {
                                    C1005x.g("getChildren(): Ignoring empty parentId");
                                } else if (i20 < 0) {
                                    C1005x.g("getChildren(): Ignoring negative page");
                                } else if (i21 < 1) {
                                    C1005x.g("getChildren(): Ignoring pageSize less than 1");
                                } else {
                                    if (bundle5 != null) {
                                        try {
                                            aVarA = A1.a.a(bundle5);
                                        } catch (RuntimeException e14) {
                                            C1005x.h("Ignoring malformed Bundle for LibraryParams", e14);
                                        }
                                    }
                                    i4Var6.A(interfaceC1449qS8, i19, null, 50003, new H0(new i4.f() { // from class: J4.p3
                                        @Override // J4.i4.f
                                        public final Object g(G2 g10, C1452q2.e eVar, int i22) {
                                            return ((C1377b2) g10).F(eVar, string3, i20, i21, aVarA);
                                        }
                                    }));
                                }
                                break;
                            }
                            return true;
                        case 4004:
                            InterfaceC1449q interfaceC1449qS9 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i22 = parcel.readInt();
                            String string4 = parcel.readString();
                            Bundle bundle6 = (Bundle) b.a(parcel, Bundle.CREATOR);
                            i4 i4Var7 = (i4) this;
                            if (interfaceC1449qS9 != null) {
                                if (TextUtils.isEmpty(string4)) {
                                    C1005x.g("search(): Ignoring empty query");
                                } else {
                                    if (bundle6 != null) {
                                        try {
                                            aVarA = A1.a.a(bundle6);
                                        } catch (RuntimeException e15) {
                                            C1005x.h("Ignoring malformed Bundle for LibraryParams", e15);
                                        }
                                    }
                                    i4Var7.A(interfaceC1449qS9, i22, null, 50005, new H0(new D9.m(string4, aVarA)));
                                }
                                break;
                            }
                            return true;
                        case 4005:
                            InterfaceC1449q interfaceC1449qS10 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i23 = parcel.readInt();
                            String string5 = parcel.readString();
                            int i24 = parcel.readInt();
                            int i25 = parcel.readInt();
                            Bundle bundle7 = (Bundle) b.a(parcel, Bundle.CREATOR);
                            i4 i4Var8 = (i4) this;
                            if (interfaceC1449qS10 != null) {
                                if (TextUtils.isEmpty(string5)) {
                                    C1005x.g("getSearchResult(): Ignoring empty query");
                                } else if (i24 < 0) {
                                    C1005x.g("getSearchResult(): Ignoring negative page");
                                } else if (i25 < 1) {
                                    C1005x.g("getSearchResult(): Ignoring pageSize less than 1");
                                } else {
                                    if (bundle7 != null) {
                                        try {
                                            aVarA = A1.a.a(bundle7);
                                        } catch (RuntimeException e16) {
                                            C1005x.h("Ignoring malformed Bundle for LibraryParams", e16);
                                        }
                                    }
                                    i4Var8.A(interfaceC1449qS10, i23, null, 50006, new H0(new I3.H(i24, i25, aVarA, string5)));
                                }
                                break;
                            }
                            return true;
                        case 4006:
                            InterfaceC1449q interfaceC1449qS11 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i26 = parcel.readInt();
                            String string6 = parcel.readString();
                            Bundle bundle8 = (Bundle) b.a(parcel, Bundle.CREATOR);
                            i4 i4Var9 = (i4) this;
                            if (interfaceC1449qS11 != null) {
                                if (TextUtils.isEmpty(string6)) {
                                    C1005x.g("subscribe(): Ignoring empty parentId");
                                } else {
                                    if (bundle8 != null) {
                                        try {
                                            aVarA = A1.a.a(bundle8);
                                        } catch (RuntimeException e17) {
                                            C1005x.h("Ignoring malformed Bundle for LibraryParams", e17);
                                        }
                                    }
                                    i4Var9.A(interfaceC1449qS11, i26, null, 50001, new H0(new C1332d(string6, aVarA)));
                                }
                                break;
                            }
                            return true;
                        case 4007:
                            InterfaceC1449q interfaceC1449qS12 = InterfaceC1449q.a.s(parcel.readStrongBinder());
                            int i27 = parcel.readInt();
                            String string7 = parcel.readString();
                            i4 i4Var10 = (i4) this;
                            if (interfaceC1449qS12 != null) {
                                if (TextUtils.isEmpty(string7)) {
                                    C1005x.g("unsubscribe(): Ignoring empty parentId");
                                    return true;
                                }
                                i4Var10.A(interfaceC1449qS12, i27, null, 50002, new H0(new C1443o3(string7, 0)));
                                return true;
                            }
                            return true;
                        default:
                            return super.onTransact(i10, parcel, parcel2, i11);
                    }
            }
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }
    }
}
