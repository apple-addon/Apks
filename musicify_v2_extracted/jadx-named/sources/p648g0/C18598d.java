package p648g0;

import ai.C8531h;
import p356R.C4907d;
import p757m1.InterfaceC20458A;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: g0.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C18598d implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f59961a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC25623t0 f59962b;

    public /* synthetic */ C18598d(InterfaceC25623t0 interfaceC25623t0, int i10) {
        this.f59961a = i10;
        this.f59962b = interfaceC25623t0;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f59961a) {
            case 0:
                InterfaceC20458A interfaceC20458A = (InterfaceC20458A) this.f59962b.getValue();
                if (interfaceC20458A != null) {
                    return interfaceC20458A;
                }
                C4907d.m7142d("Required value was null.");
                throw new C8531h();
            default:
                InterfaceC20458A interfaceC20458A2 = (InterfaceC20458A) this.f59962b.getValue();
                if (interfaceC20458A2 != null) {
                    return interfaceC20458A2;
                }
                C4907d.m7142d("Required value was null.");
                throw new C8531h();
        }
    }
}
