package p215k2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f61785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.util.ArrayList<p215k2.j> f61786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList<p215k2.t> f61787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final java.util.ArrayList<p215k2.j> f61788d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public java.lang.CharSequence f61789e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public java.lang.CharSequence f61790f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public android.app.PendingIntent f61791g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.core.graphics.drawable.IconCompat f61792h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f61793i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f61794j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f61795k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public p215k2.o f61796m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public java.lang.String f61797n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f61798o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f61799p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public android.os.Bundle f61800q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f61801r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f61802s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public java.lang.String f61803t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f61804u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f61805v;
    public final android.app.Notification w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @java.lang.Deprecated
    public final java.util.ArrayList<java.lang.String> f61806x;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {
        public static android.media.AudioAttributes a(android.media.AudioAttributes.Builder r0) {
                android.media.AudioAttributes r0 = r0.build()
                return r0
        }

        public static android.media.AudioAttributes.Builder b() {
                android.media.AudioAttributes$Builder r0 = new android.media.AudioAttributes$Builder
                r0.<init>()
                return r0
        }

        public static android.media.AudioAttributes.Builder c(android.media.AudioAttributes.Builder r0, int r1) {
                android.media.AudioAttributes$Builder r0 = r0.setContentType(r1)
                return r0
        }

        public static android.media.AudioAttributes.Builder d(android.media.AudioAttributes.Builder r0, int r1) {
                android.media.AudioAttributes$Builder r0 = r0.setUsage(r1)
                return r0
        }
    }

    public m(android.content.Context r4, java.lang.String r5) {
            r3 = this;
            r3.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f61786b = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f61787c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.f61788d = r0
            r0 = 1
            r3.f61795k = r0
            r1 = 0
            r3.f61799p = r1
            r3.f61801r = r1
            r3.f61802s = r1
            r3.f61804u = r1
            android.app.Notification r2 = new android.app.Notification
            r2.<init>()
            r3.w = r2
            r3.f61785a = r4
            r3.f61803t = r5
            long r4 = java.lang.System.currentTimeMillis()
            r2.when = r4
            r4 = -1
            r2.audioStreamType = r4
            r3.f61794j = r1
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.f61806x = r4
            r3.f61805v = r0
            return
    }

    public static java.lang.CharSequence b(java.lang.CharSequence r2) {
            if (r2 != 0) goto L3
            return r2
        L3:
            int r0 = r2.length()
            r1 = 5120(0x1400, float:7.175E-42)
            if (r0 <= r1) goto L10
            r0 = 0
            java.lang.CharSequence r2 = r2.subSequence(r0, r1)
        L10:
            return r2
    }

    public final android.app.Notification a() {
            r2 = this;
            k2.p r0 = new k2.p
            r0.<init>(r2)
            k2.m r2 = r0.f61809b
            k2.o r1 = r2.f61796m
            if (r1 == 0) goto Le
            r1.b(r0)
        Le:
            android.app.Notification$Builder r0 = r0.f61808a
            android.app.Notification r0 = r0.build()
            if (r1 == 0) goto L1b
            k2.o r2 = r2.f61796m
            r2.getClass()
        L1b:
            if (r1 == 0) goto L24
            android.os.Bundle r2 = r0.extras
            if (r2 == 0) goto L24
            r1.a(r2)
        L24:
            return r0
    }

    public final void c(java.lang.CharSequence r1) {
            r0 = this;
            java.lang.CharSequence r1 = b(r1)
            r0.f61790f = r1
            return
    }

    public final void d(int r1, boolean r2) {
            r0 = this;
            android.app.Notification r0 = r0.w
            if (r2 == 0) goto La
            int r2 = r0.flags
            r1 = r1 | r2
            r0.flags = r1
            return
        La:
            int r2 = r0.flags
            int r1 = ~r1
            r1 = r1 & r2
            r0.flags = r1
            return
    }

    public final void e(android.graphics.Bitmap r3) {
            r2 = this;
            if (r3 != 0) goto L4
            r3 = 0
            goto Ld
        L4:
            androidx.core.graphics.drawable.IconCompat r0 = new androidx.core.graphics.drawable.IconCompat
            r1 = 1
            r0.<init>(r1)
            r0.f30493b = r3
            r3 = r0
        Ld:
            r2.f61792h = r3
            return
    }

    public final void f(p215k2.o r2) {
            r1 = this;
            k2.o r0 = r1.f61796m
            if (r0 == r2) goto L11
            r1.f61796m = r2
            if (r2 == 0) goto L11
            k2.m r0 = r2.f61807a
            if (r0 == r1) goto L11
            r2.f61807a = r1
            r1.f(r2)
        L11:
            return
    }
}
