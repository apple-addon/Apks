package Q2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.lang.ThreadLocal<Q2.a> f15611f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F.b0<Q2.a.b, java.lang.Long> f15612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<Q2.a.b> f15613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Q2.a.C0164a f15614c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Q2.a.d f15615d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f15616e;

    /* JADX INFO: renamed from: Q2.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public class C0164a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Q2.a f15617a;

        public C0164a(Q2.a r1) {
                r0 = this;
                r0.<init>()
                r0.f15617a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        boolean a(long r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Q2.a.C0164a f15618a;

        public c(Q2.a.C0164a r1) {
                r0 = this;
                r0.<init>()
                r0.f15618a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d extends Q2.a.c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.view.Choreographer f15619b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Q2.a.d.ChoreographerFrameCallbackC0165a f15620c;

        /* JADX INFO: renamed from: Q2.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class ChoreographerFrameCallbackC0165a implements android.view.Choreographer.FrameCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Q2.a.d f15621a;

            public ChoreographerFrameCallbackC0165a(Q2.a.d r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f15621a = r1
                    return
            }

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long r9) {
                    r8 = this;
                    Q2.a$d r8 = r8.f15621a
                    Q2.a$a r8 = r8.f15618a
                    r8.getClass()
                    long r9 = android.os.SystemClock.uptimeMillis()
                    Q2.a r8 = r8.f15617a
                    long r0 = android.os.SystemClock.uptimeMillis()
                    r2 = 0
                    r3 = r2
                L13:
                    java.util.ArrayList<Q2.a$b> r4 = r8.f15613b
                    int r5 = r4.size()
                    if (r3 >= r5) goto L40
                    java.lang.Object r4 = r4.get(r3)
                    Q2.a$b r4 = (Q2.a.b) r4
                    if (r4 != 0) goto L24
                    goto L3d
                L24:
                    F.b0<Q2.a$b, java.lang.Long> r5 = r8.f15612a
                    java.lang.Object r6 = r5.get(r4)
                    java.lang.Long r6 = (java.lang.Long) r6
                    if (r6 != 0) goto L2f
                    goto L3a
                L2f:
                    long r6 = r6.longValue()
                    int r6 = (r6 > r0 ? 1 : (r6 == r0 ? 0 : -1))
                    if (r6 >= 0) goto L3d
                    r5.remove(r4)
                L3a:
                    r4.a(r9)
                L3d:
                    int r3 = r3 + 1
                    goto L13
                L40:
                    boolean r9 = r8.f15616e
                    if (r9 == 0) goto L5a
                    int r9 = r4.size()
                    int r9 = r9 + (-1)
                L4a:
                    if (r9 < 0) goto L58
                    java.lang.Object r10 = r4.get(r9)
                    if (r10 != 0) goto L55
                    r4.remove(r9)
                L55:
                    int r9 = r9 + (-1)
                    goto L4a
                L58:
                    r8.f15616e = r2
                L5a:
                    int r9 = r4.size()
                    if (r9 <= 0) goto L76
                    Q2.a$d r9 = r8.f15615d
                    if (r9 != 0) goto L6d
                    Q2.a$d r9 = new Q2.a$d
                    Q2.a$a r10 = r8.f15614c
                    r9.<init>(r10)
                    r8.f15615d = r9
                L6d:
                    Q2.a$d r8 = r8.f15615d
                    Q2.a$d$a r9 = r8.f15620c
                    android.view.Choreographer r8 = r8.f15619b
                    r8.postFrameCallback(r9)
                L76:
                    return
            }
        }

        public d(Q2.a.C0164a r1) {
                r0 = this;
                r0.<init>(r1)
                android.view.Choreographer r1 = android.view.Choreographer.getInstance()
                r0.f15619b = r1
                Q2.a$d$a r1 = new Q2.a$d$a
                r1.<init>(r0)
                r0.f15620c = r1
                return
        }
    }

    static {
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            Q2.a.f15611f = r0
            return
    }

    public a() {
            r1 = this;
            r1.<init>()
            F.b0 r0 = new F.b0
            r0.<init>()
            r1.f15612a = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f15613b = r0
            Q2.a$a r0 = new Q2.a$a
            r0.<init>(r1)
            r1.f15614c = r0
            r0 = 0
            r1.f15616e = r0
            return
    }
}
