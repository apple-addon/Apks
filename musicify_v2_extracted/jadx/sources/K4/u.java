package K4;

import C3.C0993k;
import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10639a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10640b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Bundle f10641c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10642d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g.i f10643e;

    public u(g.i iVar, g.j jVar, String str, Bundle bundle, p067d.b bVar) {
        this.f10643e = iVar;
        this.f10639a = jVar;
        this.f10640b = str;
        this.f10641c = bundle;
        this.f10642d = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10639a.f10603a.getBinder();
        g.i iVar = this.f10643e;
        g.c cVar = g.this.f10569e.get(binder);
        String str = this.f10640b;
        if (cVar == null) {
            C0993k.g("search for callback that isn't registered query=", str);
            return;
        }
        g gVar = g.this;
        gVar.getClass();
        i iVar2 = new i(str, this.f10642d);
        gVar.f10570f = cVar;
        gVar.g(str, this.f10641c, iVar2);
        gVar.f10570f = null;
        if (!iVar2.b()) {
            throw new IllegalStateException(A.b.e("onSearch must call detach() or sendResult() before returning for query=", str));
        }
    }
}
