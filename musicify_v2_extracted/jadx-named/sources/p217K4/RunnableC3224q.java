package p217K4;

import android.os.Bundle;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p047C3.C0532k;
import p047C3.C0550x;
import p922w2.C24287b;

/* JADX INFO: renamed from: K4.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3224q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10746a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f10747b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ IBinder f10748c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ AbstractServiceC3214g.i f10749d;

    public RunnableC3224q(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar, String str, IBinder iBinder) {
        this.f10749d = iVar;
        this.f10746a = jVar;
        this.f10747b = str;
        this.f10748c = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10746a.f10725a.getBinder();
        AbstractServiceC3214g.i iVar = this.f10749d;
        AbstractServiceC3214g.c cVar = AbstractServiceC3214g.this.f10691e.get(binder);
        String str = this.f10747b;
        if (cVar == null) {
            C0532k.m1029g("removeSubscription for callback that isn't registered id=", str);
            return;
        }
        AbstractServiceC3214g abstractServiceC3214g = AbstractServiceC3214g.this;
        abstractServiceC3214g.getClass();
        HashMap<String, List<C24287b<IBinder, Bundle>>> map = cVar.f10707f;
        IBinder iBinder = this.f10748c;
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List<C24287b<IBinder, Bundle>> list = map.get(str);
                if (list != null) {
                    Iterator<C24287b<IBinder, Bundle>> it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == it.next().f82021a) {
                            it.remove();
                            z10 = true;
                        }
                    }
                    if (list.isEmpty()) {
                        map.remove(str);
                    }
                }
            } else if (map.remove(str) != null) {
                z10 = true;
            }
            abstractServiceC3214g.f10692f = cVar;
            abstractServiceC3214g.mo4248i(str);
            abstractServiceC3214g.f10692f = null;
            if (z10) {
                return;
            }
            C0550x.m1062g("removeSubscription called for " + str + " which is not subscribed");
        } catch (Throwable th2) {
            abstractServiceC3214g.f10692f = cVar;
            abstractServiceC3214g.mo4248i(str);
            abstractServiceC3214g.f10692f = null;
            throw th2;
        }
    }
}
