package O;

import Nj.C1727u0;
import Nj.InterfaceC1721r0;
import kotlin.Unit;
import p311p0.InterfaceC5634q;

/* JADX INFO: renamed from: O.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1783x implements p308oi.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14305a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f14306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f14307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f14308d;

    public /* synthetic */ C1783x(C1781w c1781w, B1 b10, InterfaceC1721r0 interfaceC1721r0, B0 b11) {
        this.f14306b = c1781w;
        this.f14307c = interfaceC1721r0;
        this.f14308d = b11;
    }

    @Override // p308oi.l
    public final Object invoke(Object obj) {
        switch (this.f14305a) {
            case 0:
                float fFloatValue = ((Float) obj).floatValue();
                C1781w c1781w = (C1781w) this.f14306b;
                float f10 = c1781w.f14278Q ? 1.0f : -1.0f;
                m1 m1Var = c1781w.f14277M;
                float fG = m1Var.g(m1Var.e(((B0) this.f14308d).a(m1Var.e(m1Var.h(f10 * fFloatValue))))) * f10;
                if (Math.abs(fG) < Math.abs(fFloatValue)) {
                    C1727u0.f((InterfaceC1721r0) this.f14307c, "Scroll animation cancelled because scroll was not consumed (" + fG + " < " + fFloatValue + ')');
                }
                break;
            default:
                p173i1.x xVar = (p173i1.x) obj;
                if (((InterfaceC5634q) this.f14306b).d(xVar.f59533c, (p311p0.E) this.f14307c)) {
                    xVar.a();
                    ((kotlin.jvm.internal.B) this.f14308d).f62965a = true;
                }
                break;
        }
        return Unit.f62964a;
    }

    public /* synthetic */ C1783x(InterfaceC5634q interfaceC5634q, p311p0.E e10, kotlin.jvm.internal.B b10) {
        this.f14306b = interfaceC5634q;
        this.f14307c = e10;
        this.f14308d = b10;
    }
}
