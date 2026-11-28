package p482xh;

import H0.h;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.p;
import p506z0.InterfaceC6988n;

/* JADX INFO: renamed from: xh.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6878x extends n implements p<InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f84110a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ P<Object> f84111b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6878x(h hVar, P p8) {
        super(2);
        this.f84110a = hVar;
        this.f84111b = p8;
    }

    @Override // p308oi.p
    public final Unit invoke(InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        if ((num.intValue() & 11) == 2 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            this.f84110a.invoke(this.f84111b.f83966b, interfaceC6988n2, 0);
        }
        return Unit.f62964a;
    }
}
