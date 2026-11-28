package p032Ba;

import kotlin.Unit;
import p048C4.C0558f;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ba.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C0323k implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f1135a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f1136b;

    public /* synthetic */ C0323k(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f1135a = i10;
        this.f1136b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f1135a) {
            case 0:
                this.f1136b.setValue(Boolean.FALSE);
                return Unit.f64582a;
            default:
                return C0558f.m1093h(Boolean.valueOf(((String) this.f1136b.getValue()).length() > 0));
        }
    }
}
