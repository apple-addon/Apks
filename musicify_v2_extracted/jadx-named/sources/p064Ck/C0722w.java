package p064Ck;

import kotlin.Unit;
import p389Sb.EnumC5959T4;
import p408Ta.C6397a;
import p408Ta.EnumC6405e;
import p419U0.C6543c;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Ck.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class C0722w implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2428a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f2429b;

    public /* synthetic */ C0722w(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f2428a = i10;
        this.f2429b = interfaceC25623t0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f2428a) {
            case 0:
                return new C6543c(((C6543c) this.f2429b.getValue()).f22019a);
            case 1:
                this.f2429b.setValue(EnumC5959T4.NONE);
                return Unit.f64582a;
            default:
                return (EnumC6405e) ((C6397a) this.f2429b.getValue()).f21521a;
        }
    }
}
