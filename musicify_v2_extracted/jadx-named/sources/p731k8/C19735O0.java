package p731k8;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.google.android.exoplayer2.C16311C;
import java.time.LocalDateTime;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p195J3.C2505j;
import p195J3.C2533x;
import p212K.C2980U;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4303q;
import p335Q.InterfaceC4709k;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5522D0;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5620q;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5866G1;
import p389Sb.C5961U;
import p389Sb.C5968V;
import p389Sb.C6026c6;
import p389Sb.C6034d6;
import p397T.C6218a;
import p438V0.C7017y;
import p539a0.C8364g;
import p568bc.C9916a;
import p568bc.C9922g;
import p656g8.C18688a;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p921w1.C24281v;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19735O0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v15, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r13v17 */
    /* JADX WARN: Type inference failed for: r13v18 */
    /* JADX WARN: Type inference failed for: r13v21 */
    /* JADX WARN: Type inference failed for: r13v8, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v17 */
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
    public static final void m26286a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final LocalDateTime localDateTime, final String str4, final C7017y c7017y, final float f10, final C8364g artworkShape, final boolean z10, EnumC19326a enumC19326a, final int i10, InterfaceC21222a onMoreIconClicked, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        InterfaceC21000g.a.d dVar;
        InterfaceC21000g.a.e eVar;
        int i13;
        float f11;
        boolean z11;
        C25613q c25613q;
        ?? r10;
        ?? r13;
        InterfaceC21222a interfaceC21222a;
        final EnumC19326a enumC19326a2;
        ?? r14;
        C19981l.m26525g(artworkShape, "artworkShape");
        C19981l.m26525g(onMoreIconClicked, "onMoreIconClicked");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-664305240);
        if ((i11 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i11;
        } else {
            i12 = i11;
        }
        if ((i11 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str) ? 32 : 16;
        }
        if ((i11 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str2) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str3) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i11 & 24576) == 0) {
            i12 |= c25613qMo31819i.mo31797C(localDateTime) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 196608) == 0) {
            i12 |= c25613qMo31819i.mo31809O(str4) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i11 & 1572864) == 0) {
            i12 |= c25613qMo31819i.mo31809O(c7017y) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31809O(artworkShape) ? 67108864 : 33554432;
        }
        if ((i11 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 536870912 : 268435456;
        }
        int i14 = i12;
        int i15 = (c25613qMo31819i.mo31815e(i10) ? 32 : 16) | 6 | (c25613qMo31819i.mo31797C(onMoreIconClicked) ? 256 : 128);
        if ((i14 & 306783379) == 306783378 && (i15 & C13449BR.forceLyricsButtonEnabled) == 146 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            enumC19326a2 = enumC19326a;
            interfaceC21222a = onMoreIconClicked;
            r14 = c25613qMo31819i;
        } else {
            EnumC19326a enumC19326a3 = EnumC19326a.SPECIFIC_RECTANGLE;
            InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C5589f1.m8194e(interfaceC4280i, 1.0f), "concert_hub_list_lockup", c25613qMo31819i);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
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
            InterfaceC21000g.a.e eVar2 = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T, eVar2, c25613qMo31819i);
            Integer numValueOf = Integer.valueOf(iHashCode);
            InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
            InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar2 = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c, dVar2, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1327267535);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (z10) {
                dVar = dVar2;
                eVar = eVar2;
                i13 = 2;
                f11 = 1.0f;
                C23880C1.m30274a(C5550O0.m8152j(aVar3, C19738P0.f63732b + C19738P0.f63733c + C19738P0.f63734d, 0.0f, 0.0f, 0.0f, 14), C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36169I, c25613qMo31819i, 6, 0);
            } else {
                dVar = dVar2;
                eVar = eVar2;
                i13 = 2;
                f11 = 1.0f;
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8197h = C5589f1.m8197h(C5589f1.m8194e(aVar3, f11), C19738P0.f63731a, 0.0f, i13);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8197h, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
            InterfaceC21000g.a.e eVar3 = eVar;
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            InterfaceC21000g.a.d dVar3 = dVar;
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar3, c25613qMo31819i);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14520a, false);
            int iHashCode3 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(aVar3, c25613qMo31819i);
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar3, c25613qMo31819i);
            C2533x.m4044f(iHashCode3, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar3, c25613qMo31819i);
            C5620q c5620q = C5620q.f19077a;
            int i16 = i14 >> 12;
            C5866G1.m8330a(C5589f1.m8203n(aVar3, C19738P0.f63732b), str4, null, f10, artworkShape, false, enumC19326a3.m25649a(), c7017y, null, null, i10, null, c25613qMo31819i, (i16 & 7168) | (i16 & 112) | 6 | (i16 & 57344) | ((i14 << 3) & 29360128), (i15 >> 3) & 14, 2852);
            InterfaceC4280i interfaceC4280iMo8226a = c5620q.mo8226a(aVar3, InterfaceC4274c.a.f14528i);
            float f12 = C19738P0.f63733c;
            int i17 = i14 >> 9;
            C5961U.m8366a(C5522D0.m8128b(interfaceC4280iMo8226a, f12, f12), localDateTime, new C5968V.a(40, new C18688a(C4303q.m6512k(9), R.font.semibold, 20, C4303q.m6512k(10)), new C18688a(C4303q.m6512k(25), R.font.medium, 20, C4303q.m6512k(25)), 6, 3, 2), false, c25613qMo31819i, i17 & 112, 8);
            C25613q c25613q2 = c25613qMo31819i;
            c25613q2.m31917Y(true);
            InterfaceC4280i interfaceC4280iM8152j = C5550O0.m8152j(aVar3, C19738P0.f63734d + f12, 0.0f, 0.0f, 0.0f, 14);
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iMo6436d1 = interfaceC4280iM8152j.mo6436d1(new C5642x0(1.0f, true));
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar, c25613q2, 0);
            int iHashCode4 = Long.hashCode(c25613q2.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q2.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iMo6436d1, c25613q2);
            c25613q2.mo31801G();
            if (c25613q2.f88052S) {
                c25613q2.mo31802H(aVar2);
            } else {
                c25613q2.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613q2);
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar3, c25613q2);
            C2533x.m4044f(iHashCode4, c25613q2, bVar, c25613q2, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar3, c25613q2);
            c25613q2.mo31810P(980754423);
            if (str != null) {
                z11 = false;
                C23995S5.m30325b(str, null, C5055a.m7355f(c25613q2), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613q2.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q2), c25613q2, (i14 >> 3) & 14, 24576, 114682);
                c25613q = c25613q2;
            } else {
                z11 = false;
                c25613q = c25613q2;
            }
            c25613q.m31917Y(z11);
            c25613q.mo31810P(980764457);
            C25613q c25613q3 = c25613q;
            if (str2 != null) {
                C25613q c25613q4 = c25613q;
                C23995S5.m30325b(str2, null, C5055a.m7356g(0L, c25613q, 1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613q.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q), c25613q4, (i14 >> 6) & 14, 24576, 114682);
                c25613q3 = c25613q4;
            }
            c25613q3.m31917Y(z11);
            c25613q3.mo31810P(980775049);
            if (str3 != null) {
                int i18 = i17 & 14;
                C25613q c25613q5 = c25613q3;
                r10 = 1;
                C23995S5.m30325b(str3, null, C5055a.m7356g(0L, c25613q3, 1), 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, ((C9922g) c25613q3.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q3), c25613q5, i18, 24576, 114682);
                r13 = c25613q5;
            } else {
                r10 = 1;
                r13 = c25613q3;
            }
            r13.m31917Y(z11);
            r13.m31917Y(r10);
            String strM6520s = C4303q.m6520s(r13, R.string.more_options);
            r13.mo31810P(287351224);
            Object objMo31795A = r13.mo31795A();
            Object obj = InterfaceC25604n.a.f87992a;
            if (objMo31795A == obj) {
                objMo31795A = C2505j.m3997c(r13);
            }
            InterfaceC4709k interfaceC4709k = (InterfaceC4709k) objMo31795A;
            r13.m31917Y(z11);
            r13.mo31810P(287354619);
            ?? r11 = (i15 & 896) == 256 ? r10 : z11;
            Object objMo31795A2 = r13.mo31795A();
            if (r11 != 0 || objMo31795A2 == obj) {
                interfaceC21222a = onMoreIconClicked;
                objMo31795A2 = new C6026c6(1, interfaceC21222a);
                r13.mo31830t(objMo31795A2);
            } else {
                interfaceC21222a = onMoreIconClicked;
            }
            r13.m31917Y(z11);
            InterfaceC4280i interfaceC4280iM4800b = C2980U.m4800b(aVar3, interfaceC4709k, null, false, null, (InterfaceC21222a) objMo31795A2, 28);
            r13.mo31810P(287358067);
            boolean zMo31809O = r13.mo31809O(strM6520s);
            Object objMo31795A3 = r13.mo31795A();
            if (zMo31809O || objMo31795A3 == obj) {
                objMo31795A3 = new C6034d6(strM6520s, 2);
                r13.mo31830t(objMo31795A3);
            }
            r13.m31917Y(z11);
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_actionitem_more, r13, 54), null, C24281v.m30493b(interfaceC4280iM4800b, z11, (InterfaceC21233l) objMo31795A3), C5055a.m7356g(0L, r13, r10), r13, 48, 0);
            r13.m31917Y(r10);
            r13.m31917Y(r10);
            enumC19326a2 = enumC19326a3;
            r14 = r13;
        }
        C25550S0 c25550s0M31919a0 = r14.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.N0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    LocalDateTime localDateTime2 = localDateTime;
                    int i19 = i10;
                    InterfaceC21222a interfaceC21222a3 = interfaceC21222a2;
                    C19735O0.m26286a(interfaceC4280i, str, str2, str3, localDateTime2, str4, c7017y, f10, artworkShape, z10, enumC19326a2, i19, interfaceC21222a3, (InterfaceC25604n) obj2, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
