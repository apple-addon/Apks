package J4;

import C3.C1005x;
import J3.C1344j;
import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;

/* JADX INFO: renamed from: J4.q, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC1449q extends IInterface {

    /* JADX INFO: renamed from: J4.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        public static Object a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        public static void b(Parcel parcel, Uf.l0 l0Var) {
            if (l0Var == null) {
                parcel.writeInt(-1);
                return;
            }
            int i10 = l0Var.f22822d;
            parcel.writeInt(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                c(parcel, (Parcelable) l0Var.get(i11));
            }
        }

        public static void c(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
            }
        }
    }

    void B() throws RemoteException;

    void C3(int i10, Bundle bundle, boolean z10) throws RemoteException;

    void G(int i10, List<Bundle> list) throws RemoteException;

    void J2(int i10, Bundle bundle) throws RemoteException;

    void L1(int i10, Bundle bundle) throws RemoteException;

    void M2(int i10, Bundle bundle) throws RemoteException;

    void O2(int i10, int i11, Bundle bundle, String str) throws RemoteException;

    void P2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    void Q2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    void R0(int i10, List<Bundle> list) throws RemoteException;

    void W0(int i10, Bundle bundle) throws RemoteException;

    void Y2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    void o0(int i10, Bundle bundle) throws RemoteException;

    void t3(int i10, int i11, Bundle bundle, String str) throws RemoteException;

    void w(int i10) throws RemoteException;

    void y(int i10, int i11, int i12) throws RemoteException;

    void z3(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: J4.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC1449q {

        /* JADX INFO: renamed from: J4.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C0073a implements InterfaceC1449q {

            /* JADX INFO: renamed from: f, reason: collision with root package name */
            public IBinder f8930f;

            @Override // J4.InterfaceC1449q
            public final void B() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(0);
                    this.f8930f.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void C3(int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f8930f.transact(3007, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void G(int i10, List<Bundle> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, (Uf.l0) list);
                    this.f8930f.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void J2(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void L1(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void M2(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void O2(int i10, int i11, Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(4001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void P2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    b.c(parcelObtain, bundle2);
                    this.f8930f.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void Q2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    b.c(parcelObtain, bundle2);
                    this.f8930f.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void R0(int i10, List<Bundle> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.b(parcelObtain, (Uf.l0) list);
                    this.f8930f.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void W0(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void Y2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    b.c(parcelObtain, bundle2);
                    this.f8930f.transact(3010, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f8930f;
            }

            @Override // J4.InterfaceC1449q
            public final void o0(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void t3(int i10, int i11, Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(4002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void w(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    this.f8930f.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void y(int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f8930f.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // J4.InterfaceC1449q
            public final void z3(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.c(parcelObtain, bundle);
                    this.f8930f.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        public static InterfaceC1449q s(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC1449q)) {
                return (InterfaceC1449q) iInterfaceQueryLocalInterface;
            }
            C0073a c0073a = new C0073a();
            c0073a.f8930f = iBinder;
            return c0073a;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i10, Parcel parcel, Parcel parcel2, int i11) throws RemoteException {
            if (i10 >= 1 && i10 <= 16777215) {
                parcel.enforceInterface("androidx.media3.session.IMediaController");
            }
            if (i10 == 1598968902) {
                parcel2.writeString("androidx.media3.session.IMediaController");
                return true;
            }
            if (i10 == 4001) {
                ((BinderC1495z1) this).O2(parcel.readInt(), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readString());
                return true;
            }
            if (i10 == 4002) {
                ((BinderC1495z1) this).t3(parcel.readInt(), parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readString());
                return true;
            }
            switch (i10) {
                case 3001:
                    ((BinderC1495z1) this).o0(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3002:
                    ((BinderC1495z1) this).L1(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3003:
                    ((BinderC1495z1) this).W0(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3004:
                    ((BinderC1495z1) this).G(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3005:
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ((BinderC1495z1) this).P2(i12, (Bundle) b.a(parcel, creator), (Bundle) b.a(parcel, creator));
                    return true;
                case 3006:
                    parcel.readInt();
                    ((BinderC1495z1) this).B();
                    return true;
                case 3007:
                    ((BinderC1495z1) this).C3(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3008:
                    ((BinderC1495z1) this).M2(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3009:
                    ((BinderC1495z1) this).J2(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3010:
                    int i13 = parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    ((BinderC1495z1) this).Y2(i13, (Bundle) b.a(parcel, creator2), (Bundle) b.a(parcel, creator2));
                    return true;
                case 3011:
                    ((BinderC1495z1) this).w(parcel.readInt());
                    return true;
                case 3012:
                    ((BinderC1495z1) this).z3(parcel.readInt(), (Bundle) b.a(parcel, Bundle.CREATOR));
                    return true;
                case 3013:
                    int i14 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    ((BinderC1495z1) this).Q2(i14, (Bundle) b.a(parcel, creator3), (Bundle) b.a(parcel, creator3));
                    return true;
                case 3014:
                    ((BinderC1495z1) this).A(new S(parcel.readInt(), (PendingIntent) b.a(parcel, PendingIntent.CREATOR)));
                    return true;
                case 3015:
                    parcel.readInt();
                    BinderC1495z1 binderC1495z1 = (BinderC1495z1) this;
                    try {
                        t4.a((Bundle) b.a(parcel, Bundle.CREATOR));
                        binderC1495z1.A(new C1344j());
                    } catch (RuntimeException e10) {
                        C1005x.h("Ignoring malformed Bundle for SessionError", e10);
                    }
                    return true;
                case 3016:
                    ((BinderC1495z1) this).R0(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3017:
                    final int i15 = parcel.readInt();
                    Parcelable.Creator creator4 = Bundle.CREATOR;
                    Bundle bundle = (Bundle) b.a(parcel, creator4);
                    final Bundle bundle2 = (Bundle) b.a(parcel, creator4);
                    final Bundle bundle3 = (Bundle) b.a(parcel, creator4);
                    BinderC1495z1 binderC1495z2 = (BinderC1495z1) this;
                    if (bundle == null || bundle2 == null) {
                        C1005x.g("Ignoring custom command progress update with null args.");
                    } else {
                        try {
                            final r4 r4VarA = r4.a(bundle);
                            binderC1495z2.A(new BinderC1495z1.a(i15, r4VarA, bundle2, bundle3) { // from class: J4.r1

                                /* JADX INFO: renamed from: a, reason: collision with root package name */
                                public final /* synthetic */ int f8979a;

                                @Override // J4.BinderC1495z1.a
                                public final void f(C1391e1 c1391e1) {
                                    B.c cVar;
                                    if (c1391e1.k() && (cVar = c1391e1.l.get(this.f8979a)) != null) {
                                        cVar.a();
                                    }
                                }
                            });
                        } catch (RuntimeException e11) {
                            C1005x.h("Ignoring malformed Bundle for SessionCommand", e11);
                        }
                    }
                    return true;
                case 3018:
                    ((BinderC1495z1) this).y(parcel.readInt(), parcel.readInt(), parcel.readInt());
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
