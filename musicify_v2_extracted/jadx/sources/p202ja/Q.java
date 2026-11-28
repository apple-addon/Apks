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
@e(c = "com.apple.android.music.preferences.EncryptedTokenStore$writeSuspending$2", f = "EncryptedTokenStore.kt", l = {}, m = "invokeSuspend")
public final class Q extends i implements p<a, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f60547a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f60548b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Q(String str, Continuation<? super Q> continuation) {
        super(2, continuation);
        this.f60548b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Q q2 = new Q(this.f60548b, continuation);
        q2.f60547a = obj;
        return q2;
    }

    @Override // p308oi.p
    public final Object invoke(a aVar, Continuation<? super Unit> continuation) {
        return ((Q) create(aVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        a aVar2 = (a) this.f60547a;
        T.f60556a.getClass();
        String str = this.f60548b;
        aVar2.g(T.a(str));
        aVar2.g(T.d(str));
        return Unit.f62964a;
    }
}
