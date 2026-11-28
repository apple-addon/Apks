package X3;

import C3.C1005x;
import C3.d0;
import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import android.view.Display;
import android.view.Surface;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2712f f25745a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f25746b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f25747c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f25748d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Surface f25749e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f25750f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f25751g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f25752h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f25753i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f25754j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f25755k;
    public long l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f25756m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f25757n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f25758o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f25759p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f25760q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f25761r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f25762s;

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a implements Choreographer.FrameCallback {
        @Override // X3.q.a
        public final void a() {
            long refreshRate;
            this.f25764b.registerDisplayListener(this, d0.p(null));
            this.f25763a.postFrameCallback(this);
            Display display = this.f25764b.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                C1005x.g("Unable to query display refresh rate");
                refreshRate = com.google.android.exoplayer2.C.TIME_UNSET;
            }
            this.f25766d = refreshRate;
        }

        @Override // X3.q.a
        public final void b() {
            this.f25764b.unregisterDisplayListener(this);
            this.f25763a.removeFrameCallback(this);
            this.f25765c = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f25766d = com.google.android.exoplayer2.C.TIME_UNSET;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            this.f25765c = j10;
            this.f25763a.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            long refreshRate;
            if (i10 == 0) {
                this.f25763a.postFrameCallback(this);
                Display display = this.f25764b.getDisplay(0);
                if (display != null) {
                    refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
                } else {
                    C1005x.g("Unable to query display refresh rate");
                    refreshRate = com.google.android.exoplayer2.C.TIME_UNSET;
                }
                this.f25766d = refreshRate;
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a implements Choreographer$VsyncCallback {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final Handler f25767e;

        public c(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
            this.f25767e = d0.p(null);
        }

        @Override // X3.q.a
        public final void a() {
            this.f25764b.registerDisplayListener(this, d0.p(null));
            this.f25763a.postVsyncCallback(this);
        }

        @Override // X3.q.a
        public final void b() {
            this.f25764b.unregisterDisplayListener(this);
            this.f25767e.removeCallbacksAndMessages(null);
            this.f25763a.removeVsyncCallback(this);
            this.f25765c = com.google.android.exoplayer2.C.TIME_UNSET;
            this.f25766d = com.google.android.exoplayer2.C.TIME_UNSET;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            if (i10 == 0) {
                this.f25763a.postVsyncCallback(this);
            }
        }

        public final void onVsync(Choreographer.FrameData frameData) {
            this.f25765c = frameData.getFrameTimeNanos();
            Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
            int length = frameTimelines.length;
            long j10 = com.google.android.exoplayer2.C.TIME_UNSET;
            if (length >= 2) {
                long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
                if (expectedPresentationTimeNanos != 0) {
                    j10 = expectedPresentationTimeNanos;
                }
                this.f25766d = j10;
            } else {
                this.f25766d = com.google.android.exoplayer2.C.TIME_UNSET;
            }
            this.f25767e.postDelayed(new x(this, 0), 500L);
        }
    }

    public q(Context context) {
        this.f25746b = context;
        C2712f c2712f = new C2712f();
        c2712f.f25592a = new C2712f.a();
        c2712f.f25593b = new C2712f.a();
        c2712f.f25595d = com.google.android.exoplayer2.C.TIME_UNSET;
        this.f25745a = c2712f;
        this.f25750f = -1.0f;
        this.f25753i = 1.0f;
        this.f25754j = 0;
    }

    public final void a() {
        Surface surface = this.f25749e;
        if (surface == null || this.f25754j == Integer.MIN_VALUE || this.f25752h == 0.0f || !surface.isValid()) {
            return;
        }
        this.f25752h = 0.0f;
        try {
            this.f25749e.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e10) {
            C1005x.e("Failed to call Surface.setFrameRate", e10);
        }
    }

    public final void b() {
        this.f25756m = 0L;
        this.f25760q = -1L;
        this.f25757n = -1L;
        this.f25755k = 0L;
        this.l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    public final void c() {
        float f10;
        float f11;
        if (this.f25749e == null) {
            return;
        }
        C2712f c2712f = this.f25745a;
        if (!c2712f.f25592a.a()) {
            f10 = this.f25750f;
        } else if (c2712f.f25592a.a()) {
            C2712f.a aVar = c2712f.f25592a;
            long j10 = aVar.f25601e;
            f10 = (float) (1.0E9d / (j10 != 0 ? aVar.f25602f / j10 : 0L));
        } else {
            f10 = -1.0f;
        }
        float f12 = this.f25751g;
        if (f10 == f12) {
            return;
        }
        if (f10 != -1.0f && f12 != -1.0f) {
            if (c2712f.f25592a.a()) {
                if ((c2712f.f25592a.a() ? c2712f.f25592a.f25602f : com.google.android.exoplayer2.C.TIME_UNSET) >= 5000000000L) {
                    f11 = 0.1f;
                } else {
                    f11 = 1.0f;
                }
            } else {
                f11 = 1.0f;
            }
            if (Math.abs(f10 - this.f25751g) < f11) {
                return;
            }
        } else if (f10 == -1.0f && c2712f.f25596e < 30) {
            return;
        }
        this.f25751g = f10;
        d(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    public final void d(boolean z10) {
        float f10;
        Surface surface = this.f25749e;
        if (surface == null || this.f25754j == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f25748d) {
            float f11 = this.f25751g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f25753i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f25752h != f10) {
            this.f25752h = f10;
            try {
                this.f25749e.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                C1005x.e("Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Choreographer f25763a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DisplayManager f25764b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public volatile long f25765c = com.google.android.exoplayer2.C.TIME_UNSET;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public volatile long f25766d = com.google.android.exoplayer2.C.TIME_UNSET;

        public a(Choreographer choreographer, DisplayManager displayManager) {
            this.f25763a = choreographer;
            this.f25764b = displayManager;
        }

        public abstract void a();

        public abstract void b();

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }
    }
}
