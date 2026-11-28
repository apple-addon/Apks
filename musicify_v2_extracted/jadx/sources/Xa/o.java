package Xa;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileActions$unfollowProfile$1", f = "SocialProfileActions.kt", l = {41}, m = "invokeSuspend")
public final class o extends p150gi.i implements p308oi.p<InterfaceC6589a, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26158b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26159c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(String str, Continuation<? super o> continuation) {
        super(2, continuation);
        this.f26159c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        o oVar = new o(this.f26159c, continuation);
        oVar.f26158b = obj;
        return oVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC6589a interfaceC6589a, Continuation<? super Object> continuation) {
        return ((o) create(interfaceC6589a, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26157a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        InterfaceC6589a interfaceC6589a = (InterfaceC6589a) this.f26158b;
        this.f26157a = 1;
        Object objP0 = interfaceC6589a.p0(this.f26159c, this);
        return objP0 == aVar ? aVar : objP0;
    }
}
