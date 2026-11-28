package Z2;

import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U0 implements p308oi.p<Pair<? extends Y2.b, ? extends X2.s>, X2.s.b, Pair<? extends Y2.b, ? extends X2.s>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final U0 f27686a = new U0();

    @Override // p308oi.p
    public final Pair<? extends Y2.b, ? extends X2.s> invoke(Pair<? extends Y2.b, ? extends X2.s> pair, X2.s.b bVar) {
        Pair<? extends Y2.b, ? extends X2.s> pair2 = pair;
        X2.s.b bVar2 = bVar;
        return bVar2 instanceof Y2.b ? new Pair<>(bVar2, pair2.getSecond()) : new Pair<>(pair2.getFirst(), pair2.getSecond().d(bVar2));
    }
}
