package p146ge;

import java.util.Objects;
import p038be.C3116e;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class H implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f58736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f58737b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f58738c;

    public H(I i10, J j10, String str, String str2) {
        this.f58736a = j10;
        this.f58737b = str;
        this.f58738c = str2;
        Objects.requireNonNull(i10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        C3116e.d dVar;
        J j10 = this.f58736a;
        synchronized (j10.f58747i0) {
            dVar = (C3116e.d) j10.f58747i0.get(this.f58737b);
        }
        if (dVar == null) {
            J.f58742y0.a("Discarded message for unknown namespace '%s'", this.f58737b);
        } else {
            J j11 = this.f58736a;
            dVar.onMessageReceived(j11.f58745g0, this.f58737b, this.f58738c);
        }
    }
}
