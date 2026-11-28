package p656g8;

import android.content.Context;
import android.graphics.Typeface;
import androidx.compose.p555ui.platform.AndroidCompositionLocals_androidKt;
import bi.C10076o;
import bi.C10080s;
import bi.C10083v;
import bi.C10085x;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p048C4.C0558f;
import p067D1.C0747b;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p131G1.C1483c;
import p214K1.C3069a;
import p214K1.C3077i;
import p214K1.C3080l;
import p293O.C4254u;
import p438V0.C6989e0;
import p984z0.InterfaceC25604n;
import p985z1.C25654L;
import p985z1.C25672c;
import p985z1.C25683n;

/* JADX INFO: renamed from: g8.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C18690c {
    /* JADX INFO: renamed from: a */
    public static final int m24824a(C25654L c25654l) {
        C0761p c0761p = c25654l.f88200c;
        C0761p c0761p2 = C0761p.f2514b;
        boolean zM26521c = C19981l.m26521c(c0761p, C0761p.f2518f);
        C0759n c0759n = c25654l.f88201d;
        boolean z10 = c0759n != null && c0759n.f2512a == 1;
        if (zM26521c && z10) {
            return 3;
        }
        if (zM26521c) {
            return 1;
        }
        return z10 ? 2 : 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static final C25672c m24825b(String html, C18688a c18688a, InterfaceC25604n interfaceC25604n) {
        C19981l.m26525g(html, "html");
        interfaceC25604n.mo31810P(-205184065);
        Context context = (Context) interfaceC25604n.mo31835y(AndroidCompositionLocals_androidKt.f30409b);
        C0558f.m1095j(null, interfaceC25604n);
        interfaceC25604n.mo31810P(-39453527);
        boolean zMo31809O = interfaceC25604n.mo31809O(html) | interfaceC25604n.mo31809O(c18688a) | interfaceC25604n.mo31809O(null) | interfaceC25604n.mo31813c(false);
        Object objMo31795A = interfaceC25604n.mo31795A();
        if (zMo31809O || objMo31795A == InterfaceC25604n.a.f87992a) {
            int i10 = C25672c.f88263e;
            C25672c c25672cM32012a = C25683n.m32031a(html, null, 6).m32012a(new C4254u(5));
            Iterable iterable = c25672cM32012a.f88266c;
            if (iterable == null) {
                iterable = C10085x.f36819a;
            }
            ArrayList<C25672c.d> arrayList = new ArrayList();
            for (Object obj : iterable) {
                if (m24824a((C25654L) ((C25672c.d) obj).f88275a) != 0) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                C18692e c18692e = new C18692e(c18688a, context);
                ArrayList arrayList2 = new ArrayList();
                for (C25672c.d dVar : arrayList) {
                    C10080s.m14400D(C10076o.m14390t(Integer.valueOf(dVar.f88276b), Integer.valueOf(dVar.f88277c)), arrayList2);
                }
                List listM14417D0 = C10083v.m14417D0(C10083v.m14438U(arrayList2));
                C25672c.b bVar = new C25672c.b(c25672cM32012a);
                Iterator it = listM14417D0.iterator();
                if (it.hasNext()) {
                    ArrayList arrayList3 = new ArrayList();
                    Object next = it.next();
                    while (it.hasNext()) {
                        Object next2 = it.next();
                        int iIntValue = ((Number) next2).intValue();
                        int iIntValue2 = ((Number) next).intValue();
                        ArrayList arrayList4 = new ArrayList();
                        for (Object obj2 : arrayList) {
                            C25672c.d dVar2 = (C25672c.d) obj2;
                            if (dVar2.f88276b <= iIntValue2 && iIntValue <= dVar2.f88277c) {
                                arrayList4.add(obj2);
                            }
                        }
                        Iterator it2 = arrayList4.iterator();
                        int iM24824a = 0;
                        while (it2.hasNext()) {
                            iM24824a |= m24824a((C25654L) ((C25672c.d) it2.next()).f88275a);
                        }
                        if (iM24824a != 0) {
                            Typeface typefaceCreate = (iM24824a & 1) != 0 ? (Typeface) c18692e.f60228b.getValue() : c18692e.f60227a;
                            if ((iM24824a & 2) != 0) {
                                typefaceCreate = Typeface.create(typefaceCreate, 2);
                                C19981l.m26524f(typefaceCreate, "create(...)");
                            }
                            bVar.m32016a(new C25654L(0L, 0L, (C0761p) null, (C0759n) null, (C0760o) null, C0747b.m1359b(typefaceCreate), (String) null, 0L, (C3069a) null, (C3080l) null, (C1483c) null, 0L, (C3077i) null, (C6989e0) null, 65503), iIntValue2, iIntValue);
                        }
                        arrayList3.add(Unit.f64582a);
                        next = next2;
                    }
                }
                c25672cM32012a = bVar.m32024i();
            }
            objMo31795A = c25672cM32012a;
            interfaceC25604n.mo31830t(objMo31795A);
        }
        C25672c c25672c = (C25672c) objMo31795A;
        interfaceC25604n.mo31804J();
        interfaceC25604n.mo31804J();
        return c25672c;
    }
}
