package p196J4;

import android.app.PendingIntent;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import java.util.List;
import p047C3.C0550x;
import p195J3.C2505j;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: J4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2764q extends IInterface {

    /* JADX INFO: renamed from: J4.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static Object m4586a(Parcel parcel, Parcelable.Creator creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public static void m4587b(Parcel parcel, C6809l0 c6809l0) {
            if (c6809l0 == null) {
                parcel.writeInt(-1);
                return;
            }
            int i10 = c6809l0.f23114d;
            parcel.writeInt(i10);
            for (int i11 = 0; i11 < i10; i11++) {
                m4588c(parcel, (Parcelable) c6809l0.get(i11));
            }
        }

        /* JADX INFO: renamed from: c */
        public static void m4588c(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 0);
            }
        }
    }

    /* JADX INFO: renamed from: B */
    void mo4568B() throws RemoteException;

    /* JADX INFO: renamed from: C3 */
    void mo4569C3(int i10, Bundle bundle, boolean z10) throws RemoteException;

    /* JADX INFO: renamed from: G */
    void mo4570G(int i10, List<Bundle> list) throws RemoteException;

    /* JADX INFO: renamed from: J2 */
    void mo4571J2(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: L1 */
    void mo4572L1(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: M2 */
    void mo4573M2(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: O2 */
    void mo4574O2(int i10, int i11, Bundle bundle, String str) throws RemoteException;

    /* JADX INFO: renamed from: P2 */
    void mo4575P2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    /* JADX INFO: renamed from: Q2 */
    void mo4576Q2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    /* JADX INFO: renamed from: R0 */
    void mo4577R0(int i10, List<Bundle> list) throws RemoteException;

    /* JADX INFO: renamed from: W0 */
    void mo4578W0(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: Y2 */
    void mo4579Y2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException;

    /* JADX INFO: renamed from: o0 */
    void mo4580o0(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: t3 */
    void mo4581t3(int i10, int i11, Bundle bundle, String str) throws RemoteException;

    /* JADX INFO: renamed from: w */
    void mo4582w(int i10) throws RemoteException;

    /* JADX INFO: renamed from: y */
    void mo4583y(int i10, int i11, int i12) throws RemoteException;

    /* JADX INFO: renamed from: z3 */
    void mo4584z3(int i10, Bundle bundle) throws RemoteException;

    /* JADX INFO: renamed from: J4.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a extends Binder implements InterfaceC2764q {

        /* JADX INFO: renamed from: J4.q$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static class C25968a implements InterfaceC2764q {

            /* JADX INFO: renamed from: f */
            public IBinder f9037f;

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: B */
            public final void mo4568B() throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(0);
                    this.f9037f.transact(3006, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: C3 */
            public final void mo4569C3(int i10, Bundle bundle, boolean z10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    parcelObtain.writeInt(z10 ? 1 : 0);
                    this.f9037f.transact(3007, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: G */
            public final void mo4570G(int i10, List<Bundle> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4587b(parcelObtain, (C6809l0) list);
                    this.f9037f.transact(3004, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: J2 */
            public final void mo4571J2(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3009, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: L1 */
            public final void mo4572L1(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: M2 */
            public final void mo4573M2(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3008, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: O2 */
            public final void mo4574O2(int i10, int i11, Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(4001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: P2 */
            public final void mo4575P2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    b.m4588c(parcelObtain, bundle2);
                    this.f9037f.transact(3005, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: Q2 */
            public final void mo4576Q2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    b.m4588c(parcelObtain, bundle2);
                    this.f9037f.transact(3013, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: R0 */
            public final void mo4577R0(int i10, List<Bundle> list) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4587b(parcelObtain, (C6809l0) list);
                    this.f9037f.transact(3016, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: W0 */
            public final void mo4578W0(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3003, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: Y2 */
            public final void mo4579Y2(int i10, Bundle bundle, Bundle bundle2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    b.m4588c(parcelObtain, bundle2);
                    this.f9037f.transact(3010, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.f9037f;
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: o0 */
            public final void mo4580o0(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3001, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: t3 */
            public final void mo4581t3(int i10, int i11, Bundle bundle, String str) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeString(str);
                    parcelObtain.writeInt(i11);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(4002, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: w */
            public final void mo4582w(int i10) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    this.f9037f.transact(3011, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: y */
            public final void mo4583y(int i10, int i11, int i12) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    parcelObtain.writeInt(i11);
                    parcelObtain.writeInt(i12);
                    this.f9037f.transact(3018, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }

            @Override // p196J4.InterfaceC2764q
            /* JADX INFO: renamed from: z3 */
            public final void mo4584z3(int i10, Bundle bundle) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("androidx.media3.session.IMediaController");
                    parcelObtain.writeInt(i10);
                    b.m4588c(parcelObtain, bundle);
                    this.f9037f.transact(3012, parcelObtain, null, 1);
                } finally {
                    parcelObtain.recycle();
                }
            }
        }

        /* JADX INFO: renamed from: s */
        public static InterfaceC2764q m4585s(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaController");
            if (iInterfaceQueryLocalInterface != null && (iInterfaceQueryLocalInterface instanceof InterfaceC2764q)) {
                return (InterfaceC2764q) iInterfaceQueryLocalInterface;
            }
            C25968a c25968a = new C25968a();
            c25968a.f9037f = iBinder;
            return c25968a;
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
                ((BinderC2820z1) this).mo4574O2(parcel.readInt(), parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR), parcel.readString());
                return true;
            }
            if (i10 == 4002) {
                ((BinderC2820z1) this).mo4581t3(parcel.readInt(), parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR), parcel.readString());
                return true;
            }
            switch (i10) {
                case 3001:
                    ((BinderC2820z1) this).mo4580o0(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3002:
                    ((BinderC2820z1) this).mo4572L1(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3003:
                    ((BinderC2820z1) this).mo4578W0(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3004:
                    ((BinderC2820z1) this).mo4570G(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3005:
                    int i12 = parcel.readInt();
                    Parcelable.Creator creator = Bundle.CREATOR;
                    ((BinderC2820z1) this).mo4575P2(i12, (Bundle) b.m4586a(parcel, creator), (Bundle) b.m4586a(parcel, creator));
                    return true;
                case 3006:
                    parcel.readInt();
                    ((BinderC2820z1) this).mo4568B();
                    return true;
                case 3007:
                    ((BinderC2820z1) this).mo4569C3(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR), parcel.readInt() != 0);
                    return true;
                case 3008:
                    ((BinderC2820z1) this).mo4573M2(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3009:
                    ((BinderC2820z1) this).mo4571J2(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3010:
                    int i13 = parcel.readInt();
                    Parcelable.Creator creator2 = Bundle.CREATOR;
                    ((BinderC2820z1) this).mo4579Y2(i13, (Bundle) b.m4586a(parcel, creator2), (Bundle) b.m4586a(parcel, creator2));
                    return true;
                case 3011:
                    ((BinderC2820z1) this).mo4582w(parcel.readInt());
                    return true;
                case 3012:
                    ((BinderC2820z1) this).mo4584z3(parcel.readInt(), (Bundle) b.m4586a(parcel, Bundle.CREATOR));
                    return true;
                case 3013:
                    int i14 = parcel.readInt();
                    Parcelable.Creator creator3 = Bundle.CREATOR;
                    ((BinderC2820z1) this).mo4576Q2(i14, (Bundle) b.m4586a(parcel, creator3), (Bundle) b.m4586a(parcel, creator3));
                    return true;
                case 3014:
                    ((BinderC2820z1) this).m4668A(new C2628S(parcel.readInt(), (PendingIntent) b.m4586a(parcel, PendingIntent.CREATOR)));
                    return true;
                case 3015:
                    parcel.readInt();
                    BinderC2820z1 binderC2820z1 = (BinderC2820z1) this;
                    try {
                        C2787t4.m4643a((Bundle) b.m4586a(parcel, Bundle.CREATOR));
                        binderC2820z1.m4668A(new C2505j());
                    } catch (RuntimeException e10) {
                        C0550x.m1063h("Ignoring malformed Bundle for SessionError", e10);
                    }
                    return true;
                case 3016:
                    ((BinderC2820z1) this).mo4577R0(parcel.readInt(), parcel.createTypedArrayList(Bundle.CREATOR));
                    return true;
                case 3017:
                    final int i15 = parcel.readInt();
                    Parcelable.Creator creator4 = Bundle.CREATOR;
                    Bundle bundle = (Bundle) b.m4586a(parcel, creator4);
                    final Bundle bundle2 = (Bundle) b.m4586a(parcel, creator4);
                    final Bundle bundle3 = (Bundle) b.m4586a(parcel, creator4);
                    BinderC2820z1 binderC2820z2 = (BinderC2820z1) this;
                    if (bundle == null || bundle2 == null) {
                        C0550x.m1062g("Ignoring custom command progress update with null args.");
                    } else {
                        try {
                            final C2775r4 c2775r4M4613a = C2775r4.m4613a(bundle);
                            binderC2820z2.m4668A(new BinderC2820z1.a(i15, c2775r4M4613a, bundle2, bundle3) { // from class: J4.r1

                                /* JADX INFO: renamed from: a */
                                public final /* synthetic */ int f9087a;

                                @Override // p196J4.BinderC2820z1.a
                                /* JADX INFO: renamed from: f */
                                public final void mo3987f(C2694e1 c2694e1) {
                                    C2544B.c cVar;
                                    if (c2694e1.mo4184k() && (cVar = c2694e1.f8603l.get(this.f9087a)) != null) {
                                        cVar.m4205a();
                                    }
                                }
                            });
                        } catch (RuntimeException e11) {
                            C0550x.m1063h("Ignoring malformed Bundle for SessionCommand", e11);
                        }
                    }
                    return true;
                case 3018:
                    ((BinderC2820z1) this).mo4583y(parcel.readInt(), parcel.readInt(), parcel.readInt());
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
