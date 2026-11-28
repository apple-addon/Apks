package J4;

import C3.InterfaceC0989g;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.SparseBooleanArray;
import com.apple.android.music.player.MediaPlaybackService;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReference;
import p509z3.C7054q;
import p509z3.C7059w;

/* JADX INFO: renamed from: J4.q2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C1452q2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8935b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final HashMap<String, C1452q2> f8936c = new HashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G2 f8937a;

    /* JADX INFO: renamed from: J4.q2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<SessionT extends C1452q2, BuilderT extends a<SessionT, BuilderT, CallbackT>, CallbackT extends b> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Context f8938a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.F f8939b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8940c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final CallbackT f8941d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public PendingIntent f8942e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final Bundle f8943f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Bundle f8944g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public InterfaceC0989g f8945h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f8946i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final Uf.l0 f8947j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public final Uf.l0 f8948k;
        public final Uf.l0 l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final boolean f8949m;

        static {
            new AtomicReference(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(MediaPlaybackService mediaPlaybackService, p509z3.F f10, b bVar) {
            Context applicationContext = mediaPlaybackService.getApplicationContext();
            applicationContext.getClass();
            this.f8938a = applicationContext;
            f10.getClass();
            this.f8939b = f10;
            F3.m.n(f10.e());
            this.f8940c = "";
            this.f8941d = bVar;
            this.f8943f = new Bundle();
            this.f8944g = new Bundle();
            Uf.E.b bVar2 = Uf.E.f22670b;
            Uf.l0 l0Var = Uf.l0.f22820e;
            this.f8947j = l0Var;
            this.f8948k = l0Var;
            this.f8946i = true;
            this.f8949m = true;
            this.l = l0Var;
        }
    }

    /* JADX INFO: renamed from: J4.q2$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        default Zf.o a(C1452q2 c1452q2, e eVar, r4 r4Var, Bundle bundle) {
            return F9.i.e(-6);
        }

        @Deprecated
        default Zf.o.a b(C1452q2 c1452q2, e eVar) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            Zf.o.a aVar = new Zf.o.a();
            aVar.m(unsupportedOperationException);
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        default Zf.q c(C1452q2 c1452q2, e eVar, Uf.l0 l0Var) {
            Uf.E.b bVarListIterator = l0Var.listIterator(0);
            while (bVarListIterator.hasNext()) {
                if (((C7059w) bVarListIterator.next()).f86990b == null) {
                    UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                    Zf.o.a aVar = new Zf.o.a();
                    aVar.m(unsupportedOperationException);
                    return aVar;
                }
            }
            return Zf.m.j1(l0Var);
        }

        default Zf.o d(C1452q2 c1452q2, e eVar, String str, p509z3.G g10) {
            return F9.i.e(-6);
        }

        default Zf.o e(C1452q2 c1452q2, e eVar, p509z3.G g10) {
            return F9.i.e(-6);
        }

        default c f(C1452q2 c1452q2, e eVar) {
            return new c(c1452q2 instanceof A1.b ? c.f8951f : c.f8950e, c.f8952g, null, null);
        }

        default Zf.q h(C1452q2 c1452q2, e eVar, Uf.l0 l0Var, final int i10, final long j10) {
            return C3.d0.d0(c(c1452q2, eVar, l0Var), new Zf.g() { // from class: J4.r2
                @Override // Zf.g
                public final Zf.q apply(Object obj) {
                    return Zf.m.j1(new C1452q2.f((List) obj, i10, j10));
                }
            });
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        default Zf.q m4a(C1452q2 c1452q2, e eVar, r4 r4Var, Bundle bundle) {
            return a(c1452q2, eVar, r4Var, bundle);
        }

        /* JADX INFO: renamed from: b, reason: collision with other method in class */
        default Zf.q m5b(C1452q2 c1452q2, e eVar) {
            return b(c1452q2, eVar);
        }

        default void j(C1452q2 c1452q2, e eVar) {
        }

        default void p(C1452q2 c1452q2, e eVar) {
        }

        default void i(C1452q2 c1452q2, e eVar, Intent intent) {
        }

        default void k(C1452q2 c1452q2, e eVar, z3.F.a aVar) {
        }
    }

    /* JADX INFO: renamed from: J4.q2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final s4 f8950e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final s4 f8951f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final z3.F.a f8952g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final s4 f8953a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final z3.F.a f8954b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Uf.E<C1394f> f8955c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final Uf.E<C1394f> f8956d;

        static {
            HashSet hashSet = new HashSet();
            Uf.l0 l0Var = r4.f8984d;
            for (int i10 = 0; i10 < l0Var.f22822d; i10++) {
                hashSet.add(new r4(((Integer) l0Var.get(i10)).intValue()));
            }
            f8950e = new s4(hashSet);
            HashSet hashSet2 = new HashSet();
            Uf.l0 l0Var2 = r4.f8985e;
            for (int i11 = 0; i11 < l0Var2.f22822d; i11++) {
                hashSet2.add(new r4(((Integer) l0Var2.get(i11)).intValue()));
            }
            for (int i12 = 0; i12 < l0Var.f22822d; i12++) {
                hashSet2.add(new r4(((Integer) l0Var.get(i12)).intValue()));
            }
            f8951f = new s4(hashSet2);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i13 : z3.F.a.C0915a.f86460b) {
                F3.m.y(!false);
                sparseBooleanArray.append(i13, true);
            }
            F3.m.y(!false);
            f8952g = new z3.F.a(new C7054q(sparseBooleanArray));
        }

        public c(s4 s4Var, z3.F.a aVar, Uf.E e10, Uf.E e11) {
            this.f8953a = s4Var;
            this.f8954b = aVar;
            this.f8955c = e10;
            this.f8956d = e11;
        }
    }

    /* JADX INFO: renamed from: J4.q2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K4.B.b f8957a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8958b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8959c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final d f8960d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Bundle f8961e;

        public e(K4.B.b bVar, int i10, int i11, boolean z10, d dVar, Bundle bundle) {
            this.f8957a = bVar;
            this.f8958b = i10;
            this.f8959c = i11;
            this.f8960d = dVar;
            this.f8961e = bundle;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            e eVar = (e) obj;
            d dVar = this.f8960d;
            return (dVar == null && eVar.f8960d == null) ? this.f8957a.equals(eVar.f8957a) : Objects.equals(dVar, eVar.f8960d);
        }

        public final int hashCode() {
            return Objects.hash(this.f8960d, this.f8957a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ControllerInfo {pkg=");
            K4.B.b bVar = this.f8957a;
            sb2.append(bVar.f10503a.f10504a);
            sb2.append(", uid=");
            return G8.m.b(bVar.f10503a.f10506c, "}", sb2);
        }
    }

    /* JADX INFO: renamed from: J4.q2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uf.E<C7059w> f8962a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8963b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f8964c;

        public f(List<C7059w> list, int i10, long j10) {
            this.f8962a = Uf.E.y(list);
            this.f8963b = i10;
            this.f8964c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f8962a.equals(fVar.f8962a) && this.f8963b == fVar.f8963b && this.f8964c == fVar.f8964c;
        }

        public final int hashCode() {
            return Yf.c.b(this.f8964c) + (((this.f8962a.hashCode() * 31) + this.f8963b) * 31);
        }
    }

    public C1452q2(Context context, String str, p509z3.F f10, PendingIntent pendingIntent, Uf.l0 l0Var, Uf.l0 l0Var2, Uf.l0 l0Var3, b bVar, Bundle bundle, Bundle bundle2, InterfaceC0989g interfaceC0989g, boolean z10, boolean z11) {
        synchronized (f8935b) {
            HashMap<String, C1452q2> map = f8936c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.f8937a = new C1377b2((A1.b) this, context, str, f10, pendingIntent, l0Var, l0Var2, l0Var3, (A1.b.InterfaceC0072b) bVar, bundle, bundle2, interfaceC0989g, z10, z11);
    }

    public final void a(r4 r4Var, Bundle bundle) {
        bundle.getClass();
        F3.m.m("command must be a custom command", r4Var.f8989a == 0);
        G2 g10 = this.f8937a;
        g10.getClass();
        g10.g(new J0(r4Var, bundle));
    }

    public G2 b() {
        return this.f8937a;
    }

    public final p509z3.F c() {
        return this.f8937a.f8095t.f86971a;
    }

    public final void d(e eVar, s4 s4Var, z3.F.a aVar) {
        F3.m.u(s4Var, "sessionCommands must not be null");
        G2 g10 = this.f8937a;
        i4 i4Var = g10.f8083g;
        boolean zK = i4Var.f8626h.k(eVar);
        C1373a3 c1373a3 = g10.f8084h;
        if (!zK) {
            if (eVar.f8958b == 0) {
                c1373a3.f8388e.p(eVar, s4Var, aVar);
                return;
            }
            return;
        }
        boolean zO = g10.o(eVar);
        C1419k<IBinder> c1419k = i4Var.f8626h;
        if (zO) {
            c1373a3.J(s4Var, aVar);
            e eVarK = g10.k();
            if (eVarK != null) {
                (eVarK.f8958b == 0 ? c1373a3.f8388e : c1419k).p(eVarK, s4Var, aVar);
            }
        }
        c1419k.p(eVar, s4Var, aVar);
        z3.F.a aVarE = c1419k.e(eVar);
        if (aVarE != null) {
            g10.f(eVar, new C1486x2(s4Var, aVarE));
            g10.f8079c.a(false, false);
        }
    }

    public final void e(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        G2 g10 = this.f8937a;
        g10.f8076D = bundle2;
        g10.g(new G0(bundle2, 2));
    }

    /* JADX INFO: renamed from: J4.q2$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        default void B() {
        }

        default void w(int i10) throws RemoteException {
        }

        default void a(int i10, List<C1394f> list) throws RemoteException {
        }

        default void c(int i10, v4 v4Var) throws RemoteException {
        }

        default void f(int i10, Bundle bundle) throws RemoteException {
        }

        default void h(int i10, z3.F.a aVar) throws RemoteException {
        }

        default void k(int i10, C1468u<?> c1468u) throws RemoteException {
        }

        default void d(int i10, s4 s4Var, z3.F.a aVar) throws RemoteException {
        }

        default void e(int i10, r4 r4Var, Bundle bundle) throws RemoteException {
        }

        default void y(int i10, int i11, int i12) throws RemoteException {
        }

        default void g(int i10, int i11, A1.a aVar, String str) throws RemoteException {
        }

        default void i(int i10, int i11, A1.a aVar, String str) throws RemoteException {
        }

        default void b(int i10, u4 u4Var, boolean z10, boolean z11, int i11) throws RemoteException {
        }

        default void j(int i10, m4 m4Var, z3.F.a aVar, boolean z10, boolean z11) throws RemoteException {
        }
    }
}
