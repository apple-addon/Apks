package androidx.paging;

import java.util.List;
import kotlin.jvm.internal.C19981l;
import p196J4.C2658Y;

/* JADX INFO: renamed from: androidx.paging.p0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9337p0<A, B> extends AbstractC9315e0<B> {

    /* JADX INFO: renamed from: c */
    public final AbstractC9315e0<A> f33338c;

    /* JADX INFO: renamed from: d */
    public final C2658Y f33339d;

    /* JADX INFO: renamed from: androidx.paging.p0$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC9315e0.a<A> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9315e0.a<B> f33340a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9337p0<A, B> f33341b;

        public a(AbstractC9315e0.a<B> aVar, C9337p0<A, B> c9337p0) {
            this.f33340a = aVar;
            this.f33341b = c9337p0;
        }

        @Override // androidx.paging.AbstractC9315e0.a
        /* JADX INFO: renamed from: a */
        public final void mo13195a(int i10, List list) {
            C2658Y function = this.f33341b.f33339d;
            C19981l.m26525g(function, "function");
            List list2 = (List) function.apply(list);
            if (list2.size() == list.size()) {
                this.f33340a.mo13195a(i10, list2);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }

        @Override // androidx.paging.AbstractC9315e0.a
        /* JADX INFO: renamed from: b */
        public final void mo13196b(int i10, List data) {
            C19981l.m26525g(data, "data");
            C2658Y function = this.f33341b.f33339d;
            C19981l.m26525g(function, "function");
            List list = (List) function.apply(data);
            if (list.size() == data.size()) {
                this.f33340a.mo13196b(i10, list);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }
    }

    /* JADX INFO: renamed from: androidx.paging.p0$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends AbstractC9315e0.c<A> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC9315e0.c<B> f33342a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C9337p0<A, B> f33343b;

        public b(AbstractC9315e0.c<B> cVar, C9337p0<A, B> c9337p0) {
            this.f33342a = cVar;
            this.f33343b = c9337p0;
        }

        @Override // androidx.paging.AbstractC9315e0.c
        /* JADX INFO: renamed from: a */
        public final void mo13197a(List<? extends A> data) {
            C19981l.m26525g(data, "data");
            C2658Y function = this.f33343b.f33339d;
            C19981l.m26525g(function, "function");
            List<? extends B> list = (List) function.apply(data);
            if (list.size() == data.size()) {
                this.f33342a.mo13197a(list);
                return;
            }
            throw new IllegalStateException("Invalid Function " + function + " changed return size. This is not supported.");
        }
    }

    public C9337p0(AbstractC9315e0 source, C2658Y c2658y) {
        C19981l.m26525g(source, "source");
        this.f33338c = source;
        this.f33339d = c2658y;
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: a */
    public final void mo13203a(C9342u.a aVar) {
        this.f33338c.mo13203a(aVar);
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: c */
    public final void mo13204c() {
        this.f33338c.mo13204c();
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: d */
    public final boolean mo13205d() {
        return this.f33338c.mo13205d();
    }

    @Override // androidx.paging.AbstractC9320h
    /* JADX INFO: renamed from: f */
    public final void mo13206f(C9343v c9343v) {
        this.f33338c.mo13206f(c9343v);
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: g */
    public final void mo10780g(AbstractC9315e0.b bVar, AbstractC9315e0.a<B> aVar) {
        this.f33338c.mo10780g(bVar, new a(aVar, this));
    }

    @Override // androidx.paging.AbstractC9315e0
    /* JADX INFO: renamed from: h */
    public final void mo10781h(AbstractC9315e0.d dVar, AbstractC9315e0.c<B> cVar) {
        this.f33338c.mo10781h(dVar, new b(cVar, this));
    }
}
