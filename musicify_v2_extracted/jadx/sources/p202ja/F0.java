package p202ja;

import com.apple.android.music.AppleMusicApplication;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.PreferencesManagerBridge$getBoolean$1", f = "PreferencesManagerBridge.kt", l = {112}, m = "invokeSuspend")
public final class F0 extends i implements l<Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f60465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O2.e.a<Boolean> f60466b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public F0(O2.e.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f60466b = aVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new F0(this.f60466b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Boolean> continuation) {
        return ((F0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f60465a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
            return obj;
        }
        r.b(obj);
        I0.f60480a.getClass();
        AppleMusicApplication appleMusicApplication = AppleMusicApplication.f37873Q;
        E0 e0E = AppleMusicApplication.a.c().e();
        Boolean bool = Boolean.FALSE;
        this.f60465a = 1;
        Object objE = e0E.e(this.f60466b, bool, this);
        return objE == aVar ? aVar : objE;
    }
}
