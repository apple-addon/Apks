package p133G3;

import java.util.Comparator;

/* JADX INFO: renamed from: G3.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1499n implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C1493h c1493h = (C1493h) obj;
        C1493h c1493h2 = (C1493h) obj2;
        long j10 = c1493h.f4607f;
        long j11 = c1493h2.f4607f;
        if (j10 - j11 == 0) {
            return c1493h.compareTo(c1493h2);
        }
        return j10 < j11 ? -1 : 1;
    }
}
