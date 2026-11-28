package p474x9;

import Bd.c;
import Eg.b;
import Fj.t;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiPlayAssetsResponse;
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
import kotlin.jvm.internal.H;
import p020ai.r;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;
import p445vi.d;

/* JADX INFO: renamed from: x9.r0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class C6830r0 extends i implements p<G, Continuation<? super MediaApiPlayAssetsResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f83572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83573b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f83574c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6830r0(D d10, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f83572a = d10;
        this.f83573b = str;
        this.f83574c = num;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6830r0(this.f83572a, this.f83573b, this.f83574c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiPlayAssetsResponse> continuation) {
        return ((C6830r0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        F f10;
        F f11;
        F f12;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        D d10 = this.f83572a;
        InputStream inputStreamA = (d10 == null || (f12 = d10.f61299g) == null) ? null : f12.a();
        C6790d1.f83404a.getClass();
        H h3 = kotlin.jvm.internal.G.f62970a;
        d dVarB = h3.b(MediaApiPlayAssetsResponse.class);
        if (d10 != null && (f11 = d10.f61299g) != null) {
            new Long(f11.b());
        }
        Objects.toString(dVarB);
        Objects.toString(inputStreamA);
        if (inputStreamA != null && ((f10 = d10.f61299g) == null || f10.b() != 0)) {
            try {
                gk.r rVar = C6790d1.a.f83405a;
                Object objD = t.D(Fd.d.f(rVar, inputStreamA, b.d(rVar.f58901b, h3.b(MediaApiPlayAssetsResponse.class)), EnumC5004b.AUTO_DETECT));
                inputStreamA.close();
                return objD;
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    c.g(inputStreamA, th2);
                    throw th3;
                }
            }
        }
        Object objNewInstance = MediaApiPlayAssetsResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
        if (!(objNewInstance instanceof MediaApiResponse)) {
            Objects.toString(objNewInstance);
            return objNewInstance;
        }
        MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
        Integer num = this.f83574c;
        if (num == null) {
            num = new Integer(0);
        }
        mediaApiResponse.setHttpStatusCode(num);
        return objNewInstance;
    }
}
