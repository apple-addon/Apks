package K4;

import C3.C0993k;
import android.os.IBinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f10629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ p067d.b f10630c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g.i f10631d;

    public r(g.i iVar, g.j jVar, String str, p067d.b bVar) {
        this.f10631d = iVar;
        this.f10628a = jVar;
        this.f10629b = str;
        this.f10630c = bVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10628a.f10603a.getBinder();
        g.i iVar = this.f10631d;
        g.c cVar = g.this.f10569e.get(binder);
        String str = this.f10629b;
        if (cVar == null) {
            C0993k.g("getMediaItem for callback that isn't registered id=", str);
            return;
        }
        g gVar = g.this;
        gVar.getClass();
        h hVar = new h(str, this.f10630c);
        gVar.f10570f = cVar;
        gVar.f(str, hVar);
        gVar.f10570f = null;
        if (!hVar.b()) {
            throw new IllegalStateException(A.b.e("onLoadItem must call detach() or sendResult() before returning for id=", str));
        }
    }
}
