package p457W;

import android.os.Trace;
import android.view.Choreographer;
import android.view.Display;
import android.view.View;
import java.util.PriorityQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p422U3.C6598o;

/* JADX INFO: renamed from: W.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class ViewOnAttachStateChangeListenerC7314a implements InterfaceC7289G0, InterfaceC7293I0, View.OnAttachStateChangeListener, Runnable, Choreographer.FrameCallback {

    /* JADX INFO: renamed from: h */
    public static long f24769h;

    /* JADX INFO: renamed from: a */
    public final View f24770a;

    /* JADX INFO: renamed from: c */
    public boolean f24772c;

    /* JADX INFO: renamed from: f */
    public boolean f24775f;

    /* JADX INFO: renamed from: g */
    public long f24776g;

    /* JADX INFO: renamed from: b */
    public final PriorityQueue<C7295J0> f24771b = new PriorityQueue<>(11, new C6598o(1));

    /* JADX INFO: renamed from: d */
    public final Choreographer f24773d = Choreographer.getInstance();

    /* JADX INFO: renamed from: e */
    public final a f24774e = new a();

    /* JADX INFO: renamed from: W.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC7287F0 {

        /* JADX INFO: renamed from: a */
        public boolean f24777a;

        /* JADX INFO: renamed from: b */
        public long f24778b;

        @Override // p457W.InterfaceC7287F0
        /* JADX INFO: renamed from: a */
        public final long mo9753a() {
            if (this.f24777a) {
                return Long.MAX_VALUE;
            }
            return Math.max(0L, this.f24778b - System.nanoTime());
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0040  */
    public ViewOnAttachStateChangeListenerC7314a(View view) {
        float refreshRate;
        this.f24770a = view;
        if (f24769h == 0) {
            Display display = view.getDisplay();
            if (!view.isInEditMode() && display != null) {
                refreshRate = display.getRefreshRate();
                refreshRate = refreshRate < 30.0f ? 60.0f : refreshRate;
            }
            f24769h = (long) (1000000000 / refreshRate);
        }
        view.addOnAttachStateChangeListener(this);
        if (view.isAttachedToWindow()) {
            this.f24775f = true;
        }
    }

    @Override // p457W.InterfaceC7293I0
    /* JADX INFO: renamed from: b */
    public final void mo9757b(C7283D0.a aVar) {
        this.f24771b.add(new C7295J0(0, aVar));
        if (this.f24772c) {
            return;
        }
        this.f24772c = true;
        this.f24770a.post(this);
    }

    @Override // p457W.InterfaceC7293I0
    /* JADX INFO: renamed from: c */
    public final void mo9758c(C7283D0.a aVar) {
        this.f24771b.add(new C7295J0(1, aVar));
        if (this.f24772c) {
            return;
        }
        this.f24772c = true;
        this.f24770a.post(this);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m9775d() {
        a aVar = this.f24774e;
        long jMo9753a = aVar.mo9753a();
        Trace.setCounter("compose:lazy:prefetch:available_time_nanos", jMo9753a);
        boolean z10 = true;
        if (jMo9753a > 0) {
            PriorityQueue<C7295J0> priorityQueue = this.f24771b;
            C7295J0 c7295j0Peek = priorityQueue.peek();
            C19981l.m26522d(c7295j0Peek);
            if (!c7295j0Peek.f24741b.mo9744d(aVar)) {
                priorityQueue.poll();
                z10 = false;
            }
            aVar.f24777a = false;
        }
        return z10;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j10) {
        if (this.f24775f) {
            this.f24776g = j10;
            this.f24770a.post(this);
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.f24775f = true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        this.f24775f = false;
        this.f24770a.removeCallbacks(this);
        this.f24773d.removeFrameCallback(this);
    }

    @Override // java.lang.Runnable
    public final void run() {
        PriorityQueue<C7295J0> priorityQueue = this.f24771b;
        if (!priorityQueue.isEmpty() && this.f24772c && this.f24775f) {
            View view = this.f24770a;
            if (view.getWindowVisibility() == 0) {
                long nanos = TimeUnit.MILLISECONDS.toNanos(view.getDrawingTime());
                boolean z10 = System.nanoTime() > (((long) 2) * f24769h) + nanos;
                a aVar = this.f24774e;
                aVar.f24777a = z10;
                aVar.f24778b = Math.max(this.f24776g, nanos) + f24769h;
                boolean zM9775d = false;
                while (!priorityQueue.isEmpty() && !zM9775d) {
                    if (aVar.f24777a) {
                        Trace.beginSection("compose:lazy:prefetch:idle_frame");
                        try {
                            zM9775d = m9775d();
                            Trace.endSection();
                        } catch (Throwable th2) {
                            Trace.endSection();
                            throw th2;
                        }
                    } else {
                        zM9775d = m9775d();
                    }
                }
                if (zM9775d) {
                    this.f24773d.postFrameCallback(this);
                } else {
                    this.f24772c = false;
                }
                Trace.setCounter("compose:lazy:prefetch:available_time_nanos", 0L);
                return;
            }
        }
        this.f24772c = false;
    }
}
