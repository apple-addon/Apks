package X3;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import p509z3.W;

/* JADX INFO: renamed from: X3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2714h implements J.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C2715i f25605b;

    public C2714h(C2715i c2715i) {
        this.f25605b = c2715i;
    }

    @Override // X3.J.a
    public final void a() {
        C2715i c2715i = this.f25605b;
        Surface surface = c2715i.f25611C1;
        if (surface != null) {
            I i10 = c2715i.f25640m1;
            Handler handler = i10.f25572a;
            if (handler != null) {
                handler.post(new A(i10, surface, SystemClock.elapsedRealtime()));
            }
            c2715i.f25614F1 = true;
        }
    }

    @Override // X3.J.a
    public final void b() {
        androidx.media3.exoplayer.j.a aVar = this.f25605b.f14553k0;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // X3.J.a
    public final void d() {
        C2715i c2715i = this.f25605b;
        if (c2715i.f25611C1 != null) {
            c2715i.O0(0, 1);
        }
    }

    @Override // X3.J.a
    public final void onVideoSizeChanged(W w) {
    }
}
