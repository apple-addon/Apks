package p731k8;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import com.apple.android.music.R;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.C15564i;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.p588ui.components.C16238c;
import com.google.android.exoplayer2.C16311C;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p089E1.C0953M;
import p170I.C2084W;
import p195J3.C2533x;
import p212K.C2980U;
import p212K.C3058w;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p368Rb.C5068n;
import p377S.C5550O0;
import p377S.C5569Y0;
import p377S.C5574a1;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5641x;
import p377S.C5647z;
import p539a0.C8365h;
import p559b1.C9743d;
import p568bc.C9916a;
import p568bc.C9922g;
import p710j8.C19329C;
import p742l2.C20117a;
import p757m1.InterfaceC20508a0;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;
import p920w0.C23880C1;
import p920w0.C23984R1;
import p920w0.C23995S5;
import p984z0.C25519E1;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25613q;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: k8.q1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19832q1 {
    /* JADX WARN: Code duplicated, block: B:100:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:101:0x0200  */
    /* JADX WARN: Code duplicated, block: B:104:0x0211  */
    /* JADX WARN: Code duplicated, block: B:105:0x0227  */
    /* JADX WARN: Code duplicated, block: B:109:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:110:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:113:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:114:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:116:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:117:0x02df  */
    /* JADX WARN: Code duplicated, block: B:120:0x02e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:123:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:126:0x0345  */
    /* JADX WARN: Code duplicated, block: B:127:0x0348  */
    /* JADX WARN: Code duplicated, block: B:130:0x0351 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x0353  */
    /* JADX WARN: Code duplicated, block: B:133:0x035f  */
    /* JADX WARN: Code duplicated, block: B:136:0x03b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:137:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:138:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:143:0x03df  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x0088  */
    /* JADX WARN: Code duplicated, block: B:47:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0093  */
    /* JADX WARN: Code duplicated, block: B:51:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x009c  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ba A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:66:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:68:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00de  */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:83:0x0106  */
    /* JADX WARN: Code duplicated, block: B:85:0x010a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0152  */
    /* JADX WARN: Code duplicated, block: B:89:0x0156  */
    /* JADX WARN: Code duplicated, block: B:92:0x0180  */
    /* JADX WARN: Code duplicated, block: B:93:0x0194  */
    /* JADX WARN: Code duplicated, block: B:95:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:97:0x01c5  */
    /* JADX WARN: Failed to extract var names
    jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r45v1 ??
    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.checkAndRename(ProcessKotlinInternals.java:142)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processInvoke(ProcessKotlinInternals.java:125)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.processMth(ProcessKotlinInternals.java:98)
    	at jadx.core.dex.visitors.kotlin.ProcessKotlinInternals.visit(ProcessKotlinInternals.java:85)
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r12v6, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r12v7, types: [z0.q] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r29v0, types: [z0.n, z0.q] */
    /* JADX WARN: Type inference failed for: r3v17, types: [g8.a] */
    /* JADX WARN: Type inference failed for: r5v25, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v33 */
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
    public static final void m26324a(final C19329C c19329c, C9743d c9743d, final InterfaceC21222a<Unit> onClick, boolean z10, boolean z11, boolean z12, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        C9743d c9743d2;
        int i13;
        boolean z13;
        int i14;
        boolean z14;
        int i15;
        boolean z15;
        int i16;
        C9743d c9743d3;
        boolean z16;
        boolean z17;
        boolean z18;
        Context context;
        InterfaceC4280i.a aVar;
        InterfaceC4280i interfaceC4280iM8197h;
        boolean z19;
        Object objMo31795A;
        C20956E.a aVar2;
        InterfaceC21000g.a.c cVar;
        InterfaceC21000g.a.e eVar;
        InterfaceC21000g.a.b bVar;
        InterfaceC21000g.a.C26255a c26255a;
        InterfaceC21000g.a.d dVar;
        long j10;
        long j11;
        boolean z20;
        InterfaceC21000g.a.c cVar2;
        InterfaceC21000g.a.b bVar2;
        InterfaceC21000g.a.d dVar2;
        InterfaceC4280i.a aVar3;
        ?? r12;
        ?? r10;
        float f10;
        InterfaceC4280i.a aVar4;
        ?? r11;
        String strM3471c;
        ?? r29;
        String strM3471c2;
        ?? r13;
        final boolean z21;
        final boolean z22;
        final boolean z23;
        final C9743d c9743d4;
        InterfaceC4280i interfaceC4280iM8152j;
        ?? r14;
        C25550S0 c25550s0M31919a0;
        C19981l.m26525g(onClick, "onClick");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1236251696);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(c19329c) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i13 = i12 | 48;
            c9743d2 = c9743d;
        } else {
            c9743d2 = c9743d;
            i13 = i12 | (c25613qMo31819i.mo31809O(c9743d2) ? 32 : 16);
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i13 |= c25613qMo31819i.mo31797C(onClick) ? 256 : 128;
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i14 = i13 | 3072;
            z13 = z10;
        } else {
            z13 = z10;
            i14 = i13 | (c25613qMo31819i.mo31813c(z13) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024);
        }
        int i19 = i11 & 16;
        if (i19 == 0) {
            if ((i10 & 24576) == 0) {
                z14 = z11;
                i14 |= c25613qMo31819i.mo31813c(z14) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i15 = i11 & 32;
            if (i15 != 0) {
                i14 |= 196608;
                z15 = z12;
            } else {
                z15 = z12;
                if ((i10 & 196608) == 0) {
                    if (c25613qMo31819i.mo31813c(z15)) {
                        i16 = 131072;
                    } else {
                        i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i14 |= i16;
                }
            }
            if ((i14 & 74899) == 74898 || !c25613qMo31819i.mo31820j()) {
                if (i17 != 0) {
                    c9743d3 = null;
                } else {
                    c9743d3 = c9743d2;
                }
                if (i18 != 0) {
                    z16 = false;
                } else {
                    z16 = z13;
                }
                if (i19 != 0) {
                    z17 = false;
                } else {
                    z17 = z14;
                }
                if (i15 != 0) {
                    z18 = false;
                } else {
                    z18 = z15;
                }
                context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
                aVar = InterfaceC4280i.a.f14547a;
                if (z17) {
                    interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64119b, 0.0f, 2);
                } else {
                    interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64118a, 0.0f, 2);
                }
                InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(interfaceC4280iM8197h, 1.0f);
                c25613qMo31819i.mo31810P(1363709987);
                if ((i14 & 896) == 256) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                objMo31795A = c25613qMo31819i.mo31795A();
                if (z19 || objMo31795A == InterfaceC25604n.a.f87992a) {
                    objMo31795A = new C16238c(1, onClick);
                    c25613qMo31819i.mo31830t(objMo31795A);
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM19296b = ExtensionsKt.m19296b(C2980U.m4801c(interfaceC4280iM8194e, false, null, null, (InterfaceC21222a) objMo31795A, 15), "concert_hub_location_row", c25613qMo31819i);
                C5574a1 c5574a1M8172a = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
                int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM19296b, c25613qMo31819i);
                InterfaceC21000g.f68439I.getClass();
                aVar2 = InterfaceC21000g.a.f68441b;
                c25613qMo31819i.mo31801G();
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                cVar = InterfaceC21000g.a.f68445f;
                C25528H1.m31692c(c5574a1M8172a, cVar, c25613qMo31819i);
                eVar = InterfaceC21000g.a.f68444e;
                C25528H1.m31692c(interfaceC25533J0M31912T, eVar, c25613qMo31819i);
                Integer numValueOf = Integer.valueOf(iHashCode);
                bVar = InterfaceC21000g.a.f68446g;
                C25528H1.m31690a(c25613qMo31819i, numValueOf, bVar);
                c26255a = InterfaceC21000g.a.f68447h;
                C25528H1.m31691b(c25613qMo31819i, c26255a);
                dVar = InterfaceC21000g.a.f68443d;
                C25528H1.m31692c(interfaceC4280iM6435c, dVar, c25613qMo31819i);
                c25613qMo31819i.mo31810P(1140419113);
                if (c9743d3 == null) {
                    z18 = z18;
                    dVar2 = dVar;
                    cVar2 = cVar;
                    aVar3 = aVar;
                    bVar2 = bVar;
                    r10 = 0;
                    r12 = c25613qMo31819i;
                } else {
                    InterfaceC4280i interfaceC4280iM8203n = C5589f1.m8203n(C5550O0.m8152j(aVar, C19835r1.f64122e, 0.0f, 0.0f, 0.0f, 14), C19835r1.f64120c);
                    if (z18) {
                        c25613qMo31819i.mo31810P(-2012362404);
                        j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                    } else {
                        c25613qMo31819i.mo31810P(-2012361044);
                        j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36208r;
                    }
                    c25613qMo31819i.m31917Y(false);
                    InterfaceC4280i interfaceC4280iM4886b = C3058w.m4886b(interfaceC4280iM8203n, j10, C8365h.f29043a);
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                    int iHashCode2 = Long.hashCode(c25613qMo31819i.f88053T);
                    InterfaceC25533J0 interfaceC25533J0M31912T2 = c25613qMo31819i.m31912T();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM4886b, c25613qMo31819i);
                    c25613qMo31819i.mo31801G();
                    int i20 = i14;
                    if (c25613qMo31819i.f88052S) {
                        c25613qMo31819i.mo31802H(aVar2);
                    } else {
                        c25613qMo31819i.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, c25613qMo31819i);
                    C25528H1.m31692c(interfaceC25533J0M31912T2, eVar, c25613qMo31819i);
                    C2533x.m4044f(iHashCode2, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, c25613qMo31819i);
                    if (z18 != 0) {
                        c25613qMo31819i.mo31810P(1352363838);
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l;
                        c25613qMo31819i.m31917Y(false);
                        z20 = false;
                    } else {
                        c25613qMo31819i.mo31810P(1352365272);
                        j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                        z20 = false;
                        c25613qMo31819i.m31917Y(false);
                    }
                    cVar2 = cVar;
                    bVar2 = bVar;
                    dVar2 = dVar;
                    aVar3 = aVar;
                    C23984R1.m30322c(c9743d3, null, C5589f1.m8203n(aVar, 24), j11, c25613qMo31819i, ((i20 >> 3) & 14) | C13449BR.textColorOverride, 0);
                    C25613q c25613q = c25613qMo31819i;
                    c25613q.m31917Y(true);
                    C0953M.m1662c(C5589f1.m8208s(aVar3, C19835r1.f64121d), c25613q);
                    Unit unit = Unit.f64582a;
                    r10 = z20;
                    r12 = c25613q;
                }
                r12.m31917Y(r10);
                f10 = C19835r1.f64122e;
                aVar4 = aVar3;
                InterfaceC4280i interfaceC4280iM8152j2 = C5550O0.m8152j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
                C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, r12, r10);
                int iHashCode3 = Long.hashCode(r12.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T3 = r12.m31912T();
                InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8152j2, r12);
                r12.mo31801G();
                if (r12.f88052S) {
                    r12.mo31802H(aVar2);
                } else {
                    r12.mo31828r();
                }
                C25528H1.m31692c(c5647zM8244a, cVar2, r12);
                C25528H1.m31692c(interfaceC25533J0M31912T3, eVar, r12);
                C2533x.m4044f(iHashCode3, r12, bVar2, r12, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c3, dVar2, r12);
                C15564i.f52666a.getClass();
                C19981l.m26525g(r45, "context");
                if (C20117a.m26661a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                    r11 = 1;
                } else {
                    r11 = r10;
                }
                if (c19329c != null) {
                    strM3471c = c19329c.f61818d;
                } else {
                    strM3471c = null;
                }
                r12.mo31810P(-2012334045);
                if (strM3471c == null) {
                    if (r11 != 0) {
                        strM3471c = C2084W.m3471c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                    } else {
                        strM3471c = C2084W.m3471c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                    }
                }
                String str = strM3471c;
                r12.m31917Y(r10);
                C25519E1 c25519e1 = C5068n.f17226e;
                C25665X c25665xM24823d = ((C9922g) r12.mo31835y(c25519e1)).f36263q.m24823d(r12);
                C25519E1 c25519e2 = C5068n.f17225d;
                r29 = r12;
                C23995S5.m30325b(str, null, ((C9916a) r12.mo31835y(c25519e2)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d, r29, 0, 0, 131066);
                if (c19329c != null) {
                    strM3471c2 = c19329c.f61819e;
                } else {
                    strM3471c2 = null;
                }
                r29.mo31810P(-2012320142);
                if (strM3471c2 == null) {
                    if (r11 != 0) {
                        strM3471c2 = C2084W.m3471c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                    } else {
                        strM3471c2 = C2084W.m3471c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                    }
                }
                String str2 = strM3471c2;
                r29.m31917Y(r10);
                C23995S5.m30325b(str2, null, ((C9916a) r29.mo31835y(c25519e2)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((C9922g) r29.mo31835y(c25519e1)).f36263q.m24823d(r29), r29, 0, 24576, 114682);
                r13 = r29;
                r13.m31917Y(true);
                r13.m31917Y(true);
                if (z16) {
                    if (c9743d3 != null) {
                        interfaceC4280iM8152j = C5550O0.m8152j(aVar4, C19835r1.f64123f, 0.0f, f10, 0.0f, 10);
                    } else {
                        interfaceC4280iM8152j = aVar4;
                    }
                    C23880C1.m30274a(interfaceC4280iM8152j, 0.0f, 0L, r13, 0, 6);
                }
                z21 = z17;
                z22 = z18;
                z23 = z16;
                c9743d4 = c9743d3;
                r14 = r13;
            } else {
                c25613qMo31819i.mo31803I();
                z22 = z15;
                c9743d4 = c9743d2;
                z23 = z13;
                z21 = z14;
                r14 = c25613qMo31819i;
            }
            c25550s0M31919a0 = r14.m31919a0();
            if (c25550s0M31919a0 != null) {
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.p1
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        boolean z24 = z22;
                        C19832q1.m26324a(c19329c, c9743d4, onClick, z23, z21, z24, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i14 |= 24576;
        z14 = z11;
        i15 = i11 & 32;
        if (i15 != 0) {
            i14 |= 196608;
            z15 = z12;
        } else {
            z15 = z12;
            if ((i10 & 196608) == 0) {
                if (c25613qMo31819i.mo31813c(z15)) {
                    i16 = 131072;
                } else {
                    i16 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i14 |= i16;
            }
        }
        if ((i14 & 74899) == 74898) {
            if (i17 != 0) {
                c9743d3 = null;
            } else {
                c9743d3 = c9743d2;
            }
            if (i18 != 0) {
                z16 = false;
            } else {
                z16 = z13;
            }
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (i15 != 0) {
                z18 = false;
            } else {
                z18 = z15;
            }
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            aVar = InterfaceC4280i.a.f14547a;
            if (z17) {
                interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64119b, 0.0f, 2);
            } else {
                interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64118a, 0.0f, 2);
            }
            InterfaceC4280i interfaceC4280iM8194e2 = C5589f1.m8194e(interfaceC4280iM8197h, 1.0f);
            c25613qMo31819i.mo31810P(1363709987);
            if ((i14 & 896) == 256) {
                z19 = true;
            } else {
                z19 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z19) {
                objMo31795A = new C16238c(1, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16238c(1, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM19296b2 = ExtensionsKt.m19296b(C2980U.m4801c(interfaceC4280iM8194e2, false, null, null, (InterfaceC21222a) objMo31795A, 15), "concert_hub_location_row", c25613qMo31819i);
            C5574a1 c5574a1M8172a2 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode4 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T4 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c4 = C4279h.m6435c(interfaceC4280iM19296b2, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a2, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T4, eVar, c25613qMo31819i);
            Integer numValueOf2 = Integer.valueOf(iHashCode4);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf2, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c4, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1140419113);
            if (c9743d3 == null) {
                z18 = z18;
                dVar2 = dVar;
                cVar2 = cVar;
                aVar3 = aVar;
                bVar2 = bVar;
                r10 = 0;
                r12 = c25613qMo31819i;
            } else {
                InterfaceC4280i interfaceC4280iM8203n2 = C5589f1.m8203n(C5550O0.m8152j(aVar, C19835r1.f64122e, 0.0f, 0.0f, 0.0f, 14), C19835r1.f64120c);
                if (z18) {
                    c25613qMo31819i.mo31810P(-2012362404);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                } else {
                    c25613qMo31819i.mo31810P(-2012361044);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36208r;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4886b2 = C3058w.m4886b(interfaceC4280iM8203n2, j10, C8365h.f29043a);
                InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode5 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T5 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c5 = C4279h.m6435c(interfaceC4280iM4886b2, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                int i21 = i14;
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T5, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode5, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c5, dVar, c25613qMo31819i);
                if (z18 != 0) {
                    c25613qMo31819i.mo31810P(1352363838);
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l;
                    c25613qMo31819i.m31917Y(false);
                    z20 = false;
                } else {
                    c25613qMo31819i.mo31810P(1352365272);
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    z20 = false;
                    c25613qMo31819i.m31917Y(false);
                }
                cVar2 = cVar;
                bVar2 = bVar;
                dVar2 = dVar;
                aVar3 = aVar;
                C23984R1.m30322c(c9743d3, null, C5589f1.m8203n(aVar, 24), j11, c25613qMo31819i, ((i21 >> 3) & 14) | C13449BR.textColorOverride, 0);
                C25613q c25613q2 = c25613qMo31819i;
                c25613q2.m31917Y(true);
                C0953M.m1662c(C5589f1.m8208s(aVar3, C19835r1.f64121d), c25613q2);
                Unit unit2 = Unit.f64582a;
                r10 = z20;
                r12 = c25613q2;
            }
            r12.m31917Y(r10);
            f10 = C19835r1.f64122e;
            aVar4 = aVar3;
            InterfaceC4280i interfaceC4280iM8152j3 = C5550O0.m8152j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
            C5647z c5647zM8244a2 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, r12, r10);
            int iHashCode6 = Long.hashCode(r12.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T6 = r12.m31912T();
            InterfaceC4280i interfaceC4280iM6435c6 = C4279h.m6435c(interfaceC4280iM8152j3, r12);
            r12.mo31801G();
            if (r12.f88052S) {
                r12.mo31802H(aVar2);
            } else {
                r12.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a2, cVar2, r12);
            C25528H1.m31692c(interfaceC25533J0M31912T6, eVar, r12);
            C2533x.m4044f(iHashCode6, r12, bVar2, r12, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c6, dVar2, r12);
            C15564i.f52666a.getClass();
            C19981l.m26525g(r45, "context");
            if (C20117a.m26661a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                r11 = 1;
            } else {
                r11 = r10;
            }
            if (c19329c != null) {
                strM3471c = c19329c.f61818d;
            } else {
                strM3471c = null;
            }
            r12.mo31810P(-2012334045);
            if (strM3471c == null) {
                if (r11 != 0) {
                    strM3471c = C2084W.m3471c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                } else {
                    strM3471c = C2084W.m3471c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                }
            }
            String str3 = strM3471c;
            r12.m31917Y(r10);
            C25519E1 c25519e3 = C5068n.f17226e;
            C25665X c25665xM24823d2 = ((C9922g) r12.mo31835y(c25519e3)).f36263q.m24823d(r12);
            C25519E1 c25519e4 = C5068n.f17225d;
            r29 = r12;
            C23995S5.m30325b(str3, null, ((C9916a) r12.mo31835y(c25519e4)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d2, r29, 0, 0, 131066);
            if (c19329c != null) {
                strM3471c2 = c19329c.f61819e;
            } else {
                strM3471c2 = null;
            }
            r29.mo31810P(-2012320142);
            if (strM3471c2 == null) {
                if (r11 != 0) {
                    strM3471c2 = C2084W.m3471c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                } else {
                    strM3471c2 = C2084W.m3471c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                }
            }
            String str4 = strM3471c2;
            r29.m31917Y(r10);
            C23995S5.m30325b(str4, null, ((C9916a) r29.mo31835y(c25519e4)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((C9922g) r29.mo31835y(c25519e3)).f36263q.m24823d(r29), r29, 0, 24576, 114682);
            r13 = r29;
            r13.m31917Y(true);
            r13.m31917Y(true);
            if (z16) {
                if (c9743d3 != null) {
                    interfaceC4280iM8152j = C5550O0.m8152j(aVar4, C19835r1.f64123f, 0.0f, f10, 0.0f, 10);
                } else {
                    interfaceC4280iM8152j = aVar4;
                }
                C23880C1.m30274a(interfaceC4280iM8152j, 0.0f, 0L, r13, 0, 6);
            }
            z21 = z17;
            z22 = z18;
            z23 = z16;
            c9743d4 = c9743d3;
            r14 = r13;
        } else {
            if (i17 != 0) {
                c9743d3 = null;
            } else {
                c9743d3 = c9743d2;
            }
            if (i18 != 0) {
                z16 = false;
            } else {
                z16 = z13;
            }
            if (i19 != 0) {
                z17 = false;
            } else {
                z17 = z14;
            }
            if (i15 != 0) {
                z18 = false;
            } else {
                z18 = z15;
            }
            context = (Context) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            aVar = InterfaceC4280i.a.f14547a;
            if (z17) {
                interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64119b, 0.0f, 2);
            } else {
                interfaceC4280iM8197h = C5589f1.m8197h(aVar, C19835r1.f64118a, 0.0f, 2);
            }
            InterfaceC4280i interfaceC4280iM8194e3 = C5589f1.m8194e(interfaceC4280iM8197h, 1.0f);
            c25613qMo31819i.mo31810P(1363709987);
            if ((i14 & 896) == 256) {
                z19 = true;
            } else {
                z19 = false;
            }
            objMo31795A = c25613qMo31819i.mo31795A();
            if (z19) {
                objMo31795A = new C16238c(1, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                objMo31795A = new C16238c(1, onClick);
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM19296b3 = ExtensionsKt.m19296b(C2980U.m4801c(interfaceC4280iM8194e3, false, null, null, (InterfaceC21222a) objMo31795A, 15), "concert_hub_location_row", c25613qMo31819i);
            C5574a1 c5574a1M8172a3 = C5569Y0.m8172a(C5584e.f18972a, InterfaceC4274c.a.f14530k, c25613qMo31819i, 48);
            int iHashCode7 = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T7 = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c7 = C4279h.m6435c(interfaceC4280iM19296b3, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            aVar2 = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar2);
            } else {
                c25613qMo31819i.mo31828r();
            }
            cVar = InterfaceC21000g.a.f68445f;
            C25528H1.m31692c(c5574a1M8172a3, cVar, c25613qMo31819i);
            eVar = InterfaceC21000g.a.f68444e;
            C25528H1.m31692c(interfaceC25533J0M31912T7, eVar, c25613qMo31819i);
            Integer numValueOf3 = Integer.valueOf(iHashCode7);
            bVar = InterfaceC21000g.a.f68446g;
            C25528H1.m31690a(c25613qMo31819i, numValueOf3, bVar);
            c26255a = InterfaceC21000g.a.f68447h;
            C25528H1.m31691b(c25613qMo31819i, c26255a);
            dVar = InterfaceC21000g.a.f68443d;
            C25528H1.m31692c(interfaceC4280iM6435c7, dVar, c25613qMo31819i);
            c25613qMo31819i.mo31810P(1140419113);
            if (c9743d3 == null) {
                z18 = z18;
                dVar2 = dVar;
                cVar2 = cVar;
                aVar3 = aVar;
                bVar2 = bVar;
                r10 = 0;
                r12 = c25613qMo31819i;
            } else {
                InterfaceC4280i interfaceC4280iM8203n3 = C5589f1.m8203n(C5550O0.m8152j(aVar, C19835r1.f64122e, 0.0f, 0.0f, 0.0f, 14), C19835r1.f64120c);
                if (z18) {
                    c25613qMo31819i.mo31810P(-2012362404);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36170J;
                } else {
                    c25613qMo31819i.mo31810P(-2012361044);
                    j10 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36208r;
                }
                c25613qMo31819i.m31917Y(false);
                InterfaceC4280i interfaceC4280iM4886b3 = C3058w.m4886b(interfaceC4280iM8203n3, j10, C8365h.f29043a);
                InterfaceC20508a0 interfaceC20508a0M8225d3 = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
                int iHashCode8 = Long.hashCode(c25613qMo31819i.f88053T);
                InterfaceC25533J0 interfaceC25533J0M31912T8 = c25613qMo31819i.m31912T();
                InterfaceC4280i interfaceC4280iM6435c8 = C4279h.m6435c(interfaceC4280iM4886b3, c25613qMo31819i);
                c25613qMo31819i.mo31801G();
                int i22 = i14;
                if (c25613qMo31819i.f88052S) {
                    c25613qMo31819i.mo31802H(aVar2);
                } else {
                    c25613qMo31819i.mo31828r();
                }
                C25528H1.m31692c(interfaceC20508a0M8225d3, cVar, c25613qMo31819i);
                C25528H1.m31692c(interfaceC25533J0M31912T8, eVar, c25613qMo31819i);
                C2533x.m4044f(iHashCode8, c25613qMo31819i, bVar, c25613qMo31819i, c26255a);
                C25528H1.m31692c(interfaceC4280iM6435c8, dVar, c25613qMo31819i);
                if (z18 != 0) {
                    c25613qMo31819i.mo31810P(1352363838);
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36202l;
                    c25613qMo31819i.m31917Y(false);
                    z20 = false;
                } else {
                    c25613qMo31819i.mo31810P(1352365272);
                    j11 = ((C9916a) c25613qMo31819i.mo31835y(C5068n.f17225d)).f36216z;
                    z20 = false;
                    c25613qMo31819i.m31917Y(false);
                }
                cVar2 = cVar;
                bVar2 = bVar;
                dVar2 = dVar;
                aVar3 = aVar;
                C23984R1.m30322c(c9743d3, null, C5589f1.m8203n(aVar, 24), j11, c25613qMo31819i, ((i22 >> 3) & 14) | C13449BR.textColorOverride, 0);
                C25613q c25613q3 = c25613qMo31819i;
                c25613q3.m31917Y(true);
                C0953M.m1662c(C5589f1.m8208s(aVar3, C19835r1.f64121d), c25613q3);
                Unit unit3 = Unit.f64582a;
                r10 = z20;
                r12 = c25613q3;
            }
            r12.m31917Y(r10);
            f10 = C19835r1.f64122e;
            aVar4 = aVar3;
            InterfaceC4280i interfaceC4280iM8152j4 = C5550O0.m8152j(aVar4, 0.0f, 0.0f, f10, 0.0f, 11);
            C5647z c5647zM8244a3 = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, r12, r10);
            int iHashCode9 = Long.hashCode(r12.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T9 = r12.m31912T();
            InterfaceC4280i interfaceC4280iM6435c9 = C4279h.m6435c(interfaceC4280iM8152j4, r12);
            r12.mo31801G();
            if (r12.f88052S) {
                r12.mo31802H(aVar2);
            } else {
                r12.mo31828r();
            }
            C25528H1.m31692c(c5647zM8244a3, cVar2, r12);
            C25528H1.m31692c(interfaceC25533J0M31912T9, eVar, r12);
            C2533x.m4044f(iHashCode9, r12, bVar2, r12, c26255a);
            C25528H1.m31692c(interfaceC4280iM6435c9, dVar2, r12);
            C15564i.f52666a.getClass();
            C19981l.m26525g(r45, "context");
            if (C20117a.m26661a(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                r11 = 1;
            } else {
                r11 = r10;
            }
            if (c19329c != null) {
                strM3471c = c19329c.f61818d;
            } else {
                strM3471c = null;
            }
            r12.mo31810P(-2012334045);
            if (strM3471c == null) {
                if (r11 != 0) {
                    strM3471c = C2084W.m3471c(r12, 2042206933, R.string.no_nearby_location_title, r12, r10);
                } else {
                    strM3471c = C2084W.m3471c(r12, 2042301080, R.string.nearby_location_title, r12, r10);
                }
            }
            String str5 = strM3471c;
            r12.m31917Y(r10);
            C25519E1 c25519e5 = C5068n.f17226e;
            C25665X c25665xM24823d3 = ((C9922g) r12.mo31835y(c25519e5)).f36263q.m24823d(r12);
            C25519E1 c25519e6 = C5068n.f17225d;
            r29 = r12;
            C23995S5.m30325b(str5, null, ((C9916a) r12.mo31835y(c25519e6)).f36216z, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665xM24823d3, r29, 0, 0, 131066);
            if (c19329c != null) {
                strM3471c2 = c19329c.f61819e;
            } else {
                strM3471c2 = null;
            }
            r29.mo31810P(-2012320142);
            if (strM3471c2 == null) {
                if (r11 != 0) {
                    strM3471c2 = C2084W.m3471c(r29, 2042640623, R.string.no_nearby_location_description, r29, r10);
                } else {
                    strM3471c2 = C2084W.m3471c(r29, 2042740722, R.string.nearby_location_description, r29, r10);
                }
            }
            String str6 = strM3471c2;
            r29.m31917Y(r10);
            C23995S5.m30325b(str6, null, ((C9916a) r29.mo31835y(c25519e6)).f36161A, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, ((C9922g) r29.mo31835y(c25519e5)).f36263q.m24823d(r29), r29, 0, 24576, 114682);
            r13 = r29;
            r13.m31917Y(true);
            r13.m31917Y(true);
            if (z16) {
                if (c9743d3 != null) {
                    interfaceC4280iM8152j = C5550O0.m8152j(aVar4, C19835r1.f64123f, 0.0f, f10, 0.0f, 10);
                } else {
                    interfaceC4280iM8152j = aVar4;
                }
                C23880C1.m30274a(interfaceC4280iM8152j, 0.0f, 0L, r13, 0, 6);
            }
            z21 = z17;
            z22 = z18;
            z23 = z16;
            c9743d4 = c9743d3;
            r14 = r13;
        }
        c25550s0M31919a0 = r14.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: k8.p1
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    boolean z24 = z22;
                    C19832q1.m26324a(c19329c, c9743d4, onClick, z23, z21, z24, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }
}
