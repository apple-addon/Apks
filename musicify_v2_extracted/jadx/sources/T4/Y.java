package T4;

import androidx.paging.C2928a;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.D;
import kotlin.Unit;
import p020ai.InterfaceC2824d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC2824d
public abstract class Y<T, VH extends RecyclerView.D> extends RecyclerView.f<VH> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2928a<T> f20916d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.p<androidx.paging.T<T>, androidx.paging.T<T>, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Y<T, VH> f20917a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Y<T, VH> y10) {
            super(2);
            this.f20917a = y10;
        }

        @Override // p308oi.p
        public final Unit invoke(Object obj, Object obj2) {
            this.f20917a.getClass();
            return Unit.f62964a;
        }
    }

    public Y(androidx.recyclerview.widget.m.e<T> diffCallback) {
        kotlin.jvm.internal.l.g(diffCallback, "diffCallback");
        a aVar = new a(this);
        C2928a<T> c2928a = new C2928a<>(this, diffCallback);
        this.f20916d = c2928a;
        c2928a.f32676c.add(new C2928a.C0386a(aVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.f
    public final int d() {
        androidx.paging.T<T> tA = this.f20916d.a();
        if (tA != null) {
            return tA.f32608d.getSize();
        }
        return 0;
    }

    public final T w(int i10) {
        C2928a<T> c2928a = this.f20916d;
        androidx.paging.T<T> t9 = c2928a.f32678e;
        androidx.paging.T<T> t10 = c2928a.f32677d;
        if (t9 != null) {
            return t9.f32608d.get(i10);
        }
        if (t10 == null) {
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        t10.s(i10);
        return t10.f32608d.get(i10);
    }
}
