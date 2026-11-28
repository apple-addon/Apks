package p581cb;

import android.view.View;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p032Ba.C0280C;
import p048C4.C0558f;
import p089E1.C0953M;
import p116F7.C1323f;
import p151H0.C1853i;
import p170I.C2050E0;
import p195J3.C2533x;
import p212K.C2949E;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5570Z;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5640w1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5643x1;
import p377S.C5647z;
import p378S0.C5662l;
import p388Sa.C5770G;
import p389Sb.C5979W3;
import p389Sb.C6152u1;
import p397T.C6218a;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6518d;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6972S;
import p438V0.C6981a0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8365h;
import p548a9.C8453j;
import p550ab.C8468b;
import p568bc.C9916a;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p841r0.C22898a;
import p862s0.C23005a;
import p888u1.C23396a;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.d1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10229d1 {

    /* JADX INFO: renamed from: cb.d1$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ String f37537a;

        public a(String str) {
            this.f37537a = str;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C25665X c25665xM24823d = ((C9922g) interfaceC25604n2.mo31835y(C5068n.f17226e)).f36258l.m24823d(interfaceC25604n2);
                long j10 = ((C9916a) interfaceC25604n2.mo31835y(C5068n.f17225d)).f36170J;
                C23995S5.m30325b(this.f37537a, C5550O0.m8150h(InterfaceC4280i.a.f14547a, C10171C.f37247b, 0.0f, 2), j10, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c25665xM24823d, interfaceC25604n2, 48, 24576, 114680);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d1$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f37538a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C8468b f37539b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21233l<? super String, Unit> interfaceC21233l, C8468b c8468b) {
            this.f37538a = interfaceC21233l;
            this.f37539b = c8468b;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37538a.invoke(this.f37539b.f29350a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.d1$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C5570Z f37540a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f37541b;

        public c(C5570Z c5570z, List list) {
            this.f37540a = c5570z;
            this.f37541b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            return this.f37540a.invoke(this.f37541b.get(num.intValue()));
        }
    }

    /* JADX INFO: renamed from: cb.d1$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37542a;

        public d(List list) {
            this.f37542a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f37542a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.d1$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37543a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Set f37544b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l f37545c;

        public e(List list, Set set, InterfaceC21233l interfaceC21233l) {
            this.f37543a = list;
            this.f37544b = set;
            this.f37545c = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            int i10;
            InterfaceC6518d interfaceC6518d2 = interfaceC6518d;
            int iIntValue = num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue2 = num2.intValue();
            if ((iIntValue2 & 6) == 0) {
                i10 = (interfaceC25604n2.mo31809O(interfaceC6518d2) ? 4 : 2) | iIntValue2;
            } else {
                i10 = iIntValue2;
            }
            if ((iIntValue2 & 48) == 0) {
                i10 |= interfaceC25604n2.mo31815e(iIntValue) ? 32 : 16;
            }
            if (interfaceC25604n2.mo31829s(i10 & 1, (i10 & C13449BR.forceLyricsButtonEnabled) != 146)) {
                C8468b c8468b = (C8468b) this.f37543a.get(iIntValue);
                interfaceC25604n2.mo31810P(454948491);
                boolean zContains = this.f37544b.contains(c8468b.f29350a);
                interfaceC25604n2.mo31810P(-1786434099);
                InterfaceC21233l interfaceC21233l = this.f37545c;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c8468b);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new b(interfaceC21233l, c8468b);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C10229d1.m14733a(c8468b, zContains, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v31 */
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
    /* JADX INFO: renamed from: a */
    public static final void m14733a(final C8468b c8468b, final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.d dVar;
        ?? r10;
        InterfaceC21000g.a.e eVar;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1305024950);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c8468b) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar2 = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(aVar, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar2 = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar2, c25613qMo31819i);
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            c25613qMo31819i.mo31810P(1084349430);
            boolean z11 = (i11 & 896) == 256;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C5979W3(1, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10171C.f37250e);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
            float f10 = C10171C.f37249d;
            InterfaceC4280i interfaceC4280iM5179f = C3300f.m5179f(C5589f1.m8203n(aVar, f10), ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36230f);
            C25519E1 c25519e1 = C5068n.f17225d;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM5179f, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36214x, C6981a0.f23513a);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar2, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar2, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1482229992);
            String str = c8468b.f29353d;
            if (str != null) {
                InterfaceC20527k.a.C26251a c26251a = InterfaceC20527k.a.f66630a;
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
                cVar = cVar2;
                bVar = bVar2;
                c26255a = c26255a2;
                dVar = dVar2;
                r10 = 0;
                eVar = eVar2;
                C7935r.m10399b(str, null, interfaceC4280iM8193d, c26251a, null, c25613qMo31819i, 1573296, 4024);
            } else {
                cVar = cVar2;
                c26255a = c26255a2;
                bVar = bVar2;
                dVar = dVar2;
                r10 = 0;
                eVar = eVar2;
            }
            c25613qMo31819i.m31917Y(r10);
            c25613qMo31819i.m31917Y(true);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(new C5642x0(1.0f, true), C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar2, c25613qMo31819i, r10);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            InterfaceC21000g.a.b bVar3 = bVar;
            InterfaceC21000g.a.C26255a c26255a3 = c26255a;
            C2533x.m4044f(iHashCode4, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a3);
            InterfaceC21000g.a.d dVar3 = dVar;
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar3, c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17226e;
            InterfaceC21000g.a.e eVar3 = eVar;
            C23995S5.m30325b(c8468b.f29351b, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36263q.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24960, 110586);
            C25613q c25613q2 = c25613qMo31819i;
            c25613q2.mo31810P(1482257606);
            String str2 = c8468b.f29352c;
            C25613q c25613q3 = c25613q2;
            if (str2 != null) {
                c25613q3 = c25613q2;
                if (str2.length() != 0) {
                    C23995S5.m30325b(c8468b.f29352c, null, ((C9916a) c25613q2.mo31835y(c25519e1)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613q2.mo31835y(c25519e2)).f36269w.m24823d(c25613q2), c25613q2, 0, 24960, 110586);
                    c25613q3 = c25613q2;
                }
            }
            c25613q3.m31917Y(false);
            c25613q3.m31917Y(true);
            long j10 = ((C9916a) c25613q3.mo31835y(c25519e1)).f36216z;
            InterfaceC4280i interfaceC4280iMo6436d1 = C5589f1.m8203n(aVar, C10171C.f37251f).mo6436d1(z10 ? C3058w.m4886b(aVar, j10, C8365h.f29043a) : C2949E.m4782a(C10171C.f37253h, j10, aVar, C8365h.f29043a));
            InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode5 = Long.hashCode(c25613q3.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613q3.m31912T();
            InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613q3);
            c25613q3.mo31801G();
            if (c25613q3.f88052S) {
                c25613q3.mo31802H(aVar3);
            } else {
                c25613q3.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q3);
            C25528H1.m31692c(interfaceC25533J0M31912T5, eVar3, c25613q3);
            C2533x.m4044f(iHashCode5, c25613q3, bVar3, c25613q3, c26255a3);
            C25528H1.m31692c(interfaceC4280iM6435c5, dVar3, c25613q3);
            c25613q3.mo31810P(1482288454);
            if (z10) {
                C23984R1.m30322c(C23005a.m29345a(), null, C5589f1.m8203n(aVar, C10171C.f37252g), ((C9916a) c25613q3.mo31835y(c25519e1)).f36206p, c25613q3, C13449BR.textColorOverride, 0);
            }
            c25613q3.m31917Y(false);
            c25613q3.m31917Y(true);
            c25613q3.m31917Y(true);
            C25613q c25613q4 = c25613q3;
            C23880C1.m30274a(C5550O0.m8152j(aVar, C0953M.m1665f(c25613q3, R.dimen.default_padding) + C0953M.m1665f(c25613q3, R.dimen.margin_24) + f10, 0.0f, 0.0f, 0.0f, 14), 0.0f, ((C9916a) c25613q3.mo31835y(c25519e1)).f36167G, c25613q4, 0, 2);
            C25613q c25613q5 = c25613q4;
            c25613q5.m31917Y(true);
            c25613q = c25613q5;
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, interfaceC21222a, i10) { // from class: cb.c1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37522b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37523c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    C10229d1.m14733a(this.f37521a, this.f37522b, this.f37523c, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14734b(int i10, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        int i11;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1484019044);
        if ((i10 & 6) == 0) {
            i11 = i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 4 : 2);
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        int i12 = i11;
        if ((i12 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(interfaceC4280i, C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin));
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14533n, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8148f, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613qMo31819i);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_title);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36252f.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131066);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_body), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 131066);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.connection_loss_btn_text);
            C25665X c25665xM24823d2 = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i);
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.color_primary);
            c25613qMo31819i.mo31810P(-486551385);
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new C10220a1(0, interfaceC21222a);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(strM6520s2, C2980U.m4801c(aVar2, false, null, null, (InterfaceC21222a) objMo31795A, 15), jM29690a, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613q);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10223b1(interfaceC21222a, interfaceC4280i, i10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14735c(final List<C8468b> playlists, final Set<String> set, final String checkAllLabel, final boolean z10, final boolean z11, final InterfaceC21222a<Unit> onBackClick, final InterfaceC21222a<Unit> onCheckAllToggle, InterfaceC21233l<? super String, Unit> onTogglePlaylist, final InterfaceC21222a<Unit> onNextClick, final InterfaceC21222a<Unit> onRetry, InterfaceC25604n interfaceC25604n, final int i10) {
        C6972S c6972sM9465h;
        InterfaceC21233l<? super String, Unit> interfaceC21233l;
        boolean z12;
        C25613q c25613q;
        boolean z13;
        C19981l.m26525g(playlists, "playlists");
        C19981l.m26525g(checkAllLabel, "checkAllLabel");
        C19981l.m26525g(onBackClick, "onBackClick");
        C19981l.m26525g(onCheckAllToggle, "onCheckAllToggle");
        C19981l.m26525g(onTogglePlaylist, "onTogglePlaylist");
        C19981l.m26525g(onNextClick, "onNextClick");
        C19981l.m26525g(onRetry, "onRetry");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1137479533);
        int i11 = i10 | (c25613qMo31819i.mo31797C(playlists) ? 4 : 2) | (c25613qMo31819i.mo31797C(set) ? 32 : 16) | (c25613qMo31819i.mo31809O(checkAllLabel) ? 256 : 128) | (c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(onBackClick) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onCheckAllToggle) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onTogglePlaylist) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onNextClick) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onRetry) ? 536870912 : 268435456);
        if ((i11 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21233l = onTogglePlaylist;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8193d2, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 7);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar, 1.0f);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
            C0280C c0280c = C0280C.f970a;
            float f10 = C10171C.f37246a;
            C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
            C25519E1 c25519e1 = C5068n.f17224c;
            c0280c.m532f(C5589f1.m8203n(aVar, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t), c5559t0, C4303q.m6520s(c25613qMo31819i, R.string.navigate_up), C22898a.m29226a(), null, onBackClick, c25613qMo31819i, (i11 & 458752) | 1572912, 16);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f, true), c25613qMo31819i);
            c0280c.m531e(C5589f1.m8191b(aVar, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36388t, 1), C5550O0.m8144b(0.0f, 0.0f, 16, 0.0f, 11), onCheckAllToggle, null, C1853i.m3073c(248293442, true, new a(checkAllLabel), c25613qMo31819i), c25613qMo31819i, ((i11 >> 12) & 896) | 221232, 8);
            c25613qMo31819i.m31917Y(true);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.amf_setup_playlist);
            C25519E1 c25519e2 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36248b.m24823d(c25613qMo31819i);
            C25519E1 c25519e3 = C5068n.f17225d;
            float f11 = 0.0f;
            C23995S5.m30325b(strM6520s, C5550O0.m8152j(C5589f1.m8194e(aVar, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10171C.f37248c, 2), ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z11) {
                c25613qMo31819i.mo31810P(2096495983);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                m14734b(14 & (i11 >> 27), C5589f1.m8194e(new C5642x0(1.0f <= Float.MAX_VALUE ? 1.0f : Float.MAX_VALUE, true), 1.0f), onRetry, c25613qMo31819i);
                z12 = false;
                c25613qMo31819i.m31917Y(false);
                c26255a = c26255a;
                bVar = bVar;
                interfaceC21233l = onTogglePlaylist;
            } else {
                c25613qMo31819i.mo31810P(2096778455);
                C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                c25613qMo31819i.mo31810P(483281296);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1091f(new C1323f(c6509lM8762a, 7));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                boolean zBooleanValue = ((Boolean) interfaceC25516D1.getValue()).booleanValue();
                c25613qMo31819i.mo31810P(483288966);
                boolean zMo31813c = c25613qMo31819i.mo31813c(zBooleanValue);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31813c || objMo31795A2 == c26305a) {
                    if (((Boolean) interfaceC25516D1.getValue()).booleanValue()) {
                        Float fValueOf = Float.valueOf(0.0f);
                        long j10 = C7017y.f23611h;
                        Pair pair = new Pair(fValueOf, new C7017y(j10));
                        Float fValueOf2 = Float.valueOf(0.08f);
                        long j11 = C7017y.f23605b;
                        f11 = 0.0f;
                        c6972sM9465h = AbstractC7014v.a.m9465h(new Pair[]{pair, new Pair(fValueOf2, new C7017y(j11)), new Pair(Float.valueOf(0.85f), new C7017y(j11)), new Pair(Float.valueOf((float) r0), new C7017y(j10))}, 0.0f, 0.0f, 14);
                    } else {
                        Float fValueOf3 = Float.valueOf(0.0f);
                        long j12 = C7017y.f23605b;
                        f11 = 0.0f;
                        c6972sM9465h = AbstractC7014v.a.m9465h(new Pair[]{new Pair(fValueOf3, new C7017y(j12)), new Pair(Float.valueOf(0.85f), new C7017y(j12)), new Pair(Float.valueOf((float) r0), new C7017y(C7017y.f23611h))}, 0.0f, 0.0f, 14);
                    }
                    objMo31795A2 = c6972sM9465h;
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    c26255a = c26255a;
                    bVar = bVar;
                }
                AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A2;
                c25613qMo31819i.m31917Y(false);
                C5559T0 c5559t0M8144b = C5550O0.m8144b(f11, f11, f11, 32, 7);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                c25613qMo31819i.mo31810P(483319753);
                boolean zMo31809O = c25613qMo31819i.mo31809O(abstractC7014v);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A3 == c26305a) {
                    objMo31795A3 = new C2050E0(abstractC7014v, 3);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM9338c, (InterfaceC21233l) objMo31795A3);
                c25613qMo31819i.mo31810P(483325505);
                boolean zMo31797C = c25613qMo31819i.mo31797C(playlists) | c25613qMo31819i.mo31797C(set) | ((i11 & 29360128) == 8388608);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A4 == c26305a) {
                    interfaceC21233l = onTogglePlaylist;
                    objMo31795A4 = new C8453j(playlists, set, interfaceC21233l, 1);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    interfaceC21233l = onTogglePlaylist;
                }
                z12 = false;
                c25613qMo31819i.m31917Y(false);
                C6517c.m8768a(interfaceC4280iM8258c, c6509lM8762a, c5559t0M8144b, null, null, null, false, null, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, C13449BR.showDescription, 504);
                c25613qMo31819i.m31917Y(false);
            }
            boolean z14 = z12;
            C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, R.string.done), onNextClick, C5589f1.m8194e(C5550O0.m8148f(aVar, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), 1.0f), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36170J, ((C9922g) c25613qMo31819i.mo31835y(c25519e2)).f36258l, false, c25613qMo31819i, (i11 >> 21) & 112, C13449BR.explanation);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
            c25613q.mo31810P(1384184691);
            if (z10) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), C23396a.m29690a(c25613q, R.color.translucent_dark_30), C6981a0.f23513a);
                c25613q.mo31810P(1384191634);
                Object objMo31795A5 = c25613q.mo31795A();
                if (objMo31795A5 == c26305a) {
                    objMo31795A5 = new C5770G(2);
                    c25613q.mo31830t(objMo31795A5);
                }
                c25613q.m31917Y(z14);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A5, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, z14);
                int iHashCode4 = Long.hashCode(c25613q.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q.m31912T();
                InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM4801c, c25613q);
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar2);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613q);
                C2533x.m4044f(iHashCode4, c25613q, bVar, c25613q, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613q);
                C24218w3.m30442a(null, C7017y.f23608e, 0.0f, 0L, 0, 0.0f, c25613q, 48, 61);
                z13 = true;
                c25613q.m31917Y(true);
            } else {
                z13 = true;
            }
            c25613q.m31917Y(z14);
            c25613q.m31917Y(z13);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21233l<? super String, Unit> interfaceC21233l2 = interfaceC21233l;
            c25550s0M31919a0.f87827d = new InterfaceC21237p(playlists, set, checkAllLabel, z10, z11, onBackClick, onCheckAllToggle, interfaceC21233l2, onNextClick, onRetry, i10) { // from class: cb.Z0

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ List f37455a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ Set f37456b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ String f37457c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f37458d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f37459e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ InterfaceC21222a f37460f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f37461g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21233l f37462h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f37463j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21222a f37464k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    Set set2 = this.f37456b;
                    InterfaceC21222a interfaceC21222a = this.f37463j;
                    InterfaceC21222a interfaceC21222a2 = this.f37464k;
                    C10229d1.m14735c(this.f37455a, set2, this.f37457c, this.f37458d, this.f37459e, this.f37460f, this.f37461g, this.f37462h, interfaceC21222a, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
