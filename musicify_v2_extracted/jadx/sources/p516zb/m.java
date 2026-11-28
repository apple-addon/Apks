package p516zb;

import H1.n;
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
@e(c = "com.apple.android.music.storeapi.requests.SubscriptionStatusRequestKt$getSubscriptionStatus$2", f = "SubscriptionStatusRequest.kt", l = {24}, m = "invokeSuspend")
public final class m extends i implements l<Continuation<? super SubscriptionStatus>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SubscriptionStatus.Companion f87332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87333b;

    public m() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new m(1, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super SubscriptionStatus> continuation) {
        return ((m) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        SubscriptionStatus.Companion companion;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87333b;
        if (i10 == 0) {
            r.b(obj);
            SubscriptionStatus.Companion companion2 = SubscriptionStatus.INSTANCE;
            c.a aVar2 = new c.a();
            aVar2.f76189a = "getSubscriptionStatusSrv";
            aVar2.g("guid", C5335f0.z().a().a());
            b bVarA = aVar2.a();
            this.f87332a = companion2;
            this.f87333b = 1;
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
            companion = this.f87332a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toSubscriptionStatus(fVar);
    }
}
