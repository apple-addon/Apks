package p903uj;

import java.util.ArrayDeque;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p085Dj.C0908e;
import p918vj.InterfaceC23838b;
import p960xj.InterfaceC25195f;
import p960xj.InterfaceC25196g;
import p960xj.InterfaceC25200k;

/* JADX INFO: renamed from: uj.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23569c {
    /* JADX INFO: renamed from: a */
    public static boolean m29908a(C23562X c23562x, InterfaceC25196g type, C23562X.b supertypesPolicy) {
        C19981l.m26525g(type, "type");
        C19981l.m26525g(supertypesPolicy, "supertypesPolicy");
        InterfaceC23838b interfaceC23838b = c23562x.f78779c;
        if ((interfaceC23838b.mo24990M(type) && !interfaceC23838b.mo25017g0(type)) || interfaceC23838b.mo25005a0(type)) {
            return true;
        }
        c23562x.m29900b();
        ArrayDeque<InterfaceC25196g> arrayDeque = c23562x.f78783g;
        C19981l.m26522d(arrayDeque);
        C0908e c0908e = c23562x.f78784h;
        C19981l.m26522d(c0908e);
        arrayDeque.push(type);
        while (!arrayDeque.isEmpty()) {
            InterfaceC25196g interfaceC25196gPop = arrayDeque.pop();
            C19981l.m26522d(interfaceC25196gPop);
            if (c0908e.add(interfaceC25196gPop)) {
                C23562X.b bVar = interfaceC23838b.mo25017g0(interfaceC25196gPop) ? C23562X.b.c.f78786a : supertypesPolicy;
                if (C19981l.m26521c(bVar, C23562X.b.c.f78786a)) {
                    bVar = null;
                }
                if (bVar == null) {
                    continue;
                } else {
                    Iterator<InterfaceC25195f> it = interfaceC23838b.mo25030n(interfaceC23838b.mo25045z(interfaceC25196gPop)).iterator();
                    while (it.hasNext()) {
                        InterfaceC25196g interfaceC25196gMo29902a = bVar.mo29902a(c23562x, it.next());
                        if ((interfaceC23838b.mo24990M(interfaceC25196gMo29902a) && !interfaceC23838b.mo25017g0(interfaceC25196gMo29902a)) || interfaceC23838b.mo25005a0(interfaceC25196gMo29902a)) {
                            c23562x.m29899a();
                            return true;
                        }
                        arrayDeque.add(interfaceC25196gMo29902a);
                    }
                }
            }
        }
        c23562x.m29899a();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m29909b(C23562X c23562x, InterfaceC25196g interfaceC25196g, InterfaceC25200k interfaceC25200k) {
        InterfaceC23838b interfaceC23838b = c23562x.f78779c;
        if (interfaceC23838b.mo25043x(interfaceC25196g)) {
            return true;
        }
        if (interfaceC23838b.mo25017g0(interfaceC25196g)) {
            return false;
        }
        if (c23562x.f78778b && interfaceC23838b.mo25009c0(interfaceC25196g)) {
            return true;
        }
        return interfaceC23838b.mo25003Z(interfaceC23838b.mo25045z(interfaceC25196g), interfaceC25200k);
    }
}
