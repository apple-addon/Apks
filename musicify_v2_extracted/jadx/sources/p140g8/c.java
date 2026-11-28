package p140g8;

import C4.f;
import D1.b;
import D1.n;
import D1.p;
import K1.a;
import K1.i;
import O.C1777u;
import V0.e0;
import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.l;
import p042bi.o;
import p042bi.s;
import p042bi.v;
import p042bi.x;
import p506z0.InterfaceC6988n;
import p507z1.C7015c;
import p507z1.C7026n;
import p507z1.L;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final int a(L l) {
        p pVar = l.f86283c;
        p pVar2 = p.f2515b;
        boolean zC = l.c(pVar, p.f2519f);
        n nVar = l.f86284d;
        boolean z10 = nVar != null && nVar.f2513a == 1;
        if (zC && z10) {
            return 3;
        }
        if (zC) {
            return 1;
        }
        return z10 ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final C7015c b(String html, a aVar, InterfaceC6988n interfaceC6988n) {
        l.g(html, "html");
        interfaceC6988n.P(-205184065);
        Context context = (Context) interfaceC6988n.y(AndroidCompositionLocals_androidKt.f29972b);
        f.j(null, interfaceC6988n);
        interfaceC6988n.P(-39453527);
        boolean zO = interfaceC6988n.O(html) | interfaceC6988n.O(aVar) | interfaceC6988n.O(null) | interfaceC6988n.c(false);
        Object objA = interfaceC6988n.A();
        if (zO || objA == InterfaceC6988n.a.f86081a) {
            int i10 = C7015c.f86345e;
            C7015c c7015cA = C7026n.a(html, null, 6).a(new C1777u(5));
            Iterable iterable = c7015cA.f86348c;
            if (iterable == null) {
                iterable = x.f36258a;
            }
            ArrayList<C7015c.d> arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (a((L) ((C7015c.d) obj).f86357a) != 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                e eVar = new e(aVar, context);
                ArrayList arrayList2 = new ArrayList();
                for (C7015c.d dVar : arrayList) {
                    s.D(o.t(Integer.valueOf(dVar.f86358b), Integer.valueOf(dVar.f86359c)), arrayList2);
                }
                List listD0 = v.D0(v.U(arrayList2));
                C7015c.b bVar = new C7015c.b(c7015cA);
                Iterator it = listD0.iterator();
                if (it.hasNext()) {
                    ArrayList arrayList3 = new ArrayList();
                    Object next = it.next();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        int iIntValue = ((Number) next2).intValue();
                        int iIntValue2 = ((Number) next).intValue();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            C7015c.d dVar2 = (C7015c.d) obj2;
                            if (dVar2.f86358b <= iIntValue2 && iIntValue <= dVar2.f86359c) {
                                arrayList4.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList4.iterator();
                        int iA = 0;
                        while (it2.hasNext()) {
                            iA |= a((L) ((C7015c.d) it2.next()).f86357a);
                        }
                        if (iA != 0) {
                            Typeface typefaceCreate = (iA & 1) != 0 ? (Typeface) eVar.f58673b.getValue() : eVar.f58672a;
                            if ((iA & 2) != 0) {
                                typefaceCreate = Typeface.create(typefaceCreate, 2);
                                l.f(typefaceCreate, "create(...)");
                            }
                            bVar.a(new L(0L, 0L, (p) null, (n) null, (D1.o) null, b.b(typefaceCreate), (String) null, 0L, (a) null, (K1.l) null, (G1.c) null, 0L, (i) null, (e0) null, 65503), iIntValue2, iIntValue);
                        }
                        arrayList3.add(Unit.f62964a);
                        next = next2;
                    }
                }
                c7015cA = bVar.i();
            }
            objA = c7015cA;
            interfaceC6988n.t(objA);
        }
        C7015c c7015c = (C7015c) objA;
        interfaceC6988n.J();
        interfaceC6988n.J();
        return c7015c;
    }
}
