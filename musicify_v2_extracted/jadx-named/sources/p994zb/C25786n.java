package p994zb;

import ai.C8541r;
import com.apple.android.music.storeapi.model.responses.SubscriptionStatus;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import la.C20236f0;
import p152H1.C1878n;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.SubscriptionStatusRequestKt$getSubscriptionStatusWithServerRefresh$2", m24904f = "SubscriptionStatusRequest.kt", m24905l = {48}, m24906m = "invokeSuspend")
public final class C25786n extends AbstractC18781i implements InterfaceC21233l<Continuation<? super SubscriptionStatus>, Object> {

    /* JADX INFO: renamed from: a */
    public SubscriptionStatus.Companion f89280a;

    /* JADX INFO: renamed from: b */
    public int f89281b;

    public C25786n() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25786n(1, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super SubscriptionStatus> continuation) {
        return ((C25786n) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        SubscriptionStatus.Companion companion;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89281b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            SubscriptionStatus.Companion companion2 = SubscriptionStatus.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.f77934a = "getSubscriptionStatusSrv";
            aVar.m29624g("guid", C20236f0.m26744z().m6894a().m16345a());
            aVar.m29624g("refresh", "true");
            C23309b c23309bM29618a = aVar.m29618a();
            this.f89280a = companion2;
            this.f89281b = 1;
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
            companion = this.f89280a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toSubscriptionStatus(c23313f);
    }
}
