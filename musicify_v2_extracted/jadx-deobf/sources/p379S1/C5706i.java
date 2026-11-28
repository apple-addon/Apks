package p379S1;

import com.apple.android.music.library3.librarypin.C13017o;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import p294O0.InterfaceC4280i;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: S1.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5706i extends AbstractC19983n implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC4280i f19296a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21237p<InterfaceC25604n, Integer, Unit> f19297b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19298c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5706i(InterfaceC4280i interfaceC4280i, InterfaceC21237p interfaceC21237p, int i10) {
        super(2);
        this.f19296a = interfaceC4280i;
        this.f19297b = interfaceC21237p;
        this.f19298c = i10;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        num.intValue();
        int iM16738m = C13017o.m16738m(this.f19298c | 1);
        C5707j.m8287b(this.f19296a, this.f19297b, interfaceC25604n, iM16738m);
        return Unit.f64582a;
    }
}
