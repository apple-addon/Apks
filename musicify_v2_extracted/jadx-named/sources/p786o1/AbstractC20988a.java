package p786o1;

import bi.C10056H;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p757m1.AbstractC20507a;
import p757m1.AbstractC20556y0;
import p757m1.C20509b;
import p757m1.C20535o;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: o1.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC20988a {

    /* JADX INFO: renamed from: a */
    public final AbstractC20556y0 f68337a;

    /* JADX INFO: renamed from: c */
    public boolean f68339c;

    /* JADX INFO: renamed from: d */
    public boolean f68340d;

    /* JADX INFO: renamed from: e */
    public boolean f68341e;

    /* JADX INFO: renamed from: f */
    public boolean f68342f;

    /* JADX INFO: renamed from: g */
    public boolean f68343g;

    /* JADX INFO: renamed from: h */
    public InterfaceC20990b f68344h;

    /* JADX INFO: renamed from: b */
    public boolean f68338b = true;

    /* JADX INFO: renamed from: i */
    public final HashMap f68345i = new HashMap();

    /* JADX INFO: renamed from: o1.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21233l<InterfaceC20990b, Unit> {
        public a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [m1.y0, o1.b] */
        @Override // p803oi.InterfaceC21233l
        public final Unit invoke(InterfaceC20990b interfaceC20990b) {
            AbstractC20988a abstractC20988a;
            InterfaceC20990b interfaceC20990b2 = interfaceC20990b;
            if (interfaceC20990b2.mo27668w() != Integer.MAX_VALUE) {
                if (interfaceC20990b2.mo27660j().f68338b) {
                    interfaceC20990b2.mo27661l();
                }
                Iterator it = interfaceC20990b2.mo27660j().f68345i.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    abstractC20988a = AbstractC20988a.this;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    AbstractC20988a.m27698a(abstractC20988a, (AbstractC20507a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC20990b2.mo27666s());
                }
                AbstractC20995d0 abstractC20995d0 = interfaceC20990b2.mo27666s().f68386V;
                C19981l.m26522d(abstractC20995d0);
                while (!abstractC20995d0.equals(abstractC20988a.f68337a.mo27666s())) {
                    for (AbstractC20507a abstractC20507a : abstractC20988a.mo27615c(abstractC20995d0).keySet()) {
                        AbstractC20988a.m27698a(abstractC20988a, abstractC20507a, abstractC20988a.mo27616d(abstractC20995d0, abstractC20507a), abstractC20995d0);
                    }
                    abstractC20995d0 = abstractC20995d0.f68386V;
                    C19981l.m26522d(abstractC20995d0);
                }
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC20988a(InterfaceC20990b interfaceC20990b) {
        this.f68337a = (AbstractC20556y0) interfaceC20990b;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.internal.k, oi.p] */
    /* JADX WARN: Type inference failed for: r2v3, types: [m1.y0, o1.b] */
    /* JADX INFO: renamed from: a */
    public static final void m27698a(AbstractC20988a abstractC20988a, AbstractC20507a abstractC20507a, int i10, AbstractC20995d0 abstractC20995d0) {
        long jMo27614b;
        abstractC20988a.getClass();
        float f10 = i10;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f10)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f10)) & 4294967295L;
        loop0: while (true) {
            jMo27614b = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jMo27614b = abstractC20988a.mo27614b(abstractC20995d0, jMo27614b);
                abstractC20995d0 = abstractC20995d0.f68386V;
                C19981l.m26522d(abstractC20995d0);
                if (abstractC20995d0.equals(abstractC20988a.f68337a.mo27666s())) {
                    break loop0;
                }
            } while (!abstractC20988a.mo27615c(abstractC20995d0).containsKey(abstractC20507a));
            float fMo27616d = abstractC20988a.mo27616d(abstractC20995d0, abstractC20507a);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fMo27616d);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fMo27616d);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(abstractC20507a instanceof C20535o ? Float.intBitsToFloat((int) (jMo27614b & 4294967295L)) : Float.intBitsToFloat((int) (jMo27614b >> 32)));
        HashMap map = abstractC20988a.f68345i;
        if (map.containsKey(abstractC20507a)) {
            int iIntValue = ((Number) C10056H.m14322q(abstractC20507a, map)).intValue();
            C20535o c20535o = C20509b.f66602a;
            iRound = ((Number) abstractC20507a.f66601a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(abstractC20507a, Integer.valueOf(iRound));
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo27614b(AbstractC20995d0 abstractC20995d0, long j10);

    /* JADX INFO: renamed from: c */
    public abstract Map<AbstractC20507a, Integer> mo27615c(AbstractC20995d0 abstractC20995d0);

    /* JADX INFO: renamed from: d */
    public abstract int mo27616d(AbstractC20995d0 abstractC20995d0, AbstractC20507a abstractC20507a);

    /* JADX INFO: renamed from: e */
    public final boolean m27699e() {
        return this.f68339c || this.f68341e || this.f68342f || this.f68343g;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m27700f() {
        m27703i();
        return this.f68344h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [m1.y0, o1.b] */
    /* JADX INFO: renamed from: g */
    public final void m27701g() {
        this.f68338b = true;
        ?? r10 = this.f68337a;
        InterfaceC20990b interfaceC20990bMo27659g = r10.mo27659g();
        if (interfaceC20990bMo27659g == null) {
            return;
        }
        if (this.f68339c) {
            interfaceC20990bMo27659g.mo27656O();
        } else if (this.f68341e || this.f68340d) {
            interfaceC20990bMo27659g.requestLayout();
        }
        if (this.f68342f) {
            r10.mo27656O();
        }
        if (this.f68343g) {
            r10.requestLayout();
        }
        interfaceC20990bMo27659g.mo27660j().m27701g();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [m1.y0, o1.b] */
    /* JADX INFO: renamed from: h */
    public final void m27702h() {
        HashMap map = this.f68345i;
        map.clear();
        a aVar = new a();
        ?? r10 = this.f68337a;
        r10.mo27663n(aVar);
        map.putAll(mo27615c(r10.mo27666s()));
        this.f68338b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [m1.y0, o1.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [o1.b] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: i */
    public final void m27703i() {
        InterfaceC20990b interfaceC20990b;
        AbstractC20988a abstractC20988aMo27660j;
        AbstractC20988a abstractC20988aMo27660j2;
        boolean zM27699e = m27699e();
        ?? r10 = this.f68337a;
        ?? r11 = r10;
        if (!zM27699e) {
            InterfaceC20990b interfaceC20990bMo27659g = r10.mo27659g();
            if (interfaceC20990bMo27659g == null) {
                return;
            }
            InterfaceC20990b interfaceC20990b2 = interfaceC20990bMo27659g.mo27660j().f68344h;
            if (interfaceC20990b2 == null) {
                interfaceC20990b = this.f68344h;
                if (interfaceC20990b != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zM27699e2 = interfaceC20990b2.mo27660j().m27699e();
            r11 = interfaceC20990b2;
            if (!zM27699e2) {
                interfaceC20990b = this.f68344h;
                if (interfaceC20990b != null || interfaceC20990b.mo27660j().m27699e()) {
                    return;
                }
                InterfaceC20990b interfaceC20990bMo27659g2 = interfaceC20990b.mo27659g();
                if (interfaceC20990bMo27659g2 != null && (abstractC20988aMo27660j2 = interfaceC20990bMo27659g2.mo27660j()) != null) {
                    abstractC20988aMo27660j2.m27703i();
                }
                InterfaceC20990b interfaceC20990bMo27659g3 = interfaceC20990b.mo27659g();
                r11 = (interfaceC20990bMo27659g3 == null || (abstractC20988aMo27660j = interfaceC20990bMo27659g3.mo27660j()) == null) ? 0 : abstractC20988aMo27660j.f68344h;
            }
        }
        this.f68344h = r11;
    }
}
