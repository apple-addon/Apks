package G8;

import android.content.res.Resources;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements Wc.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f5086a;

    public b() {
        this.f5086a = "download_queue.sqlitedb";
    }

    @Override // Wc.c
    public Kc.v b(Kc.v vVar, Ic.i iVar) {
        if (vVar == null) {
            return null;
        }
        return new Rc.v((Resources) this.f5086a, vVar);
    }

    public b(Resources resources) {
        this.f5086a = resources;
    }
}
