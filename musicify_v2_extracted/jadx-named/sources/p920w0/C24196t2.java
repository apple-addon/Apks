package p920w0;

import kotlin.Unit;
import p803oi.InterfaceC21222a;

/* JADX INFO: renamed from: w0.t2 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C24196t2 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f81575a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f81576b;

    public /* synthetic */ C24196t2(int i10, InterfaceC21222a interfaceC21222a) {
        this.f81575a = i10;
        this.f81576b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f81575a) {
            case 0:
                this.f81576b.invoke();
                return Boolean.TRUE;
            default:
                this.f81576b.invoke();
                return Unit.f64582a;
        }
    }
}
