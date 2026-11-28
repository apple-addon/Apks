package vg;

import android.util.Log;
import java.io.File;
import java.util.Iterator;
import p038Bg.C0400e;
import p038Bg.C0402g;
import p452Ve.AbstractC7201k;
import p452Ve.C7190F;
import p452Ve.C7204n;
import p452Ve.InterfaceC7200j;

/* JADX INFO: renamed from: vg.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C23800s implements InterfaceC7200j<Boolean, Void> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C7190F f79595a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C23802u f79596b;

    public C23800s(C23802u c23802u, C7190F c7190f) {
        this.f79596b = c23802u;
        this.f79595a = c7190f;
    }

    @Override // p452Ve.InterfaceC7200j
    /* JADX INFO: renamed from: a */
    public final AbstractC7201k<Void> mo1523a(Boolean bool) throws Exception {
        Boolean bool2 = bool;
        boolean zBooleanValue = bool2.booleanValue();
        C23802u c23802u = this.f79596b;
        if (zBooleanValue) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            boolean zBooleanValue2 = bool2.booleanValue();
            C23767E c23767e = c23802u.f79601b;
            if (!zBooleanValue2) {
                c23767e.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            }
            c23767e.f79525g.m9688d(null);
            return this.f79595a.mo9677q(c23802u.f79604e.f84182a, new C23799r(this));
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Iterator it = C0402g.m714f(c23802u.f79606g.f1424c.listFiles(C23802u.f79599s)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        C0402g c0402g = c23802u.f79612m.f79549b.f1418b;
        C0400e.m706a(C0402g.m714f(c0402g.f1426e.listFiles()));
        C0400e.m706a(C0402g.m714f(c0402g.f1427f.listFiles()));
        C0400e.m706a(C0402g.m714f(c0402g.f1428g.listFiles()));
        c23802u.f79616q.m9688d(null);
        return C7204n.m9693e(null);
    }
}
