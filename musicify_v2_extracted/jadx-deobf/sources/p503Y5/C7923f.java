package p503Y5;

import android.content.Context;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import p118F9.C1364j;
import p196J4.C2802w1;
import p438V0.InterfaceC6969O;
import p483X5.InterfaceC7668g;
import p518Z0.AbstractC8041c;
import p559b1.C9743d;
import p688i6.C19102g;
import p708j6.C19318d;
import p757m1.InterfaceC20527k;
import p762m6.InterfaceC20581d;
import p803oi.InterfaceC21233l;
import p808p1.C21392H0;
import p984z0.InterfaceC25604n;

/* JADX INFO: renamed from: Y5.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7923f {

    /* JADX INFO: renamed from: a */
    public static final a f27110a = new a();

    /* JADX INFO: renamed from: Y5.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC20581d {
    }

    /* JADX INFO: renamed from: a */
    public static final C7919b m10389a(Object obj, InterfaceC7668g interfaceC7668g, InterfaceC21233l interfaceC21233l, InterfaceC21233l interfaceC21233l2, InterfaceC20527k interfaceC20527k, int i10, InterfaceC25604n interfaceC25604n) {
        C19102g c19102g;
        interfaceC25604n.mo31836z(1645646697);
        interfaceC25604n.mo31836z(952940650);
        C19318d c19318d = C7940w.f27152b;
        interfaceC25604n.mo31836z(1087186730);
        boolean z10 = obj instanceof C19102g;
        Object obj2 = InterfaceC25604n.a.f87992a;
        if (z10) {
            c19102g = (C19102g) obj;
            interfaceC25604n.mo31808N();
        } else {
            Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
            interfaceC25604n.mo31836z(375474364);
            boolean zMo31809O = interfaceC25604n.mo31809O(context) | interfaceC25604n.mo31809O(obj);
            Object objMo31795A = interfaceC25604n.mo31795A();
            if (zMo31809O || objMo31795A == obj2) {
                C19102g.a aVar = new C19102g.a(context);
                aVar.f61181c = obj;
                objMo31795A = aVar.m25311a();
                interfaceC25604n.mo31830t(objMo31795A);
            }
            c19102g = (C19102g) objMo31795A;
            interfaceC25604n.mo31808N();
            interfaceC25604n.mo31808N();
        }
        Object obj3 = c19102g.f61154b;
        if (obj3 instanceof C19102g.a) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        }
        if (obj3 instanceof InterfaceC6969O) {
            m10390b("ImageBitmap");
            throw null;
        }
        if (obj3 instanceof C9743d) {
            m10390b("ImageVector");
            throw null;
        }
        if (obj3 instanceof AbstractC8041c) {
            m10390b("Painter");
            throw null;
        }
        if (c19102g.f61155c != null) {
            throw new IllegalArgumentException("request.target must be null.");
        }
        interfaceC25604n.mo31836z(294038899);
        Object objMo31795A2 = interfaceC25604n.mo31795A();
        if (objMo31795A2 == obj2) {
            objMo31795A2 = new C7919b(c19102g, interfaceC7668g);
            interfaceC25604n.mo31830t(objMo31795A2);
        }
        C7919b c7919b = (C7919b) objMo31795A2;
        interfaceC25604n.mo31808N();
        c7919b.f27088y = interfaceC21233l;
        c7919b.f27074H = interfaceC21233l2;
        c7919b.f27075L = interfaceC20527k;
        c7919b.f27076M = i10;
        c7919b.f27077Q = ((Boolean) interfaceC25604n.mo31835y(C21392H0.f69487a)).booleanValue();
        c7919b.f27080V.setValue(interfaceC7668g);
        c7919b.f27079U.setValue(c19102g);
        c7919b.mo1182d();
        interfaceC25604n.mo31808N();
        interfaceC25604n.mo31808N();
        return c7919b;
    }

    /* JADX INFO: renamed from: b */
    public static void m10390b(String str) {
        throw new IllegalArgumentException(C2802w1.m4655d("Unsupported type: ", str, ". ", C1364j.m2297c("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
