package Y5;

import J4.C1480w1;
import V0.O;
import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import p252m1.InterfaceC5453k;
import p312p1.H0;
import p506z0.InterfaceC6988n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26747a = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements p257m6.d {
    }

    public static final b a(Object obj, X5.g gVar, p308oi.l lVar, p308oi.l lVar2, InterfaceC5453k interfaceC5453k, int i10, InterfaceC6988n interfaceC6988n) {
        p178i6.g gVar2;
        interfaceC6988n.z(1645646697);
        interfaceC6988n.z(952940650);
        p198j6.d dVar = w.f26788b;
        interfaceC6988n.z(1087186730);
        boolean z10 = obj instanceof p178i6.g;
        Object obj2 = InterfaceC6988n.a.f86081a;
        if (z10) {
            gVar2 = (p178i6.g) obj;
            interfaceC6988n.N();
        } else {
            Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
            interfaceC6988n.z(375474364);
            boolean zO = interfaceC6988n.O(context) | interfaceC6988n.O(obj);
            Object objA = interfaceC6988n.A();
            if (zO || objA == obj2) {
                i6.g.a aVar = new i6.g.a(context);
                aVar.f59616c = obj;
                objA = aVar.a();
                interfaceC6988n.t(objA);
            }
            gVar2 = (p178i6.g) objA;
            interfaceC6988n.N();
            interfaceC6988n.N();
        }
        Object obj3 = gVar2.f59591b;
        if (obj3 instanceof i6.g.a) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj3 instanceof O) {
            b("ImageBitmap");
            throw null;
        }
        if (obj3 instanceof p025b1.d) {
            b("ImageVector");
            throw null;
        }
        if (obj3 instanceof Z0.c) {
            b("Painter");
            throw null;
        }
        if (gVar2.f59592c != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
        interfaceC6988n.z(294038899);
        Object objA2 = interfaceC6988n.A();
        if (objA2 == obj2) {
            objA2 = new b(gVar2, gVar);
            interfaceC6988n.t(objA2);
        }
        b bVar = (b) objA2;
        interfaceC6988n.N();
        bVar.f26725y = lVar;
        bVar.f26712H = lVar2;
        bVar.f26713L = interfaceC5453k;
        bVar.f26714M = i10;
        bVar.f26715Q = ((Boolean) interfaceC6988n.y(H0.f67803a)).booleanValue();
        bVar.f26718V.setValue(gVar);
        bVar.f26717U.setValue(gVar2);
        bVar.d();
        interfaceC6988n.N();
        interfaceC6988n.N();
        return bVar;
    }

    public static void b(String str) {
        throw new IllegalArgumentException(C1480w1.d("Unsupported type: ", str, ". ", F9.j.c("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
