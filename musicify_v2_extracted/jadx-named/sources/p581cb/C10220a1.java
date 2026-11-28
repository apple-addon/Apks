package p581cb;

import kotlin.Unit;
import p803oi.InterfaceC21222a;
import p880t7.C23292b;

/* JADX INFO: renamed from: cb.a1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C10220a1 implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f37475a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21222a f37476b;

    public /* synthetic */ C10220a1(int i10, InterfaceC21222a interfaceC21222a) {
        this.f37475a = i10;
        this.f37476b = interfaceC21222a;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f37475a) {
            case 0:
                this.f37476b.invoke();
                return Unit.f64582a;
            case 1:
                return Float.valueOf(((C23292b) this.f37476b.invoke()).f77858d);
            default:
                InterfaceC21222a interfaceC21222a = this.f37476b;
                if (interfaceC21222a != null) {
                    interfaceC21222a.invoke();
                }
                return Unit.f64582a;
        }
    }
}
