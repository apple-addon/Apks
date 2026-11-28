package Qb;

import D1.v;
import Nj.G;
import android.util.Log;
import com.apple.android.music.playback.BR;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.subscription.SubscriptionCoordinator$cancelSubscription$2", f = "SubscriptionCoordinator.kt", l = {BR.nrPlayShareParticipants}, m = "invokeSuspend")
public final class b extends i implements p<G, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15802a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f15803b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f15803b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f15803b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Object> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f15802a;
        String str = this.f15803b;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            v.e();
            long j10 = Long.parseLong(str);
            this.f15802a = 1;
            Object objB = Hb.v.b(j10, this);
            return objB == aVar ? aVar : objB;
        } catch (NumberFormatException e10) {
            return new Integer(Log.w(a.f15782b, "Cancel subscription - string " + str + " cannot be converted to long", e10));
        }
    }
}
