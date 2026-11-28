package D7;

import androidx.paging.b0;
import androidx.paging.d0;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c extends b0<Integer, h> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<h> f2680b;

    public c(List<h> items) {
        kotlin.jvm.internal.l.g(items, "items");
        this.f2680b = items;
    }

    @Override // androidx.paging.b0
    public final Integer b(d0<Integer, h> d0Var) {
        return null;
    }

    @Override // androidx.paging.b0
    public final Object d(b0.a aVar, p150gi.c cVar) {
        List<h> data = this.f2680b;
        kotlin.jvm.internal.l.g(data, "data");
        return new b0.b.C0388b(data, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE);
    }
}
