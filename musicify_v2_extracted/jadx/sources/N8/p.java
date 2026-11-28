package N8;

import Gj.C1150b;
import Nj.G;
import com.apple.android.music.storeapi.modelprivate.AppleHeaderName;
import com.apple.android.music.storeapi.modelprivate.Request;
import java.util.HashSet;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.figarometrics.MetricsRxBridge$executeMetricsPost$1$1", f = "MetricsRxBridge.kt", l = {52}, m = "invokeSuspend")
public final class p extends p150gi.i implements p308oi.p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f13306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f13307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f13308d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HashSet f13309e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Mh.a.C0120a f13310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, String str2, boolean z10, HashSet hashSet, Mh.a.C0120a c0120a, Continuation continuation) {
        super(2, continuation);
        this.f13306b = str;
        this.f13307c = str2;
        this.f13308d = z10;
        this.f13309e = hashSet;
        this.f13310f = c0120a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new p(this.f13306b, this.f13307c, this.f13308d, this.f13309e, this.f13310f, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((p) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        HashSet hashSet = this.f13309e;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f13305a;
        Mh.a.C0120a c0120a = this.f13310f;
        try {
            if (i10 == 0) {
                p020ai.r.b(obj);
                tb.c.a aVar2 = new tb.c.a();
                aVar2.f(this.f13306b);
                aVar2.e(Request.Method.POST);
                byte[] bytes = this.f13307c.getBytes(C1150b.f5517b);
                kotlin.jvm.internal.l.f(bytes, "getBytes(...)");
                aVar2.b(bytes);
                aVar2.c("Content-Type", AppleHeaderName.ContentTypeApplicationJson);
                if (this.f13308d) {
                    aVar2.f76198j.includeDefaultCookies(false);
                }
                if (!hashSet.isEmpty()) {
                    aVar2.f76197i = hashSet;
                }
                p400tb.b bVarA = aVar2.a();
                this.f13305a = 1;
                obj = p400tb.c.a(bVarA, this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p020ai.r.b(obj);
            }
            p400tb.f fVar = (p400tb.f) obj;
            if (!c0120a.e()) {
                c0120a.a(fVar.f76211b);
            }
        } catch (Exception e10) {
            if (!c0120a.e() && !c0120a.c(e10)) {
                Vh.a.a(e10);
            }
        }
        return Unit.f62964a;
    }
}
