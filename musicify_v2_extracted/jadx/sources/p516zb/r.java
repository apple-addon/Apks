package p516zb;

import G4.C1135c;
import Gj.C1150b;
import H1.n;
import android.content.Context;
import com.apple.android.music.storeapi.model.responses.UserToken;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import com.google.gson.Gson;
import java.io.IOException;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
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
@e(c = "com.apple.android.music.storeapi.requests.UserTokenRequestKt$getUserToken$2", f = "UserTokenRequest.kt", l = {29}, m = "invokeSuspend")
public final class r extends i implements l<Continuation<? super UserToken>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public UserToken.Companion f87342a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f87343b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f87344c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, Continuation<? super r> continuation) {
        super(1, continuation);
        this.f87344c = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new r(this.f87344c, continuation);
    }

    @Override // p308oi.l
    public final Object invoke(Continuation<? super UserToken> continuation) {
        return ((r) create(continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IOException {
        UserToken.Companion companion;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f87343b;
        if (i10 == 0) {
            p020ai.r.b(obj);
            UserToken.Companion companion2 = UserToken.INSTANCE;
            c.a aVar2 = new c.a();
            aVar2.e(Request.Method.POST);
            aVar2.f76189a = "createMusicToken";
            aVar2.c("Content-Type", "application/json; charset=UTF-8");
            String packageName = ((Context) Oc.c.h().a().f2301a).getPackageName();
            kotlin.jvm.internal.l.f(packageName, "getPackageName(...)");
            aVar2.c("X-Apple-Requesting-Bundle-Id", packageName);
            Oc.c.h();
            aVar2.c("X-Apple-Requesting-Bundle-Version", p243lb.a.j());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("guid", C5335f0.z().a().a());
            String str = this.f87344c;
            if (str.length() == 0) {
                str = "eyJraWQiOiIxMzIyMjIyMjI5IiwiYWxnIjoiRVMyNTYifQ.eyJpc3MiOiIxMjIyMjIyMjI5IiwiZXhwIjoxNTIxNDA5ODk5LCJpYXQiOjE1MDU4NTc4OTl9.ryCX_aZeHEC216zSDnJ-WKmQ_D-uZzLFfyrw-X18f0xS7ki_yJVegQE9QDmEBQyj4zbWcbDYTe5-jdwJUfX4FA";
            }
            linkedHashMap.put("assertion", str);
            linkedHashMap.put("tcc-acceptance-date", String.valueOf(System.currentTimeMillis()));
            String json = new Gson().toJson(linkedHashMap);
            kotlin.jvm.internal.l.f(json, "toJson(...)");
            b bVarD = C1135c.d(json, C1150b.f5517b, "getBytes(...)", aVar2);
            this.f87342a = companion2;
            this.f87343b = 1;
            Object objA = c.a(bVarD, this);
            if (objA == aVar) {
                return aVar;
            }
            obj = objA;
            companion = companion2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            companion = this.f87342a;
            p020ai.r.b(obj);
        }
        f<? extends Response> fVar = (f) obj;
        n.i(fVar);
        return companion.toUserToken(fVar);
    }
}
