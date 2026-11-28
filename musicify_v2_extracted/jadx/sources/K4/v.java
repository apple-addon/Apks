package K4;

import C3.C1005x;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f10646c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10647d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g.i f10648e;

    public v(g.i iVar, g.j jVar, String str, Bundle bundle, p067d.b bVar) {
        this.f10648e = iVar;
        this.f10644a = jVar;
        this.f10645b = str;
        this.f10646c = bundle;
        this.f10647d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10644a.f10603a.getBinder();
        g.i iVar = this.f10648e;
        g.c cVar = g.this.f10569e.get(binder);
        Bundle bundle = this.f10646c;
        String str = this.f10645b;
        if (cVar == null) {
            C1005x.g("sendCustomAction for callback that isn't registered action=" + str + ", extras=" + bundle);
            return;
        }
        g gVar = g.this;
        gVar.getClass();
        j jVar = new j(str, this.f10647d);
        gVar.f10570f = cVar;
        gVar.b(str, bundle == null ? Bundle.EMPTY : bundle, jVar);
        gVar.f10570f = null;
        if (jVar.b()) {
            return;
        }
        throw new IllegalStateException("onCustomAction must call detach() or sendResult() or sendError() before returning for action=" + str + " extras=" + bundle);
    }
}
