package Rb;

import android.content.Context;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.ui.UtilsKt$copyLibraryFilesToZip$2", f = "Utils.kt", l = {}, m = "invokeSuspend")
public final class C extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f16967a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(Context context, Continuation<? super C> continuation) {
        super(2, continuation);
        this.f16967a = context;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C(this.f16967a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super String> continuation) {
        return ((C) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        p020ai.r.b(obj);
        return Oa.o.g(this.f16967a);
    }
}
