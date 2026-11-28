package p466x0;

import C3.C0984b;
import D1.f;
import D1.o;
import F3.m;
import H0.h;
import I.C0;
import K1.a;
import K1.b;
import K1.c;
import K1.d;
import K1.e;
import K1.i;
import K1.k;
import K1.l;
import O1.q;
import V0.AbstractC2555v;
import V0.C2558y;
import V0.d0;
import V0.e0;
import V0.i0;
import com.apple.android.music.playback.BR;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import kotlin.Unit;
import p020ai.n;
import p308oi.p;
import p425ui.j;
import p506z0.InterfaceC6988n;
import p507z1.B;
import p507z1.C;
import p507z1.C7025m;
import p507z1.C7036y;
import p507z1.C7037z;
import p507z1.L;
import p507z1.M;
import p507z1.X;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class z0 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ X f82735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ X f82736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C0.d f82737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0.d f82738d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f82739e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ C0.d f82740f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h f82741g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ F0 f82742h;

    public z0(X x10, X x11, C0.d dVar, C0.d dVar2, boolean z10, C0.d dVar3, h hVar, F0 f10) {
        this.f82735a = x10;
        this.f82736b = x11;
        this.f82737c = dVar;
        this.f82738d = dVar2;
        this.f82739e = z10;
        this.f82740f = dVar3;
        this.f82741g = hVar;
        this.f82742h = f10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        C c10;
        B b10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            float fFloatValue = ((Number) this.f82737c.f6585h.getValue()).floatValue();
            X x10 = this.f82735a;
            X x11 = this.f82736b;
            k kVar = M.f86299d;
            L l = x10.f86331a;
            k kVar2 = l.f86281a;
            L l10 = x11.f86331a;
            k kVar3 = l10.f86281a;
            boolean z10 = kVar2 instanceof b;
            k bVar = k.a.f9880a;
            if (!z10 && !(kVar3 instanceof b)) {
                long jC = m.C(kVar2.a(), kVar3.a(), fFloatValue);
                if (jC != 16) {
                    bVar = new c(jC);
                }
            } else if (z10 && (kVar3 instanceof b)) {
                b bVar2 = (b) kVar2;
                b bVar3 = (b) kVar3;
                AbstractC2555v abstractC2555v = (AbstractC2555v) M.b(fFloatValue, bVar2.f9857a, bVar3.f9857a);
                float fM = q.m(bVar2.f9858b, bVar3.f9858b, fFloatValue);
                if (abstractC2555v != null) {
                    if (abstractC2555v instanceof i0) {
                        long jK = C0984b.k(((i0) abstractC2555v).f23277a, fM);
                        if (jK != 16) {
                            bVar = new c(jK);
                        }
                    } else {
                        if (!(abstractC2555v instanceof d0)) {
                            throw new n();
                        }
                        bVar = new b((d0) abstractC2555v, fM);
                    }
                }
            } else {
                bVar = (k) M.b(fFloatValue, kVar2, kVar3);
            }
            k kVar4 = bVar;
            f fVar = (f) M.b(fFloatValue, l.f86286f, l10.f86286f);
            long jC2 = M.c(l.f86282b, l10.f86282b, fFloatValue);
            D1.p pVar = l.f86283c;
            if (pVar == null) {
                pVar = D1.p.f2517d;
            }
            D1.p pVar2 = l10.f86283c;
            if (pVar2 == null) {
                pVar2 = D1.p.f2517d;
            }
            D1.p pVar3 = new D1.p(j.h(q.n(fFloatValue, pVar.f2521a, pVar2.f2521a), 1, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE));
            D1.n nVar = (D1.n) M.b(fFloatValue, l.f86284d, l10.f86284d);
            o oVar = (o) M.b(fFloatValue, l.f86285e, l10.f86285e);
            String str = (String) M.b(fFloatValue, l.f86287g, l10.f86287g);
            long jC3 = M.c(l.f86288h, l10.f86288h, fFloatValue);
            a aVar = l.f86289i;
            float f10 = aVar != null ? aVar.f9856a : 0.0f;
            a aVar2 = l10.f86289i;
            float fM2 = q.m(f10, aVar2 != null ? aVar2.f9856a : 0.0f, fFloatValue);
            l lVar = l.f9881c;
            l lVar2 = l.f86290j;
            if (lVar2 == null) {
                lVar2 = lVar;
            }
            l lVar3 = l10.f86290j;
            if (lVar3 != null) {
                lVar = lVar3;
            }
            l lVar4 = new l(q.m(lVar2.f9882a, lVar.f9882a, fFloatValue), q.m(lVar2.f9883b, lVar.f9883b, fFloatValue));
            G1.c cVar = (G1.c) M.b(fFloatValue, l.f86291k, l10.f86291k);
            long jC4 = m.C(l.l, l10.l, fFloatValue);
            i iVar = (i) M.b(fFloatValue, l.f86292m, l10.f86292m);
            e0 e0Var = l.f86293n;
            if (e0Var == null) {
                e0Var = new e0();
            }
            e0 e0Var2 = l10.f86293n;
            if (e0Var2 == null) {
                e0Var2 = new e0();
            }
            long jC5 = m.C(e0Var.f23246a, e0Var2.f23246a, fFloatValue);
            long j10 = e0Var.f23247b;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (j10 >> 32));
            long j11 = e0Var2.f23247b;
            e0 e0Var3 = new e0(jC5, (((long) Float.floatToRawIntBits(q.m(fIntBitsToFloat, Float.intBitsToFloat((int) (j11 >> 32)), fFloatValue))) << 32) | (((long) Float.floatToRawIntBits(q.m(Float.intBitsToFloat((int) (j10 & 4294967295L)), Float.intBitsToFloat((int) (j11 & 4294967295L)), fFloatValue))) & 4294967295L), q.m(e0Var.f23248c, e0Var2.f23248c, fFloatValue));
            C c11 = l.f86294o;
            if (c11 == null && l10.f86294o == null) {
                c10 = null;
            } else {
                if (c11 == null) {
                    c11 = C.f86238a;
                }
                c10 = c11;
            }
            L l11 = new L(kVar4, jC2, pVar3, nVar, oVar, fVar, str, jC3, new a(fM2), lVar4, cVar, jC4, iVar, e0Var3, c10, (X0.f) M.b(fFloatValue, l.f86295p, l10.f86295p));
            int i10 = C7037z.f86430b;
            C7036y c7036y = x10.f86332b;
            K1.h hVar = new K1.h(c7036y.f86420a);
            C7036y c7036y2 = x11.f86332b;
            int i11 = ((K1.h) M.b(fFloatValue, hVar, new K1.h(c7036y2.f86420a))).f9874a;
            int i12 = ((K1.j) M.b(fFloatValue, new K1.j(c7036y.f86421b), new K1.j(c7036y2.f86421b))).f9879a;
            long jC6 = M.c(c7036y.f86422c, c7036y2.f86422c, fFloatValue);
            K1.m mVar = c7036y.f86423d;
            if (mVar == null) {
                mVar = K1.m.f9884c;
            }
            K1.m mVar2 = c7036y2.f86423d;
            if (mVar2 == null) {
                mVar2 = K1.m.f9884c;
            }
            K1.m mVar3 = new K1.m(M.c(mVar.f9885a, mVar2.f9885a, fFloatValue), M.c(mVar.f9886b, mVar2.f9886b, fFloatValue));
            B b11 = c7036y.f86424e;
            B b12 = c7036y2.f86424e;
            if (b11 == null && b12 == null) {
                b10 = null;
            } else {
                if (b11 == null) {
                    b11 = B.f86235c;
                }
                if (b12 == null) {
                    b12 = B.f86235c;
                }
                b10 = b11.f86236a == b12.f86236a ? b11 : new B(((C7025m) M.b(fFloatValue, new C7025m(b11.f86237b), new C7025m(b12.f86237b))).f86381a, ((Boolean) M.b(fFloatValue, Boolean.valueOf(b11.f86236a), Boolean.valueOf(b12.f86236a))).booleanValue());
            }
            X x12 = new X(l11, new C7036y(i11, i12, jC6, mVar3, b10, (K1.f) M.b(fFloatValue, c7036y.f86425f, c7036y2.f86425f), ((e) M.b(fFloatValue, new e(c7036y.f86426g), new e(c7036y2.f86426g))).f9863a, ((d) M.b(fFloatValue, new d(c7036y.f86427h), new d(c7036y2.f86427h))).f9860a, (K1.n) M.b(fFloatValue, c7036y.f86428i, c7036y2.f86428i)));
            if (this.f82739e) {
                x12 = X.a(x12, ((C2558y) this.f82740f.f6585h.getValue()).f23313a, 0L, null, null, 0L, null, 0, 0L, null, null, 0, 16777214);
            }
            G0.b(((C2558y) this.f82738d.f6585h.getValue()).f23313a, x12, H0.i.c(1157484991, true, new y0(this.f82741g, this.f82742h), interfaceC6988n2), interfaceC6988n2, BR.showDescription);
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
