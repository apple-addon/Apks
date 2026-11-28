package p395Si;

import p106Ei.InterfaceC1143g0;
import p106Ei.InterfaceC1144h;
import p435Ui.InterfaceC6849j;
import p803oi.InterfaceC21222a;
import p903uj.C23570c0;
import p903uj.InterfaceC23563Y;

/* JADX INFO: renamed from: Si.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6210c implements InterfaceC21222a {

    /* JADX INFO: renamed from: a */
    public final C6211d f20923a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1143g0 f20924b;

    /* JADX INFO: renamed from: c */
    public final C6208a f20925c;

    /* JADX INFO: renamed from: d */
    public final InterfaceC23563Y f20926d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC6849j f20927e;

    public C6210c(C6211d c6211d, InterfaceC1143g0 interfaceC1143g0, C6208a c6208a, InterfaceC23563Y interfaceC23563Y, InterfaceC6849j interfaceC6849j) {
        this.f20923a = c6211d;
        this.f20924b = interfaceC1143g0;
        this.f20925c = c6208a;
        this.f20926d = interfaceC23563Y;
        this.f20927e = interfaceC6849j;
    }

    @Override // p803oi.InterfaceC21222a
    public final Object invoke() {
        C23570c0 c23570c0 = this.f20923a.f20931d;
        InterfaceC1144h interfaceC1144hMo1235d = this.f20926d.mo1235d();
        return c23570c0.m29911b(this.f20924b, C6208a.m8480a(C6208a.m8480a(this.f20925c, null, false, null, interfaceC1144hMo1235d != null ? interfaceC1144hMo1235d.mo1865m() : null, 31), null, this.f20927e.mo5260n(), null, null, 59));
    }
}
