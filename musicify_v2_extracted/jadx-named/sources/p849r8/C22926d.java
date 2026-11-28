package p849r8;

import ai.C8540q;
import ai.C8541r;
import android.os.SystemClock;
import bi.C10083v;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import fi.EnumC18475a;
import gi.AbstractC18781i;
import gi.InterfaceC18777e;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p292Nj.InterfaceC4052G;
import p293O.C4203d;
import p803oi.InterfaceC21237p;

/* JADX INFO: renamed from: r8.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@InterfaceC18777e(m24903c = "com.apple.android.music.diagnostics.FpdiHealthProbe$probeKeyAttestation$probe$1", m24904f = "FpdiHealthProbe.kt", m24905l = {}, m24906m = "invokeSuspend")
public final class C22926d extends AbstractC18781i implements InterfaceC21237p<InterfaceC4052G, Continuation<? super String>, Object> {
    public C22926d() {
        throw null;
    }

    @Override // gi.AbstractC18773a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new C22926d(2, continuation);
    }

    @Override // p803oi.InterfaceC21237p
    public final Object invoke(InterfaceC4052G interfaceC4052G, Continuation<? super String> continuation) {
        return ((C22926d) create(interfaceC4052G, continuation)).invokeSuspend(Unit.f64582a);
    }

    @Override // gi.AbstractC18773a
    public final Object invokeSuspend(Object obj) {
        Object objM11033a;
        EnumC18475a enumC18475a = EnumC18475a.COROUTINE_SUSPENDED;
        C8541r.m11034b(obj);
        C22923a.f76564a.getClass();
        try {
            SystemClock.elapsedRealtime();
            C22930h.f76593a.getClass();
            List listM29264b = C22930h.m29264b();
            SystemClock.elapsedRealtime();
            if (listM29264b.isEmpty()) {
                objM11033a = "ok";
            } else {
                Iterator it = listM29264b.iterator();
                while (it.hasNext()) {
                    FirebaseCrashlytics.getInstance().recordException((Throwable) it.next());
                }
                objM11033a = C10083v.m14454j0(listM29264b, ",", null, null, new C4203d(9), 30);
            }
        } catch (Throwable th2) {
            objM11033a = C8541r.m11033a(th2);
        }
        Throwable thM11032a = C8540q.m11032a(objM11033a);
        if (thM11032a != null) {
            try {
                FirebaseCrashlytics.getInstance().recordException(thM11032a);
                Unit unit = Unit.f64582a;
            } catch (Throwable th3) {
                C8541r.m11033a(th3);
            }
            objM11033a = "threw:".concat(thM11032a.getClass().getSimpleName());
        }
        return (String) objM11033a;
    }
}
