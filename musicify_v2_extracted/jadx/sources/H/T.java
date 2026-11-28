package H;

import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class T extends kotlin.jvm.internal.n implements p308oi.q<O0.i, InterfaceC6988n, Integer, O0.i> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ U f5698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ N0 f5699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ P0 f5700c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public T(U u9, N0 n10, P0 p8) {
        super(3);
        this.f5698a = u9;
        this.f5699b = n10;
        this.f5700c = p8;
    }

    @Override // p308oi.q
    public final O0.i invoke(O0.i iVar, InterfaceC6988n interfaceC6988n, Integer num) {
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        num.intValue();
        interfaceC6988n2.P(1840112047);
        O0.i iVarD1 = iVar.d1(C1182p0.a(this.f5698a.a(), this.f5699b, this.f5700c, "animateEnterExit", interfaceC6988n2, 0));
        interfaceC6988n2.J();
        return iVarD1;
    }
}
