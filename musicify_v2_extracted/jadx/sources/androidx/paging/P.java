package androidx.paging;

import Nj.C1709l;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class P extends O.a<Object, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C1709l f32596a;

    public P(C1709l c1709l, boolean z10) {
        this.f32596a = c1709l;
    }

    @Override // androidx.paging.O.a
    public final void a(List data) {
        kotlin.jvm.internal.l.g(data, "data");
        this.f32596a.resumeWith(new AbstractC2935h.a(data, null, null, Integer.MIN_VALUE, Integer.MIN_VALUE));
    }
}
