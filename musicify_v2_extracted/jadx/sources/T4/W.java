package T4;

import androidx.paging.AbstractC2950x;
import androidx.paging.C2934g;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PagedList$dispatchStateChangeAsync$1", f = "PagedList.kt", l = {}, m = "invokeSuspend")
public final class W extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C2934g f20911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ D f20912b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC2950x f20913c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends kotlin.jvm.internal.n implements p308oi.l<WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>>, Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f20914a = new a(1);

        @Override // p308oi.l
        public final Boolean invoke(WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> weakReference) {
            WeakReference<p308oi.p<? super D, ? super AbstractC2950x, ? extends Unit>> it = weakReference;
            kotlin.jvm.internal.l.g(it, "it");
            return Boolean.valueOf(it.get() == null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W(C2934g c2934g, D d10, AbstractC2950x abstractC2950x, Continuation continuation) {
        super(2, continuation);
        this.f20911a = c2934g;
        this.f20912b = d10;
        this.f20913c = abstractC2950x;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new W(this.f20911a, this.f20912b, this.f20913c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super Unit> continuation) {
        return ((W) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        ArrayList arrayList = this.f20911a.f32613j;
        p042bi.s.K(arrayList, a.f20914a);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            p308oi.p pVar = (p308oi.p) ((WeakReference) it.next()).get();
            if (pVar != null) {
                pVar.invoke(this.f20912b, this.f20913c);
            }
        }
        return Unit.f62964a;
    }
}
