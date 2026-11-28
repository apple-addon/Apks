package N0;

import java.util.Collection;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f12643a;

    public a(List<d> list) {
        this.f12643a = list;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    public final boolean a() {
        ?? r10 = this.f12643a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            ((d) r10.get(i10)).getClass();
        }
        return false;
    }
}
