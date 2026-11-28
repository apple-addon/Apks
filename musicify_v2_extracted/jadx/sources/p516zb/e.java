package p516zb;

import G.b;
import H1.n;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.i;
import p308oi.l;
import p400tb.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@p150gi.e(c = "com.apple.android.music.storeapi.requests.DeveloperTokenRequestKt$getDeveloperToken$2", f = "DeveloperTokenRequest.kt", l = {24}, m = "invokeSuspend")
public final class e extends i implements l<Continuation<? super DeveloperToken>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public DeveloperToken.Companion f87320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87321b;

    public e() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new e(1, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super DeveloperToken> continuation) {
        return ((e) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        DeveloperToken.Companion companion;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87321b;
        if (i10 == 0) {
            r.b(obj);
            DeveloperToken.Companion companion2 = DeveloperToken.INSTANCE;
            c.a aVar2 = new c.a();
            aVar2.f76189a = "sf-api-token-service-url";
            if (Oc.c.h().f64289a == null) {
                kotlin.jvm.internal.l.m("applicationConnector");
                throw null;
            }
            aVar2.g(CarPlaybackEvent.CLIENT_ID, "musicAndroid");
            aVar2.g("version", "1");
            aVar2.f76197i = b.m("x-dsid");
            p400tb.b bVarA = aVar2.a();
            this.f87320a = companion2;
            this.f87321b = 1;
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
            companion = this.f87320a;
            r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toDeveloperToken(fVar);
    }
}
