package p304Oa;

import ai.C8541r;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import bi.C10083v;
import com.apple.android.music.library3.C12947Q0;
import com.apple.android.music.viewmodel.EnumC15618e;
import fi.EnumC18475a;
import gi.AbstractC18775c;
import gi.InterfaceC18777e;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1725p;
import p292Nj.C4054H;
import p292Nj.C4063L0;
import p292Nj.C4087Y;
import p324P9.C4589a;
import p324P9.C4594f;
import p355Qj.C4875l0;
import p355Qj.C4901y0;
import p355Qj.C4903z0;
import p355Qj.InterfaceC4864g;
import p355Qj.InterfaceC4866h;
import p355Qj.InterfaceC4893u0;
import p436Uj.C6877d;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p625ei.InterfaceC18310e;

/* JADX INFO: renamed from: Oa.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C4428e extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public static final C4428e f15080a = new C4428e();

    /* JADX INFO: renamed from: b */
    public static final Set<Network> f15081b;

    /* JADX INFO: renamed from: c */
    public static final C4901y0 f15082c;

    /* JADX INFO: renamed from: d */
    public static final C4875l0 f15083d;

    /* JADX INFO: renamed from: e */
    public static volatile ConnectivityManager f15084e;

    /* JADX INFO: renamed from: Oa.e$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4864g<Boolean> {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ C4875l0 f15085a;

        /* JADX INFO: renamed from: Oa.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26000a<T> implements InterfaceC4866h {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC4866h f15086a;

            /* JADX INFO: renamed from: Oa.e$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: MusicApp */
            @InterfaceC18777e(m24903c = "com.apple.android.music.settings.util.NetworkChangeHandler$special$$inlined$map$1$2", m24904f = "NetworkChangeHandler.kt", m24905l = {50}, m24906m = "emit")
            public static final class C26001a extends AbstractC18775c {

                /* JADX INFO: renamed from: a */
                public /* synthetic */ Object f15087a;

                /* JADX INFO: renamed from: b */
                public int f15088b;

                public C26001a(Continuation continuation) {
                    super(continuation);
                }

                @Override // gi.AbstractC18773a
                public final Object invokeSuspend(Object obj) {
                    this.f15087a = obj;
                    this.f15088b |= Integer.MIN_VALUE;
                    return C26000a.this.emit(null, this);
                }
            }

            public C26000a(InterfaceC4866h interfaceC4866h) {
                this.f15086a = interfaceC4866h;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // p355Qj.InterfaceC4866h
            public final Object emit(Object obj, Continuation continuation) {
                C26001a c26001a;
                if (continuation instanceof C26001a) {
                    c26001a = (C26001a) continuation;
                    int i10 = c26001a.f15088b;
                    if ((i10 & Integer.MIN_VALUE) != 0) {
                        c26001a.f15088b = i10 - Integer.MIN_VALUE;
                    } else {
                        c26001a = new C26001a(continuation);
                    }
                } else {
                    c26001a = new C26001a(continuation);
                }
                Object obj2 = c26001a.f15087a;
                EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
                int i11 = c26001a.f15088b;
                if (i11 == 0) {
                    C8541r.m11034b(obj2);
                    Boolean boolValueOf = Boolean.valueOf(((AbstractC4429f) obj) instanceof AbstractC4429f.a);
                    c26001a.f15088b = 1;
                    if (this.f15086a.emit(boolValueOf, c26001a) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i11 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj2);
                }
                return Unit.f64582a;
            }
        }

        public a(C4875l0 c4875l0) {
            this.f15085a = c4875l0;
        }

        @Override // p355Qj.InterfaceC4864g
        public final Object collect(InterfaceC4866h<? super Boolean> interfaceC4866h, Continuation continuation) {
            Object objCollect = this.f15085a.f16334a.collect(new C26000a(interfaceC4866h), continuation);
            return objCollect == EnumC18475a.COROUTINE_SUSPENDED ? objCollect : Unit.f64582a;
        }
    }

    static {
        C4063L0 c4063l0M2943c = C1725p.m2943c();
        C7858c c7858c = C4087Y.f13770a;
        C6877d c6877dM6142a = C4054H.m6142a(InterfaceC18310e.a.C26213a.m24332c(c4063l0M2943c, ExecutorC7857b.f26834b));
        f15081b = Collections.synchronizedSet(new LinkedHashSet());
        C4901y0 c4901y0M7132a = C4903z0.m7132a(AbstractC4429f.c.f15092a);
        f15082c = c4901y0M7132a;
        f15083d = C12947Q0.m16667E(new a(C12947Q0.m16676f(c4901y0M7132a)), c6877dM6142a, InterfaceC4893u0.a.f16418a, Boolean.FALSE);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC4430g m6748a() {
        ConnectivityManager connectivityManager = f15084e;
        if (connectivityManager == null) {
            return EnumC4430g.UNKNOWN;
        }
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            return EnumC4430g.UNKNOWN;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return EnumC4430g.UNKNOWN;
        }
        if (networkCapabilities.hasTransport(1)) {
            return EnumC4430g.WIFI;
        }
        if (networkCapabilities.hasTransport(0)) {
            return EnumC4430g.CELLULAR;
        }
        return (networkCapabilities.hasTransport(3) || networkCapabilities.hasTransport(8)) ? EnumC4430g.WIRED : EnumC4430g.UNKNOWN;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        C19981l.m26525g(network, "network");
        Set<Network> availableNetworks = f15081b;
        C19981l.m26524f(availableNetworks, "availableNetworks");
        synchronized (availableNetworks) {
            availableNetworks.add(network);
            f15080a.getClass();
            EnumC4430g enumC4430gM6748a = m6748a();
            C4901y0 c4901y0 = f15082c;
            AbstractC4429f.a aVar = new AbstractC4429f.a(enumC4430gM6748a);
            c4901y0.getClass();
            c4901y0.m7131j(null, aVar);
            C10083v.m14454j0(availableNetworks, null, null, null, null, 63);
            C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE, null));
            Unit unit = Unit.f64582a;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        C19981l.m26525g(network, "network");
        Set<Network> availableNetworks = f15081b;
        C19981l.m26524f(availableNetworks, "availableNetworks");
        synchronized (availableNetworks) {
            try {
                availableNetworks.remove(network);
                C10083v.m14454j0(availableNetworks, null, null, null, null, 63);
                network.toString();
                if (availableNetworks.isEmpty()) {
                    f15080a.getClass();
                    f15082c.setValue(AbstractC4429f.b.f15091a);
                    C4594f.m6896a(new C4589a(EnumC15618e.NETWORK_AVAILABILITY_CHANGE, null));
                }
                Unit unit = Unit.f64582a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
