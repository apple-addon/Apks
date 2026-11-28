package p224kb;

import D1.v;
import Dh.d;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.J0;
import Nj.Y;
import Uj.C2505d;
import Xj.c;
import com.apple.android.music.model.notifications.InAppSyncResponse;
import com.google.gson.Gson;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p522zh.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class p<T> implements p522zh.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ long f62757a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f62758b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.adapters.NotificationsRxBridge$syncInAppNotificationsSingle$$inlined$singleFromCoroutine$1$1", f = "NotificationsRxBridge.kt", l = {40}, m = "invokeSuspend")
    public static final class a extends i implements p308oi.p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f62759a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Mh.a.C0120a f62760b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ long f62761c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f62762d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Mh.a.C0120a c0120a, Continuation continuation, long j10, String str) {
            super(2, continuation);
            Gson gson = q.f62764a;
            this.f62760b = c0120a;
            this.f62761c = j10;
            this.f62762d = str;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            String str = this.f62762d;
            Mh.a.C0120a c0120a = this.f62760b;
            Gson gson = q.f62764a;
            return new a(c0120a, continuation, this.f62761c, str);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f62759a;
            Mh.a.C0120a c0120a = this.f62760b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    v.e();
                    long j10 = this.f62761c;
                    String str = this.f62762d;
                    this.f62759a = 1;
                    obj = Gb.e.d(j10, this, str);
                    if (obj == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
                Object objFromJson = q.f62764a.fromJson((String) obj, (Class<Object>) InAppSyncResponse.class);
                if (!c0120a.e()) {
                    c0120a.a(objFromJson);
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
    public static final class b implements d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ J0 f62763a;

        public b(J0 j10) {
            this.f62763a = j10;
        }

        @Override // Dh.d
        public final void cancel() {
            this.f62763a.a(null);
        }
    }

    public p(long j10, String str) {
        Gson gson = q.f62764a;
        this.f62757a = j10;
        this.f62758b = str;
    }

    @Override // p522zh.p
    public final void subscribe(n<T> nVar) {
        c cVar = Y.f13596a;
        C2505d c2505dA = H.a(Xj.b.f26480b);
        Gson gson = q.f62764a;
        Mh.a.C0120a c0120a = (Mh.a.C0120a) nVar;
        c0120a.b(new b(C1699g.c(c2505dA, null, null, new a(c0120a, null, this.f62757a, this.f62758b), 3)));
    }
}
