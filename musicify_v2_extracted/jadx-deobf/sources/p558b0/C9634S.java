package p558b0;

import android.os.Trace;
import bi.C10085x;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0514b;
import p048C4.C0558f;
import p064Ck.C0687e0;
import p067D1.AbstractC0751f;
import p067D1.C0748c;
import p128Fj.C1464m;
import p128Fj.C1465n;
import p152H1.C1868d;
import p170I.C2073Q;
import p212K.C2955H;
import p234L0.C3411d;
import p234L0.C3428u;
import p253M0.AbstractC3574g;
import p253M0.C3569b;
import p253M0.C3581n;
import p293O.C4227l;
import p294O0.C4279h;
import p294O0.InterfaceC4280i;
import p295O1.C4287a;
import p295O1.C4297k;
import p295O1.EnumC4300n;
import p295O1.InterfaceC4289c;
import p298O4.C4393z;
import p345Q9.C4767k;
import p429Ua.C6692Q;
import p429Ua.C6693S;
import p438V0.InterfaceC6957C;
import p485X8.C7744t;
import p757m1.InterfaceC20506Z;
import p785o0.C20937g;
import p785o0.C20939i;
import p785o0.C20944n;
import p785o0.C20946p;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p807p0.C21296A0;
import p807p0.C21298B0;
import p807p0.C21323a0;
import p807p0.InterfaceC21321Z;
import p808p1.C21471o0;
import p984z0.C25512C0;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;
import p985z1.C25643A;
import p985z1.C25656N;
import p985z1.C25659Q;
import p985z1.C25665X;
import p985z1.C25666Y;
import p985z1.C25672c;
import p985z1.C25674e;

