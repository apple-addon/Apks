package p648g0;

import android.graphics.drawable.Drawable;
import kotlin.Unit;
import p438V0.C7017y;
import p803oi.InterfaceC21238q;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: g0.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18591A implements InterfaceC21238q<C7017y, InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Drawable f59936a;

    public C18591A(Drawable drawable) {
        this.f59936a = drawable;
    }

    @Override // p803oi.InterfaceC21238q
    public final Unit invoke(C7017y c7017y, InterfaceC25604n interfaceC25604n, Integer num) {
        long j10 = c7017y.f23614a;
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 17) != 16)) {
            C18592B.f59937a.m24726a(this.f59936a, interfaceC25604n2, 48);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
