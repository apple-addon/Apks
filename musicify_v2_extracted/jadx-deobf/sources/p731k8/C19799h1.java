package p731k8;

import com.apple.android.music.concerts.ConcertHubLocationPickerFragment;
import kotlin.Unit;
import p710j8.C19329C;
import p803oi.InterfaceC21233l;
import p803oi.InterfaceC21237p;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: k8.h1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C19799h1 implements InterfaceC21237p<InterfaceC25604n, Integer, Unit> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C19329C f63982a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC21233l<C19329C, Unit> f63983b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ConcertHubLocationPickerFragment.C12211c f63984c;

    public C19799h1(ConcertHubLocationPickerFragment.C12211c c12211c, C19329C c19329c, InterfaceC21233l interfaceC21233l) {
        this.f63982a = c19329c;
        this.f63983b = interfaceC21233l;
        this.f63984c = c12211c;
    }

    @Override // p803oi.InterfaceC21237p
    public final Unit invoke(InterfaceC25604n interfaceC25604n, Integer num) {
        InterfaceC25604n interfaceC25604n2 = interfaceC25604n;
        if ((num.intValue() & 3) == 2 && interfaceC25604n2.mo31820j()) {
            interfaceC25604n2.mo31803I();
        } else {
            C19329C c19329c = this.f63982a;
            if (c19329c != null) {
                interfaceC25604n2.mo31810P(-1134425254);
                C19803i1.m26310b(c19329c, this.f63983b, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            } else {
                interfaceC25604n2.mo31810P(-1134317684);
                C19803i1.m26309a(this.f63984c, interfaceC25604n2, 0);
                interfaceC25604n2.mo31804J();
            }
        }
        return Unit.f64582a;
    }
}
