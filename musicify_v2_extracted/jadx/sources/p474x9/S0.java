package p474x9;

import Bd.c;
import Fj.t;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse;
import com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponseSerializer;
import gk.EnumC5004b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import jk.D;
import jk.F;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p445vi.d;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class S0 extends i implements p<G, Continuation<? super MediaApiSuggestedEntitiesResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f83257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f83259c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S0(D d10, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f83257a = d10;
        this.f83258b = str;
        this.f83259c = num;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new S0(this.f83257a, this.f83258b, this.f83259c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiSuggestedEntitiesResponse> continuation) {
        return ((S0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        F f10;
        F f11;
        F f12;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        D d10 = this.f83257a;
        InputStream inputStreamA = (d10 == null || (f12 = d10.f61299g) == null) ? null : f12.a();
        C6790d1.f83404a.getClass();
        d dVarB = kotlin.jvm.internal.G.f62970a.b(MediaApiSuggestedEntitiesResponse.class);
        if (d10 != null && (f11 = d10.f61299g) != null) {
            new Long(f11.b());
        }
        Objects.toString(dVarB);
        Objects.toString(inputStreamA);
        if (inputStreamA == null || ((f10 = d10.f61299g) != null && f10.b() == 0)) {
            Object objNewInstance = MediaApiSuggestedEntitiesResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (!(objNewInstance instanceof MediaApiResponse)) {
                Objects.toString(objNewInstance);
                return objNewInstance;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
            Integer num = this.f83259c;
            if (num == null) {
                num = new Integer(0);
            }
            mediaApiResponse.setHttpStatusCode(num);
            return objNewInstance;
        }
        try {
            Object objD = t.D(Fd.d.f(C6790d1.a.f83405a, inputStreamA, MediaApiSuggestedEntitiesResponseSerializer.INSTANCE, EnumC5004b.AUTO_DETECT));
            if (objD == null) {
                throw new NullPointerException("null cannot be cast to non-null type com.apple.android.music.mediaapi.repository.MediaApiSuggestedEntitiesResponse");
            }
            MediaApiSuggestedEntitiesResponse mediaApiSuggestedEntitiesResponse = (MediaApiSuggestedEntitiesResponse) objD;
            inputStreamA.close();
            return mediaApiSuggestedEntitiesResponse;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                c.g(inputStreamA, th2);
                throw th3;
            }
        }
    }
}
