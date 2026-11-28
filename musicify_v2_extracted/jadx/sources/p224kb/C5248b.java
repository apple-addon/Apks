package p224kb;

import Bb.g;
import D1.v;
import Dh.d;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Uj.C2505d;
import Xj.b;
import Xj.c;
import com.apple.android.music.model.FollowRecommendationsResponse;
import com.google.gson.Gson;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: renamed from: kb.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5248b<T> implements p {

    /* JADX INFO: renamed from: kb.b$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getFollowRecommendationsSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62696a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62697b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public C5254h f62698c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation) {
            super(2, continuation);
            Gson gson = C5252f.f62724a;
            this.f62697b = c0120a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            Mh.a.C0120a c0120a = this.f62697b;
            Gson gson = C5252f.f62724a;
            return new a(c0120a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            C5254h c5254h;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62696a;
            Mh.a.C0120a c0120a = this.f62697b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    C5254h c5254h2 = C5254h.f62733a;
                    v.e();
                    this.f62698c = c5254h2;
                    this.f62696a = 1;
                    Object objB = g.b(this);
                    if (objB == aVar) {
                        return aVar;
                    }
                    obj = objB;
                    c5254h = c5254h2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5254h = this.f62698c;
                    r.b(obj);
                }
                c5254h.getClass();
                FollowRecommendationsResponse followRecommendationsResponseA = C5254h.a((com.apple.android.music.storeapi.model.responses.connect.FollowRecommendationsResponse) obj);
                if (!c0120a.e()) {
                    c0120a.a(followRecommendationsResponseA);
                }
            } catch (CancellationException unused) {
            } catch (Exception e10) {
                if (!c0120a.e()) {
                    c0120a.c(e10);
                }
            }
            return Unit.f62964a;
        }
    }

    /* JADX INFO: renamed from: kb.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0740b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62699a;

        public C0740b(J0 j10) {
            this.f62699a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62699a.a(null);
        }
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        C2505d c2505dA = H.a(b.f26480b);
        Gson gson = C5252f.f62724a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new C0740b(C1699g.c(c2505dA, null, null, new a(c0120a, null), 3)));
    }
}
