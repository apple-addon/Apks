package p474x9;

import Nj.G;
import jk.D;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: renamed from: x9.e1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$3", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class C6793e1 extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f83413a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6793e1(D d10, Continuation<? super C6793e1> continuation) {
        super(2, continuation);
        this.f83413a = d10;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6793e1(this.f83413a, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C6793e1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        D d10 = this.f83413a;
        if (d10 == null) {
            return null;
        }
        d10.close();
        return Unit.f62964a;
    }
}
