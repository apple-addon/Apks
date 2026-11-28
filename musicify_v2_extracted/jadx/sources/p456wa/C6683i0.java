package p456wa;

import N8.d;
import U.InterfaceC2404d;
import Vb.X;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p308oi.p;
import p308oi.q;
import p506z0.InterfaceC6988n;
import p506z0.V;

/* JADX INFO: renamed from: wa.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C6683i0 implements q<InterfaceC2404d, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ B0 f82084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Integer f82085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d f82086c;

    public C6683i0(B0 b10, Integer num, d dVar) {
        this.f82084a = b10;
        this.f82085b = num;
        this.f82086c = dVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2404d interfaceC2404d, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC2404d item = interfaceC2404d;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        l.g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            int iIntValue2 = this.f82085b.intValue();
            B0 b10 = this.f82084a;
            X.d(null, b10, iIntValue2, interfaceC6988n2, 0);
            String id2 = b10.getId();
            interfaceC6988n2.P(811273648);
            boolean zC = interfaceC6988n2.C(b10);
            d dVar = this.f82086c;
            boolean zC2 = zC | interfaceC6988n2.C(dVar);
            Object objA = interfaceC6988n2.A();
            if (zC2 || objA == InterfaceC6988n.a.f86081a) {
                objA = new C6681h0(b10, dVar, null);
                interfaceC6988n2.t(objA);
            }
            interfaceC6988n2.J();
            V.g(id2, (p) objA, interfaceC6988n2);
        }
        return Unit.f62964a;
    }
}
