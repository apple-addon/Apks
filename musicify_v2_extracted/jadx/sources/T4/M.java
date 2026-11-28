package T4;

import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.paging.PageFetcherSnapshot$collectAsGenerationalViewportHints$3", f = "PageFetcherSnapshot.kt", l = {}, m = "invokeSuspend")
public final class M extends p150gi.i implements p308oi.q<C2374y, C2374y, Continuation<? super C2374y>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ C2374y f20870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ C2374y f20871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ D f20872c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(D d10, Continuation<? super M> continuation) {
        super(3, continuation);
        this.f20872c = d10;
    }

    @Override // p308oi.q
    public final Object invoke(C2374y c2374y, C2374y c2374y2, Continuation<? super C2374y> continuation) {
        M m10 = new M(this.f20872c, continuation);
        m10.f20870a = c2374y;
        m10.f20871b = c2374y2;
        return m10.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        boolean zO;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        C2374y previous = this.f20870a;
        C2374y c2374y = this.f20871b;
        kotlin.jvm.internal.l.g(c2374y, "<this>");
        kotlin.jvm.internal.l.g(previous, "previous");
        D loadType = this.f20872c;
        kotlin.jvm.internal.l.g(loadType, "loadType");
        int i10 = c2374y.f21137a;
        int i11 = previous.f21137a;
        if (i10 > i11) {
            zO = true;
        } else {
            zO = i10 < i11 ? false : com.apple.android.music.library3.librarypin.p.o(c2374y.f21138b, previous.f21138b, loadType);
        }
        return zO ? c2374y : previous;
    }
}
