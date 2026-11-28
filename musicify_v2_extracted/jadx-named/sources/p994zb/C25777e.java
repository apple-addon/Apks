package p994zb;

import ai.C8541r;
import com.apple.android.music.figarometrics.events.CarPlaybackEvent;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p129G.C1477b;
import p152H1.C1878n;
import p306Oc.C4446c;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.DeveloperTokenRequestKt$getDeveloperToken$2", m24904f = "DeveloperTokenRequest.kt", m24905l = {24}, m24906m = "invokeSuspend")
public final class C25777e extends AbstractC18781i implements InterfaceC21233l<Continuation<? super DeveloperToken>, Object> {

    /* JADX INFO: renamed from: a */
    public DeveloperToken.Companion f89266a;

    /* JADX INFO: renamed from: b */
    public int f89267b;

    public C25777e() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25777e(1, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super DeveloperToken> continuation) {
        return ((C25777e) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        DeveloperToken.Companion companion;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89267b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            DeveloperToken.Companion companion2 = DeveloperToken.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "sf-api-token-service-url";
            if (C4446c.m6770h().f65930a == null) {
                C19981l.m26531m("applicationConnector");
                throw null;
            }
            aVar.m29624g(CarPlaybackEvent.CLIENT_ID, "musicAndroid");
            aVar.m29624g("version", "1");
            aVar.f77942i = C1477b.m2539m("x-dsid");
            C23309b c23309bM29618a = aVar.m29618a();
            this.f89266a = companion2;
            this.f89267b = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM29618a, this);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f89266a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toDeveloperToken(c23313f);
    }
}
