package p202ja;

import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore$write$1", f = "EncryptedTokenStore.kt", l = {200}, m = "invokeSuspend")
public final class N extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60535b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f60536c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(String str, String str2, Continuation<? super N> continuation) {
        super(2, continuation);
        this.f60535b = str;
        this.f60536c = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new N(this.f60535b, this.f60536c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((N) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60534a;
        if (i10 == 0) {
            r.b(obj);
            T t9 = T.f60556a;
            this.f60534a = 1;
            if (t9.g(this.f60535b, this.f60536c, this) == aVar) {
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
