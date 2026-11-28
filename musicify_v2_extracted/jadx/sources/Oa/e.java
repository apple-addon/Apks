package Oa;

import Gj.p;
import Nj.H;
import Nj.L0;
import Nj.Y;
import Qj.InterfaceC1832g;
import Qj.InterfaceC1833h;
import Qj.l0;
import Qj.u0;
import Qj.y0;
import Qj.z0;
import Uj.C2505d;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import com.apple.android.music.library3.Q0;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.r;
import p042bi.v;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class e extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f14891a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<Network> f14892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final y0 f14893c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l0 f14894d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile ConnectivityManager f14895e;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC1832g<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l0 f14896a;

        /* JADX INFO: renamed from: Oa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0151a<T> implements InterfaceC1833h {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ InterfaceC1833h f14897a;

            /* JADX INFO: renamed from: Oa.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @p150gi.e(c = "com.apple.android.music.settings.util.NetworkChangeHandler$special$$inlined$map$1$2", f = "NetworkChangeHandler.kt", l = {50}, m = "emit")
            public static final class C0152a extends p150gi.c {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                public /* synthetic */ Object f14898a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                public int f14899b;

                public C0152a(Continuation continuation) {
                    super(continuation);
                }

                @Override // p150gi.a
                public final Object invokeSuspend(Object obj) {
                    this.f14898a = obj;
                    this.f14899b |= Integer.MIN_VALUE;
                    return C0151a.this.emit(null, this);
                }
            }

            public C0151a(InterfaceC1833h interfaceC1833h) {
                this.f14897a = interfaceC1833h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // Qj.InterfaceC1833h
            public final Object emit(Object obj, Continuation continuation) {
                C0152a c0152a;
                if (continuation instanceof C0152a) {
                    c0152a = (C0152a) continuation;
                    int i10 = c0152a.f14899b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c0152a.f14899b = i10 - Integer.MIN_VALUE;
                    } else {
                        c0152a = new C0152a(continuation);
                    }
                } else {
                    c0152a = new C0152a(continuation);
                }
                Object obj2 = c0152a.f14898a;
                p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
                int i11 = c0152a.f14899b;
                if (i11 == 0) {
                    r.b(obj2);
                    Boolean boolValueOf = Boolean.valueOf(((f) obj) instanceof f.a);
                    c0152a.f14899b = 1;
                    if (this.f14897a.emit(boolValueOf, c0152a) == aVar) {
                        return aVar;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r.b(obj2);
                }
                return Unit.f62964a;
            }
        }

        public a(l0 l0Var) {
            this.f14896a = l0Var;
        }

        @Override // Qj.InterfaceC1832g
        public final Object collect(InterfaceC1833h<? super Boolean> interfaceC1833h, Continuation continuation) {
            Object objCollect = this.f14896a.f16135a.collect(new C0151a(interfaceC1833h), continuation);
            return objCollect == p129fi.a.COROUTINE_SUSPENDED ? objCollect : Unit.f62964a;
        }
    }

    static {
        L0 l0C = p.c();
        Xj.c cVar = Y.f13596a;
        C2505d c2505dA = H.a(ei.e.a.C0675a.c(l0C, Xj.b.f26480b));
        f14892b = Collections.synchronizedSet(new LinkedHashSet());
        y0 y0VarA = z0.a(f.c.f14903a);
        f14893c = y0VarA;
        f14894d = Q0.E(new a(Q0.f(y0VarA)), c2505dA, u0.a.f16218a, Boolean.FALSE);
    }

    public static g a() {
        ConnectivityManager connectivityManager = f14895e;
        if (connectivityManager == null) {
            return g.UNKNOWN;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return g.UNKNOWN;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return g.UNKNOWN;
        }
        if (networkCapabilities.hasTransport(1)) {
            return g.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return g.CELLULAR;
        }
        return (networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(8)) ? g.WIRED : g.UNKNOWN;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        kotlin.jvm.internal.l.g(network, "network");
        Set<Network> availableNetworks = f14892b;
        kotlin.jvm.internal.l.f(availableNetworks, "availableNetworks");
        synchronized (availableNetworks) {
            availableNetworks.add(network);
            f14891a.getClass();
            g gVarA = a();
            y0 y0Var = f14893c;
            f.a aVar = new f.a(gVarA);
            y0Var.getClass();
            y0Var.j(null, aVar);
            v.j0(availableNetworks, null, null, null, null, 63);
            P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE, null));
            Unit unit = Unit.f62964a;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        kotlin.jvm.internal.l.g(network, "network");
        Set<Network> availableNetworks = f14892b;
        kotlin.jvm.internal.l.f(availableNetworks, "availableNetworks");
        synchronized (availableNetworks) {
            try {
                availableNetworks.remove(network);
                v.j0(availableNetworks, null, null, null, null, 63);
                network.toString();
                if (availableNetworks.isEmpty()) {
                    f14891a.getClass();
                    f14893c.setValue(f.b.f14902a);
                    P9.f.a(new P9.a(com.apple.android.music.viewmodel.e.NETWORK_AVAILABILITY_CHANGE, null));
                }
                Unit unit = Unit.f62964a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
