package p224kb;

import Bc.b;
import Bd.c;
import D1.v;
import Fd.d;
import Mh.a;
import Nj.G;
import com.apple.android.music.model.AssetUrls;
import com.apple.android.music.model.LookupUrlsResponse;
import com.apple.android.music.model.UrlVariants;
import com.apple.android.music.storeapi.modelprivate.Response;
import gk.s;
import java.io.InputStream;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C5263g;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p516zb.j;

/* JADX INFO: renamed from: kb.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.adapters.LookupRxBridge$lookupItemUrlsById$1$1", f = "LookupRxBridge.kt", l = {78}, m = "invokeSuspend")
public final class C5256j extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UrlVariants f62736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f62737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f62738c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a.C0120a f62739d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5256j(a.C0120a c0120a, String str, Continuation continuation) {
        super(2, continuation);
        this.f62738c = str;
        this.f62739d = c0120a;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C5256j(this.f62739d, this.f62738c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((C5256j) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        UrlVariants urlVariants;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f62737b;
        String str = this.f62738c;
        a.C0120a c0120a = this.f62739d;
        try {
            if (i10 == 0) {
                r.b(obj);
                UrlVariants urlVariants2 = new UrlVariants((AssetUrls) null, (String) null, (String) null, (String) null, 15, (C5263g) null);
                v.e();
                List listL = c.l(str);
                this.f62736a = urlVariants2;
                this.f62737b = 1;
                obj = j.b(listL, "url", this, 8);
                if (obj == aVar) {
                    return aVar;
                }
                urlVariants = urlVariants2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                urlVariants = this.f62736a;
                r.b(obj);
            }
            Response response = (Response) obj;
            InputStream inputStreamBodyAsInputStream = response != null ? response.bodyAsInputStream() : null;
            if (inputStreamBodyAsInputStream == null) {
                if (!c0120a.e()) {
                    c0120a.a(urlVariants);
                }
                return Unit.f62964a;
            }
            UrlVariants urlVariants3 = ((LookupUrlsResponse) d.e(s.a(new b(8)), LookupUrlsResponse.INSTANCE.serializer(), inputStreamBodyAsInputStream)).getResults().get(str);
            if (urlVariants3 != null) {
                urlVariants = urlVariants3;
            }
            if (!c0120a.e()) {
                c0120a.a(urlVariants);
            }
            return Unit.f62964a;
        } catch (Exception e10) {
            if (!c0120a.e() && !c0120a.c(e10)) {
                Vh.a.a(e10);
            }
        }
    }
}
