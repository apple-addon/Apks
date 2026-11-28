package p443vg;

import Bg.e;
import Bg.g;
import Ve.F;
import Ve.j;
import Ve.k;
import Ve.n;
import android.util.Log;
import java.io.File;
import java.util.Iterator;

/* JADX INFO: renamed from: vg.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6363s implements j<Boolean, Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ F f77833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u f77834b;

    public C6363s(u uVar, F f10) {
        this.f77834b = uVar;
        this.f77833a = f10;
    }

    @Override // Ve.j
    public final k<Void> a(Boolean bool) throws Exception {
        Boolean bool2 = bool;
        boolean zBooleanValue = bool2.booleanValue();
        u uVar = this.f77834b;
        if (zBooleanValue) {
            Log.isLoggable("FirebaseCrashlytics", 3);
            boolean zBooleanValue2 = bool2.booleanValue();
            E e10 = uVar.f77839b;
            if (!zBooleanValue2) {
                e10.getClass();
                throw new IllegalStateException("An invalid data collection token was used.");
            }
            e10.f77763g.d(null);
            return this.f77833a.q(uVar.f77842e.f82338a, new r(this));
        }
        Log.isLoggable("FirebaseCrashlytics", 2);
        Iterator it = g.f(uVar.f77844g.f1436c.listFiles(u.f77837s)).iterator();
        while (it.hasNext()) {
            ((File) it.next()).delete();
        }
        g gVar = uVar.f77849m.f77787b.f1430b;
        e.a(g.f(gVar.f1438e.listFiles()));
        e.a(g.f(gVar.f1439f.listFiles()));
        e.a(g.f(gVar.f1440g.listFiles()));
        uVar.f77853q.d(null);
        return n.e(null);
    }
}
