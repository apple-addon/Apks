package androidx.paging;

import Nj.C1709l;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class Q extends O.b<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1709l f32597a;

    public Q(C1709l c1709l) {
        this.f32597a = c1709l;
    }

    @Override // androidx.paging.O.b
    public final void a(List list) {
        this.f32597a.resumeWith(new AbstractC2935h.a(list, null, null, 0, 0 - list.size()));
    }
}
