package androidx.paging;

import Nj.C1709l;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g0 extends e0.c<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0.d f32743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0<Object> f32744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1709l f32745c;

    public g0(e0.d dVar, e0 e0Var, C1709l c1709l) {
        this.f32743a = dVar;
        this.f32744b = e0Var;
        this.f32745c = c1709l;
    }

    @Override // androidx.paging.e0.c
    public final void a(List<? extends Object> data) {
        kotlin.jvm.internal.l.g(data, "data");
        int i10 = this.f32743a.f32719a;
        Integer numValueOf = i10 == 0 ? null : Integer.valueOf(i10);
        boolean zD = this.f32744b.d();
        C1709l c1709l = this.f32745c;
        if (zD) {
            c1709l.resumeWith(new AbstractC2935h.a(p042bi.x.f36258a, null, null, 0, 0));
        } else {
            c1709l.resumeWith(new AbstractC2935h.a(data, numValueOf, Integer.valueOf(data.size() + i10), Integer.MIN_VALUE, Integer.MIN_VALUE));
        }
    }
}
