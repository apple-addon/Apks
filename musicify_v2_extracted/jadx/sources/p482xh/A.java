package p482xh;

import H0.h;
import O1.c;
import S.O0;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class A extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f83909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f83910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f83911c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public A(h hVar, c cVar, int i10) {
        super(2);
        this.f83909a = hVar;
        this.f83910b = cVar;
        this.f83911c = i10;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f83909a.invoke(O0.b(0.0f, this.f83910b.q1(this.f83911c), 0.0f, 0.0f, 13), interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
