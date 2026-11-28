package H;

import I.C1276z;
import I.InterfaceC1274y;
import android.view.ViewConfiguration;
import p312p1.C5675o0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f5788a = ViewConfiguration.getScrollFriction();

    public static final InterfaceC1274y a(InterfaceC6988n interfaceC6988n) {
        O1.c cVar = (O1.c) interfaceC6988n.y(C5675o0.f67966h);
        boolean zD = interfaceC6988n.d(cVar.getDensity());
        Object objA = interfaceC6988n.A();
        if (zD || objA == InterfaceC6988n.a.f86081a) {
            objA = new C1276z(new d1(cVar));
            interfaceC6988n.t(objA);
        }
        return (InterfaceC1274y) objA;
    }
}
