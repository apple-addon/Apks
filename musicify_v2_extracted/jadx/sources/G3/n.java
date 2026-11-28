package G3;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        h hVar = (h) obj;
        h hVar2 = (h) obj2;
        long j10 = hVar.f4586f;
        long j11 = hVar2.f4586f;
        if (j10 - j11 == 0) {
            return hVar.compareTo(hVar2);
        }
        return j10 < j11 ? -1 : 1;
    }
}
