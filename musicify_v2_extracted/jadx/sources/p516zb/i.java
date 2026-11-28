package p516zb;

import A.b;
import C3.J;
import H1.n;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.e;
import p308oi.l;
import p400tb.c;
import p400tb.f;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.requests.LookupPlaybackItemsRequestKt$lookupPlaybackItems$2", f = "LookupPlaybackItemsRequest.kt", l = {69}, m = "invokeSuspend")
public final class i extends p150gi.i implements l<Continuation<? super Response>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f87325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List<String> f87326b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f87327c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f87328d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f87329e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(List<String> list, boolean z10, String str, String str2, Continuation<? super i> continuation) {
        super(1, continuation);
        this.f87326b = list;
        this.f87327c = z10;
        this.f87328d = str;
        this.f87329e = str2;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new i(this.f87326b, this.f87327c, this.f87328d, this.f87329e, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super Response> continuation) {
        return ((i) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87325a;
        if (i10 == 0) {
            r.b(obj);
            String itemIds = v.j0(this.f87326b, ",", null, null, null, 62);
            boolean z10 = this.f87327c;
            String str = z10 ? "storeplatform-lookup-url" : "storeplatform-lookup-url-unpersonalized";
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            String caller = this.f87328d;
            kotlin.jvm.internal.l.g(caller, "caller");
            kotlin.jvm.internal.l.g(itemIds, "itemIds");
            String lookupType = this.f87329e;
            kotlin.jvm.internal.l.g(lookupType, "lookupType");
            String strA = j.a(jCurrentTimeMillis + D1.v.e().k() + caller + itemIds + lookupType);
            c.a aVar2 = new c.a();
            aVar2.e(Request.Method.GET);
            aVar2.f76189a = str;
            aVar2.g("id", itemIds);
            aVar2.g("p", lookupType);
            aVar2.g("caller", caller);
            aVar2.g("version", "2");
            Request.Builder builder = aVar2.f76198j;
            builder.includeDefaultCookies(!z10);
            String strB = z10 ? null : J.b(jCurrentTimeMillis, "X-JS-TIMESTAMP=");
            if (strB != null) {
                if (strB.length() <= 0) {
                    strB = null;
                }
                if (strB != null) {
                    builder.setPerRequestCookie(strB);
                    Unit unit = Unit.f62964a;
                }
            }
            String strE = z10 ? null : b.e("X-JS-SP-TOKEN=", strA);
            if (strE != null) {
                String str2 = strE.length() > 0 ? strE : null;
                if (str2 != null) {
                    builder.setPerRequestCookie(str2);
                    Unit unit2 = Unit.f62964a;
                }
            }
            aVar2.f76192d = false;
            builder.streamMode();
            p400tb.b bVarA = aVar2.a();
            this.f87325a = 1;
            obj = c.a(bVarA, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        f fVar = (f) obj;
        n.i(fVar);
        return fVar.f76211b;
    }
}
