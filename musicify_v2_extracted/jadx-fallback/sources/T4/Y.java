package T4;

import androidx.recyclerview.widget.RecyclerView.D;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p020ai.InterfaceC2824d
public abstract class Y<T, VH extends androidx.recyclerview.widget.RecyclerView.D> extends androidx.recyclerview.widget.RecyclerView.f<VH> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.paging.C2928a<T> f20916d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<androidx.paging.T<T>, androidx.paging.T<T>, kotlin.Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ T4.Y<T, VH> f20917a;

        public a(T4.Y<T, VH> r1) {
                r0 = this;
                r0.f20917a = r1
                r1 = 2
                r0.<init>(r1)
                return
        }

        @Override // p308oi.p
        public final kotlin.Unit invoke(java.lang.Object r1, java.lang.Object r2) {
                r0 = this;
                androidx.paging.T r1 = (androidx.paging.T) r1
                androidx.paging.T r2 = (androidx.paging.T) r2
                T4.Y<T, VH extends androidx.recyclerview.widget.RecyclerView$D> r0 = r0.f20917a
                r0.getClass()
                kotlin.Unit r0 = kotlin.Unit.f62964a
                return r0
        }
    }

    public Y(androidx.recyclerview.widget.m.e<T> r3) {
            r2 = this;
            java.lang.String r0 = "diffCallback"
            kotlin.jvm.internal.l.g(r3, r0)
            r2.<init>()
            T4.Y$a r0 = new T4.Y$a
            r0.<init>(r2)
            androidx.paging.a r1 = new androidx.paging.a
            r1.<init>(r2, r3)
            r2.f20916d = r1
            androidx.paging.a$a r2 = new androidx.paging.a$a
            r2.<init>(r0)
            java.util.concurrent.CopyOnWriteArrayList<androidx.paging.a$b<T>> r3 = r1.f32676c
            r3.add(r2)
            return
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
            r0 = this;
            androidx.paging.a<T> r0 = r0.f20916d
            androidx.paging.T r0 = r0.a()
            if (r0 == 0) goto Lf
            androidx.paging.V<T> r0 = r0.f32608d
            int r0 = r0.getSize()
            return r0
        Lf:
            r0 = 0
            return r0
    }

    public final T w(int r2) {
            r1 = this;
            androidx.paging.a<T> r1 = r1.f20916d
            androidx.paging.T<T> r0 = r1.f32678e
            androidx.paging.T<T> r1 = r1.f32677d
            if (r0 == 0) goto Lf
            androidx.paging.V<T> r1 = r0.f32608d
            java.lang.Object r1 = r1.get(r2)
            return r1
        Lf:
            if (r1 == 0) goto L1b
            r1.s(r2)
            androidx.paging.V<T> r1 = r1.f32608d
            java.lang.Object r1 = r1.get(r2)
            return r1
        L1b:
            java.lang.IndexOutOfBoundsException r1 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "Item count is zero, getItem() call is invalid"
            r1.<init>(r2)
            throw r1
    }
}
