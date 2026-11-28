package p449Vb;

import kotlin.Unit;
import p282N8.C3932d;
import p803oi.InterfaceC21222a;
import p984z0.InterfaceC25623t0;

/* JADX INFO: renamed from: Vb.V */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C7116V implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f24141a = 1;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f24142b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f24143c;

    public /* synthetic */ C7116V(C3932d c3932d, String str) {
        this.f24143c = c3932d;
        this.f24142b = str;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        switch (this.f24141a) {
            case 0:
                ((InterfaceC25623t0) this.f24143c).setValue(this.f24142b);
                break;
            default:
                C3932d c3932d = (C3932d) this.f24143c;
                if (c3932d != null) {
                    c3932d.m6037j(this.f24142b);
                }
                break;
        }
        return Unit.f64582a;
    }

    public /* synthetic */ C7116V(InterfaceC25623t0 interfaceC25623t0, String str) {
        this.f24142b = str;
        this.f24143c = interfaceC25623t0;
    }
}
