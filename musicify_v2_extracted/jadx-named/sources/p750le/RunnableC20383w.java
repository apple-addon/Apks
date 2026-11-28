package p750le;

import java.util.Objects;

/* JADX INFO: renamed from: le.w */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class RunnableC20383w implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f66100a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C20385y f66101b;

    public RunnableC20383w(C20385y c20385y, int i10) {
        this.f66100a = i10;
        Objects.requireNonNull(c20385y);
        this.f66101b = c20385y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66101b.m26846b(this.f66100a);
    }
}
