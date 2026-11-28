package p446w0;

import H0.h;
import H0.i;
import V0.C2558y;
import kotlin.Unit;
import p308oi.p;
import p506z0.F;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: w0.i2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6424i2 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f79236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C6375b2 f79237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f79238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f79239d;

    public C6424i2(h hVar, C6375b2 c6375b2, boolean z10, h hVar2) {
        this.f79236a = hVar;
        this.f79237b = c6375b2;
        this.f79238c = z10;
        this.f79239d = hVar2;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        if (interfaceC6988n2.s(iIntValue & 1, (iIntValue & 3) != 2)) {
            boolean z10 = this.f79238c;
            C6375b2 c6375b2 = this.f79237b;
            h hVar = this.f79236a;
            if (hVar != null) {
                interfaceC6988n2.P(-864613220);
                F.a(C6519w0.f79895a.b(new C2558y(z10 ? c6375b2.f78945b : c6375b2.f78948e)), i.c(1241781204, true, new C6410g2(hVar), interfaceC6988n2), interfaceC6988n2, 56);
                interfaceC6988n2.J();
            } else {
                interfaceC6988n2.P(-864293207);
                interfaceC6988n2.J();
            }
            F.a(C6519w0.f79895a.b(new C2558y(z10 ? c6375b2.f78944a : c6375b2.f78947d)), i.c(-893579015, true, new C6417h2(hVar, this.f79239d), interfaceC6988n2), interfaceC6988n2, 56);
            interfaceC6988n2.P(-863072055);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.I();
        }
        return Unit.f62964a;
    }
}
