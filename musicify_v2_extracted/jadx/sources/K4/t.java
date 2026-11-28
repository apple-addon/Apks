package K4;

import android.os.IBinder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class t implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g.j f10637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g.i f10638b;

    public t(g.i iVar, g.j jVar) {
        this.f10638b = iVar;
        this.f10637a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10637a.f10603a.getBinder();
        g.c cVarRemove = g.this.f10569e.remove(binder);
        if (cVarRemove != null) {
            binder.unlinkToDeath(cVarRemove, 0);
        }
    }
}
