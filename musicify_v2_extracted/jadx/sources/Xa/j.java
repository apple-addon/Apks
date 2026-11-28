package Xa;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p455w9.InterfaceC6589a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.social.SocialProfileActions$followProfile$1", f = "SocialProfileActions.kt", l = {33}, m = "invokeSuspend")
public final class j extends p150gi.i implements p308oi.p<InterfaceC6589a, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f26135a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f26136b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f26137c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, Continuation<? super j> continuation) {
        super(2, continuation);
        this.f26137c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        j jVar = new j(this.f26137c, continuation);
        jVar.f26136b = obj;
        return jVar;
    }

    @Override // p308oi.p
    public final Object invoke(InterfaceC6589a interfaceC6589a, Continuation<? super Object> continuation) {
        return ((j) create(interfaceC6589a, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f26135a;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p020ai.r.b(obj);
            return obj;
        }
        p020ai.r.b(obj);
        InterfaceC6589a interfaceC6589a = (InterfaceC6589a) this.f26136b;
        List listL = Bd.c.l(this.f26137c);
        this.f26135a = 1;
        Object objC0 = interfaceC6589a.c0(listL, this);
        return objC0 == aVar ? aVar : objC0;
    }
}
