package androidx.biometric;

import java.util.Objects;
import p206je.C5155b;
import p245le.O;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29849a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f29850b;

    public e(O o10) {
        Objects.requireNonNull(o10);
        this.f29850b = o10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f29849a) {
            case 0:
                ((f) this.f29850b).f29851a.getClientCallback().getClass();
                break;
            default:
                ((O) this.f29850b).l.b(new C5155b(4, null, null));
                break;
        }
    }

    public e(f fVar, h hVar) {
        this.f29850b = fVar;
    }
}
