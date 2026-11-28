package p474x9;

import Bd.c;
import Fj.t;
import Nj.G;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import gk.EnumC5004b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import jk.C5165d;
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

/* JADX INFO: renamed from: x9.t0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class C6836t0 extends i implements p<G, Continuation<? super MediaApiResponse>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ D f83599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f83600b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Integer f83601c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6836t0(D d10, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.f83599a = d10;
        this.f83600b = str;
        this.f83601c = num;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C6836t0(this.f83599a, this.f83600b, this.f83601c, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super MediaApiResponse> continuation) {
        return ((C6836t0) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        F f10;
        F f11;
        F f12;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        D d10 = this.f83599a;
        InputStream inputStreamA = (d10 == null || (f12 = d10.f61299g) == null) ? null : f12.a();
        C6790d1.f83404a.getClass();
        d dVarB = kotlin.jvm.internal.G.f62970a.b(MediaApiResponse.class);
        if (d10 != null && (f11 = d10.f61299g) != null) {
            new Long(f11.b());
        }
        Objects.toString(dVarB);
        Objects.toString(inputStreamA);
        Integer num = this.f83601c;
        if (inputStreamA == null || ((f10 = d10.f61299g) != null && f10.b() == 0)) {
            Object objNewInstance = MediaApiResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            if (!(objNewInstance instanceof MediaApiResponse)) {
                Objects.toString(objNewInstance);
                return objNewInstance;
            }
            MediaApiResponse mediaApiResponse = (MediaApiResponse) objNewInstance;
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
            MediaApiResponse mediaApiResponse2 = (MediaApiResponse) t.D(Fd.d.f(rVar, inputStreamA, MediaApiResponse.INSTANCE.serializer(), enumC5004b));
            if (num == null) {
                num = new Integer(0);
            }
            mediaApiResponse2.setHttpStatusCode(num);
            jk.t tVar = d10.f61298f;
            if (tVar.d("Cache-Control") != null) {
                C5165d c5165d = C5165d.f61359n;
                mediaApiResponse2.setExpiration(new Long(C5165d.b.a(tVar).f61363c));
            }
            mediaApiResponse2.getExpiration();
            inputStreamA.close();
            return mediaApiResponse2;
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
