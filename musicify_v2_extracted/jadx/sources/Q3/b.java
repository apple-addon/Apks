package Q3;

import F3.l;
import Q3.a;
import V3.k;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import p509z3.I;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b<T extends a<T>> implements k.a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k.a<? extends T> f15656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<I> f15657b;

    public b(k.a<? extends T> aVar, List<I> list) {
        this.f15656a = aVar;
        this.f15657b = list;
    }

    @Override // V3.k.a
    public final Object a(Uri uri, l lVar) throws IOException {
        a aVar = (a) this.f15656a.a(uri, lVar);
        List<I> list = this.f15657b;
        return (list == null || list.isEmpty()) ? aVar : (a) aVar.copy(list);
    }
}
