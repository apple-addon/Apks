package p291o1;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p042bi.H;
import p252m1.AbstractC5433a;
import p252m1.C5435b;
import p252m1.C5461o;
import p252m1.y0;
import p308oi.l;

/* JADX INFO: renamed from: o1.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC5551a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y0 f66663a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f66665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f66666d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f66667e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f66668f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f66669g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public InterfaceC5553b f66670h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f66664b = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final HashMap f66671i = new HashMap();

    /* JADX INFO: renamed from: o1.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0782a extends n implements l<InterfaceC5553b, Unit> {
        public C0782a() {
            super(1);
        }

        /* JADX WARN: Type inference failed for: r6v2, types: [m1.y0, o1.b] */
        @Override // p308oi.l
        public final Unit invoke(InterfaceC5553b interfaceC5553b) {
            AbstractC5551a abstractC5551a;
            InterfaceC5553b interfaceC5553b2 = interfaceC5553b;
            if (interfaceC5553b2.w() != Integer.MAX_VALUE) {
                if (interfaceC5553b2.j().f66664b) {
                    interfaceC5553b2.l();
                }
                Iterator it = interfaceC5553b2.j().f66671i.entrySet().iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    abstractC5551a = AbstractC5551a.this;
                    if (!zHasNext) {
                        break;
                    }
                    Map.Entry entry = (Map.Entry) it.next();
                    AbstractC5551a.a(abstractC5551a, (AbstractC5433a) entry.getKey(), ((Number) entry.getValue()).intValue(), interfaceC5553b2.s());
                }
                AbstractC5558d0 abstractC5558d0 = interfaceC5553b2.s().f66712V;
                kotlin.jvm.internal.l.d(abstractC5558d0);
                while (!abstractC5558d0.equals(abstractC5551a.f66663a.s())) {
                    for (AbstractC5433a abstractC5433a : abstractC5551a.c(abstractC5558d0).keySet()) {
                        AbstractC5551a.a(abstractC5551a, abstractC5433a, abstractC5551a.d(abstractC5558d0, abstractC5433a), abstractC5558d0);
                    }
                    abstractC5558d0 = abstractC5558d0.f66712V;
                    kotlin.jvm.internal.l.d(abstractC5558d0);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC5551a(InterfaceC5553b interfaceC5553b) {
        this.f66663a = (y0) interfaceC5553b;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [kotlin.jvm.internal.k, oi.p] */
    /* JADX WARN: Type inference failed for: r2v3, types: [m1.y0, o1.b] */
    public static final void a(AbstractC5551a abstractC5551a, AbstractC5433a abstractC5433a, int i10, AbstractC5558d0 abstractC5558d0) {
        long jB;
        abstractC5551a.getClass();
        float f10 = i10;
        long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(f10)) << 32;
        long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(f10)) & 4294967295L;
        loop0: while (true) {
            jB = jFloatToRawIntBits | jFloatToRawIntBits2;
            do {
                jB = abstractC5551a.b(abstractC5558d0, jB);
                abstractC5558d0 = abstractC5558d0.f66712V;
                kotlin.jvm.internal.l.d(abstractC5558d0);
                if (abstractC5558d0.equals(abstractC5551a.f66663a.s())) {
                    break loop0;
                }
            } while (!abstractC5551a.c(abstractC5558d0).containsKey(abstractC5433a));
            float fD = abstractC5551a.d(abstractC5558d0, abstractC5433a);
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(fD);
            long jFloatToRawIntBits4 = Float.floatToRawIntBits(fD);
            jFloatToRawIntBits = jFloatToRawIntBits3 << 32;
            jFloatToRawIntBits2 = jFloatToRawIntBits4 & 4294967295L;
        }
        int iRound = Math.round(abstractC5433a instanceof C5461o ? Float.intBitsToFloat((int) (jB & 4294967295L)) : Float.intBitsToFloat((int) (jB >> 32)));
        HashMap map = abstractC5551a.f66671i;
        if (map.containsKey(abstractC5433a)) {
            int iIntValue = ((Number) H.q(abstractC5433a, map)).intValue();
            C5461o c5461o = C5435b.f64951a;
            iRound = ((Number) abstractC5433a.f64950a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iRound))).intValue();
        }
        map.put(abstractC5433a, Integer.valueOf(iRound));
    }

    public abstract long b(AbstractC5558d0 abstractC5558d0, long j10);

    public abstract Map<AbstractC5433a, Integer> c(AbstractC5558d0 abstractC5558d0);

    public abstract int d(AbstractC5558d0 abstractC5558d0, AbstractC5433a abstractC5433a);

    public final boolean e() {
        return this.f66665c || this.f66667e || this.f66668f || this.f66669g;
    }

    public final boolean f() {
        i();
        return this.f66670h != null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [m1.y0, o1.b] */
    public final void g() {
        this.f66664b = true;
        ?? r10 = this.f66663a;
        InterfaceC5553b interfaceC5553bG = r10.g();
        if (interfaceC5553bG == null) {
            return;
        }
        if (this.f66665c) {
            interfaceC5553bG.O();
        } else if (this.f66667e || this.f66666d) {
            interfaceC5553bG.requestLayout();
        }
        if (this.f66668f) {
            r10.O();
        }
        if (this.f66669g) {
            r10.requestLayout();
        }
        interfaceC5553bG.j().g();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [m1.y0, o1.b] */
    public final void h() {
        HashMap map = this.f66671i;
        map.clear();
        C0782a c0782a = new C0782a();
        ?? r10 = this.f66663a;
        r10.n(c0782a);
        map.putAll(c(r10.s()));
        this.f66664b = false;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [m1.y0, o1.b] */
    /* JADX WARN: Type inference failed for: r1v1, types: [o1.b] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public final void i() {
        InterfaceC5553b interfaceC5553b;
        AbstractC5551a abstractC5551aJ;
        AbstractC5551a abstractC5551aJ2;
        boolean zE = e();
        ?? r10 = this.f66663a;
        ?? r11 = r10;
        if (!zE) {
            InterfaceC5553b interfaceC5553bG = r10.g();
            if (interfaceC5553bG == null) {
                return;
            }
            InterfaceC5553b interfaceC5553b2 = interfaceC5553bG.j().f66670h;
            if (interfaceC5553b2 == null) {
                interfaceC5553b = this.f66670h;
                if (interfaceC5553b != null) {
                    return;
                } else {
                    return;
                }
            }
            boolean zE2 = interfaceC5553b2.j().e();
            r11 = interfaceC5553b2;
            if (!zE2) {
                interfaceC5553b = this.f66670h;
                if (interfaceC5553b != null || interfaceC5553b.j().e()) {
                    return;
                }
                InterfaceC5553b interfaceC5553bG2 = interfaceC5553b.g();
                if (interfaceC5553bG2 != null && (abstractC5551aJ2 = interfaceC5553bG2.j()) != null) {
                    abstractC5551aJ2.i();
                }
                InterfaceC5553b interfaceC5553bG3 = interfaceC5553b.g();
                r11 = (interfaceC5553bG3 == null || (abstractC5551aJ = interfaceC5553bG3.j()) == null) ? 0 : abstractC5551aJ.f66670h;
            }
        }
        this.f66670h = r11;
    }
}
