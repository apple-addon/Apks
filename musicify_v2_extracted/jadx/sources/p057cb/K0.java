package p057cb;

import E1.M;
import O0.i;
import Rb.n;
import S.C2062f1;
import Sb.I4;
import U.InterfaceC2404d;
import W8.c;
import com.apple.android.music.playback.BR;
import java.util.ArrayList;
import kotlin.Unit;
import p013ab.f;
import p308oi.a;
import p308oi.l;
import p308oi.p;
import p308oi.q;
import p308oi.r;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class K0 implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f36734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a f36735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ a f36736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f36737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f36738e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q f36739f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f36740g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P f36741h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ a f36742j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ l f36743k;

    public K0(ArrayList arrayList, a aVar, a aVar2, a aVar3, l lVar, q qVar, p pVar, P p8, a aVar4, l lVar2) {
        this.f36734a = arrayList;
        this.f36735b = aVar;
        this.f36736c = aVar2;
        this.f36737d = aVar3;
        this.f36738e = lVar;
        this.f36739f = qVar;
        this.f36740g = pVar;
        this.f36741h = p8;
        this.f36742j = aVar4;
        this.f36743k = lVar2;
    }

    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        a aVar;
        InterfaceC2404d interfaceC2404d2 = interfaceC2404d;
        int iIntValue = num.intValue();
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue2 = num2.intValue();
        if ((iIntValue2 & 6) == 0) {
            i10 = (interfaceC6988n2.O(interfaceC2404d2) ? 4 : 2) | iIntValue2;
        } else {
            i10 = iIntValue2;
        }
        if ((iIntValue2 & 48) == 0) {
            i10 |= interfaceC6988n2.e(iIntValue) ? 32 : 16;
        }
        if (interfaceC6988n2.s(i10 & 1, (i10 & BR.forceLyricsButtonEnabled) != 146)) {
            f fVar = (f) this.f36734a.get(iIntValue);
            interfaceC6988n2.P(525578015);
            if (fVar instanceof f.c) {
                interfaceC6988n2.P(-1507066689);
                L0.d(((f.c) fVar).f28955a, this.f36735b, this.f36736c, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else if (fVar instanceof f.d) {
                interfaceC6988n2.P(-1507057233);
                L0.b(this.f36737d, ((f.d) fVar).f28956a, interfaceC6988n2, 0);
                interfaceC6988n2.J();
            } else {
                boolean z10 = fVar instanceof f.a;
                i.a aVar2 = i.a.f14365a;
                l lVar = this.f36738e;
                if (z10) {
                    interfaceC6988n2.P(526122901);
                    f.a aVar3 = (f.a) fVar;
                    String str = aVar3.f28950a;
                    c cVar = c.f24807b;
                    interfaceC6988n2.P(-1507040164);
                    if (aVar3.f28953d) {
                        interfaceC6988n2.P(-1507038166);
                        boolean zO = interfaceC6988n2.O(lVar) | interfaceC6988n2.O(fVar);
                        Object objA = interfaceC6988n2.A();
                        if (zO || objA == InterfaceC6988n.a.f86081a) {
                            objA = new D0(lVar, (f.a) fVar);
                            interfaceC6988n2.t(objA);
                        }
                        aVar = (a) objA;
                        interfaceC6988n2.J();
                    } else {
                        aVar = null;
                    }
                    a aVar4 = aVar;
                    interfaceC6988n2.J();
                    I4.a(null, str, null, aVar3.f28951b, cVar, 0, false, false, false, null, null, aVar4, this.f36739f, this.f36740g, false, interfaceC6988n2, 196608, 0, 36813);
                    interfaceC6988n2 = interfaceC6988n2;
                    M.c(C2062f1.f(aVar2, A.f36657o), interfaceC6988n2);
                    interfaceC6988n2.J();
                } else if (fVar instanceof f.e) {
                    interfaceC6988n2.P(526943378);
                    F.a(n.f17013h.b(this.f36741h), H0.i.c(1020492027, true, new G0((f.e) fVar, lVar, this.f36743k, this.f36740g), interfaceC6988n2), interfaceC6988n2, 56);
                    M.c(C2062f1.f(aVar2, A.f36657o), interfaceC6988n2);
                    interfaceC6988n2.J();
                } else if (fVar instanceof f.b) {
                    interfaceC6988n2.P(-1506983973);
                    L0.a(this.f36742j, interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                } else {
                    if (!(fVar instanceof f.C0334f)) {
                        interfaceC6988n2.P(-1507066524);
                        interfaceC6988n2.J();
                        throw new p020ai.n();
                    }
                    interfaceC6988n2.P(-1506977797);
                    L0.c(interfaceC6988n2, 0);
                    interfaceC6988n2.J();
                }
            }
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
