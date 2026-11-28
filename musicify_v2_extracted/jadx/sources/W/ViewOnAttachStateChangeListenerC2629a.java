package W;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: W.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC2629a implements G0, I0, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static long f24449h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f24450a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f24452c;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24455f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f24456g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PriorityQueue<J0> f24451b = new PriorityQueue<>(11, new U3.o(1));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Choreographer f24453d = Choreographer.getInstance();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0255a f24454e = new C0255a();

    /* JADX INFO: renamed from: W.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0255a implements F0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public boolean f24457a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f24458b;

        @Override // W.F0
        public final long a() {
            if (this.f24457a) {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, this.f24458b - System.nanoTime());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public ViewOnAttachStateChangeListenerC2629a(View view) {
        float refreshRate;
        this.f24450a = view;
        if (f24449h == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f24449h = (long) (1000000000 / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.f24455f = true;
        }
    }

    @Override // W.I0
    public final void b(D0.a aVar) {
        this.f24451b.add(new J0(0, aVar));
        if (this.f24452c) {
            return;
        }
        this.f24452c = true;
        this.f24450a.post(this);
    }

    @Override // W.I0
    public final void c(D0.a aVar) {
        this.f24451b.add(new J0(1, aVar));
        if (this.f24452c) {
            return;
        }
        this.f24452c = true;
        this.f24450a.post(this);
    }

    public final boolean d() {
        C0255a c0255a = this.f24454e;
        long jA = c0255a.a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jA);
        boolean z10 = true;
        if (jA > 0) {
            PriorityQueue<J0> priorityQueue = this.f24451b;
            J0 j0Peek = priorityQueue.peek();
            kotlin.jvm.internal.l.d(j0Peek);
            if (!j0Peek.f24421b.d(c0255a)) {
                priorityQueue.poll();
                z10 = false;
            }
            c0255a.f24457a = false;
        }
        return z10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        if (this.f24455f) {
            this.f24456g = j10;
            this.f24450a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f24455f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f24455f = false;
        this.f24450a.removeCallbacks(this);
        this.f24453d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue<J0> priorityQueue = this.f24451b;
        if (!priorityQueue.isEmpty() && this.f24452c && this.f24455f) {
            View view = this.f24450a;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z10 = System.nanoTime() > (((long) 2) * f24449h) + nanos;
                C0255a c0255a = this.f24454e;
                c0255a.f24457a = z10;
                c0255a.f24458b = Math.max(this.f24456g, nanos) + f24449h;
                boolean zD = false;
                while (!priorityQueue.isEmpty() && !zD) {
                    if (c0255a.f24457a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zD = d();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    } else {
                        zD = d();
                    }
                }
                if (zD) {
                    this.f24453d.postFrameCallback(this);
                } else {
                    this.f24452c = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.f24452c = false;
    }
}
