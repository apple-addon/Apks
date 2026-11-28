package C9;

import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.playback.BR;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: C9.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.utils.MediaLibraryUtilsKt$createDeferredQuery$1", f = "MediaLibraryUtils.kt", l = {BR.indicatorColor}, m = "invokeSuspend")
public final class C1013f extends p150gi.i implements p308oi.p<Nj.G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<M6.d> f1995b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1013f(List<? extends M6.d> list, Continuation<? super C1013f> continuation) {
        super(2, continuation);
        this.f1995b = list;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C1013f(this.f1995b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(Nj.G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((C1013f) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f1994a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        List<M6.d> list = this.f1995b;
        list.size();
        this.f1994a = 1;
        Object objH = C1012e.h(list, this);
        return objH == aVar ? aVar : objH;
    }
}
