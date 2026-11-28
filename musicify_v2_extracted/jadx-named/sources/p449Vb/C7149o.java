package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p064Ck.C0695i0;
import p089E1.C0953M;
import p149Gj.C1708A;
import p151H0.C1852h;
import p151H0.C1853i;
import p195J3.C2444A;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2942A0;
import p212K.C2980U;
import p212K.C3058w;
import p228Kf.C3300f;
import p279N5.C3862Q;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5054I;
import p368Rb.C5055a;
import p368Rb.C5064j;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5559T0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p377S.InterfaceC5577b1;
import p389Sb.C5866G1;
import p389Sb.C6072i5;
import p397T.C6218a;
import p438V0.C6981a0;
import p438V0.C7010r;
import p438V0.C7017y;
import p488Xb.C7782f;
import p539a0.C8364g;
import p539a0.C8365h;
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
import p803oi.InterfaceC21238q;
import p888u1.C23398c;
import p888u1.C23401f;
import p902ui.C23539j;
import p920w0.C23871B;
import p920w0.C23878C;
import p920w0.C23941L;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p920w0.C24218w3;
import p921w1.C24271l;
import p921w1.C24281v;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7149o {

    /* JADX INFO: renamed from: Vb.o$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5577b1, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ long f24330a;

        public a(long j10) {
            this.f24330a = j10;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5577b1 interfaceC5577b1, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC5577b1 Button = interfaceC5577b1;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(Button, "$this$Button");
            if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                C2942A0.m4779a(C23398c.m29691a(R.drawable.actionitem_add_button, interfaceC25604n2, 6), C4303q.m6520s(interfaceC25604n2, R.string.add_to_library), null, null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(this.f24330a, 5), interfaceC25604n2, 24584, 44);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: Vb.o$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC21238q<InterfaceC4280i, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C7157s f24331a;

        public b(C7157s c7157s) {
            this.f24331a = c7157s;
        }

        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, Integer num) {
            InterfaceC4280i it = interfaceC4280i;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(it, "it");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(it) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                long jM7355f = C5055a.m7355f(interfaceC25604n2);
                long jM7357h = C5055a.m7357h(0L, interfaceC25604n2, 1);
                float f10 = C7151p.f24350h;
                float f11 = 0;
                interfaceC25604n2.mo31810P(1342999618);
                C7157s c7157s = this.f24331a;
                boolean zMo31797C = interfaceC25604n2.mo31797C(c7157s);
                Object objMo31795A = interfaceC25604n2.mo31795A();
                if (zMo31797C || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C3862Q(c7157s, 2);
                    interfaceC25604n2.mo31830t(objMo31795A);
                }
                interfaceC25604n2.mo31804J();
                C24218w3.m30443b((InterfaceC21222a) objMo31795A, it, jM7355f, f10, jM7357h, 1, f11, interfaceC25604n2, ((iIntValue << 3) & 112) | 1575936, 0);
            }
            return Unit.f64582a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m9635a(final String str, final InterfaceC4280i interfaceC4280i, final String str2, final float f10, final boolean z10, final boolean z11, final int i10, final C7017y c7017y, final String str3, final String str4, C6072i5 c6072i5, final InterfaceC21222a interfaceC21222a, final InterfaceC21222a interfaceC21222a2, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.d dVar;
        C20956E.a aVar;
        float f11;
        int i16;
        C6072i5 c6072i6 = c6072i5;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-2076524543);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i13 |= c25613qMo31819i.mo31814d(f10) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i13 |= c25613qMo31819i.mo31813c(z11) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i11 & 1572864) == 0) {
            i14 = i13 | (c25613qMo31819i.mo31815e(i10) ? 1048576 : 524288);
        } else {
            i14 = i13;
        }
        if ((i11 & 12582912) == 0) {
            i14 |= c25613qMo31819i.mo31809O(c7017y) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= c25613qMo31819i.mo31809O(str3) ? 67108864 : 33554432;
        }
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i14 |= c25613qMo31819i.mo31809O(str4) ? 536870912 : 268435456;
        }
        int i17 = i14;
        if ((i12 & 6) == 0) {
            i15 = i12 | (c25613qMo31819i.mo31809O(c6072i6) ? 4 : 2);
        } else {
            i15 = i12;
        }
        if ((i12 & 48) == 0) {
            i15 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 32 : 16;
        }
        if ((i12 & C13449BR.showDescription) == 0) {
            i15 |= c25613qMo31819i.mo31797C(interfaceC21222a2) ? 256 : 128;
        }
        int i18 = i15;
        if ((306783379 & i17) == 306783378 && (i18 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            boolean zM7348d = C5054I.m7348d(c25613qMo31819i);
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C4276e.b bVar2 = InterfaceC4274c.a.f14530k;
            C5584e.k kVar = C5584e.f18972a;
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(kVar, bVar2, c25613qMo31819i, 48);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8194e, c25613qMo31819i);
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
            InterfaceC21000g.a.b bVar3 = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar3);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (z10) {
                c25613qMo31819i.mo31810P(67734966);
                InterfaceC4280i interfaceC4280iM8208s = C5589f1.m8208s(aVar3, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b);
                C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(kVar, InterfaceC4274c.a.f14529j, c25613qMo31819i, 0);
                int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8208s, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c5574a1M8172a2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar3, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c2, dVar2, c25613qMo31819i);
                f11 = 1.0f;
                if (1.0f <= 0.0d) {
                    C6218a.m8500a("invalid weight; must be greater than zero");
                }
                C0953M.m1662c(new C5642x0(1.0f > Float.MAX_VALUE ? Float.MAX_VALUE : 1.0f, true), c25613qMo31819i);
                bVar = bVar3;
                dVar = dVar2;
                aVar = aVar2;
                C23984R1.m30322c(C23401f.m29694b(R.drawable.list_item_favorite_icon, c25613qMo31819i, 54), C4303q.m6520s(c25613qMo31819i, R.string.favorite_button), null, C5055a.m7354e(c25613qMo31819i), c25613qMo31819i, 0, 4);
                c25613qMo31819i.m31917Y(true);
                c25613qMo31819i.m31917Y(false);
            } else {
                bVar = bVar3;
                dVar = dVar2;
                aVar = aVar2;
                f11 = 1.0f;
                c25613qMo31819i.mo31810P(68168780);
                C0953M.m1662c(C5589f1.m8208s(aVar3, ((C9927l) c25613qMo31819i.mo31835y(C5068n.f17224c)).f36370b), c25613qMo31819i);
                c25613qMo31819i.m31917Y(false);
            }
            float f12 = C7151p.f24343a;
            C5866G1.m8330a(C5589f1.m8209t(C5589f1.m8195f(aVar3, f12), 0.0f, f12, 1), str2, null, f10, ((C9921f) c25613qMo31819i.mo31835y(C5068n.f17227f)).f36232h, false, null, c7017y, null, null, i10, null, c25613qMo31819i, ((i17 >> 3) & 112) | 6 | (i17 & 7168) | (29360128 & i17), (i17 >> 18) & 14, 2916);
            C25613q c25613q = c25613qMo31819i;
            C0953M.m1662c(C5589f1.m8208s(aVar3, C7151p.f24344b), c25613q);
            if (f11 <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            C5642x0 c5642x0 = new C5642x0(f11 > Float.MAX_VALUE ? Float.MAX_VALUE : f11, true);
            C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18976e, InterfaceC4274c.a.f14532m, c25613q, 6);
            int iHashCode3 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(c5642x0, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q);
            C2533x.m4044f(iHashCode3, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q);
            c25613q.mo31810P(597253245);
            if (str3 == null || C1708A.m2860Q(str3)) {
                i16 = i17;
            } else {
                i16 = i17;
                C23995S5.m30325b(str3, null, C5055a.m7356g(0L, c25613q, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 1, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36238B.m24823d(c25613q), c25613q, (i17 >> 24) & 14, 24960, 110586);
                c25613q = c25613q;
            }
            c25613q.m31917Y(false);
            C25519E1 c25519e1 = C5068n.f17226e;
            C25613q c25613q2 = c25613q;
            C7782f.m10248a(null, str, ((C9922g) c25613q.mo31835y(c25519e1)).f36267u.m24823d(c25613q), 2, 0, C5055a.m7355f(c25613q2), C5055a.m7354e(c25613q2), C5055a.m7353d(c25613q2), false, z11, null, c25613q2, ((i16 << 3) & 112) | 3072 | ((i16 << 12) & 1879048192), 1297);
            c25613qMo31819i = c25613q2;
            c25613qMo31819i.mo31810P(597277611);
            if (str4 != null && !C1708A.m2860Q(str4)) {
                C23995S5.m30325b(str4, null, C5055a.m7356g(0L, c25613qMo31819i, 1), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((C9922g) c25613qMo31819i.mo31835y(c25519e1)).f36269w.m24823d(c25613qMo31819i), c25613qMo31819i, (i16 >> 27) & 14, 24960, 110586);
                c25613qMo31819i = c25613qMo31819i;
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(597289228);
            if (c6072i5 == null || !zM7348d) {
                c6072i6 = c6072i5;
            } else {
                c6072i6 = c6072i5;
                m9638d(c6072i6.f20475a.mo31950p(), interfaceC21222a, C5550O0.m8152j(aVar3, 0.0f, C7151p.f24346d, 0.0f, 0.0f, 13), c6072i6.f20476b.mo31756a(), interfaceC21222a2, c25613qMo31819i, (r17 & 112) | C13449BR.showDescription | ((i18 << 6) & 57344), 0);
            }
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.m31917Y(true);
            C0953M.m1662c(C5589f1.m8208s(aVar3, C7151p.f24345c), c25613qMo31819i);
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            final C6072i5 c6072i7 = c6072i6;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.j
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int iM16738m2 = C13017o.m16738m(i12);
                    String str5 = str;
                    InterfaceC21222a interfaceC21222a3 = interfaceC21222a;
                    InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                    C7149o.m9635a(str5, interfaceC4280i, str2, f10, z10, z11, i10, c7017y, str3, str4, c6072i7, interfaceC21222a3, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x003e  */
    /* JADX WARN: Code duplicated, block: B:25:0x0043  */
    /* JADX WARN: Code duplicated, block: B:27:0x0047  */
    /* JADX WARN: Code duplicated, block: B:29:0x004f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0052  */
    /* JADX WARN: Code duplicated, block: B:34:0x005b  */
    /* JADX WARN: Code duplicated, block: B:38:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:41:0x006f  */
    /* JADX WARN: Code duplicated, block: B:44:0x0074  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:51:0x009d  */
    /* JADX WARN: Code duplicated, block: B:52:0x009f  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    public static final void m9636b(final InterfaceC4280i interfaceC4280i, boolean z10, InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z11;
        int i13;
        InterfaceC21222a<Unit> interfaceC21222a2;
        int i14;
        boolean z12;
        InterfaceC21222a<Unit> interfaceC21222a3;
        long jM7355f;
        long j10;
        final InterfaceC21222a<Unit> interfaceC21222a4;
        final boolean z13;
        Object objMo31795A;
        C25550S0 c25550s0M31919a0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2022241718);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i15 = i11 & 2;
        if (i15 == 0) {
            if ((i10 & 48) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 != 0) {
                if ((i10 & C13449BR.showDescription) == 0) {
                    interfaceC21222a2 = interfaceC21222a;
                    if (c25613qMo31819i.mo31797C(interfaceC21222a2)) {
                        i14 = 256;
                    } else {
                        i14 = 128;
                    }
                    i12 |= i14;
                }
                if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146 || !c25613qMo31819i.mo31820j()) {
                    if (i15 != 0) {
                        z12 = true;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        c25613qMo31819i.mo31810P(-1775027710);
                        objMo31795A = c25613qMo31819i.mo31795A();
                        if (objMo31795A == InterfaceC25604n.a.f87992a) {
                            objMo31795A = new C5064j(2);
                            c25613qMo31819i.mo31830t(objMo31795A);
                        }
                        interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                        c25613qMo31819i.m31917Y(false);
                    } else {
                        interfaceC21222a3 = interfaceC21222a2;
                    }
                    jM7355f = C5055a.m7355f(c25613qMo31819i);
                    c25613qMo31819i.mo31810P(-1775025653);
                    if (z12) {
                        j10 = jM7355f;
                    } else {
                        j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
                    C8364g c8364g = C8365h.f29043a;
                    C5559T0 c5559t0 = C23878C.f79777a;
                    long jM9469b = C7017y.m9469b(jM7355f, 0.1f);
                    C25519E1 c25519e1 = C5068n.f17225d;
                    InterfaceC21222a<Unit> interfaceC21222a5 = interfaceC21222a3;
                    long j11 = j10;
                    C23871B c23871bM30270a = C23878C.m30270a(jM9469b, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e1)).f36163C, c25613qMo31819i, 0);
                    float f10 = 1;
                    boolean z14 = z12;
                    C23941L.m30292a(interfaceC21222a5, interfaceC4280iM8203n, z14, c8364g, c23871bM30270a, null, null, new C5559T0(f10, f10, f10, f10), null, C1853i.m3073c(-1316677210, true, new a(j11), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
                    c25613qMo31819i = c25613qMo31819i;
                    interfaceC21222a4 = interfaceC21222a5;
                    z13 = z14;
                } else {
                    c25613qMo31819i.mo31803I();
                    z13 = z11;
                    interfaceC21222a4 = interfaceC21222a2;
                }
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.n
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC21222a interfaceC21222a6 = interfaceC21222a4;
                            C7149o.m9636b(interfaceC4280i, z13, interfaceC21222a6, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= C13449BR.showDescription;
            interfaceC21222a2 = interfaceC21222a;
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c25613qMo31819i.mo31810P(-1775027710);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C5064j(2);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                jM7355f = C5055a.m7355f(c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1775025653);
                if (z12) {
                    j10 = jM7355f;
                } else {
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
                C8364g c8364g2 = C8365h.f29043a;
                C5559T0 c5559t1 = C23878C.f79777a;
                long jM9469b2 = C7017y.m9469b(jM7355f, 0.1f);
                C25519E1 c25519e2 = C5068n.f17225d;
                InterfaceC21222a<Unit> interfaceC21222a6 = interfaceC21222a3;
                long j12 = j10;
                C23871B c23871bM30270a2 = C23878C.m30270a(jM9469b2, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e2)).f36163C, c25613qMo31819i, 0);
                float f11 = 1;
                boolean z15 = z12;
                C23941L.m30292a(interfaceC21222a6, interfaceC4280iM8203n2, z15, c8364g2, c23871bM30270a2, null, null, new C5559T0(f11, f11, f11, f11), null, C1853i.m3073c(-1316677210, true, new a(j12), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
                c25613qMo31819i = c25613qMo31819i;
                interfaceC21222a4 = interfaceC21222a6;
                z13 = z15;
            } else {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c25613qMo31819i.mo31810P(-1775027710);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C5064j(2);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                jM7355f = C5055a.m7355f(c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1775025653);
                if (z12) {
                    j10 = jM7355f;
                } else {
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8203n3 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
                C8364g c8364g3 = C8365h.f29043a;
                C5559T0 c5559t2 = C23878C.f79777a;
                long jM9469b3 = C7017y.m9469b(jM7355f, 0.1f);
                C25519E1 c25519e3 = C5068n.f17225d;
                InterfaceC21222a<Unit> interfaceC21222a7 = interfaceC21222a3;
                long j13 = j10;
                C23871B c23871bM30270a3 = C23878C.m30270a(jM9469b3, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e3)).f36163C, c25613qMo31819i, 0);
                float f12 = 1;
                boolean z16 = z12;
                C23941L.m30292a(interfaceC21222a7, interfaceC4280iM8203n3, z16, c8364g3, c23871bM30270a3, null, null, new C5559T0(f12, f12, f12, f12), null, C1853i.m3073c(-1316677210, true, new a(j13), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
                c25613qMo31819i = c25613qMo31819i;
                interfaceC21222a4 = interfaceC21222a7;
                z13 = z16;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a interfaceC21222a8 = interfaceC21222a4;
                        C7149o.m9636b(interfaceC4280i, z13, interfaceC21222a8, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 48;
        z11 = z10;
        i13 = i11 & 4;
        if (i13 != 0) {
            if ((i10 & C13449BR.showDescription) == 0) {
                interfaceC21222a2 = interfaceC21222a;
                if (c25613qMo31819i.mo31797C(interfaceC21222a2)) {
                    i14 = 256;
                } else {
                    i14 = 128;
                }
                i12 |= i14;
            }
            if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c25613qMo31819i.mo31810P(-1775027710);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C5064j(2);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                jM7355f = C5055a.m7355f(c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1775025653);
                if (z12) {
                    j10 = jM7355f;
                } else {
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8203n4 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
                C8364g c8364g4 = C8365h.f29043a;
                C5559T0 c5559t3 = C23878C.f79777a;
                long jM9469b4 = C7017y.m9469b(jM7355f, 0.1f);
                C25519E1 c25519e4 = C5068n.f17225d;
                InterfaceC21222a<Unit> interfaceC21222a8 = interfaceC21222a3;
                long j14 = j10;
                C23871B c23871bM30270a4 = C23878C.m30270a(jM9469b4, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e4)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e4)).f36163C, c25613qMo31819i, 0);
                float f13 = 1;
                boolean z17 = z12;
                C23941L.m30292a(interfaceC21222a8, interfaceC4280iM8203n4, z17, c8364g4, c23871bM30270a4, null, null, new C5559T0(f13, f13, f13, f13), null, C1853i.m3073c(-1316677210, true, new a(j14), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
                c25613qMo31819i = c25613qMo31819i;
                interfaceC21222a4 = interfaceC21222a8;
                z13 = z17;
            } else {
                if (i15 != 0) {
                    z12 = true;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    c25613qMo31819i.mo31810P(-1775027710);
                    objMo31795A = c25613qMo31819i.mo31795A();
                    if (objMo31795A == InterfaceC25604n.a.f87992a) {
                        objMo31795A = new C5064j(2);
                        c25613qMo31819i.mo31830t(objMo31795A);
                    }
                    interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                    c25613qMo31819i.m31917Y(false);
                } else {
                    interfaceC21222a3 = interfaceC21222a2;
                }
                jM7355f = C5055a.m7355f(c25613qMo31819i);
                c25613qMo31819i.mo31810P(-1775025653);
                if (z12) {
                    j10 = jM7355f;
                } else {
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM8203n5 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
                C8364g c8364g5 = C8365h.f29043a;
                C5559T0 c5559t4 = C23878C.f79777a;
                long jM9469b5 = C7017y.m9469b(jM7355f, 0.1f);
                C25519E1 c25519e5 = C5068n.f17225d;
                InterfaceC21222a<Unit> interfaceC21222a9 = interfaceC21222a3;
                long j15 = j10;
                C23871B c23871bM30270a5 = C23878C.m30270a(jM9469b5, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e5)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e5)).f36163C, c25613qMo31819i, 0);
                float f14 = 1;
                boolean z18 = z12;
                C23941L.m30292a(interfaceC21222a9, interfaceC4280iM8203n5, z18, c8364g5, c23871bM30270a5, null, null, new C5559T0(f14, f14, f14, f14), null, C1853i.m3073c(-1316677210, true, new a(j15), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
                c25613qMo31819i = c25613qMo31819i;
                interfaceC21222a4 = interfaceC21222a9;
                z13 = z18;
            }
            c25550s0M31919a0 = c25613qMo31819i.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.n
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21222a interfaceC21222a10 = interfaceC21222a4;
                        C7149o.m9636b(interfaceC4280i, z13, interfaceC21222a10, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= C13449BR.showDescription;
        interfaceC21222a2 = interfaceC21222a;
        if ((i12 & C13449BR.forceLyricsButtonEnabled) == 146) {
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                c25613qMo31819i.mo31810P(-1775027710);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5064j(2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            jM7355f = C5055a.m7355f(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1775025653);
            if (z12) {
                j10 = jM7355f;
            } else {
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8203n6 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
            C8364g c8364g6 = C8365h.f29043a;
            C5559T0 c5559t5 = C23878C.f79777a;
            long jM9469b6 = C7017y.m9469b(jM7355f, 0.1f);
            C25519E1 c25519e6 = C5068n.f17225d;
            InterfaceC21222a<Unit> interfaceC21222a10 = interfaceC21222a3;
            long j16 = j10;
            C23871B c23871bM30270a6 = C23878C.m30270a(jM9469b6, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e6)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e6)).f36163C, c25613qMo31819i, 0);
            float f15 = 1;
            boolean z19 = z12;
            C23941L.m30292a(interfaceC21222a10, interfaceC4280iM8203n6, z19, c8364g6, c23871bM30270a6, null, null, new C5559T0(f15, f15, f15, f15), null, C1853i.m3073c(-1316677210, true, new a(j16), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
            c25613qMo31819i = c25613qMo31819i;
            interfaceC21222a4 = interfaceC21222a10;
            z13 = z19;
        } else {
            if (i15 != 0) {
                z12 = true;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                c25613qMo31819i.mo31810P(-1775027710);
                objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C5064j(2);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                interfaceC21222a3 = (InterfaceC21222a) objMo31795A;
                c25613qMo31819i.m31917Y(false);
            } else {
                interfaceC21222a3 = interfaceC21222a2;
            }
            jM7355f = C5055a.m7355f(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-1775025653);
            if (z12) {
                j10 = jM7355f;
            } else {
                j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36163C;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8203n7 = C5589f1.m8203n(interfaceC4280i, C7151p.f24347e);
            C8364g c8364g7 = C8365h.f29043a;
            C5559T0 c5559t6 = C23878C.f79777a;
            long jM9469b7 = C7017y.m9469b(jM7355f, 0.1f);
            C25519E1 c25519e7 = C5068n.f17225d;
            InterfaceC21222a<Unit> interfaceC21222a11 = interfaceC21222a3;
            long j17 = j10;
            C23871B c23871bM30270a7 = C23878C.m30270a(jM9469b7, jM7355f, C7017y.m9469b(((C9916a) c25613qMo31819i.mo31835y(c25519e7)).f36163C, 0.1f), ((C9916a) c25613qMo31819i.mo31835y(c25519e7)).f36163C, c25613qMo31819i, 0);
            float f16 = 1;
            boolean z110 = z12;
            C23941L.m30292a(interfaceC21222a11, interfaceC4280iM8203n7, z110, c8364g7, c23871bM30270a7, null, null, new C5559T0(f16, f16, f16, f16), null, C1853i.m3073c(-1316677210, true, new a(j17), c25613qMo31819i), c25613qMo31819i, ((i12 >> 6) & 14) | 817889280 | ((i12 << 3) & 896), C13449BR.reaction);
            c25613qMo31819i = c25613qMo31819i;
            interfaceC21222a4 = interfaceC21222a11;
            z13 = z110;
        }
        c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.n
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21222a interfaceC21222a12 = interfaceC21222a4;
                    C7149o.m9636b(interfaceC4280i, z13, interfaceC21222a12, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m9637c(final InterfaceC4280i interfaceC4280i, final String str, final InterfaceC21222a interfaceC21222a, final C1852h c1852h, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        InterfaceC25604n.a.C26305a c26305a;
        boolean z10;
        InterfaceC4280i interfaceC4280iM4800b;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1467297676);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31797C(interfaceC21222a) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31797C(c1852h) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        int i12 = i11;
        if ((i12 & 1171) == 1170 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            long jM7355f = C5055a.m7355f(c25613qMo31819i);
            c25613qMo31819i.mo31810P(-789046794);
            InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
            InterfaceC4280i.a aVar = InterfaceC4280i.a.f14547a;
            if (interfaceC21222a != null) {
                c25613qMo31819i.mo31810P(-789043338);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (objMo31795A == c26305a2) {
                    objMo31795A = C2505j.m3997c(c25613qMo31819i);
                }
                c25613qMo31819i.m31917Y(false);
                z10 = false;
                c26305a = c26305a2;
                interfaceC4280iM4800b = C2980U.m4800b(aVar, (InterfaceC4709k) objMo31795A, null, false, new C24271l(0), interfaceC21222a, 12);
            } else {
                c26305a = c26305a2;
                z10 = false;
                interfaceC4280iM4800b = aVar;
            }
            c25613qMo31819i.m31917Y(z10);
            InterfaceC4280i interfaceC4280iMo6436d1 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(interfaceC4280i, C7151p.f24347e), C8365h.f29043a), C7017y.m9469b(jM7355f, 0.1f), C6981a0.f23513a).mo6436d1(interfaceC4280iM4800b);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, z10);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613qMo31819i);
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
            InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(aVar, C7151p.f24349g);
            c25613qMo31819i.mo31810P(-1173249742);
            boolean z11 = (i12 & 112) == 32 ? true : z10;
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (z11 || objMo31795A2 == c26305a) {
                objMo31795A2 = new C0695i0(str, 1);
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            c25613qMo31819i.m31917Y(z10);
            c1852h.invoke(C24281v.m30493b(interfaceC4280iM8203n, z10, (InterfaceC21233l) objMo31795A2), c25613qMo31819i, Integer.valueOf((i12 >> 6) & 112));
            c25613qMo31819i.m31917Y(true);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.m
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    C1852h c1852h2 = c1852h;
                    C7149o.m9637c(interfaceC4280i, str, interfaceC21222a, c1852h2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:104:0x020a  */
    /* JADX WARN: Code duplicated, block: B:105:0x020e  */
    /* JADX WARN: Code duplicated, block: B:107:0x0259  */
    /* JADX WARN: Code duplicated, block: B:109:0x025d  */
    /* JADX WARN: Code duplicated, block: B:110:0x029f  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:116:0x02ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x02de  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    /* JADX WARN: Code duplicated, block: B:39:0x006f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0072  */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:49:0x008c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:55:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00b4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:63:0x00b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:66:0x00be  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:76:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:77:0x010c  */
    /* JADX WARN: Code duplicated, block: B:78:0x010f  */
    /* JADX WARN: Code duplicated, block: B:79:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0125  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134  */
    /* JADX WARN: Code duplicated, block: B:86:0x0140  */
    /* JADX WARN: Code duplicated, block: B:88:0x0145  */
    /* JADX WARN: Code duplicated, block: B:89:0x0165  */
    /* JADX WARN: Code duplicated, block: B:91:0x016a  */
    /* JADX WARN: Code duplicated, block: B:93:0x0184  */
    /* JADX WARN: Code duplicated, block: B:95:0x0189  */
    /* JADX WARN: Code duplicated, block: B:97:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:99:0x01ae  */
    /* JADX INFO: renamed from: d */
    public static final void m9638d(final int i10, final InterfaceC21222a<Unit> onClick, InterfaceC4280i interfaceC4280i, final float f10, final InterfaceC21222a<Unit> interfaceC21222a, InterfaceC25604n interfaceC25604n, final int i11, final int i12) {
        int i13;
        InterfaceC4280i interfaceC4280i2;
        InterfaceC21222a<Unit> interfaceC21222a2;
        int i14;
        int i15;
        InterfaceC4280i.a aVar;
        Object c7165w;
        InterfaceC4280i interfaceC4280i3;
        C25613q c25613q;
        InterfaceC4280i interfaceC4280i4;
        InterfaceC4280i interfaceC4280i5;
        C7165w c7165w2;
        InterfaceC4280i interfaceC4280iM4800b;
        C20956E.a aVar2;
        Object objMo31795A;
        final InterfaceC4280i interfaceC4280i6;
        C25550S0 c25550s0M31919a0;
        C25550S0 c25550s0M31919a1;
        int i16;
        int i17;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1867043083);
        if ((i11 & 6) == 0) {
            i13 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onClick) ? 32 : 16;
        }
        int i18 = i12 & 4;
        if (i18 == 0) {
            if ((i11 & C13449BR.showDescription) == 0) {
                interfaceC4280i2 = interfaceC4280i;
                i13 |= c25613qMo31819i.mo31809O(interfaceC4280i2) ? 256 : 128;
            }
            if ((i11 & 3072) == 0) {
                if (c25613qMo31819i.mo31814d(f10)) {
                    i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
                } else {
                    i17 = 1024;
                }
                i13 |= i17;
            }
            if ((i11 & 24576) == 0) {
                interfaceC21222a2 = interfaceC21222a;
                if (c25613qMo31819i.mo31797C(interfaceC21222a2)) {
                    i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i13 |= i16;
            } else {
                interfaceC21222a2 = interfaceC21222a;
            }
            if ((i13 & 9363) == 9362 || !c25613qMo31819i.mo31820j()) {
                c25613qMo31819i.m31941z0();
                i14 = i11 & 1;
                i15 = i13;
                aVar = InterfaceC4280i.a.f14547a;
                if (i14 == 0 && !c25613qMo31819i.m31925g0()) {
                    c25613qMo31819i.mo31803I();
                } else if (i18 != 0) {
                    interfaceC4280i2 = aVar;
                }
                c25613qMo31819i.m31918Z();
                if (i10 == 0) {
                    c7165w = C7155r.f24360a;
                } else if (i10 == 1) {
                    c7165w = new C7165w(R.drawable.ic_navbar_platter_download, R.string.download, true);
                } else if (i10 != 2) {
                    if (i10 == 3) {
                        c7165w = new C7165w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                    } else if (i10 == 4) {
                        c7165w = C7163v.f24378a;
                    } else if (i10 == 6) {
                        c7165w = C7159t.f24373a;
                    } else if (i10 == 8) {
                        c7165w = new C7165w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                    } else if (i10 != 9) {
                        c7165w = C7161u.f24377a;
                    } else {
                        c7165w = new C7165w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                    }
                } else if (f10 >= 0.0f) {
                    c7165w = new C7157s(C23539j.m29859g(f10, 0.0f, 1.0f));
                } else {
                    c7165w = C7163v.f24378a;
                }
                if (c7165w instanceof C7161u) {
                    c25613qMo31819i.mo31810P(515100690);
                    c25613qMo31819i.m31917Y(false);
                    c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        final InterfaceC4280i interfaceC4280i7 = interfaceC4280i2;
                        final InterfaceC21222a<Unit> interfaceC21222a3 = interfaceC21222a2;
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.k
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i11 | 1);
                                InterfaceC21222a interfaceC21222a4 = interfaceC21222a3;
                                C7149o.m9638d(i10, onClick, interfaceC4280i7, f10, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m, i12);
                                return Unit.f64582a;
                            }
                        };
                        return;
                    }
                    return;
                }
                interfaceC4280i3 = interfaceC4280i2;
                if (c7165w instanceof C7155r) {
                    c25613qMo31819i.mo31810P(515158505);
                    c25613q = c25613qMo31819i;
                    m9636b(interfaceC4280i3, false, onClick, c25613q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                    interfaceC4280i5 = interfaceC4280i3;
                    c25613q.m31917Y(false);
                } else {
                    c25613q = c25613qMo31819i;
                    if (c7165w instanceof C7159t) {
                        c25613q.mo31810P(515286411);
                        m9636b(interfaceC4280i3, false, null, c25613q, ((i15 >> 6) & 14) | 48, 4);
                        interfaceC4280i4 = interfaceC4280i3;
                        c25613q.m31917Y(false);
                    } else {
                        interfaceC4280i4 = interfaceC4280i3;
                        if (c7165w instanceof C7165w) {
                            c25613q.mo31810P(515448851);
                            long jM7355f = C5055a.m7355f(c25613q);
                            c25613q.mo31810P(847913090);
                            c7165w2 = (C7165w) c7165w;
                            if (c7165w2.f24382c) {
                                c25613q.mo31810P(847917521);
                                objMo31795A = c25613q.mo31795A();
                                if (objMo31795A == InterfaceC25604n.a.f87992a) {
                                    objMo31795A = C2505j.m3997c(c25613q);
                                }
                                c25613q.m31917Y(false);
                                interfaceC4280iM4800b = C2980U.m4800b(aVar, (InterfaceC4709k) objMo31795A, null, false, new C24271l(0), onClick, 12);
                            } else {
                                interfaceC4280iM4800b = aVar;
                            }
                            c25613q.m31917Y(false);
                            InterfaceC4280i interfaceC4280iMo6436d1 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(interfaceC4280i4, C7151p.f24347e), C8365h.f29043a), C7017y.m9469b(jM7355f, 0.1f), C6981a0.f23513a).mo6436d1(interfaceC4280iM4800b);
                            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                            int iHashCode = Long.hashCode(c25613q.f88053T);
                            InterfaceC25533J0 interfaceC25533J0M31912T = c25613q.m31912T();
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iMo6436d1, c25613q);
                            InterfaceC21000g.f68439I.getClass();
                            aVar2 = InterfaceC21000g.a.f68441b;
                            c25613q.mo31801G();
                            if (c25613q.f88052S) {
                                c25613q.mo31802H(aVar2);
                            } else {
                                c25613q.mo31828r();
                            }
                            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613q);
                            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q);
                            C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q);
                            C2942A0.m4779a(C23398c.m29691a(c7165w2.f24380a, c25613q, 0), C4303q.m6520s(c25613q, c7165w2.f24381b), C5589f1.m8203n(aVar, C7151p.f24348f), null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(jM7355f, 5), c25613q, 24968, 40);
                            c25613q.m31917Y(true);
                            c25613q.m31917Y(false);
                        } else if (c7165w instanceof C7157s) {
                            c25613q.mo31810P(516707017);
                            int i19 = i15 >> 6;
                            interfaceC4280i5 = interfaceC4280i4;
                            m9637c(interfaceC4280i5, C4303q.m6519r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C7157s) c7165w).f24368a * 100))}, c25613q), interfaceC21222a, C1853i.m3073c(-1780655857, true, new b((C7157s) c7165w), c25613q), c25613q, (i19 & 14) | 3072 | (i19 & 896));
                            c25613q.m31917Y(false);
                        } else {
                            interfaceC4280i5 = interfaceC4280i4;
                            if (!(c7165w instanceof C7163v)) {
                                throw C2444A.m3845a(847901112, c25613q, false);
                            }
                            c25613q.mo31810P(517541661);
                            int i20 = i15 >> 6;
                            m9637c(interfaceC4280i5, C4303q.m6520s(c25613q, R.string.starting_download), interfaceC21222a, C7153q.f24358a, c25613q, (i20 & 14) | 3072 | (i20 & 896));
                            c25613q.m31917Y(false);
                        }
                    }
                    interfaceC4280i5 = interfaceC4280i4;
                }
                interfaceC4280i6 = interfaceC4280i5;
            } else {
                c25613qMo31819i.mo31803I();
                c25613q = c25613qMo31819i;
                interfaceC4280i6 = interfaceC4280i2;
            }
            c25550s0M31919a1 = c25613q.m31919a0();
            if (c25550s0M31919a1 != null) {
                c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Vb.l
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i11 | 1);
                        InterfaceC21222a interfaceC21222a4 = interfaceC21222a;
                        C7149o.m9638d(i10, onClick, interfaceC4280i6, f10, interfaceC21222a4, (InterfaceC25604n) obj, iM16738m, i12);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i13 |= C13449BR.showDescription;
        interfaceC4280i2 = interfaceC4280i;
        if ((i11 & 3072) == 0) {
            if (c25613qMo31819i.mo31814d(f10)) {
                i17 = C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY;
            } else {
                i17 = 1024;
            }
            i13 |= i17;
        }
        if ((i11 & 24576) == 0) {
            interfaceC21222a2 = interfaceC21222a;
            if (c25613qMo31819i.mo31797C(interfaceC21222a2)) {
                i16 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i16 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i13 |= i16;
        } else {
            interfaceC21222a2 = interfaceC21222a;
        }
        if ((i13 & 9363) == 9362) {
            c25613qMo31819i.m31941z0();
            i14 = i11 & 1;
            i15 = i13;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 == 0) {
                if (i18 != 0) {
                    interfaceC4280i2 = aVar;
                }
            } else if (i18 != 0) {
                interfaceC4280i2 = aVar;
            }
            c25613qMo31819i.m31918Z();
            if (i10 == 0) {
                c7165w = C7155r.f24360a;
            } else if (i10 == 1) {
                c7165w = new C7165w(R.drawable.ic_navbar_platter_download, R.string.download, true);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    c7165w = new C7165w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                } else if (i10 == 4) {
                    c7165w = C7163v.f24378a;
                } else if (i10 == 6) {
                    c7165w = C7159t.f24373a;
                } else if (i10 == 8) {
                    c7165w = new C7165w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                } else if (i10 != 9) {
                    c7165w = C7161u.f24377a;
                } else {
                    c7165w = new C7165w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                }
            } else if (f10 >= 0.0f) {
                c7165w = new C7157s(C23539j.m29859g(f10, 0.0f, 1.0f));
            } else {
                c7165w = C7163v.f24378a;
            }
            if (c7165w instanceof C7161u) {
                c25613qMo31819i.mo31810P(515100690);
                c25613qMo31819i.m31917Y(false);
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final InterfaceC4280i interfaceC4280i8 = interfaceC4280i2;
                    final InterfaceC21222a interfaceC21222a4 = interfaceC21222a2;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.k
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            InterfaceC21222a interfaceC21222a5 = interfaceC21222a4;
                            C7149o.m9638d(i10, onClick, interfaceC4280i8, f10, interfaceC21222a5, (InterfaceC25604n) obj, iM16738m, i12);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC4280i3 = interfaceC4280i2;
            if (c7165w instanceof C7155r) {
                c25613qMo31819i.mo31810P(515158505);
                c25613q = c25613qMo31819i;
                m9636b(interfaceC4280i3, false, onClick, c25613q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                interfaceC4280i5 = interfaceC4280i3;
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                if (c7165w instanceof C7159t) {
                    c25613q.mo31810P(515286411);
                    m9636b(interfaceC4280i3, false, null, c25613q, ((i15 >> 6) & 14) | 48, 4);
                    interfaceC4280i4 = interfaceC4280i3;
                    c25613q.m31917Y(false);
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                    if (c7165w instanceof C7165w) {
                        c25613q.mo31810P(515448851);
                        long jM7355f2 = C5055a.m7355f(c25613q);
                        c25613q.mo31810P(847913090);
                        c7165w2 = (C7165w) c7165w;
                        if (c7165w2.f24382c) {
                            c25613q.mo31810P(847917521);
                            objMo31795A = c25613q.mo31795A();
                            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                                objMo31795A = C2505j.m3997c(c25613q);
                            }
                            c25613q.m31917Y(false);
                            interfaceC4280iM4800b = C2980U.m4800b(aVar, (InterfaceC4709k) objMo31795A, null, false, new C24271l(0), onClick, 12);
                        } else {
                            interfaceC4280iM4800b = aVar;
                        }
                        c25613q.m31917Y(false);
                        InterfaceC4280i interfaceC4280iMo6436d2 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(interfaceC4280i4, C7151p.f24347e), C8365h.f29043a), C7017y.m9469b(jM7355f2, 0.1f), C6981a0.f23513a).mo6436d1(interfaceC4280iM4800b);
                        InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                        int iHashCode2 = Long.hashCode(c25613q.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iMo6436d2, c25613q);
                        InterfaceC21000g.f68439I.getClass();
                        aVar2 = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar2);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d2, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613q);
                        C2942A0.m4779a(C23398c.m29691a(c7165w2.f24380a, c25613q, 0), C4303q.m6520s(c25613q, c7165w2.f24381b), C5589f1.m8203n(aVar, C7151p.f24348f), null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(jM7355f2, 5), c25613q, 24968, 40);
                        c25613q.m31917Y(true);
                        c25613q.m31917Y(false);
                    } else if (c7165w instanceof C7157s) {
                        c25613q.mo31810P(516707017);
                        int i110 = i15 >> 6;
                        interfaceC4280i5 = interfaceC4280i4;
                        m9637c(interfaceC4280i5, C4303q.m6519r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C7157s) c7165w).f24368a * 100))}, c25613q), interfaceC21222a, C1853i.m3073c(-1780655857, true, new b((C7157s) c7165w), c25613q), c25613q, (i110 & 14) | 3072 | (i110 & 896));
                        c25613q.m31917Y(false);
                    } else {
                        interfaceC4280i5 = interfaceC4280i4;
                        if (!(c7165w instanceof C7163v)) {
                            throw C2444A.m3845a(847901112, c25613q, false);
                        }
                        c25613q.mo31810P(517541661);
                        int i21 = i15 >> 6;
                        m9637c(interfaceC4280i5, C4303q.m6520s(c25613q, R.string.starting_download), interfaceC21222a, C7153q.f24358a, c25613q, (i21 & 14) | 3072 | (i21 & 896));
                        c25613q.m31917Y(false);
                    }
                }
                interfaceC4280i5 = interfaceC4280i4;
            }
            interfaceC4280i6 = interfaceC4280i5;
        } else {
            c25613qMo31819i.m31941z0();
            i14 = i11 & 1;
            i15 = i13;
            aVar = InterfaceC4280i.a.f14547a;
            if (i14 == 0) {
                if (i18 != 0) {
                    interfaceC4280i2 = aVar;
                }
            } else if (i18 != 0) {
                interfaceC4280i2 = aVar;
            }
            c25613qMo31819i.m31918Z();
            if (i10 == 0) {
                c7165w = C7155r.f24360a;
            } else if (i10 == 1) {
                c7165w = new C7165w(R.drawable.ic_navbar_platter_download, R.string.download, true);
            } else if (i10 != 2) {
                if (i10 == 3) {
                    c7165w = new C7165w(R.drawable.ic_navbar_platter_downloaded, R.string.headers_downloaded, true);
                } else if (i10 == 4) {
                    c7165w = C7163v.f24378a;
                } else if (i10 == 6) {
                    c7165w = C7159t.f24373a;
                } else if (i10 == 8) {
                    c7165w = new C7165w(R.drawable.ic_actionitem_queued_download, R.string.starting_download, false);
                } else if (i10 != 9) {
                    c7165w = C7161u.f24377a;
                } else {
                    c7165w = new C7165w(R.drawable.ic_actionitem_pause, R.string.download_notification_desc_paused, false);
                }
            } else if (f10 >= 0.0f) {
                c7165w = new C7157s(C23539j.m29859g(f10, 0.0f, 1.0f));
            } else {
                c7165w = C7163v.f24378a;
            }
            if (c7165w instanceof C7161u) {
                c25613qMo31819i.mo31810P(515100690);
                c25613qMo31819i.m31917Y(false);
                c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final InterfaceC4280i interfaceC4280i9 = interfaceC4280i2;
                    final InterfaceC21222a interfaceC21222a5 = interfaceC21222a2;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.k
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i11 | 1);
                            InterfaceC21222a interfaceC21222a6 = interfaceC21222a5;
                            C7149o.m9638d(i10, onClick, interfaceC4280i9, f10, interfaceC21222a6, (InterfaceC25604n) obj, iM16738m, i12);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            interfaceC4280i3 = interfaceC4280i2;
            if (c7165w instanceof C7155r) {
                c25613qMo31819i.mo31810P(515158505);
                c25613q = c25613qMo31819i;
                m9636b(interfaceC4280i3, false, onClick, c25613q, ((i15 >> 6) & 14) | ((i15 << 3) & 896), 2);
                interfaceC4280i5 = interfaceC4280i3;
                c25613q.m31917Y(false);
            } else {
                c25613q = c25613qMo31819i;
                if (c7165w instanceof C7159t) {
                    c25613q.mo31810P(515286411);
                    m9636b(interfaceC4280i3, false, null, c25613q, ((i15 >> 6) & 14) | 48, 4);
                    interfaceC4280i4 = interfaceC4280i3;
                    c25613q.m31917Y(false);
                } else {
                    interfaceC4280i4 = interfaceC4280i3;
                    if (c7165w instanceof C7165w) {
                        c25613q.mo31810P(515448851);
                        long jM7355f3 = C5055a.m7355f(c25613q);
                        c25613q.mo31810P(847913090);
                        c7165w2 = (C7165w) c7165w;
                        if (c7165w2.f24382c) {
                            c25613q.mo31810P(847917521);
                            objMo31795A = c25613q.mo31795A();
                            if (objMo31795A == InterfaceC25604n.a.f87992a) {
                                objMo31795A = C2505j.m3997c(c25613q);
                            }
                            c25613q.m31917Y(false);
                            interfaceC4280iM4800b = C2980U.m4800b(aVar, (InterfaceC4709k) objMo31795A, null, false, new C24271l(0), onClick, 12);
                        } else {
                            interfaceC4280iM4800b = aVar;
                        }
                        c25613q.m31917Y(false);
                        InterfaceC4280i interfaceC4280iMo6436d3 = C3058w.m4886b(C3300f.m5179f(C5589f1.m8203n(interfaceC4280i4, C7151p.f24347e), C8365h.f29043a), C7017y.m9469b(jM7355f3, 0.1f), C6981a0.f23513a).mo6436d1(interfaceC4280iM4800b);
                        InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                        int iHashCode3 = Long.hashCode(c25613q.f88053T);
                        InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
                        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iMo6436d3, c25613q);
                        InterfaceC21000g.f68439I.getClass();
                        aVar2 = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar2);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(interfaceC20508a0M8225d3, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613q);
                        C2942A0.m4779a(C23398c.m29691a(c7165w2.f24380a, c25613q, 0), C4303q.m6520s(c25613q, c7165w2.f24381b), C5589f1.m8203n(aVar, C7151p.f24348f), null, InterfaceC20527k.a.f66631b, 0.0f, new C7010r(jM7355f3, 5), c25613q, 24968, 40);
                        c25613q.m31917Y(true);
                        c25613q.m31917Y(false);
                    } else if (c7165w instanceof C7157s) {
                        c25613q.mo31810P(516707017);
                        int i111 = i15 >> 6;
                        interfaceC4280i5 = interfaceC4280i4;
                        m9637c(interfaceC4280i5, C4303q.m6519r(R.string.percentage_downloaded, new Object[]{Integer.valueOf((int) (((C7157s) c7165w).f24368a * 100))}, c25613q), interfaceC21222a, C1853i.m3073c(-1780655857, true, new b((C7157s) c7165w), c25613q), c25613q, (i111 & 14) | 3072 | (i111 & 896));
                        c25613q.m31917Y(false);
                    } else {
                        interfaceC4280i5 = interfaceC4280i4;
                        if (!(c7165w instanceof C7163v)) {
                            throw C2444A.m3845a(847901112, c25613q, false);
                        }
                        c25613q.mo31810P(517541661);
                        int i22 = i15 >> 6;
                        m9637c(interfaceC4280i5, C4303q.m6520s(c25613q, R.string.starting_download), interfaceC21222a, C7153q.f24358a, c25613q, (i22 & 14) | 3072 | (i22 & 896));
                        c25613q.m31917Y(false);
                    }
                }
                interfaceC4280i5 = interfaceC4280i4;
            }
            interfaceC4280i6 = interfaceC4280i5;
        }
        c25550s0M31919a1 = c25613q.m31919a0();
        if (c25550s0M31919a1 != null) {
            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: Vb.l
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    InterfaceC21222a interfaceC21222a6 = interfaceC21222a;
                    C7149o.m9638d(i10, onClick, interfaceC4280i6, f10, interfaceC21222a6, (InterfaceC25604n) obj, iM16738m, i12);
                    return Unit.f64582a;
                }
            };
        }
    }
}
