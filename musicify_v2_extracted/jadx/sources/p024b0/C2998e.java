package p024b0;

import O0.i;
import S0.f;
import V0.r;
import p308oi.l;
import p308oi.q;
import p311p0.A0;
import p311p0.B0;
import p311p0.C5627j;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: b0.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C2998e implements q {
    @Override // p308oi.q
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        i iVar = (i) obj;
        InterfaceC6988n interfaceC6988n = (InterfaceC6988n) obj2;
        ((Integer) obj3).getClass();
        interfaceC6988n.P(-2126899193);
        final long j10 = ((A0) interfaceC6988n.y(B0.f67495a)).f67489a;
        i.a aVar = i.a.f14365a;
        boolean zF = interfaceC6988n.f(j10);
        Object objA = interfaceC6988n.A();
        if (zF || objA == InterfaceC6988n.a.f86081a) {
            objA = new l() { // from class: b0.f
                @Override // p308oi.l
                public final Object invoke(Object obj4) {
                    f fVar = (f) obj4;
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (fVar.f18920a.c() >> 32)) / 2.0f;
                    return fVar.d(new C2986a(fIntBitsToFloat, C5627j.d(fVar, fIntBitsToFloat), new r(j10, 5)));
                }
            };
            interfaceC6988n.t(objA);
        }
        i iVarD1 = iVar.d1(S0.l.b(aVar, (l) objA));
        interfaceC6988n.J();
        return iVarD1;
    }
}
