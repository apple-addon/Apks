package p402T4;

import ai.InterfaceC8527d;
import androidx.paging.AbstractC9299T;
import androidx.paging.C9306a;
import androidx.recyclerview.widget.C9444m;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC9399D;
import kotlin.Unit;
import kotlin.jvm.internal.AbstractC19983n;
import kotlin.jvm.internal.C19981l;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: T4.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC8527d
public abstract class AbstractC6305Y<T, VH extends RecyclerView.AbstractC9399D> extends RecyclerView.AbstractC9405f<VH> {

    /* JADX INFO: renamed from: d */
    public final C9306a<T> f21180d;

    /* JADX INFO: renamed from: T4.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC19983n implements InterfaceC21237p<AbstractC9299T<T>, AbstractC9299T<T>, Unit> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ AbstractC6305Y<T, VH> f21181a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC6305Y<T, VH> abstractC6305Y) {
            super(2);
            this.f21181a = abstractC6305Y;
        }

        @Override // p803oi.InterfaceC21237p
        public final Unit invoke(Object obj, Object obj2) {
            this.f21181a.getClass();
            return Unit.f64582a;
        }
    }

    public AbstractC6305Y(C9444m.e<T> diffCallback) {
        C19981l.m26525g(diffCallback, "diffCallback");
        a aVar = new a(this);
        C9306a<T> c9306a = new C9306a<>(this, diffCallback);
        this.f21180d = c9306a;
        c9306a.f33173c.add(new C9306a.a(aVar));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC9405f
    /* JADX INFO: renamed from: d */
    public final int mo8627d() {
        AbstractC9299T<T> abstractC9299TM13188a = this.f21180d.m13188a();
        if (abstractC9299TM13188a != null) {
            return abstractC9299TM13188a.f33104d.getSize();
        }
        return 0;
    }

    /* JADX INFO: renamed from: w */
    public final T m8628w(int i10) {
        C9306a<T> c9306a = this.f21180d;
        AbstractC9299T<T> abstractC9299T = c9306a.f33175e;
        AbstractC9299T<T> abstractC9299T2 = c9306a.f33174d;
        if (abstractC9299T != null) {
            return abstractC9299T.f33104d.get(i10);
        }
        if (abstractC9299T2 == null) {
            throw new IndexOutOfBoundsException("Item count is zero, getItem() call is invalid");
        }
        abstractC9299T2.m13168s(i10);
        return abstractC9299T2.f33104d.get(i10);
    }
}
