package p520Z2;

import kotlin.Pair;
import p480X2.InterfaceC7616s;
import p500Y2.C7897b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.L0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8072L0 implements InterfaceC21237p<Pair<? extends C7897b, ? extends InterfaceC7616s>, InterfaceC7616s.b, Pair<? extends C7897b, ? extends InterfaceC7616s>> {

    /* JADX INFO: renamed from: a */
    public static final C8072L0 f28053a = new C8072L0();

    @Override // p803oi.InterfaceC21237p
    public final Pair<? extends C7897b, ? extends InterfaceC7616s> invoke(Pair<? extends C7897b, ? extends InterfaceC7616s> pair, InterfaceC7616s.b bVar) {
        Pair<? extends C7897b, ? extends InterfaceC7616s> pair2 = pair;
        InterfaceC7616s.b bVar2 = bVar;
        return bVar2 instanceof C7897b ? new Pair<>(bVar2, pair2.getSecond()) : new Pair<>(pair2.getFirst(), pair2.getSecond().mo10110d(bVar2));
    }
}
