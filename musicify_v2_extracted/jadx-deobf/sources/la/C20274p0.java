package la;

import android.content.res.Configuration;
import android.content.res.Resources;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import androidx.work.impl.utils.C9558b;
import bi.C10083v;
import ci.C10359b;
import com.apple.android.music.R;
import com.apple.android.music.collection.mediaapi.fragment.C10979g;
import com.apple.android.music.library3.librarypin.C13017o;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.utils.ExtensionsKt;
import com.apple.mediaservices.amsuikit.p588ui.components.C16236a;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import mh.C20689h;
import mh.C20704w;
import mh.InterfaceC20697p;
import p035Bd.C0354c;
import p048C4.C0558f;
import p112F3.C1255m;
import p118F9.C1365k;
import p149Gj.C1708A;
import p149Gj.C1715f;
import p150H.C1787a;
import p151H0.C1853i;
import p170I.C2047D;
import p170I.C2110g;
import p170I.C2128m;
import p170I.C2150t0;
import p212K.C2996b0;
import p228Kf.C3300f;
import p292Nj.C4060K;
import p294O0.C4276e;
import p294O0.C4279h;
import p294O0.InterfaceC4274c;
import p294O0.InterfaceC4280i;
import p295O1.C4292f;
import p295O1.InterfaceC4289c;
import p368Rb.C5054I;
import p377S.C5522D0;
import p377S.C5540J0;
import p377S.C5584e;
import p377S.C5589f1;
import p377S.C5605l;
import p377S.C5632u;
import p377S.C5641x;
import p377S.C5647z;
import p377S.InterfaceC5635v;
import p378S0.C5662l;
import p389Sb.C5970V1;
import p389Sb.C5971V2;
import p389Sb.EnumC5922O1;
import p389Sb.InterfaceC5943R2;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6966L;
import p438V0.C6968N;
import p438V0.C7017y;
import p438V0.InterfaceC6967M;
import p457W.C7354u;
import p478X0.C7564a;
import p478X0.C7565b;
import p478X0.InterfaceC7566c;
import p478X0.InterfaceC7570g;
import p498Y0.C7880e;
import p498Y0.C7882g;
import p498Y0.InterfaceC7884i;
import p709j7.EnumC19326a;
import p757m1.InterfaceC20508a0;
import p757m1.InterfaceC20527k;
import p786o1.C20956E;
import p786o1.InterfaceC21000g;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p803oi.InterfaceC21238q;
import p803oi.InterfaceC21239r;
import p808p1.C21471o0;
import p829q8.C22193T1;
import p902ui.C23539j;
import p984z0.C25528H1;
import p984z0.C25550S0;
import p984z0.C25555V;
import p984z0.C25613q;
import p984z0.InterfaceC25516D1;
import p984z0.InterfaceC25533J0;
import p984z0.InterfaceC25604n;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: la.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20274p0 {

    /* JADX INFO: renamed from: a */
    public static final float f65756a = 4;

    /* JADX INFO: renamed from: la.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC21238q<InterfaceC5635v, InterfaceC25604n, Integer, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C20292v0 f65757a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ boolean f65758b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ boolean f65759c;

        /* JADX INFO: renamed from: d */
        public final /* synthetic */ float f65760d;

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ long f65761e;

        /* JADX INFO: renamed from: f */
        public final /* synthetic */ boolean f65762f;

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ InterfaceC21239r<C20704w, C20223c, InterfaceC25604n, Integer, Unit> f65763g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(C20292v0 c20292v0, boolean z10, boolean z11, float f10, long j10, boolean z12, InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r) {
            this.f65757a = c20292v0;
            this.f65758b = z10;
            this.f65759c = z11;
            this.f65760d = f10;
            this.f65761e = j10;
            this.f65762f = z12;
            this.f65763g = interfaceC21239r;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p803oi.InterfaceC21238q
        public final Unit invoke(InterfaceC5635v interfaceC5635v, InterfaceC25604n interfaceC25604n, Integer num) {
            float f10;
            InterfaceC25604n.a.C26305a c26305a;
            C20956E.a aVar;
            C7880e c7880e;
            InterfaceC4280i interfaceC4280iM2925k;
            float f11;
            InterfaceC5635v BoxWithConstraints = interfaceC5635v;
            InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
            int iIntValue = num.intValue();
            C19981l.m26525g(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((iIntValue & 6) == 0) {
                iIntValue |= interfaceC25604n2.mo31809O(BoxWithConstraints) ? 4 : 2;
            }
            if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
                interfaceC25604n2.mo31803I();
            } else {
                float fMo8236d = BoxWithConstraints.mo8236d();
                float f12 = 0;
                if (C4292f.m6471a(fMo8236d, f12) > 0) {
                    boolean zM7349e = C5054I.m7349e(interfaceC25604n2);
                    Boolean boolValueOf = Boolean.valueOf(zM7349e);
                    C20292v0 c20292v0 = this.f65757a;
                    String str = c20292v0.f65831b;
                    interfaceC25604n2.mo31810P(-136792093);
                    boolean zMo31813c = interfaceC25604n2.mo31813c(zM7349e) | interfaceC25604n2.mo31813c(this.f65758b) | interfaceC25604n2.mo31813c(this.f65759c) | interfaceC25604n2.mo31814d(fMo8236d);
                    Object objMo31795A = interfaceC25604n2.mo31795A();
                    InterfaceC25604n.a.C26305a c26305a2 = InterfaceC25604n.a.f87992a;
                    if (zMo31813c || objMo31795A == c26305a2) {
                        f10 = fMo8236d;
                        c26305a = c26305a2;
                        C20271o0 c20271o0 = new C20271o0(zM7349e, this.f65758b, this.f65759c, f10, null);
                        interfaceC25604n2.mo31830t(c20271o0);
                        objMo31795A = c20271o0;
                    } else {
                        c26305a = c26305a2;
                        f10 = fMo8236d;
                    }
                    interfaceC25604n2.mo31804J();
                    String str2 = c20292v0.f65833d;
                    C25555V.m31752e(boolValueOf, str, str2, (InterfaceC21237p) objMo31795A, interfaceC25604n2);
                    interfaceC25604n2.mo31810P(-136771626);
                    boolean zMo31814d = interfaceC25604n2.mo31814d(f10);
                    Object objMo31795A2 = interfaceC25604n2.mo31795A();
                    if (zMo31814d || objMo31795A2 == c26305a) {
                        objMo31795A2 = new C4292f(f10 * 1.0f);
                        interfaceC25604n2.mo31830t(objMo31795A2);
                    }
                    float f13 = ((C4292f) objMo31795A2).f14580a;
                    interfaceC25604n2.mo31804J();
                    interfaceC25604n2.mo31810P(-136754653);
                    float fM26765h = this.f65760d;
                    if (zM7349e != 0) {
                        fM26765h = C20274p0.m26765h(fM26765h, f13 * 2.0f, interfaceC25604n2);
                    }
                    float f14 = fM26765h;
                    interfaceC25604n2.mo31804J();
                    float f15 = f10 * 1.0f * f14;
                    float f16 = 2.0f * f15;
                    float f17 = f15 + f16;
                    C20704w c20704wM2927m = C1715f.m2927m(interfaceC25604n2);
                    float f18 = f10;
                    InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
                    InterfaceC4280i interfaceC4280iM8198i = C5589f1.m8198i(C5589f1.m8194e(aVar2, 1.0f), f17);
                    C4276e c4276e = InterfaceC4274c.a.f14520a;
                    InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(c4276e, false);
                    int iHashCode = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM8198i, interfaceC25604n2);
                    InterfaceC21000g.f68439I.getClass();
                    C20956E.a aVar3 = InterfaceC21000g.a.f68441b;
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar3);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    InterfaceC21000g.a.c cVar = InterfaceC21000g.a.f68445f;
                    C25528H1.m31692c(interfaceC20508a0M8225d, cVar, interfaceC25604n2);
                    InterfaceC21000g.a.e eVar = InterfaceC21000g.a.f68444e;
                    C25528H1.m31692c(interfaceC25533J0Mo31827q, eVar, interfaceC25604n2);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    InterfaceC21000g.a.b bVar = InterfaceC21000g.a.f68446g;
                    C25528H1.m31690a(interfaceC25604n2, numValueOf, bVar);
                    InterfaceC21000g.a.C26255a c26255a = InterfaceC21000g.a.f68447h;
                    C25528H1.m31691b(interfaceC25604n2, c26255a);
                    InterfaceC21000g.a.d dVar = InterfaceC21000g.a.f68443d;
                    C25528H1.m31692c(interfaceC4280iM6435c, dVar, interfaceC25604n2);
                    String str3 = (str2 == null || C1708A.m2860Q(str2)) ? null : str2;
                    interfaceC25604n2.mo31810P(-624319972);
                    boolean zMo31809O = interfaceC25604n2.mo31809O(str3);
                    Object objMo31795A3 = interfaceC25604n2.mo31795A();
                    if (zMo31809O || objMo31795A3 == c26305a) {
                        objMo31795A3 = C0558f.m1093h(Boolean.FALSE);
                        interfaceC25604n2.mo31830t(objMo31795A3);
                    }
                    InterfaceC25623t0 interfaceC25623t0 = (InterfaceC25623t0) objMo31795A3;
                    interfaceC25604n2.mo31804J();
                    C7880e c7880eM9359a = C6968N.m9359a(interfaceC25604n2);
                    String str4 = str3;
                    InterfaceC25516D1 interfaceC25516D1M3487b = C2110g.m3487b(((Boolean) interfaceC25623t0.getValue()).booleanValue() ? 0.0f : 1.0f, C2128m.m3509f(C13449BR.sidePadding, 0, C2047D.f6659a, 2), "ArtistHeaderPosterAlpha", interfaceC25604n2, 3072, 20);
                    InterfaceC5943R2 interfaceC5943R2M8372b = C5971V2.m8372b(c20292v0.f65831b, f18, f13, 1.0f, EnumC19326a.SPECIFIC_RECTANGLE.m25649a(), interfaceC25604n2);
                    InterfaceC25516D1 interfaceC25516D1M8373c = C5971V2.m8373c(interfaceC5943R2M8372b, "ArtistHeaderStillReveal", interfaceC25604n2);
                    interfaceC25604n2.mo31810P(-624233896);
                    boolean zMo31809O2 = interfaceC25604n2.mo31809O(interfaceC25516D1M3487b) | interfaceC25604n2.mo31809O(interfaceC25516D1M8373c);
                    Object objMo31795A4 = interfaceC25604n2.mo31795A();
                    if (zMo31809O2 || objMo31795A4 == c26305a) {
                        objMo31795A4 = new C9558b(interfaceC25516D1M3487b, 4, interfaceC25516D1M8373c);
                        interfaceC25604n2.mo31830t(objMo31795A4);
                    }
                    InterfaceC21222a interfaceC21222a = (InterfaceC21222a) objMo31795A4;
                    interfaceC25604n2.mo31804J();
                    C20149D1 c20149d1M26767j = C20274p0.m26767j(((Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp, this.f65761e, f15, this.f65762f, !zM7349e, f13, interfaceC25604n2, 0, 4);
                    InterfaceC4280i totalHeight = C5589f1.m8194e(aVar2, 1.0f);
                    C20254j2 c20254j2 = C20195T0.f65374a;
                    C19981l.m26525g(totalHeight, "$this$totalHeight");
                    InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(totalHeight, f17);
                    interfaceC25604n2.mo31810P(-624185912);
                    boolean zMo31809O3 = interfaceC25604n2.mo31809O(c20149d1M26767j);
                    Object objMo31795A5 = interfaceC25604n2.mo31795A();
                    if (zMo31809O3 || objMo31795A5 == c26305a) {
                        objMo31795A5 = new C2996b0(c20149d1M26767j, 9);
                        interfaceC25604n2.mo31830t(objMo31795A5);
                    }
                    interfaceC25604n2.mo31804J();
                    InterfaceC4280i interfaceC4280iM8258c = C5662l.m8258c(interfaceC4280iM8195f, (InterfaceC21233l) objMo31795A5);
                    InterfaceC20508a0 interfaceC20508a0M8225d2 = C5605l.m8225d(c4276e, false);
                    int iHashCode2 = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q2 = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c2 = C4279h.m6435c(interfaceC4280iM8258c, interfaceC25604n2);
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        aVar = aVar3;
                        interfaceC25604n2.mo31802H(aVar);
                    } else {
                        aVar = aVar3;
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(interfaceC20508a0M8225d2, cVar, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q2, eVar, interfaceC25604n2);
                    C1365k.m2301e(iHashCode2, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c2, dVar, interfaceC25604n2);
                    InterfaceC4280i interfaceC4280iM8194e = C5589f1.m8194e(aVar2, 1.0f);
                    C5647z c5647zM8244a = C5641x.m8244a(C5584e.f18974c, InterfaceC4274c.a.f14532m, interfaceC25604n2, 0);
                    int iHashCode3 = Long.hashCode(interfaceC25604n2.mo31823m());
                    InterfaceC25533J0 interfaceC25533J0Mo31827q3 = interfaceC25604n2.mo31827q();
                    InterfaceC4280i interfaceC4280iM6435c3 = C4279h.m6435c(interfaceC4280iM8194e, interfaceC25604n2);
                    if (interfaceC25604n2.mo31821k() == null) {
                        C4060K.m6155g();
                        throw null;
                    }
                    interfaceC25604n2.mo31801G();
                    if (interfaceC25604n2.mo31817g()) {
                        interfaceC25604n2.mo31802H(aVar);
                    } else {
                        interfaceC25604n2.mo31828r();
                    }
                    C25528H1.m31692c(c5647zM8244a, cVar, interfaceC25604n2);
                    C25528H1.m31692c(interfaceC25533J0Mo31827q3, eVar, interfaceC25604n2);
                    C1365k.m2301e(iHashCode3, interfaceC25604n2, bVar, interfaceC25604n2, c26255a);
                    C25528H1.m31692c(interfaceC4280iM6435c3, dVar, interfaceC25604n2);
                    interfaceC25604n2.mo31810P(1661638214);
                    boolean zMo31809O4 = interfaceC25604n2.mo31809O(interfaceC25623t0);
                    Object objMo31795A6 = interfaceC25604n2.mo31795A();
                    if (zMo31809O4 || objMo31795A6 == c26305a) {
                        objMo31795A6 = new C10979g(interfaceC25623t0, 6);
                        interfaceC25604n2.mo31830t(objMo31795A6);
                    }
                    InterfaceC21233l interfaceC21233l = (InterfaceC21233l) objMo31795A6;
                    interfaceC25604n2.mo31804J();
                    InterfaceC20527k interfaceC20527k = f14 > 1.0f ? InterfaceC20527k.a.f66630a : InterfaceC20527k.a.f66633d;
                    InterfaceC4280i interfaceC4280iM8195f2 = C5589f1.m8195f(C5589f1.m8194e(aVar2, 1.0f), f15);
                    interfaceC25604n2.mo31810P(1661700673);
                    if (zM7349e) {
                        interfaceC25604n2.mo31810P(1661704241);
                        c7880e = c7880eM9359a;
                        boolean zMo31797C = interfaceC25604n2.mo31797C(c7880e);
                        Object objMo31795A7 = interfaceC25604n2.mo31795A();
                        if (zMo31797C || objMo31795A7 == c26305a) {
                            objMo31795A7 = new C2150t0(c7880e, 8);
                            interfaceC25604n2.mo31830t(objMo31795A7);
                        }
                        interfaceC25604n2.mo31804J();
                        interfaceC4280iM2925k = C1715f.m2925k(C5662l.m8257b(aVar2, (InterfaceC21233l) objMo31795A7), c20704wM2927m, 0.0f, 6);
                    } else {
                        c7880e = c7880eM9359a;
                        interfaceC4280iM2925k = aVar2;
                    }
                    interfaceC25604n2.mo31804J();
                    C20274p0.m26760c(c20292v0, str4, interfaceC5943R2M8372b, interfaceC21222a, interfaceC21233l, f13, f14, interfaceC20527k, interfaceC4280iM8195f2.mo6436d1(interfaceC4280iM2925k), interfaceC25604n2, 0);
                    InterfaceC25604n interfaceC25604n3 = interfaceC25604n2;
                    interfaceC25604n3.mo31810P(1661744755);
                    if (zM7349e) {
                        Comparable comparableM16736k = C13017o.m16736k(new C4292f(f16), new C4292f((c20149d1M26767j.f65140b + C20219b.f65493b) - f15));
                        C4292f c4292f = new C4292f(f12);
                        if (comparableM16736k.compareTo(c4292f) < 0) {
                            comparableM16736k = c4292f;
                        }
                        InterfaceC4280i interfaceC4280iM2925k2 = C1715f.m2925k(C5589f1.m8194e(aVar2, 1.0f), c20704wM2927m, 0.0f, 6);
                        InterfaceC7884i interfaceC7884i = C7880e.f26895y;
                        f11 = f15;
                        C20274p0.m26761d(c7880e, f11, f16, ((C4292f) comparableM16736k).f14580a, interfaceC4280iM2925k2, interfaceC25604n3, 8);
                        interfaceC25604n3 = interfaceC25604n3;
                    } else {
                        f11 = f15;
                    }
                    interfaceC25604n3.mo31804J();
                    interfaceC25604n3.mo31831u();
                    this.f65763g.invoke(c20704wM2927m, new C20223c(C20274p0.m26766i(f13, f11), f17, f18, c20149d1M26767j.f65140b, Float.POSITIVE_INFINITY), interfaceC25604n3, 0);
                    interfaceC25604n3.mo31831u();
                    interfaceC25604n3.mo31831u();
                }
            }
            return Unit.f64582a;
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
    /* JADX INFO: renamed from: a */
    public static final void m26758a(final C20292v0 headerInfo, final long j10, final InterfaceC4280i interfaceC4280i, boolean z10, final float f10, InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r, InterfaceC25604n interfaceC25604n, final int i10, final int i11) {
        int i12;
        boolean z11;
        float f11;
        int i13;
        InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r2;
        int i14;
        final boolean z12;
        InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r3;
        String str;
        boolean z13;
        InterfaceC4280i interfaceC4280i2;
        C25613q c25613q;
        final boolean z14;
        final InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r4;
        C25550S0 c25550s0M31919a0;
        int i15;
        C19981l.m26525g(headerInfo, "headerInfo");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-860708072);
        if ((i10 & 6) == 0) {
            i12 = (c25613qMo31819i.mo31809O(headerInfo) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            i12 |= c25613qMo31819i.mo31816f(j10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i12 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? 256 : 128;
        }
        int i16 = i11 & 8;
        if (i16 == 0) {
            if ((i10 & 3072) == 0) {
                z11 = z10;
                i12 |= c25613qMo31819i.mo31813c(z11) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
            }
            if ((i10 & 24576) == 0) {
                f11 = f10;
                if (c25613qMo31819i.mo31814d(f11)) {
                    i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
                } else {
                    i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
                }
                i12 |= i15;
            } else {
                f11 = f10;
            }
            i13 = i11 & 32;
            if (i13 != 0) {
                if ((196608 & i10) == 0) {
                    interfaceC21239r2 = interfaceC21239r;
                    if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                        i14 = 131072;
                    } else {
                        i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
                    }
                    i12 |= i14;
                }
                if ((i12 & 74899) == 74898 || !c25613qMo31819i.mo31820j()) {
                    if (i16 != 0) {
                        z12 = false;
                    } else {
                        z12 = z11;
                    }
                    if (i13 != 0) {
                        interfaceC21239r3 = C20161H1.f65189a;
                    } else {
                        interfaceC21239r3 = interfaceC21239r2;
                    }
                    str = headerInfo.f65831b;
                    if (str != null || C1708A.m2860Q(str)) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    boolean z15 = !z13;
                    String str2 = headerInfo.f65833d;
                    boolean z16 = str2 != null || C1708A.m2860Q(str2);
                    boolean z17 = !z16;
                    if (!z13 && z16) {
                        C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                        if (c25550s0M31919a1 != null) {
                            final float f12 = f11;
                            final InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r5 = interfaceC21239r3;
                            c25550s0M31919a1.f87827d = new InterfaceC21237p() { // from class: la.h0
                                @Override // p803oi.InterfaceC21237p
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Integer) obj2).getClass();
                                    int iM16738m = C13017o.m16738m(i10 | 1);
                                    InterfaceC21239r interfaceC21239r6 = interfaceC21239r5;
                                    C20274p0.m26758a(headerInfo, j10, interfaceC4280i, z12, f12, interfaceC21239r6, (InterfaceC25604n) obj, iM16738m, i11);
                                    return Unit.f64582a;
                                }
                            };
                            return;
                        }
                        return;
                    }
                    interfaceC4280i2 = interfaceC4280i;
                    boolean z18 = z12;
                    InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r6 = interfaceC21239r3;
                    c25613q = c25613qMo31819i;
                    C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z15, z17, f10, j10, z18, interfaceC21239r6), c25613qMo31819i), c25613q, 3072, 6);
                    z14 = z18;
                    interfaceC21239r4 = interfaceC21239r6;
                } else {
                    c25613qMo31819i.mo31803I();
                    z14 = z11;
                    interfaceC21239r4 = interfaceC21239r2;
                    interfaceC4280i2 = interfaceC4280i;
                    c25613q = c25613qMo31819i;
                }
                c25550s0M31919a0 = c25613q.m31919a0();
                if (c25550s0M31919a0 != null) {
                    final InterfaceC4280i interfaceC4280i3 = interfaceC4280i2;
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.i0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            InterfaceC21239r interfaceC21239r7 = interfaceC21239r4;
                            C20274p0.m26758a(headerInfo, j10, interfaceC4280i3, z14, f10, interfaceC21239r7, (InterfaceC25604n) obj, iM16738m, i11);
                            return Unit.f64582a;
                        }
                    };
                }
            }
            i12 |= 196608;
            interfaceC21239r2 = interfaceC21239r;
            if ((i12 & 74899) == 74898) {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    interfaceC21239r3 = C20161H1.f65189a;
                } else {
                    interfaceC21239r3 = interfaceC21239r2;
                }
                str = headerInfo.f65831b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z19 = !z13;
                String str3 = headerInfo.f65833d;
                if (str3 != null) {
                }
                boolean z110 = !z16;
                if (!z13) {
                }
                interfaceC4280i2 = interfaceC4280i;
                boolean z111 = z12;
                InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r7 = interfaceC21239r3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z19, z110, f10, j10, z111, interfaceC21239r7), c25613qMo31819i), c25613q, 3072, 6);
                z14 = z111;
                interfaceC21239r4 = interfaceC21239r7;
            } else {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    interfaceC21239r3 = C20161H1.f65189a;
                } else {
                    interfaceC21239r3 = interfaceC21239r2;
                }
                str = headerInfo.f65831b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z112 = !z13;
                String str4 = headerInfo.f65833d;
                if (str4 != null) {
                }
                boolean z113 = !z16;
                if (!z13) {
                }
                interfaceC4280i2 = interfaceC4280i;
                boolean z114 = z12;
                InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r8 = interfaceC21239r3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z112, z113, f10, j10, z114, interfaceC21239r8), c25613qMo31819i), c25613q, 3072, 6);
                z14 = z114;
                interfaceC21239r4 = interfaceC21239r8;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC4280i interfaceC4280i4 = interfaceC4280i2;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.i0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21239r interfaceC21239r9 = interfaceC21239r4;
                        C20274p0.m26758a(headerInfo, j10, interfaceC4280i4, z14, f10, interfaceC21239r9, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 3072;
        z11 = z10;
        if ((i10 & 24576) == 0) {
            f11 = f10;
            if (c25613qMo31819i.mo31814d(f11)) {
                i15 = C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK;
            } else {
                i15 = C16311C.ROLE_FLAG_EASY_TO_READ;
            }
            i12 |= i15;
        } else {
            f11 = f10;
        }
        i13 = i11 & 32;
        if (i13 != 0) {
            if ((196608 & i10) == 0) {
                interfaceC21239r2 = interfaceC21239r;
                if (c25613qMo31819i.mo31797C(interfaceC21239r2)) {
                    i14 = 131072;
                } else {
                    i14 = C16311C.DEFAULT_BUFFER_SEGMENT_SIZE;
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
                    interfaceC21239r3 = C20161H1.f65189a;
                } else {
                    interfaceC21239r3 = interfaceC21239r2;
                }
                str = headerInfo.f65831b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z115 = !z13;
                String str5 = headerInfo.f65833d;
                if (str5 != null) {
                }
                boolean z116 = !z16;
                if (!z13) {
                }
                interfaceC4280i2 = interfaceC4280i;
                boolean z117 = z12;
                InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r9 = interfaceC21239r3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z115, z116, f10, j10, z117, interfaceC21239r9), c25613qMo31819i), c25613q, 3072, 6);
                z14 = z117;
                interfaceC21239r4 = interfaceC21239r9;
            } else {
                if (i16 != 0) {
                    z12 = false;
                } else {
                    z12 = z11;
                }
                if (i13 != 0) {
                    interfaceC21239r3 = C20161H1.f65189a;
                } else {
                    interfaceC21239r3 = interfaceC21239r2;
                }
                str = headerInfo.f65831b;
                if (str != null) {
                    z13 = true;
                } else {
                    z13 = true;
                }
                boolean z118 = !z13;
                String str6 = headerInfo.f65833d;
                if (str6 != null) {
                }
                boolean z119 = !z16;
                if (!z13) {
                }
                interfaceC4280i2 = interfaceC4280i;
                boolean z1110 = z12;
                InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r10 = interfaceC21239r3;
                c25613q = c25613qMo31819i;
                C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z118, z119, f10, j10, z1110, interfaceC21239r10), c25613qMo31819i), c25613q, 3072, 6);
                z14 = z1110;
                interfaceC21239r4 = interfaceC21239r10;
            }
            c25550s0M31919a0 = c25613q.m31919a0();
            if (c25550s0M31919a0 != null) {
                final InterfaceC4280i interfaceC4280i5 = interfaceC4280i2;
                c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.i0
                    @Override // p803oi.InterfaceC21237p
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        int iM16738m = C13017o.m16738m(i10 | 1);
                        InterfaceC21239r interfaceC21239r11 = interfaceC21239r4;
                        C20274p0.m26758a(headerInfo, j10, interfaceC4280i5, z14, f10, interfaceC21239r11, (InterfaceC25604n) obj, iM16738m, i11);
                        return Unit.f64582a;
                    }
                };
            }
        }
        i12 |= 196608;
        interfaceC21239r2 = interfaceC21239r;
        if ((i12 & 74899) == 74898) {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                interfaceC21239r3 = C20161H1.f65189a;
            } else {
                interfaceC21239r3 = interfaceC21239r2;
            }
            str = headerInfo.f65831b;
            if (str != null) {
                z13 = true;
            } else {
                z13 = true;
            }
            boolean z1111 = !z13;
            String str7 = headerInfo.f65833d;
            if (str7 != null) {
            }
            boolean z1112 = !z16;
            if (!z13) {
            }
            interfaceC4280i2 = interfaceC4280i;
            boolean z1113 = z12;
            InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r11 = interfaceC21239r3;
            c25613q = c25613qMo31819i;
            C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z1111, z1112, f10, j10, z1113, interfaceC21239r11), c25613qMo31819i), c25613q, 3072, 6);
            z14 = z1113;
            interfaceC21239r4 = interfaceC21239r11;
        } else {
            if (i16 != 0) {
                z12 = false;
            } else {
                z12 = z11;
            }
            if (i13 != 0) {
                interfaceC21239r3 = C20161H1.f65189a;
            } else {
                interfaceC21239r3 = interfaceC21239r2;
            }
            str = headerInfo.f65831b;
            if (str != null) {
                z13 = true;
            } else {
                z13 = true;
            }
            boolean z1114 = !z13;
            String str8 = headerInfo.f65833d;
            if (str8 != null) {
            }
            boolean z1115 = !z16;
            if (!z13) {
            }
            interfaceC4280i2 = interfaceC4280i;
            boolean z1116 = z12;
            InterfaceC21239r<? super C20704w, ? super C20223c, ? super InterfaceC25604n, ? super Integer, Unit> interfaceC21239r12 = interfaceC21239r3;
            c25613q = c25613qMo31819i;
            C5632u.m8234a(C5589f1.m8210u(C5589f1.m8194e(interfaceC4280i2, 1.0f), InterfaceC4274c.a.f14529j, true), null, C1853i.m3073c(490770158, true, new a(headerInfo, z1114, z1115, f10, j10, z1116, interfaceC21239r12), c25613qMo31819i), c25613q, 3072, 6);
            z14 = z1116;
            interfaceC21239r4 = interfaceC21239r12;
        }
        c25550s0M31919a0 = c25613q.m31919a0();
        if (c25550s0M31919a0 != null) {
            final InterfaceC4280i interfaceC4280i6 = interfaceC4280i2;
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.i0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    InterfaceC21239r interfaceC21239r13 = interfaceC21239r4;
                    C20274p0.m26758a(headerInfo, j10, interfaceC4280i6, z14, f10, interfaceC21239r13, (InterfaceC25604n) obj, iM16738m, i11);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m26759b(final C20704w hazeState, final C20223c geometry, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        float f10;
        float fSqrt;
        C19981l.m26525g(hazeState, "hazeState");
        C19981l.m26525g(geometry, "geometry");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(2048026254);
        if ((i10 & 6) == 0) {
            i11 = (c25613qMo31819i.mo31809O(hazeState) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31809O(geometry) ? 32 : 16;
        }
        if ((i11 & 19) == 18 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            if (!C5054I.m7349e(c25613qMo31819i)) {
                C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a0 != null) {
                    c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.g0
                        @Override // p803oi.InterfaceC21237p
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).intValue();
                            int iM16738m = C13017o.m16738m(i10 | 1);
                            C20274p0.m26759b(hazeState, geometry, (InterfaceC25604n) obj, iM16738m);
                            return Unit.f64582a;
                        }
                    };
                    return;
                }
                return;
            }
            InterfaceC4289c interfaceC4289c = (InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h);
            float f11 = ((Configuration) c25613qMo31819i.mo31835y(AndroidCompositionLocals_androidKt.f30408a)).screenHeightDp;
            float f12 = geometry.f65509a;
            float f13 = f12 * 2.0f;
            float fMo6312A1 = interfaceC4289c.mo6312A1(f13);
            float f14 = geometry.f65511c;
            float f15 = fMo6312A1 * 0.4f;
            float fMo6312A2 = (interfaceC4289c.mo6312A1(f14) / 2.0f) / 2.0f;
            float f16 = (f15 * f15) - (fMo6312A2 * fMo6312A2);
            float fMo6323r1 = interfaceC4289c.mo6323r1(f16 > 0.0f ? (float) Math.sqrt(f16) : 0.0f);
            C4292f c4292f = new C4292f(f11);
            float f17 = C20219b.f65493b;
            float f18 = geometry.f65512d;
            C4292f c4292f2 = new C4292f(((C4292f) C13017o.m16736k(c4292f, new C4292f(f17 + f18))).f14580a - fMo6323r1);
            float f19 = 0;
            C4292f c4292f3 = new C4292f(f19);
            if (c4292f2.compareTo(c4292f3) < 0) {
                c4292f2 = c4292f3;
            }
            float f20 = c4292f2.f14580a;
            if (C4292f.m6471a(f20, f19) <= 0) {
                C25550S0 c25550s0M31919a1 = c25613qMo31819i.m31919a0();
                if (c25550s0M31919a1 != null) {
                    c25550s0M31919a1.f87827d = new C20279r(i10, 1, hazeState, geometry);
                    return;
                }
                return;
            }
            C4292f c4292f4 = (C4292f) C13017o.m16736k(new C4292f(f18), C13017o.m16736k(new C4292f(f11), new C4292f(geometry.f65513e)));
            c25613qMo31819i.mo31810P(860739932);
            boolean zMo31809O = c25613qMo31819i.mo31809O(interfaceC4289c) | c25613qMo31819i.mo31814d(f12) | c25613qMo31819i.mo31814d(fMo6323r1) | c25613qMo31819i.mo31814d(f20);
            Object objMo31795A = c25613qMo31819i.mo31795A();
            InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
            if (zMo31809O || objMo31795A == c26305a) {
                float fMo6312A3 = interfaceC4289c.mo6312A1(f20);
                f10 = 0.0f;
                Pair[] pairArr = (Pair[]) C20219b.f65492a.toArray(new Pair[0]);
                objMo31795A = m26762e((Pair[]) Arrays.copyOf(pairArr, pairArr.length), fMo6312A3 > 0.0f ? (-interfaceC4289c.mo6312A1(fMo6323r1)) / fMo6312A3 : 0.0f, fMo6312A3 > 0.0f ? interfaceC4289c.mo6312A1(f13) / fMo6312A3 : 0.0f);
                c25613qMo31819i.mo31830t(objMo31795A);
            } else {
                f10 = 0.0f;
            }
            AbstractC6987d0 abstractC6987d0 = (AbstractC6987d0) objMo31795A;
            c25613qMo31819i.m31917Y(false);
            c25613qMo31819i.mo31810P(860814107);
            boolean zMo31809O2 = c25613qMo31819i.mo31809O(interfaceC4289c);
            float f21 = c4292f4.f14580a;
            boolean zMo31814d = c25613qMo31819i.mo31814d(f12) | zMo31809O2 | c25613qMo31819i.mo31814d(f21) | c25613qMo31819i.mo31814d(f14);
            Object objMo31795A2 = c25613qMo31819i.mo31795A();
            if (zMo31814d || objMo31795A2 == c26305a) {
                List<Pair<Float, C7017y>> list = C20219b.f65492a;
                float fMo6312A4 = interfaceC4289c.mo6312A1(f21);
                float fMo6312A5 = interfaceC4289c.mo6312A1(f14);
                float fMo6312A6 = interfaceC4289c.mo6312A1(f13);
                if (fMo6312A6 <= f10) {
                    fSqrt = f10;
                } else {
                    float f22 = (fMo6312A5 / 2.0f) / 2.0f;
                    fSqrt = ((float) Math.sqrt((f22 * f22) + (fMo6312A4 * fMo6312A4))) / fMo6312A6;
                }
                objMo31795A2 = m26764g(interfaceC4289c.mo6312A1(m26763f(fSqrt, list) * 339.19998f));
                c25613qMo31819i.mo31830t(objMo31795A2);
            }
            InterfaceC20697p interfaceC20697p = (InterfaceC20697p) objMo31795A2;
            c25613qMo31819i.m31917Y(false);
            InterfaceC4280i interfaceC4280iM8195f = C5589f1.m8195f(C5522D0.m8129c(C5589f1.m8194e(InterfaceC4280i.a.f14547a, 1.0f), f10, fMo6323r1, 1), f20);
            c25613qMo31819i.mo31810P(860847712);
            boolean zMo31797C = c25613qMo31819i.mo31797C(interfaceC20697p) | c25613qMo31819i.mo31809O(abstractC6987d0);
            Object objMo31795A3 = c25613qMo31819i.mo31795A();
            if (zMo31797C || objMo31795A3 == c26305a) {
                objMo31795A3 = new C7354u(interfaceC20697p, 3, abstractC6987d0);
                c25613qMo31819i.mo31830t(objMo31795A3);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C20689h.m27240b(interfaceC4280iM8195f, hazeState, null, (InterfaceC21233l) objMo31795A3, 2), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a2 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a2 != null) {
            c25550s0M31919a2.f87827d = new C16236a(i10, 1, hazeState, geometry);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final void m26760c(final C20292v0 c20292v0, final String str, final InterfaceC5943R2 interfaceC5943R2, final InterfaceC21222a interfaceC21222a, final InterfaceC21233l interfaceC21233l, final float f10, final float f11, final InterfaceC20527k interfaceC20527k, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(-442533301);
        int i11 = i10 | (c25613qMo31819i.mo31809O(c20292v0) ? 4 : 2) | (c25613qMo31819i.mo31809O(str) ? 32 : 16) | (c25613qMo31819i.mo31809O(interfaceC5943R2) ? 256 : 128) | (c25613qMo31819i.mo31797C(interfaceC21222a) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024) | (c25613qMo31819i.mo31797C(interfaceC21233l) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ) | (c25613qMo31819i.mo31814d(f10) ? 131072 : C16311C.DEFAULT_BUFFER_SEGMENT_SIZE) | (c25613qMo31819i.mo31814d(f11) ? 1048576 : 524288) | (c25613qMo31819i.mo31809O(interfaceC20527k) ? 8388608 : 4194304) | (c25613qMo31819i.mo31809O(interfaceC4280i) ? 67108864 : 33554432);
        if ((i11 & 38347923) == 38347922 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else if (str != null) {
            c25613qMo31819i.mo31810P(-273798363);
            InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(interfaceC4280i);
            InterfaceC20508a0 interfaceC20508a0M8225d = C5605l.m8225d(InterfaceC4274c.a.f14524e, false);
            int iHashCode = Long.hashCode(c25613qMo31819i.f88053T);
            InterfaceC25533J0 interfaceC25533J0M31912T = c25613qMo31819i.m31912T();
            InterfaceC4280i interfaceC4280iM6435c = C4279h.m6435c(interfaceC4280iM5180g, c25613qMo31819i);
            InterfaceC21000g.f68439I.getClass();
            C20956E.a aVar = InterfaceC21000g.a.f68441b;
            c25613qMo31819i.mo31801G();
            if (c25613qMo31819i.f88052S) {
                c25613qMo31819i.mo31802H(aVar);
            } else {
                c25613qMo31819i.mo31828r();
            }
            C25528H1.m31692c(interfaceC20508a0M8225d, InterfaceC21000g.a.f68445f, c25613qMo31819i);
            C25528H1.m31692c(interfaceC25533J0M31912T, InterfaceC21000g.a.f68444e, c25613qMo31819i);
            C25528H1.m31690a(c25613qMo31819i, Integer.valueOf(iHashCode), InterfaceC21000g.a.f68446g);
            C25528H1.m31691b(c25613qMo31819i, InterfaceC21000g.a.f68447h);
            C25528H1.m31692c(interfaceC4280iM6435c, InterfaceC21000g.a.f68443d, c25613qMo31819i);
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            InterfaceC4280i interfaceC4280iM8136a = C5540J0.m8136a(C5589f1.m8195f(aVar2, f10), 1.0f, true);
            c25613qMo31819i.mo31810P(-1415887607);
            boolean z10 = (i11 & 3670016) == 1048576;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z10 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: la.l0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        InterfaceC6967M graphicsLayer = (InterfaceC6967M) obj;
                        C19981l.m26525g(graphicsLayer, "$this$graphicsLayer");
                        C20274p0.m26769l(graphicsLayer, f11);
                        return Unit.f64582a;
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C5970V1.m8369a(C6966L.m9336a(interfaceC4280iM8136a, (InterfaceC21233l) objMo31795A), str, c20292v0.f65836g, c20292v0.f65830a, "EditorialHero", EnumC5922O1.PlainTexture, interfaceC21233l, c25613qMo31819i, (i11 & 112) | 221184 | ((i11 << 6) & 3670016), 0);
            C5971V2.m8371a(interfaceC5943R2, c20292v0.f65835f, interfaceC20527k, C5589f1.m8193d(aVar2, 1.0f), interfaceC21222a, c25613qMo31819i, ((i11 >> 6) & 14) | 3072 | ((i11 >> 15) & 896) | ((i11 << 3) & 57344));
            c25613qMo31819i.m31917Y(true);
            c25613qMo31819i.m31917Y(false);
        } else {
            c25613qMo31819i.mo31810P(-270877481);
            int i12 = i11 >> 15;
            C5971V2.m8371a(interfaceC5943R2, c20292v0.f65835f, interfaceC20527k, interfaceC4280i, interfaceC21222a, c25613qMo31819i, ((i11 >> 6) & 14) | (i12 & 896) | (i12 & 7168) | ((i11 << 3) & 57344));
            c25613qMo31819i.m31917Y(false);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p(str, interfaceC5943R2, interfaceC21222a, interfaceC21233l, f10, f11, interfaceC20527k, interfaceC4280i, i10) { // from class: la.m0

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ String f65705b;

                /* JADX INFO: renamed from: c */
                public final /* synthetic */ InterfaceC5943R2 f65706c;

                /* JADX INFO: renamed from: d */
                public final /* synthetic */ InterfaceC21222a f65707d;

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC21233l f65708e;

                /* JADX INFO: renamed from: f */
                public final /* synthetic */ float f65709f;

                /* JADX INFO: renamed from: g */
                public final /* synthetic */ float f65710g;

                /* JADX INFO: renamed from: h */
                public final /* synthetic */ InterfaceC20527k f65711h;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ InterfaceC4280i f65712j;

                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(1);
                    InterfaceC5943R2 interfaceC5943R3 = this.f65706c;
                    InterfaceC20527k interfaceC20527k2 = this.f65711h;
                    InterfaceC4280i interfaceC4280i2 = this.f65712j;
                    C20274p0.m26760c(this.f65704a, this.f65705b, interfaceC5943R3, this.f65707d, this.f65708e, this.f65709f, this.f65710g, interfaceC20527k2, interfaceC4280i2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m26761d(final C7880e heroLayer, final float f10, final float f11, final float f12, final InterfaceC4280i interfaceC4280i, InterfaceC25604n interfaceC25604n, final int i10) {
        int i11;
        C19981l.m26525g(heroLayer, "heroLayer");
        C25613q c25613qMo31819i = interfaceC25604n.mo31819i(1326701594);
        if ((i10 & 6) == 0) {
            i11 = ((i10 & 8) == 0 ? c25613qMo31819i.mo31809O(heroLayer) : c25613qMo31819i.mo31797C(heroLayer) ? 4 : 2) | i10;
        } else {
            i11 = i10;
        }
        if ((i10 & 48) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f10) ? 32 : 16;
        }
        if ((i10 & C13449BR.showDescription) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f11) ? 256 : 128;
        }
        if ((i10 & 3072) == 0) {
            i11 |= c25613qMo31819i.mo31814d(f12) ? C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY : 1024;
        }
        if ((i10 & 24576) == 0) {
            i11 |= c25613qMo31819i.mo31809O(interfaceC4280i) ? C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK : C16311C.ROLE_FLAG_EASY_TO_READ;
        }
        if ((i11 & 9363) == 9362 && c25613qMo31819i.mo31820j()) {
            c25613qMo31819i.mo31803I();
        } else {
            float fMo6323r1 = ((InterfaceC4289c) c25613qMo31819i.mo31835y(C21471o0.f69651h)).mo6323r1(1.0f);
            boolean z10 = true;
            InterfaceC4280i interfaceC4280iM5180g = C3300f.m5180g(C5589f1.m8195f(C5522D0.m8129c(interfaceC4280i, 0.0f, -fMo6323r1, 1), fMo6323r1 + f12));
            c25613qMo31819i.mo31810P(-226459506);
            boolean z11 = ((i11 & 112) == 32) | ((i11 & 896) == 256);
            if ((i11 & 14) != 4 && ((i11 & 8) == 0 || !c25613qMo31819i.mo31797C(heroLayer))) {
                z10 = false;
            }
            boolean z12 = z11 | z10;
            Object objMo31795A = c25613qMo31819i.mo31795A();
            if (z12 || objMo31795A == InterfaceC25604n.a.f87992a) {
                objMo31795A = new InterfaceC21233l() { // from class: la.j0
                    @Override // p803oi.InterfaceC21233l
                    public final Object invoke(Object obj) {
                        C7880e c7880e = heroLayer;
                        InterfaceC7566c drawWithContent = (InterfaceC7566c) obj;
                        C19981l.m26525g(drawWithContent, "$this$drawWithContent");
                        float fMo6312A1 = drawWithContent.mo6312A1(f10);
                        if (fMo6312A1 <= 0.0f) {
                            return Unit.f64582a;
                        }
                        float fMo6312A2 = drawWithContent.mo6312A1(f11);
                        float f13 = fMo6312A2 / fMo6312A1;
                        C7564a.b bVarMo10004E1 = drawWithContent.mo10004E1();
                        long jM10022d = bVarMo10004E1.m10022d();
                        bVarMo10004E1.m10019a().save();
                        try {
                            C7565b c7565b = bVarMo10004E1.f25717a;
                            InterfaceC7570g.m10053e(c7565b, 0.0f, fMo6312A2 - (8.0f * f13), 1);
                            c7565b.mo10028b(1.0f, -f13, 0L);
                            C7882g.m10332a(drawWithContent, c7880e);
                            return Unit.f64582a;
                        } finally {
                            C1787a.m3023i(bVarMo10004E1, jM10022d);
                        }
                    }
                };
                c25613qMo31819i.mo31830t(objMo31795A);
            }
            c25613qMo31819i.m31917Y(false);
            C5605l.m8222a(C5662l.m8258c(interfaceC4280iM5180g, (InterfaceC21233l) objMo31795A), c25613qMo31819i, 0);
        }
        C25550S0 c25550s0M31919a0 = c25613qMo31819i.m31919a0();
        if (c25550s0M31919a0 != null) {
            c25550s0M31919a0.f87827d = new InterfaceC21237p() { // from class: la.k0
                @Override // p803oi.InterfaceC21237p
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM16738m = C13017o.m16738m(i10 | 1);
                    float f13 = f12;
                    InterfaceC4280i interfaceC4280i2 = interfaceC4280i;
                    C20274p0.m26761d(heroLayer, f10, f11, f13, interfaceC4280i2, (InterfaceC25604n) obj, iM16738m);
                    return Unit.f64582a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: e */
    public static final C20277q0 m26762e(Pair[] colorStops, float f10, float f11) {
        C19981l.m26525g(colorStops, "colorStops");
        ArrayList arrayList = new ArrayList(colorStops.length);
        for (Pair pair : colorStops) {
            arrayList.add(Float.valueOf(((Number) pair.getFirst()).floatValue()));
        }
        ArrayList arrayList2 = new ArrayList(colorStops.length);
        for (Pair pair2 : colorStops) {
            arrayList2.add(new C7017y(((C7017y) pair2.getSecond()).f23614a));
        }
        return new C20277q0(f10, f11, arrayList2, arrayList);
    }

    /* JADX INFO: renamed from: f */
    public static final float m26763f(float f10, List stops) {
        C19981l.m26525g(stops, "stops");
        Pair pair = (Pair) C10083v.m14446b0(stops);
        if (f10 <= ((Number) pair.getFirst()).floatValue()) {
            return C7017y.m9471d(((C7017y) pair.getSecond()).f23614a);
        }
        int size = stops.size();
        for (int i10 = 1; i10 < size; i10++) {
            Pair pair2 = (Pair) stops.get(i10);
            float fFloatValue = ((Number) pair2.component1()).floatValue();
            long j10 = ((C7017y) pair2.component2()).f23614a;
            if (f10 <= fFloatValue) {
                Pair pair3 = (Pair) stops.get(i10 - 1);
                float fFloatValue2 = ((Number) pair3.component1()).floatValue();
                long j11 = ((C7017y) pair3.component2()).f23614a;
                float f11 = fFloatValue - fFloatValue2;
                if (f11 <= 0.0f) {
                    return C7017y.m9471d(j10);
                }
                return (((f10 - fFloatValue2) / f11) * (C7017y.m9471d(j10) - C7017y.m9471d(j11))) + C7017y.m9471d(j11);
            }
        }
        return C7017y.m9471d(((C7017y) ((Pair) C10083v.m14456l0(stops)).getSecond()).f23614a);
    }

    /* JADX INFO: renamed from: g */
    public static final InterfaceC20697p m26764g(float f10) {
        if (f10 <= 150.0f) {
            return InterfaceC20697p.c.f67251a;
        }
        float f11 = 150.0f / f10;
        if (f11 < 0.5f) {
            f11 = 0.5f;
        }
        if (f11 <= 0.0f || f11 > 1.0f) {
            throw new IllegalArgumentException("scale needs to be in the range 0 < x <= 1f");
        }
        return new InterfaceC20697p.b(f11);
    }

    /* JADX INFO: renamed from: h */
    public static final float m26765h(float f10, float f11, InterfaceC25604n interfaceC25604n) {
        interfaceC25604n.mo31810P(-820314541);
        if (C4292f.m6471a(f11, 0) <= 0) {
            interfaceC25604n.mo31804J();
            return f10;
        }
        float fMo6323r1 = ((InterfaceC4289c) interfaceC25604n.mo31835y(C21471o0.f69651h)).mo6323r1(4096.0f) / f11;
        if (fMo6323r1 < 1.0f) {
            fMo6323r1 = 1.0f;
        }
        if (f10 > fMo6323r1) {
            f10 = fMo6323r1;
        }
        interfaceC25604n.mo31804J();
        return f10;
    }

    /* JADX INFO: renamed from: i */
    public static final float m26766i(float f10, float f11) {
        float f12 = f11 - f10;
        if (f12 <= 0.0f) {
            return f11;
        }
        float f13 = f65756a;
        return (((float) Math.rint(f12 / f13)) * f13) + f10;
    }

    /* JADX INFO: renamed from: j */
    public static final C20149D1 m26767j(float f10, long j10, float f11, boolean z10, boolean z11, float f12, InterfaceC25604n interfaceC25604n, int i10, int i11) {
        float fMo6323r1;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        interfaceC25604n2.mo31810P(-437523133);
        boolean z12 = (i11 & 4) == 0;
        boolean z13 = (i11 & 16) != 0 ? false : z10;
        float fM19294B = ExtensionsKt.m19294B(f10, interfaceC25604n2);
        float fM19294B2 = ExtensionsKt.m19294B(f11, interfaceC25604n2);
        float fM19294B3 = ExtensionsKt.m19294B(f12, interfaceC25604n);
        InterfaceC4289c interfaceC4289c = (InterfaceC4289c) interfaceC25604n2.mo31835y(C21471o0.f69651h);
        Resources resources = (Resources) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30410c);
        Configuration configuration = (Configuration) interfaceC25604n2.mo31835y(AndroidCompositionLocals_androidKt.f30408a);
        interfaceC25604n2.mo31810P(1386604492);
        boolean zMo31809O = interfaceC25604n2.mo31809O(configuration) | interfaceC25604n2.mo31809O(resources);
        Object objMo31795A = interfaceC25604n2.mo31795A();
        InterfaceC25604n.a.C26305a c26305a = InterfaceC25604n.a.f87992a;
        if (zMo31809O || objMo31795A == c26305a) {
            objMo31795A = Float.valueOf(resources.getDimension(R.dimen.header_uber_extend_color_gradient_height));
            interfaceC25604n2.mo31830t(objMo31795A);
        }
        float fFloatValue = ((Number) objMo31795A).floatValue();
        interfaceC25604n2.mo31804J();
        float fM29859g = fM19294B3 > 0.0f ? C23539j.m29859g((fM19294B3 - fFloatValue) / fM19294B3, 0.0f, 1.0f) : 0.0f;
        float fMo6312A1 = interfaceC4289c.mo6312A1(C20152E1.f65158a);
        boolean z14 = z12;
        C20146C1 c20146c1M26768k = m26768k(fM19294B3, fM19294B, fM29859g, fMo6312A1, z11, z13, z14, fM19294B2);
        boolean z15 = z14;
        interfaceC25604n2.mo31810P(1386694639);
        boolean zMo31813c = interfaceC25604n2.mo31813c(z11);
        float f13 = c20146c1M26768k.f65121a;
        boolean zMo31814d = zMo31813c | interfaceC25604n2.mo31814d(f13);
        float f14 = c20146c1M26768k.f65122b;
        boolean zMo31814d2 = zMo31814d | interfaceC25604n2.mo31814d(f14) | interfaceC25604n2.mo31816f(j10);
        Object objMo31795A2 = interfaceC25604n2.mo31795A();
        if (zMo31814d2 || objMo31795A2 == c26305a) {
            if (z11) {
                long j11 = C7017y.f23611h;
                int[] iArrM28766d = C22193T1.m28766d(C1255m.m2187L(j11), C1255m.m2187L(j10));
                float f15 = f14 - f13;
                C10359b c10359b = new C10359b(21);
                c10359b.add(new Pair(Float.valueOf(0.0f), new C7017y(j11)));
                int i12 = 0;
                int i13 = 0;
                while (i12 < 20) {
                    c10359b.add(new Pair(Float.valueOf(((i13 / 19) * f15) + f13), new C7017y(C7017y.m9469b(j10, C7017y.m9471d(C1255m.m2189c(iArrM28766d[i12])) * C7017y.m9471d(j10)))));
                    i12++;
                    i13++;
                }
                objMo31795A2 = (Pair[]) C0354c.m560d(c10359b).toArray(new Pair[0]);
            } else {
                Float fValueOf = Float.valueOf(0.0f);
                long j12 = C7017y.f23611h;
                objMo31795A2 = new Pair[]{new Pair(fValueOf, new C7017y(j12)), new Pair(Float.valueOf(f13), new C7017y(j12)), new Pair(Float.valueOf(f14), new C7017y(j10)), new Pair(Float.valueOf(1.0f), new C7017y(j10))};
            }
            interfaceC25604n2.mo31830t(objMo31795A2);
        } else {
            fM19294B = fM19294B;
            fM29859g = fM29859g;
            z15 = z15;
        }
        Pair[] pairArr = (Pair[]) objMo31795A2;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31810P(1386713451);
        boolean zMo31809O2 = interfaceC25604n2.mo31809O(pairArr);
        float f16 = c20146c1M26768k.f65123c;
        boolean zMo31814d3 = zMo31809O2 | interfaceC25604n2.mo31814d(f16);
        Object objMo31795A3 = interfaceC25604n2.mo31795A();
        if (zMo31814d3 || objMo31795A3 == c26305a) {
            objMo31795A3 = AbstractC7014v.a.m9461d((Pair[]) Arrays.copyOf(pairArr, pairArr.length), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L), (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), 8);
            interfaceC25604n2 = interfaceC25604n;
            interfaceC25604n2.mo31830t(objMo31795A3);
        }
        AbstractC7014v abstractC7014v = (AbstractC7014v) objMo31795A3;
        interfaceC25604n2.mo31804J();
        if (C7017y.m9471d(j10) < 1.0f) {
            fMo6323r1 = Float.POSITIVE_INFINITY;
        } else {
            C20146C1 c20146c1M26768k2 = m26768k(fM19294B3, fM19294B, fM29859g, fMo6312A1, z11, z13, z15, interfaceC4289c.mo6312A1(m26766i(f12, f11)));
            fMo6323r1 = interfaceC4289c.mo6323r1(c20146c1M26768k2.f65122b * c20146c1M26768k2.f65123c);
        }
        interfaceC25604n2.mo31810P(1386752375);
        boolean zMo31809O3 = interfaceC25604n2.mo31809O(abstractC7014v) | interfaceC25604n2.mo31814d(fMo6323r1);
        Object objMo31795A4 = interfaceC25604n2.mo31795A();
        if (zMo31809O3 || objMo31795A4 == c26305a) {
            objMo31795A4 = new C20149D1(abstractC7014v, fMo6323r1);
            interfaceC25604n2.mo31830t(objMo31795A4);
        }
        C20149D1 c20149d1 = (C20149D1) objMo31795A4;
        interfaceC25604n2.mo31804J();
        interfaceC25604n2.mo31804J();
        return c20149d1;
    }

    /* JADX INFO: renamed from: k */
    public static final C20146C1 m26768k(float f10, float f11, float f12, float f13, boolean z10, boolean z11, boolean z12, float f14) {
        if (z10) {
            return new C20146C1(f12, 1.0f, f14);
        }
        float fM29859g = 0.65f;
        if (z11) {
            return new C20146C1(0.25f, 0.65f, f14 * 2.0f);
        }
        if (!z12) {
            return new C20146C1(0.25f, f11 > 0.0f ? C23539j.m29859g(((f13 * (f10 > 0.0f ? f14 / f10 : 1.0f)) + f14) / f11, 0.25f, 1.0f) : 0.25f, f11);
        }
        float f15 = f10 * 2.0f;
        if (f15 > 0.0f && f11 > 0.0f) {
            fM29859g = C23539j.m29859g(f11 / f15, 0.5f, 0.65f);
        }
        return new C20146C1(0.25f, fM29859g, f14 * 2.0f);
    }

    /* JADX INFO: renamed from: l */
    public static final void m26769l(InterfaceC6967M interfaceC6967M, float f10) {
        C19981l.m26525g(interfaceC6967M, "<this>");
        float fIntBitsToFloat = f10 * (Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)) > 0.0f ? (Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)) + 16.0f) / Float.intBitsToFloat((int) (interfaceC6967M.mo9349c() & 4294967295L)) : 1.0f);
        interfaceC6967M.mo9355r0(fIntBitsToFloat);
        interfaceC6967M.mo9351f1(fIntBitsToFloat);
    }
}
