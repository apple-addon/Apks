package p941x0;

import ai.C8537n;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.Unit;
import p047C3.C0514b;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p112F3.C1255m;
import p131G1.C1483c;
import p151H0.C1852h;
import p151H0.C1853i;
import p170I.C2046C0;
import p214K1.C3069a;
import p214K1.C3070b;
import p214K1.C3071c;
import p214K1.C3072d;
import p214K1.C3073e;
import p214K1.C3074f;
import p214K1.C3076h;
import p214K1.C3077i;
import p214K1.C3078j;
import p214K1.C3080l;
import p214K1.C3081m;
import p214K1.C3082n;
import p214K1.InterfaceC3079k;
import p295O1.C4303q;
import p438V0.AbstractC6987d0;
import p438V0.AbstractC7014v;
import p438V0.C6989e0;
import p438V0.C6997i0;
import p438V0.C7017y;
import p478X0.AbstractC7569f;
import p803oi.InterfaceC21237p;
import p902ui.C23539j;
import p984z0.InterfaceC25604n;
import p985z1.C25644B;
import p985z1.C25645C;
import p985z1.C25654L;
import p985z1.C25655M;
import p985z1.C25665X;
import p985z1.C25682m;
import p985z1.C25694y;
import p985z1.C25695z;

/* JADX INFO: renamed from: x0.z0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24850z0 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C25665X f84583a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C25665X f84584b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C2046C0.d f84585c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C2046C0.d f84586d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f84587e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2046C0.d f84588f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C1852h f84589g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C24775F0 f84590h;

    public C24850z0(C25665X c25665x, C25665X c25665x2, C2046C0.d dVar, C2046C0.d dVar2, boolean z10, C2046C0.d dVar3, C1852h c1852h, C24775F0 c24775f0) {
        this.f84583a = c25665x;
        this.f84584b = c25665x2;
        this.f84585c = dVar;
        this.f84586d = dVar2;
        this.f84587e = z10;
        this.f84588f = dVar3;
        this.f84589g = c1852h;
        this.f84590h = c24775f0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        C25645C c25645c;
        C25644B c25644b;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            float fFloatValue = ((Number) this.f84585c.f6649h.getValue()).floatValue();
            C25665X c25665x = this.f84583a;
            C25665X c25665x2 = this.f84584b;
            InterfaceC3079k interfaceC3079k = C25655M.f88217d;
            C25654L c25654l = c25665x.f88249a;
            InterfaceC3079k interfaceC3079k2 = c25654l.f88198a;
            C25654L c25654l2 = c25665x2.f88249a;
            InterfaceC3079k interfaceC3079k3 = c25654l2.f88198a;
            boolean z10 = interfaceC3079k2 instanceof C3070b;
            InterfaceC3079k c3070b = InterfaceC3079k.a.f9992a;
            if (!z10 && !(interfaceC3079k3 instanceof C3070b)) {
                long jM2178C = C1255m.m2178C(interfaceC3079k2.mo4889a(), interfaceC3079k3.mo4889a(), fFloatValue);
                if (jM2178C != 16) {
                    c3070b = new C3071c(jM2178C);
                }
            } else if (z10 && (interfaceC3079k3 instanceof C3070b)) {
                C3070b c3070b2 = (C3070b) interfaceC3079k2;
                C3070b c3070b3 = (C3070b) interfaceC3079k3;
                AbstractC7014v abstractC7014v = (AbstractC7014v) C25655M.m31968b(fFloatValue, c3070b2.f9969a, c3070b3.f9969a);
                float fM6514m = C4303q.m6514m(c3070b2.f9970b, c3070b3.f9970b, fFloatValue);
                if (abstractC7014v != null) {
                    if (abstractC7014v instanceof C6997i0) {
                        long jM952k = C0514b.m952k(((C6997i0) abstractC7014v).f23578a, fM6514m);
                        if (jM952k != 16) {
                            c3070b = new C3071c(jM952k);
                        }
                    } else {
                        if (!(abstractC7014v instanceof AbstractC6987d0)) {
                            throw new C8537n();
                        }
                        c3070b = new C3070b((AbstractC6987d0) abstractC7014v, fM6514m);
                    }
                }
            } else {
                c3070b = (InterfaceC3079k) C25655M.m31968b(fFloatValue, interfaceC3079k2, interfaceC3079k3);
            }
            InterfaceC3079k interfaceC3079k4 = c3070b;
            AbstractC0751f abstractC0751f = (AbstractC0751f) C25655M.m31968b(fFloatValue, c25654l.f88203f, c25654l2.f88203f);
            long jM31969c = C25655M.m31969c(c25654l.f88199b, c25654l2.f88199b, fFloatValue);
            C0761p c0761p = c25654l.f88200c;
            if (c0761p == null) {
                c0761p = C0761p.f2516d;
            }
            C0761p c0761p2 = c25654l2.f88200c;
            if (c0761p2 == null) {
                c0761p2 = C0761p.f2516d;
            }
            C0761p c0761p3 = new C0761p(C23539j.m29860h(C4303q.m6515n(fFloatValue, c0761p.f2520a, c0761p2.f2520a), 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
            C0759n c0759n = (C0759n) C25655M.m31968b(fFloatValue, c25654l.f88201d, c25654l2.f88201d);
            C0760o c0760o = (C0760o) C25655M.m31968b(fFloatValue, c25654l.f88202e, c25654l2.f88202e);
            String str = (String) C25655M.m31968b(fFloatValue, c25654l.f88204g, c25654l2.f88204g);
            long jM31969c2 = C25655M.m31969c(c25654l.f88205h, c25654l2.f88205h, fFloatValue);
            C3069a c3069a = c25654l.f88206i;
            float f10 = c3069a != null ? c3069a.f9968a : 0.0f;
            C3069a c3069a2 = c25654l2.f88206i;
            float fM6514m2 = C4303q.m6514m(f10, c3069a2 != null ? c3069a2.f9968a : 0.0f, fFloatValue);
            C3080l c3080l = C3080l.f9993c;
            C3080l c3080l2 = c25654l.f88207j;
            if (c3080l2 == null) {
                c3080l2 = c3080l;
            }
            C3080l c3080l3 = c25654l2.f88207j;
            if (c3080l3 != null) {
                c3080l = c3080l3;
            }
            C3080l c3080l4 = new C3080l(C4303q.m6514m(c3080l2.f9994a, c3080l.f9994a, fFloatValue), C4303q.m6514m(c3080l2.f9995b, c3080l.f9995b, fFloatValue));
            C1483c c1483c = (C1483c) C25655M.m31968b(fFloatValue, c25654l.f88208k, c25654l2.f88208k);
            long jM2178C2 = C1255m.m2178C(c25654l.f88209l, c25654l2.f88209l, fFloatValue);
            C3077i c3077i = (C3077i) C25655M.m31968b(fFloatValue, c25654l.f88210m, c25654l2.f88210m);
            C6989e0 c6989e0 = c25654l.f88211n;
            if (c6989e0 == null) {
                c6989e0 = new C6989e0();
            }
            C6989e0 c6989e1 = c25654l2.f88211n;
            if (c6989e1 == null) {
                c6989e1 = new C6989e0();
            }
            long jM2178C3 = C1255m.m2178C(c6989e0.f23547a, c6989e1.f23547a, fFloatValue);
            long j10 = c6989e0.f23548b;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            long j11 = c6989e1.f23548b;
            C6989e0 c6989e2 = new C6989e0(jM2178C3, (((long) Float.floatToRawIntBits(C4303q.m6514m(fIntBitsToFloat, Float.intBitsToFloat((int) (j11 >> 32)), fFloatValue))) << 32) | (((long) Float.floatToRawIntBits(C4303q.m6514m(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)), fFloatValue))) & 4294967295L), C4303q.m6514m(c6989e0.f23549c, c6989e1.f23549c, fFloatValue));
            C25645C c25645c2 = c25654l.f88212o;
            if (c25645c2 == null && c25654l2.f88212o == null) {
                c25645c = null;
            } else {
                if (c25645c2 == null) {
                    c25645c2 = C25645C.f88153a;
                }
                c25645c = c25645c2;
            }
            C25654L c25654l3 = new C25654L(interfaceC3079k4, jM31969c, c0761p3, c0759n, c0760o, abstractC0751f, str, jM31969c2, new C3069a(fM6514m2), c3080l4, c1483c, jM2178C2, c3077i, c6989e2, c25645c, (AbstractC7569f) C25655M.m31968b(fFloatValue, c25654l.f88213p, c25654l2.f88213p));
            int i10 = C25695z.f88348b;
            C25694y c25694y = c25665x.f88250b;
            C3076h c3076h = new C3076h(c25694y.f88338a);
            C25694y c25694y2 = c25665x2.f88250b;
            int i11 = ((C3076h) C25655M.m31968b(fFloatValue, c3076h, new C3076h(c25694y2.f88338a))).f9986a;
            int i12 = ((C3078j) C25655M.m31968b(fFloatValue, new C3078j(c25694y.f88339b), new C3078j(c25694y2.f88339b))).f9991a;
            long jM31969c3 = C25655M.m31969c(c25694y.f88340c, c25694y2.f88340c, fFloatValue);
            C3081m c3081m = c25694y.f88341d;
            if (c3081m == null) {
                c3081m = C3081m.f9996c;
            }
            C3081m c3081m2 = c25694y2.f88341d;
            if (c3081m2 == null) {
                c3081m2 = C3081m.f9996c;
            }
            C3081m c3081m3 = new C3081m(C25655M.m31969c(c3081m.f9997a, c3081m2.f9997a, fFloatValue), C25655M.m31969c(c3081m.f9998b, c3081m2.f9998b, fFloatValue));
            C25644B c25644b2 = c25694y.f88342e;
            C25644B c25644b3 = c25694y2.f88342e;
            if (c25644b2 == null && c25644b3 == null) {
                c25644b = null;
            } else {
                if (c25644b2 == null) {
                    c25644b2 = C25644B.f88150c;
                }
                if (c25644b3 == null) {
                    c25644b3 = C25644B.f88150c;
                }
                c25644b = c25644b2.f88151a == c25644b3.f88151a ? c25644b2 : new C25644B(((C25682m) C25655M.m31968b(fFloatValue, new C25682m(c25644b2.f88152b), new C25682m(c25644b3.f88152b))).f88299a, ((Boolean) C25655M.m31968b(fFloatValue, Boolean.valueOf(c25644b2.f88151a), Boolean.valueOf(c25644b3.f88151a))).booleanValue());
            }
            C25665X c25665x3 = new C25665X(c25654l3, new C25694y(i11, i12, jM31969c3, c3081m3, c25644b, (C3074f) C25655M.m31968b(fFloatValue, c25694y.f88343f, c25694y2.f88343f), ((C3073e) C25655M.m31968b(fFloatValue, new C3073e(c25694y.f88344g), new C3073e(c25694y2.f88344g))).f9975a, ((C3072d) C25655M.m31968b(fFloatValue, new C3072d(c25694y.f88345h), new C3072d(c25694y2.f88345h))).f9972a, (C3082n) C25655M.m31968b(fFloatValue, c25694y.f88346i, c25694y2.f88346i)));
            if (this.f84587e) {
                c25665x3 = C25665X.m31994a(c25665x3, ((C7017y) this.f84588f.f6649h.getValue()).f23614a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            C24777G0.m30851b(((C7017y) this.f84586d.f6649h.getValue()).f23614a, c25665x3, C1853i.m3073c(1157484991, true, new C24848y0(this.f84589g, this.f84590h), interfaceC25604n2), interfaceC25604n2, C13449BR.showDescription);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
