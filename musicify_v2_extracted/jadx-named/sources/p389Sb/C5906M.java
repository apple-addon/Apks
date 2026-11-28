package p389Sb;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p294O0.InterfaceC4280i;
import p363R6.C5033b;
import p377S.InterfaceC5579c0;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21238q;
import p920w0.C23995S5;
import p984z0.InterfaceC25604n;
import p985z1.C25665X;

/* JADX INFO: renamed from: Sb.M */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5906M implements InterfaceC21238q<InterfaceC5579c0, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f19881a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f19882b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C25665X f19883c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f19884d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ boolean f19885e;

    /* JADX INFO: renamed from: f */
    public final /* synthetic */ boolean f19886f;

    /* JADX INFO: renamed from: g */
    public final /* synthetic */ C5920O f19887g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ InterfaceC21233l<Integer, Unit> f19888h;

    /* JADX WARN: Multi-variable type inference failed */
    public C5906M(String str, long j10, C25665X c25665x, boolean z10, boolean z11, boolean z12, C5920O c5920o, InterfaceC21233l<? super Integer, Unit> interfaceC21233l) {
        this.f19881a = str;
        this.f19882b = j10;
        this.f19883c = c25665x;
        this.f19884d = z10;
        this.f19885e = z11;
        this.f19886f = z12;
        this.f19887g = c5920o;
        this.f19888h = interfaceC21233l;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC5579c0 interfaceC5579c0, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC4280i.a aVar;
        C25665X c25665x;
        InterfaceC5579c0 FlowRow = interfaceC5579c0;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(FlowRow, "$this$FlowRow");
        if ((iIntValue & 6) == 0) {
            iIntValue |= interfaceC25604n2.mo31809O(FlowRow) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            interfaceC25604n2.mo31810P(-1073206005);
            C25665X c25665x2 = this.f19883c;
            InterfaceC4280i.a aVar2 = InterfaceC4280i.a.f14547a;
            String str = this.f19881a;
            if (str == null || str.length() == 0) {
                aVar = aVar2;
                c25665x = c25665x2;
            } else {
                c25665x = c25665x2;
                aVar = aVar2;
                C23995S5.m30325b(this.f19881a, FlowRow.mo8178b(aVar2), this.f19882b, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, c25665x, interfaceC25604n2, 0, 0, 131064);
                interfaceC25604n2 = interfaceC25604n2;
            }
            interfaceC25604n2.mo31804J();
            interfaceC25604n2.mo31810P(-1073198302);
            InterfaceC4280i.a aVar3 = aVar;
            if (this.f19884d) {
                C5913N.m8345d(C5033b.m7328d(FlowRow.mo8178b(aVar3), this.f19885e ? 1.0f : 0.0f), c25665x, this.f19882b, interfaceC25604n2, 0, 0);
            }
            interfaceC25604n2.mo31804J();
            if (this.f19886f) {
                C5913N.m8343b(FlowRow.mo8178b(aVar3), this.f19887g, this.f19882b, c25665x, this.f19888h, interfaceC25604n2, 0);
            }
        }
        return Unit.f64582a;
    }
}
