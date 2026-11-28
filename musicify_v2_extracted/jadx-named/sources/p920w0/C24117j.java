package p920w0;

import com.apple.android.music.playback.C13449BR;
import kotlin.Unit;
import p151H0.C1852h;
import p151H0.C1853i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: w0.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24117j implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f81068a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1852h f81069b;

    public C24117j(InterfaceC21237p interfaceC21237p, C1852h c1852h) {
        this.f81068a = interfaceC21237p;
        this.f81069b = c1852h;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        int iIntValue = num.intValue();
        if (interfaceC25604n2.mo31829s(iIntValue & 1, (iIntValue & 3) != 2)) {
            float f10 = C24133l.f81137a;
            C24133l.m30390b(C1853i.m3073c(-459506658, true, new C24109i(this.f81068a, this.f81069b), interfaceC25604n2), interfaceC25604n2, C13449BR.tileUrl);
        } else {
            interfaceC25604n2.mo31803I();
        }
        return Unit.f64582a;
    }
}
