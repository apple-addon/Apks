package p358r8;

import Nj.G;
import O.C1744d;
import android.os.SystemClock;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p020ai.q;
import p020ai.r;
import p042bi.v;
import p129fi.a;
import p150gi.e;
import p150gi.i;
import p308oi.p;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
@e(c = "com.apple.android.music.diagnostics.FpdiHealthProbe$probeKeyAttestation$probe$1", f = "FpdiHealthProbe.kt", l = {}, m = "invokeSuspend")
public final class d extends i implements p<G, Continuation<? super String>, Object> {
    public d() {
        throw null;
    }

    @Override // p150gi.a
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new d(2, continuation);
    }

    @Override // p308oi.p
    public final Object invoke(G g10, Continuation<? super String> continuation) {
        return ((d) create(g10, continuation)).invokeSuspend(Unit.f62964a);
    }

    @Override // p150gi.a
    public final Object invokeSuspend(Object obj) {
        Object objA;
        a aVar = a.COROUTINE_SUSPENDED;
        r.b(obj);
        a.f74842a.getClass();
        try {
            SystemClock.elapsedRealtime();
            h.f74871a.getClass();
            List listB = h.b();
            SystemClock.elapsedRealtime();
            if (listB.isEmpty()) {
                objA = "ok";
            } else {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    FirebaseCrashlytics.getInstance().recordException((Throwable) it.next());
                }
                objA = v.j0(listB, ",", null, null, new C1744d(9), 30);
            }
        } catch (Throwable th2) {
            objA = r.a(th2);
        }
        Throwable thA = q.a(objA);
        if (thA != null) {
            try {
                FirebaseCrashlytics.getInstance().recordException(thA);
                Unit unit = Unit.f62964a;
            } catch (Throwable th3) {
                r.a(th3);
            }
            objA = "threw:".concat(thA.getClass().getSimpleName());
        }
        return (String) objA;
    }
}
