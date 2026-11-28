package com.apple.android.music.commerce.billing.network;

import Bd.c;
import Fj.t;
import Nj.G;
import com.apple.android.music.commerce.billing.model.ITunesAuthBaseResponse;
import com.apple.android.music.mediaapi.repository.MediaApiResponse;
import gk.EnumC5004b;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.util.Objects;
import jk.D;
import jk.F;
import kotlin.Metadata;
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
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00018\u00008\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001*\u00020\u0001H\n"}, d2 = {"T", "LNj/G;", "kotlin.jvm.PlatformType", "<anonymous>"}, k = 3, mv = {2, 1, 0})
@e(c = "com.apple.android.music.mediaapi.network.okhttp.MediaApiOkHttpUtils$executeApiRequest$2", f = "MediaApiOkHttpUtils.kt", l = {}, m = "invokeSuspend")
public final class ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1 extends i implements p<G, Continuation<? super ITunesAuthBaseResponse>, Object> {
    final /* synthetic */ String $identifier;
    final /* synthetic */ D $response;
    final /* synthetic */ Integer $statusCode;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1(D d10, String str, Integer num, Continuation continuation) {
        super(2, continuation);
        this.$response = d10;
        this.$identifier = str;
        this.$statusCode = num;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1(this.$response, this.$identifier, this.$statusCode, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super ITunesAuthBaseResponse> continuation) {
        return ((ITunesOkHttpApiImpl$getBabyToken$$inlined$executeApiRequest$default$1) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) throws IllegalAccessException, InstantiationException, IOException, InvocationTargetException {
        F f10;
        F f11;
        F f12;
        a aVar = a.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        r.b(obj);
        D d10 = this.$response;
        InputStream inputStreamA = (d10 == null || (f12 = d10.f61299g) == null) ? null : f12.a();
        C6790d1.f83404a.getClass();
        d dVarB = kotlin.jvm.internal.G.f62970a.b(ITunesAuthBaseResponse.class);
        D d11 = this.$response;
        if (d11 != null && (f11 = d11.f61299g) != null) {
            new Long(f11.b());
        }
        Objects.toString(dVarB);
        Objects.toString(inputStreamA);
        if (inputStreamA == null || ((f10 = this.$response.f61299g) != null && f10.b() == 0)) {
            Object objNewInstance = ITunesAuthBaseResponse.class.getConstructor(new Class[0]).newInstance(new Object[0]);
            Integer num = this.$statusCode;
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
            Object objD = t.D(Fd.d.f(rVar, inputStreamA, ITunesAuthBaseResponse.INSTANCE.serializer(), enumC5004b));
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
}
