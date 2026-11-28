package p544a5;

import ai.C8541r;
import android.adservices.measurement.MeasurementManager;
import android.annotation.SuppressLint;
import android.net.Uri;
import android.view.InputEvent;
import com.apple.android.music.library3.C12957W;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.C19981l;
import p292Nj.C4054H;
import p292Nj.C4111l;
import p292Nj.InterfaceC4052G;
import p803oi.InterfaceC21237p;
import p843r2.C22904e;

/* JADX INFO: renamed from: a5.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"NewApi", "ClassVerificationFailure"})
public class C8418j extends AbstractC8411c {

    /* JADX INFO: renamed from: a */
    public final MeasurementManager f29180a;

    /* JADX INFO: renamed from: a5.j$a */
    /* JADX INFO: compiled from: MusicApp */
    @InterfaceC18777e(m24903c = "androidx.privacysandbox.ads.adservices.measurement.MeasurementManagerImplCommon$registerSource$4", m24904f = "MeasurementManagerImplCommon.kt", m24905l = {}, m24906m = "invokeSuspend")
    public static final class a extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a */
        public /* synthetic */ Object f29181a;

        public a(C8419k c8419k, Continuation continuation) {
            super(2, continuation);
        }

        @Override // gi.AbstractC18773a
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = C8418j.this.new a(null, continuation);
            aVar.f29181a = obj;
            return aVar;
        }

        @Override // p803oi.InterfaceC21237p
        public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super Unit> continuation) {
            ((a) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
            throw null;
        }

        @Override // gi.AbstractC18773a
        public final Object invokeSuspend(Object obj) {
            EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
            C8541r.m11034b(obj);
            throw null;
        }
    }

    public C8418j(MeasurementManager mMeasurementManager) {
        C19981l.m26525g(mMeasurementManager, "mMeasurementManager");
        this.f29180a = mMeasurementManager;
    }

    /* JADX INFO: renamed from: f */
    public static Object m10921f(C8418j c8418j, C8409a c8409a, Continuation<? super Unit> continuation) {
        new C4111l(1, C12957W.m16698c(continuation)).m6245s();
        MeasurementManager measurementManager = c8418j.f29180a;
        throw null;
    }

    /* JADX INFO: renamed from: g */
    public static Object m10922g(C8418j c8418j, Continuation<? super Integer> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c8418j.f29180a.getMeasurementApiStatus(new ExecutorC8417i(), new C22904e(c4111l));
        Object objM6244r = c4111l.m6244r();
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        return objM6244r;
    }

    /* JADX INFO: renamed from: h */
    public static Object m10923h(C8418j c8418j, C8419k c8419k, Continuation<? super Unit> continuation) {
        Object objM6146e = C4054H.m6146e(c8418j.new a(c8419k, null), continuation);
        return objM6146e == EnumC18475a.COROUTINE_SUSPENDED ? objM6146e : Unit.f64582a;
    }

    /* JADX INFO: renamed from: i */
    public static Object m10924i(C8418j c8418j, Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c8418j.f29180a.registerSource(uri, inputEvent, new ExecutorC8417i(), new C22904e(c4111l));
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: j */
    public static Object m10925j(C8418j c8418j, Uri uri, Continuation<? super Unit> continuation) throws Throwable {
        C4111l c4111l = new C4111l(1, C12957W.m16698c(continuation));
        c4111l.m6245s();
        c8418j.f29180a.registerTrigger(uri, new ExecutorC8417i(), new C22904e(c4111l));
        Object objM6244r = c4111l.m6244r();
        return objM6244r == EnumC18475a.COROUTINE_SUSPENDED ? objM6244r : Unit.f64582a;
    }

    /* JADX INFO: renamed from: l */
    public static Object m10926l(C8418j c8418j, C8420l c8420l, Continuation<? super Unit> continuation) {
        new C4111l(1, C12957W.m16698c(continuation)).m6245s();
        MeasurementManager measurementManager = c8418j.f29180a;
        throw null;
    }

    /* JADX INFO: renamed from: n */
    public static Object m10927n(C8418j c8418j, C8421m c8421m, Continuation<? super Unit> continuation) {
        new C4111l(1, C12957W.m16698c(continuation)).m6245s();
        MeasurementManager measurementManager = c8418j.f29180a;
        throw null;
    }

    @Override // p544a5.AbstractC8411c
    /* JADX INFO: renamed from: a */
    public Object mo10911a(Continuation<? super Integer> continuation) {
        return m10922g(this, continuation);
    }

    @Override // p544a5.AbstractC8411c
    /* JADX INFO: renamed from: b */
    public Object mo10912b(C8419k c8419k, Continuation<? super Unit> continuation) {
        return m10923h(this, c8419k, continuation);
    }

    @Override // p544a5.AbstractC8411c
    /* JADX INFO: renamed from: c */
    public Object mo10913c(Uri uri, InputEvent inputEvent, Continuation<? super Unit> continuation) {
        return m10924i(this, uri, inputEvent, continuation);
    }

    @Override // p544a5.AbstractC8411c
    /* JADX INFO: renamed from: d */
    public Object mo10914d(Uri uri, Continuation<? super Unit> continuation) {
        return m10925j(this, uri, continuation);
    }

    /* JADX INFO: renamed from: e */
    public Object m10928e(C8409a c8409a, Continuation<? super Unit> continuation) {
        return m10921f(this, c8409a, continuation);
    }

    /* JADX INFO: renamed from: k */
    public Object m10929k(C8420l c8420l, Continuation<? super Unit> continuation) {
        return m10926l(this, c8420l, continuation);
    }

    /* JADX INFO: renamed from: m */
    public Object m10930m(C8421m c8421m, Continuation<? super Unit> continuation) {
        return m10927n(this, c8421m, continuation);
    }
}
