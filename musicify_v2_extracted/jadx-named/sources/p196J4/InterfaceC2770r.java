package p196J4;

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
import p047C3.C0550x;
import p075D9.C0836m;
import p122Fd.C1415b;
import p174I3.C2187G;
import p174I3.C2188H;
import p174I3.C2193M;
import p195J3.C2448C;
import p195J3.C2493d;
import p987z3.AbstractC25706G;
import p987z3.C25744w;

/* JADX INFO: renamed from: J4.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2770r extends IInterface {

    /* JADX INFO: renamed from: J4.r$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Object m4611a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static void m4612b(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
            }
        }
    }

    /* JADX INFO: renamed from: A2 */
    void mo4388A2(InterfaceC2764q interfaceC2764q, int i10, boolean z10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: B1 */
    void mo4389B1(InterfaceC2764q interfaceC2764q, int i10, int i11, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: B2 */
    void mo4390B2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, long j10) throws RemoteException;

    /* JADX INFO: renamed from: B3 */
    void mo4391B3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: F */
    void mo4392F(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: F1 */
    void mo4393F1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: G2 */
    void mo4394G2(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: H */
    void mo4395H(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: H0 */
    void mo4396H0(InterfaceC2764q interfaceC2764q, int i10, int i11, long j10) throws RemoteException;

    /* JADX INFO: renamed from: H1 */
    void mo4397H1(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: I1 */
    void mo4398I1(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: I2 */
    void mo4399I2(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: J1 */
    void mo4400J1(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12, IBinder iBinder) throws RemoteException;

    /* JADX INFO: renamed from: K1 */
    void mo4401K1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, Bundle bundle2, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: L */
    void mo4402L(InterfaceC2764q interfaceC2764q, int i10, Surface surface, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: L3 */
    void mo4403L3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: M */
    void mo4404M(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: N2 */
    void mo4406N2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: O */
    void mo4408O(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: O0 */
    void mo4409O0(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: P0 */
    void mo4411P0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    /* JADX INFO: renamed from: S */
    void mo4413S(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: T2 */
    void mo4415T2(InterfaceC2764q interfaceC2764q, int i10, int i11, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: U */
    void mo4417U(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: U2 */
    void mo4418U2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12, int i13) throws RemoteException;

    /* JADX INFO: renamed from: V */
    void mo4419V(InterfaceC2764q interfaceC2764q, int i10, Surface surface) throws RemoteException;

    /* JADX INFO: renamed from: X */
    void mo4420X(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: X2 */
    void mo4421X2(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: Y */
    void mo4422Y(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder) throws RemoteException;

    /* JADX INFO: renamed from: a0 */
    void mo4423a0(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: b1 */
    void mo4424b1(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: b3 */
    void mo4425b3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: c1 */
    void mo4426c1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: d1 */
    void mo4427d1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: e0 */
    void mo4428e0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: e1 */
    void mo4429e1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: e3 */
    void mo4430e3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: f0 */
    void mo4431f0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: f1 */
    void mo4432f1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: f3 */
    void mo4433f3(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: g3 */
    void mo4434g3(InterfaceC2764q interfaceC2764q, int i10, float f10) throws RemoteException;

    /* JADX INFO: renamed from: i0 */
    void mo4435i0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: j0 */
    void mo4436j0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: k2 */
    void mo4437k2(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: l2 */
    void mo4438l2(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, int i11, long j10) throws RemoteException;

    /* JADX INFO: renamed from: p0 */
    void mo4439p0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: p1 */
    void mo4440p1(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: p3 */
    void mo4441p3(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException;

    /* JADX INFO: renamed from: q1 */
    void mo4442q1(InterfaceC2764q interfaceC2764q, int i10, int i11, IBinder iBinder) throws RemoteException;

    /* JADX INFO: renamed from: s3 */
    void mo4444s3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: t1 */
    void mo4445t1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException;

    /* JADX INFO: renamed from: t2 */
    void mo4446t2(InterfaceC2764q interfaceC2764q, int i10, long j10) throws RemoteException;

    /* JADX INFO: renamed from: u1 */
    void mo4447u1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: x2 */
    void mo4448x2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: y0 */
    void mo4449y0(InterfaceC2764q interfaceC2764q) throws RemoteException;

    /* JADX INFO: renamed from: y2 */
    void mo4450y2(InterfaceC2764q interfaceC2764q, int i10, float f10) throws RemoteException;

    /* JADX INFO: renamed from: z2 */
    void mo4451z2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: J4.r$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC2770r {

        /* JADX INFO: renamed from: f */
        public static final /* synthetic */ int f9084f = 0;

        /* JADX INFO: renamed from: J4.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25969a implements InterfaceC2770r {

            /* JADX INFO: renamed from: f */
            public IBinder f9085f;

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: A2 */
            public final void mo4388A2(InterfaceC2764q interfaceC2764q, int i10, boolean z10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3054, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: B1 */
            public final void mo4389B1(InterfaceC2764q interfaceC2764q, int i10, int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3030, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: B2 */
            public final void mo4390B2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    parcelObtain.writeLong(j10);
                    this.f9085f.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: B3 */
            public final void mo4391B3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: F */
            public final void mo4392F(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3019, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: F1 */
            public final void mo4393F1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3040, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: G2 */
            public final void mo4394G2(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3026, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: H */
            public final void mo4395H(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3035, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: H0 */
            public final void mo4396H0(InterfaceC2764q interfaceC2764q, int i10, int i11, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f9085f.transact(3039, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: H1 */
            public final void mo4397H1(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9085f.transact(3020, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: I1 */
            public final void mo4398I1(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(1);
                    this.f9085f.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: I2 */
            public final void mo4399I2(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9085f.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: J1 */
            public final void mo4400J1(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f9085f.transact(3056, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: K1 */
            public final void mo4401K1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, Bundle bundle2, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    b.m4612b(parcelObtain, bundle2);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9085f.transact(LeasePlaybackResponse.LEASE_ERROR_NO_LEASE, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: L */
            public final void mo4402L(InterfaceC2764q interfaceC2764q, int i10, Surface surface, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, surface);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9085f.transact(3061, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: L3 */
            public final void mo4403L3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3047, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: M */
            public final void mo4404M(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3042, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: N2 */
            public final void mo4406N2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9085f.transact(3022, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: O */
            public final void mo4408O(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3027, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: O0 */
            public final void mo4409O0(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3037, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: P0 */
            public final void mo4411P0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    b.m4612b(parcelObtain, bundle2);
                    this.f9085f.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: S */
            public final void mo4413S(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9085f.transact(3051, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: T2 */
            public final void mo4415T2(InterfaceC2764q interfaceC2764q, int i10, int i11, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3055, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: U */
            public final void mo4417U(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3041, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: U2 */
            public final void mo4418U2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12, int i13) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    parcelObtain.writeInt(i13);
                    this.f9085f.transact(3023, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: V */
            public final void mo4419V(InterfaceC2764q interfaceC2764q, int i10, Surface surface) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, surface);
                    this.f9085f.transact(3044, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: X */
            public final void mo4420X(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3017, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: X2 */
            public final void mo4421X2(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3043, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: Y */
            public final void mo4422Y(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f9085f.transact(3031, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: a0 */
            public final void mo4423a0(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9085f.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f9085f;
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: b1 */
            public final void mo4424b1(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: b3 */
            public final void mo4425b3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(LeasePlaybackResponse.LEASE_ERROR_SLOT, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: c1 */
            public final void mo4426c1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3015, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: d1 */
            public final void mo4427d1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3024, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: e0 */
            public final void mo4428e0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3021, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: e1 */
            public final void mo4429e1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3007, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: e3 */
            public final void mo4430e3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3046, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: f0 */
            public final void mo4431f0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3036, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: f1 */
            public final void mo4432f1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3034, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: f3 */
            public final void mo4433f3(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    parcelObtain.writeInt(1);
                    this.f9085f.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: g3 */
            public final void mo4434g3(InterfaceC2764q interfaceC2764q, int i10, float f10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f9085f.transact(3028, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: i0 */
            public final void mo4435i0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3033, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: j0 */
            public final void mo4436j0(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3025, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: k2 */
            public final void mo4437k2(InterfaceC2764q interfaceC2764q, int i10, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9085f.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: l2 */
            public final void mo4438l2(InterfaceC2764q interfaceC2764q, int i10, IBinder iBinder, int i11, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeStrongBinder(iBinder);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeLong(j10);
                    this.f9085f.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: p0 */
            public final void mo4439p0(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3048, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: p1 */
            public final void mo4440p1(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3052, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: p3 */
            public final void mo4441p3(InterfaceC2764q interfaceC2764q, int i10, int i11) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    this.f9085f.transact(3053, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: q1 */
            public final void mo4442q1(InterfaceC2764q interfaceC2764q, int i10, int i11, IBinder iBinder) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeStrongBinder(iBinder);
                    this.f9085f.transact(3032, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: s3 */
            public final void mo4444s3(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3058, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: t1 */
            public final void mo4445t1(InterfaceC2764q interfaceC2764q, int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    this.f9085f.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: t2 */
            public final void mo4446t2(InterfaceC2764q interfaceC2764q, int i10, long j10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeLong(j10);
                    this.f9085f.transact(3038, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: u1 */
            public final void mo4447u1(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9085f.transact(3057, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: x2 */
            public final void mo4448x2(InterfaceC2764q interfaceC2764q, int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9085f.transact(LeasePlaybackResponse.LEASE_ERROR_ABUSE, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: y0 */
            public final void mo4449y0(InterfaceC2764q interfaceC2764q) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    this.f9085f.transact(3045, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: y2 */
            public final void mo4450y2(InterfaceC2764q interfaceC2764q, int i10, float f10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeFloat(f10);
                    this.f9085f.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2770r
            /* JADX INFO: renamed from: z2 */
            public final void mo4451z2(InterfaceC2764q interfaceC2764q, int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC2764q);
                    parcelObtain.writeInt(i10);
                    b.m4612b(parcelObtain, bundle);
                    this.f9085f.transact(3014, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            C2767q2.e eVarM4465g;
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaSession");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaSession");
                return true;
            }
            switch (i10) {
                case 3002:
                    ((BinderC2721i4) this).mo4450y2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3003:
                    ((BinderC2721i4) this).mo4424b1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3004:
                    ((BinderC2721i4) this).mo4391B3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3005:
                    ((BinderC2721i4) this).mo4445t1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3006:
                    ((BinderC2721i4) this).mo4423a0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3007:
                    ((BinderC2721i4) this).mo4433f3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR), true);
                    return true;
                case 3008:
                    ((BinderC2721i4) this).mo4390B2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR), parcel.readLong());
                    return true;
                case 3009:
                    ((BinderC2721i4) this).mo4433f3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3010:
                    ((BinderC2721i4) this).mo4398I1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), true);
                    return true;
                case 3011:
                    ((BinderC2721i4) this).mo4398I1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt() != 0);
                    return true;
                case 3012:
                    ((BinderC2721i4) this).mo4438l2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3013:
                    ((BinderC2721i4) this).mo4399I2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3014:
                    ((BinderC2721i4) this).mo4451z2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3015:
                    ((BinderC2721i4) this).mo4426c1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3016:
                    InterfaceC2764q interfaceC2764qM4585s = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ((BinderC2721i4) this).mo4401K1(interfaceC2764qM4585s, i12, (Bundle) b.m4611a(parcel, creator), (Bundle) b.m4611a(parcel, creator), false);
                    return true;
                case 3017:
                    ((BinderC2721i4) this).mo4420X(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3018:
                    ((BinderC2721i4) this).mo4437k2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0);
                    return true;
                case 3019:
                    ((BinderC2721i4) this).mo4392F(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3020:
                    ((BinderC2721i4) this).mo4397H1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3021:
                    ((BinderC2721i4) this).mo4428e0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3022:
                    ((BinderC2721i4) this).mo4406N2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3023:
                    ((BinderC2721i4) this).mo4418U2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3024:
                    ((BinderC2721i4) this).mo4427d1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3025:
                    ((BinderC2721i4) this).mo4436j0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3026:
                    ((BinderC2721i4) this).mo4394G2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3027:
                    ((BinderC2721i4) this).mo4408O(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3028:
                    ((BinderC2721i4) this).mo4434g3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readFloat());
                    return true;
                case 3029:
                    InterfaceC2764q interfaceC2764qM4585s2 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                    int i13 = parcel.readInt();
                    Bundle bundle = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                    BinderC2721i4 binderC2721i4 = (BinderC2721i4) this;
                    if (interfaceC2764qM4585s2 != null && bundle != null && (eVarM4465g = binderC2721i4.f8724h.m4465g(interfaceC2764qM4585s2.asBinder())) != null) {
                        try {
                            binderC2721i4.m4412P3(eVarM4465g, i13, 20, new C1415b(new C2657X3(new C2187G(C25744w.m32159b(eVarM4465g.f9067c, bundle), 3), new C2448C()), 4));
                        } catch (RuntimeException e10) {
                            C0550x.m1063h("Ignoring malformed Bundle for MediaItem", e10);
                        }
                    }
                    return true;
                case 3030:
                    ((BinderC2721i4) this).mo4389B1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3031:
                    ((BinderC2721i4) this).mo4422Y(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3032:
                    ((BinderC2721i4) this).mo4442q1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3033:
                    ((BinderC2721i4) this).mo4435i0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3034:
                    ((BinderC2721i4) this).mo4432f1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3035:
                    ((BinderC2721i4) this).mo4395H(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3036:
                    ((BinderC2721i4) this).mo4431f0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3037:
                    ((BinderC2721i4) this).mo4409O0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3038:
                    ((BinderC2721i4) this).mo4446t2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readLong());
                    return true;
                case 3039:
                    ((BinderC2721i4) this).mo4396H0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readLong());
                    return true;
                case 3040:
                    ((BinderC2721i4) this).mo4393F1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3041:
                    ((BinderC2721i4) this).mo4417U(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3042:
                    ((BinderC2721i4) this).mo4404M(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3043:
                    ((BinderC2721i4) this).mo4421X2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3044:
                    ((BinderC2721i4) this).mo4419V(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Surface) b.m4611a(parcel, Surface.CREATOR));
                    return true;
                case 3045:
                    ((BinderC2721i4) this).mo4449y0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()));
                    return true;
                case 3046:
                    ((BinderC2721i4) this).mo4430e3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3047:
                    ((BinderC2721i4) this).mo4403L3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case 3048:
                    ((BinderC2721i4) this).mo4439p0(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3049:
                    InterfaceC2764q interfaceC2764qM4585s3 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                    int i14 = parcel.readInt();
                    final String string = parcel.readString();
                    Bundle bundle2 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                    BinderC2721i4 binderC2721i5 = (BinderC2721i4) this;
                    if (interfaceC2764qM4585s3 != null && string != null && bundle2 != null) {
                        if (TextUtils.isEmpty(string)) {
                            C0550x.m1062g("setRatingWithMediaId(): Ignoring empty mediaId");
                        } else {
                            try {
                                final AbstractC25706G abstractC25706GM32086a = AbstractC25706G.m32086a(bundle2);
                                binderC2721i5.m4387A(interfaceC2764qM4585s3, i14, null, 40010, new C1415b(new BinderC2721i4.f() { // from class: J4.I3
                                    @Override // p196J4.BinderC2721i4.f
                                    /* JADX INFO: renamed from: g */
                                    public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i15) {
                                        String str = string;
                                        AbstractC25706G abstractC25706G = abstractC25706GM32086a;
                                        return c2572g2.f8172e.mo4598d(c2572g2.f8178k, c2572g2.m4235z(eVar), str, abstractC25706G);
                                    }
                                }, 4));
                            } catch (RuntimeException e11) {
                                C0550x.m1063h("Ignoring malformed Bundle for Rating", e11);
                            }
                        }
                    }
                    return true;
                case 3050:
                    InterfaceC2764q interfaceC2764qM4585s4 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                    int i15 = parcel.readInt();
                    Bundle bundle3 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                    BinderC2721i4 binderC2721i6 = (BinderC2721i4) this;
                    if (interfaceC2764qM4585s4 != null && bundle3 != null) {
                        try {
                            binderC2721i6.m4387A(interfaceC2764qM4585s4, i15, null, 40010, new C1415b(new C2605N0(AbstractC25706G.m32086a(bundle3), 3), 4));
                        } catch (RuntimeException e12) {
                            C0550x.m1063h("Ignoring malformed Bundle for Rating", e12);
                        }
                    }
                    return true;
                case 3051:
                    ((BinderC2721i4) this).mo4413S(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                case 3052:
                    ((BinderC2721i4) this).mo4440p1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3053:
                    ((BinderC2721i4) this).mo4441p3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt());
                    return true;
                case 3054:
                    ((BinderC2721i4) this).mo4388A2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt() != 0, parcel.readInt());
                    return true;
                case 3055:
                    ((BinderC2721i4) this).mo4415T2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR));
                    return true;
                case 3056:
                    ((BinderC2721i4) this).mo4400J1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readStrongBinder());
                    return true;
                case 3057:
                    ((BinderC2721i4) this).mo4447u1(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Bundle) b.m4611a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3058:
                    ((BinderC2721i4) this).mo4444s3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_SLOT /* 3059 */:
                    ((BinderC2721i4) this).mo4425b3(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_NO_LEASE /* 3060 */:
                    InterfaceC2764q interfaceC2764qM4585s5 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                    int i16 = parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    ((BinderC2721i4) this).mo4401K1(interfaceC2764qM4585s5, i16, (Bundle) b.m4611a(parcel, creator2), (Bundle) b.m4611a(parcel, creator2), parcel.readInt() != 0);
                    return true;
                case 3061:
                    ((BinderC2721i4) this).mo4402L(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), (Surface) b.m4611a(parcel, Surface.CREATOR), parcel.readInt(), parcel.readInt());
                    return true;
                case LeasePlaybackResponse.LEASE_ERROR_ABUSE /* 3062 */:
                    ((BinderC2721i4) this).mo4448x2(InterfaceC2764q.a.m4585s(parcel.readStrongBinder()), parcel.readInt(), parcel.readInt(), parcel.readInt());
                    return true;
                default:
                    final AbstractServiceC2541A1.a aVarM4058a = null;
                    switch (i10) {
                        case 4001:
                            InterfaceC2764q interfaceC2764qM4585s6 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i17 = parcel.readInt();
                            Bundle bundle4 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                            BinderC2721i4 binderC2721i7 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s6 != null) {
                                if (bundle4 != null) {
                                    try {
                                        aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle4);
                                    } catch (RuntimeException e13) {
                                        C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e13);
                                    }
                                }
                                binderC2721i7.m4387A(interfaceC2764qM4585s6, i17, null, 50000, new C2575H0(new C2193M(aVarM4058a)));
                                break;
                            }
                            return true;
                        case 4002:
                            InterfaceC2764q interfaceC2764qM4585s7 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i18 = parcel.readInt();
                            String string2 = parcel.readString();
                            BinderC2721i4 binderC2721i8 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s7 != null) {
                                if (TextUtils.isEmpty(string2)) {
                                    C0550x.m1062g("getItem(): Ignoring empty mediaId");
                                    return true;
                                }
                                binderC2721i8.m4387A(interfaceC2764qM4585s7, i18, null, 50004, new C2575H0(new C2617P2(string2)));
                                return true;
                            }
                            return true;
                        case 4003:
                            InterfaceC2764q interfaceC2764qM4585s8 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i19 = parcel.readInt();
                            final String string3 = parcel.readString();
                            final int i20 = parcel.readInt();
                            final int i21 = parcel.readInt();
                            Bundle bundle5 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                            BinderC2721i4 binderC2721i9 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s8 != null) {
                                if (TextUtils.isEmpty(string3)) {
                                    C0550x.m1062g("getChildren(): Ignoring empty parentId");
                                } else if (i20 < 0) {
                                    C0550x.m1062g("getChildren(): Ignoring negative page");
                                } else if (i21 < 1) {
                                    C0550x.m1062g("getChildren(): Ignoring pageSize less than 1");
                                } else {
                                    if (bundle5 != null) {
                                        try {
                                            aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle5);
                                        } catch (RuntimeException e14) {
                                            C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e14);
                                        }
                                    }
                                    binderC2721i9.m4387A(interfaceC2764qM4585s8, i19, null, 50003, new C2575H0(new BinderC2721i4.f() { // from class: J4.p3
                                        @Override // p196J4.BinderC2721i4.f
                                        /* JADX INFO: renamed from: g */
                                        public final Object mo1488g(C2572G2 c2572g2, C2767q2.e eVar, int i22) {
                                            return ((C2677b2) c2572g2).m4316F(eVar, string3, i20, i21, aVarM4058a);
                                        }
                                    }));
                                }
                                break;
                            }
                            return true;
                        case 4004:
                            InterfaceC2764q interfaceC2764qM4585s9 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i22 = parcel.readInt();
                            String string4 = parcel.readString();
                            Bundle bundle6 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                            BinderC2721i4 binderC2721i10 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s9 != null) {
                                if (TextUtils.isEmpty(string4)) {
                                    C0550x.m1062g("search(): Ignoring empty query");
                                } else {
                                    if (bundle6 != null) {
                                        try {
                                            aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle6);
                                        } catch (RuntimeException e15) {
                                            C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e15);
                                        }
                                    }
                                    binderC2721i10.m4387A(interfaceC2764qM4585s9, i22, null, 50005, new C2575H0(new C0836m(string4, aVarM4058a)));
                                }
                                break;
                            }
                            return true;
                        case 4005:
                            InterfaceC2764q interfaceC2764qM4585s10 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i23 = parcel.readInt();
                            String string5 = parcel.readString();
                            int i24 = parcel.readInt();
                            int i25 = parcel.readInt();
                            Bundle bundle7 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                            BinderC2721i4 binderC2721i11 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s10 != null) {
                                if (TextUtils.isEmpty(string5)) {
                                    C0550x.m1062g("getSearchResult(): Ignoring empty query");
                                } else if (i24 < 0) {
                                    C0550x.m1062g("getSearchResult(): Ignoring negative page");
                                } else if (i25 < 1) {
                                    C0550x.m1062g("getSearchResult(): Ignoring pageSize less than 1");
                                } else {
                                    if (bundle7 != null) {
                                        try {
                                            aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle7);
                                        } catch (RuntimeException e16) {
                                            C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e16);
                                        }
                                    }
                                    binderC2721i11.m4387A(interfaceC2764qM4585s10, i23, null, 50006, new C2575H0(new C2188H(i24, i25, aVarM4058a, string5)));
                                }
                                break;
                            }
                            return true;
                        case 4006:
                            InterfaceC2764q interfaceC2764qM4585s11 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i26 = parcel.readInt();
                            String string6 = parcel.readString();
                            Bundle bundle8 = (Bundle) b.m4611a(parcel, Bundle.CREATOR);
                            BinderC2721i4 binderC2721i12 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s11 != null) {
                                if (TextUtils.isEmpty(string6)) {
                                    C0550x.m1062g("subscribe(): Ignoring empty parentId");
                                } else {
                                    if (bundle8 != null) {
                                        try {
                                            aVarM4058a = AbstractServiceC2541A1.a.m4058a(bundle8);
                                        } catch (RuntimeException e17) {
                                            C0550x.m1063h("Ignoring malformed Bundle for LibraryParams", e17);
                                        }
                                    }
                                    binderC2721i12.m4387A(interfaceC2764qM4585s11, i26, null, 50001, new C2575H0(new C2493d(string6, aVarM4058a)));
                                }
                                break;
                            }
                            return true;
                        case 4007:
                            InterfaceC2764q interfaceC2764qM4585s12 = InterfaceC2764q.a.m4585s(parcel.readStrongBinder());
                            int i27 = parcel.readInt();
                            String string7 = parcel.readString();
                            BinderC2721i4 binderC2721i13 = (BinderC2721i4) this;
                            if (interfaceC2764qM4585s12 != null) {
                                if (TextUtils.isEmpty(string7)) {
                                    C0550x.m1062g("unsubscribe(): Ignoring empty parentId");
                                    return true;
                                }
                                binderC2721i13.m4387A(interfaceC2764qM4585s12, i27, null, 50002, new C2575H0(new C2756o3(string7, 0)));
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
