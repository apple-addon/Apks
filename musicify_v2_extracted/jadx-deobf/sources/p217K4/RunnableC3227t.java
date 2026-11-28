package p217K4;

import android.os.IBinder;

/* JADX INFO: renamed from: K4.t */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC3227t implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractServiceC3214g.j f10759a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractServiceC3214g.i f10760b;

    public RunnableC3227t(AbstractServiceC3214g.i iVar, AbstractServiceC3214g.j jVar) {
        this.f10760b = iVar;
        this.f10759a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        IBinder binder = this.f10759a.f10725a.getBinder();
        AbstractServiceC3214g.c cVarRemove = AbstractServiceC3214g.this.f10691e.remove(binder);
        if (cVarRemove != null) {
            binder.unlinkToDeath(cVarRemove, 0);
        }
    }
}
