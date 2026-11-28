package androidx.media3.exoplayer;

import C3.C1005x;
import C3.Q;
import F3.m;
import I3.C1290k;
import android.os.Looper;
import p509z3.M;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f32055a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f32056b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f32057c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f32058d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Looper f32059e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f32060f;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void handleMessage(int i10, Object obj) throws C1290k;
    }

    public i(a aVar, b bVar, M m10, int i10, Q q2, Looper looper) {
        this.f32056b = aVar;
        this.f32055a = bVar;
        this.f32059e = looper;
    }

    public final synchronized void a(boolean z10) {
        notifyAll();
    }

    public final void b() {
        m.y(!this.f32060f);
        this.f32060f = true;
        d dVar = (d) this.f32056b;
        if (!dVar.f31806m0 && dVar.f31803k.getThread().isAlive()) {
            dVar.f31798h.obtainMessage(14, this).b();
        } else {
            C1005x.g("Ignoring messages sent after release.");
            a(false);
        }
    }
}
