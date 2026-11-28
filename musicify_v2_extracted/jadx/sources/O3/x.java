package O3;

import java.util.Comparator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ y.d f14584a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        y.d dVar = this.f14584a;
        return dVar.getScore(obj2) - dVar.getScore(obj);
    }
}
