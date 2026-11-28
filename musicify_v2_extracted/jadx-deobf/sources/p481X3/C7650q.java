package p481X3;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.os.Handler;
import android.view.Choreographer;
import android.view.Choreographer$VsyncCallback;
import android.view.Display;
import android.view.Surface;
import com.google.android.exoplayer2.C16311C;
import p047C3.C0519d0;
import p047C3.C0550x;

/* JADX INFO: renamed from: X3.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C7650q {

    /* JADX INFO: renamed from: a */
    public final C7639f f26092a;

    /* JADX INFO: renamed from: b */
    public final Context f26093b;

    /* JADX INFO: renamed from: c */
    public a f26094c;

    /* JADX INFO: renamed from: d */
    public boolean f26095d;

    /* JADX INFO: renamed from: e */
    public Surface f26096e;

    /* JADX INFO: renamed from: f */
    public float f26097f;

    /* JADX INFO: renamed from: g */
    public float f26098g;

    /* JADX INFO: renamed from: h */
    public float f26099h;

    /* JADX INFO: renamed from: i */
    public float f26100i;

    /* JADX INFO: renamed from: j */
    public int f26101j;

    /* JADX INFO: renamed from: k */
    public long f26102k;

    /* JADX INFO: renamed from: l */
    public long f26103l;

    /* JADX INFO: renamed from: m */
    public long f26104m;

    /* JADX INFO: renamed from: n */
    public long f26105n;

    /* JADX INFO: renamed from: o */
    public long f26106o;

    /* JADX INFO: renamed from: p */
    public long f26107p;

    /* JADX INFO: renamed from: q */
    public long f26108q;

    /* JADX INFO: renamed from: r */
    public long f26109r;

    /* JADX INFO: renamed from: s */
    public long f26110s;

    /* JADX INFO: renamed from: X3.q$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends a implements Choreographer.FrameCallback {
        @Override // p481X3.C7650q.a
        /* JADX INFO: renamed from: a */
        public final void mo10187a() {
            long refreshRate;
            this.f26112b.registerDisplayListener(this, C0519d0.m1002p(null));
            this.f26111a.postFrameCallback(this);
            Display display = this.f26112b.getDisplay(0);
            if (display != null) {
                refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
            } else {
                C0550x.m1062g("Unable to query display refresh rate");
                refreshRate = C16311C.TIME_UNSET;
            }
            this.f26114d = refreshRate;
        }

        @Override // p481X3.C7650q.a
        /* JADX INFO: renamed from: b */
        public final void mo10188b() {
            this.f26112b.unregisterDisplayListener(this);
            this.f26111a.removeFrameCallback(this);
            this.f26113c = C16311C.TIME_UNSET;
            this.f26114d = C16311C.TIME_UNSET;
        }

        @Override // android.view.Choreographer.FrameCallback
        public final void doFrame(long j10) {
            this.f26113c = j10;
            this.f26111a.postFrameCallbackDelayed(this, 500L);
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            long refreshRate;
            if (i10 == 0) {
                this.f26111a.postFrameCallback(this);
                Display display = this.f26112b.getDisplay(0);
                if (display != null) {
                    refreshRate = (long) (1.0E9d / ((double) display.getRefreshRate()));
                } else {
                    C0550x.m1062g("Unable to query display refresh rate");
                    refreshRate = C16311C.TIME_UNSET;
                }
                this.f26114d = refreshRate;
            }
        }
    }

    /* JADX INFO: renamed from: X3.q$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends a implements Choreographer$VsyncCallback {

        /* JADX INFO: renamed from: e */
        public final Handler f26115e;

        public c(Choreographer choreographer, DisplayManager displayManager) {
            super(choreographer, displayManager);
            this.f26115e = C0519d0.m1002p(null);
        }

        @Override // p481X3.C7650q.a
        /* JADX INFO: renamed from: a */
        public final void mo10187a() {
            this.f26112b.registerDisplayListener(this, C0519d0.m1002p(null));
            this.f26111a.postVsyncCallback(this);
        }

        @Override // p481X3.C7650q.a
        /* JADX INFO: renamed from: b */
        public final void mo10188b() {
            this.f26112b.unregisterDisplayListener(this);
            this.f26115e.removeCallbacksAndMessages(null);
            this.f26111a.removeVsyncCallback(this);
            this.f26113c = C16311C.TIME_UNSET;
            this.f26114d = C16311C.TIME_UNSET;
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayChanged(int i10) {
            if (i10 == 0) {
                this.f26111a.postVsyncCallback(this);
            }
        }

        public final void onVsync(Choreographer.FrameData frameData) {
            this.f26113c = frameData.getFrameTimeNanos();
            Choreographer.FrameTimeline[] frameTimelines = frameData.getFrameTimelines();
            int length = frameTimelines.length;
            long j10 = C16311C.TIME_UNSET;
            if (length >= 2) {
                long expectedPresentationTimeNanos = frameTimelines[1].getExpectedPresentationTimeNanos() - frameTimelines[0].getExpectedPresentationTimeNanos();
                if (expectedPresentationTimeNanos != 0) {
                    j10 = expectedPresentationTimeNanos;
                }
                this.f26114d = j10;
            } else {
                this.f26114d = C16311C.TIME_UNSET;
            }
            this.f26115e.postDelayed(new RunnableC7657x(this, 0), 500L);
        }
    }

    public C7650q(Context context) {
        this.f26093b = context;
        C7639f c7639f = new C7639f();
        c7639f.f25937a = new C7639f.a();
        c7639f.f25938b = new C7639f.a();
        c7639f.f25940d = C16311C.TIME_UNSET;
        this.f26092a = c7639f;
        this.f26097f = -1.0f;
        this.f26100i = 1.0f;
        this.f26101j = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m10183a() {
        Surface surface = this.f26096e;
        if (surface == null || this.f26101j == Integer.MIN_VALUE || this.f26099h == 0.0f || !surface.isValid()) {
            return;
        }
        this.f26099h = 0.0f;
        try {
            this.f26096e.setFrameRate(0.0f, 0);
        } catch (IllegalStateException e10) {
            C0550x.m1060e("Failed to call Surface.setFrameRate", e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m10184b() {
        this.f26104m = 0L;
        this.f26108q = -1L;
        this.f26105n = -1L;
        this.f26102k = 0L;
        this.f26103l = 0L;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006b  */
    /* JADX INFO: renamed from: c */
    public final void m10185c() {
        float f10;
        float f11;
        if (this.f26096e == null) {
            return;
        }
        C7639f c7639f = this.f26092a;
        if (!c7639f.f25937a.m10138a()) {
            f10 = this.f26097f;
        } else if (c7639f.f25937a.m10138a()) {
            C7639f.a aVar = c7639f.f25937a;
            long j10 = aVar.f25946e;
            f10 = (float) (1.0E9d / (j10 != 0 ? aVar.f25947f / j10 : 0L));
        } else {
            f10 = -1.0f;
        }
        float f12 = this.f26098g;
        if (f10 == f12) {
            return;
        }
        if (f10 != -1.0f && f12 != -1.0f) {
            if (c7639f.f25937a.m10138a()) {
                if ((c7639f.f25937a.m10138a() ? c7639f.f25937a.f25947f : C16311C.TIME_UNSET) >= 5000000000L) {
                    f11 = 0.1f;
                } else {
                    f11 = 1.0f;
                }
            } else {
                f11 = 1.0f;
            }
            if (Math.abs(f10 - this.f26098g) < f11) {
                return;
            }
        } else if (f10 == -1.0f && c7639f.f25941e < 30) {
            return;
        }
        this.f26098g = f10;
        m10186d(false);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0022  */
    /* JADX INFO: renamed from: d */
    public final void m10186d(boolean z10) {
        float f10;
        Surface surface = this.f26096e;
        if (surface == null || this.f26101j == Integer.MIN_VALUE || !surface.isValid()) {
            return;
        }
        if (this.f26095d) {
            float f11 = this.f26098g;
            if (f11 != -1.0f) {
                f10 = f11 * this.f26100i;
            } else {
                f10 = 0.0f;
            }
        } else {
            f10 = 0.0f;
        }
        if (z10 || this.f26099h != f10) {
            this.f26099h = f10;
            try {
                this.f26096e.setFrameRate(f10, f10 == 0.0f ? 0 : 1);
            } catch (IllegalStateException e10) {
                C0550x.m1060e("Failed to call Surface.setFrameRate", e10);
            }
        }
    }

    /* JADX INFO: renamed from: X3.q$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a implements DisplayManager.DisplayListener {

        /* JADX INFO: renamed from: a */
        public final Choreographer f26111a;

        /* JADX INFO: renamed from: b */
        public final DisplayManager f26112b;

        /* JADX INFO: renamed from: c */
        public volatile long f26113c = C16311C.TIME_UNSET;

        /* JADX INFO: renamed from: d */
        public volatile long f26114d = C16311C.TIME_UNSET;

        public a(Choreographer choreographer, DisplayManager displayManager) {
            this.f26111a = choreographer;
            this.f26112b = displayManager;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo10187a();

        /* JADX INFO: renamed from: b */
        public abstract void mo10188b();

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayAdded(int i10) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public final void onDisplayRemoved(int i10) {
        }
    }
}
