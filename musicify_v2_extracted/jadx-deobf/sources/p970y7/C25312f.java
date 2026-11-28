package p970y7;

import com.google.android.exoplayer2.util.Log;
import kotlin.Unit;
import p073D7.C0808n;
import p389Sb.C5981W5;
import p389Sb.C5988X5;
import p389Sb.C6191z5;
import p389Sb.InterfaceC5835B5;
import p568bc.C9934s;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: y7.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C25312f implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C0808n f86859a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C6191z5 f86860b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f86861c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ InterfaceC5835B5.a f86862d;

    public C25312f(C0808n c0808n, C6191z5 c6191z5, boolean z10, InterfaceC5835B5.a aVar) {
        this.f86859a = c0808n;
        this.f86860b = c6191z5;
        this.f86861c = z10;
        this.f86862d = aVar;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C0808n c0808n = this.f86859a;
            String str = c0808n.f2715c;
            C6191z5 c6191z5 = this.f86860b;
            C9934s c9934s = c6191z5.f20873a;
            boolean z10 = this.f86861c;
            long jM14197a = c9934s.m14197a(z10);
            InterfaceC5835B5.a aVar = this.f86862d;
            C5988X5 c5988x5 = new C5988X5(str, jM14197a, aVar.f19610a, Log.LOG_LEVEL_OFF);
            String str2 = c0808n.f2716d;
            C5981W5.m8380e(null, null, this.f86862d, c5988x5, str2 != null ? new C5988X5(str2, c6191z5.f20874b.m14197a(z10), aVar.f19611b, Log.LOG_LEVEL_OFF) : null, null, c6191z5.f20876d.m14197a(z10), c0808n.f2720h, interfaceC25604n2, 0, 35);
        }
        return Unit.f64582a;
    }
}
