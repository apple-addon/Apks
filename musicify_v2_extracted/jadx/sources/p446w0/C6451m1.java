package p446w0;

import F9.f;
import Nj.K;
import O0.c;
import O0.h;
import O0.i;
import S.C2057e;
import S.C2099x;
import S.C2103z;
import U.InterfaceC2404d;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import p291o1.E;
import p291o1.InterfaceC5563g;
import p308oi.l;
import p308oi.r;
import p447w1.C6552g;
import p466x0.L;
import p466x0.M;
import p466x0.P;
import p486y0.C6894n;
import p506z0.H1;
import p506z0.InterfaceC6988n;
import p506z0.J0;
import p507z1.X;

/* JADX INFO: renamed from: w0.m1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6451m1 implements r<InterfaceC2404d, Integer, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M f79384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P f79385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Long f79386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Long f79387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l<Long, Unit> f79388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ L f79389f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ H0 f79390g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Z3 f79391h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F0 f79392j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ List<C6552g> f79393k;

    /* JADX WARN: Multi-variable type inference failed */
    public C6451m1(M m10, P p8, Long l, Long l10, l<? super Long, Unit> lVar, L l11, H0 h3, Z3 z10, F0 f10, List<C6552g> list) {
        this.f79384a = m10;
        this.f79385b = p8;
        this.f79386c = l;
        this.f79387d = l10;
        this.f79388e = lVar;
        this.f79389f = l11;
        this.f79390g = h3;
        this.f79391h = z10;
        this.f79392j = f10;
        this.f79393k = list;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x017f  */
    @Override // p308oi.r
    public final Unit invoke(InterfaceC2404d interfaceC2404d, Integer num, InterfaceC6988n interfaceC6988n, Integer num2) {
        int i10;
        C6370a4 c6370a4;
        Object c6370a5;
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
            P pJ = this.f79384a.j(this.f79385b, iIntValue);
            i iVarD = interfaceC2404d2.d();
            C2103z c2103zA = C2099x.a(C2057e.f18733c, c.a.f14350m, interfaceC6988n2, 0);
            int iK = interfaceC6988n2.K();
            J0 j0Q = interfaceC6988n2.q();
            i iVarC = h.c(iVarD, interfaceC6988n2);
            InterfaceC5563g.f66765I.getClass();
            E.a aVar = InterfaceC5563g.a.f66767b;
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
            H1.c(c2103zA, InterfaceC5563g.a.f66771f, interfaceC6988n2);
            H1.c(j0Q, InterfaceC5563g.a.f66770e, interfaceC6988n2);
            InterfaceC5563g.a.b bVar = InterfaceC5563g.a.f66772g;
            if (interfaceC6988n2.g() || !kotlin.jvm.internal.l.c(interfaceC6988n2.A(), Integer.valueOf(iK))) {
                f.d(iK, interfaceC6988n2, iK, bVar);
            }
            H1.c(iVarC, InterfaceC5563g.a.f66769d, interfaceC6988n2);
            X xA = o6.a(C6894n.f84663v, interfaceC6988n2);
            List<C6552g> list = this.f79393k;
            F0 f10 = this.f79392j;
            H0 h3 = this.f79390g;
            M m10 = this.f79384a;
            C6444l1 c6444l1 = new C6444l1(h3, pJ, m10, list, f10);
            M m11 = m10;
            S5.a(xA, H0.i.c(-577031469, true, c6444l1, interfaceC6988n2), interfaceC6988n2, 48);
            Long l = this.f79386c;
            Long l10 = this.f79387d;
            if (l == null || l10 == null) {
                m11 = m11;
                l = l;
                f10 = f10;
                interfaceC6988n2.P(186488258);
                interfaceC6988n2.J();
                c6370a4 = null;
            } else {
                interfaceC6988n2.P(185956701);
                boolean zO = interfaceC6988n2.O(l) | interfaceC6988n2.O(l10);
                Object objA = interfaceC6988n2.A();
                if (zO || objA == InterfaceC6988n.a.f86081a) {
                    L lB = m11.b(l.longValue());
                    L lB2 = m11.b(l10.longValue());
                    long j10 = pJ.f82557f;
                    long j11 = lB.f82545d;
                    if (j11 <= j10) {
                        long j12 = lB2.f82545d;
                        long j13 = pJ.f82556e;
                        if (j12 < j13) {
                            c6370a5 = null;
                        } else {
                            boolean z10 = j11 >= j13;
                            boolean z11 = j12 <= j10;
                            int i11 = pJ.f82555d;
                            int i12 = z10 ? (lB.f82544c + i11) - 1 : i11;
                            int i13 = (i11 + (z11 ? lB2.f82544c : pJ.f82554c)) - 1;
                            c6370a5 = new C6370a4((((long) (i12 % 7)) << 32) | (((long) (i12 / 7)) & 4294967295L), (((long) (i13 % 7)) << 32) | (((long) (i13 / 7)) & 4294967295L), z10, z11);
                        }
                    } else {
                        c6370a5 = null;
                    }
                    interfaceC6988n2.t(c6370a5);
                } else {
                    c6370a5 = objA;
                }
                interfaceC6988n2.J();
                c6370a4 = (C6370a4) c6370a5;
            }
            U0.f(pJ, this.f79388e, this.f79389f.f82545d, l, l10, c6370a4, h3, this.f79391h, f10, m11.f82546a, interfaceC6988n2, 0);
            interfaceC6988n2.u();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
