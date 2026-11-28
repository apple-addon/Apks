package Sb;

import C3.C0993k;
import S.C2062f1;
import com.apple.android.music.R;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class D implements p308oi.p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f19396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19397b;

    public D(long j10, boolean z10) {
        this.f19396a = z10;
        this.f19397b = j10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            O0.i.a aVar = O0.i.a.f14365a;
            O0.i iVarW = C2062f1.w(aVar, O0.c.a.f14343e, 2);
            interfaceC6988n2.P(1315713652);
            boolean z10 = this.f19396a;
            p025b1.d dVarB = z10 ? p411u1.f.b(R.drawable.navbar_close, interfaceC6988n2, 54) : p350r0.a.a();
            interfaceC6988n2.J();
            p446w0.R1.c(dVarB, z10 ? C0993k.b(interfaceC6988n2, 2132699650, R.string.ax_close_button, interfaceC6988n2) : C0993k.b(interfaceC6988n2, 2132784621, R.string.back, interfaceC6988n2), iVarW, this.f19397b, interfaceC6988n2, BR.showDescription, 0);
            E1.M.c(C2062f1.s(aVar, 25), interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
