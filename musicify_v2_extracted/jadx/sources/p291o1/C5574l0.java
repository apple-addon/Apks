package p291o1;

import O0.i;
import kotlin.Unit;
import p308oi.a;

/* JADX INFO: renamed from: o1.l0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C5574l0 {
    public static final <T extends i.c & InterfaceC5572k0> void a(T t9, a<Unit> aVar) {
        C5576m0 c5576m0 = t9.f14373g;
        if (c5576m0 == null) {
            c5576m0 = new C5576m0(t9);
            t9.f14373g = c5576m0;
        }
        A0 snapshotObserver = C5571k.h(t9).getSnapshotObserver();
        snapshotObserver.f66444a.c(c5576m0, C5576m0.f66783b, aVar);
    }
}
