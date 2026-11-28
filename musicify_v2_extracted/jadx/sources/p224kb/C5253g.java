package p224kb;

import D1.v;
import Dh.d;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Xj.c;
import com.apple.android.music.model.FollowsResponse;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;
import p522zh.p;

/* JADX INFO: renamed from: kb.g, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C5253g<T> implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f62725a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62726b;

    /* JADX INFO: renamed from: kb.g$a */
    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.ConnectRxBridge$getFollowsSingle$$inlined$singleFromCoroutine$1$1", f = "ConnectRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62727a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62728b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f62729c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f62730d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public C5254h f62731e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation, String str, String str2) {
            super(2, continuation);
            this.f62728b = c0120a;
            this.f62729c = str;
            this.f62730d = str2;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62728b, continuation, this.f62729c, this.f62730d);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            C5254h c5254h;
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62727a;
            Mh.a.C0120a c0120a = this.f62728b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    C5254h c5254h2 = C5254h.f62733a;
                    v.e();
                    String str = this.f62729c;
                    String str2 = this.f62730d;
                    this.f62731e = c5254h2;
                    this.f62727a = 1;
                    Object objA = Eb.b.a(str, "200", str2, this);
                    if (objA == aVar) {
                        return aVar;
                    }
                    obj = objA;
                    c5254h = c5254h2;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    c5254h = this.f62731e;
                    r.b(obj);
                }
                c5254h.getClass();
                FollowsResponse followsResponseB = C5254h.b((com.apple.android.music.storeapi.model.responses.connect.FollowsResponse) obj);
                if (!c0120a.e()) {
                    c0120a.a(followsResponseB);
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

    /* JADX INFO: renamed from: kb.g$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62732a;

        public b(J0 j10) {
            this.f62732a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62732a.a(null);
        }
    }

    public C5253g(String str, String str2) {
        this.f62725a = str;
        this.f62726b = str2;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(H.a(Xj.b.f26480b), null, null, new a(c0120a, null, this.f62725a, this.f62726b), 3)));
    }
}
