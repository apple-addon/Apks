package p203jb;

import D1.v;
import Nj.C1699g;
import Nj.G;
import Nj.H;
import Nj.Y;
import Xj.c;
import android.net.ConnectivityManager;
import android.net.Network;
import com.apple.android.music.playback.BR;
import com.apple.android.music.storeapi.model.BagConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p243lb.b;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ConnectivityManager f61058a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f61059b;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "com.apple.android.music.storeapi.BagOperationCoordinator$retryBagFetchWhenNetworkAvailable$1$onAvailable$1", f = "BagOperationCoordinator.kt", l = {BR.isInitialized}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f61060a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ j f61061b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(j jVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f61061b = jVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f61061b, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f61060a;
            j jVar = this.f61061b;
            try {
                if (i10 == 0) {
                    r.b(obj);
                    b.a aVar2 = b.a.IgnoresCache;
                    this.f61060a = 1;
                    if (jVar.a(aVar2, j.a.f61057V2, this) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.f62964a;
        }
    }

    public k(ConnectivityManager connectivityManager, j jVar) {
        this.f61058a = connectivityManager;
        this.f61059b = jVar;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        l.g(network, "network");
        this.f61058a.unregisterNetworkCallback(this);
        BagConfig bagConfigLastBagConfig = v.e().d().lastBagConfig();
        j jVar = this.f61059b;
        if (bagConfigLastBagConfig != null) {
            return;
        }
        c cVar = Y.f13596a;
        C1699g.c(H.a(Xj.b.f26480b), null, null, new a(jVar, null), 3);
    }
}
