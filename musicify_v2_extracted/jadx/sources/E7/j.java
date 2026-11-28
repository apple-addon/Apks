package E7;

import Qj.InterfaceC1833h;
import T4.a0;
import T4.b0;
import androidx.paging.F;
import androidx.paging.W;
import com.apple.android.music.library3.Q0;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.collection2.helper.CollectionTrackListHelper$buildTrackListFlow$$inlined$flatMapLatest$1", f = "CollectionTrackListHelper.kt", l = {189}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.q<InterfaceC1833h<? super W<D7.h>>, List<? extends D7.h>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3225a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ InterfaceC1833h f3226b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3227c;

    @Override // p308oi.q
    public final Object invoke(InterfaceC1833h<? super W<D7.h>> interfaceC1833h, List<? extends D7.h> list, Continuation<? super Unit> continuation) {
        j jVar = new j(3, continuation);
        jVar.f3226b = interfaceC1833h;
        jVar.f3227c = list;
        return jVar.invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f3225a;
        if (i10 == 0) {
            p020ai.r.b(obj);
            InterfaceC1833h interfaceC1833h = this.f3226b;
            List list = (List) this.f3227c;
            F f10 = new F(new a0(new m(list, 0), null), new b0(false, p425ui.j.h(list.size(), 1, 100), 0, 0, 58));
            this.f3225a = 1;
            if (Q0.q(interfaceC1833h, f10.f32493e, this) == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
        }
        return Unit.f62964a;
    }
}
