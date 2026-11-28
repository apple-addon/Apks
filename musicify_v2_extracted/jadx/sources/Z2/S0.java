package Z2;

import X2.InterfaceC2702d;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S0 implements p308oi.p<Pair<? extends InterfaceC2702d, ? extends X2.s>, X2.s.b, Pair<? extends InterfaceC2702d, ? extends X2.s>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S0 f27682a = new S0();

    @Override // p308oi.p
    public final Pair<? extends InterfaceC2702d, ? extends X2.s> invoke(Pair<? extends InterfaceC2702d, ? extends X2.s> pair, X2.s.b bVar) {
        Pair<? extends InterfaceC2702d, ? extends X2.s> pair2 = pair;
        X2.s.b bVar2 = bVar;
        return bVar2 instanceof InterfaceC2702d ? new Pair<>(bVar2, pair2.getSecond()) : new Pair<>(pair2.getFirst(), pair2.getSecond().d(bVar2));
    }
}
