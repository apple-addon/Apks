package U3;

import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21930a;

    public /* synthetic */ m(int i10) {
        this.f21930a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f21930a) {
            case 0:
                return ((n.f) ((List) obj).get(0)).compareTo((n.f) ((List) obj2).get(0));
            default:
                return Integer.compare(((x4.b.a) obj2).f82946b, ((x4.b.a) obj).f82946b);
        }
    }
}
