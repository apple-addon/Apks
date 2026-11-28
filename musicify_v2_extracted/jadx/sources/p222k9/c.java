package p222k9;

import Fj.t;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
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
import p474x9.C6790d1;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super a>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f62592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f62594c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(D d10, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f62592a = d10;
        this.f62593b = str;
        this.f62594c = num;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new c(this.f62592a, this.f62593b, this.f62594c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super a> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        F f10;
        F f11;
        F f12;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        D d10 = this.f62592a;
        InputStream inputStreamA = (d10 == null || (f12 = d10.f61299g) == null) ? null : f12.a();
        C6790d1.f83404a.getClass();
        d dVarB = kotlin.jvm.internal.G.f62970a.b(a.class);
        if (d10 != null && (f11 = d10.f61299g) != null) {
            new Long(f11.b());
        }
        Objects.toString(dVarB);
        Objects.toString(inputStreamA);
        if (inputStreamA == null || ((f10 = d10.f61299g) != null && f10.b() == 0)) {
            Object objNewInstance = a.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (!(objNewInstance instanceof MediaApiResponse)) {
                Objects.toString(objNewInstance);
                return objNewInstance;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
            Integer num = this.f62594c;
            if (num == null) {
                num = new Integer(0);
            }
            mediaApiResponse.setHttpStatusCode(num);
            return objNewInstance;
        }
        try {
            gk.r rVar = C6790d1.a.f83405a;
            EnumC5004b enumC5004b = EnumC5004b.AUTO_DETECT;
            rVar.getClass();
            Object objD = t.D(Fd.d.f(rVar, inputStreamA, p066ck.a.b(a.INSTANCE.serializer()), enumC5004b));
            inputStreamA.close();
            return objD;
        } catch (Throwable th2) {
            try {
                throw th2;
            } catch (Throwable th3) {
                Bd.c.g(inputStreamA, th2);
                throw th3;
            }
        }
    }
}
