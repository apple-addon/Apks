package Sb;

import S.InterfaceC2052c0;
import kotlin.Unit;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class M implements p308oi.q<InterfaceC2052c0, InterfaceC6988n, Integer, Unit> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f19627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f19628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p507z1.X f19629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f19630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f19631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f19632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ O f19633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p308oi.l<Integer, Unit> f19634h;

    /* JADX WARN: Multi-variable type inference failed */
    public M(String str, long j10, p507z1.X x10, boolean z10, boolean z11, boolean z12, O o10, p308oi.l<? super Integer, Unit> lVar) {
        this.f19627a = str;
        this.f19628b = j10;
        this.f19629c = x10;
        this.f19630d = z10;
        this.f19631e = z11;
        this.f19632f = z12;
        this.f19633g = o10;
        this.f19634h = lVar;
    }

    @Override // p308oi.q
    public final Unit invoke(InterfaceC2052c0 interfaceC2052c0, InterfaceC6988n interfaceC6988n, Integer num) {
        O0.i.a aVar;
        p507z1.X x10;
        InterfaceC2052c0 FlowRow = interfaceC2052c0;
        InterfaceC6988n interfaceC6988n2 = interfaceC6988n;
        int iIntValue = num.intValue();
        kotlin.jvm.internal.l.g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC6988n2.O(FlowRow) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC6988n2.j()) {
            interfaceC6988n2.I();
        } else {
            interfaceC6988n2.P(-1073206005);
            p507z1.X x11 = this.f19629c;
            O0.i.a aVar2 = O0.i.a.f14365a;
            String str = this.f19627a;
            if (str == null || str.length() == 0) {
                aVar = aVar2;
                x10 = x11;
            } else {
                x10 = x11;
                aVar = aVar2;
                p446w0.S5.b(this.f19627a, FlowRow.b(aVar2), this.f19628b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, x10, interfaceC6988n2, 0, 0, 131064);
                interfaceC6988n2 = interfaceC6988n2;
            }
            interfaceC6988n2.J();
            interfaceC6988n2.P(-1073198302);
            O0.i.a aVar3 = aVar;
            if (this.f19630d) {
                N.d(R6.b.d(FlowRow.b(aVar3), this.f19631e ? 1.0f : 0.0f), x10, this.f19628b, interfaceC6988n2, 0, 0);
            }
            interfaceC6988n2.J();
            if (this.f19632f) {
                N.b(FlowRow.b(aVar3), this.f19633g, this.f19628b, x10, this.f19634h, interfaceC6988n2, 0);
            }
        }
        return Unit.f62964a;
    }
}
