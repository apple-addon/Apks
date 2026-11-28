package K4;

import C3.C1005x;
import K4.g.c;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10632a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10633b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f10634c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f10635d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g.i f10636e;

    public s(g.i iVar, g.j jVar, int i10, String str, int i11, Bundle bundle) {
        this.f10636e = iVar;
        this.f10632a = jVar;
        this.f10633b = i10;
        this.f10634c = str;
        this.f10635d = i11;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g.c cVar;
        g.j jVar = this.f10632a;
        IBinder binder = jVar.f10603a.getBinder();
        g.i iVar = this.f10636e;
        g.this.f10569e.remove(binder);
        g gVar = g.this;
        Iterator<g.c> it = gVar.f10568d.iterator();
        while (true) {
            cVar = null;
            if (!it.hasNext()) {
                break;
            }
            g.c next = it.next();
            if (next.f10582c == this.f10633b) {
                if (TextUtils.isEmpty(this.f10634c) || this.f10635d <= 0) {
                    cVar = g.this.new c(next.f10580a, next.f10581b, next.f10582c, jVar);
                }
                it.remove();
                break;
            }
        }
        if (cVar == null) {
            cVar = g.this.new c(this.f10634c, this.f10635d, this.f10633b, jVar);
        }
        gVar.f10569e.put(binder, cVar);
        try {
            binder.linkToDeath(cVar, 0);
        } catch (RemoteException unused) {
            C1005x.g("IBinder is already dead.");
        }
    }
}
