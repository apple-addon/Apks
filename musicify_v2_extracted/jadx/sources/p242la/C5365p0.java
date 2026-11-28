package p242la;

import F3.m;
import F9.k;
import Gj.A;
import H.C1151a;
import I.C1239g;
import I.C1251m;
import I.C1265t0;
import I.D;
import K.C1525b0;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import O1.f;
import Rb.I;
import S.C2057e;
import S.C2062f1;
import S.C2076l;
import S.C2093u;
import S.C2099x;
import S.C2103z;
import S.D0;
import S.InterfaceC2095v;
import Sb.O1;
import Sb.R2;
import Sb.V1;
import Sb.V2;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.L;
import V0.M;
import V0.N;
import V0.d0;
import W.C2661u;
import X0.g;
import Y0.e;
import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.utils.b;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C3282g;
import com.apple.android.music.library3.librarypin.o;
import com.apple.android.music.playback.BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.ui.components.C4344a;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.v;
import p252m1.InterfaceC5434a0;
import p252m1.InterfaceC5453k;
import p268mh.C5511h;
import p268mh.C5525w;
import p268mh.InterfaceC5519p;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.a;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p312p1.C5675o0;
import p338q8.T1;
import p425ui.j;
import p506z0.C6994q;
import p506z0.D1;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.InterfaceC7000t0;
import p506z0.J0;
import p506z0.S0;
import p506z0.V;

