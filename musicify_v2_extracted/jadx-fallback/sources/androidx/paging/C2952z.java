package androidx.paging;

/* JADX INFO: renamed from: androidx.paging.z, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2952z extends kotlin.jvm.internal.n implements p308oi.a<androidx.paging.C.b<java.lang.Object>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ T4.G<java.lang.Object> f32883a;

    public C2952z(T4.G<java.lang.Object> r1) {
            r0 = this;
            r0.f32883a = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // p308oi.a
    public final androidx.paging.C.b<java.lang.Object> invoke() {
            r2 = this;
            T4.G<java.lang.Object> r2 = r2.f32883a
            androidx.paging.e<T> r2 = r2.f20850b
            androidx.paging.k<T> r2 = r2.f32710a
            androidx.paging.l<T> r2 = r2.f32778a
            java.util.List r2 = r2.b()
            java.lang.Object r2 = p042bi.v.d0(r2)
            androidx.paging.C r2 = (androidx.paging.C) r2
            if (r2 == 0) goto L21
            boolean r0 = r2 instanceof androidx.paging.C.b
            if (r0 == 0) goto L21
            androidx.paging.C$b r2 = (androidx.paging.C.b) r2
            T4.D r0 = T4.D.REFRESH
            T4.D r1 = r2.f32459a
            if (r1 != r0) goto L21
            return r2
        L21:
            r2 = 0
            return r2
    }
}
