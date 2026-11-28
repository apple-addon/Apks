package p242la;

import Ba.C;
import kotlin.Unit;
import p025b1.d;
import p308oi.a;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: la.k1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5351k1 implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f64036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a<Unit> f64037b;

    public C5351k1(d dVar, a<Unit> aVar) {
        this.f64036a = dVar;
        this.f64037b = aVar;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 3) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else if (this.f64036a != null) {
            interfaceC6988n2.P(450273741);
            C.f988a.a(null, null, this.f64036a, this.f64037b, interfaceC6988n2, 24576, 3);
            interfaceC6988n2.J();
        } else {
            interfaceC6988n2.P(450444613);
            C.f988a.a(null, null, null, this.f64037b, interfaceC6988n2, 24576, 7);
            interfaceC6988n2.J();
        }
        return Unit.f62964a;
    }
}
