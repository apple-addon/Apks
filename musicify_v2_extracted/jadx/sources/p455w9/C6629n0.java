package p455w9;

import S9.d;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.l;
import p474x9.P0;

/* JADX INFO: renamed from: w9.n0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.MediaApiImpl$getMusicSDKAuthorizations$2", f = "MediaApiImpl.kt", l = {1431}, m = "invokeSuspend")
public final class C6629n0 extends i implements l<Continuation<? super d>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f81555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Q f81556b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6629n0(Q q2, Continuation<? super C6629n0> continuation) {
        super(1, continuation);
        this.f81556b = q2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C6629n0(this.f81556b, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super d> continuation) {
        return ((C6629n0) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f81555a;
        if (i10 == 0) {
            r.b(obj);
            Q q2 = this.f81556b;
            P0 p8 = q2.f80942e;
            if (p8 == null) {
                return null;
            }
            Long l = new Long(Q.v0());
            String strE0 = q2.E0();
            this.f81555a = 1;
            obj = p8.E(l, strE0, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return (d) obj;
    }
}
