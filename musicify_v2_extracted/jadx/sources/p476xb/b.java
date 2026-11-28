package p476xb;

import Gj.C1150b;
import Nj.G;
import com.apple.android.music.commerce.fragments.J;
import com.apple.android.music.storeapi.modelprivate.Request;
import com.apple.android.music.storeapi.modelprivate.Response;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
@e(c = "com.apple.android.music.storeapi.protocolactions.engine.ProcessExternalResponseApiKt$processExternalResponse$1", f = "ProcessExternalResponseApi.kt", l = {50}, m = "invokeSuspend")
public final class b extends i implements p<G, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f83734a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f83735b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f83736c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f83737d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ J f83738e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Map map, String str, J j10, Continuation continuation) {
        super(2, continuation);
        this.f83736c = map;
        this.f83737d = str;
        this.f83738e = j10;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f83736c, this.f83737d, this.f83738e, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Unit> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, java.util.Map] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f83735b;
        if (i10 == 0) {
            r.b(obj);
            Response response = new Response();
            response.getHeaders().putAll((Map<String, ? extends Collection<? extends Object>>) this.f83736c);
            byte[] bytes = this.f83737d.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            response.setBody(bytes);
            a aVar2 = new a(new Request.Builder().build(), new Response(), 0, null, this.f83738e);
            ArrayList arrayListA = h.a(h.f83749a, response);
            g gVar = new g();
            this.f83734a = arrayListA;
            this.f83735b = 1;
            Enum enumA = gVar.a(arrayListA, aVar2, this);
            if (enumA == aVar) {
                return aVar;
            }
            obj = enumA;
            arrayList = arrayListA;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = this.f83734a;
            r.b(obj);
        }
        arrayList.size();
        Objects.toString((d.a) obj);
        return Unit.f62964a;
    }
}
