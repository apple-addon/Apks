package p274N0;

import java.util.Collection;
import java.util.List;

/* JADX INFO: renamed from: N0.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3785a {

    /* JADX INFO: renamed from: a */
    public final Object f12797a;

    public C3785a(List<C3788d> list) {
        this.f12797a = list;
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, java.util.List] */
    /* JADX INFO: renamed from: a */
    public final boolean m5769a() {
        ?? r10 = this.f12797a;
        int size = ((Collection) r10).size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C3788d) r10.get(i10)).getClass();
        }
        return false;
    }
}
