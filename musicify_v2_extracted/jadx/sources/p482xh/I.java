package p482xh;

import Nj.G;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
@e(c = "io.morfly.compose.bottomsheet.material3.BottomSheetScaffoldKt$StandardBottomSheet$2$1$1", f = "BottomSheetScaffold.kt", l = {BR.outOfSync}, m = "invokeSuspend")
public final class I extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f83946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q<Object> f83947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f83948c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(Q<Object> q2, float f10, Continuation<? super I> continuation) {
        super(2, continuation);
        this.f83947b = q2;
        this.f83948c = f10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new I(this.f83947b, this.f83948c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((I) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f83946a;
        if (i10 == 0) {
            r.b(obj);
            C6870o<Object> c6870o = this.f83947b.f83967a;
            this.f83946a = 1;
            if (c6870o.i(this.f83948c, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
