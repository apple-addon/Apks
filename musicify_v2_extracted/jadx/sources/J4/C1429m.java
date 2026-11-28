package J4;

import android.app.PendingIntent;
import android.media.session.MediaSession;
import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: J4.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1429m {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String f8715A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final String f8716B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final String f8717C;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f8718o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f8719p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f8720q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f8721r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f8722s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f8723t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f8724u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f8725v;
    public static final String w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f8726x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f8727y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f8728z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8729a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8730b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r f8731c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final PendingIntent f8732d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final s4 f8733e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final z3.F.a f8734f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z3.F.a f8735g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f8736h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Bundle f8737i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final m4 f8738j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Uf.E<C1394f> f8739k;
    public final Uf.E<C1394f> l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final MediaSession.Token f8740m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Uf.l0 f8741n;

    /* JADX INFO: renamed from: J4.m$a */
    /* JADX INFO: compiled from: MusicApp */
    public final class a extends Binder {
        public a() {
        }
    }

    static {
        int i10 = C3.d0.f1720a;
        f8718o = Integer.toString(0, 36);
        f8719p = Integer.toString(1, 36);
        f8720q = Integer.toString(2, 36);
        f8721r = Integer.toString(9, 36);
        f8722s = Integer.toString(14, 36);
        f8723t = Integer.toString(13, 36);
        f8724u = Integer.toString(3, 36);
        f8725v = Integer.toString(4, 36);
        w = Integer.toString(5, 36);
        f8726x = Integer.toString(6, 36);
        f8727y = Integer.toString(11, 36);
        f8728z = Integer.toString(7, 36);
        f8715A = Integer.toString(8, 36);
        f8716B = Integer.toString(10, 36);
        f8717C = Integer.toString(12, 36);
    }

    public C1429m(int i10, int i11, r rVar, PendingIntent pendingIntent, Uf.E e10, Uf.E e11, Uf.l0 l0Var, s4 s4Var, z3.F.a aVar, z3.F.a aVar2, Bundle bundle, Bundle bundle2, m4 m4Var, MediaSession.Token token) {
        this.f8729a = i10;
        this.f8730b = i11;
        this.f8731c = rVar;
        this.f8732d = pendingIntent;
        this.f8739k = e10;
        this.l = e11;
        this.f8741n = l0Var;
        this.f8733e = s4Var;
        this.f8734f = aVar;
        this.f8735g = aVar2;
        this.f8736h = bundle;
        this.f8737i = bundle2;
        this.f8738j = m4Var;
        this.f8740m = token;
    }

    public static C1429m a(Bundle bundle) {
        Uf.l0 l0VarG;
        Uf.l0 l0VarG2;
        Uf.l0 l0VarG3;
        r rVar;
        IBinder binder = bundle.getBinder(f8716B);
        if (binder instanceof a) {
            return C1429m.this;
        }
        int i10 = bundle.getInt(f8718o, 0);
        int i11 = bundle.getInt(f8715A, 0);
        IBinder binder2 = bundle.getBinder(f8719p);
        binder2.getClass();
        IBinder iBinder = binder2;
        PendingIntent pendingIntent = (PendingIntent) bundle.getParcelable(f8720q);
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f8721r);
        if (parcelableArrayList != null) {
            Uf.E.b bVar = Uf.E.f22670b;
            Uf.E.a aVar = new Uf.E.a();
            for (int i12 = 0; i12 < parcelableArrayList.size(); i12++) {
                Bundle bundle2 = (Bundle) parcelableArrayList.get(i12);
                bundle2.getClass();
                aVar.c(C1394f.i(i11, bundle2));
            }
            l0VarG = aVar.g();
        } else {
            Uf.E.b bVar2 = Uf.E.f22670b;
            l0VarG = Uf.l0.f22820e;
        }
        Uf.l0 l0Var = l0VarG;
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(f8722s);
        if (parcelableArrayList2 != null) {
            Uf.E.b bVar3 = Uf.E.f22670b;
            Uf.E.a aVar2 = new Uf.E.a();
            for (int i13 = 0; i13 < parcelableArrayList2.size(); i13++) {
                Bundle bundle3 = (Bundle) parcelableArrayList2.get(i13);
                bundle3.getClass();
                aVar2.c(C1394f.i(i11, bundle3));
            }
            l0VarG2 = aVar2.g();
        } else {
            Uf.E.b bVar4 = Uf.E.f22670b;
            l0VarG2 = Uf.l0.f22820e;
        }
        Uf.l0 l0Var2 = l0VarG2;
        ArrayList parcelableArrayList3 = bundle.getParcelableArrayList(f8723t);
        if (parcelableArrayList3 != null) {
            Uf.E.b bVar5 = Uf.E.f22670b;
            Uf.E.a aVar3 = new Uf.E.a();
            for (int i14 = 0; i14 < parcelableArrayList3.size(); i14++) {
                Bundle bundle4 = (Bundle) parcelableArrayList3.get(i14);
                bundle4.getClass();
                aVar3.c(C1394f.i(i11, bundle4));
            }
            l0VarG3 = aVar3.g();
        } else {
            Uf.E.b bVar6 = Uf.E.f22670b;
            l0VarG3 = Uf.l0.f22820e;
        }
        Uf.l0 l0Var3 = l0VarG3;
        Bundle bundle5 = bundle.getBundle(f8724u);
        s4 s4VarA = bundle5 == null ? s4.f9000b : s4.a(bundle5);
        Bundle bundle6 = bundle.getBundle(w);
        z3.F.a aVarB = bundle6 == null ? z3.F.a.f86457b : z3.F.a.b(bundle6);
        Bundle bundle7 = bundle.getBundle(f8725v);
        z3.F.a aVarB2 = bundle7 == null ? z3.F.a.f86457b : z3.F.a.b(bundle7);
        Bundle bundleN = C3.d0.n(bundle.getBundle(f8726x));
        Bundle bundleN2 = C3.d0.n(bundle.getBundle(f8727y));
        Bundle bundle8 = bundle.getBundle(f8728z);
        m4 m4VarR = bundle8 == null ? m4.f8755H : m4.r(i11, bundle8);
        MediaSession.Token token = (MediaSession.Token) bundle.getParcelable(f8717C);
        Bundle bundle9 = bundleN2;
        int i15 = r.a.f8976f;
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("androidx.media3.session.IMediaSession");
        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof r)) {
            r.a.C0074a c0074a = new r.a.C0074a();
            c0074a.f8977f = iBinder;
            rVar = c0074a;
        } else {
            rVar = (r) iInterfaceQueryLocalInterface;
        }
        if (bundleN == null) {
            bundleN = Bundle.EMPTY;
        }
        Bundle bundle10 = bundleN;
        if (bundle9 == null) {
            bundle9 = Bundle.EMPTY;
        }
        return new C1429m(i10, i11, rVar, pendingIntent, l0Var, l0Var2, l0Var3, s4VarA, aVarB2, aVarB, bundle10, bundle9, m4VarR, token);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Bundle b(int i10) {
        Bundle bundle = new Bundle();
        bundle.putInt(f8718o, this.f8729a);
        bundle.putBinder(f8719p, this.f8731c.asBinder());
        bundle.putParcelable(f8720q, this.f8732d);
        Uf.E<C1394f> e10 = this.f8739k;
        boolean zIsEmpty = e10.isEmpty();
        String str = f8721r;
        if (!zIsEmpty) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>(e10.size());
            Iterator<C1394f> it = e10.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().o(i10));
            }
            bundle.putParcelableArrayList(str, arrayList);
        }
        Uf.E<C1394f> e11 = this.l;
        if (!e11.isEmpty()) {
            if (i10 >= 7) {
                ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>(e11.size());
                Iterator<C1394f> it2 = e11.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(it2.next().o(i10));
                }
                bundle.putParcelableArrayList(f8722s, arrayList2);
            } else {
                Uf.l0 l0VarJ = C1394f.j(e11, true, true, 9);
                ArrayList<? extends Parcelable> arrayList3 = new ArrayList<>(l0VarJ.f22822d);
                Uf.E.b bVarListIterator = l0VarJ.listIterator(0);
                while (bVarListIterator.hasNext()) {
                    arrayList3.add(((C1394f) bVarListIterator.next()).o(i10));
                }
                bundle.putParcelableArrayList(str, arrayList3);
            }
        }
        Uf.l0 l0Var = this.f8741n;
        if (!l0Var.isEmpty()) {
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>(l0Var.f22822d);
            Uf.E.b bVarListIterator2 = l0Var.listIterator(0);
            while (bVarListIterator2.hasNext()) {
                arrayList4.add(((C1394f) bVarListIterator2.next()).o(i10));
            }
            bundle.putParcelableArrayList(f8723t, arrayList4);
        }
        bundle.putBundle(f8724u, this.f8733e.b());
        z3.F.a aVar = this.f8734f;
        bundle.putBundle(f8725v, aVar.c());
        z3.F.a aVar2 = this.f8735g;
        bundle.putBundle(w, aVar2.c());
        bundle.putBundle(f8726x, this.f8736h);
        bundle.putBundle(f8727y, this.f8737i);
        bundle.putBundle(f8728z, this.f8738j.q(k4.d(aVar, aVar2), false, false).t(i10));
        bundle.putInt(f8715A, this.f8730b);
        MediaSession.Token token = this.f8740m;
        if (token != null) {
            bundle.putParcelable(f8717C, token);
        }
        return bundle;
    }
}
