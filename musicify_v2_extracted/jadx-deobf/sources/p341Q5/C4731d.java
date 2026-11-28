package p341Q5;

import ai.C8541r;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkRequest;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p064Ck.C0655C;
import p064Ck.C0657E;
import p258M5.AbstractC3639r;
import p258M5.C3626e;
import p292Nj.C4075S;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p334Pj.C4692r;
import p334Pj.InterfaceC4694t;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: Q5.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1", m24904f = "WorkConstraintsTracker.kt", m24905l = {C13449BR.horizontalMargin}, m24906m = "invokeSuspend")
public final class C4731d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4694t<? super AbstractC4729b>, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: a */
    public int f15859a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object f15860b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C3626e f15861c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C4732e f15862d;

    /* JADX INFO: renamed from: Q5.d$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.work.impl.constraints.NetworkRequestConstraintController$track$1$timeoutJob$1", m24904f = "WorkConstraintsTracker.kt", m24905l = {C13449BR.fullName}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public int f15863a;

        /* JADX INFO: renamed from: b */
        public final /* synthetic */ C4732e f15864b;

        /* JADX INFO: renamed from: c */
        public final /* synthetic */ InterfaceC4694t<AbstractC4729b> f15865c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(C4732e c4732e, InterfaceC4694t<? super AbstractC4729b> interfaceC4694t, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f15864b = c4732e;
            this.f15865c = interfaceC4694t;
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f15864b, this.f15865c, continuation);
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            int i10 = this.f15863a;
            C4732e c4732e = this.f15864b;
            if (i10 == 0) {
                C8541r.m11034b(obj);
                c4732e.getClass();
                this.f15863a = 1;
                if (C4075S.m6178b(1000L, this) == enumC18475a) {
                    return enumC18475a;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                C8541r.m11034b(obj);
            }
            AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
            int i11 = C4738k.f15890a;
            c4732e.getClass();
            abstractC3639rM5643a.getClass();
            this.f15865c.mo6950e(new AbstractC4729b.b(7));
            return Unit.f64582a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4731d(C3626e c3626e, C4732e c4732e, Continuation<? super C4731d> continuation) {
        super(2, continuation);
        this.f15861c = c3626e;
        this.f15862d = c4732e;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        C4731d c4731d = new C4731d(this.f15861c, this.f15862d, continuation);
        c4731d.f15860b = obj;
        return c4731d;
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4694t<? super AbstractC4729b> interfaceC4694t, Continuation<? super Unit> continuation) {
        return ((C4731d) create(interfaceC4694t, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        NetworkCapabilities networkCapabilities;
        boolean z10 = false;
        int i10 = 1;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        int i11 = this.f15859a;
        if (i11 == 0) {
            C8541r.m11034b(obj);
            InterfaceC4694t interfaceC4694t = (InterfaceC4694t) this.f15860b;
            NetworkRequest networkRequest = this.f15861c.f12408b.f34621a;
            if (networkRequest == null) {
                interfaceC4694t.mo6984j().mo6941H(null);
                return Unit.f64582a;
            }
            C4730c c4730c = new C4730c(C4101g.m6221c(interfaceC4694t, null, null, new a(this.f15862d, interfaceC4694t, null), 3), 0, interfaceC4694t);
            C4735h c4735h = C4735h.f15872a;
            ConnectivityManager connectivityManager = this.f15862d.f15866a;
            c4735h.getClass();
            synchronized (C4735h.f15873b) {
                try {
                    LinkedHashMap linkedHashMap = C4735h.f15874c;
                    boolean zIsEmpty = linkedHashMap.isEmpty();
                    linkedHashMap.put(c4730c, networkRequest);
                    if (zIsEmpty) {
                        AbstractC3639r abstractC3639rM5643a = AbstractC3639r.m5643a();
                        int i12 = C4738k.f15890a;
                        abstractC3639rM5643a.getClass();
                        connectivityManager.registerDefaultNetworkCallback(c4735h);
                    }
                    AbstractC3639r abstractC3639rM5643a2 = AbstractC3639r.m5643a();
                    int i13 = C4738k.f15890a;
                    abstractC3639rM5643a2.getClass();
                    if (C4735h.f15876e) {
                        networkCapabilities = C4735h.f15875d;
                    } else {
                        networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                        C4735h.f15875d = networkCapabilities;
                        C4735h.f15876e = true;
                    }
                    if (!C4735h.f15877f && networkRequest.canBeSatisfiedBy(networkCapabilities)) {
                        z10 = true;
                    }
                    c4730c.invoke(z10 ? AbstractC4729b.a.f15854a : new AbstractC4729b.b(7));
                    Unit unit = Unit.f64582a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            C0655C c0655c = new C0655C(new C0657E(c4730c, i10, connectivityManager), 2);
            this.f15859a = 1;
            if (C4692r.m6982a(interfaceC4694t, c0655c, this) == enumC18475a) {
                return enumC18475a;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
        }
        return Unit.f64582a;
    }
}
