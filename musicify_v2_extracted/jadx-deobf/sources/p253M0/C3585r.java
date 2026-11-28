package p253M0;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p066D0.AbstractC0733c;
import p066D0.C0738h;
import p803oi.InterfaceC21233l;

/* JADX INFO: renamed from: M0.r */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3585r {

    /* JADX INFO: renamed from: a */
    public static final Object f12061a = new Object();

    /* JADX INFO: renamed from: a */
    public static final void m5556a(int i10, int i11) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException("index (" + i10 + ") is out of bound of [0, " + i11 + ')');
        }
    }

    /* JADX INFO: renamed from: b */
    public static final <T> boolean m5557b(C3589v<T> c3589v, int i10, AbstractC0733c abstractC0733c, boolean z10) {
        boolean z11;
        synchronized (f12061a) {
            try {
                int i11 = c3589v.f12093d;
                if (i11 == i10) {
                    c3589v.f12092c = abstractC0733c;
                    z11 = true;
                    if (z10) {
                        c3589v.f12094e++;
                    }
                    c3589v.f12093d = i11 + 1;
                } else {
                    z11 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    /* JADX INFO: renamed from: c */
    public static final <T> C3589v<T> m5558c(C3584q<T> c3584q) {
        C3589v c3589v = c3584q.f12060a;
        C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.<get-readable>>");
        return (C3589v) C3581n.m5547t(c3589v, c3584q);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> int m5559d(C3584q<T> c3584q) {
        C3589v c3589v = c3584q.f12060a;
        C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
        return ((C3589v) C3581n.m5535h(c3589v)).f12094e;
    }

    /* JADX INFO: renamed from: e */
    public static final <T> boolean m5560e(C3584q<T> c3584q, InterfaceC21233l<? super List<T>, Boolean> interfaceC21233l) {
        int i10;
        AbstractC0733c abstractC0733c;
        Boolean boolInvoke;
        AbstractC3574g abstractC3574gM5537j;
        boolean zM5557b;
        do {
            synchronized (f12061a) {
                C3589v c3589v = c3584q.f12060a;
                C19981l.m26523e(c3589v, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.withCurrent>");
                C3589v c3589v2 = (C3589v) C3581n.m5535h(c3589v);
                i10 = c3589v2.f12093d;
                abstractC0733c = c3589v2.f12092c;
                Unit unit = Unit.f64582a;
            }
            C19981l.m26522d(abstractC0733c);
            C0738h c0738hMo1302q = abstractC0733c.mo1302q();
            boolInvoke = interfaceC21233l.invoke(c0738hMo1302q);
            AbstractC0733c abstractC0733cM1341f = c0738hMo1302q.m1341f();
            if (C19981l.m26521c(abstractC0733cM1341f, abstractC0733c)) {
                break;
            }
            C3589v c3589v3 = c3584q.f12060a;
            C19981l.m26523e(c3589v3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateListKt.writable>");
            synchronized (C3581n.f12048c) {
                abstractC3574gM5537j = C3581n.m5537j();
                zM5557b = m5557b((C3589v) C3581n.m5550w(c3589v3, c3584q, abstractC3574gM5537j), i10, abstractC0733cM1341f, true);
            }
            C3581n.m5541n(abstractC3574gM5537j, c3584q);
        } while (!zM5557b);
        return boolInvoke.booleanValue();
    }
}
