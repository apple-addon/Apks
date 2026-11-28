package Re;

import J3.C1344j;
import android.os.Bundle;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class L1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ I1 f17471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ AtomicReference f17472b;

    @Override // java.lang.Runnable
    public final void run() {
        I1 i10 = this.f17471a;
        Bundle bundleA = i10.d().f18185L.a();
        K2 k2D = C1344j.d(i10.f18141a);
        k4 k4VarB = k2D.B(false);
        boolean zR = k2D.f18141a.f17595g.r(null, I.f17374i1);
        AtomicReference atomicReference = this.f17472b;
        if (!zR) {
            k2D.t(new T2(k2D, atomicReference, k4VarB, bundleA));
            return;
        }
        O2 o10 = new O2();
        o10.f17500a = k2D;
        o10.f17501b = atomicReference;
        o10.f17502c = k4VarB;
        o10.f17503d = bundleA;
        k2D.t(o10);
    }
}
