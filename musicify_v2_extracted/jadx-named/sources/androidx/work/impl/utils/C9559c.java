package androidx.work.impl.utils;

import androidx.work.impl.WorkDatabase;
import bi.C10076o;
import bi.C10080s;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.C19981l;
import p258M5.AbstractC3639r;
import p258M5.C3615C;
import p279N5.C3870Z;
import p279N5.C3890j0;
import p279N5.C3901p;
import p279N5.InterfaceC3904r;
import p424U5.InterfaceC6617A;
import p424U5.InterfaceC6641b;

/* JADX INFO: renamed from: androidx.work.impl.utils.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9559c {
    /* JADX INFO: renamed from: a */
    public static final void m13948a(C3870Z c3870z, String str) {
        C3890j0 c3890j0M5976b;
        WorkDatabase workDatabase = c3870z.f13175c;
        C19981l.m26524f(workDatabase, "getWorkDatabase(...)");
        InterfaceC6617A interfaceC6617AMo13940g = workDatabase.mo13940g();
        InterfaceC6641b interfaceC6641bMo13935b = workDatabase.mo13935b();
        ArrayList arrayListM14392v = C10076o.m14392v(str);
        while (!arrayListM14392v.isEmpty()) {
            String str2 = (String) C10080s.m14409M(arrayListM14392v);
            C3615C.b bVarMo8971h = interfaceC6617AMo13940g.mo8971h(str2);
            if (bVarMo8971h != C3615C.b.SUCCEEDED && bVarMo8971h != C3615C.b.FAILED) {
                interfaceC6617AMo13940g.mo8973j(str2);
            }
            arrayListM14392v.addAll(interfaceC6641bMo13935b.mo9006a(str2));
        }
        C3901p c3901p = c3870z.f13178f;
        C19981l.m26524f(c3901p, "getProcessor(...)");
        synchronized (c3901p.f13274k) {
            AbstractC3639r.m5643a().getClass();
            c3901p.f13272i.add(str);
            c3890j0M5976b = c3901p.m5976b(str);
        }
        C3901p.m5974d(c3890j0M5976b, 1);
        Iterator<InterfaceC3904r> it = c3870z.f13177e.iterator();
        while (it.hasNext()) {
            it.next().mo5980a(str);
        }
    }
}
