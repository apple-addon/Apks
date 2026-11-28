package Q5;

import Ck.C;
import Ck.E;
import M5.C1645e;
import Nj.C1699g;
import Nj.G;
import Nj.S;
import Pj.t;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.apple.android.music.playback.BR;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@p150gi.e(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", f = "WorkConstraintsTracker.kt", l = {BR.horizontalMargin}, m = "invokeSuspend")
public final class d extends p150gi.i implements p<t<? super b>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f15664b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C1645e f15665c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f15666d;

    /* JADX INFO: compiled from: MusicApp */
    @p150gi.e(c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", f = "WorkConstraintsTracker.kt", l = {BR.fullName}, m = "invokeSuspend")
    public static final class a extends p150gi.i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f15667a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ e f15668b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ t<b> f15669c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(e eVar, t<? super b> tVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15668b = eVar;
            this.f15669c = tVar;
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15668b, this.f15669c, continuation);
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            return ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            int i10 = this.f15667a;
            e eVar = this.f15668b;
            if (i10 == 0) {
                r.b(obj);
                eVar.getClass();
                this.f15667a = 1;
                if (S.b(1000L, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                r.b(obj);
            }
            M5.r rVarA = M5.r.a();
            int i11 = k.f15694a;
            eVar.getClass();
            rVarA.getClass();
            this.f15669c.e(new b.C0167b(7));
            return Unit.f62964a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(C1645e c1645e, e eVar, Continuation<? super d> continuation) {
        super(2, continuation);
        this.f15665c = c1645e;
        this.f15666d = eVar;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        d dVar = new d(this.f15665c, this.f15666d, continuation);
        dVar.f15664b = obj;
        return dVar;
    }

    @Override // p308oi.p
    public final Object invoke(t<? super b> tVar, Continuation<? super Unit> continuation) {
        return ((d) create(tVar, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        NetworkCapabilities networkCapabilities;
        boolean z10 = false;
        int i10 = 1;
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        int i11 = this.f15663a;
        if (i11 == 0) {
            r.b(obj);
            t tVar = (t) this.f15664b;
            NetworkRequest networkRequest = this.f15665c.f12256b.f34100a;
            if (networkRequest == null) {
                tVar.j().H(null);
                return Unit.f62964a;
            }
            c cVar = new c(C1699g.c(tVar, null, null, new a(this.f15666d, tVar, null), 3), 0, tVar);
            h hVar = h.f15676a;
            ConnectivityManager connectivityManager = this.f15666d.f15670a;
            hVar.getClass();
            synchronized (h.f15677b) {
                try {
                    LinkedHashMap linkedHashMap = h.f15678c;
                    boolean zIsEmpty = linkedHashMap.isEmpty();
                    linkedHashMap.put(cVar, networkRequest);
                    if (zIsEmpty) {
                        M5.r rVarA = M5.r.a();
                        int i12 = k.f15694a;
                        rVarA.getClass();
                        connectivityManager.registerDefaultNetworkCallback(hVar);
                    }
                    M5.r rVarA2 = M5.r.a();
                    int i13 = k.f15694a;
                    rVarA2.getClass();
                    if (h.f15680e) {
                        networkCapabilities = h.f15679d;
                    } else {
                        networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                        h.f15679d = networkCapabilities;
                        h.f15680e = true;
                    }
                    if (!h.f15681f && networkRequest.canBeSatisfiedBy(networkCapabilities)) {
                        z10 = true;
                    }
                    cVar.invoke(z10 ? b.a.f15658a : new b.C0167b(7));
                    Unit unit = Unit.f62964a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C c10 = new C(new E(cVar, i10, connectivityManager), 2);
            this.f15663a = 1;
            if (Pj.r.a(tVar, c10, this) == aVar) {
                return aVar;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r.b(obj);
        }
        return Unit.f62964a;
    }
}
