package p202ja;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.preferences.SocialPreferencesManager$isAllowExplicitProfilesConnectFlow$1", f = "SocialPreferencesManager.kt", l = {}, m = "invokeSuspend")
public final class U0 extends i implements p<Boolean, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ boolean f60580a;

    public U0() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        U0 u9 = new U0(2, continuation);
        u9.f60580a = ((Boolean) obj).booleanValue();
        return u9;
    }

    @Override // p308oi.p
    public final Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        Boolean bool2 = bool;
        bool2.booleanValue();
        return ((U0) create(bool2, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        boolean z10 = this.f60580a;
        T0 t9 = T0.f60558a;
        T0.f60571o = Boolean.valueOf(z10);
        return Unit.f62964a;
    }
}
