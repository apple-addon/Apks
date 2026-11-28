package p082de;

import java.util.Objects;
import java.util.TimerTask;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class G extends TimerTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ H f56752a;

    public G(H h3) {
        Objects.requireNonNull(h3);
        this.f56752a = h3;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        H h3 = this.f56752a;
        C4929h c4929h = h3.f56757e;
        c4929h.C(h3.f56753a);
        c4929h.f56833b.postDelayed(this, h3.f56754b);
    }
}
