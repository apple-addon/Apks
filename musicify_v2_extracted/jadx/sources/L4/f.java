package L4;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return Float.compare(Math.abs(((B3.a) obj).f838e), Math.abs(((B3.a) obj2).f838e)) * (-1);
    }
}
