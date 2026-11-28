package p150H;

import bi.C10075n;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p000A.C0004e;
import p048C4.C0558f;
import p108F.C1184K;
import p108F.C1195W;
import p151H0.C1853i;
import p170I.C2046C0;
import p170I.C2072P0;
import p170I.C2096b0;
import p170I.C2118i1;
import p170I.C2128m;
import p228Kf.C3300f;
import p253M0.C3584q;
import p253M0.C3588u;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.EnumC4300n;
import p355Qj.C4888s;
import p757m1.C20486O;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: H.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1793c {

    /* JADX INFO: renamed from: a */
    public static final long f5790a;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f5791b = 0;

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a<S> extends AbstractC19983n implements InterfaceC21233l<InterfaceC1825q<S>, C1791b0> {

        /* JADX INFO: renamed from: a */
        public static final a f5792a = new a(1);

        @Override // p803oi.InterfaceC21233l
        public final C1791b0 invoke(Object obj) {
            C1763N0 c1763n0M2991b = C1824p0.m3042e(C2128m.m3509f(C13449BR.isEnabled, 90, null, 4), 2).m2991b(C1824p0.m3044g(C2128m.m3509f(C13449BR.isEnabled, 90, null, 4), 0.92f));
            C1767P0 c1767p0M3043f = C1824p0.m3043f(C2128m.m3509f(90, 0, null, 6), 2);
            int i10 = C1793c.f5791b;
            return new C1791b0(c1763n0M2991b, c1767p0M3043f);
        }
    }

    /* JADX INFO: renamed from: H.c$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ S f5794a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i f5795b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<InterfaceC1825q<S>, C1791b0> f5796c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4274c f5797d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f5798e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21233l<S, Object> f5799f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21239r<InterfaceC1817m, S, InterfaceC25604n, Integer, Unit> f5800g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f5801h;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f5802j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(S s10, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l, InterfaceC4274c interfaceC4274c, String str, InterfaceC21233l<? super S, ? extends Object> interfaceC21233l2, InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, int i10, int i11) {
            super(2);
            this.f5794a = s10;
            this.f5795b = interfaceC4280i;
            this.f5796c = interfaceC21233l;
            this.f5797d = interfaceC4274c;
            this.f5798e = str;
            this.f5799f = interfaceC21233l2;
            this.f5800g = interfaceC21239r;
            this.f5801h = i10;
            this.f5802j = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f5801h | 1);
            String str = this.f5798e;
            C1793c.m3028b(this.f5794a, this.f5795b, this.f5796c, this.f5797d, str, this.f5799f, this.f5800g, interfaceC25604n, iM16738m, this.f5802j);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: H.c$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2046C0<S> f5804a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ S f5805b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<InterfaceC1825q<S>, C1791b0> f5806c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ C1827r<S> f5807d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ C3584q<S> f5808e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21239r<InterfaceC1817m, S, InterfaceC25604n, Integer, Unit> f5809f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(C2046C0<S> c2046c0, S s10, InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l, C1827r<S> c1827r, C3584q<S> c3584q, InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r) {
            super(2);
            this.f5804a = c2046c0;
            this.f5805b = s10;
            this.f5806c = interfaceC21233l;
            this.f5807d = c1827r;
            this.f5808e = c3584q;
            this.f5809f = interfaceC21239r;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
                C1791b0 c1791b0Mo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                InterfaceC21233l<InterfaceC1825q<S>, C1791b0> interfaceC21233l = this.f5806c;
                C1827r<S> c1827r = this.f5807d;
                if (c1791b0Mo31795A == c26305a) {
                    c1791b0Mo31795A = interfaceC21233l.invoke(c1827r);
                    interfaceC25604n2.mo31830t(c1791b0Mo31795A);
                }
                C1791b0 c1791b0 = (C1791b0) c1791b0Mo31795A;
                C2046C0<S> c2046c0 = this.f5804a;
                Object objMo3055b = c2046c0.m3398e().mo3055b();
                Object obj = this.f5805b;
                boolean zMo31813c = interfaceC25604n2.mo31813c(C19981l.m26521c(objMo3055b, obj));
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31813c || objMo31795A == c26305a) {
                    objMo31795A = C19981l.m26521c(c2046c0.m3398e().mo3055b(), obj) ? AbstractC1765O0.f5725a : interfaceC21233l.invoke(c1827r).f5785b;
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                AbstractC1765O0 abstractC1765O0 = (AbstractC1765O0) objMo31795A;
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                C25512C0 c25512c0 = c2046c0.f6625d;
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C1827r.a(C19981l.m26521c(obj, c25512c0.getValue()));
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                C1827r.a aVar = (C1827r.a) objMo31795A2;
                AbstractC1761M0 abstractC1761M0 = c1791b0.f5784a;
                InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c1791b0);
                Object objMo31795A3 = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C1799e(c1791b0);
                    interfaceC25604n2.mo31830t(objMo31795A3);
                }
                InterfaceC4280i interfaceC4280iM27037a = C20486O.m27037a(aVar2, (InterfaceC21238q) objMo31795A3);
                aVar.f5906a.setValue(Boolean.valueOf(C19981l.m26521c(obj, c25512c0.getValue())));
                InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM27037a.mo6436d1(aVar);
                boolean zMo31797C2 = interfaceC25604n2.mo31797C(obj);
                Object objMo31795A4 = interfaceC25604n2.mo31795A();
                if (zMo31797C2 || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C1802f(obj);
                    interfaceC25604n2.mo31830t(objMo31795A4);
                }
                InterfaceC21233l interfaceC21233l2 = (InterfaceC21233l) objMo31795A4;
                boolean zMo31809O = interfaceC25604n2.mo31809O(abstractC1765O0);
                Object objMo31795A5 = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A5 == c26305a) {
                    objMo31795A5 = new C1805g(abstractC1765O0);
                    interfaceC25604n2.mo31830t(objMo31795A5);
                }
                C1771S.m2996a(c2046c0, interfaceC21233l2, interfaceC4280iMo6436d1, abstractC1761M0, abstractC1765O0, (InterfaceC21237p) objMo31795A5, C1853i.m3073c(-143346359, true, new C1811j(this.f5808e, obj, c1827r, this.f5809f), interfaceC25604n2), interfaceC25604n2, 12582912);
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: H.c$f */
    /* JADX INFO: compiled from: MusicApp */
    public static final class f extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2046C0<S> f5810a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC4280i f5811b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l<InterfaceC1825q<S>, C1791b0> f5812c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC4274c f5813d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC21233l<S, Object> f5814e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ InterfaceC21239r<InterfaceC1817m, S, InterfaceC25604n, Integer, Unit> f5815f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ int f5816g;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ int f5817h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(C2046C0<S> c2046c0, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l, InterfaceC4274c interfaceC4274c, InterfaceC21233l<? super S, ? extends Object> interfaceC21233l2, InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, int i10, int i11) {
            super(2);
            this.f5810a = c2046c0;
            this.f5811b = interfaceC4280i;
            this.f5812c = interfaceC21233l;
            this.f5813d = interfaceC4274c;
            this.f5814e = interfaceC21233l2;
            this.f5815f = interfaceC21239r;
            this.f5816g = i10;
            this.f5817h = i11;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            num.intValue();
            int iM16738m = C13017o.m16738m(this.f5816g | 1);
            C2046C0<S> c2046c0 = this.f5810a;
            InterfaceC4274c interfaceC4274c = this.f5813d;
            C1793c.m3027a(c2046c0, this.f5811b, this.f5812c, interfaceC4274c, this.f5814e, this.f5815f, interfaceC25604n, iM16738m, this.f5817h);
            return Unit.f64582a;
        }
    }

    static {
        long j10 = Integer.MIN_VALUE;
        f5790a = (j10 & 4294967295L) | (j10 << 32);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0153  */
    /* JADX WARN: Code duplicated, block: B:102:0x0162  */
    /* JADX WARN: Code duplicated, block: B:105:0x0171  */
    /* JADX WARN: Code duplicated, block: B:107:0x017b  */
    /* JADX WARN: Code duplicated, block: B:111:0x0190  */
    /* JADX WARN: Code duplicated, block: B:116:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:119:0x01c2 A[LOOP:0: B:114:0x019f->B:119:0x01c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:122:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:126:0x01e4  */
    /* JADX WARN: Code duplicated, block: B:130:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:132:0x020c A[LOOP:2: B:131:0x020a->B:132:0x020c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:136:0x024b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:137:0x024d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0266 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:141:0x0268  */
    /* JADX WARN: Code duplicated, block: B:144:0x0290  */
    /* JADX WARN: Code duplicated, block: B:145:0x0296  */
    /* JADX WARN: Code duplicated, block: B:147:0x029c  */
    /* JADX WARN: Code duplicated, block: B:150:0x02af  */
    /* JADX WARN: Code duplicated, block: B:152:0x02d1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:155:0x02db  */
    /* JADX WARN: Code duplicated, block: B:158:0x02e2  */
    /* JADX WARN: Code duplicated, block: B:161:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:164:0x0316  */
    /* JADX WARN: Code duplicated, block: B:167:0x033c  */
    /* JADX WARN: Code duplicated, block: B:168:0x0340  */
    /* JADX WARN: Code duplicated, block: B:171:0x036d  */
    /* JADX WARN: Code duplicated, block: B:173:0x0385  */
    /* JADX WARN: Code duplicated, block: B:175:0x0390  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:182:0x03be  */
    /* JADX WARN: Code duplicated, block: B:184:0x01c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x01c0 A[EDGE_INSN: B:185:0x01c0->B:118:0x01c0 BREAK  A[LOOP:0: B:114:0x019f->B:119:0x01c2], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:188:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0066  */
    /* JADX WARN: Code duplicated, block: B:41:0x006a  */
    /* JADX WARN: Code duplicated, block: B:43:0x0072  */
    /* JADX WARN: Code duplicated, block: B:44:0x0075  */
    /* JADX WARN: Code duplicated, block: B:48:0x007d  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x0088  */
    /* JADX WARN: Code duplicated, block: B:53:0x008c  */
    /* JADX WARN: Code duplicated, block: B:56:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:79:0x00de  */
    /* JADX WARN: Code duplicated, block: B:80:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:84:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:87:0x010b  */
    /* JADX WARN: Code duplicated, block: B:88:0x010d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0114 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:92:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x012c  */
    /* JADX WARN: Code duplicated, block: B:98:0x014c  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final <S> void m3027a(C2046C0<S> c2046c0, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l, InterfaceC4274c interfaceC4274c, InterfaceC21233l<? super S, ? extends Object> interfaceC21233l2, InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        InterfaceC4274c interfaceC4274c2;
        int i12;
        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l3;
        int i13;
        InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r2;
        boolean z10;
        InterfaceC4274c interfaceC4274c3;
        C25613q c25613q;
        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l4;
        C25550S0 c25550s0M31919a0;
        InterfaceC25604n.a.C26305a c26305a;
        EnumC4300n enumC4300n;
        int i14;
        boolean z11;
        Object objMo31795A;
        C1827r c1827r;
        boolean z12;
        C2096b0 c2096b0;
        Object obj;
        C3584q c3584q;
        boolean z13;
        Object objMo31795A2;
        C1184K c1184k;
        C25512C0 c25512c0;
        boolean zM26521c;
        C25512C0 c25512c1;
        int size;
        int i15;
        InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l5;
        C1827r c1827r2;
        boolean zMo31809O;
        C1791b0 c1791b0Mo31795A;
        boolean zMo31809O2;
        Object objMo31795A3;
        InterfaceC25623t0 interfaceC25623t0;
        InterfaceC25623t0 interfaceC25623t0M1095j;
        C1827r c1827r3;
        C2046C0<S> c2046c1;
        boolean zBooleanValue;
        InterfaceC4280i interfaceC4280iM5180g;
        C3584q c3584q2;
        C1827r c1827r4;
        C2046C0.a aVarM3419b;
        C25613q c25613q2;
        Object objMo31795A4;
        C20956E.a aVar;
        int size2;
        int i16;
        InterfaceC21237p interfaceC21237p;
        boolean z14;
        C25613q c25613q3;
        boolean zMo31809O3;
        Object objMo31795A5;
        InterfaceC1789a1 interfaceC1789a1;
        ListIterator listIterator;
        int i17;
        C3588u c3588u;
        ListIterator listIterator2;
        Object objMo31795A6;
        int i18;
        InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l6 = interfaceC21233l;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(511725103);
        int i19 = (i10 & 6) == 0 ? (c25613qMo31819i.mo31809O(c2046c0) ? 4 : 2) | i10 : i10;
        if ((i10 & 48) == 0) {
            i19 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i19 |= c25613qMo31819i.mo31797C(interfaceC21233l6) ? 256 : 128;
        }
        int i20 = i11 & 4;
        if (i20 == 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4274c2 = interfaceC4274c;
                i19 |= c25613qMo31819i.mo31809O(interfaceC4274c2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i12 = i11 & 8;
            if (i12 != 0) {
                if ((i10 & 24576) == 0) {
                    interfaceC21233l3 = interfaceC21233l2;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l3)) {
                        i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i19 |= i13;
                }
                if ((196608 & i10) == 0) {
                    interfaceC21239r2 = interfaceC21239r;
                    if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                        i18 = 131072;
                    } else {
                        i18 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i19 |= i18;
                } else {
                    interfaceC21239r2 = interfaceC21239r;
                }
                if ((74899 & i19) != 74898) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i20 != 0) {
                        interfaceC4274c3 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c3 = interfaceC4274c2;
                    }
                    if (i12 != 0) {
                        objMo31795A6 = c25613qMo31819i.mo31795A();
                        if (objMo31795A6 == c26305a) {
                            objMo31795A6 = d.f5803a;
                            c25613qMo31819i.mo31830t(objMo31795A6);
                        }
                        interfaceC21233l3 = (InterfaceC21233l) objMo31795A6;
                    }
                    enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                    i14 = i19 & 14;
                    if (i14 == 4) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (z11 || objMo31795A == c26305a) {
                        objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    c1827r = (C1827r) objMo31795A;
                    if (i14 == 4) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    Object objMo31795A7 = c25613qMo31819i.mo31795A();
                    c2096b0 = c2046c0.f6622a;
                    obj = objMo31795A7;
                    if (z12 || objMo31795A7 == c26305a) {
                        Object[] objArr = {c2096b0.f6777b.getValue()};
                        C3584q c3584q3 = new C3584q();
                        c3584q3.addAll(C10075n.m14379m0(objArr));
                        c25613qMo31819i.mo31830t(c3584q3);
                        obj = c3584q3;
                    }
                    c3584q = (C3584q) obj;
                    if (i14 == 4) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (z13 || objMo31795A2 == c26305a) {
                        objMo31795A2 = C1195W.m2076b();
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    c1184k = (C1184K) objMo31795A2;
                    if (!c3584q.contains(c2096b0.f6777b.getValue())) {
                        c3584q.clear();
                        c3584q.add(c2096b0.f6777b.getValue());
                    }
                    T value = c2096b0.f6777b.getValue();
                    c25512c0 = c2046c0.f6625d;
                    zM26521c = C19981l.m26521c(value, c25512c0.getValue());
                    c25512c1 = c2096b0.f6777b;
                    if (zM26521c) {
                        if (c3584q.size() == 1 || !C19981l.m26521c(c3584q.get(0), c25512c1.getValue())) {
                            c3584q.clear();
                            c3584q.add(c25512c1.getValue());
                        }
                        if (c1184k.f3561e == 1 || c1184k.m2070b(c25512c1.getValue())) {
                            c1184k.m2040g();
                        }
                        c1827r.f5901b = interfaceC4274c3;
                        c1827r.f5902c = enumC4300n;
                    }
                    if (!C19981l.m26521c(c25512c1.getValue(), c25512c0.getValue()) && !c3584q.contains(c25512c0.getValue())) {
                        listIterator = c3584q.listIterator();
                        i17 = 0;
                        while (true) {
                            c3588u = (C3588u) listIterator;
                            listIterator2 = listIterator;
                            if (c3588u.hasNext()) {
                                i17 = -1;
                                break;
                            } else {
                                if (C19981l.m26521c(interfaceC21233l3.invoke((Object) c3588u.next()), interfaceC21233l3.invoke((Object) c25512c0.getValue()))) {
                                    break;
                                }
                                i17++;
                                listIterator = listIterator2;
                            }
                        }
                        if (i17 == -1) {
                            c3584q.add(c25512c0.getValue());
                        } else {
                            c3584q.set(i17, c25512c0.getValue());
                        }
                    }
                    if (c1184k.m2070b(c25512c0.getValue()) || !c1184k.m2070b(c25512c1.getValue())) {
                        c25613qMo31819i.mo31810P(1966410449);
                        c1184k.m2040g();
                        size = c3584q.size();
                        for (i15 = 0; i15 < size; i15++) {
                            Object obj2 = c3584q.get(i15);
                            C1827r c1827r5 = c1827r;
                            c1184k.m2046m(obj2, C1853i.m3073c(-23915175, true, new e(c2046c0, obj2, interfaceC21233l6, c1827r5, c3584q, interfaceC21239r2), c25613qMo31819i));
                            interfaceC21239r2 = interfaceC21239r;
                            interfaceC21233l6 = interfaceC21233l6;
                            c1827r = c1827r5;
                        }
                        interfaceC21233l5 = interfaceC21233l6;
                        c1827r2 = c1827r;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        c25613qMo31819i.mo31810P(1925931827);
                        c25613qMo31819i.m31917Y(false);
                        interfaceC21233l5 = interfaceC21233l6;
                        c1827r2 = c1827r;
                    }
                    zMo31809O = c25613qMo31819i.mo31809O(c2046c0.m3398e()) | c25613qMo31819i.mo31809O(c1827r2);
                    c1791b0Mo31795A = c25613qMo31819i.mo31795A();
                    if (zMo31809O || c1791b0Mo31795A == c26305a) {
                        c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                        c25613qMo31819i.mo31830t(c1791b0Mo31795A);
                    }
                    C1791b0 c1791b0 = (C1791b0) c1791b0Mo31795A;
                    c1827r2.getClass();
                    zMo31809O2 = c25613qMo31819i.mo31809O(c1827r2);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31809O2 || objMo31795A3 == c26305a) {
                        objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                    interfaceC25623t0M1095j = C0558f.m1095j(c1791b0.f5787d, c25613qMo31819i);
                    c1827r3 = c1827r2;
                    c2046c1 = c1827r3.f5900a;
                    if (C19981l.m26521c(c2046c1.f6622a.f6777b.getValue(), c2046c1.f6625d.getValue())) {
                        interfaceC25623t0.setValue(Boolean.FALSE);
                    } else if (interfaceC25623t0M1095j.getValue() != 0) {
                        interfaceC25623t0.setValue(Boolean.TRUE);
                    }
                    zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                    interfaceC4280iM5180g = InterfaceC4280i.a.f14547a;
                    if (zBooleanValue) {
                        c25613qMo31819i.mo31810P(1353077497);
                        c3584q2 = c3584q;
                        c1827r4 = c1827r3;
                        c25613q3 = c25613qMo31819i;
                        aVarM3419b = C2072P0.m3419b(c2046c1, C2118i1.f6840h, null, c25613q3, 0, 2);
                        zMo31809O3 = c25613q3.mo31809O(aVarM3419b);
                        objMo31795A5 = c25613q3.mo31795A();
                        if (zMo31809O3 || objMo31795A5 == c26305a) {
                            interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                            if (interfaceC1789a1 != null || interfaceC1789a1.mo3024a()) {
                                interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                            }
                            c25613q3.mo31830t(interfaceC4280iM5180g);
                            objMo31795A5 = interfaceC4280iM5180g;
                        }
                        interfaceC4280iM5180g = (InterfaceC4280i) objMo31795A5;
                        c25613q3.m31917Y(false);
                        c25613q2 = c25613q3;
                    } else {
                        c3584q2 = c3584q;
                        C25613q c25613q4 = c25613qMo31819i;
                        c1827r4 = c1827r3;
                        c25613q4.mo31810P(1353343539);
                        c25613q4.m31917Y(false);
                        aVarM3419b = null;
                        c1827r4.f5905f = null;
                        c25613q2 = c25613q4;
                    }
                    InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280i.mo6436d1(interfaceC4280iM5180g.mo6436d1(new C1827r.b(aVarM3419b, interfaceC25623t0M1095j, c1827r4)));
                    objMo31795A4 = c25613q2.mo31795A();
                    if (objMo31795A4 == c26305a) {
                        objMo31795A4 = new C1815l(c1827r4);
                        c25613q2.mo31830t(objMo31795A4);
                    }
                    C1815l c1815l = (C1815l) objMo31795A4;
                    int iHashCode = Long.hashCode(c25613q2.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T = c25613q2.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613q2);
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q2.mo31801G();
                    if (c25613q2.f88052S) {
                        c25613q2.mo31802H(aVar);
                    } else {
                        c25613q2.mo31828r();
                    }
                    C25528H1.m31692c(c1815l, InterfaceC21000g.a.f68445f, c25613q2);
                    C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q2);
                    C25528H1.m31690a(c25613q2, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                    C25528H1.m31691b(c25613q2, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q2);
                    c25613q2.mo31810P(-860173498);
                    size2 = c3584q2.size();
                    i16 = 0;
                    while (i16 < size2) {
                        C3584q c3584q4 = c3584q2;
                        C0004e c0004e = (Object) c3584q4.get(i16);
                        c25613q2.mo31800F(-2026002954, interfaceC21233l3.invoke(c0004e));
                        interfaceC21237p = (InterfaceC21237p) c1184k.m2072d(c0004e);
                        if (interfaceC21237p == null) {
                            c25613q2.mo31810P(1618454323);
                            z14 = false;
                        } else {
                            z14 = false;
                            c25613q2.mo31810P(-2026001778);
                            interfaceC21237p.invoke(c25613q2, 0);
                        }
                        c25613q2.m31917Y(z14);
                        c25613q2.m31917Y(z14);
                        i16++;
                        c3584q2 = c3584q4;
                    }
                    c25613q2.m31917Y(false);
                    c25613q2.m31917Y(true);
                    c25613q = c25613q2;
                } else {
                    C25613q c25613q5 = c25613qMo31819i;
                    c25613q5.mo31803I();
                    interfaceC4274c3 = interfaceC4274c2;
                    c25613q = c25613q5;
                }
                interfaceC21233l4 = interfaceC21233l3;
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new f(c2046c0, interfaceC4280i, interfaceC21233l, interfaceC4274c3, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i19 |= 24576;
            interfaceC21233l3 = interfaceC21233l2;
            if ((196608 & i10) == 0) {
                interfaceC21239r2 = interfaceC21239r;
                if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                    i18 = 131072;
                } else {
                    i18 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i19 |= i18;
            } else {
                interfaceC21239r2 = interfaceC21239r;
            }
            if ((74899 & i19) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                c26305a = InterfaceC25604n.a.f87992a;
                if (i20 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i12 != 0) {
                    objMo31795A6 = c25613qMo31819i.mo31795A();
                    if (objMo31795A6 == c26305a) {
                        objMo31795A6 = d.f5803a;
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    }
                    interfaceC21233l3 = (InterfaceC21233l) objMo31795A6;
                }
                enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                i14 = i19 & 14;
                if (i14 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z11) {
                    objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c1827r = (C1827r) objMo31795A;
                if (i14 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objMo31795A8 = c25613qMo31819i.mo31795A();
                c2096b0 = c2046c0.f6622a;
                obj = objMo31795A8;
                if (z12) {
                    Object[] objArr2 = {c2096b0.f6777b.getValue()};
                    C3584q c3584q5 = new C3584q();
                    c3584q5.addAll(C10075n.m14379m0(objArr2));
                    c25613qMo31819i.mo31830t(c3584q5);
                    obj = c3584q5;
                } else {
                    Object[] objArr3 = {c2096b0.f6777b.getValue()};
                    C3584q c3584q6 = new C3584q();
                    c3584q6.addAll(C10075n.m14379m0(objArr3));
                    c25613qMo31819i.mo31830t(c3584q6);
                    obj = c3584q6;
                }
                c3584q = (C3584q) obj;
                if (i14 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A2 = C1195W.m2076b();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = C1195W.m2076b();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c1184k = (C1184K) objMo31795A2;
                if (!c3584q.contains(c2096b0.f6777b.getValue())) {
                    c3584q.clear();
                    c3584q.add(c2096b0.f6777b.getValue());
                }
                T value2 = c2096b0.f6777b.getValue();
                c25512c0 = c2046c0.f6625d;
                zM26521c = C19981l.m26521c(value2, c25512c0.getValue());
                c25512c1 = c2096b0.f6777b;
                if (zM26521c) {
                    if (c3584q.size() == 1) {
                        c3584q.clear();
                        c3584q.add(c25512c1.getValue());
                    } else {
                        c3584q.clear();
                        c3584q.add(c25512c1.getValue());
                    }
                    if (c1184k.f3561e == 1) {
                        c1184k.m2040g();
                    } else {
                        c1184k.m2040g();
                    }
                    c1827r.f5901b = interfaceC4274c3;
                    c1827r.f5902c = enumC4300n;
                }
                if (!C19981l.m26521c(c25512c1.getValue(), c25512c0.getValue())) {
                    listIterator = c3584q.listIterator();
                    i17 = 0;
                    while (true) {
                        c3588u = (C3588u) listIterator;
                        listIterator2 = listIterator;
                        if (c3588u.hasNext()) {
                            i17 = -1;
                            break;
                        } else if (C19981l.m26521c(interfaceC21233l3.invoke((Object) c3588u.next()), interfaceC21233l3.invoke((Object) c25512c0.getValue()))) {
                            break;
                            break;
                        } else {
                            i17++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i17 == -1) {
                        c3584q.add(c25512c0.getValue());
                    } else {
                        c3584q.set(i17, c25512c0.getValue());
                    }
                }
                if (c1184k.m2070b(c25512c0.getValue())) {
                    c25613qMo31819i.mo31810P(1966410449);
                    c1184k.m2040g();
                    size = c3584q.size();
                    while (i15 < size) {
                        Object obj3 = c3584q.get(i15);
                        C1827r c1827r6 = c1827r;
                        c1184k.m2046m(obj3, C1853i.m3073c(-23915175, true, new e(c2046c0, obj3, interfaceC21233l6, c1827r6, c3584q, interfaceC21239r2), c25613qMo31819i));
                        interfaceC21239r2 = interfaceC21239r;
                        interfaceC21233l6 = interfaceC21233l6;
                        c1827r = c1827r6;
                    }
                    interfaceC21233l5 = interfaceC21233l6;
                    c1827r2 = c1827r;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1966410449);
                    c1184k.m2040g();
                    size = c3584q.size();
                    while (i15 < size) {
                        Object obj4 = c3584q.get(i15);
                        C1827r c1827r7 = c1827r;
                        c1184k.m2046m(obj4, C1853i.m3073c(-23915175, true, new e(c2046c0, obj4, interfaceC21233l6, c1827r7, c3584q, interfaceC21239r2), c25613qMo31819i));
                        interfaceC21239r2 = interfaceC21239r;
                        interfaceC21233l6 = interfaceC21233l6;
                        c1827r = c1827r7;
                    }
                    interfaceC21233l5 = interfaceC21233l6;
                    c1827r2 = c1827r;
                    c25613qMo31819i.m31917Y(false);
                }
                zMo31809O = c25613qMo31819i.mo31809O(c2046c0.m3398e()) | c25613qMo31819i.mo31809O(c1827r2);
                c1791b0Mo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                    c25613qMo31819i.mo31830t(c1791b0Mo31795A);
                } else {
                    c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                    c25613qMo31819i.mo31830t(c1791b0Mo31795A);
                }
                C1791b0 c1791b1 = (C1791b0) c1791b0Mo31795A;
                c1827r2.getClass();
                zMo31809O2 = c25613qMo31819i.mo31809O(c1827r2);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2) {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                interfaceC25623t0M1095j = C0558f.m1095j(c1791b1.f5787d, c25613qMo31819i);
                c1827r3 = c1827r2;
                c2046c1 = c1827r3.f5900a;
                if (C19981l.m26521c(c2046c1.f6622a.f6777b.getValue(), c2046c1.f6625d.getValue())) {
                    interfaceC25623t0.setValue(Boolean.FALSE);
                } else if (interfaceC25623t0M1095j.getValue() != 0) {
                    interfaceC25623t0.setValue(Boolean.TRUE);
                }
                zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                interfaceC4280iM5180g = InterfaceC4280i.a.f14547a;
                if (zBooleanValue) {
                    c25613qMo31819i.mo31810P(1353077497);
                    c3584q2 = c3584q;
                    c1827r4 = c1827r3;
                    c25613q3 = c25613qMo31819i;
                    aVarM3419b = C2072P0.m3419b(c2046c1, C2118i1.f6840h, null, c25613q3, 0, 2);
                    zMo31809O3 = c25613q3.mo31809O(aVarM3419b);
                    objMo31795A5 = c25613q3.mo31795A();
                    if (zMo31809O3) {
                        interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                        if (interfaceC1789a1 != null) {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        } else {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        }
                        c25613q3.mo31830t(interfaceC4280iM5180g);
                        objMo31795A5 = interfaceC4280iM5180g;
                    } else {
                        interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                        if (interfaceC1789a1 != null) {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        } else {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        }
                        c25613q3.mo31830t(interfaceC4280iM5180g);
                        objMo31795A5 = interfaceC4280iM5180g;
                    }
                    interfaceC4280iM5180g = (InterfaceC4280i) objMo31795A5;
                    c25613q3.m31917Y(false);
                    c25613q2 = c25613q3;
                } else {
                    c3584q2 = c3584q;
                    C25613q c25613q6 = c25613qMo31819i;
                    c1827r4 = c1827r3;
                    c25613q6.mo31810P(1353343539);
                    c25613q6.m31917Y(false);
                    aVarM3419b = null;
                    c1827r4.f5905f = null;
                    c25613q2 = c25613q6;
                }
                InterfaceC4280i interfaceC4280iMo6436d2 = interfaceC4280i.mo6436d1(interfaceC4280iM5180g.mo6436d1(new C1827r.b(aVarM3419b, interfaceC25623t0M1095j, c1827r4)));
                objMo31795A4 = c25613q2.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = new C1815l(c1827r4);
                    c25613q2.mo31830t(objMo31795A4);
                }
                C1815l c1815l2 = (C1815l) objMo31795A4;
                int iHashCode2 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613q2);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    c25613q2.mo31802H(aVar);
                } else {
                    c25613q2.mo31828r();
                }
                C25528H1.m31692c(c1815l2, InterfaceC21000g.a.f68445f, c25613q2);
                C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613q2);
                C25528H1.m31690a(c25613q2, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613q2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613q2);
                c25613q2.mo31810P(-860173498);
                size2 = c3584q2.size();
                i16 = 0;
                while (i16 < size2) {
                    C3584q c3584q7 = c3584q2;
                    C0004e c0004e2 = (Object) c3584q7.get(i16);
                    c25613q2.mo31800F(-2026002954, interfaceC21233l3.invoke(c0004e2));
                    interfaceC21237p = (InterfaceC21237p) c1184k.m2072d(c0004e2);
                    if (interfaceC21237p == null) {
                        c25613q2.mo31810P(1618454323);
                        z14 = false;
                    } else {
                        z14 = false;
                        c25613q2.mo31810P(-2026001778);
                        interfaceC21237p.invoke(c25613q2, 0);
                    }
                    c25613q2.m31917Y(z14);
                    c25613q2.m31917Y(z14);
                    i16++;
                    c3584q2 = c3584q7;
                }
                c25613q2.m31917Y(false);
                c25613q2.m31917Y(true);
                c25613q = c25613q2;
            } else {
                C25613q c25613q7 = c25613qMo31819i;
                c25613q7.mo31803I();
                interfaceC4274c3 = interfaceC4274c2;
                c25613q = c25613q7;
            }
            interfaceC21233l4 = interfaceC21233l3;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new f(c2046c0, interfaceC4280i, interfaceC21233l, interfaceC4274c3, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i19 |= 3072;
        interfaceC4274c2 = interfaceC4274c;
        i12 = i11 & 8;
        if (i12 != 0) {
            if ((i10 & 24576) == 0) {
                interfaceC21233l3 = interfaceC21233l2;
                if (c25613qMo31819i.mo31797C(interfaceC21233l3)) {
                    i13 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i13 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i19 |= i13;
            }
            if ((196608 & i10) == 0) {
                interfaceC21239r2 = interfaceC21239r;
                if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                    i18 = 131072;
                } else {
                    i18 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i19 |= i18;
            } else {
                interfaceC21239r2 = interfaceC21239r;
            }
            if ((74899 & i19) != 74898) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                c26305a = InterfaceC25604n.a.f87992a;
                if (i20 != 0) {
                    interfaceC4274c3 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c3 = interfaceC4274c2;
                }
                if (i12 != 0) {
                    objMo31795A6 = c25613qMo31819i.mo31795A();
                    if (objMo31795A6 == c26305a) {
                        objMo31795A6 = d.f5803a;
                        c25613qMo31819i.mo31830t(objMo31795A6);
                    }
                    interfaceC21233l3 = (InterfaceC21233l) objMo31795A6;
                }
                enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                i14 = i19 & 14;
                if (i14 == 4) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z11) {
                    objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                    c25613qMo31819i.mo31830t(objMo31795A);
                } else {
                    objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c1827r = (C1827r) objMo31795A;
                if (i14 == 4) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                Object objMo31795A9 = c25613qMo31819i.mo31795A();
                c2096b0 = c2046c0.f6622a;
                obj = objMo31795A9;
                if (z12) {
                    Object[] objArr4 = {c2096b0.f6777b.getValue()};
                    C3584q c3584q8 = new C3584q();
                    c3584q8.addAll(C10075n.m14379m0(objArr4));
                    c25613qMo31819i.mo31830t(c3584q8);
                    obj = c3584q8;
                } else {
                    Object[] objArr5 = {c2096b0.f6777b.getValue()};
                    C3584q c3584q9 = new C3584q();
                    c3584q9.addAll(C10075n.m14379m0(objArr5));
                    c25613qMo31819i.mo31830t(c3584q9);
                    obj = c3584q9;
                }
                c3584q = (C3584q) obj;
                if (i14 == 4) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (z13) {
                    objMo31795A2 = C1195W.m2076b();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = C1195W.m2076b();
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c1184k = (C1184K) objMo31795A2;
                if (!c3584q.contains(c2096b0.f6777b.getValue())) {
                    c3584q.clear();
                    c3584q.add(c2096b0.f6777b.getValue());
                }
                T value3 = c2096b0.f6777b.getValue();
                c25512c0 = c2046c0.f6625d;
                zM26521c = C19981l.m26521c(value3, c25512c0.getValue());
                c25512c1 = c2096b0.f6777b;
                if (zM26521c) {
                    if (c3584q.size() == 1) {
                        c3584q.clear();
                        c3584q.add(c25512c1.getValue());
                    } else {
                        c3584q.clear();
                        c3584q.add(c25512c1.getValue());
                    }
                    if (c1184k.f3561e == 1) {
                        c1184k.m2040g();
                    } else {
                        c1184k.m2040g();
                    }
                    c1827r.f5901b = interfaceC4274c3;
                    c1827r.f5902c = enumC4300n;
                }
                if (!C19981l.m26521c(c25512c1.getValue(), c25512c0.getValue())) {
                    listIterator = c3584q.listIterator();
                    i17 = 0;
                    while (true) {
                        c3588u = (C3588u) listIterator;
                        listIterator2 = listIterator;
                        if (c3588u.hasNext()) {
                            i17 = -1;
                            break;
                        } else if (C19981l.m26521c(interfaceC21233l3.invoke((Object) c3588u.next()), interfaceC21233l3.invoke((Object) c25512c0.getValue()))) {
                            break;
                            break;
                        } else {
                            i17++;
                            listIterator = listIterator2;
                        }
                    }
                    if (i17 == -1) {
                        c3584q.add(c25512c0.getValue());
                    } else {
                        c3584q.set(i17, c25512c0.getValue());
                    }
                }
                if (c1184k.m2070b(c25512c0.getValue())) {
                    c25613qMo31819i.mo31810P(1966410449);
                    c1184k.m2040g();
                    size = c3584q.size();
                    while (i15 < size) {
                        Object obj5 = c3584q.get(i15);
                        C1827r c1827r8 = c1827r;
                        c1184k.m2046m(obj5, C1853i.m3073c(-23915175, true, new e(c2046c0, obj5, interfaceC21233l6, c1827r8, c3584q, interfaceC21239r2), c25613qMo31819i));
                        interfaceC21239r2 = interfaceC21239r;
                        interfaceC21233l6 = interfaceC21233l6;
                        c1827r = c1827r8;
                    }
                    interfaceC21233l5 = interfaceC21233l6;
                    c1827r2 = c1827r;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    c25613qMo31819i.mo31810P(1966410449);
                    c1184k.m2040g();
                    size = c3584q.size();
                    while (i15 < size) {
                        Object obj6 = c3584q.get(i15);
                        C1827r c1827r9 = c1827r;
                        c1184k.m2046m(obj6, C1853i.m3073c(-23915175, true, new e(c2046c0, obj6, interfaceC21233l6, c1827r9, c3584q, interfaceC21239r2), c25613qMo31819i));
                        interfaceC21239r2 = interfaceC21239r;
                        interfaceC21233l6 = interfaceC21233l6;
                        c1827r = c1827r9;
                    }
                    interfaceC21233l5 = interfaceC21233l6;
                    c1827r2 = c1827r;
                    c25613qMo31819i.m31917Y(false);
                }
                zMo31809O = c25613qMo31819i.mo31809O(c2046c0.m3398e()) | c25613qMo31819i.mo31809O(c1827r2);
                c1791b0Mo31795A = c25613qMo31819i.mo31795A();
                if (zMo31809O) {
                    c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                    c25613qMo31819i.mo31830t(c1791b0Mo31795A);
                } else {
                    c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                    c25613qMo31819i.mo31830t(c1791b0Mo31795A);
                }
                C1791b0 c1791b2 = (C1791b0) c1791b0Mo31795A;
                c1827r2.getClass();
                zMo31809O2 = c25613qMo31819i.mo31809O(c1827r2);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O2) {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                interfaceC25623t0M1095j = C0558f.m1095j(c1791b2.f5787d, c25613qMo31819i);
                c1827r3 = c1827r2;
                c2046c1 = c1827r3.f5900a;
                if (C19981l.m26521c(c2046c1.f6622a.f6777b.getValue(), c2046c1.f6625d.getValue())) {
                    interfaceC25623t0.setValue(Boolean.FALSE);
                } else if (interfaceC25623t0M1095j.getValue() != 0) {
                    interfaceC25623t0.setValue(Boolean.TRUE);
                }
                zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
                interfaceC4280iM5180g = InterfaceC4280i.a.f14547a;
                if (zBooleanValue) {
                    c25613qMo31819i.mo31810P(1353077497);
                    c3584q2 = c3584q;
                    c1827r4 = c1827r3;
                    c25613q3 = c25613qMo31819i;
                    aVarM3419b = C2072P0.m3419b(c2046c1, C2118i1.f6840h, null, c25613q3, 0, 2);
                    zMo31809O3 = c25613q3.mo31809O(aVarM3419b);
                    objMo31795A5 = c25613q3.mo31795A();
                    if (zMo31809O3) {
                        interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                        if (interfaceC1789a1 != null) {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        } else {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        }
                        c25613q3.mo31830t(interfaceC4280iM5180g);
                        objMo31795A5 = interfaceC4280iM5180g;
                    } else {
                        interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                        if (interfaceC1789a1 != null) {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        } else {
                            interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                        }
                        c25613q3.mo31830t(interfaceC4280iM5180g);
                        objMo31795A5 = interfaceC4280iM5180g;
                    }
                    interfaceC4280iM5180g = (InterfaceC4280i) objMo31795A5;
                    c25613q3.m31917Y(false);
                    c25613q2 = c25613q3;
                } else {
                    c3584q2 = c3584q;
                    C25613q c25613q8 = c25613qMo31819i;
                    c1827r4 = c1827r3;
                    c25613q8.mo31810P(1353343539);
                    c25613q8.m31917Y(false);
                    aVarM3419b = null;
                    c1827r4.f5905f = null;
                    c25613q2 = c25613q8;
                }
                InterfaceC4280i interfaceC4280iMo6436d3 = interfaceC4280i.mo6436d1(interfaceC4280iM5180g.mo6436d1(new C1827r.b(aVarM3419b, interfaceC25623t0M1095j, c1827r4)));
                objMo31795A4 = c25613q2.mo31795A();
                if (objMo31795A4 == c26305a) {
                    objMo31795A4 = new C1815l(c1827r4);
                    c25613q2.mo31830t(objMo31795A4);
                }
                C1815l c1815l3 = (C1815l) objMo31795A4;
                int iHashCode3 = Long.hashCode(c25613q2.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q2.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613q2);
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q2.mo31801G();
                if (c25613q2.f88052S) {
                    c25613q2.mo31802H(aVar);
                } else {
                    c25613q2.mo31828r();
                }
                C25528H1.m31692c(c1815l3, InterfaceC21000g.a.f68445f, c25613q2);
                C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613q2);
                C25528H1.m31690a(c25613q2, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                C25528H1.m31691b(c25613q2, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613q2);
                c25613q2.mo31810P(-860173498);
                size2 = c3584q2.size();
                i16 = 0;
                while (i16 < size2) {
                    C3584q c3584q10 = c3584q2;
                    C0004e c0004e3 = (Object) c3584q10.get(i16);
                    c25613q2.mo31800F(-2026002954, interfaceC21233l3.invoke(c0004e3));
                    interfaceC21237p = (InterfaceC21237p) c1184k.m2072d(c0004e3);
                    if (interfaceC21237p == null) {
                        c25613q2.mo31810P(1618454323);
                        z14 = false;
                    } else {
                        z14 = false;
                        c25613q2.mo31810P(-2026001778);
                        interfaceC21237p.invoke(c25613q2, 0);
                    }
                    c25613q2.m31917Y(z14);
                    c25613q2.m31917Y(z14);
                    i16++;
                    c3584q2 = c3584q10;
                }
                c25613q2.m31917Y(false);
                c25613q2.m31917Y(true);
                c25613q = c25613q2;
            } else {
                C25613q c25613q9 = c25613qMo31819i;
                c25613q9.mo31803I();
                interfaceC4274c3 = interfaceC4274c2;
                c25613q = c25613q9;
            }
            interfaceC21233l4 = interfaceC21233l3;
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new f(c2046c0, interfaceC4280i, interfaceC21233l, interfaceC4274c3, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i19 |= 24576;
        interfaceC21233l3 = interfaceC21233l2;
        if ((196608 & i10) == 0) {
            interfaceC21239r2 = interfaceC21239r;
            if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                i18 = 131072;
            } else {
                i18 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
            }
            i19 |= i18;
        } else {
            interfaceC21239r2 = interfaceC21239r;
        }
        if ((74899 & i19) != 74898) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
            c26305a = InterfaceC25604n.a.f87992a;
            if (i20 != 0) {
                interfaceC4274c3 = InterfaceC4274c.a.f14520a;
            } else {
                interfaceC4274c3 = interfaceC4274c2;
            }
            if (i12 != 0) {
                objMo31795A6 = c25613qMo31819i.mo31795A();
                if (objMo31795A6 == c26305a) {
                    objMo31795A6 = d.f5803a;
                    c25613qMo31819i.mo31830t(objMo31795A6);
                }
                interfaceC21233l3 = (InterfaceC21233l) objMo31795A6;
            }
            enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
            i14 = i19 & 14;
            if (i14 == 4) {
                z11 = true;
            } else {
                z11 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z11) {
                objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C1827r(c2046c0, interfaceC4274c3, enumC4300n);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c1827r = (C1827r) objMo31795A;
            if (i14 == 4) {
                z12 = true;
            } else {
                z12 = false;
            }
            Object objMo31795A10 = c25613qMo31819i.mo31795A();
            c2096b0 = c2046c0.f6622a;
            obj = objMo31795A10;
            if (z12) {
                Object[] objArr6 = {c2096b0.f6777b.getValue()};
                C3584q c3584q11 = new C3584q();
                c3584q11.addAll(C10075n.m14379m0(objArr6));
                c25613qMo31819i.mo31830t(c3584q11);
                obj = c3584q11;
            } else {
                Object[] objArr7 = {c2096b0.f6777b.getValue()};
                C3584q c3584q12 = new C3584q();
                c3584q12.addAll(C10075n.m14379m0(objArr7));
                c25613qMo31819i.mo31830t(c3584q12);
                obj = c3584q12;
            }
            c3584q = (C3584q) obj;
            if (i14 == 4) {
                z13 = true;
            } else {
                z13 = false;
            }
            objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z13) {
                objMo31795A2 = C1195W.m2076b();
                c25613qMo31819i.mo31830t(objMo31795A2);
            } else {
                objMo31795A2 = C1195W.m2076b();
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c1184k = (C1184K) objMo31795A2;
            if (!c3584q.contains(c2096b0.f6777b.getValue())) {
                c3584q.clear();
                c3584q.add(c2096b0.f6777b.getValue());
            }
            T value4 = c2096b0.f6777b.getValue();
            c25512c0 = c2046c0.f6625d;
            zM26521c = C19981l.m26521c(value4, c25512c0.getValue());
            c25512c1 = c2096b0.f6777b;
            if (zM26521c) {
                if (c3584q.size() == 1) {
                    c3584q.clear();
                    c3584q.add(c25512c1.getValue());
                } else {
                    c3584q.clear();
                    c3584q.add(c25512c1.getValue());
                }
                if (c1184k.f3561e == 1) {
                    c1184k.m2040g();
                } else {
                    c1184k.m2040g();
                }
                c1827r.f5901b = interfaceC4274c3;
                c1827r.f5902c = enumC4300n;
            }
            if (!C19981l.m26521c(c25512c1.getValue(), c25512c0.getValue())) {
                listIterator = c3584q.listIterator();
                i17 = 0;
                while (true) {
                    c3588u = (C3588u) listIterator;
                    listIterator2 = listIterator;
                    if (c3588u.hasNext()) {
                        i17 = -1;
                        break;
                    } else if (C19981l.m26521c(interfaceC21233l3.invoke((Object) c3588u.next()), interfaceC21233l3.invoke((Object) c25512c0.getValue()))) {
                        break;
                        break;
                    } else {
                        i17++;
                        listIterator = listIterator2;
                    }
                }
                if (i17 == -1) {
                    c3584q.add(c25512c0.getValue());
                } else {
                    c3584q.set(i17, c25512c0.getValue());
                }
            }
            if (c1184k.m2070b(c25512c0.getValue())) {
                c25613qMo31819i.mo31810P(1966410449);
                c1184k.m2040g();
                size = c3584q.size();
                while (i15 < size) {
                    Object obj7 = c3584q.get(i15);
                    C1827r c1827r10 = c1827r;
                    c1184k.m2046m(obj7, C1853i.m3073c(-23915175, true, new e(c2046c0, obj7, interfaceC21233l6, c1827r10, c3584q, interfaceC21239r2), c25613qMo31819i));
                    interfaceC21239r2 = interfaceC21239r;
                    interfaceC21233l6 = interfaceC21233l6;
                    c1827r = c1827r10;
                }
                interfaceC21233l5 = interfaceC21233l6;
                c1827r2 = c1827r;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1966410449);
                c1184k.m2040g();
                size = c3584q.size();
                while (i15 < size) {
                    Object obj8 = c3584q.get(i15);
                    C1827r c1827r11 = c1827r;
                    c1184k.m2046m(obj8, C1853i.m3073c(-23915175, true, new e(c2046c0, obj8, interfaceC21233l6, c1827r11, c3584q, interfaceC21239r2), c25613qMo31819i));
                    interfaceC21239r2 = interfaceC21239r;
                    interfaceC21233l6 = interfaceC21233l6;
                    c1827r = c1827r11;
                }
                interfaceC21233l5 = interfaceC21233l6;
                c1827r2 = c1827r;
                c25613qMo31819i.m31917Y(false);
            }
            zMo31809O = c25613qMo31819i.mo31809O(c2046c0.m3398e()) | c25613qMo31819i.mo31809O(c1827r2);
            c1791b0Mo31795A = c25613qMo31819i.mo31795A();
            if (zMo31809O) {
                c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                c25613qMo31819i.mo31830t(c1791b0Mo31795A);
            } else {
                c1791b0Mo31795A = interfaceC21233l5.invoke(c1827r2);
                c25613qMo31819i.mo31830t(c1791b0Mo31795A);
            }
            C1791b0 c1791b3 = (C1791b0) c1791b0Mo31795A;
            c1827r2.getClass();
            zMo31809O2 = c25613qMo31819i.mo31809O(c1827r2);
            objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31809O2) {
                objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A3);
            } else {
                objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
            interfaceC25623t0M1095j = C0558f.m1095j(c1791b3.f5787d, c25613qMo31819i);
            c1827r3 = c1827r2;
            c2046c1 = c1827r3.f5900a;
            if (C19981l.m26521c(c2046c1.f6622a.f6777b.getValue(), c2046c1.f6625d.getValue())) {
                interfaceC25623t0.setValue(Boolean.FALSE);
            } else if (interfaceC25623t0M1095j.getValue() != 0) {
                interfaceC25623t0.setValue(Boolean.TRUE);
            }
            zBooleanValue = ((Boolean) interfaceC25623t0.getValue()).booleanValue();
            interfaceC4280iM5180g = InterfaceC4280i.a.f14547a;
            if (zBooleanValue) {
                c25613qMo31819i.mo31810P(1353077497);
                c3584q2 = c3584q;
                c1827r4 = c1827r3;
                c25613q3 = c25613qMo31819i;
                aVarM3419b = C2072P0.m3419b(c2046c1, C2118i1.f6840h, null, c25613q3, 0, 2);
                zMo31809O3 = c25613q3.mo31809O(aVarM3419b);
                objMo31795A5 = c25613q3.mo31795A();
                if (zMo31809O3) {
                    interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                    if (interfaceC1789a1 != null) {
                        interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                    } else {
                        interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                    }
                    c25613q3.mo31830t(interfaceC4280iM5180g);
                    objMo31795A5 = interfaceC4280iM5180g;
                } else {
                    interfaceC1789a1 = (InterfaceC1789a1) interfaceC25623t0M1095j.getValue();
                    if (interfaceC1789a1 != null) {
                        interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                    } else {
                        interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280iM5180g);
                    }
                    c25613q3.mo31830t(interfaceC4280iM5180g);
                    objMo31795A5 = interfaceC4280iM5180g;
                }
                interfaceC4280iM5180g = (InterfaceC4280i) objMo31795A5;
                c25613q3.m31917Y(false);
                c25613q2 = c25613q3;
            } else {
                c3584q2 = c3584q;
                C25613q c25613q10 = c25613qMo31819i;
                c1827r4 = c1827r3;
                c25613q10.mo31810P(1353343539);
                c25613q10.m31917Y(false);
                aVarM3419b = null;
                c1827r4.f5905f = null;
                c25613q2 = c25613q10;
            }
            InterfaceC4280i interfaceC4280iMo6436d4 = interfaceC4280i.mo6436d1(interfaceC4280iM5180g.mo6436d1(new C1827r.b(aVarM3419b, interfaceC25623t0M1095j, c1827r4)));
            objMo31795A4 = c25613q2.mo31795A();
            if (objMo31795A4 == c26305a) {
                objMo31795A4 = new C1815l(c1827r4);
                c25613q2.mo31830t(objMo31795A4);
            }
            C1815l c1815l4 = (C1815l) objMo31795A4;
            int iHashCode4 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d4, c25613q2);
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar);
            } else {
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(c1815l4, InterfaceC21000g.a.f68445f, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613q2);
            C25528H1.m31690a(c25613q2, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613q2, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613q2);
            c25613q2.mo31810P(-860173498);
            size2 = c3584q2.size();
            i16 = 0;
            while (i16 < size2) {
                C3584q c3584q13 = c3584q2;
                C0004e c0004e4 = (Object) c3584q13.get(i16);
                c25613q2.mo31800F(-2026002954, interfaceC21233l3.invoke(c0004e4));
                interfaceC21237p = (InterfaceC21237p) c1184k.m2072d(c0004e4);
                if (interfaceC21237p == null) {
                    c25613q2.mo31810P(1618454323);
                    z14 = false;
                } else {
                    z14 = false;
                    c25613q2.mo31810P(-2026001778);
                    interfaceC21237p.invoke(c25613q2, 0);
                }
                c25613q2.m31917Y(z14);
                c25613q2.m31917Y(z14);
                i16++;
                c3584q2 = c3584q13;
            }
            c25613q2.m31917Y(false);
            c25613q2.m31917Y(true);
            c25613q = c25613q2;
        } else {
            C25613q c25613q11 = c25613qMo31819i;
            c25613q11.mo31803I();
            interfaceC4274c3 = interfaceC4274c2;
            c25613q = c25613q11;
        }
        interfaceC21233l4 = interfaceC21233l3;
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new f(c2046c0, interfaceC4280i, interfaceC21233l, interfaceC4274c3, interfaceC21233l4, interfaceC21239r, i10, i11);
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:28:0x004a  */
    /* JADX WARN: Code duplicated, block: B:30:0x004e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0056  */
    /* JADX WARN: Code duplicated, block: B:33:0x0059  */
    /* JADX WARN: Code duplicated, block: B:37:0x0060  */
    /* JADX WARN: Code duplicated, block: B:39:0x0065  */
    /* JADX WARN: Code duplicated, block: B:41:0x0069  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:48:0x007b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0080  */
    /* JADX WARN: Code duplicated, block: B:52:0x0084  */
    /* JADX WARN: Code duplicated, block: B:54:0x008c  */
    /* JADX WARN: Code duplicated, block: B:55:0x008f  */
    /* JADX WARN: Code duplicated, block: B:59:0x009c  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:81:0x00da  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:85:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:88:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:90:0x0119  */
    /* JADX WARN: Code duplicated, block: B:93:0x0129  */
    /* JADX WARN: Code duplicated, block: B:95:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final <S> void m3028b(S s10, InterfaceC4280i interfaceC4280i, InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l, InterfaceC4274c interfaceC4274c, String str, InterfaceC21233l<? super S, ? extends Object> interfaceC21233l2, InterfaceC21239r<? super InterfaceC1817m, ? super S, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        int i12;
        InterfaceC4280i interfaceC4280i2;
        int i13;
        InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l3;
        int i14;
        int i15;
        InterfaceC4274c interfaceC4274c2;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z10;
        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l4;
        InterfaceC4280i interfaceC4280i3;
        InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l5;
        InterfaceC4274c interfaceC4274c3;
        String str2;
        C25550S0 c25550s0M31919a0;
        InterfaceC4280i interfaceC4280i4;
        InterfaceC25604n.a.C26305a c26305a;
        InterfaceC21233l<? super InterfaceC1825q<S>, C1791b0> interfaceC21233l6;
        InterfaceC4274c interfaceC4274c4;
        String str3;
        Object objMo31795A;
        Object objMo31795A2;
        int i20;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1501828832);
        if ((i10 & 6) == 0) {
            i12 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(s10) : c25613qMo31819i.mo31797C(s10) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i21 = i11 & 2;
        if (i21 == 0) {
            if ((i10 & 48) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i12 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC21233l3 = interfaceC21233l;
                    if (c25613qMo31819i.mo31797C(interfaceC21233l3)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                i15 = i11 & 8;
                if (i15 != 0) {
                    if ((i10 & 3072) == 0) {
                        interfaceC4274c2 = interfaceC4274c;
                        if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                            i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                        } else {
                            i16 = 1024;
                        }
                        i12 |= i16;
                    }
                    i17 = i11 & 16;
                    if (i17 != 0) {
                        if ((i10 & 24576) == 0) {
                            if (c25613qMo31819i.mo31809O(str)) {
                                i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                            } else {
                                i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                            }
                            i12 |= i18;
                        }
                        i19 = i12 | 196608;
                        if ((1572864 & i10) == 0) {
                            if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                                i20 = 1048576;
                            } else {
                                i20 = 524288;
                            }
                            i19 |= i20;
                        }
                        if ((599187 & i19) != 599186) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                            if (i21 != 0) {
                                interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                            } else {
                                interfaceC4280i4 = interfaceC4280i2;
                            }
                            c26305a = InterfaceC25604n.a.f87992a;
                            if (i13 != 0) {
                                objMo31795A2 = c25613qMo31819i.mo31795A();
                                if (objMo31795A2 == c26305a) {
                                    objMo31795A2 = a.f5792a;
                                    c25613qMo31819i.mo31830t(objMo31795A2);
                                }
                                interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                            } else {
                                interfaceC21233l6 = interfaceC21233l3;
                            }
                            if (i15 != 0) {
                                interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                            } else {
                                interfaceC4274c4 = interfaceC4274c2;
                            }
                            if (i17 != 0) {
                                str3 = "AnimatedContent";
                            } else {
                                str3 = str;
                            }
                            objMo31795A = c25613qMo31819i.mo31795A();
                            if (objMo31795A == c26305a) {
                                objMo31795A = b.f5793a;
                                c25613qMo31819i.mo31830t(objMo31795A);
                            }
                            InterfaceC21233l<? super S, ? extends Object> interfaceC21233l7 = (InterfaceC21233l) objMo31795A;
                            C2046C0 c2046c0M3422e = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                            int i22 = i19 & 8176;
                            int i23 = i19 >> 3;
                            m3027a(c2046c0M3422e, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l7, interfaceC21239r, c25613qMo31819i, i22 | (57344 & i23) | (i23 & 458752), 0);
                            str2 = str3;
                            interfaceC4280i3 = interfaceC4280i4;
                            interfaceC21233l5 = interfaceC21233l6;
                            interfaceC4274c3 = interfaceC4274c4;
                            interfaceC21233l4 = interfaceC21233l7;
                        } else {
                            c25613qMo31819i.mo31803I();
                            interfaceC21233l4 = interfaceC21233l2;
                            interfaceC4280i3 = interfaceC4280i2;
                            interfaceC21233l5 = interfaceC21233l3;
                            interfaceC4274c3 = interfaceC4274c2;
                            str2 = str;
                        }
                        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                        }
                    }
                    i12 |= 24576;
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (i13 != 0) {
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = a.f5792a;
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                        } else {
                            interfaceC21233l6 = interfaceC21233l3;
                        }
                        if (i15 != 0) {
                            interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                        } else {
                            interfaceC4274c4 = interfaceC4274c2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == c26305a) {
                            objMo31795A = b.f5793a;
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l8 = (InterfaceC21233l) objMo31795A;
                        C2046C0 c2046c0M3422e2 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i24 = i19 & 8176;
                        int i25 = i19 >> 3;
                        m3027a(c2046c0M3422e2, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l8, interfaceC21239r, c25613qMo31819i, i24 | (57344 & i25) | (i25 & 458752), 0);
                        str2 = str3;
                        interfaceC4280i3 = interfaceC4280i4;
                        interfaceC21233l5 = interfaceC21233l6;
                        interfaceC4274c3 = interfaceC4274c4;
                        interfaceC21233l4 = interfaceC21233l8;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC21233l4 = interfaceC21233l2;
                        interfaceC4280i3 = interfaceC4280i2;
                        interfaceC21233l5 = interfaceC21233l3;
                        interfaceC4274c3 = interfaceC4274c2;
                        str2 = str;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                    }
                }
                i12 |= 3072;
                interfaceC4274c2 = interfaceC4274c;
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c25613qMo31819i.mo31809O(str)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (i13 != 0) {
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = a.f5792a;
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                        } else {
                            interfaceC21233l6 = interfaceC21233l3;
                        }
                        if (i15 != 0) {
                            interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                        } else {
                            interfaceC4274c4 = interfaceC4274c2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == c26305a) {
                            objMo31795A = b.f5793a;
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l9 = (InterfaceC21233l) objMo31795A;
                        C2046C0 c2046c0M3422e3 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i26 = i19 & 8176;
                        int i27 = i19 >> 3;
                        m3027a(c2046c0M3422e3, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l9, interfaceC21239r, c25613qMo31819i, i26 | (57344 & i27) | (i27 & 458752), 0);
                        str2 = str3;
                        interfaceC4280i3 = interfaceC4280i4;
                        interfaceC21233l5 = interfaceC21233l6;
                        interfaceC4274c3 = interfaceC4274c4;
                        interfaceC21233l4 = interfaceC21233l9;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC21233l4 = interfaceC21233l2;
                        interfaceC4280i3 = interfaceC4280i2;
                        interfaceC21233l5 = interfaceC21233l3;
                        interfaceC4274c3 = interfaceC4274c2;
                        str2 = str;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l10 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e4 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i28 = i19 & 8176;
                    int i29 = i19 >> 3;
                    m3027a(c2046c0M3422e4, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l10, interfaceC21239r, c25613qMo31819i, i28 | (57344 & i29) | (i29 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l10;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC21233l3 = interfaceC21233l;
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC4274c2 = interfaceC4274c;
                    if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c25613qMo31819i.mo31809O(str)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (i13 != 0) {
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = a.f5792a;
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                        } else {
                            interfaceC21233l6 = interfaceC21233l3;
                        }
                        if (i15 != 0) {
                            interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                        } else {
                            interfaceC4274c4 = interfaceC4274c2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == c26305a) {
                            objMo31795A = b.f5793a;
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l11 = (InterfaceC21233l) objMo31795A;
                        C2046C0 c2046c0M3422e5 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i210 = i19 & 8176;
                        int i211 = i19 >> 3;
                        m3027a(c2046c0M3422e5, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l11, interfaceC21239r, c25613qMo31819i, i210 | (57344 & i211) | (i211 & 458752), 0);
                        str2 = str3;
                        interfaceC4280i3 = interfaceC4280i4;
                        interfaceC21233l5 = interfaceC21233l6;
                        interfaceC4274c3 = interfaceC4274c4;
                        interfaceC21233l4 = interfaceC21233l11;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC21233l4 = interfaceC21233l2;
                        interfaceC4280i3 = interfaceC4280i2;
                        interfaceC21233l5 = interfaceC21233l3;
                        interfaceC4274c3 = interfaceC4274c2;
                        str2 = str;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l12 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e6 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i212 = i19 & 8176;
                    int i213 = i19 >> 3;
                    m3027a(c2046c0M3422e6, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l12, interfaceC21239r, c25613qMo31819i, i212 | (57344 & i213) | (i213 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l12;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= 3072;
            interfaceC4274c2 = interfaceC4274c;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c25613qMo31819i.mo31809O(str)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l13 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e7 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i214 = i19 & 8176;
                    int i215 = i19 >> 3;
                    m3027a(c2046c0M3422e7, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l13, interfaceC21239r, c25613qMo31819i, i214 | (57344 & i215) | (i215 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l13;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                if (i21 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                c26305a = InterfaceC25604n.a.f87992a;
                if (i13 != 0) {
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = a.f5792a;
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                } else {
                    interfaceC21233l6 = interfaceC21233l3;
                }
                if (i15 != 0) {
                    interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c4 = interfaceC4274c2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f5793a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l<? super S, ? extends Object> interfaceC21233l14 = (InterfaceC21233l) objMo31795A;
                C2046C0 c2046c0M3422e8 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i216 = i19 & 8176;
                int i217 = i19 >> 3;
                m3027a(c2046c0M3422e8, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l14, interfaceC21239r, c25613qMo31819i, i216 | (57344 & i217) | (i217 & 458752), 0);
                str2 = str3;
                interfaceC4280i3 = interfaceC4280i4;
                interfaceC21233l5 = interfaceC21233l6;
                interfaceC4274c3 = interfaceC4274c4;
                interfaceC21233l4 = interfaceC21233l14;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l4 = interfaceC21233l2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC21233l5 = interfaceC21233l3;
                interfaceC4274c3 = interfaceC4274c2;
                str2 = str;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i12 |= 48;
        interfaceC4280i2 = interfaceC4280i;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC21233l3 = interfaceC21233l;
                if (c25613qMo31819i.mo31797C(interfaceC21233l3)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            i15 = i11 & 8;
            if (i15 != 0) {
                if ((i10 & 3072) == 0) {
                    interfaceC4274c2 = interfaceC4274c;
                    if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                        i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                    } else {
                        i16 = 1024;
                    }
                    i12 |= i16;
                }
                i17 = i11 & 16;
                if (i17 != 0) {
                    if ((i10 & 24576) == 0) {
                        if (c25613qMo31819i.mo31809O(str)) {
                            i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                        } else {
                            i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                        }
                        i12 |= i18;
                    }
                    i19 = i12 | 196608;
                    if ((1572864 & i10) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                            i20 = 1048576;
                        } else {
                            i20 = 524288;
                        }
                        i19 |= i20;
                    }
                    if ((599187 & i19) != 599186) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                        if (i21 != 0) {
                            interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                        } else {
                            interfaceC4280i4 = interfaceC4280i2;
                        }
                        c26305a = InterfaceC25604n.a.f87992a;
                        if (i13 != 0) {
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (objMo31795A2 == c26305a) {
                                objMo31795A2 = a.f5792a;
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                        } else {
                            interfaceC21233l6 = interfaceC21233l3;
                        }
                        if (i15 != 0) {
                            interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                        } else {
                            interfaceC4274c4 = interfaceC4274c2;
                        }
                        if (i17 != 0) {
                            str3 = "AnimatedContent";
                        } else {
                            str3 = str;
                        }
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == c26305a) {
                            objMo31795A = b.f5793a;
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        InterfaceC21233l<? super S, ? extends Object> interfaceC21233l15 = (InterfaceC21233l) objMo31795A;
                        C2046C0 c2046c0M3422e9 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                        int i218 = i19 & 8176;
                        int i219 = i19 >> 3;
                        m3027a(c2046c0M3422e9, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l15, interfaceC21239r, c25613qMo31819i, i218 | (57344 & i219) | (i219 & 458752), 0);
                        str2 = str3;
                        interfaceC4280i3 = interfaceC4280i4;
                        interfaceC21233l5 = interfaceC21233l6;
                        interfaceC4274c3 = interfaceC4274c4;
                        interfaceC21233l4 = interfaceC21233l15;
                    } else {
                        c25613qMo31819i.mo31803I();
                        interfaceC21233l4 = interfaceC21233l2;
                        interfaceC4280i3 = interfaceC4280i2;
                        interfaceC21233l5 = interfaceC21233l3;
                        interfaceC4274c3 = interfaceC4274c2;
                        str2 = str;
                    }
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                    }
                }
                i12 |= 24576;
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l16 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e10 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2110 = i19 & 8176;
                    int i2111 = i19 >> 3;
                    m3027a(c2046c0M3422e10, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l16, interfaceC21239r, c25613qMo31819i, i2110 | (57344 & i2111) | (i2111 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l16;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= 3072;
            interfaceC4274c2 = interfaceC4274c;
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c25613qMo31819i.mo31809O(str)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l17 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e11 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2112 = i19 & 8176;
                    int i2113 = i19 >> 3;
                    m3027a(c2046c0M3422e11, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l17, interfaceC21239r, c25613qMo31819i, i2112 | (57344 & i2113) | (i2113 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l17;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                if (i21 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                c26305a = InterfaceC25604n.a.f87992a;
                if (i13 != 0) {
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = a.f5792a;
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                } else {
                    interfaceC21233l6 = interfaceC21233l3;
                }
                if (i15 != 0) {
                    interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c4 = interfaceC4274c2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f5793a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l<? super S, ? extends Object> interfaceC21233l18 = (InterfaceC21233l) objMo31795A;
                C2046C0 c2046c0M3422e12 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i2114 = i19 & 8176;
                int i2115 = i19 >> 3;
                m3027a(c2046c0M3422e12, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l18, interfaceC21239r, c25613qMo31819i, i2114 | (57344 & i2115) | (i2115 & 458752), 0);
                str2 = str3;
                interfaceC4280i3 = interfaceC4280i4;
                interfaceC21233l5 = interfaceC21233l6;
                interfaceC4274c3 = interfaceC4274c4;
                interfaceC21233l4 = interfaceC21233l18;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l4 = interfaceC21233l2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC21233l5 = interfaceC21233l3;
                interfaceC4274c3 = interfaceC4274c2;
                str2 = str;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC21233l3 = interfaceC21233l;
        i15 = i11 & 8;
        if (i15 != 0) {
            if ((i10 & 3072) == 0) {
                interfaceC4274c2 = interfaceC4274c;
                if (c25613qMo31819i.mo31809O(interfaceC4274c2)) {
                    i16 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i16 = 1024;
                }
                i12 |= i16;
            }
            i17 = i11 & 16;
            if (i17 != 0) {
                if ((i10 & 24576) == 0) {
                    if (c25613qMo31819i.mo31809O(str)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i12 |= i18;
                }
                i19 = i12 | 196608;
                if ((1572864 & i10) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                        i20 = 1048576;
                    } else {
                        i20 = 524288;
                    }
                    i19 |= i20;
                }
                if ((599187 & i19) != 599186) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                    if (i21 != 0) {
                        interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                    } else {
                        interfaceC4280i4 = interfaceC4280i2;
                    }
                    c26305a = InterfaceC25604n.a.f87992a;
                    if (i13 != 0) {
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (objMo31795A2 == c26305a) {
                            objMo31795A2 = a.f5792a;
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                    } else {
                        interfaceC21233l6 = interfaceC21233l3;
                    }
                    if (i15 != 0) {
                        interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                    } else {
                        interfaceC4274c4 = interfaceC4274c2;
                    }
                    if (i17 != 0) {
                        str3 = "AnimatedContent";
                    } else {
                        str3 = str;
                    }
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == c26305a) {
                        objMo31795A = b.f5793a;
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    InterfaceC21233l<? super S, ? extends Object> interfaceC21233l19 = (InterfaceC21233l) objMo31795A;
                    C2046C0 c2046c0M3422e13 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                    int i2116 = i19 & 8176;
                    int i2117 = i19 >> 3;
                    m3027a(c2046c0M3422e13, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l19, interfaceC21239r, c25613qMo31819i, i2116 | (57344 & i2117) | (i2117 & 458752), 0);
                    str2 = str3;
                    interfaceC4280i3 = interfaceC4280i4;
                    interfaceC21233l5 = interfaceC21233l6;
                    interfaceC4274c3 = interfaceC4274c4;
                    interfaceC21233l4 = interfaceC21233l19;
                } else {
                    c25613qMo31819i.mo31803I();
                    interfaceC21233l4 = interfaceC21233l2;
                    interfaceC4280i3 = interfaceC4280i2;
                    interfaceC21233l5 = interfaceC21233l3;
                    interfaceC4274c3 = interfaceC4274c2;
                    str2 = str;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
                }
            }
            i12 |= 24576;
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                if (i21 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                c26305a = InterfaceC25604n.a.f87992a;
                if (i13 != 0) {
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = a.f5792a;
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                } else {
                    interfaceC21233l6 = interfaceC21233l3;
                }
                if (i15 != 0) {
                    interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c4 = interfaceC4274c2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f5793a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l<? super S, ? extends Object> interfaceC21233l110 = (InterfaceC21233l) objMo31795A;
                C2046C0 c2046c0M3422e14 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i2118 = i19 & 8176;
                int i2119 = i19 >> 3;
                m3027a(c2046c0M3422e14, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l110, interfaceC21239r, c25613qMo31819i, i2118 | (57344 & i2119) | (i2119 & 458752), 0);
                str2 = str3;
                interfaceC4280i3 = interfaceC4280i4;
                interfaceC21233l5 = interfaceC21233l6;
                interfaceC4274c3 = interfaceC4274c4;
                interfaceC21233l4 = interfaceC21233l110;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l4 = interfaceC21233l2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC21233l5 = interfaceC21233l3;
                interfaceC4274c3 = interfaceC4274c2;
                str2 = str;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i12 |= 3072;
        interfaceC4274c2 = interfaceC4274c;
        i17 = i11 & 16;
        if (i17 != 0) {
            if ((i10 & 24576) == 0) {
                if (c25613qMo31819i.mo31809O(str)) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i18;
            }
            i19 = i12 | 196608;
            if ((1572864 & i10) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                    i20 = 1048576;
                } else {
                    i20 = 524288;
                }
                i19 |= i20;
            }
            if ((599187 & i19) != 599186) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
                if (i21 != 0) {
                    interfaceC4280i4 = InterfaceC4280i.a.f14547a;
                } else {
                    interfaceC4280i4 = interfaceC4280i2;
                }
                c26305a = InterfaceC25604n.a.f87992a;
                if (i13 != 0) {
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (objMo31795A2 == c26305a) {
                        objMo31795A2 = a.f5792a;
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
                } else {
                    interfaceC21233l6 = interfaceC21233l3;
                }
                if (i15 != 0) {
                    interfaceC4274c4 = InterfaceC4274c.a.f14520a;
                } else {
                    interfaceC4274c4 = interfaceC4274c2;
                }
                if (i17 != 0) {
                    str3 = "AnimatedContent";
                } else {
                    str3 = str;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = b.f5793a;
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC21233l<? super S, ? extends Object> interfaceC21233l111 = (InterfaceC21233l) objMo31795A;
                C2046C0 c2046c0M3422e15 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
                int i21110 = i19 & 8176;
                int i21111 = i19 >> 3;
                m3027a(c2046c0M3422e15, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l111, interfaceC21239r, c25613qMo31819i, i21110 | (57344 & i21111) | (i21111 & 458752), 0);
                str2 = str3;
                interfaceC4280i3 = interfaceC4280i4;
                interfaceC21233l5 = interfaceC21233l6;
                interfaceC4274c3 = interfaceC4274c4;
                interfaceC21233l4 = interfaceC21233l111;
            } else {
                c25613qMo31819i.mo31803I();
                interfaceC21233l4 = interfaceC21233l2;
                interfaceC4280i3 = interfaceC4280i2;
                interfaceC21233l5 = interfaceC21233l3;
                interfaceC4274c3 = interfaceC4274c2;
                str2 = str;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
            }
        }
        i12 |= 24576;
        i19 = i12 | 196608;
        if ((1572864 & i10) == 0) {
            if (c25613qMo31819i.mo31797C(interfaceC21239r)) {
                i20 = 1048576;
            } else {
                i20 = 524288;
            }
            i19 |= i20;
        }
        if ((599187 & i19) != 599186) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (c25613qMo31819i.mo31829s(i19 & 1, z10)) {
            if (i21 != 0) {
                interfaceC4280i4 = InterfaceC4280i.a.f14547a;
            } else {
                interfaceC4280i4 = interfaceC4280i2;
            }
            c26305a = InterfaceC25604n.a.f87992a;
            if (i13 != 0) {
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = a.f5792a;
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                interfaceC21233l6 = (InterfaceC21233l) objMo31795A2;
            } else {
                interfaceC21233l6 = interfaceC21233l3;
            }
            if (i15 != 0) {
                interfaceC4274c4 = InterfaceC4274c.a.f14520a;
            } else {
                interfaceC4274c4 = interfaceC4274c2;
            }
            if (i17 != 0) {
                str3 = "AnimatedContent";
            } else {
                str3 = str;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (objMo31795A == c26305a) {
                objMo31795A = b.f5793a;
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            InterfaceC21233l<? super S, ? extends Object> interfaceC21233l112 = (InterfaceC21233l) objMo31795A;
            C2046C0 c2046c0M3422e16 = C2072P0.m3422e(s10, str3, c25613qMo31819i, (i19 & 14) | ((i19 >> 9) & 112), 0);
            int i21112 = i19 & 8176;
            int i21113 = i19 >> 3;
            m3027a(c2046c0M3422e16, interfaceC4280i4, interfaceC21233l6, interfaceC4274c4, interfaceC21233l112, interfaceC21239r, c25613qMo31819i, i21112 | (57344 & i21113) | (i21113 & 458752), 0);
            str2 = str3;
            interfaceC4280i3 = interfaceC4280i4;
            interfaceC21233l5 = interfaceC21233l6;
            interfaceC4274c3 = interfaceC4274c4;
            interfaceC21233l4 = interfaceC21233l112;
        } else {
            c25613qMo31819i.mo31803I();
            interfaceC21233l4 = interfaceC21233l2;
            interfaceC4280i3 = interfaceC4280i2;
            interfaceC21233l5 = interfaceC21233l3;
            interfaceC4274c3 = interfaceC4274c2;
            str2 = str;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new c(s10, interfaceC4280i3, interfaceC21233l5, interfaceC4274c3, str2, interfaceC21233l4, interfaceC21239r, i10, i11);
        }
    }

    /* JADX INFO: renamed from: c */
    public static C1792b1 m3029c(C4888s c4888s, int i10) {
        boolean z10 = (i10 & 1) != 0;
        InterfaceC21237p interfaceC21237p = c4888s;
        if ((i10 & 2) != 0) {
            interfaceC21237p = C1813k.f5863a;
        }
        return new C1792b1(z10, interfaceC21237p);
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b<S> extends AbstractC19983n implements InterfaceC21233l<S, S> {

        /* JADX INFO: renamed from: a */
        public static final b f5793a = new b(1);

        @Override // p803oi.InterfaceC21233l
        public final S invoke(S s10) {
            return s10;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [S] */
    /* JADX INFO: renamed from: H.c$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d<S> extends AbstractC19983n implements InterfaceC21233l<S, S> {

        /* JADX INFO: renamed from: a */
        public static final d f5803a = new d(1);

        @Override // p803oi.InterfaceC21233l
        public final S invoke(S s10) {
            return s10;
        }
    }
}
