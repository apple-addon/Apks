package Sb;

import S.C2062f1;
import V0.C2558y;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p446w0.C6488r4;
import p446w0.C6537y4;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.e3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2184e3 implements p308oi.q<p446w0.M4, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f20137a;

    public C2184e3(boolean z10) {
        this.f20137a = z10;
    }

    @Override // p308oi.q
    public final Unit invoke(p446w0.M4 m10, InterfaceC6988n interfaceC6988n, Integer num) {
        p446w0.M4 sliderState = m10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(sliderState, "sliderState");
        if ((iIntValue & 6) == 0) {
            iIntValue |= (iIntValue & 8) == 0 ? interfaceC6988n2.O(sliderState) : interfaceC6988n2.C(sliderState) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int i10 = iIntValue;
            C6537y4 c6537y4 = C6537y4.f79999a;
            O0.i iVarF = C2062f1.f(O0.i.a.f14365a, 3);
            float f10 = 0;
            p506z0.E1 e10 = Rb.n.f17009d;
            long j10 = ((p036bc.a) interfaceC6988n2.y(e10)).f35623J;
            long j11 = ((p036bc.a) interfaceC6988n2.y(e10)).f35623J;
            long jB = C2558y.b(((p036bc.a) interfaceC6988n2.y(e10)).f35623J, 0.4f);
            long j12 = C2558y.f23310h;
            C6488r4 c6488r4E = C6537y4.e(j10, j11, j12, jB, j12, j12, ((p036bc.a) interfaceC6988n2.y(e10)).f35616C, 0L, ((p036bc.a) interfaceC6988n2.y(e10)).f35618E, 0L, interfaceC6988n2, 640);
            interfaceC6988n2.P(681223746);
            Object objA = interfaceC6988n2.A();
            if (objA == InterfaceC6988n.a.f86081a) {
                objA = new C2177d3(0);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            c6537y4.b(sliderState, iVarF, this.f20137a, c6488r4E, (p308oi.p) objA, null, f10, 0.0f, interfaceC6988n2, 102260792 | (i10 & 14), BR.hasVariation);
        }
        return Unit.f62964a;
    }
}
