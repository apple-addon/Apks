package p920w0;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p035Bd.C0354c;
import p803oi.InterfaceC21233l;
import p921w1.C24245D;
import p921w1.C24249H;
import p921w1.InterfaceC24253L;
import p985z1.C25672c;
import vi.InterfaceC23823l;

/* JADX INFO: renamed from: w0.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C23942L0 implements InterfaceC21233l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f80118a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f80119b;

    public /* synthetic */ C23942L0(String str, int i10) {
        this.f80118a = i10;
        this.f80119b = str;
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Object obj) {
        String str = this.f80119b;
        InterfaceC24253L semantics = (InterfaceC24253L) obj;
        switch (this.f80118a) {
            case 0:
                C25672c c25672c = new C25672c(str);
                InterfaceC23823l<Object>[] interfaceC23823lArr = C24249H.f81936a;
                semantics.mo11527d(C24245D.f81874B, C0354c.m568l(c25672c));
                C24249H.m30474n(semantics, 0);
                break;
            case 1:
                C24249H.m30468h(str, semantics);
                C24249H.m30474n(semantics, 5);
                break;
            default:
                C19981l.m26525g(semantics, "$this$semantics");
                C24249H.m30474n(semantics, 0);
                C24249H.m30468h(str, semantics);
                break;
        }
        return Unit.f64582a;
    }
}
