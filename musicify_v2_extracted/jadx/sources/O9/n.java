package O9;

import Nj.G;
import Rb.I;
import com.apple.android.music.mediaapi.models.EditorialElement;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.newtab.NewTabScreenKt$shelves$1$3", f = "NewTabScreen.kt", l = {}, m = "invokeSuspend")
public final class n extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ EditorialElement f14870a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ F<String> f14871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f14872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14873d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ N8.d f14874e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(EditorialElement editorialElement, F<String> f10, String str, int i10, N8.d dVar, Continuation<? super n> continuation) {
        super(2, continuation);
        this.f14870a = editorialElement;
        this.f14871b = f10;
        this.f14872c = str;
        this.f14873d = i10;
        this.f14874e = dVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new n(this.f14870a, this.f14871b, this.f14872c, this.f14873d, this.f14874e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((n) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        I.c(this.f14872c, this.f14873d, "shelf", 0, null, this.f14870a.getTitle(), null, this.f14871b.f62969a, false, null, this.f14874e, null, null, 7000);
        return Unit.f62964a;
    }
}
