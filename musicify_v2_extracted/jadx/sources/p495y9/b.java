package p495y9;

import D1.v;
import Gj.C1150b;
import Nj.G;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.retrofit.FootHillMInterceptor$sign$1", f = "FootHillMInterceptor.kt", l = {70}, m = "invokeSuspend")
public final class b extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f85102a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f85103b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(String str, Continuation<? super b> continuation) {
        super(2, continuation);
        this.f85103b = str;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new b(this.f85103b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((b) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        a aVar = a.COROUTINE_SUSPENDED;
        int i10 = this.f85102a;
        if (i10 == 0) {
            r.b(obj);
            p301ob.e eVar = new p301ob.e(v.e().h().f64311b);
            byte[] bytes = this.f85103b.getBytes(C1150b.f5517b);
            l.f(bytes, "getBytes(...)");
            this.f85102a = 1;
            obj = eVar.g(bytes, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        byte[] bArr = (byte[]) obj;
        if (bArr != null) {
            return new String(com.apple.android.music.storeapi.bplist.e.b(bArr), C1150b.f5517b);
        }
        return null;
    }
}
