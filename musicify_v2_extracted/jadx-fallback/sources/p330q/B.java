package p330q;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f68660a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f68661b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f68662c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f68663d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int[] f68664e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f68665f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final android.widget.TextView f68666g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final android.content.Context f68667h;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends q.B.c {
        public a() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends q.B.a {
        public b() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {
        public c() {
                r0 = this;
                r0.<init>()
                return
        }
    }

    static {
            android.graphics.RectF r0 = new android.graphics.RectF
            r0.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            return
    }

    public B(android.widget.TextView r3) {
            r2 = this;
            r2.<init>()
            r0 = 0
            r2.f68660a = r0
            r1 = -1082130432(0xffffffffbf800000, float:-1.0)
            r2.f68661b = r1
            r2.f68662c = r1
            r2.f68663d = r1
            int[] r1 = new int[r0]
            r2.f68664e = r1
            r2.f68665f = r0
            r2.f68666g = r3
            android.content.Context r3 = r3.getContext()
            r2.f68667h = r3
            q.B$b r2 = new q.B$b
            r2.<init>()
            return
    }

    public static int[] a(int[] r6) {
            int r0 = r6.length
            if (r0 != 0) goto L4
            goto L2e
        L4:
            java.util.Arrays.sort(r6)
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r2 = 0
            r3 = r2
        Le:
            if (r3 >= r0) goto L28
            r4 = r6[r3]
            if (r4 <= 0) goto L25
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            int r5 = java.util.Collections.binarySearch(r1, r5)
            if (r5 >= 0) goto L25
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r1.add(r4)
        L25:
            int r3 = r3 + 1
            goto Le
        L28:
            int r3 = r1.size()
            if (r0 != r3) goto L2f
        L2e:
            return r6
        L2f:
            int r6 = r1.size()
            int[] r0 = new int[r6]
        L35:
            if (r2 >= r6) goto L46
            java.lang.Object r3 = r1.get(r2)
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            r0[r2] = r3
            int r2 = r2 + 1
            goto L35
        L46:
            return r0
    }

    public final boolean b() {
            r0 = this;
            android.widget.TextView r0 = r0.f68666g
            boolean r0 = r0 instanceof p330q.C5732k
            r0 = r0 ^ 1
            return r0
    }
}
