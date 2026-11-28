package p581cb;

import ai.C8537n;
import android.view.View;
import bi.C10076o;
import bi.C10083v;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.model.SocialProfileStatus;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p032Ba.C0280C;
import p048C4.C0558f;
import p089E1.C0953M;
import p151H0.C1852h;
import p170I.C2084W;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p214K1.C3076h;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p295O1.InterfaceC4289c;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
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
import p388Sa.C5787Y;
import p388Sa.C5810o;
import p388Sa.C5815t;
import p389Sb.C5825A2;
import p389Sb.C6147t3;
import p389Sb.C6152u1;
import p389Sb.C6160v2;
import p389Sb.EnumC6154u3;
import p397T.C6218a;
import p418U.C6509L;
import p418U.C6512O;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6981a0;
import p438V0.C7017y;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7568e;
import p550ab.AbstractC8467a;
import p568bc.C9916a;
import p568bc.C9922g;
import p568bc.C9927l;
import p580c9.C10162c;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p841r0.C22898a;
import p888u1.C23396a;
import p920w0.C23880C1;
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

/* JADX INFO: renamed from: cb.L */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10189L {

    /* JADX INFO: renamed from: cb.L$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC8467a.b f37317a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC25516D1<Boolean> f37318b;

        public a(AbstractC8467a.b bVar, InterfaceC25516D1 interfaceC25516D1) {
            this.f37317a = bVar;
            this.f37318b = interfaceC25516D1;
        }

        @Override // p803oi.InterfaceC21239r
        public final Unit invoke(InterfaceC6518d interfaceC6518d, Integer num, InterfaceC25604n interfaceC25604n, Integer num2) {
            InterfaceC6518d stickyHeader = interfaceC6518d;
            num.intValue();
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num2.intValue();
            C19981l.m26525g(stickyHeader, "$this$stickyHeader");
            if ((iIntValue & 129) == 128 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C10189L.m14707b(this.f37317a.f29349a, this.f37318b.getValue().booleanValue(), null, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.L$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC8467a.a f37319a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f37320b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f37321c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ InterfaceC21233l<AbstractC8467a.a, Unit> f37322d;

        public b(AbstractC8467a.a aVar, boolean z10, boolean z11, InterfaceC21233l interfaceC21233l) {
            this.f37319a = aVar;
            this.f37320b = z10;
            this.f37321c = z11;
            this.f37322d = interfaceC21233l;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC6518d item = interfaceC6518d;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(item, "$this$item");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                boolean z10 = !this.f37321c;
                interfaceC25604n2.mo31810P(-85953851);
                InterfaceC21233l<AbstractC8467a.a, Unit> interfaceC21233l = this.f37322d;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l);
                AbstractC8467a.a aVar = this.f37319a;
                boolean zMo31809O2 = zMo31809O | interfaceC25604n2.mo31809O(aVar);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5787Y(interfaceC21233l, aVar, 1);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C10189L.m14706a(aVar, this.f37320b, z10, (InterfaceC21222a) objMo31795A, interfaceC25604n2, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.L$c */
    /* JADX INFO: compiled from: MusicApp */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f37323a;

        static {
            int[] iArr = new int[SocialProfileStatus.values().length];
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOWING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_FOLLOW_REQUESTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SocialProfileStatus.PROFILE_NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f37323a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14706a(final AbstractC8467a.a aVar, final boolean z10, final boolean z11, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1714419470);
        int i11 = i10 | (c25613qMo31819i.mo31809O(aVar) ? 4 : 2) | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | (c25613qMo31819i.mo31813c(z11) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        if ((i11 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 2);
            c25613qMo31819i.mo31810P(1913602822);
            float fM1665f = z10 ? C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding) : C10191M.f37334j;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8150h, 0.0f, fM1665f, 0.0f, C10191M.f37335k, 5);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            String str = aVar.f29343c;
            if (str.length() == 0) {
                str = aVar.f29344d;
            }
            String strM14705b = str != null ? C10162c.m14705b(str) : null;
            if (strM14705b == null) {
                strM14705b = "";
            }
            float f10 = C10191M.f37336l;
            C6160v2.m8450a(strM14705b, aVar.f29346f, f10, null, c25613qMo31819i, C13449BR.showDescription);
            C0953M.m1662c(C5589f1.m8208s(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(1.0f, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(c5642x0, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36263q.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(aVar.f29343c, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, 0, 24576, 114682);
            c25613qMo31819i = c25613qMo31819i;
            c25613qMo31819i.mo31810P(-2070956961);
            String str2 = aVar.f29345e;
            if (str2 != null && str2.length() != 0) {
                C23995S5.m30325b(aVar.f29345e, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24576, 114682);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8208s(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), c25613qMo31819i);
            m14708c(aVar.f29347g, interfaceC21222a, c25613qMo31819i, (i11 >> 6) & 112);
            c25613qMo31819i.m31917Y(true);
            if (z11) {
                C23880C1.m30274a(C5550O0.m8152j(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding) + C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24) + f10, 0.0f, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding), 0.0f, 10), C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36167G, c25613qMo31819i, 0, 0);
            }
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, z11, interfaceC21222a, i10) { // from class: cb.K

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37304b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f37305c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f37306d;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f37305c;
                    InterfaceC21222a interfaceC21222a2 = this.f37306d;
                    C10189L.m14706a(this.f37303a, this.f37304b, z12, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14707b(final String str, final boolean z10, InterfaceC4280i.a aVar, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z11;
        final InterfaceC4280i.a aVar2;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1485714588);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31813c(z10) ? 32 : 16) | C13449BR.showDescription;
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            aVar2 = aVar;
            c25613q = c25613qMo31819i;
        } else {
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            C25519E1 c25519e1 = C5068n.f17225d;
            final long j10 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36207q;
            C25519E1 c25519e2 = C21471o0.f69651h;
            final float fMo6312A1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(c25519e2)).mo6312A1(C10191M.f37330f);
            final float fMo6312A2 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(c25519e2)).mo6312A1(C10191M.f37331g);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar3, 1.0f);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar4 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar4);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            Locale locale = Locale.getDefault();
            C19981l.m26524f(locale, "getDefault(...)");
            String upperCase = str.toUpperCase(locale);
            C19981l.m26524f(upperCase, "toUpperCase(...)");
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
            long j11 = ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36161A;
            InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(C5589f1.m8194e(aVar3, 1.0f), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 520191);
            c25613qMo31819i.mo31810P(2042280863);
            boolean zMo31814d = ((i11 & 112) == 32) | c25613qMo31819i.mo31814d(fMo6312A1) | c25613qMo31819i.mo31816f(j10) | c25613qMo31819i.mo31814d(fMo6312A2);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A == InterfaceC25604n.a.f87992a) {
                z11 = false;
                InterfaceC21233l interfaceC21233l = new InterfaceC21233l() { // from class: cb.I
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        drawWithContent.mo10035Z1();
                        if (z10) {
                            float fIntBitsToFloat = Float.intBitsToFloat((int) (drawWithContent.mo10050c() & 4294967295L)) - fMo6312A1;
                            long j12 = j10;
                            List listM14390t = C10076o.m14390t(new C7017y(j12), new C7017y(C7017y.m9469b(j12, 0.0f)));
                            float f10 = fMo6312A2;
                            InterfaceC7568e.m10037J1(drawWithContent, AbstractC7014v.a.m9464g(listM14390t, fIntBitsToFloat, fIntBitsToFloat + f10, 8), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (drawWithContent.mo10050c() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), 0.0f, null, null, 0, 120);
                        }
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(interfaceC21233l);
                objMo31795A = interfaceC21233l;
            } else {
                z11 = false;
            }
            c25613qMo31819i.m31917Y(z11);
            aVar2 = aVar3;
            C23995S5.m30325b(upperCase, C5550O0.m8152j(C5550O0.m8150h(C3058w.m4886b(C5662l.m8258c(interfaceC4280iM9338c, (InterfaceC21233l) objMo31795A), j10, C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), 0.0f, 2), 0.0f, C10191M.f37332h, 0.0f, C10191M.f37333i, 5), j11, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 131064);
            c25613q = c25613qMo31819i;
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, z10, aVar2, i10) { // from class: cb.J

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ String f37298a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37299b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC4280i.a f37300c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    boolean z12 = this.f37299b;
                    InterfaceC4280i.a aVar5 = this.f37300c;
                    C10189L.m14707b(this.f37298a, z12, aVar5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14708c(SocialProfileStatus socialProfileStatus, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, int i10) {
        int i11;
        String strM3471c;
        EnumC6154u3 enumC6154u3;
        InterfaceC21222a<Unit> interfaceC21222a2;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-860369649);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(socialProfileStatus) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a2 = interfaceC21222a;
        } else {
            int[] iArr = c.f37323a;
            int i12 = iArr[socialProfileStatus.ordinal()];
            if (i12 == 1) {
                strM3471c = C2084W.m3471c(c25613qMo31819i, -266316167, R.string.social_profile_state_following, c25613qMo31819i, false);
            } else if (i12 != 2) {
                strM3471c = i12 != 3 ? C2084W.m3471c(c25613qMo31819i, -266306947, R.string.social_profile_state_not_following, c25613qMo31819i, false) : C2084W.m3471c(c25613qMo31819i, -266309162, R.string.social_profile_state_invite, c25613qMo31819i, false);
            } else {
                strM3471c = C2084W.m3471c(c25613qMo31819i, -266312576, R.string.social_profile_state_follow_requested, c25613qMo31819i, false);
            }
            int i13 = iArr[socialProfileStatus.ordinal()];
            if (i13 != 1) {
                enumC6154u3 = i13 != 2 ? EnumC6154u3.Filled : EnumC6154u3.OutlinedSecondary;
            } else {
                enumC6154u3 = EnumC6154u3.OutlinedKey;
            }
            String str = strM3471c;
            interfaceC21222a2 = interfaceC21222a;
            C6147t3.m8441a(str, interfaceC21222a2, null, false, 0L, enumC6154u3, c25613qMo31819i, i11 & 112, 28);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10173D(socialProfileStatus, interfaceC21222a2, i10);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14709d(int i10, InterfaceC4280i interfaceC4280i, InterfaceC21222a interfaceC21222a, InterfaceC25604n interfaceC25604n) {
        int i11;
        InterfaceC21222a interfaceC21222a2;
        C25613q c25613q;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1410874115);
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
            interfaceC21222a2 = interfaceC21222a;
        } else {
            InterfaceC4280i interfaceC4280iM8148f = C5550O0.m8148f(C3058w.m4886b(interfaceC4280i, C23396a.m29690a(c25613qMo31819i, R.color.background_color), C6981a0.f23513a), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin));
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
            C23995S5.m30325b(strM6520s, C5589f1.m8194e(aVar2, 1.0f), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36252f.m24823d(c25613qMo31819i), c25613qMo31819i, 48, 0, 130040);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            C23995S5.m30325b(C4303q.m6520s(c25613qMo31819i, R.string.userprofile_update_common_error_onboarding_body), C5550O0.m8150h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), 0.0f, 2), C23396a.m29690a(c25613qMo31819i, R.color.system_gray), 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 0, 130040);
            C0953M.m1662c(C5589f1.m8195f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.list_bottom_padding_small)), c25613qMo31819i);
            String strM6520s2 = C4303q.m6520s(c25613qMo31819i, R.string.connection_loss_btn_text);
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i);
            long jM29690a = C23396a.m29690a(c25613qMo31819i, R.color.color_primary);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.larger_margin), 0.0f, 2);
            c25613qMo31819i.mo31810P(-463921889);
            boolean z10 = (i12 & 14) == 4;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                interfaceC21222a2 = interfaceC21222a;
                objMo31795A = new C5815t(interfaceC21222a2, 2);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            c25613qMo31819i.m31917Y(false);
            C23995S5.m30325b(strM6520s2, C2980U.m4801c(interfaceC4280iM8150h, false, null, null, (InterfaceC21222a) objMo31795A, 15), jM29690a, 0L, null, null, null, 0L, null, new C3076h(3), 0L, 0, false, 0, 0, null, c25665xM24823d, c25613qMo31819i, 0, 0, 130040);
            c25613q = c25613qMo31819i;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613q);
            c25613q.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10181H(interfaceC21222a2, interfaceC4280i, i10);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14710e(final boolean z10, final boolean z11, final boolean z12, final boolean z13, final boolean z14, final List<? extends AbstractC8467a> contactItems, final InterfaceC21222a<Unit> onBackClick, final InterfaceC21222a<Unit> onNextClick, final InterfaceC21222a<Unit> onRetry, final InterfaceC21233l<? super AbstractC8467a.a, Unit> onFollowClick, InterfaceC25604n interfaceC25604n, final int i10) {
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.b bVar;
        boolean z15;
        C25665X c25665xM24823d;
        int i11;
        InterfaceC4280i.a aVar;
        boolean z16;
        boolean z17;
        C19981l.m26525g(contactItems, "contactItems");
        C19981l.m26525g(onBackClick, "onBackClick");
        C19981l.m26525g(onNextClick, "onNextClick");
        C19981l.m26525g(onRetry, "onRetry");
        C19981l.m26525g(onFollowClick, "onFollowClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1653331802);
        int i12 = i10 | (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | (c25613qMo31819i.mo31813c(z11) ? 32 : 16) | (c25613qMo31819i.mo31813c(z12) ? 256 : 128) | (c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31813c(z14) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31797C(contactItems) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31797C(onBackClick) ? 1048576 : 524288) | (c25613qMo31819i.mo31797C(onNextClick) ? 8388608 : 4194304) | (c25613qMo31819i.mo31797C(onRetry) ? 67108864 : 33554432) | (c25613qMo31819i.mo31797C(onFollowClick) ? 536870912 : 268435456);
        if ((i12 & 306783379) == 306783378 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar2, 1.0f);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar2 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar2);
            InterfaceC21000g.a.C26255a c26255a2 = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a2);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar2, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(interfaceC4280iM8193d2, 0.0f, 0.0f, 0.0f, C5643x1.m8246b(C5640w1.a.m8242c(c25613qMo31819i).f19114g, c25613qMo31819i).mo8153a(), 7);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8152j, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar3);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar2, c25613qMo31819i, c26255a2);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(-280434178);
            if (z10) {
                C0280C c0280c = C0280C.f970a;
                float f10 = C10191M.f37325a;
                C5559T0 c5559t0 = new C5559T0(f10, f10, f10, f10);
                c26255a = c26255a2;
                bVar = bVar2;
                z15 = false;
                c0280c.m532f(C5589f1.m8203n(aVar2, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36388t), c5559t0, C4303q.m6520s(c25613qMo31819i, R.string.navigate_up), C22898a.m29226a(), null, onBackClick, c25613qMo31819i, ((i12 >> 3) & 458752) | 1572912, 16);
            } else {
                c26255a = c26255a2;
                bVar = bVar2;
                z15 = false;
            }
            c25613qMo31819i.m31917Y(z15);
            String strM6520s = C4303q.m6520s(c25613qMo31819i, R.string.social_find_and_follow_friends);
            if (z10) {
                c25613qMo31819i.mo31810P(-102602736);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36248b.m24823d(c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
            } else {
                c25613qMo31819i.mo31810P(-102497770);
                c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36260n.m24823d(c25613qMo31819i);
                c25613qMo31819i.m31917Y(z15);
            }
            C25665X c25665x = c25665xM24823d;
            C25519E1 c25519e1 = C5068n.f17225d;
            C23995S5.m30325b(strM6520s, C5550O0.m8151i(C5589f1.m8194e(aVar2, 1.0f), C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), z10 ? C10191M.f37326b : C10191M.f37327c, C0953M.m1665f(c25613qMo31819i, R.dimen.margin_24), C10191M.f37328d), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, c25613qMo31819i, 0, 0, 131064);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (z14) {
                c25613qMo31819i.mo31810P(-101780461);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                i11 = i12;
                m14709d((i11 >> 24) & 14, C5589f1.m8194e(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 1.0f), onRetry, c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            } else {
                i11 = i12;
                c25613qMo31819i.mo31810P(-101456790);
                C6509L c6509lM8762a = C6512O.m8762a(0, c25613qMo31819i, 3);
                c25613qMo31819i.mo31810P(-280367601);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a) {
                    objMo31795A = C0558f.m1091f(new C5810o(c6509lM8762a, 4));
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                final InterfaceC25516D1 interfaceC25516D1 = (InterfaceC25516D1) objMo31795A;
                c25613qMo31819i.m31917Y(false);
                C5559T0 c5559t0M8144b = C5550O0.m8144b(0.0f, 0.0f, 0.0f, C10191M.f37329e, 7);
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                InterfaceC4280i interfaceC4280iM9338c = C6966L.m9338c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), 0.0f, 0.0f, 0.0f, 0.0f, null, false, 458751);
                c25613qMo31819i.mo31810P(-280348823);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (objMo31795A2 == c26305a) {
                    objMo31795A2 = new C5825A2(2);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM9338c, (InterfaceC21233l) objMo31795A2);
                c25613qMo31819i.mo31810P(-280330433);
                boolean zMo31797C = ((1879048192 & i11) == 536870912) | ((i11 & 7168) == 2048) | c25613qMo31819i.mo31797C(contactItems);
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A3 == c26305a) {
                    objMo31795A3 = new InterfaceC21233l() { // from class: cb.E
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                            C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                            if (z13) {
                                InterfaceC6502E.m8744f(LazyColumn, null, C10224c.f37518a, 3);
                            }
                            List list = contactItems;
                            int i13 = 0;
                            for (Object obj2 : list) {
                                int i14 = i13 + 1;
                                if (i13 < 0) {
                                    C10076o.m14396z();
                                    throw null;
                                }
                                AbstractC8467a abstractC8467a = (AbstractC8467a) obj2;
                                AbstractC8467a abstractC8467a2 = (AbstractC8467a) C10083v.m14449e0(i13 - 1, list);
                                AbstractC8467a abstractC8467a3 = (AbstractC8467a) C10083v.m14449e0(i14, list);
                                boolean z18 = abstractC8467a2 instanceof AbstractC8467a.b;
                                boolean z19 = abstractC8467a3 == null || (abstractC8467a3 instanceof AbstractC8467a.b);
                                if (abstractC8467a instanceof AbstractC8467a.b) {
                                    LazyColumn.mo8746e(C0001b.m5e("header_", ((AbstractC8467a.b) abstractC8467a).f29349a), new C1852h(1567822410, new C10189L.a((AbstractC8467a.b) abstractC8467a, interfaceC25516D1), true));
                                } else {
                                    if (!(abstractC8467a instanceof AbstractC8467a.a)) {
                                        throw new C8537n();
                                    }
                                    InterfaceC6502E.m8744f(LazyColumn, ((AbstractC8467a.a) abstractC8467a).f29341a, new C1852h(-935806553, new C10189L.b((AbstractC8467a.a) abstractC8467a, z18, z19, onFollowClick), true), 2);
                                }
                                i13 = i14;
                            }
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                C6517c.m8768a(interfaceC4280iM8258c, c6509lM8762a, c5559t0M8144b, null, null, null, false, null, (InterfaceC21233l) objMo31795A3, c25613qMo31819i, C13449BR.showDescription, 504);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.mo31810P(-280264925);
            if (z12) {
                z16 = true;
                aVar = aVar2;
                C6152u1.m8442a(C4303q.m6520s(c25613qMo31819i, z10 ? R.string.next : R.string.done), onNextClick, C5589f1.m8194e(C5550O0.m8148f(aVar2, C0953M.m1665f(c25613qMo31819i, R.dimen.default_padding)), 1.0f), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36202l, ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36170J, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36258l, false, c25613qMo31819i, (i11 >> 18) & 112, C13449BR.explanation);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                aVar = aVar2;
                z16 = true;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z16);
            c25613qMo31819i.mo31810P(-2105919502);
            if (z11) {
                InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), C23396a.m29690a(c25613qMo31819i, R.color.translucent_dark_30), C6981a0.f23513a);
                c25613qMo31819i.mo31810P(-2105912559);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (objMo31795A4 == c26305a) {
                    z17 = false;
                    objMo31795A4 = new C10177F(0);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                } else {
                    z17 = false;
                }
                c25613qMo31819i.m31917Y(z17);
                InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(interfaceC4280iM4886b, false, null, null, (InterfaceC21222a) objMo31795A4, 14);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, z17);
                int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar3);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613qMo31819i);
                C24218w3.m30442a(null, C7017y.f23608e, 0.0f, 0L, 0, 0.0f, c25613qMo31819i, 48, 61);
                c25613qMo31819i.m31917Y(z16);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(z16);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(z10, z11, z12, z13, z14, contactItems, onBackClick, onNextClick, onRetry, onFollowClick, i10) { // from class: cb.G

                /* JADX INFO: renamed from: a */
                public final /* synthetic */ boolean f37270a;

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ boolean f37271b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ boolean f37272c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ boolean f37273d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ boolean f37274e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ List f37275f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ InterfaceC21222a f37276g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC21222a f37277h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC21222a f37278j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ InterfaceC21233l f37279k;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a = this.f37278j;
                    InterfaceC21233l interfaceC21233l = this.f37279k;
                    C10189L.m14710e(this.f37270a, this.f37271b, this.f37272c, this.f37273d, this.f37274e, this.f37275f, this.f37276g, this.f37277h, interfaceC21222a, interfaceC21233l, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
