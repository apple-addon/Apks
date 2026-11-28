package p146ge;

import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class F implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ J f58731a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f58732b;

    public F(I i10, J j10, int i11) {
        this.f58731a = j10;
        this.f58732b = i11;
        Objects.requireNonNull(i10);
    }

    @Override // java.lang.Runnable
    public final void run() {
        J j10 = this.f58731a;
        j10.f58746h0.onApplicationDisconnected(this.f58732b);
    }
}
