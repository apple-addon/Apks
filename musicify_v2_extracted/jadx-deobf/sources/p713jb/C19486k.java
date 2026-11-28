package p713jb;

import ai.C8541r;
import android.net.ConnectivityManager;
import android.net.Network;
import com.apple.android.music.playback.C13449BR;
import com.apple.android.music.storeapi.model.BagConfig;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import lb.C20307b;
import p067D1.C0767v;
import p292Nj.C4054H;
import p292Nj.C4087Y;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p496Xj.C7858c;
import p496Xj.ExecutorC7857b;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: jb.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C19486k extends ConnectivityManager.NetworkCallback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ConnectivityManager f62647a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C19485j f62648b;

    /* JADX INFO: renamed from: jb.k$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "com.apple.android.music.storeapi.BagOperationCoordinator$retryBagFetchWhenNetworkAvailable$1$onAvailable$1", m24904f = "BagOperationCoordinator.kt", m24905l = {C13449BR.isInitialized}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f62649a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C19485j f62650b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C19485j c19485j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f62650b = c19485j;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f62650b, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f62649a;
            C19485j c19485j = this.f62650b;
            try {
                if (i10 == 0) {
                    C8541r.m11034b(obj);
                    C20307b.a aVar = C20307b.a.IgnoresCache;
                    this.f62649a = 1;
                    if (c19485j.m25840a(aVar, C19485j.a.f62646V2, this) == enumC18475a) {
                        return enumC18475a;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8541r.m11034b(obj);
                }
            } catch (Exception e10) {
                e10.getMessage();
            }
            return Unit.f64582a;
        }
    }

    public C19486k(ConnectivityManager connectivityManager, C19485j c19485j) {
        this.f62647a = connectivityManager;
        this.f62648b = c19485j;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        C19981l.m26525g(network, "network");
        this.f62647a.unregisterNetworkCallback(this);
        BagConfig bagConfigLastBagConfig = C0767v.m1394e().m26792d().lastBagConfig();
        C19485j c19485j = this.f62648b;
        if (bagConfigLastBagConfig != null) {
            return;
        }
        C7858c c7858c = C4087Y.f13770a;
        C4101g.m6221c(C4054H.m6142a(ExecutorC7857b.f26834b), null, null, new a(c19485j, null), 3);
    }
}
