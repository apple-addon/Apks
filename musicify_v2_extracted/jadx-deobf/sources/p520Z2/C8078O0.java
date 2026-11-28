package p520Z2;

import kotlin.Pair;
import p480X2.InterfaceC7601d;
import p480X2.InterfaceC7616s;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Z2.O0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8078O0 implements InterfaceC21237p<Pair<? extends InterfaceC7601d.b, ? extends InterfaceC7616s>, InterfaceC7616s.b, Pair<? extends InterfaceC7601d.b, ? extends InterfaceC7616s>> {

    /* JADX INFO: renamed from: a */
    public static final C8078O0 f28063a = new C8078O0();

    @Override // p803oi.InterfaceC21237p
    public final Pair<? extends InterfaceC7601d.b, ? extends InterfaceC7616s> invoke(Pair<? extends InterfaceC7601d.b, ? extends InterfaceC7616s> pair, InterfaceC7616s.b bVar) {
        Pair<? extends InterfaceC7601d.b, ? extends InterfaceC7616s> pair2 = pair;
        InterfaceC7616s.b bVar2 = bVar;
        return bVar2 instanceof InterfaceC7601d.b ? new Pair<>(bVar2, pair2.getSecond()) : new Pair<>(pair2.getFirst(), pair2.getSecond().mo10110d(bVar2));
    }
}
