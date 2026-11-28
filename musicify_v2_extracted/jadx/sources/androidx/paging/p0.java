package androidx.paging;

import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class p0<A, B> extends e0<B> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0<A> f32838c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final J4.Y f32839d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends e0.a<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e0.a<B> f32840a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p0<A, B> f32841b;

        public a(e0.a<B> aVar, p0<A, B> p0Var) {
            this.f32840a = aVar;
            this.f32841b = p0Var;
        }

        @Override // androidx.paging.e0.a
        public final void a(int i10, List list) {
            J4.Y function = this.f32841b.f32839d;
            kotlin.jvm.internal.l.g(function, "function");
            List list2 = (List) function.apply(list);
            if (list2.size() == list.size()) {
                this.f32840a.a(i10, list2);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }

        @Override // androidx.paging.e0.a
        public final void b(int i10, List data) {
            kotlin.jvm.internal.l.g(data, "data");
            J4.Y function = this.f32841b.f32839d;
            kotlin.jvm.internal.l.g(function, "function");
            List list = (List) function.apply(data);
            if (list.size() == data.size()) {
                this.f32840a.b(i10, list);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends e0.c<A> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ e0.c<B> f32842a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p0<A, B> f32843b;

        public b(e0.c<B> cVar, p0<A, B> p0Var) {
            this.f32842a = cVar;
            this.f32843b = p0Var;
        }

        @Override // androidx.paging.e0.c
        public final void a(List<? extends A> data) {
            kotlin.jvm.internal.l.g(data, "data");
            J4.Y function = this.f32843b.f32839d;
            kotlin.jvm.internal.l.g(function, "function");
            List<? extends B> list = (List) function.apply(data);
            if (list.size() == data.size()) {
                this.f32842a.a(list);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }
    }

    public p0(e0 source, J4.Y y10) {
        kotlin.jvm.internal.l.g(source, "source");
        this.f32838c = source;
        this.f32839d = y10;
    }

    @Override // androidx.paging.AbstractC2935h
    public final void a(C2947u.a aVar) {
        this.f32838c.a(aVar);
    }

    @Override // androidx.paging.AbstractC2935h
    public final void c() {
        this.f32838c.c();
    }

    @Override // androidx.paging.AbstractC2935h
    public final boolean d() {
        return this.f32838c.d();
    }

    @Override // androidx.paging.AbstractC2935h
    public final void f(C2948v c2948v) {
        this.f32838c.f(c2948v);
    }

    @Override // androidx.paging.e0
    public final void g(e0.b bVar, e0.a<B> aVar) {
        this.f32838c.g(bVar, new a(aVar, this));
    }

    @Override // androidx.paging.e0
    public final void h(e0.d dVar, e0.c<B> cVar) {
        this.f32838c.h(dVar, new b(cVar, this));
    }
}
