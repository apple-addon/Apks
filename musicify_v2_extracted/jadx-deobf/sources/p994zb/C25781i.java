package p994zb;

import ai.C8541r;
import bi.C10083v;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p000A.C0001b;
import p047C3.C0496J;
import p067D1.C0767v;
import p152H1.C1878n;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.LookupPlaybackItemsRequestKt$lookupPlaybackItems$2", m24904f = "LookupPlaybackItemsRequest.kt", m24905l = {69}, m24906m = "invokeSuspend")
public final class C25781i extends AbstractC18781i implements InterfaceC21233l<Continuation<? super Response>, Object> {

    /* JADX INFO: renamed from: a */
    public int f89271a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ List<String> f89272b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ boolean f89273c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ String f89274d;

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String f89275e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25781i(List<String> list, boolean z10, String str, String str2, Continuation<? super C25781i> continuation) {
        super(1, continuation);
        this.f89272b = list;
        this.f89273c = z10;
        this.f89274d = str;
        this.f89275e = str2;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25781i(this.f89272b, this.f89273c, this.f89274d, this.f89275e, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super Response> continuation) {
        return ((C25781i) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89271a;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            String itemIds = C10083v.m14454j0(this.f89272b, ",", null, null, null, 62);
            boolean z10 = this.f89273c;
            String str = z10 ? "storeplatform-lookup-url" : "storeplatform-lookup-url-unpersonalized";
            long jCurrentTimeMillis = System.currentTimeMillis() / ((long) ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
            String caller = this.f89274d;
            C19981l.m26525g(caller, "caller");
            C19981l.m26525g(itemIds, "itemIds");
            String lookupType = this.f89275e;
            C19981l.m26525g(lookupType, "lookupType");
            String strM32199a = C25782j.m32199a(jCurrentTimeMillis + C0767v.m1394e().m26799k() + caller + itemIds + lookupType);
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.GET);
            aVar.f77934a = str;
            aVar.m29624g("id", itemIds);
            aVar.m29624g("p", lookupType);
            aVar.m29624g("caller", caller);
            aVar.m29624g("version", "2");
            Request.Builder builder = aVar.f77943j;
            builder.includeDefaultCookies(!z10);
            String strM865b = z10 ? null : C0496J.m865b(jCurrentTimeMillis, "X-JS-TIMESTAMP=");
            if (strM865b != null) {
                if (strM865b.length() <= 0) {
                    strM865b = null;
                }
                if (strM865b != null) {
                    builder.setPerRequestCookie(strM865b);
                    Unit unit = Unit.f64582a;
                }
            }
            String strM5e = z10 ? null : C0001b.m5e("X-JS-SP-TOKEN=", strM32199a);
            if (strM5e != null) {
                String str2 = strM5e.length() > 0 ? strM5e : null;
                if (str2 != null) {
                    builder.setPerRequestCookie(str2);
                    Unit unit2 = Unit.f64582a;
                }
            }
            aVar.f77937d = false;
            builder.streamMode();
            C23309b c23309bM29618a = aVar.m29618a();
            this.f89271a = 1;
            obj = AbstractC23310c.m29616a(c23309bM29618a, this);
            if (obj == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        C23313f c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return c23313f.f77956b;
    }
}
