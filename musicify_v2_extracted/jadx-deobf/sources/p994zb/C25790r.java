package p994zb;

import ai.C8541r;
import android.content.Context;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import la.C20236f0;
import lb.C20306a;
import p134G4.C1521c;
import p149Gj.C1711b;
import p152H1.C1878n;
import p306Oc.C4446c;
import p803oi.InterfaceC21233l;
import p883tb.AbstractC23310c;
import p883tb.C23309b;
import p883tb.C23313f;

/* JADX INFO: renamed from: zb.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.requests.UserTokenRequestKt$getUserToken$2", m24904f = "UserTokenRequest.kt", m24905l = {29}, m24906m = "invokeSuspend")
public final class C25790r extends AbstractC18781i implements InterfaceC21233l<Continuation<? super UserToken>, Object> {

    /* JADX INFO: renamed from: a */
    public UserToken.Companion f89288a;

    /* JADX INFO: renamed from: b */
    public int f89289b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f89290c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C25790r(String str, Continuation<? super C25790r> continuation) {
        super(1, continuation);
        this.f89290c = str;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new C25790r(this.f89290c, continuation);
    }

    @Override // p803oi.InterfaceC21233l
    public final Object invoke(Continuation<? super UserToken> continuation) {
        return ((C25790r) create(continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws IOException {
        UserToken.Companion companion;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f89289b;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            UserToken.Companion companion2 = UserToken.INSTANCE;
            AbstractC23310c.a aVar = new AbstractC23310c.a();
            aVar.m29622e(Request.Method.POST);
            aVar.f77934a = "createMusicToken";
            aVar.m29620c("Content-Type", "application/json; charset=UTF-8");
            String packageName = ((Context) C4446c.m6770h().m26776a().f2300a).getPackageName();
            C19981l.m26524f(packageName, "getPackageName(...)");
            aVar.m29620c("X-Apple-Requesting-Bundle-Id", packageName);
            C4446c.m6770h();
            aVar.m29620c("X-Apple-Requesting-Bundle-Version", C20306a.m26775j());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("guid", C20236f0.m26744z().m6894a().m16345a());
            String str = this.f89290c;
            if (str.length() == 0) {
                str = "eyJraWQiOiIxMzIyMjIyMjI5IiwiYWxnIjoiRVMyNTYifQ.eyJpc3MiOiIxMjIyMjIyMjI5IiwiZXhwIjoxNTIxNDA5ODk5LCJpYXQiOjE1MDU4NTc4OTl9.ryCX_aZeHEC216zSDnJ-WKmQ_D-uZzLFfyrw-X18f0xS7ki_yJVegQE9QDmEBQyj4zbWcbDYTe5-jdwJUfX4FA";
            }
            linkedHashMap.put("assertion", str);
            linkedHashMap.put("tcc-acceptance-date", String.valueOf(System.currentTimeMillis()));
            String json = new Gson().toJson(linkedHashMap);
            C19981l.m26524f(json, "toJson(...)");
            C23309b c23309bM2624d = C1521c.m2624d(json, C1711b.f5563b, "getBytes(...)", aVar);
            this.f89288a = companion2;
            this.f89289b = 1;
            Object objM29616a = AbstractC23310c.m29616a(c23309bM2624d, this);
            if (objM29616a == enumC18475a) {
                return enumC18475a;
            }
            obj = objM29616a;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f89288a;
            C8541r.m11034b(obj);
        }
        C23313f<? extends Response> c23313f = (C23313f) obj;
        C1878n.m3126i(c23313f);
        return companion.toUserToken(c23313f);
    }
}
