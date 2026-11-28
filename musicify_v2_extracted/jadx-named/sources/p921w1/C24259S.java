package p921w1;

import java.util.Comparator;
import java.util.List;
import kotlin.Pair;
import p419U0.C6544d;

/* JADX INFO: renamed from: w1.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24259S implements Comparator<Pair<? extends C6544d, ? extends List<C24284y>>> {

    /* JADX INFO: renamed from: a */
    public static final C24259S f81951a = new C24259S();

    @Override // java.util.Comparator
    public final int compare(Pair<? extends C6544d, ? extends List<C24284y>> pair, Pair<? extends C6544d, ? extends List<C24284y>> pair2) {
        Pair<? extends C6544d, ? extends List<C24284y>> pair3 = pair;
        Pair<? extends C6544d, ? extends List<C24284y>> pair4 = pair2;
        int iCompare = Float.compare(pair3.getFirst().f22022b, pair4.getFirst().f22022b);
        return iCompare != 0 ? iCompare : Float.compare(pair3.getFirst().f22024d, pair4.getFirst().f22024d);
    }
}
