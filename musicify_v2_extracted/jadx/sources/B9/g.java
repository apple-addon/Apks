package B9;

import Nj.G;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$renewAuthToken$2", f = "MediaApiTokenProviderImpl.kt", l = {131}, m = "invokeSuspend")
public final class g extends i implements p<G, Continuation<? super Boolean>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f979b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, Continuation<? super g> continuation) {
        super(2, continuation);
        this.f979b = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g(this.f979b, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super Boolean> continuation) {
        return ((g) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i10 = this.f978a;
        h hVar = this.f979b;
        try {
            if (i10 == 0) {
                r.b(obj);
                String str = hVar.f981b;
                p280nb.a aVarE = Oc.c.h().e();
                this.f978a = 1;
                obj = aVarE.e(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            String str2 = hVar.f981b;
            return bool;
        } catch (CancellationException e10) {
            String str3 = hVar.f981b;
            throw e10;
        } catch (Exception e11) {
            String str4 = hVar.f981b;
            e11.toString();
            return Boolean.FALSE;
        }
    }
}
