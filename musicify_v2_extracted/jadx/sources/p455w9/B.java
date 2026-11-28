package p455w9;

import I.k1;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p222k9.a;
import p308oi.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getAccessToken$2", f = "MediaApiImpl.kt", l = {1523}, m = "invokeSuspend")
public final class B extends i implements l<Continuation<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f80598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f80599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Map<String, String> f80600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f80601d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(String str, Map map, Continuation continuation, Q q2) {
        super(1, continuation);
        this.f80599b = q2;
        this.f80600c = map;
        this.f80601d = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new B(this.f80601d, this.f80600c, continuation, this.f80599b);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super a> continuation) {
        return ((B) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f80598a;
        if (i10 == 0) {
            r.b(obj);
            k1 k1Var = this.f80599b.f80951o;
            if (k1Var == null) {
                return null;
            }
            this.f80598a = 1;
            obj = k1Var.a(this, this.f80601d, this.f80600c);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return (a) obj;
    }
}
