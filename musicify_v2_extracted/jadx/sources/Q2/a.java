package Q2;

import F.b0;
import android.os.SystemClock;
import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final ThreadLocal<a> f15611f = new ThreadLocal<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public d f15615d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b0<b, Long> f15612a = new b0<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList<b> f15613b = new ArrayList<>();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0164a f15614c = new C0164a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15616e = false;

    /* JADX INFO: renamed from: Q2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0164a {
        public C0164a() {
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(long j10);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0164a f15618a;

        public c(C0164a c0164a) {
            this.f15618a = c0164a;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Choreographer f15619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ChoreographerFrameCallbackC0165a f15620c;

        /* JADX INFO: renamed from: Q2.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class ChoreographerFrameCallbackC0165a implements Choreographer.FrameCallback {
            public ChoreographerFrameCallbackC0165a() {
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                ArrayList<b> arrayList;
                C0164a c0164a = d.this.f15618a;
                c0164a.getClass();
                long jUptimeMillis = SystemClock.uptimeMillis();
                a aVar = a.this;
                long jUptimeMillis2 = SystemClock.uptimeMillis();
                int i10 = 0;
                while (true) {
                    arrayList = aVar.f15613b;
                    if (i10 >= arrayList.size()) {
                        break;
                    }
                    b bVar = arrayList.get(i10);
                    if (bVar != null) {
                        b0<b, Long> b0Var = aVar.f15612a;
                        Long l = b0Var.get(bVar);
                        if (l == null) {
                            bVar.a(jUptimeMillis);
                        } else if (l.longValue() < jUptimeMillis2) {
                            b0Var.remove(bVar);
                            bVar.a(jUptimeMillis);
                        }
                    }
                    i10++;
                }
                if (aVar.f15616e) {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        if (arrayList.get(size) == null) {
                            arrayList.remove(size);
                        }
                    }
                    aVar.f15616e = false;
                }
                if (arrayList.size() > 0) {
                    if (aVar.f15615d == null) {
                        aVar.f15615d = new d(aVar.f15614c);
                    }
                    d dVar = aVar.f15615d;
                    dVar.f15619b.postFrameCallback(dVar.f15620c);
                }
            }
        }

        public d(C0164a c0164a) {
            super(c0164a);
            this.f15619b = Choreographer.getInstance();
            this.f15620c = new ChoreographerFrameCallbackC0165a();
        }
    }
}
