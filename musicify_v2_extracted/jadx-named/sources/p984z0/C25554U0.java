package p984z0;

import androidx.compose.p555ui.platform.C8826c;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.mediaservices.amsuikit.pageview.C16007b;
import com.google.android.gms.internal.measurement.C17167h0;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p022B0.C0211b;
import p022B0.C0212c;
import p022B0.C0214e;
import p066D0.C0732b;
import p108F.AbstractC1189P;
import p108F.AbstractC1196X;
import p108F.C1181H;
import p108F.C1184K;
import p108F.C1185L;
import p108F.C1190Q;
import p108F.C1195W;
import p108F.C1197Y;
import p109F0.C1233b;
import p128Fj.C1464m;
import p151H0.C1860p;
import p170I.C2141q0;
import p234L0.C3408a;
import p253M0.AbstractC3574g;
import p253M0.AbstractC3576i;
import p253M0.C3569b;
import p253M0.C3581n;
import p274N0.InterfaceC3789e;
import p292Nj.C4101g;
import p292Nj.C4111l;
import p292Nj.C4128t0;
import p292Nj.InterfaceC4107j;
import p292Nj.InterfaceC4124r0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p368Rb.C5072r;
import p558b0.C9664b1;
import p567b9.C9874a;
import p625ei.InterfaceC18310e;
import p679hi.InterfaceC18961a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: z0.U0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25554U0 extends AbstractC25634x {

    /* JADX INFO: renamed from: A */
    public static final C4901y0 f87833A = C4903z0.m7132a(C1233b.f3704d);

    /* JADX INFO: renamed from: B */
    public static final AtomicReference<Boolean> f87834B = new AtomicReference<>(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    public long f87835a;

    /* JADX INFO: renamed from: b */
    public final C25577e f87836b;

    /* JADX INFO: renamed from: c */
    public final C25632w0 f87837c;

    /* JADX INFO: renamed from: d */
    public final Object f87838d;

    /* JADX INFO: renamed from: e */
    public InterfaceC4124r0 f87839e;

    /* JADX INFO: renamed from: f */
    public Throwable f87840f;

    /* JADX INFO: renamed from: g */
    public final ArrayList f87841g;

    /* JADX INFO: renamed from: h */
    public Object f87842h;

    /* JADX INFO: renamed from: i */
    public C1185L<Object> f87843i;

    /* JADX INFO: renamed from: j */
    public final C0212c<InterfaceC25536L> f87844j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f87845k;

    /* JADX INFO: renamed from: l */
    public final ArrayList f87846l;

    /* JADX INFO: renamed from: m */
    public final C1184K<Object, Object> f87847m;

    /* JADX INFO: renamed from: n */
    public final C9664b1 f87848n;

    /* JADX INFO: renamed from: o */
    public final C1184K<C25611p0, C25608o0> f87849o;

    /* JADX INFO: renamed from: p */
    public final C1184K<Object, Object> f87850p;

    /* JADX INFO: renamed from: q */
    public ArrayList f87851q;

    /* JADX INFO: renamed from: r */
    public LinkedHashSet f87852r;

    /* JADX INFO: renamed from: s */
    public C4111l f87853s;

    /* JADX INFO: renamed from: t */
    public b f87854t;

    /* JADX INFO: renamed from: u */
    public boolean f87855u;

    /* JADX INFO: renamed from: v */
    public final C4901y0 f87856v;

    /* JADX INFO: renamed from: w */
    public final C1860p<C1185L<C25550S0>> f87857w;

    /* JADX INFO: renamed from: x */
    public final C4128t0 f87858x;

    /* JADX INFO: renamed from: y */
    public final InterfaceC18310e f87859y;

    /* JADX INFO: renamed from: z */
    public final c f87860z;

    /* JADX INFO: renamed from: z0.U0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
    }

    /* JADX INFO: renamed from: z0.U0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final Throwable f87861a;

        public b(Throwable th2) {
            this.f87861a = th2;
        }
    }

    /* JADX INFO: renamed from: z0.U0$c */
    /* JADX INFO: compiled from: MusicApp */
    public final class c {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z0.U0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d {
        private static final /* synthetic */ InterfaceC18961a $ENTRIES;
        private static final /* synthetic */ d[] $VALUES;
        public static final d Idle;
        public static final d Inactive;
        public static final d InactivePendingWork;
        public static final d PendingWork;
        public static final d ShutDown;
        public static final d ShuttingDown;

        static {
            d dVar = new d("ShutDown", 0);
            ShutDown = dVar;
            d dVar2 = new d("ShuttingDown", 1);
            ShuttingDown = dVar2;
            d dVar3 = new d("Inactive", 2);
            Inactive = dVar3;
            d dVar4 = new d("InactivePendingWork", 3);
            InactivePendingWork = dVar4;
            d dVar5 = new d("Idle", 4);
            Idle = dVar5;
            d dVar6 = new d("PendingWork", 5);
            PendingWork = dVar6;
            d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6};
            $VALUES = dVarArr;
            $ENTRIES = C17167h0.m21477e(dVarArr);
        }

        public d() {
            throw null;
        }

        public static d valueOf(String str) {
            return (d) Enum.valueOf(d.class, str);
        }

        public static d[] values() {
            return (d[]) $VALUES.clone();
        }
    }

    public C25554U0(InterfaceC18310e interfaceC18310e) {
        C25577e c25577e = new C25577e(new C1464m(this, 16));
        this.f87836b = c25577e;
        this.f87837c = new C25632w0(new C2141q0(this, 16));
        this.f87838d = new Object();
        this.f87841g = new ArrayList();
        this.f87843i = new C1185L<>((Object) null);
        this.f87844j = new C0212c<>(0, new InterfaceC25536L[16]);
        this.f87845k = new ArrayList();
        this.f87846l = new ArrayList();
        this.f87847m = C0211b.m398b();
        this.f87848n = new C9664b1();
        this.f87849o = C1195W.m2076b();
        this.f87850p = C0211b.m398b();
        this.f87856v = C4903z0.m7132a(d.Inactive);
        this.f87857w = new C1860p<>();
        C4128t0 c4128t0 = new C4128t0((InterfaceC4124r0) interfaceC18310e.get(InterfaceC4124r0.a.f13827a));
        c4128t0.mo6129G(new C0732b(this, 10));
        this.f87858x = c4128t0;
        this.f87859y = interfaceC18310e.plus(c25577e).plus(c4128t0);
        this.f87860z = new c();
    }

    /* JADX INFO: renamed from: A */
    public static final void m31711A(C25554U0 c25554u0, C25611p0 c25611p0, C25611p0 c25611p1) {
        ArrayList arrayList = c25611p1.f88031h;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                C25611p0 c25611p2 = (C25611p0) arrayList.get(i10);
                C9664b1 c9664b1 = c25554u0.f87848n;
                C25605n0<Object> c25605n0 = c25611p2.f88024a;
                C0211b.m397a((C1184K) c9664b1.f35001a, c25605n0, new C25626u0(c25611p2, c25611p0));
                C0211b.m397a((C1184K) c9664b1.f35002b, c25611p0, c25605n0);
                m31711A(c25554u0, c25611p0, c25611p2);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    public static final void m31712J(ArrayList arrayList, C25554U0 c25554u0, InterfaceC25536L interfaceC25536L) {
        arrayList.clear();
        synchronized (c25554u0.f87838d) {
            try {
                Iterator it = c25554u0.f87846l.iterator();
                while (it.hasNext()) {
                    C25611p0 c25611p0 = (C25611p0) it.next();
                    if (C19981l.m26521c(c25611p0.f88026c, interfaceC25536L)) {
                        arrayList.add(c25611p0);
                        it.remove();
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public static void m31713y(C3569b c3569b) {
        try {
            if (c3569b.mo5498w() instanceof AbstractC3576i.a) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
            c3569b.mo5483c();
        } catch (Throwable th2) {
            c3569b.mo5483c();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: B */
    public final InterfaceC4107j<Unit> m31714B() {
        d dVar;
        C4901y0 c4901y0 = this.f87856v;
        int iCompareTo = ((d) c4901y0.getValue()).compareTo(d.ShuttingDown);
        ArrayList arrayList = this.f87846l;
        ArrayList arrayList2 = this.f87845k;
        C0212c<InterfaceC25536L> c0212c = this.f87844j;
        if (iCompareTo > 0) {
            if (this.f87854t != null) {
                dVar = d.Inactive;
            } else if (this.f87839e == null) {
                this.f87843i = new C1185L<>((Object) null);
                c0212c.m408o();
                dVar = (m31715C() || m31717E()) ? d.InactivePendingWork : d.Inactive;
            } else {
                dVar = (c0212c.f734c != 0 || this.f87843i.m2082c() || !arrayList2.isEmpty() || !arrayList.isEmpty() || m31715C() || m31717E() || this.f87847m.m2074f()) ? d.PendingWork : d.Idle;
            }
            c4901y0.setValue(dVar);
            if (dVar != d.PendingWork) {
                return null;
            }
            C4111l c4111l = this.f87853s;
            this.f87853s = null;
            return c4111l;
        }
        List<InterfaceC25536L> listM31719G = m31719G();
        int size = listM31719G.size();
        for (int i10 = 0; i10 < size; i10++) {
            listM31719G.get(i10);
        }
        this.f87841g.clear();
        this.f87842h = C10085x.f36819a;
        this.f87843i = new C1185L<>((Object) null);
        c0212c.m408o();
        arrayList2.clear();
        arrayList.clear();
        this.f87851q = null;
        C4111l c4111l2 = this.f87853s;
        if (c4111l2 != null) {
            c4111l2.mo6231q(null);
        }
        this.f87853s = null;
        this.f87854t = null;
        return null;
    }

    /* JADX INFO: renamed from: C */
    public final boolean m31715C() {
        return !this.f87855u && (this.f87836b.f87919b.f5963c.get() & 134217727) > 0;
    }

    /* JADX INFO: renamed from: D */
    public final boolean m31716D() {
        return this.f87844j.f734c != 0 || m31715C() || m31717E() || this.f87847m.m2074f();
    }

    /* JADX INFO: renamed from: E */
    public final boolean m31717E() {
        return !this.f87855u && (this.f87837c.f88117b.f5963c.get() & 134217727) > 0;
    }

    /* JADX INFO: renamed from: F */
    public final boolean m31718F() {
        boolean z10;
        synchronized (this.f87838d) {
            z10 = this.f87843i.m2082c() || this.f87844j.f734c != 0 || m31715C() || m31717E();
        }
        return z10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List<z0.L>] */
    /* JADX INFO: renamed from: G */
    public final List<InterfaceC25536L> m31719G() {
        ?? r10 = this.f87842h;
        if (r10 != 0) {
            return r10;
        }
        ArrayList arrayList = this.f87841g;
        List<InterfaceC25536L> arrayList2 = arrayList.isEmpty() ? C10085x.f36819a : new ArrayList(arrayList);
        this.f87842h = arrayList2;
        return arrayList2;
    }

    /* JADX INFO: renamed from: H */
    public final void m31720H() {
        InterfaceC4107j<Unit> interfaceC4107jM31714B;
        synchronized (this.f87838d) {
            interfaceC4107jM31714B = m31714B();
            if (((d) this.f87856v.getValue()).compareTo(d.ShuttingDown) <= 0) {
                throw C3408a.m5298c("Recomposer shutdown; frame clock awaiter will never resume", this.f87840f);
            }
        }
        if (interfaceC4107jM31714B != null) {
            ((C4111l) interfaceC4107jM31714B).resumeWith(Unit.f64582a);
        }
    }

    /* JADX INFO: renamed from: I */
    public final void m31721I(InterfaceC25536L interfaceC25536L) {
        synchronized (this.f87838d) {
            ArrayList arrayList = this.f87846l;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (C19981l.m26521c(((C25611p0) arrayList.get(i10)).f88026c, interfaceC25536L)) {
                    Unit unit = Unit.f64582a;
                    ArrayList arrayList2 = new ArrayList();
                    m31712J(arrayList2, this, interfaceC25536L);
                    while (!arrayList2.isEmpty()) {
                        m31722K(arrayList2, null);
                        m31712J(arrayList2, this, interfaceC25536L);
                    }
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: K */
    public final List<InterfaceC25536L> m31722K(List<C25611p0> list, C1185L<Object> c1185l) {
        C3569b c3569bMo5481C;
        ArrayList arrayList;
        HashMap map = new HashMap(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            C25611p0 c25611p0 = list.get(i10);
            InterfaceC25536L interfaceC25536L = c25611p0.f88026c;
            Object arrayList2 = map.get(interfaceC25536L);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map.put(interfaceC25536L, arrayList2);
            }
            ((ArrayList) arrayList2).add(c25611p0);
        }
        for (Map.Entry entry : map.entrySet()) {
            InterfaceC25536L interfaceC25536L2 = (InterfaceC25536L) entry.getKey();
            List list2 = (List) entry.getValue();
            if (interfaceC25536L2.mo31670t()) {
                C25628v.m31960a("Check failed");
            }
            C9874a c9874a = new C9874a(interfaceC25536L2, 9);
            C16007b c16007b = new C16007b(interfaceC25536L2, 2, c1185l);
            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
            C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
            if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(c9874a, c16007b)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                try {
                    synchronized (this.f87838d) {
                        try {
                            arrayList = new ArrayList(list2.size());
                            int size2 = list2.size();
                            for (int i11 = 0; i11 < size2; i11++) {
                                C25611p0 c25611p1 = (C25611p0) list2.get(i11);
                                Object objM399c = C0211b.m399c(this.f87847m, c25611p1.f88024a);
                                C25611p0 c25611p2 = (C25611p0) objM399c;
                                if (c25611p2 != null) {
                                    this.f87848n.m14014c(c25611p2);
                                }
                                arrayList.add(new Pair(c25611p1, objM399c));
                            }
                            int size3 = arrayList.size();
                            for (int i12 = 0; i12 < size3; i12++) {
                                Pair pair = (Pair) arrayList.get(i12);
                                if (pair.getSecond() == null) {
                                    if (((C1184K) this.f87848n.f35001a).m2069a(((C25611p0) pair.getFirst()).f88024a)) {
                                        ArrayList arrayList3 = new ArrayList(arrayList.size());
                                        int size4 = arrayList.size();
                                        for (int i13 = 0; i13 < size4; i13++) {
                                            Pair pair2 = (Pair) arrayList.get(i13);
                                            if (pair2.getSecond() == null) {
                                                C9664b1 c9664b1 = this.f87848n;
                                                C25605n0<Object> c25605n0 = ((C25611p0) pair2.getFirst()).f88024a;
                                                C1184K c1184k = (C1184K) c9664b1.f35001a;
                                                C25626u0 c25626u0 = (C25626u0) C0211b.m399c(c1184k, c25605n0);
                                                if (c1184k.m2073e()) {
                                                    ((C1184K) c9664b1.f35002b).m2040g();
                                                }
                                                if (c25626u0 != null) {
                                                    C25611p0 c25611p3 = c25626u0.f88100a;
                                                    C0211b.m397a(this.f87850p, c25626u0.f88101b, c25611p3);
                                                    pair2 = new Pair(pair2.getFirst(), c25611p3);
                                                }
                                            }
                                            arrayList3.add(pair2);
                                        }
                                        arrayList = arrayList3;
                                        break;
                                    }
                                }
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    int size5 = arrayList.size();
                    for (int i14 = 0; i14 < size5; i14++) {
                        if (((Pair) arrayList.get(i14)).getSecond() != null) {
                            int size6 = arrayList.size();
                            for (int i15 = 0; i15 < size6; i15++) {
                                if (((Pair) arrayList.get(i15)).getSecond() == null) {
                                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                                    int size7 = arrayList.size();
                                    for (int i16 = 0; i16 < size7; i16++) {
                                        Pair pair3 = (Pair) arrayList.get(i16);
                                        C25611p0 c25611p4 = pair3.getSecond() == null ? (C25611p0) pair3.getFirst() : null;
                                        if (c25611p4 != null) {
                                            arrayList4.add(c25611p4);
                                        }
                                    }
                                    synchronized (this.f87838d) {
                                        C10080s.m14400D(arrayList4, this.f87846l);
                                        Unit unit = Unit.f64582a;
                                    }
                                    ArrayList arrayList5 = new ArrayList(arrayList.size());
                                    int size8 = arrayList.size();
                                    for (int i17 = 0; i17 < size8; i17++) {
                                        Object obj = arrayList.get(i17);
                                        if (((Pair) obj).getSecond() != null) {
                                            arrayList5.add(obj);
                                        }
                                    }
                                    arrayList = arrayList5;
                                    break;
                                }
                            }
                            break;
                        }
                    }
                    interfaceC25536L2.mo31665o(arrayList);
                    Unit unit2 = Unit.f64582a;
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    m31713y(c3569bMo5481C);
                } catch (Throwable th3) {
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    throw th3;
                }
            } catch (Throwable th4) {
                m31713y(c3569bMo5481C);
                throw th4;
            }
        }
        return C10083v.m14426M0(map.keySet());
    }

    /* JADX INFO: renamed from: L */
    public final InterfaceC25536L m31723L(InterfaceC25536L interfaceC25536L, C1185L<Object> c1185l) {
        LinkedHashSet linkedHashSet;
        C3569b c3569bMo5481C;
        if (!interfaceC25536L.mo31670t() && !interfaceC25536L.mo31655e() && ((linkedHashSet = this.f87852r) == null || !linkedHashSet.contains(interfaceC25536L))) {
            C9874a c9874a = new C9874a(interfaceC25536L, 9);
            C16007b c16007b = new C16007b(interfaceC25536L, 2, c1185l);
            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
            C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
            if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(c9874a, c16007b)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                if (c1185l != null) {
                    try {
                        if (c1185l.m2082c()) {
                            interfaceC25536L.mo31657g(new C5072r(c1185l, 3, interfaceC25536L));
                        }
                    } catch (Throwable th2) {
                        AbstractC3574g.m5507q(abstractC3574gM5509j);
                        throw th2;
                    }
                }
                boolean zMo31662l = interfaceC25536L.mo31662l();
                AbstractC3574g.m5507q(abstractC3574gM5509j);
                m31713y(c3569bMo5481C);
                if (zMo31662l) {
                    return interfaceC25536L;
                }
            } catch (Throwable th3) {
                m31713y(c3569bMo5481C);
                throw th3;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: M */
    public final void m31724M(Throwable th2, InterfaceC25536L interfaceC25536L) throws Throwable {
        if (!f87834B.get().booleanValue() || (th2 instanceof C25601m)) {
            synchronized (this.f87838d) {
                b bVar = this.f87854t;
                if (bVar != null) {
                    throw bVar.f87861a;
                }
                this.f87854t = new b(th2);
                Unit unit = Unit.f64582a;
            }
            throw th2;
        }
        synchronized (this.f87838d) {
            try {
                this.f87845k.clear();
                this.f87844j.m408o();
                this.f87843i = new C1185L<>((Object) null);
                this.f87846l.clear();
                this.f87847m.m2040g();
                this.f87849o.m2040g();
                this.f87854t = new b(th2);
                if (interfaceC25536L != null) {
                    m31726O(interfaceC25536L);
                }
                m31714B();
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: N */
    public final boolean m31725N() {
        boolean zM31716D;
        synchronized (this.f87838d) {
            if (this.f87843i.m2081b()) {
                return m31716D();
            }
            List<InterfaceC25536L> listM31719G = m31719G();
            C0214e c0214e = new C0214e(this.f87843i);
            this.f87843i = new C1185L<>((Object) null);
            try {
                int size = listM31719G.size();
                for (int i10 = 0; i10 < size; i10++) {
                    listM31719G.get(i10).mo31658h(c0214e);
                    if (((d) this.f87856v.getValue()).compareTo(d.ShuttingDown) <= 0) {
                        break;
                    }
                }
                synchronized (this.f87838d) {
                    if (m31714B() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zM31716D = m31716D();
                }
                return zM31716D;
            } catch (Throwable th2) {
                synchronized (this.f87838d) {
                    C1185L<Object> c1185l = this.f87843i;
                    c1185l.getClass();
                    Iterator<T> it = c0214e.iterator();
                    while (it.hasNext()) {
                        c1185l.m2054k(it.next());
                    }
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m31726O(InterfaceC25536L interfaceC25536L) {
        ArrayList arrayList = this.f87851q;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f87851q = arrayList;
        }
        if (!arrayList.contains(interfaceC25536L)) {
            arrayList.add(interfaceC25536L);
        }
        if (this.f87841g.remove(interfaceC25536L)) {
            this.f87842h = null;
        }
    }

    /* JADX INFO: renamed from: P */
    public final Object m31727P(AbstractC18781i abstractC18781i) throws Throwable {
        Object objM6224f = C4101g.m6224f(this.f87836b, new C25558W0(this, new C25562Y0(this, null), C25602m0.m31793a(abstractC18781i.getContext()), null), abstractC18781i);
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        if (objM6224f != enumC18475a) {
            objM6224f = Unit.f64582a;
        }
        return objM6224f == enumC18475a ? objM6224f : Unit.f64582a;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: a */
    public final void mo31728a(InterfaceC25536L interfaceC25536L, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) throws Throwable {
        d dVar;
        boolean zContains;
        C3569b c3569bMo5481C;
        boolean zMo31670t = interfaceC25536L.mo31670t();
        synchronized (this.f87838d) {
            d dVar2 = (d) this.f87856v.getValue();
            dVar = d.ShuttingDown;
            zContains = dVar2.compareTo(dVar) > 0 ? true ^ m31719G().contains(interfaceC25536L) : true;
        }
        try {
            C9874a c9874a = new C9874a(interfaceC25536L, 9);
            C16007b c16007b = new C16007b(interfaceC25536L, 2, null);
            AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
            C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
            if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(c9874a, c16007b)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                try {
                    interfaceC25536L.mo31669s(interfaceC21237p);
                    Unit unit = Unit.f64582a;
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    m31713y(c3569bMo5481C);
                    synchronized (this.f87838d) {
                        if (((d) this.f87856v.getValue()).compareTo(dVar) > 0 && !m31719G().contains(interfaceC25536L)) {
                            this.f87841g.add(interfaceC25536L);
                            this.f87842h = null;
                        }
                    }
                    if (!zMo31670t) {
                        C3581n.m5537j().mo5492m();
                    }
                    try {
                        m31721I(interfaceC25536L);
                        try {
                            interfaceC25536L.mo31668r();
                            interfaceC25536L.mo31656f();
                            if (zMo31670t) {
                                return;
                            }
                            C3581n.m5537j().mo5492m();
                        } catch (Throwable th2) {
                            m31724M(th2, null);
                        }
                    } catch (Throwable th3) {
                        m31724M(th3, interfaceC25536L);
                    }
                } catch (Throwable th4) {
                    AbstractC3574g.m5507q(abstractC3574gM5509j);
                    throw th4;
                }
            } catch (Throwable th5) {
                m31713y(c3569bMo5481C);
                throw th5;
            }
        } catch (Throwable th6) {
            if (zContains) {
                synchronized (this.f87838d) {
                    Unit unit2 = Unit.f64582a;
                }
            }
            m31724M(th6, interfaceC25536L);
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: b */
    public final AbstractC1196X<C25550S0> mo31729b(InterfaceC25536L interfaceC25536L, InterfaceC25591i1 interfaceC25591i1, InterfaceC21237p<? super InterfaceC25604n, ? super Integer, Unit> interfaceC21237p) {
        C1860p<C1185L<C25550S0>> c1860p = this.f87857w;
        try {
            InterfaceC25591i1 interfaceC25591i1Mo31667q = interfaceC25536L.mo31667q(interfaceC25591i1);
            try {
                mo31728a(interfaceC25536L, interfaceC21237p);
                C1185L<Object> c1185lM3087a = c1860p.m3087a();
                if (c1185lM3087a == null) {
                    c1185lM3087a = C1197Y.f3569a;
                    C19981l.m26523e(c1185lM3087a, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                interfaceC25536L.mo31667q(interfaceC25591i1Mo31667q);
                c1860p.m3088b(null);
                return c1185lM3087a;
            } catch (Throwable th2) {
                interfaceC25536L.mo31667q(interfaceC25591i1Mo31667q);
                throw th2;
            }
        } catch (Throwable th3) {
            c1860p.m3088b(null);
            throw th3;
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: c */
    public final void mo31730c(C25611p0 c25611p0) {
        InterfaceC4107j<Unit> interfaceC4107jM31714B;
        synchronized (this.f87838d) {
            try {
                C0211b.m397a(this.f87847m, c25611p0.f88024a, c25611p0);
                if (c25611p0.f88031h != null) {
                    m31711A(this, c25611p0, c25611p0);
                }
                interfaceC4107jM31714B = m31714B();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (interfaceC4107jM31714B != null) {
            ((C4111l) interfaceC4107jM31714B).resumeWith(Unit.f64582a);
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: e */
    public final boolean mo31731e() {
        return f87834B.get().booleanValue();
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: f */
    public final boolean mo31732f() {
        return false;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: g */
    public final boolean mo31733g() {
        return false;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: h */
    public final long mo31734h() {
        return ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: i */
    public final InterfaceC25631w mo31735i() {
        return null;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: k */
    public final InterfaceC18310e mo31736k() {
        return this.f87859y;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: l */
    public final boolean mo31737l() {
        return false;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: m */
    public final void mo31738m(InterfaceC25536L interfaceC25536L) {
        InterfaceC4107j<Unit> interfaceC4107jM31714B;
        synchronized (this.f87838d) {
            if (this.f87844j.m409q(interfaceC25536L)) {
                interfaceC4107jM31714B = null;
            } else {
                this.f87844j.m403e(interfaceC25536L);
                interfaceC4107jM31714B = m31714B();
            }
        }
        if (interfaceC4107jM31714B != null) {
            ((C4111l) interfaceC4107jM31714B).resumeWith(Unit.f64582a);
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: n */
    public final void mo31739n(C25611p0 c25611p0, C25608o0 c25608o0, InterfaceC25571c<?> interfaceC25571c) {
        AbstractC1189P abstractC1189P;
        boolean z10;
        boolean z11 = true;
        synchronized (this.f87838d) {
            try {
                this.f87849o.m2046m(c25611p0, c25608o0);
                Object objM2072d = this.f87850p.m2072d(c25611p0);
                if (objM2072d == null) {
                    AbstractC1189P abstractC1189P2 = C1190Q.f3540b;
                    C19981l.m26523e(abstractC1189P2, "null cannot be cast to non-null type androidx.collection.ObjectList<E of androidx.collection.ObjectListKt.emptyObjectList>");
                    abstractC1189P = abstractC1189P2;
                } else if (objM2072d instanceof C1181H) {
                    abstractC1189P = (AbstractC1189P) objM2072d;
                } else {
                    Object[] objArr = C1190Q.f3539a;
                    C1181H c1181h = new C1181H(1);
                    c1181h.m2024g(objM2072d);
                    abstractC1189P = c1181h;
                }
                if (abstractC1189P.m2064e()) {
                    C1184K c1184kM31844b = c25608o0.m31844b(interfaceC25571c, abstractC1189P);
                    Object[] objArr2 = c1184kM31844b.f3558b;
                    Object[] objArr3 = c1184kM31844b.f3559c;
                    long[] jArr = c1184kM31844b.f3557a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i10 = 0;
                        while (true) {
                            long j10 = jArr[i10];
                            if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i11 = 8 - ((~(i10 - length)) >>> 31);
                                int i12 = 0;
                                while (i12 < i11) {
                                    if ((255 & j10) < 128) {
                                        int i13 = (i10 << 3) + i12;
                                        Object obj = objArr2[i13];
                                        this.f87849o.m2046m((C25611p0) obj, (C25608o0) objArr3[i13]);
                                    }
                                    j10 >>= 8;
                                    i12++;
                                    z11 = z11;
                                }
                                z10 = z11;
                                if (i11 != 8) {
                                    break;
                                }
                            } else {
                                z10 = z11;
                            }
                            if (i10 == length) {
                                break;
                            }
                            i10++;
                            z11 = z10;
                        }
                    }
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: o */
    public final C25608o0 mo31740o(C25611p0 c25611p0) {
        C25608o0 c25608o0M2044k;
        synchronized (this.f87838d) {
            c25608o0M2044k = this.f87849o.m2044k(c25611p0);
        }
        return c25608o0M2044k;
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: p */
    public final AbstractC1196X<C25550S0> mo31741p(InterfaceC25536L interfaceC25536L, InterfaceC25591i1 interfaceC25591i1, AbstractC1196X<C25550S0> abstractC1196X) {
        C1860p<C1185L<C25550S0>> c1860p = this.f87857w;
        try {
            m31725N();
            interfaceC25536L.mo31658h(new C0214e(abstractC1196X));
            InterfaceC25591i1 interfaceC25591i1Mo31667q = interfaceC25536L.mo31667q(interfaceC25591i1);
            try {
                InterfaceC25536L interfaceC25536LM31723L = m31723L(interfaceC25536L, null);
                if (interfaceC25536LM31723L != null) {
                    m31721I(interfaceC25536L);
                    interfaceC25536LM31723L.mo31668r();
                    interfaceC25536LM31723L.mo31656f();
                }
                C1185L<Object> c1185lM3087a = c1860p.m3087a();
                if (c1185lM3087a == null) {
                    c1185lM3087a = C1197Y.f3569a;
                    C19981l.m26523e(c1185lM3087a, "null cannot be cast to non-null type androidx.collection.ScatterSet<E of androidx.collection.ScatterSetKt.emptyScatterSet>");
                }
                interfaceC25536L.mo31667q(interfaceC25591i1Mo31667q);
                c1860p.m3088b(null);
                return c1185lM3087a;
            } catch (Throwable th2) {
                interfaceC25536L.mo31667q(interfaceC25591i1Mo31667q);
                throw th2;
            }
        } catch (Throwable th3) {
            c1860p.m3088b(null);
            throw th3;
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: s */
    public final void mo31743s(C25550S0 c25550s0) {
        C1860p<C1185L<C25550S0>> c1860p = this.f87857w;
        C1185L<C25550S0> c1185lM3087a = c1860p.m3087a();
        if (c1185lM3087a == null) {
            c1185lM3087a = C1197Y.m2083a();
            c1860p.m3088b(c1185lM3087a);
        }
        c1185lM3087a.m2047d(c25550s0);
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: t */
    public final void mo31744t(C25505A c25505a) {
        synchronized (this.f87838d) {
            try {
                LinkedHashSet linkedHashSet = this.f87852r;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f87852r = linkedHashSet;
                }
                linkedHashSet.add(c25505a);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: u */
    public final InterfaceC25580f mo31745u(C8826c c8826c) {
        C25632w0 c25632w0 = this.f87837c;
        c25632w0.getClass();
        C25632w0.a aVar = new C25632w0.a();
        aVar.f88119a = c8826c;
        return c25632w0.f88117b.m3058a(aVar, c25632w0.f88118c);
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: x */
    public final void mo31746x(C25505A c25505a) {
        synchronized (this.f87838d) {
            if (this.f87841g.remove(c25505a)) {
                this.f87842h = null;
            }
            this.f87844j.m411s(c25505a);
            this.f87845k.remove(c25505a);
            Unit unit = Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: z */
    public final void m31747z() {
        synchronized (this.f87838d) {
            try {
                if (((d) this.f87856v.getValue()).compareTo(d.Idle) >= 0) {
                    this.f87856v.setValue(d.ShuttingDown);
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f87858x.mo6132a(null);
    }

    @Override // p984z0.AbstractC25634x
    /* JADX INFO: renamed from: q */
    public final void mo31742q(Set<InterfaceC3789e> set) {
    }
}
