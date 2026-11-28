package p007a5;

import Nj.C1709l;
import Nj.G;
import Nj.H;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.view.InputEvent;
import com.apple.android.music.library3.W;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.l;
import p020ai.r;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public class j extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MeasurementManager f28771a;

    /* JADX INFO: compiled from: MusicApp */
    @e(c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", f = "MeasurementManagerImplCommon.kt", l = {}, m = "invokeSuspend")
    public static final class a extends i implements p<G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public /* synthetic */ Object f28772a;

        public a(k kVar, Continuation continuation) {
            super(2, continuation);
        }

        @Override // p150gi.a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = j.this.new a(null, continuation);
            aVar.f28772a = obj;
            return aVar;
        }

        @Override // p308oi.p
        public final Object invoke(G g10, Continuation<? super Unit> continuation) {
            ((a) create(g10, continuation)).invokeSuspend(Unit.f62964a);
            throw null;
        }

        @Override // p150gi.a
        public final Object invokeSuspend(Object obj) {
            p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
            r.b(obj);
            throw null;
        }
    }

    public j(MeasurementManager mMeasurementManager) {
        l.g(mMeasurementManager, "mMeasurementManager");
        this.f28771a = mMeasurementManager;
    }

    public static Object f(j jVar, p007a5.a aVar, Continuation<? super Unit> continuation) {
        new C1709l(1, W.c(continuation)).s();
        MeasurementManager measurementManager = jVar.f28771a;
        throw null;
    }

    public static Object g(j jVar, Continuation<? super Integer> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        jVar.f28771a.getMeasurementApiStatus(new i(), new p352r2.e(c1709l));
        Object objR = c1709l.r();
        p129fi.a aVar = p129fi.a.COROUTINE_SUSPENDED;
        return objR;
    }

    public static Object h(j jVar, k kVar, Continuation<? super Unit> continuation) {
        Object objE = H.e(jVar.new a(kVar, null), continuation);
        return objE == p129fi.a.COROUTINE_SUSPENDED ? objE : Unit.f62964a;
    }

    public static Object i(j jVar, Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        jVar.f28771a.registerSource(uri, inputEvent, new i(), new p352r2.e(c1709l));
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public static Object j(j jVar, Uri uri, Continuation<? super Unit> continuation) throws Throwable {
        C1709l c1709l = new C1709l(1, W.c(continuation));
        c1709l.s();
        jVar.f28771a.registerTrigger(uri, new i(), new p352r2.e(c1709l));
        Object objR = c1709l.r();
        return objR == p129fi.a.COROUTINE_SUSPENDED ? objR : Unit.f62964a;
    }

    public static Object l(j jVar, l lVar, Continuation<? super Unit> continuation) {
        new C1709l(1, W.c(continuation)).s();
        MeasurementManager measurementManager = jVar.f28771a;
        throw null;
    }

    public static Object n(j jVar, m mVar, Continuation<? super Unit> continuation) {
        new C1709l(1, W.c(continuation)).s();
        MeasurementManager measurementManager = jVar.f28771a;
        throw null;
    }

    @Override // p007a5.c
    public Object a(Continuation<? super Integer> continuation) {
        return g(this, continuation);
    }

    @Override // p007a5.c
    public Object b(k kVar, Continuation<? super Unit> continuation) {
        return h(this, kVar, continuation);
    }

    @Override // p007a5.c
    public Object c(Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        return i(this, uri, inputEvent, continuation);
    }

    @Override // p007a5.c
    public Object d(Uri uri, Continuation<? super Unit> continuation) {
        return j(this, uri, continuation);
    }

    public Object e(p007a5.a aVar, Continuation<? super Unit> continuation) {
        return f(this, aVar, continuation);
    }

    public Object k(l lVar, Continuation<? super Unit> continuation) {
        return l(this, lVar, continuation);
    }

    public Object m(m mVar, Continuation<? super Unit> continuation) {
        return n(this, mVar, continuation);
    }
}
