package p095E7;

import java.util.List;
import p073D7.C0797c;
import p210Ji.C2934f;
import p803oi.InterfaceC21222a;
import p980yi.C25452U;

/* JADX INFO: renamed from: E7.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C1016m implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f3239a;

    /* JADX INFO: renamed from: b */
    public final Object f3240b;

    public /* synthetic */ C1016m(Object obj, int i10) {
        this.f3239a = i10;
        this.f3240b = obj;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f3239a) {
            case 0:
                return new C0797c((List) this.f3240b);
            default:
                return C2934f.a.m4769a(((C25452U) this.f3240b).f87579b);
        }
    }
}
