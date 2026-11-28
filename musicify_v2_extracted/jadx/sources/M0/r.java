package M0;

import java.util.List;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f11921a = new Object();

    public static final void a(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }

    public static final <T> boolean b(v<T> vVar, int i10, D0.c cVar, boolean z10) {
        boolean z11;
        synchronized (f11921a) {
            try {
                int i11 = vVar.f11952d;
                if (i11 == i10) {
                    vVar.f11951c = cVar;
                    z11 = true;
                    if (z10) {
                        vVar.f11953e++;
                    }
                    vVar.f11952d = i11 + 1;
                } else {
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    public static final <T> v<T> c(q<T> qVar) {
        v vVar = qVar.f11920a;
        kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (v) n.t(vVar, qVar);
    }

    public static final <T> int d(q<T> qVar) {
        v vVar = qVar.f11920a;
        kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((v) n.h(vVar)).f11953e;
    }

    public static final <T> boolean e(q<T> qVar, p308oi.l<? super List<T>, Boolean> lVar) {
        int i10;
        D0.c cVar;
        Boolean boolInvoke;
        g gVarJ;
        boolean zB;
        do {
            synchronized (f11921a) {
                v vVar = qVar.f11920a;
                kotlin.jvm.internal.l.e(vVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                v vVar2 = (v) n.h(vVar);
                i10 = vVar2.f11952d;
                cVar = vVar2.f11951c;
                Unit unit = Unit.f62964a;
            }
            kotlin.jvm.internal.l.d(cVar);
            D0.h hVarQ = cVar.q();
            boolInvoke = lVar.invoke(hVarQ);
            D0.c cVarF = hVarQ.f();
            if (kotlin.jvm.internal.l.c(cVarF, cVar)) {
                break;
            }
            v vVar3 = qVar.f11920a;
            kotlin.jvm.internal.l.e(vVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (n.f11908c) {
                gVarJ = n.j();
                zB = b((v) n.w(vVar3, qVar, gVarJ), i10, cVarF, true);
            }
            n.n(gVarJ, qVar);
        } while (!zB);
        return boolInvoke.booleanValue();
    }
}
