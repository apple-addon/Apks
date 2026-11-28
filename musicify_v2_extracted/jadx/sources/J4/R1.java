package J4;

import C3.C0996n;
import C3.C1005x;
import I3.C1300v;
import K4.C1624d;
import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.RemoteException;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Log;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p509z3.C7059w;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R1 extends ServiceC1438n3 {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C1377b2 f8243x;

    /* JADX INFO: compiled from: MusicApp */
    public final class a implements C1452q2.d {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.B.b f8245b;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f8244a = new Object();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f8246c = new ArrayList();

        public a(K4.B.b bVar) {
            this.f8245b = bVar;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof a) {
                return Objects.equals(this.f8245b, ((a) obj).f8245b);
            }
            return false;
        }

        @Override // J4.C1452q2.d
        public final void g(int i10, int i11, A1.a aVar, String str) throws RemoteException {
            Bundle bundle = aVar != null ? aVar.f7985a : null;
            if (bundle == null) {
                bundle = Bundle.EMPTY;
            }
            R1 r10 = R1.this;
            r10.getClass();
            K4.B.b bVar = this.f8245b;
            if (bVar == null) {
                throw new IllegalArgumentException("remoteUserInfo cannot be null in notifyChildrenChanged");
            }
            if (str == null) {
                throw new IllegalArgumentException("parentId cannot be null in notifyChildrenChanged");
            }
            if (bundle == null) {
                throw new IllegalArgumentException("options cannot be null in notifyChildrenChanged");
            }
            K4.g.f fVar = r10.f10565a;
            fVar.getClass();
            K4.g.this.f10571g.post(new K4.m(fVar, bVar, str, bundle));
        }

        public final int hashCode() {
            return Objects.hash(this.f8245b);
        }

        @Override // J4.C1452q2.d
        public final void i(int i10, int i11, A1.a aVar, String str) throws RemoteException {
            ArrayList arrayList = new ArrayList();
            synchronized (this.f8244a) {
                try {
                    for (int size = this.f8246c.size() - 1; size >= 0; size--) {
                        b bVar = (b) this.f8246c.get(size);
                        if (Objects.equals(this.f8245b, bVar.f8249b) && bVar.f8250c.equals(str)) {
                            arrayList.add(bVar);
                            this.f8246c.remove(size);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    C3.d0.S(R1.this.f8243x.l, new Q1(this, arrayList, 0));
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1452q2.e f8248a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K4.B.b f8249b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final String f8250c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Bundle f8251d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final K4.i f8252e;

        public b(C1452q2.e eVar, K4.B.b bVar, String str, Bundle bundle, K4.i iVar) {
            this.f8248a = eVar;
            this.f8249b = bVar;
            this.f8250c = str;
            this.f8251d = bundle;
            this.f8252e = iVar;
        }
    }

    public R1(C1377b2 c1377b2) {
        super(c1377b2);
        this.f8243x = c1377b2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Zf.v m(final R1 r10, C1468u c1468u) {
        V v9;
        r10.getClass();
        F3.m.u(c1468u, "LibraryResult must not be null");
        final Zf.v vVar = new Zf.v();
        if (c1468u.f9023a != 0 || (v9 = c1468u.f9025c) == 0) {
            vVar.l(null);
            return vVar;
        }
        final Uf.E e10 = (Uf.E) v9;
        if (e10.isEmpty()) {
            vVar.l(new ArrayList());
            return vVar;
        }
        final ArrayList arrayList = new ArrayList();
        vVar.o(new G1(vVar, 0, arrayList), Zf.h.INSTANCE);
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        Runnable runnable = new Runnable() { // from class: J4.H1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                this.f8117a.getClass();
                int iIncrementAndGet = atomicInteger.incrementAndGet();
                Uf.E e11 = e10;
                if (iIncrementAndGet != e11.size()) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                int i10 = 0;
                while (true) {
                    ArrayList arrayList3 = arrayList;
                    if (i10 >= arrayList3.size()) {
                        vVar.l(arrayList2);
                        return;
                    }
                    Zf.q qVar = (Zf.q) arrayList3.get(i10);
                    if (qVar != null) {
                        try {
                            bitmap = (Bitmap) Zf.m.i1(qVar);
                        } catch (CancellationException | ExecutionException e12) {
                            C1005x.c("Failed to get bitmap", e12);
                            bitmap = null;
                        }
                    } else {
                        bitmap = null;
                    }
                    arrayList2.add(C1463t.a((C7059w) e11.get(i10), bitmap));
                    i10++;
                }
            }
        };
        for (int i10 = 0; i10 < e10.size(); i10++) {
            byte[] bArr = ((C7059w) e10.get(i10)).f86992d.f87179k;
            if (bArr == null) {
                arrayList.add(null);
                runnable.run();
            } else {
                Zf.q<Bitmap> qVarC = r10.f8243x.f8088m.c(bArr);
                arrayList.add(qVarC);
                qVarC.o(runnable, Zf.h.INSTANCE);
            }
        }
        return vVar;
    }

    @Override // K4.g
    public final void b(final String str, final Bundle bundle, final K4.j jVar) {
        final C1452q2.e eVarN = n();
        if (eVarN == null) {
            jVar.e();
        } else {
            jVar.a();
            C3.d0.S(this.f8243x.l, new Runnable() { // from class: J4.J1
                @Override // java.lang.Runnable
                public final void run() {
                    R1 r10 = this.f8148a;
                    r10.getClass();
                    r4 r4Var = new r4(str, Bundle.EMPTY);
                    C1452q2.e eVar = eVarN;
                    boolean zN = r10.l.n(eVar, r4Var);
                    K4.j jVar2 = jVar;
                    if (!zN) {
                        jVar2.e();
                    } else {
                        Zf.q qVarT = r10.f8243x.t(eVar, r4Var, bundle);
                        qVarT.o(new D1(qVarT, 0, jVar2), Zf.h.INSTANCE);
                    }
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // J4.ServiceC1438n3, K4.g
    public final K4.g.b c(String str, int i10, Bundle bundle) {
        final C1452q2.e eVarN;
        C1468u c1468u;
        V v9;
        Bundle bundle2;
        if (super.c(str, i10, bundle) != null && (eVarN = n()) != null) {
            C1419k<K4.B.b> c1419k = this.l;
            if (c1419k.m(eVarN, 50000)) {
                C1377b2 c1377b2 = this.f8243x;
                final A1.a aVarH = C1463t.h(c1377b2.f8082f, bundle);
                final AtomicReference atomicReference = new AtomicReference();
                final C0996n c0996n = new C0996n();
                C3.d0.S(c1377b2.l, new Runnable() { // from class: J4.C1
                    @Override // java.lang.Runnable
                    public final void run() {
                        atomicReference.set(this.f8017a.f8243x.G(eVarN, aVarH));
                        c0996n.d();
                    }
                });
                try {
                    c0996n.a();
                    c1468u = (C1468u) ((Zf.q) atomicReference.get()).get();
                    F3.m.u(c1468u, "LibraryResult must not be null");
                } catch (InterruptedException | CancellationException | ExecutionException e10) {
                    C1005x.e("Couldn't get a result from onGetLibraryRoot", e10);
                    c1468u = null;
                }
                if (c1468u == null || c1468u.f9023a != 0 || (v9 = c1468u.f9025c) == 0) {
                    if (c1468u == null || c1468u.f9023a == 0) {
                        return k4.f8686a;
                    }
                    return null;
                }
                A1.a aVar = c1468u.f9027e;
                if (aVar != null) {
                    Bundle bundle3 = aVar.f7985a;
                    bundle2 = new Bundle(bundle3);
                    if (bundle3.containsKey("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY")) {
                        boolean z10 = bundle3.getBoolean("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY", false);
                        bundle2.remove("androidx.media3.session.LibraryParams.Extras.KEY_ROOT_CHILDREN_BROWSABLE_ONLY");
                        bundle2.putInt("androidx.media.MediaBrowserCompat.Extras.KEY_ROOT_CHILDREN_SUPPORTED_FLAGS", z10 ? 1 : 3);
                    }
                    bundle2.putBoolean("android.service.media.extra.RECENT", aVar.f7986b);
                    bundle2.putBoolean("android.service.media.extra.OFFLINE", aVar.f7987c);
                    bundle2.putBoolean("android.service.media.extra.SUGGESTED", aVar.f7988d);
                } else {
                    bundle2 = new Bundle();
                }
                bundle2.putBoolean("android.media.browse.SEARCH_SUPPORTED", c1419k.m(eVarN, 50005));
                Uf.l0 l0Var = c1377b2.f8093r;
                if (!l0Var.isEmpty()) {
                    ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                    for (int i11 = 0; i11 < l0Var.f22822d; i11++) {
                        C1394f c1394f = (C1394f) l0Var.get(i11);
                        r4 r4Var = c1394f.f8543a;
                        if (r4Var != null && r4Var.f8989a == 0) {
                            Bundle bundle4 = new Bundle();
                            if (r4Var != null) {
                                bundle4.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ID", r4Var.f8990b);
                            }
                            bundle4.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_LABEL", c1394f.f8548f.toString());
                            Uri uri = c1394f.f8547e;
                            if (uri != null) {
                                bundle4.putString("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_ICON_URI", uri.toString());
                            }
                            Bundle bundle5 = c1394f.f8549g;
                            if (!bundle5.isEmpty()) {
                                bundle4.putBundle("androidx.media.utils.extras.KEY_CUSTOM_BROWSER_ACTION_EXTRAS", bundle5);
                            }
                            arrayList.add(bundle4);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        bundle2.putParcelableArrayList("androidx.media.utils.extras.CUSTOM_BROWSER_ACTION_ROOT_LIST", arrayList);
                    }
                }
                return new K4.g.b(((C7059w) v9).f86989a, bundle2);
            }
        }
        return null;
    }

    @Override // J4.ServiceC1438n3, K4.g
    public final void d(String str, K4.g.C0092g<List<C1624d.h>> c0092g) {
        e(str, c0092g, null);
    }

    @Override // K4.g
    public final void e(final String str, final K4.g.C0092g<List<C1624d.h>> c0092g, final Bundle bundle) {
        final C1452q2.e eVarN = n();
        if (eVarN == null) {
            c0092g.f(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            c0092g.a();
            C3.d0.S(this.f8243x.l, new Runnable() { // from class: J4.K1
                @Override // java.lang.Runnable
                public final void run() {
                    A1.a aVarH;
                    R1 r10 = this.f8160a;
                    C1419k<K4.B.b> c1419k = r10.l;
                    C1452q2.e eVar = eVarN;
                    boolean zM = c1419k.m(eVar, 50003);
                    K4.g.C0092g c0092g2 = c0092g;
                    A1.a aVar = null;
                    if (!zM) {
                        c0092g2.f(null);
                        return;
                    }
                    Bundle bundle2 = bundle;
                    String str2 = str;
                    if (bundle2 != null) {
                        C1377b2 c1377b2 = r10.f8243x;
                        bundle2.setClassLoader(c1377b2.f8082f.getClassLoader());
                        try {
                            int i10 = bundle2.getInt("android.media.browse.extra.PAGE");
                            int i11 = bundle2.getInt("android.media.browse.extra.PAGE_SIZE");
                            aVarH = C1463t.h(c1377b2.f8082f, bundle2);
                            if (i10 >= 0 && i11 > 0) {
                                try {
                                    Zf.v vVarD0 = C3.d0.d0(r10.f8243x.F(eVar, str2, i10, i11, aVarH), new C1300v(r10, 2));
                                    vVarD0.o(new P1(vVarD0, 0, c0092g2), Zf.h.INSTANCE);
                                    return;
                                } catch (BadParcelableException unused) {
                                    aVar = aVarH;
                                }
                            }
                        } catch (BadParcelableException unused2) {
                        }
                    } else {
                        aVarH = aVar;
                    }
                    Zf.v vVarD1 = C3.d0.d0(r10.f8243x.F(eVar, str2, 0, Log.LOG_LEVEL_OFF, aVarH), new C1300v(r10, 2));
                    vVarD1.o(new P1(vVarD1, 0, c0092g2), Zf.h.INSTANCE);
                }
            });
        } else {
            C1005x.g("onLoadChildren(): Ignoring empty parentId from " + eVarN);
            c0092g.f(null);
        }
    }

    @Override // K4.g
    public final void f(final String str, final K4.g.C0092g<C1624d.h> c0092g) {
        final C1452q2.e eVarN = n();
        if (eVarN == null) {
            c0092g.f(null);
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            c0092g.a();
            C3.d0.S(this.f8243x.l, new Runnable() { // from class: J4.L1
                @Override // java.lang.Runnable
                public final void run() {
                    R1 r10 = this.f8170a;
                    C1419k<K4.B.b> c1419k = r10.l;
                    C1452q2.e eVar = eVarN;
                    boolean zM = c1419k.m(eVar, 50004);
                    K4.g.C0092g c0092g2 = c0092g;
                    if (!zM) {
                        c0092g2.f(null);
                        return;
                    }
                    C1377b2 c1377b2 = r10.f8243x;
                    Zf.o oVarO = c1377b2.f8440H.o(c1377b2.f8439G, c1377b2.z(eVar), str);
                    oVarO.o(new W1(c1377b2, oVarO, eVar, 0), new U1(c1377b2));
                    Zf.v vVarD0 = C3.d0.d0(oVarO, new N0(r10, 1));
                    vVarD0.o(new O1(vVarD0, 0, c0092g2), Zf.h.INSTANCE);
                }
            });
        } else {
            C1005x.g("Ignoring empty itemId from " + eVarN);
            c0092g.f(null);
        }
    }

    @Override // K4.g
    public final void g(final String str, final Bundle bundle, final K4.i iVar) {
        final C1452q2.e eVarN = n();
        if (eVarN == null) {
            iVar.f(null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            C1005x.g("Ignoring empty query from " + eVarN);
            iVar.f(null);
            return;
        }
        if (eVarN.f8960d instanceof a) {
            iVar.a();
            C3.d0.S(this.f8243x.l, new Runnable() { // from class: J4.M1
                @Override // java.lang.Runnable
                public final void run() {
                    R1 r10 = this.f8184a;
                    C1452q2.e eVar = eVarN;
                    K4.i iVar2 = iVar;
                    String str2 = str;
                    Bundle bundle2 = bundle;
                    if (!r10.l.m(eVar, 50005)) {
                        iVar2.f(null);
                        return;
                    }
                    C1452q2.d dVar = eVar.f8960d;
                    dVar.getClass();
                    R1.a aVar = (R1.a) dVar;
                    synchronized (aVar.f8244a) {
                        aVar.f8246c.add(new R1.b(eVar, eVar.f8957a, str2, bundle2, iVar2));
                    }
                    A1.a aVarH = C1463t.h(r10.f8243x.f8082f, bundle2);
                    C1377b2 c1377b2 = r10.f8243x;
                    Zf.q qVarR = c1377b2.f8440H.r(aVarH, c1377b2.f8439G, c1377b2.z(eVar), str2);
                    qVarR.o(new Y1(c1377b2, qVarR, eVar), new U1(c1377b2));
                }
            });
        }
    }

    @Override // K4.g
    @SuppressLint({"RestrictedApi"})
    public final void h(final String str, final Bundle bundle) {
        final C1452q2.e eVarN = n();
        if (eVarN == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C3.d0.S(this.f8243x.l, new Runnable() { // from class: J4.I1
                @Override // java.lang.Runnable
                public final void run() {
                    R1 r10 = this.f8133a;
                    C1419k<K4.B.b> c1419k = r10.l;
                    C1452q2.e eVar = eVarN;
                    if (c1419k.m(eVar, 50001)) {
                        C1377b2 c1377b2 = r10.f8243x;
                        c1377b2.H(eVar, str, C1463t.h(c1377b2.f8082f, bundle));
                    }
                }
            });
            return;
        }
        C1005x.g("onSubscribe(): Ignoring empty id from " + eVarN);
    }

    @Override // K4.g
    @SuppressLint({"RestrictedApi"})
    public final void i(String str) {
        C1452q2.e eVarN = n();
        if (eVarN == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C3.d0.S(this.f8243x.l, new N1(this, eVarN, str, 0));
            return;
        }
        C1005x.g("onUnsubscribe(): Ignoring empty id from " + eVarN);
    }

    @Override // J4.ServiceC1438n3
    public final C1452q2.e k(K4.B.b bVar, Bundle bundle) {
        boolean zB = this.f8832j.b(bVar);
        a aVar = new a(bVar);
        Uf.L<String> l = C1463t.f9003a;
        Math.max(0, bundle.getInt("androidx.media.utils.MediaBrowserCompat.extras.CUSTOM_BROWSER_ACTION_LIMIT", 0));
        return new C1452q2.e(bVar, 0, 0, zB, aVar, bundle);
    }

    public final C1452q2.e n() {
        K4.B.b bVar;
        K4.g.f fVar = this.f10565a;
        fVar.getClass();
        K4.g gVar = K4.g.this;
        K4.g.c cVar = gVar.f10570f;
        if (cVar == null) {
            throw new IllegalStateException("This should be called inside of onGetRoot, onLoadChildren, onLoadItem, onSearch, or onCustomAction methods");
        }
        if (cVar == gVar.f10567c) {
            K4.g.d.a aVar = fVar.f10589b;
            aVar.getClass();
            bVar = new K4.B.b(aVar.getCurrentBrowserInfo());
        } else {
            bVar = cVar.f10583d;
        }
        return this.l.g(bVar);
    }
}
