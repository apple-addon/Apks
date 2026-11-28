package Sb;

import kotlin.Unit;
import p446w0.C6537y4;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: Sb.c3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2170c3 implements p308oi.q<p446w0.M4, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Q.k f20084a;

    public C2170c3(Q.k kVar) {
        this.f20084a = kVar;
    }

    @Override // p308oi.q
    public final Unit invoke(p446w0.M4 m10, InterfaceC6988n interfaceC6988n, Integer num) {
        p446w0.M4 it = m10;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(it, "it");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            float f10 = 14;
            C6537y4.f79999a.a(this.f20084a, S.D0.c(O0.i.a.f14365a, 0.0f, 1, 1), null, false, Ei.k0.b(f10, f10), interfaceC6988n2, 221238, 12);
        }
        return Unit.f62964a;
    }
}
