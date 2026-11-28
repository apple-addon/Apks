package p516zb;

import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p242la.C5335f0;
import p308oi.l;
import p400tb.b;
import p400tb.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.requests.SubscriptionStatusRequestKt$getSubscriptionStatusWithServerRefresh$2", f = "SubscriptionStatusRequest.kt", l = {48}, m = "invokeSuspend")
public final class n extends i implements l<Continuation<? super SubscriptionStatus>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SubscriptionStatus.Companion f87334a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87335b;

    public n() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new n(1, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super SubscriptionStatus> continuation) {
        return ((n) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        SubscriptionStatus.Companion companion;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87335b;
        if (i10 == 0) {
            r.b(obj);
            SubscriptionStatus.Companion companion2 = SubscriptionStatus.INSTANCE;
            c.a aVar2 = new c.a();
            aVar2.f76189a = "getSubscriptionStatusSrv";
            aVar2.g("guid", C5335f0.z().a().a());
            aVar2.g("refresh", "true");
            b bVarA = aVar2.a();
            this.f87334a = companion2;
            this.f87335b = 1;
            Object objA = c.a(bVarA, this);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f87334a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        H1.n.i(fVar);
        return companion.toSubscriptionStatus(fVar);
    }
}
