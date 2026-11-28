package p529Zb;

import java.util.List;
import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Zb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C8258e implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f28672a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p f28673b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f28674c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ List f28675d;

    public /* synthetic */ C8258e(InterfaceC21237p interfaceC21237p, int i10, List list, int i11) {
        this.f28672a = i11;
        this.f28673b = interfaceC21237p;
        this.f28674c = i10;
        this.f28675d = list;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f28672a) {
            case 0:
                this.f28673b.invoke(Integer.valueOf(this.f28674c), this.f28675d);
                break;
            default:
                this.f28673b.invoke(Integer.valueOf(this.f28674c), this.f28675d);
                break;
        }
        return Unit.f64582a;
    }
}
