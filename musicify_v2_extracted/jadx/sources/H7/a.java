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
public final class a<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f6134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f6135b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f6136c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f6137d;

    /* JADX INFO: renamed from: H7.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.commerce.carrier.CarrierRxBridge$carrierCheckSingle$$inlined$singleFromCoroutine$1$1", f = "CarrierRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class C0064a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f6138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f6139b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f6140c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f6141d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f6142e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f6143f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0064a(Mh.a.C0120a c0120a, Continuation continuation, String str, String str2, String str3, String str4) {
            super(2, continuation);
            this.f6139b = c0120a;
            this.f6140c = str;
            this.f6141d = str2;
            this.f6142e = str3;
            this.f6143f = str4;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C0064a(this.f6139b, continuation, this.f6140c, this.f6141d, this.f6142e, this.f6143f);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((C0064a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f6138a;
            Mh.a.C0120a c0120a = this.f6139b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    String str = this.f6140c;
                    String str2 = this.f6141d;
                    String str3 = this.f6142e;
                    String str4 = this.f6143f;
                    this.f6138a = 1;
                    obj = Cb.e.a(str, str2, str3, str4, this);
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
        public final /* synthetic */ J0 f6144a;

        public b(J0 j10) {
            this.f6144a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f6144a.a(null);
        }
    }

    public a(String str, String str2, String str3, String str4) {
        this.f6134a = str;
        this.f6135b = str2;
        this.f6136c = str3;
        this.f6137d = str4;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        Xj.c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new C0064a(c0120a, null, this.f6134a, this.f6135b, this.f6136c, this.f6137d), 3)));
    }
}
