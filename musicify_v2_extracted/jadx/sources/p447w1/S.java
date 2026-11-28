package p447w1;

import U0.d;
import java.util.Comparator;
import java.util.List;
import kotlin.Pair;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class S implements Comparator<Pair<? extends d, ? extends List<y>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final S f80126a = new S();

    @Override // java.util.Comparator
    public final int compare(Pair<? extends d, ? extends List<y>> pair, Pair<? extends d, ? extends List<y>> pair2) {
        Pair<? extends d, ? extends List<y>> pair3 = pair;
        Pair<? extends d, ? extends List<y>> pair4 = pair2;
        int iCompare = Float.compare(pair3.getFirst().f21746b, pair4.getFirst().f21746b);
        return iCompare != 0 ? iCompare : Float.compare(pair3.getFirst().f21748d, pair4.getFirst().f21748d);
    }
}
