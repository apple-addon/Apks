package p279N5;

import ai.C8541r;
import android.os.Build;
import androidx.work.AbstractC9554c;
import androidx.work.impl.utils.C9574r;
import androidx.work.impl.utils.C9575s;
import androidx.work.impl.utils.C9577u;
import com.apple.android.music.playback.C13449BR;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p106Ei.C1118N;
import p258M5.AbstractC3639r;
import p292Nj.C4101g;
import p292Nj.InterfaceC4052G;
import p424U5.C6665z;
import p443V5.C7046c;
import p533Zf.InterfaceFutureC8297q;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: N5.n0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC18777e(m24903c = "androidx.work.impl.WorkerWrapper$runWorker$result$1", m24904f = "WorkerWrapper.kt", m24905l = {C13449BR.negativeOptionDrawable, C13449BR.onClickListener}, m24906m = "invokeSuspend")
public final class C3898n0 extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super AbstractC9554c.a>, Object> {

    /* JADX INFO: renamed from: a */
    public int f13256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C3890j0 f13257b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ AbstractC9554c f13258c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C9577u f13259d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3898n0(C3890j0 c3890j0, AbstractC9554c abstractC9554c, C9577u c9577u, Continuation continuation) {
        super(2, continuation);
        this.f13257b = c3890j0;
        this.f13258c = abstractC9554c;
        this.f13259d = c9577u;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C3898n0(this.f13257b, this.f13258c, this.f13259d, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super AbstractC9554c.a> continuation) {
        return ((C3898n0) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objM6224f;
        Object obj2 = EnumC18475a.COROUTINE_SUSPENDED;
        int i10 = this.f13256a;
        C3890j0 c3890j0 = this.f13257b;
        AbstractC9554c abstractC9554c = this.f13258c;
        if (i10 == 0) {
            C8541r.m11034b(obj);
            C6665z c6665z = c3890j0.f13215a;
            C7046c c7046c = c3890j0.f13219e;
            this.f13256a = 1;
            int i11 = C9575s.f34644a;
            if (!c6665z.f22468q || Build.VERSION.SDK_INT >= 31) {
                objM6224f = Unit.f64582a;
            } else {
                C7046c.a aVar = c7046c.f23806d;
                C19981l.m26524f(aVar, "getMainThreadExecutor(...)");
                objM6224f = C4101g.m6224f(C1118N.m1831d(aVar), new C9574r(abstractC9554c, c6665z, this.f13259d, c3890j0.f13216b, null), this);
                if (objM6224f != obj2) {
                    objM6224f = Unit.f64582a;
                }
            }
            if (objM6224f != obj2) {
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            C8541r.m11034b(obj);
            return obj;
        }
        C8541r.m11034b(obj);
        int i12 = C3902p0.f13275a;
        AbstractC3639r.m5643a().getClass();
        InterfaceFutureC8297q<AbstractC9554c.a> interfaceFutureC8297qStartWork = abstractC9554c.startWork();
        C19981l.m26524f(interfaceFutureC8297qStartWork, "startWork(...)");
        this.f13256a = 2;
        Object objM5978a = C3902p0.m5978a(interfaceFutureC8297qStartWork, abstractC9554c, this);
        return objM5978a == obj2 ? obj2 : objM5978a;
    }
}
