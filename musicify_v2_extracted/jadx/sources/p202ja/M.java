package p202ja;

import O2.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore$readSuspending$2", f = "EncryptedTokenStore.kt", l = {}, m = "invokeSuspend")
public final class M extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60525b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public M(String str, Continuation<? super M> continuation) {
        super(2, continuation);
        this.f60525b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        M m10 = new M(this.f60525b, continuation);
        m10.f60524a = obj;
        return m10;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((M) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60524a;
        T.f60556a.getClass();
        String str = this.f60525b;
        aVar2.g(T.a(str));
        aVar2.g(T.d(str));
        return Unit.f62964a;
    }
}
