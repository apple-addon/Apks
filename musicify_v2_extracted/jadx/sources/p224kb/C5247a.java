package p224kb;

import Bb.g;
import D1.v;
import Dh.d;
import Mh.a;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Uj.C2505d;
import Xj.c;
import com.google.gson.Gson;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: renamed from: kb.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5247a<T> implements p {

    /* JADX INFO: renamed from: kb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.BrowseRxBridge$getAppUpdateCheckSingle$$inlined$singleFromCoroutine$1$1", f = "BrowseRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class C0739a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62693a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a.C0120a f62694b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0739a(a.C0120a c0120a, Continuation continuation) {
            super(2, continuation);
            Gson gson = C5252f.f62724a;
            this.f62694b = c0120a;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a.C0120a c0120a = this.f62694b;
            Gson gson = C5252f.f62724a;
            return new C0739a(c0120a, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0739a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62693a;
            a.C0120a c0120a = this.f62694b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    this.f62693a = 1;
                    obj = g.a(this);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                if (!c0120a.e()) {
                    c0120a.a(obj);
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

    /* JADX INFO: renamed from: kb.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62695a;

        public b(J0 j10) {
            this.f62695a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62695a.a(null);
        }
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b);
        Gson gson = C5252f.f62724a;
        a.C0120a c0120a = (a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(c2505dA, null, null, new C0739a(c0120a, null), 3)));
    }
}
