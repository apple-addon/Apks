package la;

import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p282N8.C3932d;
import p418U.InterfaceC6518d;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: la.U */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C20197U implements InterfaceC21238q<InterfaceC6518d, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C3932d f65380a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f65381b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f65382c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f65383d;

    public C20197U(int i10, C3932d c3932d, String str, String str2) {
        this.f65380a = c3932d;
        this.f65381b = str;
        this.f65382c = i10;
        this.f65383d = str2;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(InterfaceC6518d interfaceC6518d, InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC6518d item = interfaceC6518d;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        C19981l.m26525g(item, "$this$item");
        if ((iIntValue & 17) == 16 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            String str = this.f65381b;
            if (str == null) {
                str = "";
            }
            String str2 = this.f65383d;
            C20162I.m26687f(this.f65380a, str, this.f65382c, str2, interfaceC25604n2, 0);
        }
        return Unit.f64582a;
    }
}
