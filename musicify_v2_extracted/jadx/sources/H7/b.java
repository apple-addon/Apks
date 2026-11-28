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
public final class b<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6146b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$carrierSoapRequestSingle$$inlined$singleFromCoroutine$1$1", f = "CarrierRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6147a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f6148b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f6149c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f6150d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation, String str, String str2) {
            super(2, continuation);
            this.f6148b = c0120a;
            this.f6149c = str;
            this.f6150d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f6148b, continuation, this.f6149c, this.f6150d);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f6147a;
            Mh.a.C0120a c0120a = this.f6148b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String str = this.f6149c;
                    String str2 = this.f6150d;
                    this.f6147a = 1;
                    obj = Cb.e.b(str, str2, this);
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

    /* JADX INFO: renamed from: H7.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0065b implements Dh.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f6151a;

        public C0065b(J0 j10) {
            this.f6151a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f6151a.a(null);
        }
    }

    public b(String str, String str2) {
        this.f6145a = str;
        this.f6146b = str2;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new C0065b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, null, this.f6145a, this.f6146b), 3)));
    }
}
