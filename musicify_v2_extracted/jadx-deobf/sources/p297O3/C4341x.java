package p297O3;

import java.util.Comparator;

/* JADX INFO: renamed from: O3.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4341x implements Comparator {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C4342y.d f14770a;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        C4342y.d dVar = this.f14770a;
        return dVar.getScore(obj2) - dVar.getScore(obj);
    }
}
