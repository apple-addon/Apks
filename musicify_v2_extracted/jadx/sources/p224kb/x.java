package p224kb;

import D1.v;
import Dh.d;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Xj.c;
import com.apple.android.music.model.SocialProfileFollowRequestsResponse;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class x<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62790a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.SocialRxBridge$getSocialProfileFollowRequestsSingle$$inlined$singleFromCoroutine$1$1", f = "SocialRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62791a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62792b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f62793c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public E f62794d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, String str, Continuation continuation) {
            super(2, continuation);
            this.f62792b = c0120a;
            this.f62793c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62792b, this.f62793c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            E e10;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62791a;
            Mh.a.C0120a c0120a = this.f62792b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    E e11 = E.f62677a;
                    v.e();
                    String str = this.f62793c;
                    this.f62794d = e11;
                    this.f62791a = 1;
                    Object objE = Mb.p.e(str, this);
                    if (objE == aVar) {
                        return aVar;
                    }
                    obj = objE;
                    e10 = e11;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    e10 = this.f62794d;
                    r.b(obj);
                }
                e10.getClass();
                SocialProfileFollowRequestsResponse socialProfileFollowRequestsResponseD = E.d((com.apple.android.music.storeapi.model.responses.social.SocialProfileFollowRequestsResponse) obj);
                if (!c0120a.e()) {
                    c0120a.a(socialProfileFollowRequestsResponseD);
                }
            } catch (CancellationException unused) {
            } catch (Exception e12) {
                if (!c0120a.e()) {
                    c0120a.c(e12);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62795a;

        public b(J0 j10) {
            this.f62795a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62795a.a(null);
        }
    }

    public x(String str) {
        this.f62790a = str;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, this.f62790a, null), 3)));
    }
}