/* JADX INFO: renamed from: b0.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9634S {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static final void m13990a(final C25672c c25672c, final InterfaceC4280i interfaceC4280i, final C25665X c25665x, final InterfaceC21233l interfaceC21233l, final int i10, final boolean z10, final int i11, final int i12, final Map map, InterfaceC25604n interfaceC25604n, final int i13, final int i14) {
        int i15;
        C25665X c25665x2;
        InterfaceC21233l interfaceC21233l2;
        int i16;
        C20939i c20939i;
        boolean z11;
        boolean z12;
        int i17 = 0;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1343466571);
        if ((i13 & 6) == 0) {
            i15 = (c25613qMo31819i.mo31809O(c25672c) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i13 & C13449BR.showDescription) == 0) {
            c25665x2 = c25665x;
            i15 |= c25613qMo31819i.mo31809O(c25665x2) ? 256 : 128;
        } else {
            c25665x2 = c25665x;
        }
        if ((i13 & 3072) == 0) {
            interfaceC21233l2 = interfaceC21233l;
            i15 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        } else {
            interfaceC21233l2 = interfaceC21233l;
        }
        if ((i13 & 24576) == 0) {
            i15 |= c25613qMo31819i.mo31815e(i10) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((196608 & i13) == 0) {
            i15 |= c25613qMo31819i.mo31813c(z10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        if ((i13 & 1572864) == 0) {
            i15 |= c25613qMo31819i.mo31815e(i11) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i15 |= c25613qMo31819i.mo31815e(i12) ? 8388608 : 4194304;
        }
        if ((i13 & 100663296) == 0) {
            i15 |= c25613qMo31819i.mo31797C(map) ? 67108864 : 33554432;
        }
        int i18 = i15 | C16311C.ENCODING_PCM_32BIT;
        if ((i14 & 6) == 0) {
            i16 = i14 | ((i14 & 8) == 0 ? c25613qMo31819i.mo31809O(null) : c25613qMo31819i.mo31797C(null) ? 4 : 2);
        } else {
            i16 = i14;
        }
        int i19 = 1;
        if (c25613qMo31819i.mo31829s(i18 & 1, ((i18 & 306783379) == 306783378 && (i16 & 3) == 2) ? false : true)) {
            C9606I0.m13970a(i12, i11);
            InterfaceC21321Z interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (interfaceC21321Z != null) {
                c25613qMo31819i.mo31810P(1588268245);
                long j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                Object[] objArr = {interfaceC21321Z};
                C3428u c3428u = new C3428u(new C9626P(interfaceC21321Z, i17), new C4767k(3));
                boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC21321Z);
                Object objMo31795A = c25613qMo31819i.mo31795A();
                if (zMo31797C || objMo31795A == c26305a) {
                    objMo31795A = new C7744t(interfaceC21321Z, i19);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                long jLongValue = ((Number) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A, c25613qMo31819i, 0)).longValue();
                boolean zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                Object objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31816f || objMo31795A2 == c26305a) {
                    objMo31795A2 = new C20939i(jLongValue, interfaceC21321Z, j10);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                c25613qMo31819i.m31917Y(false);
                c20939i = (C20939i) objMo31795A2;
            } else {
                c25613qMo31819i.mo31810P(1588759409);
                c25613qMo31819i.m31917Y(false);
                c20939i = null;
            }
            Pair<List<C25672c.d<C25643A>>, List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>>> pair = C9683h.f35048a;
            int length = c25672c.f88265b.length();
            List<C25672c.d<? extends C25672c.a>> list = c25672c.f88264a;
            if (list == null) {
                z11 = true;
                z12 = false;
                break;
            }
            int size = list.size();
            int i20 = 0;
            while (true) {
                if (i20 >= size) {
                    z11 = true;
                    z12 = false;
                    break;
                }
                C25672c.d<? extends C25672c.a> dVar = list.get(i20);
                if ((dVar.f88275a instanceof C25656N) && "androidx.compose.foundation.text.inlineContent".equals(dVar.f88278d) && C25674e.m32028b(0, length, dVar.f88276b, dVar.f88277c)) {
                    z12 = true;
                    z11 = true;
                    break;
                }
                i20++;
            }
            boolean zM1374o = C0748c.m1374o(c25672c);
            AbstractC0751f.a aVar = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
            if (z12 || zM1374o) {
                boolean z13 = z11;
                C20939i c20939i2 = c20939i;
                c25613qMo31819i.mo31810P(1590022070);
                if ((i18 & 14) != 4) {
                    z13 = false;
                }
                Object objMo31795A3 = c25613qMo31819i.mo31795A();
                if (z13 || objMo31795A3 == c26305a) {
                    objMo31795A3 = C0558f.m1093h(c25672c);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                C25672c c25672c2 = (C25672c) interfaceC25623t0.getValue();
                boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC25623t0);
                Object objMo31795A4 = c25613qMo31819i.mo31795A();
                if (zMo31809O || objMo31795A4 == c26305a) {
                    objMo31795A4 = new C9620N(interfaceC25623t0, 0);
                    c25613qMo31819i.mo31830t(objMo31795A4);
                }
                int i21 = i18 << 6;
                m13992c(interfaceC4280i, c25672c2, interfaceC21233l, z12, map, c25665x, i10, z10, i11, i12, aVar, c20939i2, (InterfaceC21233l) objMo31795A4, c25613qMo31819i, ((i18 >> 3) & 910) | ((i18 >> 12) & 57344) | ((i18 << 9) & 458752) | (3670016 & i21) | (29360128 & i21) | (234881024 & i21) | (i21 & 1879048192), ((i18 >> 21) & 896) | ((i16 << 12) & 57344));
                c25613qMo31819i = c25613qMo31819i;
                c25613qMo31819i.m31917Y(false);
            } else {
                c25613qMo31819i.mo31810P(1589006262);
                C9643V.m14007a(c25672c, c25665x2, aVar, null, c25613qMo31819i, (i18 & 14) | 3072 | ((i18 >> 3) & 112));
                boolean z14 = z11;
                InterfaceC4280i interfaceC4280iM13994e = m13994e(interfaceC4280i, c25672c, c25665x, interfaceC21233l2, i10, z10, i11, i12, aVar, null, null, c20939i, null, null);
                C9594E0 c9594e0 = C9594E0.f34717a;
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM13994e, c25613qMo31819i);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC21000g.f68439I.getClass();
                C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(c9594e0, InterfaceC21000g.a.f68445f, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
                C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
                C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                c25613qMo31819i.m31917Y(z14);
                c25613qMo31819i.m31917Y(false);
                c25613qMo31819i = c25613qMo31819i;
            }
        } else {
            c25613qMo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.O
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i13 | 1);
                    int iM16738m2 = C13017o.m16738m(i14);
                    int i22 = i12;
                    Map map2 = map;
                    C9634S.m13990a(c25672c, interfaceC4280i, c25665x, interfaceC21233l, i10, z10, i11, i22, map2, (InterfaceC25604n) obj, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0120  */
    /* JADX WARN: Code duplicated, block: B:101:0x0122  */
    /* JADX WARN: Code duplicated, block: B:104:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:105:0x012d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0130  */
    /* JADX WARN: Code duplicated, block: B:108:0x0134  */
    /* JADX WARN: Code duplicated, block: B:110:0x0137  */
    /* JADX WARN: Code duplicated, block: B:111:0x0139  */
    /* JADX WARN: Code duplicated, block: B:114:0x013e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0140  */
    /* JADX WARN: Code duplicated, block: B:117:0x0143  */
    /* JADX WARN: Code duplicated, block: B:118:0x0145  */
    /* JADX WARN: Code duplicated, block: B:121:0x0156  */
    /* JADX WARN: Code duplicated, block: B:123:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:124:0x018b  */
    /* JADX WARN: Code duplicated, block: B:127:0x01b5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:130:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:133:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:139:0x022a A[Catch: RejectedExecutionException -> 0x0275, TryCatch #0 {RejectedExecutionException -> 0x0275, blocks: (B:137:0x0224, B:143:0x0231, B:145:0x0243, B:151:0x0250, B:155:0x0270, B:154:0x0263, B:147:0x0249, B:139:0x022a), top: B:174:0x0224 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x022e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0230  */
    /* JADX WARN: Code duplicated, block: B:154:0x0263 A[Catch: RejectedExecutionException -> 0x0275, TryCatch #0 {RejectedExecutionException -> 0x0275, blocks: (B:137:0x0224, B:143:0x0231, B:145:0x0243, B:151:0x0250, B:155:0x0270, B:154:0x0263, B:147:0x0249, B:139:0x022a), top: B:174:0x0224 }] */
    /* JADX WARN: Code duplicated, block: B:158:0x027a  */
    /* JADX WARN: Code duplicated, block: B:160:0x0284 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:165:0x0301  */
    /* JADX WARN: Code duplicated, block: B:166:0x0305  */
    /* JADX WARN: Code duplicated, block: B:168:0x032f  */
    /* JADX WARN: Code duplicated, block: B:171:0x0340  */
    /* JADX WARN: Code duplicated, block: B:176:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x0078  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x0088  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:55:0x0093  */
    /* JADX WARN: Code duplicated, block: B:59:0x009d  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:69:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:76:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00db  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:83:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:93:0x0107  */
    /* JADX WARN: Code duplicated, block: B:95:0x010d  */
    /* JADX WARN: Code duplicated, block: B:96:0x0110  */
    /* JADX INFO: renamed from: b */
    public static final void m13991b(final String str, final InterfaceC4280i interfaceC4280i, final C25665X c25665x, InterfaceC21233l interfaceC21233l, int i10, boolean z10, final int i11, int i12, InterfaceC6957C interfaceC6957C, InterfaceC25604n interfaceC25604n, final int i13, final int i14) {
        int i15;
        InterfaceC21233l interfaceC21233l2;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        boolean zMo31797C;
        int i27;
        boolean z11;
        C25613q c25613q;
        final boolean z12;
        final InterfaceC6957C interfaceC6957C2;
        final int i28;
        final InterfaceC21233l interfaceC21233l3;
        final int i29;
        C25550S0 c25550s0M31919a0;
        InterfaceC21233l interfaceC21233l4;
        boolean z13;
        boolean z14;
        int i30;
        InterfaceC6957C interfaceC6957C3;
        InterfaceC21321Z interfaceC21321Z;
        C20939i c20939i;
        Executor executor;
        boolean z15;
        boolean z16;
        int i31;
        int i32;
        InterfaceC21233l interfaceC21233l5;
        InterfaceC4280i interfaceC4280iM13994e;
        InterfaceC6957C interfaceC6957C4;
        C20956E.a aVar;
        boolean z17;
        boolean zMo31815e;
        Object objMo31795A;
        long j10;
        boolean zMo31797C2;
        Object objMo31795A2;
        long jLongValue;
        boolean zMo31816f;
        Object objMo31795A3;
        int i33;
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-1040751001);
        if ((i13 & 6) == 0) {
            i15 = (c25613qMo31819i.mo31809O(str) ? 4 : 2) | i13;
        } else {
            i15 = i13;
        }
        if ((i13 & 48) == 0) {
            i15 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 32 : 16;
        }
        if ((i13 & C13449BR.showDescription) == 0) {
            i15 |= c25613qMo31819i.mo31809O(c25665x) ? 256 : 128;
        }
        int i34 = i14 & 8;
        if (i34 == 0) {
            if ((i13 & 3072) == 0) {
                interfaceC21233l2 = interfaceC21233l;
                i15 |= c25613qMo31819i.mo31797C(interfaceC21233l2) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            i16 = i14 & 16;
            if (i16 != 0) {
                if ((i13 & 24576) == 0) {
                    i17 = i10;
                    if (c25613qMo31819i.mo31815e(i17)) {
                        i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                    } else {
                        i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                    }
                    i15 |= i18;
                }
                i19 = i14 & 32;
                if (i19 != 0) {
                    if ((196608 & i13) == 0) {
                        if (c25613qMo31819i.mo31813c(z10)) {
                            i20 = 131072;
                        } else {
                            i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                        }
                        i15 |= i20;
                    }
                    if ((i13 & 1572864) == 0) {
                        if (c25613qMo31819i.mo31815e(i11)) {
                            i33 = 1048576;
                        } else {
                            i33 = 524288;
                        }
                        i15 |= i33;
                    }
                    i21 = i14 & 128;
                    if (i21 != 0) {
                        i15 |= 12582912;
                        i22 = i12;
                    } else {
                        i22 = i12;
                        if ((i13 & 12582912) == 0) {
                            if (c25613qMo31819i.mo31815e(i22)) {
                                i23 = 8388608;
                            } else {
                                i23 = 4194304;
                            }
                            i15 |= i23;
                        }
                    }
                    i24 = i15;
                    i25 = i14 & 256;
                    if (i25 != 0) {
                        if ((i13 & 100663296) == 0) {
                            if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                                i26 = 67108864;
                            } else {
                                i26 = 33554432;
                            }
                            i24 |= i26;
                        }
                        if ((i14 & 512) != 0) {
                            i24 |= C16311C.ENCODING_PCM_32BIT;
                        } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                            if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                                zMo31797C = c25613qMo31819i.mo31809O(null);
                            } else {
                                zMo31797C = c25613qMo31819i.mo31797C(null);
                            }
                            if (zMo31797C) {
                                i27 = 536870912;
                            } else {
                                i27 = 268435456;
                            }
                            i24 |= i27;
                        }
                        if ((i24 & 306783379) != 306783378) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                            if (i34 != 0) {
                                interfaceC21233l4 = null;
                            } else {
                                interfaceC21233l4 = interfaceC21233l2;
                            }
                            if (i16 != 0) {
                                i17 = 1;
                            }
                            if (i19 != 0) {
                                z13 = true;
                            } else {
                                z13 = z10;
                            }
                            z14 = z13;
                            if (i21 != 0) {
                                i30 = 1;
                            } else {
                                i30 = i22;
                            }
                            if (i25 != 0) {
                                interfaceC6957C3 = null;
                            } else {
                                interfaceC6957C3 = interfaceC6957C;
                            }
                            C9606I0.m13970a(i30, i11);
                            interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
                            if (interfaceC21321Z != null) {
                                c25613qMo31819i.mo31810P(356423075);
                                j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                                Object[] objArr = {interfaceC21321Z};
                                C3428u c3428u = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                                zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                                objMo31795A2 = c25613qMo31819i.mo31795A();
                                if (zMo31797C2 || objMo31795A2 == c26305a) {
                                    objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                    c25613qMo31819i.mo31830t(objMo31795A2);
                                }
                                jLongValue = ((Number) C3411d.m5321b(objArr, c3428u, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                                zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                                objMo31795A3 = c25613qMo31819i.mo31795A();
                                if (zMo31816f || objMo31795A3 == c26305a) {
                                    objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                    c25613qMo31819i.mo31830t(objMo31795A3);
                                }
                                c25613qMo31819i.m31917Y(false);
                                c20939i = (C20939i) objMo31795A3;
                            } else {
                                c25613qMo31819i.mo31810P(356914239);
                                c25613qMo31819i.m31917Y(false);
                                c20939i = null;
                            }
                            final AbstractC0751f.a aVar2 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                            int i35 = (i24 & 14) | ((i24 >> 3) & 112);
                            executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                            if (executor == null && C9643V.m14008b(str.length())) {
                                c25613qMo31819i.mo31810P(1254274527);
                                final EnumC4300n enumC4300n = (EnumC4300n) c25613qMo31819i.mo31835y(C21471o0.f69657n);
                                final InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
                                if (((i35 & 112) ^ 48) > 32) {
                                    try {
                                        if (c25613qMo31819i.mo31809O(c25665x)) {
                                            z17 = true;
                                        } else if ((i35 & 48) == 32) {
                                            z17 = true;
                                        } else {
                                            z17 = false;
                                        }
                                        zMo31815e = ((((i35 & 14) ^ 6) <= 4 && c25613qMo31819i.mo31809O(str)) || (i35 & 6) == 4) | z17 | c25613qMo31819i.mo31815e(enumC4300n.ordinal()) | c25613qMo31819i.mo31809O(interfaceC4289c) | c25613qMo31819i.mo31797C(aVar2);
                                        objMo31795A = c25613qMo31819i.mo31795A();
                                        if (zMo31815e || objMo31795A == c26305a) {
                                            Runnable runnable = new Runnable() { // from class: b0.U
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    C3569b c3569bMo5481C;
                                                    C25665X c25665x2 = c25665x;
                                                    EnumC4300n enumC4300n2 = enumC4300n;
                                                    String str2 = str;
                                                    InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                                    AbstractC0751f.a aVar3 = aVar2;
                                                    Trace.beginSection("BackgroundTextMeasurement");
                                                    try {
                                                        AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                                                        C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                                                        if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                                            throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                        }
                                                        try {
                                                            AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                                            try {
                                                                C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                                                C10085x c10085x = C10085x.f36819a;
                                                                new C1868d(str2, c25665xM31999a, c10085x, c10085x, aVar3, interfaceC4289c2).mo3107b();
                                                                Unit unit = Unit.f64582a;
                                                                AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                                c3569bMo5481C.mo5498w().mo5515a();
                                                                c3569bMo5481C.mo5483c();
                                                                Trace.endSection();
                                                            } catch (Throwable th2) {
                                                                AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                                throw th2;
                                                            }
                                                        } catch (Throwable th3) {
                                                            try {
                                                                throw th3;
                                                            } catch (Throwable th4) {
                                                                c3569bMo5481C.mo5483c();
                                                                throw th4;
                                                            }
                                                        }
                                                    } catch (Throwable th5) {
                                                        Trace.endSection();
                                                        throw th5;
                                                    }
                                                }
                                            };
                                            c25613qMo31819i.mo31830t(runnable);
                                            objMo31795A = runnable;
                                        }
                                        executor.execute((Runnable) objMo31795A);
                                    } catch (RejectedExecutionException unused) {
                                    }
                                    z15 = false;
                                } else {
                                    if ((i35 & 48) == 32) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    zMo31815e = ((((i35 & 14) ^ 6) <= 4 && c25613qMo31819i.mo31809O(str)) || (i35 & 6) == 4) | z17 | c25613qMo31819i.mo31815e(enumC4300n.ordinal()) | c25613qMo31819i.mo31809O(interfaceC4289c) | c25613qMo31819i.mo31797C(aVar2);
                                    objMo31795A = c25613qMo31819i.mo31795A();
                                    if (zMo31815e) {
                                        Runnable runnable2 = new Runnable() { // from class: b0.U
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C3569b c3569bMo5481C;
                                                C25665X c25665x2 = c25665x;
                                                EnumC4300n enumC4300n2 = enumC4300n;
                                                String str2 = str;
                                                InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                                AbstractC0751f.a aVar3 = aVar2;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                                                    C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                                                    if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                                        try {
                                                            C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                                            C10085x c10085x = C10085x.f36819a;
                                                            new C1868d(str2, c25665xM31999a, c10085x, c10085x, aVar3, interfaceC4289c2).mo3107b();
                                                            Unit unit = Unit.f64582a;
                                                            AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                            c3569bMo5481C.mo5498w().mo5515a();
                                                            c3569bMo5481C.mo5483c();
                                                            Trace.endSection();
                                                        } catch (Throwable th2) {
                                                            AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th3) {
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th4) {
                                                            c3569bMo5481C.mo5483c();
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    Trace.endSection();
                                                    throw th5;
                                                }
                                            }
                                        };
                                        c25613qMo31819i.mo31830t(runnable2);
                                        objMo31795A = runnable2;
                                    } else {
                                        Runnable runnable3 = new Runnable() { // from class: b0.U
                                            @Override // java.lang.Runnable
                                            public final void run() {
                                                C3569b c3569bMo5481C;
                                                C25665X c25665x2 = c25665x;
                                                EnumC4300n enumC4300n2 = enumC4300n;
                                                String str2 = str;
                                                InterfaceC4289c interfaceC4289c2 = interfaceC4289c;
                                                AbstractC0751f.a aVar3 = aVar2;
                                                Trace.beginSection("BackgroundTextMeasurement");
                                                try {
                                                    AbstractC3574g abstractC3574gM5537j = C3581n.m5537j();
                                                    C3569b c3569b = abstractC3574gM5537j instanceof C3569b ? (C3569b) abstractC3574gM5537j : null;
                                                    if (c3569b == null || (c3569bMo5481C = c3569b.mo5481C(null, null)) == null) {
                                                        throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
                                                    }
                                                    try {
                                                        AbstractC3574g abstractC3574gM5509j = c3569bMo5481C.m5509j();
                                                        try {
                                                            C25665X c25665xM31999a = C25666Y.m31999a(c25665x2, enumC4300n2);
                                                            C10085x c10085x = C10085x.f36819a;
                                                            new C1868d(str2, c25665xM31999a, c10085x, c10085x, aVar3, interfaceC4289c2).mo3107b();
                                                            Unit unit = Unit.f64582a;
                                                            AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                            c3569bMo5481C.mo5498w().mo5515a();
                                                            c3569bMo5481C.mo5483c();
                                                            Trace.endSection();
                                                        } catch (Throwable th2) {
                                                            AbstractC3574g.m5507q(abstractC3574gM5509j);
                                                            throw th2;
                                                        }
                                                    } catch (Throwable th3) {
                                                        try {
                                                            throw th3;
                                                        } catch (Throwable th4) {
                                                            c3569bMo5481C.mo5483c();
                                                            throw th4;
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    Trace.endSection();
                                                    throw th5;
                                                }
                                            }
                                        };
                                        c25613qMo31819i.mo31830t(runnable3);
                                        objMo31795A = runnable3;
                                    }
                                    executor.execute((Runnable) objMo31795A);
                                    z15 = false;
                                }
                            } else {
                                z15 = false;
                                c25613qMo31819i.mo31810P(1250991751);
                            }
                            c25613qMo31819i.m31917Y(z15);
                            if (c20939i == null || interfaceC21233l4 != null) {
                                z16 = z14;
                                i31 = i17;
                                InterfaceC6957C interfaceC6957C5 = interfaceC6957C3;
                                i32 = i30;
                                c25613qMo31819i.mo31810P(357232113);
                                c25613q = c25613qMo31819i;
                                interfaceC21233l5 = interfaceC21233l4;
                                interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C5, null);
                                interfaceC6957C4 = interfaceC6957C5;
                                c25613q.m31917Y(z15);
                            } else {
                                c25613qMo31819i.mo31810P(357875859);
                                c25613qMo31819i.m31917Y(z15);
                                i31 = i17;
                                interfaceC6957C4 = interfaceC6957C3;
                                i32 = i30;
                                z16 = z14;
                                interfaceC4280iM13994e = interfaceC4280i.mo6436d1(new C20946p(str, c25665x, aVar2, i31, z16, i11, i32, interfaceC6957C4));
                                c25613q = c25613qMo31819i;
                                interfaceC21233l5 = interfaceC21233l4;
                            }
                            C9594E0 c9594e0 = C9594E0.f34717a;
                            int iHashCode = Long.hashCode(c25613q.f88053T);
                            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                            InterfaceC25533J0 interfaceC25533J0M31912T = c25613q.m31912T();
                            InterfaceC21000g.f68439I.getClass();
                            aVar = InterfaceC21000g.a.f68441b;
                            c25613q.mo31801G();
                            if (c25613q.f88052S) {
                                c25613q.mo31802H(aVar);
                            } else {
                                c25613q.mo31828r();
                            }
                            C25528H1.m31692c(c9594e0, InterfaceC21000g.a.f68445f, c25613q);
                            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613q);
                            C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613q);
                            C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
                            c25613q.m31917Y(true);
                            z12 = z16;
                            interfaceC6957C2 = interfaceC6957C4;
                            i29 = i31;
                            i28 = i32;
                            interfaceC21233l3 = interfaceC21233l5;
                        } else {
                            c25613q = c25613qMo31819i;
                            c25613q.mo31803I();
                            z12 = z10;
                            interfaceC6957C2 = interfaceC6957C;
                            i28 = i22;
                            interfaceC21233l3 = interfaceC21233l2;
                            i29 = i17;
                        }
                        c25550s0M31919a0 = c25613q.m31919a0();
                        if (c25550s0M31919a0 != null) {
                            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i13 | 1);
                                    InterfaceC6957C interfaceC6957C6 = interfaceC6957C2;
                                    C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C6, (InterfaceC25604n) obj, iM16738m, i14);
                                    return Unit.f64582a;
                                }
                            };
                        }
                    }
                    i24 |= 100663296;
                    if ((i14 & 512) != 0) {
                        i24 |= C16311C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zMo31797C = c25613qMo31819i.mo31809O(null);
                        } else {
                            zMo31797C = c25613qMo31819i.mo31797C(null);
                        }
                        if (zMo31797C) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            interfaceC21233l4 = null;
                        } else {
                            interfaceC21233l4 = interfaceC21233l2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            interfaceC6957C3 = null;
                        } else {
                            interfaceC6957C3 = interfaceC6957C;
                        }
                        C9606I0.m13970a(i30, i11);
                        interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                        InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
                        if (interfaceC21321Z != null) {
                            c25613qMo31819i.mo31810P(356423075);
                            j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                            Object[] objArr2 = {interfaceC21321Z};
                            C3428u c3428u2 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (zMo31797C2) {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            jLongValue = ((Number) C3411d.m5321b(objArr2, c3428u2, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                            zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                            objMo31795A3 = c25613qMo31819i.mo31795A();
                            if (zMo31816f) {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            } else {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            }
                            c25613qMo31819i.m31917Y(false);
                            c20939i = (C20939i) objMo31795A3;
                        } else {
                            c25613qMo31819i.mo31810P(356914239);
                            c25613qMo31819i.m31917Y(false);
                            c20939i = null;
                        }
                        final AbstractC0751f.a aVar3 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                        int i36 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                        if (executor == null) {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        } else {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        }
                        c25613qMo31819i.m31917Y(z15);
                        if (c20939i == null) {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C6 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C6, null);
                            interfaceC6957C4 = interfaceC6957C6;
                            c25613q.m31917Y(z15);
                        } else {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C7 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C7, null);
                            interfaceC6957C4 = interfaceC6957C7;
                            c25613q.m31917Y(z15);
                        }
                        C9594E0 c9594e1 = C9594E0.f34717a;
                        int iHashCode2 = Long.hashCode(c25613q.f88053T);
                        InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                        InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613q.m31912T();
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(c9594e1, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T2, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c2, InterfaceC21000g.a.f68443d, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode2), InterfaceC21000g.a.f68446g);
                        c25613q.m31917Y(true);
                        z12 = z16;
                        interfaceC6957C2 = interfaceC6957C4;
                        i29 = i31;
                        i28 = i32;
                        interfaceC21233l3 = interfaceC21233l5;
                    } else {
                        c25613q = c25613qMo31819i;
                        c25613q.mo31803I();
                        z12 = z10;
                        interfaceC6957C2 = interfaceC6957C;
                        i28 = i22;
                        interfaceC21233l3 = interfaceC21233l2;
                        i29 = i17;
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i13 | 1);
                                InterfaceC6957C interfaceC6957C8 = interfaceC6957C2;
                                C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C8, (InterfaceC25604n) obj, iM16738m, i14);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i15 |= 196608;
                if ((i13 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31815e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c25613qMo31819i.mo31815e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C16311C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zMo31797C = c25613qMo31819i.mo31809O(null);
                        } else {
                            zMo31797C = c25613qMo31819i.mo31797C(null);
                        }
                        if (zMo31797C) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            interfaceC21233l4 = null;
                        } else {
                            interfaceC21233l4 = interfaceC21233l2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            interfaceC6957C3 = null;
                        } else {
                            interfaceC6957C3 = interfaceC6957C;
                        }
                        C9606I0.m13970a(i30, i11);
                        interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                        InterfaceC25604n.a.C26305a c26305a3 = InterfaceC25604n.a.f87992a;
                        if (interfaceC21321Z != null) {
                            c25613qMo31819i.mo31810P(356423075);
                            j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                            Object[] objArr3 = {interfaceC21321Z};
                            C3428u c3428u3 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (zMo31797C2) {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            jLongValue = ((Number) C3411d.m5321b(objArr3, c3428u3, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                            zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                            objMo31795A3 = c25613qMo31819i.mo31795A();
                            if (zMo31816f) {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            } else {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            }
                            c25613qMo31819i.m31917Y(false);
                            c20939i = (C20939i) objMo31795A3;
                        } else {
                            c25613qMo31819i.mo31810P(356914239);
                            c25613qMo31819i.m31917Y(false);
                            c20939i = null;
                        }
                        final AbstractC0751f.a aVar4 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                        int i37 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                        if (executor == null) {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        } else {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        }
                        c25613qMo31819i.m31917Y(z15);
                        if (c20939i == null) {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C8 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C8, null);
                            interfaceC6957C4 = interfaceC6957C8;
                            c25613q.m31917Y(z15);
                        } else {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C9 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C9, null);
                            interfaceC6957C4 = interfaceC6957C9;
                            c25613q.m31917Y(z15);
                        }
                        C9594E0 c9594e2 = C9594E0.f34717a;
                        int iHashCode3 = Long.hashCode(c25613q.f88053T);
                        InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                        InterfaceC25533J0 interfaceC25533J0M31912T3 = c25613q.m31912T();
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(c9594e2, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T3, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c3, InterfaceC21000g.a.f68443d, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode3), InterfaceC21000g.a.f68446g);
                        c25613q.m31917Y(true);
                        z12 = z16;
                        interfaceC6957C2 = interfaceC6957C4;
                        i29 = i31;
                        i28 = i32;
                        interfaceC21233l3 = interfaceC21233l5;
                    } else {
                        c25613q = c25613qMo31819i;
                        c25613q.mo31803I();
                        z12 = z10;
                        interfaceC6957C2 = interfaceC6957C;
                        i28 = i22;
                        interfaceC21233l3 = interfaceC21233l2;
                        i29 = i17;
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i13 | 1);
                                InterfaceC6957C interfaceC6957C10 = interfaceC6957C2;
                                C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C10, (InterfaceC25604n) obj, iM16738m, i14);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a4 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr4 = {interfaceC21321Z};
                        C3428u c3428u4 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr4, c3428u4, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar5 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i38 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C10 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C10, null);
                        interfaceC6957C4 = interfaceC6957C10;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C11 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C11, null);
                        interfaceC6957C4 = interfaceC6957C11;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e3 = C9594E0.f34717a;
                    int iHashCode4 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e3, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T4, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c4, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode4), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C12 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C12, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 |= 24576;
            i17 = i10;
            i19 = i14 & 32;
            if (i19 != 0) {
                if ((196608 & i13) == 0) {
                    if (c25613qMo31819i.mo31813c(z10)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i20;
                }
                if ((i13 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31815e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c25613qMo31819i.mo31815e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C16311C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zMo31797C = c25613qMo31819i.mo31809O(null);
                        } else {
                            zMo31797C = c25613qMo31819i.mo31797C(null);
                        }
                        if (zMo31797C) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            interfaceC21233l4 = null;
                        } else {
                            interfaceC21233l4 = interfaceC21233l2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            interfaceC6957C3 = null;
                        } else {
                            interfaceC6957C3 = interfaceC6957C;
                        }
                        C9606I0.m13970a(i30, i11);
                        interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                        InterfaceC25604n.a.C26305a c26305a5 = InterfaceC25604n.a.f87992a;
                        if (interfaceC21321Z != null) {
                            c25613qMo31819i.mo31810P(356423075);
                            j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                            Object[] objArr5 = {interfaceC21321Z};
                            C3428u c3428u5 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (zMo31797C2) {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            jLongValue = ((Number) C3411d.m5321b(objArr5, c3428u5, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                            zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                            objMo31795A3 = c25613qMo31819i.mo31795A();
                            if (zMo31816f) {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            } else {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            }
                            c25613qMo31819i.m31917Y(false);
                            c20939i = (C20939i) objMo31795A3;
                        } else {
                            c25613qMo31819i.mo31810P(356914239);
                            c25613qMo31819i.m31917Y(false);
                            c20939i = null;
                        }
                        final AbstractC0751f.a aVar6 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                        int i39 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                        if (executor == null) {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        } else {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        }
                        c25613qMo31819i.m31917Y(z15);
                        if (c20939i == null) {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C12 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C12, null);
                            interfaceC6957C4 = interfaceC6957C12;
                            c25613q.m31917Y(z15);
                        } else {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C13 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C13, null);
                            interfaceC6957C4 = interfaceC6957C13;
                            c25613q.m31917Y(z15);
                        }
                        C9594E0 c9594e4 = C9594E0.f34717a;
                        int iHashCode5 = Long.hashCode(c25613q.f88053T);
                        InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                        InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613q.m31912T();
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(c9594e4, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T5, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c5, InterfaceC21000g.a.f68443d, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode5), InterfaceC21000g.a.f68446g);
                        c25613q.m31917Y(true);
                        z12 = z16;
                        interfaceC6957C2 = interfaceC6957C4;
                        i29 = i31;
                        i28 = i32;
                        interfaceC21233l3 = interfaceC21233l5;
                    } else {
                        c25613q = c25613qMo31819i;
                        c25613q.mo31803I();
                        z12 = z10;
                        interfaceC6957C2 = interfaceC6957C;
                        i28 = i22;
                        interfaceC21233l3 = interfaceC21233l2;
                        i29 = i17;
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i13 | 1);
                                InterfaceC6957C interfaceC6957C14 = interfaceC6957C2;
                                C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C14, (InterfaceC25604n) obj, iM16738m, i14);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a6 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr6 = {interfaceC21321Z};
                        C3428u c3428u6 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr6, c3428u6, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar7 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i310 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C14 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C14, null);
                        interfaceC6957C4 = interfaceC6957C14;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C15 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C15, null);
                        interfaceC6957C4 = interfaceC6957C15;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e5 = C9594E0.f34717a;
                    int iHashCode6 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T6 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e5, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T6, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c6, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode6), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C16 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C16, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 |= 196608;
            if ((i13 & 1572864) == 0) {
                if (c25613qMo31819i.mo31815e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c25613qMo31819i.mo31815e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a7 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr7 = {interfaceC21321Z};
                        C3428u c3428u7 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr7, c3428u7, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar8 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i311 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C16 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C16, null);
                        interfaceC6957C4 = interfaceC6957C16;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C17 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C17, null);
                        interfaceC6957C4 = interfaceC6957C17;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e6 = C9594E0.f34717a;
                    int iHashCode7 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e6, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T7, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c7, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode7), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C18 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C18, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C16311C.ENCODING_PCM_32BIT;
            } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(null);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(null);
                }
                if (zMo31797C) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                if (i34 != 0) {
                    interfaceC21233l4 = null;
                } else {
                    interfaceC21233l4 = interfaceC21233l2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    interfaceC6957C3 = null;
                } else {
                    interfaceC6957C3 = interfaceC6957C;
                }
                C9606I0.m13970a(i30, i11);
                interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                InterfaceC25604n.a.C26305a c26305a8 = InterfaceC25604n.a.f87992a;
                if (interfaceC21321Z != null) {
                    c25613qMo31819i.mo31810P(356423075);
                    j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                    Object[] objArr8 = {interfaceC21321Z};
                    C3428u c3428u8 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                    zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    jLongValue = ((Number) C3411d.m5321b(objArr8, c3428u8, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                    zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31816f) {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c20939i = (C20939i) objMo31795A3;
                } else {
                    c25613qMo31819i.mo31810P(356914239);
                    c25613qMo31819i.m31917Y(false);
                    c20939i = null;
                }
                final AbstractC0751f.a aVar9 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                int i312 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                if (executor == null) {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                } else {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                }
                c25613qMo31819i.m31917Y(z15);
                if (c20939i == null) {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C18 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C18, null);
                    interfaceC6957C4 = interfaceC6957C18;
                    c25613q.m31917Y(z15);
                } else {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C19 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C19, null);
                    interfaceC6957C4 = interfaceC6957C19;
                    c25613q.m31917Y(z15);
                }
                C9594E0 c9594e7 = C9594E0.f34717a;
                int iHashCode8 = Long.hashCode(c25613q.f88053T);
                InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613q.m31912T();
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c9594e7, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T8, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c8, InterfaceC21000g.a.f68443d, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode8), InterfaceC21000g.a.f68446g);
                c25613q.m31917Y(true);
                z12 = z16;
                interfaceC6957C2 = interfaceC6957C4;
                i29 = i31;
                i28 = i32;
                interfaceC21233l3 = interfaceC21233l5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                z12 = z10;
                interfaceC6957C2 = interfaceC6957C;
                i28 = i22;
                interfaceC21233l3 = interfaceC21233l2;
                i29 = i17;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i13 | 1);
                        InterfaceC6957C interfaceC6957C110 = interfaceC6957C2;
                        C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C110, (InterfaceC25604n) obj, iM16738m, i14);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 3072;
        interfaceC21233l2 = interfaceC21233l;
        i16 = i14 & 16;
        if (i16 != 0) {
            if ((i13 & 24576) == 0) {
                i17 = i10;
                if (c25613qMo31819i.mo31815e(i17)) {
                    i18 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i15 |= i18;
            }
            i19 = i14 & 32;
            if (i19 != 0) {
                if ((196608 & i13) == 0) {
                    if (c25613qMo31819i.mo31813c(z10)) {
                        i20 = 131072;
                    } else {
                        i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i15 |= i20;
                }
                if ((i13 & 1572864) == 0) {
                    if (c25613qMo31819i.mo31815e(i11)) {
                        i33 = 1048576;
                    } else {
                        i33 = 524288;
                    }
                    i15 |= i33;
                }
                i21 = i14 & 128;
                if (i21 != 0) {
                    i15 |= 12582912;
                    i22 = i12;
                } else {
                    i22 = i12;
                    if ((i13 & 12582912) == 0) {
                        if (c25613qMo31819i.mo31815e(i22)) {
                            i23 = 8388608;
                        } else {
                            i23 = 4194304;
                        }
                        i15 |= i23;
                    }
                }
                i24 = i15;
                i25 = i14 & 256;
                if (i25 != 0) {
                    if ((i13 & 100663296) == 0) {
                        if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                            i26 = 67108864;
                        } else {
                            i26 = 33554432;
                        }
                        i24 |= i26;
                    }
                    if ((i14 & 512) != 0) {
                        i24 |= C16311C.ENCODING_PCM_32BIT;
                    } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                        if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                            zMo31797C = c25613qMo31819i.mo31809O(null);
                        } else {
                            zMo31797C = c25613qMo31819i.mo31797C(null);
                        }
                        if (zMo31797C) {
                            i27 = 536870912;
                        } else {
                            i27 = 268435456;
                        }
                        i24 |= i27;
                    }
                    if ((i24 & 306783379) != 306783378) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                        if (i34 != 0) {
                            interfaceC21233l4 = null;
                        } else {
                            interfaceC21233l4 = interfaceC21233l2;
                        }
                        if (i16 != 0) {
                            i17 = 1;
                        }
                        if (i19 != 0) {
                            z13 = true;
                        } else {
                            z13 = z10;
                        }
                        z14 = z13;
                        if (i21 != 0) {
                            i30 = 1;
                        } else {
                            i30 = i22;
                        }
                        if (i25 != 0) {
                            interfaceC6957C3 = null;
                        } else {
                            interfaceC6957C3 = interfaceC6957C;
                        }
                        C9606I0.m13970a(i30, i11);
                        interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                        InterfaceC25604n.a.C26305a c26305a9 = InterfaceC25604n.a.f87992a;
                        if (interfaceC21321Z != null) {
                            c25613qMo31819i.mo31810P(356423075);
                            j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                            Object[] objArr9 = {interfaceC21321Z};
                            C3428u c3428u9 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                            zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                            objMo31795A2 = c25613qMo31819i.mo31795A();
                            if (zMo31797C2) {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            } else {
                                objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                                c25613qMo31819i.mo31830t(objMo31795A2);
                            }
                            jLongValue = ((Number) C3411d.m5321b(objArr9, c3428u9, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                            zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                            objMo31795A3 = c25613qMo31819i.mo31795A();
                            if (zMo31816f) {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            } else {
                                objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                                c25613qMo31819i.mo31830t(objMo31795A3);
                            }
                            c25613qMo31819i.m31917Y(false);
                            c20939i = (C20939i) objMo31795A3;
                        } else {
                            c25613qMo31819i.mo31810P(356914239);
                            c25613qMo31819i.m31917Y(false);
                            c20939i = null;
                        }
                        final AbstractC0751f.a aVar10 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                        int i313 = (i24 & 14) | ((i24 >> 3) & 112);
                        executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                        if (executor == null) {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        } else {
                            z15 = false;
                            c25613qMo31819i.mo31810P(1250991751);
                        }
                        c25613qMo31819i.m31917Y(z15);
                        if (c20939i == null) {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C110 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C110, null);
                            interfaceC6957C4 = interfaceC6957C110;
                            c25613q.m31917Y(z15);
                        } else {
                            z16 = z14;
                            i31 = i17;
                            InterfaceC6957C interfaceC6957C111 = interfaceC6957C3;
                            i32 = i30;
                            c25613qMo31819i.mo31810P(357232113);
                            c25613q = c25613qMo31819i;
                            interfaceC21233l5 = interfaceC21233l4;
                            interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C111, null);
                            interfaceC6957C4 = interfaceC6957C111;
                            c25613q.m31917Y(z15);
                        }
                        C9594E0 c9594e8 = C9594E0.f34717a;
                        int iHashCode9 = Long.hashCode(c25613q.f88053T);
                        InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                        InterfaceC25533J0 interfaceC25533J0M31912T9 = c25613q.m31912T();
                        InterfaceC21000g.f68439I.getClass();
                        aVar = InterfaceC21000g.a.f68441b;
                        c25613q.mo31801G();
                        if (c25613q.f88052S) {
                            c25613q.mo31802H(aVar);
                        } else {
                            c25613q.mo31828r();
                        }
                        C25528H1.m31692c(c9594e8, InterfaceC21000g.a.f68445f, c25613q);
                        C25528H1.m31692c(interfaceC25533J0M31912T9, InterfaceC21000g.a.f68444e, c25613q);
                        C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                        C25528H1.m31692c(interfaceC4280iM6435c9, InterfaceC21000g.a.f68443d, c25613q);
                        C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode9), InterfaceC21000g.a.f68446g);
                        c25613q.m31917Y(true);
                        z12 = z16;
                        interfaceC6957C2 = interfaceC6957C4;
                        i29 = i31;
                        i28 = i32;
                        interfaceC21233l3 = interfaceC21233l5;
                    } else {
                        c25613q = c25613qMo31819i;
                        c25613q.mo31803I();
                        z12 = z10;
                        interfaceC6957C2 = interfaceC6957C;
                        i28 = i22;
                        interfaceC21233l3 = interfaceC21233l2;
                        i29 = i17;
                    }
                    c25550s0M31919a0 = c25613q.m31919a0();
                    if (c25550s0M31919a0 != null) {
                        c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                            @Override // p803oi.InterfaceC21237p
                            public final Object invoke(Object obj, Object obj2) {
                                ((Integer) obj2).getClass();
                                int iM16738m = C13017o.m16738m(i13 | 1);
                                InterfaceC6957C interfaceC6957C112 = interfaceC6957C2;
                                C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C112, (InterfaceC25604n) obj, iM16738m, i14);
                                return Unit.f64582a;
                            }
                        };
                    }
                }
                i24 |= 100663296;
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a10 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr10 = {interfaceC21321Z};
                        C3428u c3428u10 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr10, c3428u10, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar11 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i314 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C112 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C112, null);
                        interfaceC6957C4 = interfaceC6957C112;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C113 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C113, null);
                        interfaceC6957C4 = interfaceC6957C113;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e9 = C9594E0.f34717a;
                    int iHashCode10 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c10 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T10 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e9, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T10, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c10, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode10), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C114 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C114, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i15 |= 196608;
            if ((i13 & 1572864) == 0) {
                if (c25613qMo31819i.mo31815e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c25613qMo31819i.mo31815e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a11 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr11 = {interfaceC21321Z};
                        C3428u c3428u11 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr11, c3428u11, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar12 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i315 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C114 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C114, null);
                        interfaceC6957C4 = interfaceC6957C114;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C115 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C115, null);
                        interfaceC6957C4 = interfaceC6957C115;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e10 = C9594E0.f34717a;
                    int iHashCode11 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c11 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T11 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e10, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T11, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c11, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode11), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C116 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C116, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C16311C.ENCODING_PCM_32BIT;
            } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(null);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(null);
                }
                if (zMo31797C) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                if (i34 != 0) {
                    interfaceC21233l4 = null;
                } else {
                    interfaceC21233l4 = interfaceC21233l2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    interfaceC6957C3 = null;
                } else {
                    interfaceC6957C3 = interfaceC6957C;
                }
                C9606I0.m13970a(i30, i11);
                interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                InterfaceC25604n.a.C26305a c26305a12 = InterfaceC25604n.a.f87992a;
                if (interfaceC21321Z != null) {
                    c25613qMo31819i.mo31810P(356423075);
                    j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                    Object[] objArr12 = {interfaceC21321Z};
                    C3428u c3428u12 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                    zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    jLongValue = ((Number) C3411d.m5321b(objArr12, c3428u12, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                    zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31816f) {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c20939i = (C20939i) objMo31795A3;
                } else {
                    c25613qMo31819i.mo31810P(356914239);
                    c25613qMo31819i.m31917Y(false);
                    c20939i = null;
                }
                final AbstractC0751f.a aVar13 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                int i316 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                if (executor == null) {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                } else {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                }
                c25613qMo31819i.m31917Y(z15);
                if (c20939i == null) {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C116 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C116, null);
                    interfaceC6957C4 = interfaceC6957C116;
                    c25613q.m31917Y(z15);
                } else {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C117 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C117, null);
                    interfaceC6957C4 = interfaceC6957C117;
                    c25613q.m31917Y(z15);
                }
                C9594E0 c9594e11 = C9594E0.f34717a;
                int iHashCode12 = Long.hashCode(c25613q.f88053T);
                InterfaceC4280i interfaceC4280iM6435c12 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                InterfaceC25533J0 interfaceC25533J0M31912T12 = c25613q.m31912T();
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c9594e11, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T12, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c12, InterfaceC21000g.a.f68443d, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode12), InterfaceC21000g.a.f68446g);
                c25613q.m31917Y(true);
                z12 = z16;
                interfaceC6957C2 = interfaceC6957C4;
                i29 = i31;
                i28 = i32;
                interfaceC21233l3 = interfaceC21233l5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                z12 = z10;
                interfaceC6957C2 = interfaceC6957C;
                i28 = i22;
                interfaceC21233l3 = interfaceC21233l2;
                i29 = i17;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i13 | 1);
                        InterfaceC6957C interfaceC6957C118 = interfaceC6957C2;
                        C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C118, (InterfaceC25604n) obj, iM16738m, i14);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 24576;
        i17 = i10;
        i19 = i14 & 32;
        if (i19 != 0) {
            if ((196608 & i13) == 0) {
                if (c25613qMo31819i.mo31813c(z10)) {
                    i20 = 131072;
                } else {
                    i20 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i15 |= i20;
            }
            if ((i13 & 1572864) == 0) {
                if (c25613qMo31819i.mo31815e(i11)) {
                    i33 = 1048576;
                } else {
                    i33 = 524288;
                }
                i15 |= i33;
            }
            i21 = i14 & 128;
            if (i21 != 0) {
                i15 |= 12582912;
                i22 = i12;
            } else {
                i22 = i12;
                if ((i13 & 12582912) == 0) {
                    if (c25613qMo31819i.mo31815e(i22)) {
                        i23 = 8388608;
                    } else {
                        i23 = 4194304;
                    }
                    i15 |= i23;
                }
            }
            i24 = i15;
            i25 = i14 & 256;
            if (i25 != 0) {
                if ((i13 & 100663296) == 0) {
                    if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                        i26 = 67108864;
                    } else {
                        i26 = 33554432;
                    }
                    i24 |= i26;
                }
                if ((i14 & 512) != 0) {
                    i24 |= C16311C.ENCODING_PCM_32BIT;
                } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                    if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                        zMo31797C = c25613qMo31819i.mo31809O(null);
                    } else {
                        zMo31797C = c25613qMo31819i.mo31797C(null);
                    }
                    if (zMo31797C) {
                        i27 = 536870912;
                    } else {
                        i27 = 268435456;
                    }
                    i24 |= i27;
                }
                if ((i24 & 306783379) != 306783378) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                    if (i34 != 0) {
                        interfaceC21233l4 = null;
                    } else {
                        interfaceC21233l4 = interfaceC21233l2;
                    }
                    if (i16 != 0) {
                        i17 = 1;
                    }
                    if (i19 != 0) {
                        z13 = true;
                    } else {
                        z13 = z10;
                    }
                    z14 = z13;
                    if (i21 != 0) {
                        i30 = 1;
                    } else {
                        i30 = i22;
                    }
                    if (i25 != 0) {
                        interfaceC6957C3 = null;
                    } else {
                        interfaceC6957C3 = interfaceC6957C;
                    }
                    C9606I0.m13970a(i30, i11);
                    interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                    InterfaceC25604n.a.C26305a c26305a13 = InterfaceC25604n.a.f87992a;
                    if (interfaceC21321Z != null) {
                        c25613qMo31819i.mo31810P(356423075);
                        j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                        Object[] objArr13 = {interfaceC21321Z};
                        C3428u c3428u13 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                        zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                        objMo31795A2 = c25613qMo31819i.mo31795A();
                        if (zMo31797C2) {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        } else {
                            objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                            c25613qMo31819i.mo31830t(objMo31795A2);
                        }
                        jLongValue = ((Number) C3411d.m5321b(objArr13, c3428u13, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                        zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                        objMo31795A3 = c25613qMo31819i.mo31795A();
                        if (zMo31816f) {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        } else {
                            objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                            c25613qMo31819i.mo31830t(objMo31795A3);
                        }
                        c25613qMo31819i.m31917Y(false);
                        c20939i = (C20939i) objMo31795A3;
                    } else {
                        c25613qMo31819i.mo31810P(356914239);
                        c25613qMo31819i.m31917Y(false);
                        c20939i = null;
                    }
                    final AbstractC0751f.a aVar14 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                    int i317 = (i24 & 14) | ((i24 >> 3) & 112);
                    executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                    if (executor == null) {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    } else {
                        z15 = false;
                        c25613qMo31819i.mo31810P(1250991751);
                    }
                    c25613qMo31819i.m31917Y(z15);
                    if (c20939i == null) {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C118 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C118, null);
                        interfaceC6957C4 = interfaceC6957C118;
                        c25613q.m31917Y(z15);
                    } else {
                        z16 = z14;
                        i31 = i17;
                        InterfaceC6957C interfaceC6957C119 = interfaceC6957C3;
                        i32 = i30;
                        c25613qMo31819i.mo31810P(357232113);
                        c25613q = c25613qMo31819i;
                        interfaceC21233l5 = interfaceC21233l4;
                        interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C119, null);
                        interfaceC6957C4 = interfaceC6957C119;
                        c25613q.m31917Y(z15);
                    }
                    C9594E0 c9594e12 = C9594E0.f34717a;
                    int iHashCode13 = Long.hashCode(c25613q.f88053T);
                    InterfaceC4280i interfaceC4280iM6435c13 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                    InterfaceC25533J0 interfaceC25533J0M31912T13 = c25613q.m31912T();
                    InterfaceC21000g.f68439I.getClass();
                    aVar = InterfaceC21000g.a.f68441b;
                    c25613q.mo31801G();
                    if (c25613q.f88052S) {
                        c25613q.mo31802H(aVar);
                    } else {
                        c25613q.mo31828r();
                    }
                    C25528H1.m31692c(c9594e12, InterfaceC21000g.a.f68445f, c25613q);
                    C25528H1.m31692c(interfaceC25533J0M31912T13, InterfaceC21000g.a.f68444e, c25613q);
                    C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                    C25528H1.m31692c(interfaceC4280iM6435c13, InterfaceC21000g.a.f68443d, c25613q);
                    C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode13), InterfaceC21000g.a.f68446g);
                    c25613q.m31917Y(true);
                    z12 = z16;
                    interfaceC6957C2 = interfaceC6957C4;
                    i29 = i31;
                    i28 = i32;
                    interfaceC21233l3 = interfaceC21233l5;
                } else {
                    c25613q = c25613qMo31819i;
                    c25613q.mo31803I();
                    z12 = z10;
                    interfaceC6957C2 = interfaceC6957C;
                    i28 = i22;
                    interfaceC21233l3 = interfaceC21233l2;
                    i29 = i17;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i13 | 1);
                            InterfaceC6957C interfaceC6957C1110 = interfaceC6957C2;
                            C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C1110, (InterfaceC25604n) obj, iM16738m, i14);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i24 |= 100663296;
            if ((i14 & 512) != 0) {
                i24 |= C16311C.ENCODING_PCM_32BIT;
            } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(null);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(null);
                }
                if (zMo31797C) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                if (i34 != 0) {
                    interfaceC21233l4 = null;
                } else {
                    interfaceC21233l4 = interfaceC21233l2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    interfaceC6957C3 = null;
                } else {
                    interfaceC6957C3 = interfaceC6957C;
                }
                C9606I0.m13970a(i30, i11);
                interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                InterfaceC25604n.a.C26305a c26305a14 = InterfaceC25604n.a.f87992a;
                if (interfaceC21321Z != null) {
                    c25613qMo31819i.mo31810P(356423075);
                    j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                    Object[] objArr14 = {interfaceC21321Z};
                    C3428u c3428u14 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                    zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    jLongValue = ((Number) C3411d.m5321b(objArr14, c3428u14, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                    zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31816f) {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c20939i = (C20939i) objMo31795A3;
                } else {
                    c25613qMo31819i.mo31810P(356914239);
                    c25613qMo31819i.m31917Y(false);
                    c20939i = null;
                }
                final AbstractC0751f.a aVar15 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                int i318 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                if (executor == null) {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                } else {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                }
                c25613qMo31819i.m31917Y(z15);
                if (c20939i == null) {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C1110 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1110, null);
                    interfaceC6957C4 = interfaceC6957C1110;
                    c25613q.m31917Y(z15);
                } else {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C1111 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1111, null);
                    interfaceC6957C4 = interfaceC6957C1111;
                    c25613q.m31917Y(z15);
                }
                C9594E0 c9594e13 = C9594E0.f34717a;
                int iHashCode14 = Long.hashCode(c25613q.f88053T);
                InterfaceC4280i interfaceC4280iM6435c14 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                InterfaceC25533J0 interfaceC25533J0M31912T14 = c25613q.m31912T();
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c9594e13, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T14, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c14, InterfaceC21000g.a.f68443d, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode14), InterfaceC21000g.a.f68446g);
                c25613q.m31917Y(true);
                z12 = z16;
                interfaceC6957C2 = interfaceC6957C4;
                i29 = i31;
                i28 = i32;
                interfaceC21233l3 = interfaceC21233l5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                z12 = z10;
                interfaceC6957C2 = interfaceC6957C;
                i28 = i22;
                interfaceC21233l3 = interfaceC21233l2;
                i29 = i17;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i13 | 1);
                        InterfaceC6957C interfaceC6957C1112 = interfaceC6957C2;
                        C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C1112, (InterfaceC25604n) obj, iM16738m, i14);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i15 |= 196608;
        if ((i13 & 1572864) == 0) {
            if (c25613qMo31819i.mo31815e(i11)) {
                i33 = 1048576;
            } else {
                i33 = 524288;
            }
            i15 |= i33;
        }
        i21 = i14 & 128;
        if (i21 != 0) {
            i15 |= 12582912;
            i22 = i12;
        } else {
            i22 = i12;
            if ((i13 & 12582912) == 0) {
                if (c25613qMo31819i.mo31815e(i22)) {
                    i23 = 8388608;
                } else {
                    i23 = 4194304;
                }
                i15 |= i23;
            }
        }
        i24 = i15;
        i25 = i14 & 256;
        if (i25 != 0) {
            if ((i13 & 100663296) == 0) {
                if (c25613qMo31819i.mo31797C(interfaceC6957C)) {
                    i26 = 67108864;
                } else {
                    i26 = 33554432;
                }
                i24 |= i26;
            }
            if ((i14 & 512) != 0) {
                i24 |= C16311C.ENCODING_PCM_32BIT;
            } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
                if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                    zMo31797C = c25613qMo31819i.mo31809O(null);
                } else {
                    zMo31797C = c25613qMo31819i.mo31797C(null);
                }
                if (zMo31797C) {
                    i27 = 536870912;
                } else {
                    i27 = 268435456;
                }
                i24 |= i27;
            }
            if ((i24 & 306783379) != 306783378) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
                if (i34 != 0) {
                    interfaceC21233l4 = null;
                } else {
                    interfaceC21233l4 = interfaceC21233l2;
                }
                if (i16 != 0) {
                    i17 = 1;
                }
                if (i19 != 0) {
                    z13 = true;
                } else {
                    z13 = z10;
                }
                z14 = z13;
                if (i21 != 0) {
                    i30 = 1;
                } else {
                    i30 = i22;
                }
                if (i25 != 0) {
                    interfaceC6957C3 = null;
                } else {
                    interfaceC6957C3 = interfaceC6957C;
                }
                C9606I0.m13970a(i30, i11);
                interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
                InterfaceC25604n.a.C26305a c26305a15 = InterfaceC25604n.a.f87992a;
                if (interfaceC21321Z != null) {
                    c25613qMo31819i.mo31810P(356423075);
                    j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                    Object[] objArr15 = {interfaceC21321Z};
                    C3428u c3428u15 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                    zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                    objMo31795A2 = c25613qMo31819i.mo31795A();
                    if (zMo31797C2) {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    } else {
                        objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                        c25613qMo31819i.mo31830t(objMo31795A2);
                    }
                    jLongValue = ((Number) C3411d.m5321b(objArr15, c3428u15, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                    zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                    objMo31795A3 = c25613qMo31819i.mo31795A();
                    if (zMo31816f) {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    } else {
                        objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                        c25613qMo31819i.mo31830t(objMo31795A3);
                    }
                    c25613qMo31819i.m31917Y(false);
                    c20939i = (C20939i) objMo31795A3;
                } else {
                    c25613qMo31819i.mo31810P(356914239);
                    c25613qMo31819i.m31917Y(false);
                    c20939i = null;
                }
                final AbstractC0751f.a aVar16 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
                int i319 = (i24 & 14) | ((i24 >> 3) & 112);
                executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
                if (executor == null) {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                } else {
                    z15 = false;
                    c25613qMo31819i.mo31810P(1250991751);
                }
                c25613qMo31819i.m31917Y(z15);
                if (c20939i == null) {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C1112 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1112, null);
                    interfaceC6957C4 = interfaceC6957C1112;
                    c25613q.m31917Y(z15);
                } else {
                    z16 = z14;
                    i31 = i17;
                    InterfaceC6957C interfaceC6957C1113 = interfaceC6957C3;
                    i32 = i30;
                    c25613qMo31819i.mo31810P(357232113);
                    c25613q = c25613qMo31819i;
                    interfaceC21233l5 = interfaceC21233l4;
                    interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1113, null);
                    interfaceC6957C4 = interfaceC6957C1113;
                    c25613q.m31917Y(z15);
                }
                C9594E0 c9594e14 = C9594E0.f34717a;
                int iHashCode15 = Long.hashCode(c25613q.f88053T);
                InterfaceC4280i interfaceC4280iM6435c15 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
                InterfaceC25533J0 interfaceC25533J0M31912T15 = c25613q.m31912T();
                InterfaceC21000g.f68439I.getClass();
                aVar = InterfaceC21000g.a.f68441b;
                c25613q.mo31801G();
                if (c25613q.f88052S) {
                    c25613q.mo31802H(aVar);
                } else {
                    c25613q.mo31828r();
                }
                C25528H1.m31692c(c9594e14, InterfaceC21000g.a.f68445f, c25613q);
                C25528H1.m31692c(interfaceC25533J0M31912T15, InterfaceC21000g.a.f68444e, c25613q);
                C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
                C25528H1.m31692c(interfaceC4280iM6435c15, InterfaceC21000g.a.f68443d, c25613q);
                C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode15), InterfaceC21000g.a.f68446g);
                c25613q.m31917Y(true);
                z12 = z16;
                interfaceC6957C2 = interfaceC6957C4;
                i29 = i31;
                i28 = i32;
                interfaceC21233l3 = interfaceC21233l5;
            } else {
                c25613q = c25613qMo31819i;
                c25613q.mo31803I();
                z12 = z10;
                interfaceC6957C2 = interfaceC6957C;
                i28 = i22;
                interfaceC21233l3 = interfaceC21233l2;
                i29 = i17;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i13 | 1);
                        InterfaceC6957C interfaceC6957C1114 = interfaceC6957C2;
                        C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C1114, (InterfaceC25604n) obj, iM16738m, i14);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i24 |= 100663296;
        if ((i14 & 512) != 0) {
            i24 |= C16311C.ENCODING_PCM_32BIT;
        } else if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
            if ((i13 & C16311C.BUFFER_FLAG_ENCRYPTED) == 0) {
                zMo31797C = c25613qMo31819i.mo31809O(null);
            } else {
                zMo31797C = c25613qMo31819i.mo31797C(null);
            }
            if (zMo31797C) {
                i27 = 536870912;
            } else {
                i27 = 268435456;
            }
            i24 |= i27;
        }
        if ((i24 & 306783379) != 306783378) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (c25613qMo31819i.mo31829s(i24 & 1, z11)) {
            if (i34 != 0) {
                interfaceC21233l4 = null;
            } else {
                interfaceC21233l4 = interfaceC21233l2;
            }
            if (i16 != 0) {
                i17 = 1;
            }
            if (i19 != 0) {
                z13 = true;
            } else {
                z13 = z10;
            }
            z14 = z13;
            if (i21 != 0) {
                i30 = 1;
            } else {
                i30 = i22;
            }
            if (i25 != 0) {
                interfaceC6957C3 = null;
            } else {
                interfaceC6957C3 = interfaceC6957C;
            }
            C9606I0.m13970a(i30, i11);
            interfaceC21321Z = (InterfaceC21321Z) c25613qMo31819i.mo31835y(C21323a0.f69254a);
            InterfaceC25604n.a.C26305a c26305a16 = InterfaceC25604n.a.f87992a;
            if (interfaceC21321Z != null) {
                c25613qMo31819i.mo31810P(356423075);
                j10 = ((C21296A0) c25613qMo31819i.mo31835y(C21298B0.f69175a)).f69170b;
                Object[] objArr16 = {interfaceC21321Z};
                C3428u c3428u16 = new C3428u(new C9626P(interfaceC21321Z, 0), new C4767k(3));
                zMo31797C2 = c25613qMo31819i.mo31797C(interfaceC21321Z);
                objMo31795A2 = c25613qMo31819i.mo31795A();
                if (zMo31797C2) {
                    objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                } else {
                    objMo31795A2 = new C4227l(interfaceC21321Z, 3);
                    c25613qMo31819i.mo31830t(objMo31795A2);
                }
                jLongValue = ((Number) C3411d.m5321b(objArr16, c3428u16, (InterfaceC21222a) objMo31795A2, c25613qMo31819i, 0)).longValue();
                zMo31816f = c25613qMo31819i.mo31816f(jLongValue) | c25613qMo31819i.mo31809O(interfaceC21321Z) | c25613qMo31819i.mo31816f(j10);
                objMo31795A3 = c25613qMo31819i.mo31795A();
                if (zMo31816f) {
                    objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                } else {
                    objMo31795A3 = new C20939i(jLongValue, interfaceC21321Z, j10);
                    c25613qMo31819i.mo31830t(objMo31795A3);
                }
                c25613qMo31819i.m31917Y(false);
                c20939i = (C20939i) objMo31795A3;
            } else {
                c25613qMo31819i.mo31810P(356914239);
                c25613qMo31819i.m31917Y(false);
                c20939i = null;
            }
            final AbstractC0751f.a aVar17 = (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k);
            int i3110 = (i24 & 14) | ((i24 >> 3) & 112);
            executor = (Executor) c25613qMo31819i.mo31835y(C9643V.f34944a);
            if (executor == null) {
                z15 = false;
                c25613qMo31819i.mo31810P(1250991751);
            } else {
                z15 = false;
                c25613qMo31819i.mo31810P(1250991751);
            }
            c25613qMo31819i.m31917Y(z15);
            if (c20939i == null) {
                z16 = z14;
                i31 = i17;
                InterfaceC6957C interfaceC6957C1114 = interfaceC6957C3;
                i32 = i30;
                c25613qMo31819i.mo31810P(357232113);
                c25613q = c25613qMo31819i;
                interfaceC21233l5 = interfaceC21233l4;
                interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1114, null);
                interfaceC6957C4 = interfaceC6957C1114;
                c25613q.m31917Y(z15);
            } else {
                z16 = z14;
                i31 = i17;
                InterfaceC6957C interfaceC6957C1115 = interfaceC6957C3;
                i32 = i30;
                c25613qMo31819i.mo31810P(357232113);
                c25613q = c25613qMo31819i;
                interfaceC21233l5 = interfaceC21233l4;
                interfaceC4280iM13994e = m13994e(interfaceC4280i, new C25672c(str), c25665x, interfaceC21233l5, i31, z16, i11, i32, (AbstractC0751f.a) c25613qMo31819i.mo31835y(C21471o0.f69654k), null, null, c20939i, interfaceC6957C1115, null);
                interfaceC6957C4 = interfaceC6957C1115;
                c25613q.m31917Y(z15);
            }
            C9594E0 c9594e15 = C9594E0.f34717a;
            int iHashCode16 = Long.hashCode(c25613q.f88053T);
            InterfaceC4280i interfaceC4280iM6435c16 = C4279h.m6435c(interfaceC4280iM13994e, c25613q);
            InterfaceC25533J0 interfaceC25533J0M31912T16 = c25613q.m31912T();
            InterfaceC21000g.f68439I.getClass();
            aVar = InterfaceC21000g.a.f68441b;
            c25613q.mo31801G();
            if (c25613q.f88052S) {
                c25613q.mo31802H(aVar);
            } else {
                c25613q.mo31828r();
            }
            C25528H1.m31692c(c9594e15, InterfaceC21000g.a.f68445f, c25613q);
            C25528H1.m31692c(interfaceC25533J0M31912T16, InterfaceC21000g.a.f68444e, c25613q);
            C25528H1.m31691b(c25613q, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c16, InterfaceC21000g.a.f68443d, c25613q);
            C25528H1.m31690a(c25613q, Integer.valueOf(iHashCode16), InterfaceC21000g.a.f68446g);
            c25613q.m31917Y(true);
            z12 = z16;
            interfaceC6957C2 = interfaceC6957C4;
            i29 = i31;
            i28 = i32;
            interfaceC21233l3 = interfaceC21233l5;
        } else {
            c25613q = c25613qMo31819i;
            c25613q.mo31803I();
            z12 = z10;
            interfaceC6957C2 = interfaceC6957C;
            i28 = i22;
            interfaceC21233l3 = interfaceC21233l2;
            i29 = i17;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.M
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i13 | 1);
                    InterfaceC6957C interfaceC6957C1116 = interfaceC6957C2;
                    C9634S.m13991b(str, interfaceC4280i, c25665x, interfaceC21233l3, i29, z12, i11, i28, interfaceC6957C1116, (InterfaceC25604n) obj, iM16738m, i14);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:159:0x020c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0272  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v22, types: [bi.x] */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v30 */
    /* JADX WARN: Type inference failed for: r12v2, types: [b0.T1, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r46v1 */
    /* JADX WARN: Type inference failed for: r4v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, z0.t0] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /* JADX INFO: renamed from: c */
    public static final void m13992c(final InterfaceC4280i interfaceC4280i, final C25672c c25672c, final InterfaceC21233l interfaceC21233l, final boolean z10, final Map map, final C25665X c25665x, final int i10, final boolean z11, final int i11, final int i12, final AbstractC0751f.a aVar, final C20939i c20939i, final InterfaceC21233l interfaceC21233l2, InterfaceC25604n interfaceC25604n, final int i13, final int i14) {
        C9639T1 c9639t1;
        InterfaceC21222a interfaceC21222a;
        Pair<List<C25672c.d<C25643A>>, List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>>> pair;
        InterfaceC21233l interfaceC21233l3;
        ?? r10;
        boolean z12;
        Object obj;
        Object c9650x0;
        boolean z13;
        ?? arrayList;
        int i15;
        boolean z14;
        Object obj2;
        ?? Mo31819i = interfaceC25604n.mo31819i(-2118572703);
        int i16 = (i13 & 6) == 0 ? (Mo31819i.mo31809O(interfaceC4280i) ? 4 : 2) | i13 : i13;
        if ((i13 & 48) == 0) {
            i16 |= Mo31819i.mo31809O(c25672c) ? 32 : 16;
        }
        if ((i13 & C13449BR.showDescription) == 0) {
            i16 |= Mo31819i.mo31797C(interfaceC21233l) ? 256 : 128;
        }
        if ((i13 & 3072) == 0) {
            i16 |= Mo31819i.mo31813c(z10) ? 2048 : 1024;
        }
        int i17 = i13 & 24576;
        int i18 = C16311C.ROLE_FLAG_EASY_TO_READ;
        if (i17 == 0) {
            i16 |= Mo31819i.mo31797C(map) ? 16384 : 8192;
        }
        if ((196608 & i13) == 0) {
            i16 |= Mo31819i.mo31809O(c25665x) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
        }
        int i19 = 3;
        if ((i13 & 1572864) == 0) {
            i16 |= Mo31819i.mo31815e(i10) ? 1048576 : 524288;
        }
        if ((i13 & 12582912) == 0) {
            i16 |= Mo31819i.mo31813c(z11) ? 8388608 : 4194304;
        }
        int i20 = 1;
        if ((i13 & 100663296) == 0) {
            i16 |= Mo31819i.mo31815e(i11) ? 67108864 : 33554432;
        }
        if ((i13 & C16311C.ENCODING_PCM_32BIT) == 0) {
            i16 |= Mo31819i.mo31815e(i12) ? 536870912 : 268435456;
        }
        int i21 = (i14 & 6) == 0 ? i14 | (Mo31819i.mo31797C(aVar) ? 4 : 2) : i14;
        if ((i14 & 48) == 0) {
            i21 |= Mo31819i.mo31797C(c20939i) ? 32 : 16;
        }
        int i22 = i16;
        if ((i14 & C13449BR.showDescription) == 0) {
            i21 |= Mo31819i.mo31797C(null) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i21 |= Mo31819i.mo31797C(interfaceC21233l2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            if ((32768 & i14) == 0 ? Mo31819i.mo31809O(null) : Mo31819i.mo31797C(null)) {
                i18 = 16384;
            }
            i21 |= i18;
        }
        int i23 = i21;
        if (Mo31819i.mo31829s(i22 & 1, ((i22 & 306783379) == 306783378 && (i23 & 9363) == 9362) ? false : true)) {
            boolean zM1374o = C0748c.m1374o(c25672c);
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zM1374o) {
                Mo31819i.mo31810P(145641571);
                boolean z15 = (i22 & 112) == 32;
                Object objMo31795A = Mo31819i.mo31795A();
                Object obj3 = objMo31795A;
                if (z15 || objMo31795A == c26305a) {
                    C9639T1 c9639t2 = new C9639T1(c25672c);
                    Mo31819i.mo31830t(c9639t2);
                    obj3 = c9639t2;
                }
                Mo31819i.m31917Y(false);
                c9639t1 = (C9639T1) obj3;
            } else {
                Mo31819i.mo31810P(145707228);
                Mo31819i.m31917Y(false);
                c9639t1 = null;
            }
            if (C0748c.m1374o(c25672c)) {
                Mo31819i.mo31810P(145905443);
                boolean zMo31809O = ((i22 & 112) == 32) | Mo31819i.mo31809O(c9639t1);
                Object objMo31795A2 = Mo31819i.mo31795A();
                if (zMo31809O || objMo31795A2 == c26305a) {
                    z14 = false;
                    C9629Q c9629q = new C9629Q(c9639t1, false ? 1 : 0, c25672c);
                    Mo31819i.mo31830t(c9629q);
                    obj2 = c9629q;
                } else {
                    z14 = false;
                    obj2 = objMo31795A2;
                }
                interfaceC21222a = (InterfaceC21222a) obj2;
                Mo31819i.m31917Y(z14);
            } else {
                Mo31819i.mo31810P(146002721);
                boolean z16 = (i22 & 112) == 32;
                Object objMo31795A3 = Mo31819i.mo31795A();
                Object obj4 = objMo31795A3;
                if (z16 || objMo31795A3 == c26305a) {
                    C1464m c1464m = new C1464m(c25672c, 5);
                    Mo31819i.mo31830t(c1464m);
                    obj4 = c1464m;
                }
                interfaceC21222a = (InterfaceC21222a) obj4;
                Mo31819i.m31917Y(false);
            }
            InterfaceC21222a interfaceC21222a2 = interfaceC21222a;
            if (z10) {
                if (map != null) {
                    Pair<List<C25672c.d<C25643A>>, List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>>> pair2 = C9683h.f35048a;
                    if (map.isEmpty()) {
                        c9639t1 = c9639t1;
                        i23 = i23;
                        pair = C9683h.f35048a;
                    } else {
                        int length = c25672c.f88265b.length();
                        List<C25672c.d<? extends C25672c.a>> list = c25672c.f88264a;
                        if (list != null) {
                            arrayList = new ArrayList(list.size());
                            int size = list.size();
                            int i24 = 0;
                            while (i24 < size) {
                                int i25 = size;
                                C25672c.d<? extends C25672c.a> dVar = list.get(i24);
                                List<C25672c.d<? extends C25672c.a>> list2 = list;
                                if (dVar.f88275a instanceof C25656N) {
                                    i15 = i24;
                                    String str = dVar.f88278d;
                                    if ("androidx.compose.foundation.text.inlineContent".equals(str)) {
                                        int i26 = dVar.f88276b;
                                        int i27 = dVar.f88277c;
                                        if (C25674e.m32028b(0, length, i26, i27)) {
                                            Object obj5 = dVar.f88275a;
                                            C19981l.m26523e(obj5, "null cannot be cast to non-null type androidx.compose.ui.text.StringAnnotation");
                                            arrayList.add(new C25672c.d(((C25656N) obj5).f88218a, i26, i27, str));
                                        }
                                    }
                                } else {
                                    i15 = i24;
                                }
                                i24 = i15 + 1;
                                size = i25;
                                list = list2;
                                length = length;
                            }
                        } else {
                            arrayList = C10085x.f36819a;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        int i28 = 0;
                        ?? r11 = arrayList;
                        for (int size2 = ((Collection) arrayList).size(); i28 < size2; size2 = size2) {
                            C25672c.d dVar2 = (C25672c.d) r11.get(i28);
                            C9615L0 c9615l0 = (C9615L0) map.get(dVar2.f88275a);
                            ?? r46 = r11;
                            if (c9615l0 != null) {
                                C25643A c25643a = c9615l0.f34828a;
                                int i29 = dVar2.f88276b;
                                int i30 = dVar2.f88277c;
                                arrayList2.add(new C25672c.d(i29, i30, c25643a));
                                arrayList3.add(new C25672c.d(i29, i30, c9615l0.f34829b));
                            }
                            i28++;
                            r11 = r46;
                        }
                        pair = new Pair<>(arrayList2, arrayList3);
                    }
                } else {
                    c9639t1 = c9639t1;
                    i23 = i23;
                    pair = C9683h.f35048a;
                }
                interfaceC21233l3 = null;
            } else {
                c9639t1 = c9639t1;
                i23 = i23;
                interfaceC21233l3 = null;
                pair = new Pair<>(null, null);
            }
            List<C25672c.d<C25643A>> listComponent1 = pair.component1();
            List<C25672c.d<InterfaceC21238q<String, InterfaceC25604n, Integer, Unit>>> listComponent2 = pair.component2();
            if (z10) {
                Mo31819i.mo31810P(146318828);
                Object objMo31795A4 = Mo31819i.mo31795A();
                Object obj6 = objMo31795A4;
                if (objMo31795A4 == c26305a) {
                    C25512C0 c25512c0M1093h = C0558f.m1093h(interfaceC21233l3);
                    Mo31819i.mo31830t(c25512c0M1093h);
                    obj6 = c25512c0M1093h;
                }
                Mo31819i.m31917Y(false);
                r10 = (InterfaceC25623t0) obj6;
            } else {
                Mo31819i.mo31810P(146406588);
                Mo31819i.m31917Y(false);
                r10 = interfaceC21233l3;
            }
            if (z10) {
                Mo31819i.mo31810P(146499837);
                boolean zMo31809O2 = Mo31819i.mo31809O(r10);
                Object objMo31795A5 = Mo31819i.mo31795A();
                Object obj7 = objMo31795A5;
                if (zMo31809O2 || objMo31795A5 == c26305a) {
                    C1465n c1465n = new C1465n(r10, i20);
                    Mo31819i.mo31830t(c1465n);
                    obj7 = c1465n;
                }
                interfaceC21233l3 = (InterfaceC21233l) obj7;
                Mo31819i.m31917Y(false);
            } else {
                Mo31819i.mo31810P(146571260);
                Mo31819i.m31917Y(false);
            }
            InterfaceC21233l interfaceC21233l4 = interfaceC21233l3;
            int i31 = (i22 >> 3) & 14;
            ?? r12 = c9639t1;
            C9643V.m14007a(c25672c, c25665x, aVar, listComponent1, Mo31819i, ((i22 >> 12) & 112) | i31 | ((i23 << 6) & 896));
            C25672c c25672c2 = (C25672c) interfaceC21222a2.invoke();
            boolean zMo31797C = Mo31819i.mo31797C(r12) | ((i22 & 896) == 256);
            Object objMo31795A6 = Mo31819i.mo31795A();
            Object obj8 = objMo31795A6;
            if (zMo31797C || objMo31795A6 == c26305a) {
                C2955H c2955h = new C2955H(r12, i19, interfaceC21233l);
                Mo31819i.mo31830t(c2955h);
                obj8 = c2955h;
            }
            InterfaceC4280i interfaceC4280iM13994e = m13994e(interfaceC4280i, c25672c2, c25665x, (InterfaceC21233l) obj8, i10, z11, i11, i12, aVar, listComponent1, interfaceC21233l4, c20939i, null, interfaceC21233l2);
            if (z10) {
                Mo31819i.mo31810P(147927697);
                boolean zMo31797C2 = Mo31819i.mo31797C(r12);
                Object objMo31795A7 = Mo31819i.mo31795A();
                Object obj9 = objMo31795A7;
                if (zMo31797C2 || objMo31795A7 == c26305a) {
                    C2073Q c2073q = new C2073Q(r12, 3);
                    Mo31819i.mo31830t(c2073q);
                    obj9 = c2073q;
                }
                InterfaceC21222a interfaceC21222a3 = (InterfaceC21222a) obj9;
                boolean zMo31809O3 = Mo31819i.mo31809O(r10);
                Object objMo31795A8 = Mo31819i.mo31795A();
                if (zMo31809O3 || objMo31795A8 == c26305a) {
                    z12 = false;
                    C9611K c9611k = new C9611K(r10, 0);
                    Mo31819i.mo31830t(c9611k);
                    obj = c9611k;
                } else {
                    z12 = false;
                    obj = objMo31795A8;
                }
                C9645V1 c9645v1 = new C9645V1(interfaceC21222a3, (InterfaceC21222a) obj);
                Mo31819i.m31917Y(z12);
                c9650x0 = c9645v1;
            } else {
                Mo31819i.mo31810P(147750935);
                boolean zMo31797C3 = Mo31819i.mo31797C(r12);
                Object objMo31795A9 = Mo31819i.mo31795A();
                Object obj10 = objMo31795A9;
                if (zMo31797C3 || objMo31795A9 == c26305a) {
                    C0687e0 c0687e0 = new C0687e0(r12, 4);
                    Mo31819i.mo31830t(c0687e0);
                    obj10 = c0687e0;
                }
                c9650x0 = new C9650X0((InterfaceC21222a) obj10);
                Mo31819i.m31917Y(false);
            }
            int iHashCode = Long.hashCode(Mo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = Mo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM13994e, Mo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar2 = InterfaceC21000g.a.f68441b;
            Mo31819i.mo31801G();
            if (Mo31819i.f88052S) {
                Mo31819i.mo31802H(aVar2);
            } else {
                Mo31819i.mo31828r();
            }
            C25528H1.m31692c(c9650x0, InterfaceC21000g.a.f68445f, Mo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, Mo31819i);
            C25528H1.m31690a(Mo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(Mo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, Mo31819i);
            if (r12 == 0) {
                Mo31819i.mo31810P(-433557001);
                z13 = false;
                Mo31819i.m31917Y(false);
            } else {
                z13 = false;
                Mo31819i.mo31810P(-291080374);
                r12.m13999a(Mo31819i, 0);
                Mo31819i.m31917Y(false);
                Unit unit = Unit.f64582a;
            }
            if (listComponent2 == null) {
                Mo31819i.mo31810P(-433506223);
            } else {
                Mo31819i.mo31810P(-433506222);
                C9683h.m14024a(c25672c, listComponent2, Mo31819i, i31);
                Unit unit2 = Unit.f64582a;
            }
            Mo31819i.m31917Y(z13);
            Mo31819i.m31917Y(true);
        } else {
            Mo31819i.mo31803I();
        }
        C25550S0 c25550s0M31919a0 = Mo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: b0.L
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj11, Object obj12) {
                    ((Integer) obj12).getClass();
                    int iM16738m = C13017o.m16738m(i13 | 1);
                    int iM16738m2 = C13017o.m16738m(i14);
                    C20939i c20939i2 = c20939i;
                    InterfaceC21233l interfaceC21233l5 = interfaceC21233l2;
                    C9634S.m13992c(interfaceC4280i, c25672c, interfaceC21233l, z10, map, c25665x, i10, z11, i11, i12, aVar, c20939i2, interfaceC21233l5, (InterfaceC25604n) obj11, iM16738m, iM16738m2);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public static final ArrayList m13993d(List list, InterfaceC21222a interfaceC21222a) {
        C9651X1 c9651x1;
        if (!((Boolean) interfaceC21222a.invoke()).booleanValue()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC20506Z interfaceC20506Z = (InterfaceC20506Z) list.get(i10);
            Object objMo27064d = interfaceC20506Z.mo27064d();
            C19981l.m26523e(objMo27064d, "null cannot be cast to non-null type androidx.compose.foundation.text.TextRangeLayoutModifier");
            C9636S1 c9636s1 = ((C9654Y1) objMo27064d).f34970a;
            C25659Q c25659q = (C25659Q) c9636s1.f34888a.f34903a.getValue();
            if (c25659q == null) {
                c9651x1 = new C9651X1(0, 0, new C6692Q(1));
            } else {
                C25672c.d dVarM13998c = C9639T1.m13998c(c9636s1.f34889b, c25659q);
                if (dVarM13998c == null) {
                    c9651x1 = new C9651X1(0, 0, new C6693S(2));
                } else {
                    C4297k c4297kM953l = C0514b.m953l(c25659q.m31979j(dVarM13998c.f88276b, dVarM13998c.f88277c).m9442a());
                    c9651x1 = new C9651X1(c4297kM953l.m6489d(), c4297kM953l.m6487b(), new C4393z(c4297kM953l, 3));
                }
            }
            int i11 = c9651x1.f34962a;
            int i12 = c9651x1.f34963b;
            arrayList.add(new Pair(interfaceC20506Z.mo27057z(C4287a.a.m6458b(i11, i11, i12, i12)), c9651x1.f34964c));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC4280i m13994e(InterfaceC4280i interfaceC4280i, C25672c c25672c, C25665X c25665x, InterfaceC21233l interfaceC21233l, int i10, boolean z10, int i11, int i12, AbstractC0751f.a aVar, List list, InterfaceC21233l interfaceC21233l2, C20939i c20939i, InterfaceC6957C interfaceC6957C, InterfaceC21233l interfaceC21233l3) {
        if (c20939i == null) {
            return interfaceC4280i.mo6436d1(InterfaceC4280i.a.f14547a).mo6436d1(new C20944n(c25672c, c25665x, aVar, interfaceC21233l, i10, z10, i11, i12, list, interfaceC21233l2, interfaceC6957C, interfaceC21233l3));
        }
        return interfaceC4280i.mo6436d1(c20939i.f68042e).mo6436d1(new C20937g(c25672c, c25665x, aVar, interfaceC21233l, i10, z10, i11, i12, list, interfaceC21233l2, c20939i, interfaceC6957C));
    }
}
