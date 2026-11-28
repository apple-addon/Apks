package p449Vb;

import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import p089E1.C0953M;
import p195J3.C2533x;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p368Rb.C5055a;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5641x;
import p377S.C5642x0;
import p377S.C5647z;
import p389Sb.C5866G1;
import p397T.C6218a;
import p438V0.C7017y;
import p488Xb.C7782f;
import p568bc.C9921f;
import p568bc.C9922g;
import p568bc.C9927l;
import p709j7.EnumC19326a;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21237p;
import p888u1.C23401f;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Vb.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C7169y {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v7 */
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
    public static final void m9643a(final InterfaceC4280i interfaceC4280i, final String str, final String str2, final String str3, final C7017y c7017y, final float f10, final EnumC19326a enumC19326a, final boolean z10, final boolean z11, final int i10, final boolean z12, InterfaceC25604n interfaceC25604n, final int i11) {
        int i12;
        InterfaceC21000g.a.e eVar;
        C25613q c25613q;
        InterfaceC21000g.a.d dVar;
        ?? r10;
        boolean z13;
        C25613q c25613q2;
        C25613q c25613q3;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(684221978);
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
            i12 |= c25613qMo31819i.mo31809O(c7017y) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31814d(f10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((1572864 & i11) == 0) {
            i12 |= c25613qMo31819i.mo31809O(enumC19326a) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z10) ? 8388608 : 4194304;
        }
        if ((i11 & 100663296) == 0) {
            i12 |= c25613qMo31819i.mo31813c(z11) ? 67108864 : 33554432;
        }
        int i13 = i12 | C16311C.ENCODING_PCM_32BIT;
        int i14 = (c25613qMo31819i.mo31815e(i10) ? 4 : 2) | (c25613qMo31819i.mo31813c(z12) ? 32 : 16);
        if ((306783379 & i13) == 306783378 && (i14 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
            c25613q3 = c25613qMo31819i;
        } else {
            InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280i, 1.0f);
            C5584e.l lVar = C5584e.f18974c;
            C4276e.a aVar = InterfaceC4274c.a.f14532m;
            C5647z c5647zM8244a = C5641x.m8244a(lVar, aVar, c25613qMo31819i, 0);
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
            c25613qMo31819i.mo31810P(-1738636613);
            InterfaceC4280i.a aVar3 = InterfaceC4280i.a.f14547a;
            if (z10) {
                C25519E1 c25519e1 = C5068n.f17224c;
                c25613q = c25613qMo31819i;
                eVar = eVar2;
                dVar = dVar2;
                C23880C1.m30274a(C5550O0.m8152j(aVar3, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b + C7171z.f24423c + C7171z.f24424d, 0.0f, ((C9927l) c25613qMo31819i.mo31835y(c25519e1)).f36370b, 0.0f, 10), C0953M.m1665f(c25613qMo31819i, R.dimen.line_divider_stroke), C5055a.m7352c(c25613qMo31819i), c25613q, 0, 0);
            } else {
                eVar = eVar2;
                c25613q = c25613qMo31819i;
                dVar = dVar2;
            }
            c25613q.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8150h = C5550O0.m8150h(C5589f1.m8197h(aVar3, C7171z.f24421a, 0.0f, 2), 0.0f, C7171z.f24422b, 1);
            C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613q, 48);
            int iHashCode2 = Long.hashCode(c25613q.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
            InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8150h, c25613q);
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar2);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c5574a1M8172a, cVar, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613q);
            C2533x.m4044f(iHashCode2, c25613q, bVar, c25613q, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613q);
            C25613q c25613q4 = c25613q;
            C23984R1.m30322c(C23401f.m29694b(R.drawable.list_item_favorite_icon, c25613q, 54), null, C5033b.m7328d(C5589f1.m8208s(aVar3, ((C9927l) c25613q.mo31835y(C5068n.f17224c)).f36370b), z12 ? 1.0f : 0.0f), C5055a.m7354e(c25613q4), c25613q4, 48, 0);
            int i15 = i13 >> 6;
            C5866G1.m8330a(C5589f1.m8203n(aVar3, C7171z.f24423c), str3, null, f10, ((C9921f) c25613q4.mo31835y(C5068n.f17227f)).f36230f, false, enumC19326a.m25649a(), c7017y, null, null, i10, null, c25613q4, (i15 & 112) | 6 | (i15 & 7168) | ((i13 << 9) & 29360128), i14 & 14, 2852);
            C25613q c25613q5 = c25613q4;
            if (1.0f <= 0.0d) {
                C6218a.m8500a("invalid weight; must be greater than zero");
            }
            InterfaceC4280i interfaceC4280iM8150h2 = C5550O0.m8150h(new C5642x0(1.0f, true), C7171z.f24424d, 0.0f, 2);
            C5647z c5647zM8244a2 = C5641x.m8244a(lVar, aVar, c25613q5, 0);
            int iHashCode3 = Long.hashCode(c25613q5.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q5.m31912T();
            InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8150h2, c25613q5);
            c25613q5.mo31801G();
            if (c25613q5.f88052S) {
                c25613q5.mo31802H(aVar2);
            } else {
                c25613q5.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar, c25613q5);
            C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, c25613q5);
            C2533x.m4044f(iHashCode3, c25613q5, bVar, c25613q5, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c3, dVar, c25613q5);
            c25613q5.mo31810P(-946749551);
            if (str != null) {
                r10 = 1;
                z13 = false;
                C7782f.m10248a(null, str, ((C9922g) c25613q5.mo31835y(C5068n.f17226e)).f36266t.m24823d(c25613q5), 2, 0, C5055a.m7355f(c25613q5), 0L, C5055a.m7353d(c25613q5), false, z11, null, c25613q5, (i13 & 112) | 3072 | ((i13 << 3) & 1879048192), 1361);
                c25613q2 = c25613q5;
            } else {
                r10 = 1;
                z13 = false;
                c25613q2 = c25613q5;
            }
            c25613q2.m31917Y(z13);
            c25613q2.mo31810P(-946735463);
            C25613q c25613q6 = c25613q2;
            if (str2 != null) {
                C25613q c25613q7 = c25613q2;
                C23995S5.m30325b(str2, null, C5055a.m7356g(0L, c25613q2, r10), 0L, null, null, null, 0L, null, null, 0L, 2, false, 2, 0, null, ((C9922g) c25613q2.mo31835y(C5068n.f17226e)).f36269w.m24823d(c25613q2), c25613q7, i15 & 14, 24960, 110586);
                c25613q6 = c25613q7;
            }
            c25613q6.m31917Y(z13);
            c25613q6.m31917Y(r10);
            C25613q c25613q8 = c25613q6;
            C23984R1.m30322c(C23401f.m29694b(R.drawable.ic_chevron_bold_asset_composable, c25613q6, 54), null, null, C5055a.m7356g(0L, c25613q6, r10), c25613q8, 48, 4);
            C25613q c25613q9 = c25613q8;
            c25613q9.m31917Y(r10);
            c25613q9.m31917Y(r10);
            c25613q3 = c25613q9;
        }
        C25550S0 c25550s0M31919a0 = c25613q3.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: Vb.x
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i11 | 1);
                    int i16 = i10;
                    boolean z14 = z12;
                    C7169y.m9643a(interfaceC4280i, str, str2, str3, c7017y, f10, enumC19326a, z10, z11, i16, z14, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }
}
