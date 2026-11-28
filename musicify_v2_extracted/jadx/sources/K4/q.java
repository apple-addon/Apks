package K4;

import C3.C0993k;
import C3.C1005x;
import android.os.Bundle;
import android.os.IBinder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ IBinder f10626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.i f10627d;

    public q(g.i iVar, g.j jVar, String str, IBinder iBinder) {
        this.f10627d = iVar;
        this.f10624a = jVar;
        this.f10625b = str;
        this.f10626c = iBinder;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10624a.f10603a.getBinder();
        g.i iVar = this.f10627d;
        g.c cVar = g.this.f10569e.get(binder);
        String str = this.f10625b;
        if (cVar == null) {
            C0993k.g("removeSubscription for callback that isn't registered id=", str);
            return;
        }
        g gVar = g.this;
        gVar.getClass();
        HashMap<String, List<p448w2.b<IBinder, Bundle>>> map = cVar.f10585f;
        IBinder iBinder = this.f10626c;
        boolean z10 = false;
        try {
            if (iBinder != null) {
                List<p448w2.b<IBinder, Bundle>> list = map.get(str);
                if (list != null) {
                    Iterator<p448w2.b<IBinder, Bundle>> it = list.iterator();
                    while (it.hasNext()) {
                        if (iBinder == it.next().f80194a) {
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
            gVar.f10570f = cVar;
            gVar.i(str);
            gVar.f10570f = null;
            if (z10) {
                return;
            }
            C1005x.g("removeSubscription called for " + str + " which is not subscribed");
        } catch (Throwable th2) {
            gVar.f10570f = cVar;
            gVar.i(str);
            gVar.f10570f = null;
            throw th2;
        }
    }
}
