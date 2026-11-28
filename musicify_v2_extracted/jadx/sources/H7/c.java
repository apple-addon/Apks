package H7;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6152a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$headerEnrichmentResponseSingle$$inlined$singleFromCoroutine$1$1", f = "CarrierRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6153a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f6154b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f6155c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, String str, Continuation continuation) {
            super(2, continuation);
            this.f6154b = c0120a;
            this.f6155c = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6154b, this.f6155c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f6153a;
            Mh.a.C0120a c0120a = this.f6154b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String str = this.f6155c;
                    this.f6153a = 1;
                    obj = Cb.e.d(str, this);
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

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f6156a;

        public b(J0 j10) {
            this.f6156a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f6156a.a(null);
        }
    }

    public c(String str) {
        this.f6152a = str;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, this.f6152a, null), 3)));
    }
}
