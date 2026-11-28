package androidx.work.impl.utils;

import M5.C;
import N5.C1665p;
import N5.Z;
import N5.j0;
import U5.A;
import U5.InterfaceC2428b;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static final void a(Z z10, String str) {
        j0 j0VarB;
        WorkDatabase workDatabase = z10.f13011c;
        kotlin.jvm.internal.l.f(workDatabase, "getWorkDatabase(...)");
        A aG = workDatabase.g();
        InterfaceC2428b interfaceC2428bB = workDatabase.b();
        ArrayList arrayListV = p042bi.o.v(str);
        while (!arrayListV.isEmpty()) {
            String str2 = (String) p042bi.s.M(arrayListV);
            C.b bVarH = aG.h(str2);
            if (bVarH != C.b.SUCCEEDED && bVarH != C.b.FAILED) {
                aG.j(str2);
            }
            arrayListV.addAll(interfaceC2428bB.a(str2));
        }
        C1665p c1665p = z10.f13014f;
        kotlin.jvm.internal.l.f(c1665p, "getProcessor(...)");
        synchronized (c1665p.f13109k) {
            M5.r.a().getClass();
            c1665p.f13107i.add(str);
            j0VarB = c1665p.b(str);
        }
        C1665p.d(j0VarB, 1);
        Iterator<N5.r> it = z10.f13013e.iterator();
        while (it.hasNext()) {
            it.next().a(str);
        }
    }
}
