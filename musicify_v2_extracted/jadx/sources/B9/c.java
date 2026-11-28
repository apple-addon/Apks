package B9;

import D1.v;
import Nj.C1699g;
import Nj.G;
import com.apple.android.music.storeapi.model.responses.DeveloperToken;
import java.util.Objects;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.F;
import p020ai.r;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2", f = "MediaApiTokenProviderImpl.kt", l = {}, m = "invokeSuspend")
public final class c extends i implements p<G, Continuation<? super String>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f967a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f968b;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "com.apple.android.music.mediaapi.token.MediaApiTokenProviderImpl$getDeveloperToken$2$newDevTokenResponse$1", f = "MediaApiTokenProviderImpl.kt", l = {91}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super DeveloperToken>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f969a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h f970b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(h hVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f970b = hVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f970b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super DeveloperToken> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f969a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
                return obj;
            }
            r.b(obj);
            String str = this.f970b.f981b;
            v.e();
            this.f969a = 1;
            Object objB = Pb.e.b(new p516zb.e(1, null), this);
            return objB == aVar ? aVar : objB;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(h hVar, Continuation<? super c> continuation) {
        super(2, continuation);
        this.f968b = hVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        c cVar = new c(this.f968b, continuation);
        cVar.f967a = obj;
        return cVar;
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((c) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, java.lang.String] */
    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        ?? token;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        r.b(obj);
        h hVar = this.f968b;
        String str = hVar.f981b;
        F f10 = new F();
        ?? I10 = hVar.f980a.i("musicAndroid");
        f10.f62969a = I10;
        if (I10 != 0 && I10.length() != 0) {
            Objects.toString(f10.f62969a);
            return f10.f62969a;
        }
        try {
            DeveloperToken developerToken = (DeveloperToken) C1699g.d(p108ei.f.f57341a, new a(hVar, null));
            if (developerToken == null || (token = developerToken.getToken()) == 0) {
                return f10.f62969a;
            }
            f10.f62969a = token;
            T t9 = f10.f62969a;
            if (t9 == 0) {
                return null;
            }
            Objects.toString(t9);
            String str2 = (String) f10.f62969a;
            if (str2 != null) {
                hVar.f980a.b("musicAndroid", str2);
            }
            return f10.f62969a;
        } catch (Exception e10) {
            e10.getMessage();
            e10.printStackTrace();
        }
    }
}
