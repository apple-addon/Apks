package p581cb;

import android.view.View;
import bi.C10076o;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.social.viewmodel.AbstractC15303b;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p149Gj.C1708A;
import p149Gj.C1709B;
import p151H0.C1852h;
import p170I.C2097b1;
import p195J3.C2444A;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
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
import p377S.C5646y1;
import p377S.C5647z;
import p389Sb.C6066i;
import p389Sb.C6087l;
import p397T.C6218a;
import p418U.C6517c;
import p418U.InterfaceC6502E;
import p418U.InterfaceC6518d;
import p438V0.AbstractC7014v;
import p438V0.C6981a0;
import p438V0.C7017y;
import p503Y5.C7935r;
import p539a0.C8364g;
import p539a0.C8365h;
import p568bc.C9916a;
import p568bc.C9922g;
import p602db.C18078d;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21239r;
import p888u1.C23396a;
import p888u1.C23398c;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: cb.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C10258n0 {

    /* JADX INFO: renamed from: cb.n0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f37658a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18078d f37659b;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC21233l<? super String, Unit> interfaceC21233l, C18078d c18078d) {
            this.f37658a = interfaceC21233l;
            this.f37659b = c18078d;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37658a.invoke(this.f37659b.f58212a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.n0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21222a<Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ InterfaceC21233l<String, Unit> f37660a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C18078d f37661b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(InterfaceC21233l<? super String, Unit> interfaceC21233l, C18078d c18078d) {
            this.f37660a = interfaceC21233l;
            this.f37661b = c18078d;
        }

        @Override // p803oi.InterfaceC21222a
        public final Unit invoke() {
            this.f37660a.invoke(this.f37661b.f58212a);
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: cb.n0$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C2097b1 f37662a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ List f37663b;

        public c(C2097b1 c2097b1, List list) {
            this.f37662a = c2097b1;
            this.f37663b = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            return this.f37662a.invoke(this.f37663b.get(num.intValue()));
        }
    }

    /* JADX INFO: renamed from: cb.n0$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d implements InterfaceC21233l<Integer, Object> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37664a;

        public d(List list) {
            this.f37664a = list;
        }

        @Override // p803oi.InterfaceC21233l
        public final Object invoke(Integer num) {
            this.f37664a.get(num.intValue());
            return null;
        }
    }

    /* JADX INFO: renamed from: cb.n0$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e implements InterfaceC21239r<InterfaceC6518d, Integer, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ List f37665a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ InterfaceC21233l f37666b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC21233l f37667c;

        public e(List list, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2) {
            this.f37665a = list;
            this.f37666b = interfaceC21233l;
            this.f37667c = interfaceC21233l2;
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
                C18078d c18078d = (C18078d) this.f37665a.get(iIntValue);
                interfaceC25604n2.mo31810P(1686782058);
                interfaceC25604n2.mo31810P(747152147);
                InterfaceC21233l interfaceC21233l = this.f37666b;
                boolean zMo31809O = interfaceC25604n2.mo31809O(interfaceC21233l) | interfaceC25604n2.mo31809O(c18078d);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                if (zMo31809O || objMo31795A == c26305a) {
                    objMo31795A = new a(interfaceC21233l, c18078d);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A;
                interfaceC25604n2.mo31804J();
                interfaceC25604n2.mo31810P(747154291);
                InterfaceC21233l interfaceC21233l2 = this.f37667c;
                boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC21233l2) | interfaceC25604n2.mo31809O(c18078d);
                Object objMo31795A2 = interfaceC25604n2.mo31795A();
                if (zMo31809O2 || objMo31795A2 == c26305a) {
                    objMo31795A2 = new b(interfaceC21233l2, c18078d);
                    interfaceC25604n2.mo31830t(objMo31795A2);
                }
                interfaceC25604n2.mo31804J();
                C10258n0.m14746c(c18078d, interfaceC21222a, (InterfaceC21222a) objMo31795A2, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31803I();
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m14744a(final int i10, final float f10, final long j10, final String str, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1874992537);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i12 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4801c = C2980U.m4801c(C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(aVar, C10251l.f37632h), C8365h.f29043a), j10, C6981a0.f23513a), false, null, null, interfaceC21222a, 15);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4801c, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C23984R1.m30321b(C23398c.m29691a(i10, c25613qMo31819i, i12 & 14), str, C5589f1.m8203n(aVar, f10), C7017y.f23608e, c25613qMo31819i, 3080 | ((i12 >> 6) & 112), 0);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.l0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    String str2 = str;
                    InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
                    C10258n0.m14744a(i10, f10, j10, str2, interfaceC21222a2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m14745b(String str, String str2, InterfaceC25604n interfaceC25604n, int i10) {
        String strValueOf;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-503163429);
        int i11 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i10 | (c25613qMo31819i.mo31809O(str2) ? 32 : 16);
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C10251l.f37629e);
            C8364g c8364g = C8365h.f29043a;
            InterfaceC4280i interfaceC4280iM4885a = C3058w.m4885a(C3300f.m5179f(interfaceC4280iM8203n, c8364g), AbstractC7014v.a.m9464g(C10076o.m14390t(new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_end)), new C7017y(C23396a.m29690a(c25613qMo31819i, R.color.monogram_gradient_start))), 0.0f, 0.0f, 14), null, 6);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4885a, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            if (str2 != null) {
                c25613qMo31819i.mo31810P(637580237);
                C7935r.m10399b(str2, null, C3300f.m5179f(C5589f1.m8193d(aVar, 1.0f), c8364g), InterfaceC20527k.a.f66630a, null, c25613qMo31819i, ((i11 >> 3) & 14) | 1572912, 4024);
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(637867638);
                List listM2870a0 = C1708A.m2870a0(C1708A.m2880k0(str).toString(), new String[]{" "}, 6);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM2870a0) {
                    if (((String) obj).length() > 0) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() >= 2) {
                    char upperCase = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)));
                    char upperCase2 = Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(1)));
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(upperCase);
                    sb2.append(upperCase2);
                    strValueOf = sb2.toString();
                } else {
                    strValueOf = arrayList.size() == 1 ? String.valueOf(Character.toUpperCase(C1709B.m2883n0((CharSequence) arrayList.get(0)))) : "";
                }
                C23995S5.m30325b(strValueOf, null, C7017y.f23608e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((C9922g) c25613qMo31819i.mo31835y(C5068n.f17226e)).f36255i.m24823d(c25613qMo31819i), c25613qMo31819i, C13449BR.showDescription, 0, 131066);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new C10255m0(i10, 0, str, str2);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m14746c(final C18078d c18078d, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21222a<Unit> interfaceC21222a3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1736195769);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c18078d) ? 4 : 2) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16) | (c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128);
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a2;
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8149g = C5550O0.m8149g(C5589f1.m8194e(aVar, 1.0f), C10251l.f37626b, C10251l.f37628d);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8149g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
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
            m14745b(c18078d.f58213b, c18078d.f58215d, c25613qMo31819i, 0);
            C0953M.m1662c(C5589f1.m8208s(aVar, C10251l.f37630f), c25613qMo31819i);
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
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25665X c25665xM24823d = ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36260n.m24823d(c25613qMo31819i);
            C25519E1 c25519e2 = C5068n.f17225d;
            C23995S5.m30325b(c18078d.f58213b, null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, c25665xM24823d, c25613qMo31819i, 0, 24960, 110586);
            c25613qMo31819i.mo31810P(1007845048);
            String str = c18078d.f58214c;
            if (str != null && str.length() != 0) {
                C23995S5.m30325b("@".concat(str), null, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36266t.m24823d(c25613qMo31819i), c25613qMo31819i, 0, 24960, 110586);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            float f10 = C10251l.f37631g;
            C0953M.m1662c(C5589f1.m8208s(aVar, f10), c25613qMo31819i);
            m14744a(R.drawable.ic_actionsheet_check, C10251l.f37633i, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36199i, C4303q.m6520s(c25613qMo31819i, R.string.social_profile_follow_request_action_approve), interfaceC21222a, c25613qMo31819i, ((i11 << 9) & 57344) | 54);
            C0953M.m1662c(C5589f1.m8208s(aVar, f10), c25613qMo31819i);
            interfaceC21222a3 = interfaceC21222a2;
            m14744a(R.drawable.ic_social_card_close, C10251l.f37634j, ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36198h, C4303q.m6520s(c25613qMo31819i, R.string.social_profile_follow_request_action_decline), interfaceC21222a3, c25613qMo31819i, ((i11 << 6) & 57344) | 54);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(interfaceC21222a, interfaceC21222a3, i10) { // from class: cb.k0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f37620b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21222a f37621c;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21222a interfaceC21222a4 = this.f37620b;
                    InterfaceC21222a interfaceC21222a5 = this.f37621c;
                    C10258n0.m14746c(this.f37619a, interfaceC21222a4, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m14747d(final boolean z10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC21222a<Unit> interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i10) {
        final InterfaceC21222a<Unit> interfaceC21222a3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1133916377);
        int i11 = (c25613qMo31819i.mo31813c(z10) ? 4 : 2) | i10 | (c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16);
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128;
        }
        if ((i11 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            interfaceC21222a3 = interfaceC21222a2;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f);
            WeakHashMap<View, C5640w1> weakHashMap = C5640w1.f19107x;
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8195f(C5646y1.m8249c(interfaceC4280iM8194e, C5640w1.a.m8242c(c25613qMo31819i).f19113f), C10251l.f37625a), C10251l.f37626b, 0.0f, 2);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8150h, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            C6066i.m8408a(C10230e.f37546a, interfaceC21222a, false, 0L, c25613qMo31819i, (i11 & 112) | 6, 12);
            c25613qMo31819i.mo31810P(1477080664);
            if (z10) {
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C5605l.m8222a(new C5642x0(1.0f, true), c25613qMo31819i, 0);
                interfaceC21222a3 = interfaceC21222a2;
                C6087l.m8426a(C4303q.m6520s(c25613qMo31819i, R.string.social_profile_follow_request_action_approve_all), interfaceC21222a3, null, false, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, null, c25613qMo31819i, (i11 >> 3) & 112);
                c25613qMo31819i = c25613qMo31819i;
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: cb.j0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a4 = interfaceC21222a;
                    InterfaceC21222a interfaceC21222a5 = interfaceC21222a3;
                    C10258n0.m14747d(z10, interfaceC21222a4, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m14748e(final AbstractC15303b uiState, final InterfaceC21222a<Unit> onBack, final InterfaceC21233l<? super String, Unit> onApprove, final InterfaceC21233l<? super String, Unit> onDecline, final InterfaceC21222a<Unit> onApproveAll, InterfaceC25604n interfaceC25604n, final int i10) {
        boolean z10;
        C19981l.m26525g(uiState, "uiState");
        C19981l.m26525g(onBack, "onBack");
        C19981l.m26525g(onApprove, "onApprove");
        C19981l.m26525g(onDecline, "onDecline");
        C19981l.m26525g(onApproveAll, "onApproveAll");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(978117519);
        int i11 = i10 | (c25613qMo31819i.mo31809O(uiState) ? 4 : 2) | (c25613qMo31819i.mo31797C(onBack) ? 32 : 16) | (c25613qMo31819i.mo31797C(onApprove) ? 256 : 128) | (c25613qMo31819i.mo31797C(onDecline) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(onApproveAll) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ);
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(C5589f1.m8193d(aVar, 1.0f), C23396a.m29690a(c25613qMo31819i, R.color.background_color), C6981a0.f23513a);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5647zM8244a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
            boolean z11 = uiState instanceof AbstractC15303b.d;
            m14747d(z11, onBack, onApproveAll, c25613qMo31819i, (i11 & 112) | ((i11 >> 6) & 896));
            if (uiState instanceof AbstractC15303b.c) {
                c25613qMo31819i.mo31810P(-1519414230);
                InterfaceC4280i interfaceC4280iM8193d = C5589f1.m8193d(aVar, 1.0f);
                InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8193d, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                z10 = true;
                C24218w3.m30442a(null, ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J, 0.0f, 0L, 0, 0.0f, c25613qMo31819i, 0, 61);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            } else if (z11) {
                c25613qMo31819i.mo31810P(-1519136098);
                InterfaceC4280i interfaceC4280iM8193d2 = C5589f1.m8193d(aVar, 1.0f);
                float f10 = C10251l.f37625a;
                C5559T0 c5559t0M8143a = C5550O0.m8143a(0.0f, 1);
                c25613qMo31819i.mo31810P(-1850113336);
                boolean z12 = ((i11 & 896) == 256) | ((i11 & 14) == 4) | ((i11 & 7168) == 2048);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new InterfaceC21233l() { // from class: cb.h0
                        @Override // p803oi.InterfaceC21233l
                        public final Object invoke(Object obj) {
                            InterfaceC6502E LazyColumn = (InterfaceC6502E) obj;
                            C19981l.m26525g(LazyColumn, "$this$LazyColumn");
                            List<C18078d> list = ((AbstractC15303b.d) uiState).f51884a;
                            LazyColumn.mo8745b(list.size(), new C10258n0.c(new C2097b1(3), list), new C10258n0.d(list), new C1852h(802480018, new C10258n0.e(list, onApprove, onDecline), true));
                            return Unit.f64582a;
                        }
                    };
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                z10 = true;
                C6517c.m8768a(interfaceC4280iM8193d2, null, c5559t0M8143a, null, null, null, false, null, (InterfaceC21233l) objMo31795A, c25613qMo31819i, C13449BR.showMoreOptionsButton, 506);
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            } else {
                z10 = true;
                if (!(uiState instanceof AbstractC15303b.a) && !(uiState instanceof AbstractC15303b.b)) {
                    throw C2444A.m3845a(-1850129798, c25613qMo31819i, false);
                }
                c25613qMo31819i.mo31810P(-1518479549);
                C5605l.m8222a(C5589f1.m8193d(aVar, 1.0f), c25613qMo31819i, 6);
                c25613qMo31819i.m31917Y(false);
            }
            c25613qMo31819i.m31917Y(z10);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(onBack, onApprove, onDecline, onApproveAll, i10) { // from class: cb.i0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ InterfaceC21222a f37592b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC21233l f37593c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21233l f37594d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21222a f37595e;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC21233l interfaceC21233l = this.f37594d;
                    InterfaceC21222a interfaceC21222a = this.f37595e;
                    C10258n0.m14748e(this.f37591a, this.f37592b, this.f37593c, interfaceC21233l, interfaceC21222a, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
