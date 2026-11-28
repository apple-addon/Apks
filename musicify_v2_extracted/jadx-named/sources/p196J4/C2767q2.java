package p196J4;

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
import p047C3.C0519d0;
import p047C3.InterfaceC0524g;
import p112F3.C1255m;
import p118F9.C1363i;
import p138G8.C1592m;
import p217K4.C3203B;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p512Yf.C7993c;
import p533Zf.C8293m;
import p533Zf.C8295o;
import p533Zf.InterfaceC8287g;
import p533Zf.InterfaceFutureC8297q;
import p987z3.AbstractC25706G;
import p987z3.C25738q;
import p987z3.C25744w;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.q2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C2767q2 {

    /* JADX INFO: renamed from: b */
    public static final Object f9042b = new Object();

    /* JADX INFO: renamed from: c */
    public static final HashMap<String, C2767q2> f9043c = new HashMap<>();

    /* JADX INFO: renamed from: a */
    public final C2572G2 f9044a;

    /* JADX INFO: renamed from: J4.q2$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<SessionT extends C2767q2, BuilderT extends a<SessionT, BuilderT, CallbackT>, CallbackT extends b> {

        /* JADX INFO: renamed from: a */
        public final Context f9045a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC25705F f9046b;

        /* JADX INFO: renamed from: c */
        public String f9047c;

        /* JADX INFO: renamed from: d */
        public final CallbackT f9048d;

        /* JADX INFO: renamed from: e */
        public PendingIntent f9049e;

        /* JADX INFO: renamed from: f */
        public final Bundle f9050f;

        /* JADX INFO: renamed from: g */
        public final Bundle f9051g;

        /* JADX INFO: renamed from: h */
        public InterfaceC0524g f9052h;

        /* JADX INFO: renamed from: i */
        public final boolean f9053i;

        /* JADX INFO: renamed from: j */
        public final C6809l0 f9054j;

        /* JADX INFO: renamed from: k */
        public final C6809l0 f9055k;

        /* JADX INFO: renamed from: l */
        public final C6809l0 f9056l;

        /* JADX INFO: renamed from: m */
        public final boolean f9057m;

        static {
            new AtomicReference(null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(MediaPlaybackService mediaPlaybackService, InterfaceC25705F interfaceC25705F, b bVar) {
            Context applicationContext = mediaPlaybackService.getApplicationContext();
            applicationContext.getClass();
            this.f9045a = applicationContext;
            interfaceC25705F.getClass();
            this.f9046b = interfaceC25705F;
            C1255m.m2200n(interfaceC25705F.mo4104e());
            this.f9047c = "";
            this.f9048d = bVar;
            this.f9050f = new Bundle();
            this.f9051g = new Bundle();
            AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
            C6809l0 c6809l0 = C6809l0.f23112e;
            this.f9054j = c6809l0;
            this.f9055k = c6809l0;
            this.f9053i = true;
            this.f9057m = true;
            this.f9056l = c6809l0;
        }
    }

    /* JADX INFO: renamed from: J4.q2$b */
    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        /* JADX INFO: renamed from: a */
        default C8295o mo4593a(C2767q2 c2767q2, e eVar, C2775r4 c2775r4, Bundle bundle) {
            return C1363i.m2294e(-6);
        }

        @Deprecated
        /* JADX INFO: renamed from: b */
        default C8295o.a mo4595b(C2767q2 c2767q2, e eVar) {
            UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
            C8295o.a aVar = new C8295o.a();
            aVar.m10834m(unsupportedOperationException);
            return aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: c */
        default InterfaceFutureC8297q mo4597c(C2767q2 c2767q2, e eVar, C6809l0 c6809l0) {
            AbstractC6765E.b bVarListIterator = c6809l0.listIterator(0);
            while (bVarListIterator.hasNext()) {
                if (((C25744w) bVarListIterator.next()).f88926b == null) {
                    UnsupportedOperationException unsupportedOperationException = new UnsupportedOperationException();
                    C8295o.a aVar = new C8295o.a();
                    aVar.m10834m(unsupportedOperationException);
                    return aVar;
                }
            }
            return C8293m.m10849j1(c6809l0);
        }

        /* JADX INFO: renamed from: d */
        default C8295o mo4598d(C2767q2 c2767q2, e eVar, String str, AbstractC25706G abstractC25706G) {
            return C1363i.m2294e(-6);
        }

        /* JADX INFO: renamed from: e */
        default C8295o mo4599e(C2767q2 c2767q2, e eVar, AbstractC25706G abstractC25706G) {
            return C1363i.m2294e(-6);
        }

        /* JADX INFO: renamed from: f */
        default c mo4600f(C2767q2 c2767q2, e eVar) {
            return new c(c2767q2 instanceof AbstractServiceC2541A1.b ? c.f9059f : c.f9058e, c.f9060g, null, null);
        }

        /* JADX INFO: renamed from: h */
        default InterfaceFutureC8297q mo4601h(C2767q2 c2767q2, e eVar, C6809l0 c6809l0, final int i10, final long j10) {
            return C0519d0.m989d0(mo4597c(c2767q2, eVar, c6809l0), new InterfaceC8287g() { // from class: J4.r2
                @Override // p533Zf.InterfaceC8287g
                public final InterfaceFutureC8297q apply(Object obj) {
                    return C8293m.m10849j1(new C2767q2.f((List) obj, i10, j10));
                }
            });
        }

        /* JADX INFO: renamed from: a */
        default InterfaceFutureC8297q m4594a(C2767q2 c2767q2, e eVar, C2775r4 c2775r4, Bundle bundle) {
            return mo4593a(c2767q2, eVar, c2775r4, bundle);
        }

        /* JADX INFO: renamed from: b */
        default InterfaceFutureC8297q m4596b(C2767q2 c2767q2, e eVar) {
            return mo4595b(c2767q2, eVar);
        }

        /* JADX INFO: renamed from: j */
        default void mo4603j(C2767q2 c2767q2, e eVar) {
        }

        /* JADX INFO: renamed from: p */
        default void mo4605p(C2767q2 c2767q2, e eVar) {
        }

        /* JADX INFO: renamed from: i */
        default void mo4602i(C2767q2 c2767q2, e eVar, Intent intent) {
        }

        /* JADX INFO: renamed from: k */
        default void mo4604k(C2767q2 c2767q2, e eVar, InterfaceC25705F.a aVar) {
        }
    }

    /* JADX INFO: renamed from: J4.q2$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c {

        /* JADX INFO: renamed from: e */
        public static final C2781s4 f9058e;

        /* JADX INFO: renamed from: f */
        public static final C2781s4 f9059f;

        /* JADX INFO: renamed from: g */
        public static final InterfaceC25705F.a f9060g;

        /* JADX INFO: renamed from: a */
        public final C2781s4 f9061a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC25705F.a f9062b;

        /* JADX INFO: renamed from: c */
        public final AbstractC6765E<C2698f> f9063c;

        /* JADX INFO: renamed from: d */
        public final AbstractC6765E<C2698f> f9064d;

        static {
            HashSet hashSet = new HashSet();
            C6809l0 c6809l0 = C2775r4.f9092d;
            for (int i10 = 0; i10 < c6809l0.f23114d; i10++) {
                hashSet.add(new C2775r4(((Integer) c6809l0.get(i10)).intValue()));
            }
            f9058e = new C2781s4(hashSet);
            HashSet hashSet2 = new HashSet();
            C6809l0 c6809l1 = C2775r4.f9093e;
            for (int i11 = 0; i11 < c6809l1.f23114d; i11++) {
                hashSet2.add(new C2775r4(((Integer) c6809l1.get(i11)).intValue()));
            }
            for (int i12 = 0; i12 < c6809l0.f23114d; i12++) {
                hashSet2.add(new C2775r4(((Integer) c6809l0.get(i12)).intValue()));
            }
            f9059f = new C2781s4(hashSet2);
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            for (int i13 : InterfaceC25705F.a.C26306a.f88378b) {
                C1255m.m2211y(!false);
                sparseBooleanArray.append(i13, true);
            }
            C1255m.m2211y(!false);
            f9060g = new InterfaceC25705F.a(new C25738q(sparseBooleanArray));
        }

        public c(C2781s4 c2781s4, InterfaceC25705F.a aVar, AbstractC6765E abstractC6765E, AbstractC6765E abstractC6765E2) {
            this.f9061a = c2781s4;
            this.f9062b = aVar;
            this.f9063c = abstractC6765E;
            this.f9064d = abstractC6765E2;
        }
    }

    /* JADX INFO: renamed from: J4.q2$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final C3203B.b f9065a;

        /* JADX INFO: renamed from: b */
        public final int f9066b;

        /* JADX INFO: renamed from: c */
        public final int f9067c;

        /* JADX INFO: renamed from: d */
        public final d f9068d;

        /* JADX INFO: renamed from: e */
        public final Bundle f9069e;

        public e(C3203B.b bVar, int i10, int i11, boolean z10, d dVar, Bundle bundle) {
            this.f9065a = bVar;
            this.f9066b = i10;
            this.f9067c = i11;
            this.f9068d = dVar;
            this.f9069e = bundle;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof e)) {
                return false;
            }
            if (this == obj) {
                return true;
            }
            e eVar = (e) obj;
            d dVar = this.f9068d;
            return (dVar == null && eVar.f9068d == null) ? this.f9065a.equals(eVar.f9065a) : Objects.equals(dVar, eVar.f9068d);
        }

        public final int hashCode() {
            return Objects.hash(this.f9068d, this.f9065a);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ControllerInfo {pkg=");
            C3203B.b bVar = this.f9065a;
            sb2.append(bVar.f10624a.f10625a);
            sb2.append(", uid=");
            return C1592m.m2677b(bVar.f10624a.f10627c, "}", sb2);
        }
    }

    /* JADX INFO: renamed from: J4.q2$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f {

        /* JADX INFO: renamed from: a */
        public final AbstractC6765E<C25744w> f9070a;

        /* JADX INFO: renamed from: b */
        public final int f9071b;

        /* JADX INFO: renamed from: c */
        public final long f9072c;

        public f(List<C25744w> list, int i10, long j10) {
            this.f9070a = AbstractC6765E.m9125y(list);
            this.f9071b = i10;
            this.f9072c = j10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f9070a.equals(fVar.f9070a) && this.f9071b == fVar.f9071b && this.f9072c == fVar.f9072c;
        }

        public final int hashCode() {
            return C7993c.m10457b(this.f9072c) + (((this.f9070a.hashCode() * 31) + this.f9071b) * 31);
        }
    }

    public C2767q2(Context context, String str, InterfaceC25705F interfaceC25705F, PendingIntent pendingIntent, C6809l0 c6809l0, C6809l0 c6809l1, C6809l0 c6809l2, b bVar, Bundle bundle, Bundle bundle2, InterfaceC0524g interfaceC0524g, boolean z10, boolean z11) {
        synchronized (f9042b) {
            HashMap<String, C2767q2> map = f9043c;
            if (map.containsKey(str)) {
                throw new IllegalStateException("Session ID must be unique. ID=" + str);
            }
            map.put(str, this);
        }
        this.f9044a = new C2677b2((AbstractServiceC2541A1.b) this, context, str, interfaceC25705F, pendingIntent, c6809l0, c6809l1, c6809l2, (AbstractServiceC2541A1.b.InterfaceC25967b) bVar, bundle, bundle2, interfaceC0524g, z10, z11);
    }

    /* JADX INFO: renamed from: a */
    public final void m4589a(C2775r4 c2775r4, Bundle bundle) {
        bundle.getClass();
        C1255m.m2199m("command must be a custom command", c2775r4.f9097a == 0);
        C2572G2 c2572g2 = this.f9044a;
        c2572g2.getClass();
        c2572g2.m4217g(new C2585J0(c2775r4, bundle));
    }

    /* JADX INFO: renamed from: b */
    public C2572G2 mo4060b() {
        return this.f9044a;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC25705F m4590c() {
        return this.f9044a.f8187t.f88906a;
    }

    /* JADX INFO: renamed from: d */
    public final void m4591d(e eVar, C2781s4 c2781s4, InterfaceC25705F.a aVar) {
        C1255m.m2207u(c2781s4, "sessionCommands must not be null");
        C2572G2 c2572g2 = this.f9044a;
        BinderC2721i4 binderC2721i4 = c2572g2.f8174g;
        boolean zM4469k = binderC2721i4.f8724h.m4469k(eVar);
        C2672a3 c2672a3 = c2572g2.f8175h;
        if (!zM4469k) {
            if (eVar.f9066b == 0) {
                c2672a3.f8481e.m4474p(eVar, c2781s4, aVar);
                return;
            }
            return;
        }
        boolean zM4225o = c2572g2.m4225o(eVar);
        C2728k<IBinder> c2728k = binderC2721i4.f8724h;
        if (zM4225o) {
            c2672a3.m4263J(c2781s4, aVar);
            e eVarM4221k = c2572g2.m4221k();
            if (eVarM4221k != null) {
                (eVarM4221k.f9066b == 0 ? c2672a3.f8481e : c2728k).m4474p(eVarM4221k, c2781s4, aVar);
            }
        }
        c2728k.m4474p(eVar, c2781s4, aVar);
        InterfaceC25705F.a aVarM4463e = c2728k.m4463e(eVar);
        if (aVarM4463e != null) {
            c2572g2.m4216f(eVar, new C2809x2(c2781s4, aVarM4463e));
            c2572g2.f8170c.m4237a(false, false);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m4592e(Bundle bundle) {
        Bundle bundle2 = new Bundle(bundle);
        C2572G2 c2572g2 = this.f9044a;
        c2572g2.f8167D = bundle2;
        c2572g2.m4217g(new C2570G0(bundle2, 2));
    }

    /* JADX INFO: renamed from: J4.q2$d */
    /* JADX INFO: compiled from: MusicApp */
    public interface d {
        /* JADX INFO: renamed from: B */
        default void mo4294B() {
        }

        /* JADX INFO: renamed from: w */
        default void mo4456w(int i10) throws RemoteException {
        }

        /* JADX INFO: renamed from: a */
        default void mo4295a(int i10, List<C2698f> list) throws RemoteException {
        }

        /* JADX INFO: renamed from: c */
        default void mo4452c(int i10, C2799v4 c2799v4) throws RemoteException {
        }

        /* JADX INFO: renamed from: f */
        default void mo4298f(int i10, Bundle bundle) throws RemoteException {
        }

        /* JADX INFO: renamed from: h */
        default void mo4299h(int i10, InterfaceC25705F.a aVar) throws RemoteException {
        }

        /* JADX INFO: renamed from: k */
        default void mo4455k(int i10, C2788u<?> c2788u) throws RemoteException {
        }

        /* JADX INFO: renamed from: d */
        default void mo4453d(int i10, C2781s4 c2781s4, InterfaceC25705F.a aVar) throws RemoteException {
        }

        /* JADX INFO: renamed from: e */
        default void mo4297e(int i10, C2775r4 c2775r4, Bundle bundle) throws RemoteException {
        }

        /* JADX INFO: renamed from: y */
        default void mo4457y(int i10, int i11, int i12) throws RemoteException {
        }

        /* JADX INFO: renamed from: g */
        default void mo4251g(int i10, int i11, AbstractServiceC2541A1.a aVar, String str) throws RemoteException {
        }

        /* JADX INFO: renamed from: i */
        default void mo4252i(int i10, int i11, AbstractServiceC2541A1.a aVar, String str) throws RemoteException {
        }

        /* JADX INFO: renamed from: b */
        default void mo4296b(int i10, C2793u4 c2793u4, boolean z10, boolean z11, int i11) throws RemoteException {
        }

        /* JADX INFO: renamed from: j */
        default void mo4454j(int i10, C2745m4 c2745m4, InterfaceC25705F.a aVar, boolean z10, boolean z11) throws RemoteException {
        }
    }
}
