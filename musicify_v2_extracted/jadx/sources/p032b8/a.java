package p032b8;

import J4.C1483x;
import kotlin.jvm.internal.l;
import p509z3.D;
import p509z3.F;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements F.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f35386a;

    public a(c cVar) {
        this.f35386a = cVar;
    }

    @Override // z3.F.c
    public final void onPlaybackStateChanged(int i10) {
        if (i10 != 3) {
            if (i10 != 4) {
                return;
            }
            this.f35386a.c();
            return;
        }
        c cVar = this.f35386a;
        cVar.getClass();
        C1483x c1483x = p182ia.a.f59746f;
        if (c1483x != null && c1483x.getPlayWhenReady()) {
            c1483x.pause();
            cVar.f35393e = true;
        }
        c cVar2 = this.f35386a;
        cVar2.f35390b.play();
        if (cVar2.f35389a != null) {
            cVar2.f35392d.sendEmptyMessage(0);
        }
    }

    @Override // z3.F.c
    public final void onPlayerError(D error) {
        l.g(error, "error");
    }
}