/* JADX INFO: renamed from: la.p0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5365p0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f64118a = 4;

    /* JADX INFO: renamed from: la.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements q<InterfaceC2095v, InterfaceC6988n, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ C5382v0 f64119a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f64120b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f64121c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ float f64122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ long f64123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ boolean f64124f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final /* synthetic */ r<C5525w, C5325c, InterfaceC6988n, Integer, Unit> f64125g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C5382v0 c5382v0, boolean z10, boolean z11, float f10, long j10, boolean z12, r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar) {
            this.f64119a = c5382v0;
            this.f64120b = z10;
            this.f64121c = z11;
            this.f64122d = f10;
            this.f64123e = j10;
            this.f64124f = z12;
            this.f64125g = rVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p308oi.q
        public final Unit invoke(InterfaceC2095v interfaceC2095v, InterfaceC6988n interfaceC6988n, Integer num) {
            float f10;
            InterfaceC6988n.a.C0912a c0912a;
            E.a aVar;
            e eVar;
            i iVarK;
            float f11;
            InterfaceC2095v BoxWithConstraints = interfaceC2095v;
            InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
            int iIntValue = num.intValue();
            l.g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC6988n2.O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
                interfaceC6988n2.I();
            } else {
                float fD = BoxWithConstraints.d();
                float f12 = 0;
                if (f.a(fD, f12) > 0) {
                    boolean zE = I.e(interfaceC6988n2);
                    Boolean boolValueOf = Boolean.valueOf(zE);
                    C5382v0 c5382v0 = this.f64119a;
                    String str = c5382v0.f64193b;
                    interfaceC6988n2.P(-136792093);
                    boolean zC = interfaceC6988n2.c(zE) | interfaceC6988n2.c(this.f64120b) | interfaceC6988n2.c(this.f64121c) | interfaceC6988n2.d(fD);
                    Object objA = interfaceC6988n2.A();
                    InterfaceC6988n.a.C0912a c0912a2 = InterfaceC6988n.a.f86081a;
                    if (zC || objA == c0912a2) {
                        f10 = fD;
                        c0912a = c0912a2;
                        C5362o0 c5362o0 = new C5362o0(zE, this.f64120b, this.f64121c, f10, null);
                        interfaceC6988n2.t(c5362o0);
                        objA = c5362o0;
                    } else {
                        c0912a = c0912a2;
                        f10 = fD;
                    }
                    interfaceC6988n2.J();
                    String str2 = c5382v0.f64195d;
                    V.e(boolValueOf, str, str2, (p) objA, interfaceC6988n2);
                    interfaceC6988n2.P(-136771626);
                    boolean zD = interfaceC6988n2.d(f10);
                    Object objA2 = interfaceC6988n2.A();
                    if (zD || objA2 == c0912a) {
                        objA2 = new f(f10 * 1.0f);
                        interfaceC6988n2.t(objA2);
                    }
                    float f13 = ((f) objA2).f14397a;
                    interfaceC6988n2.J();
                    interfaceC6988n2.P(-136754653);
                    float fH = this.f64122d;
                    if (zE != 0) {
                        fH = C5365p0.h(fH, f13 * 2.0f, interfaceC6988n2);
                    }
                    float f14 = fH;
                    interfaceC6988n2.J();
                    float f15 = f10 * 1.0f * f14;
                    float f16 = 2.0f * f15;
                    float f17 = f15 + f16;
                    C5525w c5525wM = Gj.f.m(interfaceC6988n2);
                    float f18 = f10;
                    i.a aVar2 = i.a.f14365a;
                    i iVarI = C2062f1.i(C2062f1.e(aVar2, 1.0f), f17);
                    O0.e eVar2 = c.a.f14339a;
                    InterfaceC5434a0 interfaceC5434a0D = C2076l.d(eVar2, false);
                    int iHashCode = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q = interfaceC6988n2.q();
                    i iVarC = h.c(iVarI, interfaceC6988n2);
                    InterfaceC5563g.f66765I.getClass();
                    E.a aVar3 = InterfaceC5563g.a.f66767b;
                    if (interfaceC6988n2.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar3);
                    } else {
                        interfaceC6988n2.r();
                    }
                    InterfaceC5563g.a.c cVar = InterfaceC5563g.a.f66771f;
                    H1.c(interfaceC5434a0D, cVar, interfaceC6988n2);
                    InterfaceC5563g.a.e eVar3 = InterfaceC5563g.a.f66770e;
                    H1.c(j0Q, eVar3, interfaceC6988n2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
                    H1.a(interfaceC6988n2, numValueOf, bVar);
                    InterfaceC5563g.a.C0784a c0784a = InterfaceC5563g.a.f66773h;
                    H1.b(interfaceC6988n2, c0784a);
                    InterfaceC5563g.a.d dVar = InterfaceC5563g.a.f66769d;
                    H1.c(iVarC, dVar, interfaceC6988n2);
                    String str3 = (str2 == null || A.Q(str2)) ? null : str2;
                    interfaceC6988n2.P(-624319972);
                    boolean zO = interfaceC6988n2.O(str3);
                    Object objA3 = interfaceC6988n2.A();
                    if (zO || objA3 == c0912a) {
                        objA3 = C4.f.h(Boolean.FALSE);
                        interfaceC6988n2.t(objA3);
                    }
                    InterfaceC7000t0 interfaceC7000t0 = (InterfaceC7000t0) objA3;
                    interfaceC6988n2.J();
                    e eVarA = N.a(interfaceC6988n2);
                    String str4 = str3;
                    D1 d1B = C1239g.b(((Boolean) interfaceC7000t0.getValue()).booleanValue() ? 0.0f : 1.0f, C1251m.f(BR.sidePadding, 0, D.f6594a, 2), "ArtistHeaderPosterAlpha", interfaceC6988n2, 3072, 20);
                    R2 r2B = V2.b(c5382v0.f64193b, f18, f13, 1.0f, p199j7.a.SPECIFIC_RECTANGLE.a(), interfaceC6988n2);
                    D1 d1C = V2.c(r2B, "ArtistHeaderStillReveal", interfaceC6988n2);
                    interfaceC6988n2.P(-624233896);
                    boolean zO2 = interfaceC6988n2.O(d1B) | interfaceC6988n2.O(d1C);
                    Object objA4 = interfaceC6988n2.A();
                    if (zO2 || objA4 == c0912a) {
                        objA4 = new b(d1B, 4, d1C);
                        interfaceC6988n2.t(objA4);
                    }
                    p308oi.a aVar4 = (p308oi.a) objA4;
                    interfaceC6988n2.J();
                    D1 d1J = C5365p0.j(((Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp, this.f64123e, f15, this.f64124f, !zE, f13, interfaceC6988n2, 0, 4);
                    i totalHeight = C2062f1.e(aVar2, 1.0f);
                    j2 j2Var = T0.f63742a;
                    l.g(totalHeight, "$this$totalHeight");
                    i iVarF = C2062f1.f(totalHeight, f17);
                    interfaceC6988n2.P(-624185912);
                    boolean zO3 = interfaceC6988n2.O(d1J);
                    Object objA5 = interfaceC6988n2.A();
                    if (zO3 || objA5 == c0912a) {
                        objA5 = new C1525b0(d1J, 9);
                        interfaceC6988n2.t(objA5);
                    }
                    interfaceC6988n2.J();
                    i iVarC2 = S0.l.c(iVarF, (p308oi.l) objA5);
                    InterfaceC5434a0 interfaceC5434a0D2 = C2076l.d(eVar2, false);
                    int iHashCode2 = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q2 = interfaceC6988n2.q();
                    i iVarC3 = h.c(iVarC2, interfaceC6988n2);
                    if (interfaceC6988n2.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        aVar = aVar3;
                        interfaceC6988n2.H(aVar);
                    } else {
                        aVar = aVar3;
                        interfaceC6988n2.r();
                    }
                    H1.c(interfaceC5434a0D2, cVar, interfaceC6988n2);
                    H1.c(j0Q2, eVar3, interfaceC6988n2);
                    k.e(iHashCode2, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
                    H1.c(iVarC3, dVar, interfaceC6988n2);
                    i iVarE = C2062f1.e(aVar2, 1.0f);
                    C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
                    int iHashCode3 = Long.hashCode(interfaceC6988n2.m());
                    J0 j0Q3 = interfaceC6988n2.q();
                    i iVarC4 = h.c(iVarE, interfaceC6988n2);
                    if (interfaceC6988n2.k() == null) {
                        K.g();
                        throw null;
                    }
                    interfaceC6988n2.G();
                    if (interfaceC6988n2.g()) {
                        interfaceC6988n2.H(aVar);
                    } else {
                        interfaceC6988n2.r();
                    }
                    H1.c(c2103zA, cVar, interfaceC6988n2);
                    H1.c(j0Q3, eVar3, interfaceC6988n2);
                    k.e(iHashCode3, interfaceC6988n2, bVar, interfaceC6988n2, c0784a);
                    H1.c(iVarC4, dVar, interfaceC6988n2);
                    interfaceC6988n2.P(1661638214);
                    boolean zO4 = interfaceC6988n2.O(interfaceC7000t0);
                    Object objA6 = interfaceC6988n2.A();
                    if (zO4 || objA6 == c0912a) {
                        objA6 = new C3282g(interfaceC7000t0, 6);
                        interfaceC6988n2.t(objA6);
                    }
                    p308oi.l lVar = (p308oi.l) objA6;
                    interfaceC6988n2.J();
                    InterfaceC5453k interfaceC5453k = f14 > 1.0f ? InterfaceC5453k.a.f64979a : InterfaceC5453k.a.f64982d;
                    i iVarF2 = C2062f1.f(C2062f1.e(aVar2, 1.0f), f15);
                    interfaceC6988n2.P(1661700673);
                    if (zE) {
                        interfaceC6988n2.P(1661704241);
                        eVar = eVarA;
                        boolean zC2 = interfaceC6988n2.C(eVar);
                        Object objA7 = interfaceC6988n2.A();
                        if (zC2 || objA7 == c0912a) {
                            objA7 = new C1265t0(eVar, 8);
                            interfaceC6988n2.t(objA7);
                        }
                        interfaceC6988n2.J();
                        iVarK = Gj.f.k(S0.l.b(aVar2, (p308oi.l) objA7), c5525wM, 0.0f, 6);
                    } else {
                        eVar = eVarA;
                        iVarK = aVar2;
                    }
                    interfaceC6988n2.J();
                    C5365p0.c(c5382v0, str4, r2B, aVar4, lVar, f13, f14, interfaceC5453k, iVarF2.d1(iVarK), interfaceC6988n2, 0);
                    InterfaceC6988n interfaceC6988n3 = interfaceC6988n2;
                    interfaceC6988n3.P(1661744755);
                    if (zE) {
                        Comparable comparableK = o.k(new f(f16), new f((d1J.f63514b + C5322b.f63859b) - f15));
                        f fVar = new f(f12);
                        if (comparableK.compareTo(fVar) < 0) {
                            comparableK = fVar;
                        }
                        i iVarK2 = Gj.f.k(C2062f1.e(aVar2, 1.0f), c5525wM, 0.0f, 6);
                        Y0.i iVar = e.f26541y;
                        f11 = f15;
                        C5365p0.d(eVar, f11, f16, ((f) comparableK).f14397a, iVarK2, interfaceC6988n3, 8);
                        interfaceC6988n3 = interfaceC6988n3;
                    } else {
                        f11 = f15;
                    }
                    interfaceC6988n3.J();
                    interfaceC6988n3.u();
                    this.f64125g.invoke(c5525wM, new C5325c(C5365p0.i(f13, f11), f17, f18, d1J.f63514b, Float.POSITIVE_INFINITY), interfaceC6988n3, 0);
                    interfaceC6988n3.u();
                    interfaceC6988n3.u();
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0061  */
    /* JADX WARN: Code duplicated, block: B:39:0x0069  */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0070  */
    /* JADX WARN: Code duplicated, block: B:45:0x0078  */
    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x007f  */
    /* JADX WARN: Code duplicated, block: B:51:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:56:0x0096  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:66:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:76:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d2 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:89:0x0119  */
    /* JADX WARN: Code duplicated, block: B:92:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x00a6, please report this as an issue */
    public static final void a(final C5382v0 headerInfo, final long j10, final i iVar, boolean z10, final float f10, r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar, InterfaceC6988n interfaceC6988n, final int i10, final int i11) {
        int i12;
        boolean z11;
        float f11;
        int i13;
        r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar2;
        int i14;
        final boolean z12;
        r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar3;
        String str;
        boolean z13;
        i iVar2;
        C6994q c6994q;
        final boolean z14;
        final r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar4;
        S0 s0A0;
        int i15;
        l.g(headerInfo, "headerInfo");
        C6994q c6994qI = interfaceC6988n.i(-860708072);
        if ((i10 & 6) == 0) {
            i12 = (c6994qI.O(headerInfo) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c6994qI.f(j10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i12 |= c6994qI.O(iVar) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                i12 |= c6994qI.c(z11) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                f11 = f10;
                if (c6994qI.d(f11)) {
                    i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            } else {
                f11 = f10;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    rVar2 = rVar;
                    if (c6994qI.C(rVar2)) {
                        i14 = 131072;
                    } else {
                        i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                if ((i12 & 74899) == 74898 || !c6994qI.j()) {
                    if (i16 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        rVar3 = H1.f63561a;
                    } else {
                        rVar3 = rVar2;
                    }
                    str = headerInfo.f64193b;
                    if (str != null || A.Q(str)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z15 = !z13;
                    String str2 = headerInfo.f64195d;
                    boolean z16 = str2 != null || A.Q(str2);
                    boolean z17 = !z16;
                    if (!z13 && z16) {
                        S0 s0A1 = c6994qI.a0();
                        if (s0A1 != null) {
                            final float f12 = f11;
                            final r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar5 = rVar3;
                            s0A1.f85921d = new p() { // from class: la.h0
                                @Override // p308oi.p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM = o.m(i10 | 1);
                                    r rVar6 = rVar5;
                                    C5365p0.a(headerInfo, j10, iVar, z12, f12, rVar6, (InterfaceC6988n) obj, iM, i11);
                                    return Unit.f62964a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    iVar2 = iVar;
                    boolean z18 = z12;
                    r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar6 = rVar3;
                    c6994q = c6994qI;
                    C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z15, z17, f10, j10, z18, rVar6), c6994qI), c6994q, 3072, 6);
                    z14 = z18;
                    rVar4 = rVar6;
                } else {
                    c6994qI.I();
                    z14 = z11;
                    rVar4 = rVar2;
                    iVar2 = iVar;
                    c6994q = c6994qI;
                }
                s0A0 = c6994q.a0();
                if (s0A0 != null) {
                    final i iVar3 = iVar2;
                    s0A0.f85921d = new p() { // from class: la.i0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM = o.m(i10 | 1);
                            r rVar7 = rVar4;
                            C5365p0.a(headerInfo, j10, iVar3, z14, f10, rVar7, (InterfaceC6988n) obj, iM, i11);
                            return Unit.f62964a;
                        }
                    };
                }
            }
            i12 |= 196608;
            rVar2 = rVar;
            if ((i12 & 74899) == 74898) {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    rVar3 = H1.f63561a;
                } else {
                    rVar3 = rVar2;
                }
                str = headerInfo.f64193b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z19 = !z13;
                String str3 = headerInfo.f64195d;
                if (str3 != null) {
                }
                boolean z110 = !z16;
                if (!z13) {
                }
                iVar2 = iVar;
                boolean z111 = z12;
                r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar7 = rVar3;
                c6994q = c6994qI;
                C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z19, z110, f10, j10, z111, rVar7), c6994qI), c6994q, 3072, 6);
                z14 = z111;
                rVar4 = rVar7;
            } else {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    rVar3 = H1.f63561a;
                } else {
                    rVar3 = rVar2;
                }
                str = headerInfo.f64193b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z112 = !z13;
                String str4 = headerInfo.f64195d;
                if (str4 != null) {
                }
                boolean z113 = !z16;
                if (!z13) {
                }
                iVar2 = iVar;
                boolean z114 = z12;
                r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar8 = rVar3;
                c6994q = c6994qI;
                C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z112, z113, f10, j10, z114, rVar8), c6994qI), c6994q, 3072, 6);
                z14 = z114;
                rVar4 = rVar8;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                final i iVar4 = iVar2;
                s0A0.f85921d = new p() { // from class: la.i0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        r rVar9 = rVar4;
                        C5365p0.a(headerInfo, j10, iVar4, z14, f10, rVar9, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 3072;
        z11 = z10;
        if ((i10 & 24576) == 0) {
            f11 = f10;
            if (c6994qI.d(f11)) {
                i15 = C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i15 = C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i15;
        } else {
            f11 = f10;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                rVar2 = rVar;
                if (c6994qI.C(rVar2)) {
                    i14 = 131072;
                } else {
                    i14 = C.DEFAULT_BUFFER_SEGMENT_SIZE;
                }
                i12 |= i14;
            }
            if ((i12 & 74899) == 74898) {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    rVar3 = H1.f63561a;
                } else {
                    rVar3 = rVar2;
                }
                str = headerInfo.f64193b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z115 = !z13;
                String str5 = headerInfo.f64195d;
                if (str5 != null) {
                }
                boolean z116 = !z16;
                if (!z13) {
                }
                iVar2 = iVar;
                boolean z117 = z12;
                r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar9 = rVar3;
                c6994q = c6994qI;
                C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z115, z116, f10, j10, z117, rVar9), c6994qI), c6994q, 3072, 6);
                z14 = z117;
                rVar4 = rVar9;
            } else {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    rVar3 = H1.f63561a;
                } else {
                    rVar3 = rVar2;
                }
                str = headerInfo.f64193b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z118 = !z13;
                String str6 = headerInfo.f64195d;
                if (str6 != null) {
                }
                boolean z119 = !z16;
                if (!z13) {
                }
                iVar2 = iVar;
                boolean z1110 = z12;
                r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar10 = rVar3;
                c6994q = c6994qI;
                C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z118, z119, f10, j10, z1110, rVar10), c6994qI), c6994q, 3072, 6);
                z14 = z1110;
                rVar4 = rVar10;
            }
            s0A0 = c6994q.a0();
            if (s0A0 != null) {
                final i iVar5 = iVar2;
                s0A0.f85921d = new p() { // from class: la.i0
                    @Override // p308oi.p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM = o.m(i10 | 1);
                        r rVar11 = rVar4;
                        C5365p0.a(headerInfo, j10, iVar5, z14, f10, rVar11, (InterfaceC6988n) obj, iM, i11);
                        return Unit.f62964a;
                    }
                };
            }
        }
        i12 |= 196608;
        rVar2 = rVar;
        if ((i12 & 74899) == 74898) {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                rVar3 = H1.f63561a;
            } else {
                rVar3 = rVar2;
            }
            str = headerInfo.f64193b;
            if (str != null) {
                z13 = true;
            } else {
                z13 = true;
            }
            boolean z1111 = !z13;
            String str7 = headerInfo.f64195d;
            if (str7 != null) {
            }
            boolean z1112 = !z16;
            if (!z13) {
            }
            iVar2 = iVar;
            boolean z1113 = z12;
            r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar11 = rVar3;
            c6994q = c6994qI;
            C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z1111, z1112, f10, j10, z1113, rVar11), c6994qI), c6994q, 3072, 6);
            z14 = z1113;
            rVar4 = rVar11;
        } else {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                rVar3 = H1.f63561a;
            } else {
                rVar3 = rVar2;
            }
            str = headerInfo.f64193b;
            if (str != null) {
                z13 = true;
            } else {
                z13 = true;
            }
            boolean z1114 = !z13;
            String str8 = headerInfo.f64195d;
            if (str8 != null) {
            }
            boolean z1115 = !z16;
            if (!z13) {
            }
            iVar2 = iVar;
            boolean z1116 = z12;
            r<? super C5525w, ? super C5325c, ? super InterfaceC6988n, ? super Integer, Unit> rVar12 = rVar3;
            c6994q = c6994qI;
            C2093u.a(C2062f1.u(C2062f1.e(iVar2, 1.0f), c.a.f14348j, true), null, H0.i.c(490770158, true, new a(headerInfo, z1114, z1115, f10, j10, z1116, rVar12), c6994qI), c6994q, 3072, 6);
            z14 = z1116;
            rVar4 = rVar12;
        }
        s0A0 = c6994q.a0();
        if (s0A0 != null) {
            final i iVar6 = iVar2;
            s0A0.f85921d = new p() { // from class: la.i0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    r rVar13 = rVar4;
                    C5365p0.a(headerInfo, j10, iVar6, z14, f10, rVar13, (InterfaceC6988n) obj, iM, i11);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void b(final C5525w hazeState, final C5325c geometry, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        float f10;
        float fSqrt;
        l.g(hazeState, "hazeState");
        l.g(geometry, "geometry");
        C6994q c6994qI = interfaceC6988n.i(2048026254);
        if ((i10 & 6) == 0) {
            i11 = (c6994qI.O(hazeState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.O(geometry) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c6994qI.j()) {
            c6994qI.I();
        } else {
            if (!I.e(c6994qI)) {
                S0 s0A0 = c6994qI.a0();
                if (s0A0 != null) {
                    s0A0.f85921d = new p() { // from class: la.g0
                        @Override // p308oi.p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            int iM = o.m(i10 | 1);
                            C5365p0.b(hazeState, geometry, (InterfaceC6988n) obj, iM);
                            return Unit.f62964a;
                        }
                    };
                    return;
                }
                return;
            }
            O1.c cVar = (O1.c) c6994qI.y(C5675o0.f67966h);
            float f11 = ((Configuration) c6994qI.y(AndroidCompositionLocals_androidKt.f29971a)).screenHeightDp;
            float f12 = geometry.f63875a;
            float f13 = f12 * 2.0f;
            float fA1 = cVar.A1(f13);
            float f14 = geometry.f63877c;
            float f15 = fA1 * 0.4f;
            float fA2 = (cVar.A1(f14) / 2.0f) / 2.0f;
            float f16 = (f15 * f15) - (fA2 * fA2);
            float fR1 = cVar.r1(f16 > 0.0f ? (float) Math.sqrt(f16) : 0.0f);
            f fVar = new f(f11);
            float f17 = C5322b.f63859b;
            float f18 = geometry.f63878d;
            f fVar2 = new f(((f) o.k(fVar, new f(f17 + f18))).f14397a - fR1);
            float f19 = 0;
            f fVar3 = new f(f19);
            if (fVar2.compareTo(fVar3) < 0) {
                fVar2 = fVar3;
            }
            float f20 = fVar2.f14397a;
            if (f.a(f20, f19) <= 0) {
                S0 s0A1 = c6994qI.a0();
                if (s0A1 != null) {
                    s0A1.f85921d = new r(i10, 1, hazeState, geometry);
                    return;
                }
                return;
            }
            f fVar4 = (f) o.k(new f(f18), o.k(new f(f11), new f(geometry.f63879e)));
            c6994qI.P(860739932);
            boolean zO = c6994qI.O(cVar) | c6994qI.d(f12) | c6994qI.d(fR1) | c6994qI.d(f20);
            Object objA = c6994qI.A();
            InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
            if (zO || objA == c0912a) {
                float fA3 = cVar.A1(f20);
                f10 = 0.0f;
                Pair[] pairArr = (Pair[]) C5322b.f63858a.toArray(new Pair[0]);
                objA = e((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fA3 > 0.0f ? (-cVar.A1(fR1)) / fA3 : 0.0f, fA3 > 0.0f ? cVar.A1(f13) / fA3 : 0.0f);
                c6994qI.t(objA);
            } else {
                f10 = 0.0f;
            }
            d0 d0Var = (d0) objA;
            c6994qI.Y(false);
            c6994qI.P(860814107);
            boolean zO2 = c6994qI.O(cVar);
            float f21 = fVar4.f14397a;
            boolean zD = c6994qI.d(f12) | zO2 | c6994qI.d(f21) | c6994qI.d(f14);
            Object objA2 = c6994qI.A();
            if (zD || objA2 == c0912a) {
                List<Pair<Float, C2558y>> list = C5322b.f63858a;
                float fA4 = cVar.A1(f21);
                float fA5 = cVar.A1(f14);
                float fA6 = cVar.A1(f13);
                if (fA6 <= f10) {
                    fSqrt = f10;
                } else {
                    float f22 = (fA5 / 2.0f) / 2.0f;
                    fSqrt = ((float) Math.sqrt((f22 * f22) + (fA4 * fA4))) / fA6;
                }
                objA2 = g(cVar.A1(f(fSqrt, list) * 339.19998f));
                c6994qI.t(objA2);
            }
            InterfaceC5519p interfaceC5519p = (InterfaceC5519p) objA2;
            c6994qI.Y(false);
            i iVarF = C2062f1.f(D0.c(C2062f1.e(i.a.f14365a, 1.0f), f10, fR1, 1), f20);
            c6994qI.P(860847712);
            boolean zC = c6994qI.C(interfaceC5519p) | c6994qI.O(d0Var);
            Object objA3 = c6994qI.A();
            if (zC || objA3 == c0912a) {
                objA3 = new C2661u(interfaceC5519p, 3, d0Var);
                c6994qI.t(objA3);
            }
            c6994qI.Y(false);
            C2076l.a(C5511h.b(iVarF, hazeState, null, (p308oi.l) objA3, 2), c6994qI, 0);
        }
        S0 s0A2 = c6994qI.a0();
        if (s0A2 != null) {
            s0A2.f85921d = new C4344a(i10, 1, hazeState, geometry);
        }
    }

    public static final void c(final C5382v0 c5382v0, final String str, final R2 r10, final p308oi.a aVar, final p308oi.l lVar, final float f10, final float f11, final InterfaceC5453k interfaceC5453k, final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        C6994q c6994qI = interfaceC6988n.i(-442533301);
        int i11 = i10 | (c6994qI.O(c5382v0) ? 4 : 2) | (c6994qI.O(str) ? 32 : 16) | (c6994qI.O(r10) ? 256 : 128) | (c6994qI.C(aVar) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c6994qI.C(lVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ) | (c6994qI.d(f10) ? 131072 : C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c6994qI.d(f11) ? 1048576 : 524288) | (c6994qI.O(interfaceC5453k) ? 8388608 : 4194304) | (c6994qI.O(iVar) ? 67108864 : 33554432);
        if ((i11 & 38347923) == 38347922 && c6994qI.j()) {
            c6994qI.I();
        } else if (str != null) {
            c6994qI.P(-273798363);
            i iVarG = Kf.f.g(iVar);
            InterfaceC5434a0 interfaceC5434a0D = C2076l.d(c.a.f14343e, false);
            int iHashCode = Long.hashCode(c6994qI.f86140T);
            J0 j0T = c6994qI.T();
            i iVarC = h.c(iVarG, c6994qI);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar2 = InterfaceC5563g.a.f66767b;
            c6994qI.G();
            if (c6994qI.f86139S) {
                c6994qI.H(aVar2);
            } else {
                c6994qI.r();
            }
            H1.c(interfaceC5434a0D, InterfaceC5563g.a.f66771f, c6994qI);
            H1.c(j0T, InterfaceC5563g.a.f66770e, c6994qI);
            H1.a(c6994qI, Integer.valueOf(iHashCode), InterfaceC5563g.a.f66772g);
            H1.b(c6994qI, InterfaceC5563g.a.f66773h);
            H1.c(iVarC, InterfaceC5563g.a.f66769d, c6994qI);
            i.a aVar3 = i.a.f14365a;
            i iVarA = S.J0.a(C2062f1.f(aVar3, f10), 1.0f, true);
            c6994qI.P(-1415887607);
            boolean z10 = (i11 & 3670016) == 1048576;
            Object objA = c6994qI.A();
            if (z10 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: la.l0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        M graphicsLayer = (M) obj;
                        l.g(graphicsLayer, "$this$graphicsLayer");
                        C5365p0.l(graphicsLayer, f11);
                        return Unit.f62964a;
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            V1.a(L.a(iVarA, (p308oi.l) objA), str, c5382v0.f64198g, c5382v0.f64192a, "EditorialHero", O1.PlainTexture, lVar, c6994qI, (i11 & 112) | 221184 | ((i11 << 6) & 3670016), 0);
            V2.a(r10, c5382v0.f64197f, interfaceC5453k, C2062f1.d(aVar3, 1.0f), aVar, c6994qI, ((i11 >> 6) & 14) | 3072 | ((i11 >> 15) & 896) | ((i11 << 3) & 57344));
            c6994qI.Y(true);
            c6994qI.Y(false);
        } else {
            c6994qI.P(-270877481);
            int i12 = i11 >> 15;
            V2.a(r10, c5382v0.f64197f, interfaceC5453k, iVar, aVar, c6994qI, ((i11 >> 6) & 14) | (i12 & 896) | (i12 & 7168) | ((i11 << 3) & 57344));
            c6994qI.Y(false);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p(str, r10, aVar, lVar, f10, f11, interfaceC5453k, iVar, i10) { // from class: la.m0

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public final /* synthetic */ String f64067b;

                /* JADX INFO: renamed from: c, reason: collision with root package name */
                public final /* synthetic */ R2 f64068c;

                /* JADX INFO: renamed from: d, reason: collision with root package name */
                public final /* synthetic */ a f64069d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                public final /* synthetic */ p308oi.l f64070e;

                /* JADX INFO: renamed from: f, reason: collision with root package name */
                public final /* synthetic */ float f64071f;

                /* JADX INFO: renamed from: g, reason: collision with root package name */
                public final /* synthetic */ float f64072g;

                /* JADX INFO: renamed from: h, reason: collision with root package name */
                public final /* synthetic */ InterfaceC5453k f64073h;

                /* JADX INFO: renamed from: j, reason: collision with root package name */
                public final /* synthetic */ i f64074j;

                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(1);
                    R2 r11 = this.f64068c;
                    InterfaceC5453k interfaceC5453k2 = this.f64073h;
                    i iVar2 = this.f64074j;
                    C5365p0.c(this.f64066a, this.f64067b, r11, this.f64069d, this.f64070e, this.f64071f, this.f64072g, interfaceC5453k2, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final void d(final e heroLayer, final float f10, final float f11, final float f12, final i iVar, InterfaceC6988n interfaceC6988n, final int i10) {
        int i11;
        l.g(heroLayer, "heroLayer");
        C6994q c6994qI = interfaceC6988n.i(1326701594);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c6994qI.O(heroLayer) : c6994qI.C(heroLayer) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c6994qI.d(f10) ? 32 : 16;
        }
        if ((i10 & BR.showDescription) == 0) {
            i11 |= c6994qI.d(f11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c6994qI.d(f12) ? C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c6994qI.O(iVar) ? C.ROLE_FLAG_HAS_CHAPTER_TRACK : C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c6994qI.j()) {
            c6994qI.I();
        } else {
            float fR1 = ((O1.c) c6994qI.y(C5675o0.f67966h)).r1(1.0f);
            boolean z10 = true;
            i iVarG = Kf.f.g(C2062f1.f(D0.c(iVar, 0.0f, -fR1, 1), fR1 + f12));
            c6994qI.P(-226459506);
            boolean z11 = ((i11 & 112) == 32) | ((i11 & 896) == 256);
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c6994qI.C(heroLayer))) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objA = c6994qI.A();
            if (z12 || objA == InterfaceC6988n.a.f86081a) {
                objA = new p308oi.l() { // from class: la.j0
                    @Override // p308oi.l
                    public final Object invoke(Object obj) {
                        e eVar = heroLayer;
                        X0.c drawWithContent = (X0.c) obj;
                        l.g(drawWithContent, "$this$drawWithContent");
                        float fA1 = drawWithContent.A1(f10);
                        if (fA1 <= 0.0f) {
                            return Unit.f62964a;
                        }
                        float fA2 = drawWithContent.A1(f11);
                        float f13 = fA2 / fA1;
                        X0.a.b bVarE1 = drawWithContent.E1();
                        long jD = bVarE1.d();
                        bVarE1.a().save();
                        try {
                            X0.b bVar = bVarE1.f25374a;
                            g.e(bVar, 0.0f, fA2 - (8.0f * f13), 1);
                            bVar.b(1.0f, -f13, 0L);
                            Y0.g.a(drawWithContent, eVar);
                            return Unit.f62964a;
                        } finally {
                            C1151a.i(bVarE1, jD);
                        }
                    }
                };
                c6994qI.t(objA);
            }
            c6994qI.Y(false);
            C2076l.a(S0.l.c(iVarG, (p308oi.l) objA), c6994qI, 0);
        }
        S0 s0A0 = c6994qI.a0();
        if (s0A0 != null) {
            s0A0.f85921d = new p() { // from class: la.k0
                @Override // p308oi.p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM = o.m(i10 | 1);
                    float f13 = f12;
                    i iVar2 = iVar;
                    C5365p0.d(heroLayer, f10, f11, f13, iVar2, (InterfaceC6988n) obj, iM);
                    return Unit.f62964a;
                }
            };
        }
    }

    public static final C5368q0 e(Pair[] colorStops, float f10, float f11) {
        l.g(colorStops, "colorStops");
        ArrayList arrayList = new ArrayList(colorStops.length);
        for (Pair pair : colorStops) {
            arrayList.add(Float.valueOf(((Number) pair.getFirst()).floatValue()));
        }
        ArrayList arrayList2 = new ArrayList(colorStops.length);
        for (Pair pair2 : colorStops) {
            arrayList2.add(new C2558y(((C2558y) pair2.getSecond()).f23313a));
        }
        return new C5368q0(f10, f11, arrayList2, arrayList);
    }

    public static final float f(float f10, List stops) {
        l.g(stops, "stops");
        Pair pair = (Pair) v.b0(stops);
        if (f10 <= ((Number) pair.getFirst()).floatValue()) {
            return C2558y.d(((C2558y) pair.getSecond()).f23313a);
        }
        int size = stops.size();
        for (int i10 = 1; i10 < size; i10++) {
            Pair pair2 = (Pair) stops.get(i10);
            float fFloatValue = ((Number) pair2.component1()).floatValue();
            long j10 = ((C2558y) pair2.component2()).f23313a;
            if (f10 <= fFloatValue) {
                Pair pair3 = (Pair) stops.get(i10 - 1);
                float fFloatValue2 = ((Number) pair3.component1()).floatValue();
                long j11 = ((C2558y) pair3.component2()).f23313a;
                float f11 = fFloatValue - fFloatValue2;
                if (f11 <= 0.0f) {
                    return C2558y.d(j10);
                }
                return (((f10 - fFloatValue2) / f11) * (C2558y.d(j10) - C2558y.d(j11))) + C2558y.d(j11);
            }
        }
        return C2558y.d(((C2558y) ((Pair) v.l0(stops)).getSecond()).f23313a);
    }

    public static final InterfaceC5519p g(float f10) {
        if (f10 <= 150.0f) {
            return InterfaceC5519p.c.f65595a;
        }
        float f11 = 150.0f / f10;
        if (f11 < 0.5f) {
            f11 = 0.5f;
        }
        if (f11 <= 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("scale needs to be in the range 0 < x <= 1f");
        }
        return new InterfaceC5519p.b(f11);
    }

    public static final float h(float f10, float f11, InterfaceC6988n interfaceC6988n) {
        interfaceC6988n.P(-820314541);
        if (f.a(f11, 0) <= 0) {
            interfaceC6988n.J();
            return f10;
        }
        float fR1 = ((O1.c) interfaceC6988n.y(C5675o0.f67966h)).r1(4096.0f) / f11;
        if (fR1 < 1.0f) {
            fR1 = 1.0f;
        }
        if (f10 > fR1) {
            f10 = fR1;
        }
        interfaceC6988n.J();
        return f10;
    }

    public static final float i(float f10, float f11) {
        float f12 = f11 - f10;
        if (f12 <= 0.0f) {
            return f11;
        }
        float f13 = f64118a;
        return (((float) Math.rint(f12 / f13)) * f13) + f10;
    }

    public static final D1 j(float f10, long j10, float f11, boolean z10, boolean z11, float f12, InterfaceC6988n interfaceC6988n, int i10, int i11) {
        float fR1;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        interfaceC6988n2.P(-437523133);
        boolean z12 = (i11 & 4) == 0;
        boolean z13 = (i11 & 16) != 0 ? false : z10;
        float fB = ExtensionsKt.B(f10, interfaceC6988n2);
        float fB2 = ExtensionsKt.B(f11, interfaceC6988n2);
        float fB3 = ExtensionsKt.B(f12, interfaceC6988n);
        O1.c cVar = (O1.c) interfaceC6988n2.y(C5675o0.f67966h);
        Resources resources = (Resources) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29973c);
        Configuration configuration = (Configuration) interfaceC6988n2.y(AndroidCompositionLocals_androidKt.f29971a);
        interfaceC6988n2.P(1386604492);
        boolean zO = interfaceC6988n2.O(configuration) | interfaceC6988n2.O(resources);
        Object objA = interfaceC6988n2.A();
        InterfaceC6988n.a.C0912a c0912a = InterfaceC6988n.a.f86081a;
        if (zO || objA == c0912a) {
            objA = Float.valueOf(resources.getDimension(R.dimen.header_uber_extend_color_gradient_height));
            interfaceC6988n2.t(objA);
        }
        float fFloatValue = ((Number) objA).floatValue();
        interfaceC6988n2.J();
        float fG = fB3 > 0.0f ? j.g((fB3 - fFloatValue) / fB3, 0.0f, 1.0f) : 0.0f;
        float fA1 = cVar.A1(E1.f63531a);
        boolean z14 = z12;
        C1 c1K = k(fB3, fB, fG, fA1, z11, z13, z14, fB2);
        boolean z15 = z14;
        interfaceC6988n2.P(1386694639);
        boolean zC = interfaceC6988n2.c(z11);
        float f13 = c1K.f63496a;
        boolean zD = zC | interfaceC6988n2.d(f13);
        float f14 = c1K.f63497b;
        boolean zD2 = zD | interfaceC6988n2.d(f14) | interfaceC6988n2.f(j10);
        Object objA2 = interfaceC6988n2.A();
        if (zD2 || objA2 == c0912a) {
            if (z11) {
                long j11 = C2558y.f23310h;
                int[] iArrD = T1.d(m.L(j11), m.L(j10));
                float f15 = f14 - f13;
                p064ci.b bVar = new p064ci.b(21);
                bVar.add(new Pair(Float.valueOf(0.0f), new C2558y(j11)));
                int i12 = 0;
                int i13 = 0;
                while (i12 < 20) {
                    bVar.add(new Pair(Float.valueOf(((i13 / 19) * f15) + f13), new C2558y(C2558y.b(j10, C2558y.d(m.c(iArrD[i12])) * C2558y.d(j10)))));
                    i12++;
                    i13++;
                }
                objA2 = (Pair[]) Bd.c.d(bVar).toArray(new Pair[0]);
            } else {
                Float fValueOf = Float.valueOf(0.0f);
                long j12 = C2558y.f23310h;
                objA2 = new Pair[]{new Pair(fValueOf, new C2558y(j12)), new Pair(Float.valueOf(f13), new C2558y(j12)), new Pair(Float.valueOf(f14), new C2558y(j10)), new Pair(Float.valueOf(1.0f), new C2558y(j10))};
            }
            interfaceC6988n2.t(objA2);
        } else {
            fB = fB;
            fG = fG;
            z15 = z15;
        }
        Pair[] pairArr = (Pair[]) objA2;
        interfaceC6988n2.J();
        interfaceC6988n2.P(1386713451);
        boolean zO2 = interfaceC6988n2.O(pairArr);
        float f16 = c1K.f63498c;
        boolean zD3 = zO2 | interfaceC6988n2.d(f16);
        Object objA3 = interfaceC6988n2.A();
        if (zD3 || objA3 == c0912a) {
            objA3 = AbstractC2555v.a.d((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), 8);
            interfaceC6988n2 = interfaceC6988n;
            interfaceC6988n2.t(objA3);
        }
        AbstractC2555v abstractC2555v = (AbstractC2555v) objA3;
        interfaceC6988n2.J();
        if (C2558y.d(j10) < 1.0f) {
            fR1 = Float.POSITIVE_INFINITY;
        } else {
            C1 c1K2 = k(fB3, fB, fG, fA1, z11, z13, z15, cVar.A1(i(f12, f11)));
            fR1 = cVar.r1(c1K2.f63497b * c1K2.f63498c);
        }
        interfaceC6988n2.P(1386752375);
        boolean zO3 = interfaceC6988n2.O(abstractC2555v) | interfaceC6988n2.d(fR1);
        Object objA4 = interfaceC6988n2.A();
        if (zO3 || objA4 == c0912a) {
            objA4 = new D1(abstractC2555v, fR1);
            interfaceC6988n2.t(objA4);
        }
        D1 d10 = (D1) objA4;
        interfaceC6988n2.J();
        interfaceC6988n2.J();
        return d10;
    }

    public static final C1 k(float f10, float f11, float f12, float f13, boolean z10, boolean z11, boolean z12, float f14) {
        if (z10) {
            return new C1(f12, 1.0f, f14);
        }
        float fG = 0.65f;
        if (z11) {
            return new C1(0.25f, 0.65f, f14 * 2.0f);
        }
        if (!z12) {
            return new C1(0.25f, f11 > 0.0f ? j.g(((f13 * (f10 > 0.0f ? f14 / f10 : 1.0f)) + f14) / f11, 0.25f, 1.0f) : 0.25f, f11);
        }
        float f15 = f10 * 2.0f;
        if (f15 > 0.0f && f11 > 0.0f) {
            fG = j.g(f11 / f15, 0.5f, 0.65f);
        }
        return new C1(0.25f, fG, f14 * 2.0f);
    }

    public static final void l(M m10, float f10) {
        l.g(m10, "<this>");
        float fIntBitsToFloat = f10 * (Float.intBitsToFloat((int) (m10.c() & 4294967295L)) > 0.0f ? (Float.intBitsToFloat((int) (m10.c() & 4294967295L)) + 16.0f) / Float.intBitsToFloat((int) (m10.c() & 4294967295L)) : 1.0f);
        m10.r0(fIntBitsToFloat);
        m10.f1(fIntBitsToFloat);
    }
}
