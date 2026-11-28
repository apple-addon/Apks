package Vc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Gc.e f24131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f24132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final java.util.ArrayList f24133c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.l f24134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lc.b f24135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f24136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f24137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.bumptech.glide.k<android.graphics.Bitmap> f24138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Vc.f.a f24139i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f24140j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Vc.f.a f24141k;
    public android.graphics.Bitmap l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Ic.m<android.graphics.Bitmap> f24142m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Vc.f.a f24143n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f24144o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f24145p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f24146q;

    /* JADX INFO: compiled from: MusicApp */
    public static class a extends p037bd.c<android.graphics.Bitmap> {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final android.os.Handler f24147d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f24148e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final long f24149f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public android.graphics.Bitmap f24150g;

        public a(android.os.Handler r1, int r2, long r3) {
                r0 = this;
                r0.<init>()
                r0.f24147d = r1
                r0.f24148e = r2
                r0.f24149f = r3
                return
        }

        @Override // p037bd.i
        public final void d(java.lang.Object r4) {
                r3 = this;
                android.graphics.Bitmap r4 = (android.graphics.Bitmap) r4
                r3.f24150g = r4
                r4 = 1
                android.os.Handler r0 = r3.f24147d
                android.os.Message r4 = r0.obtainMessage(r4, r3)
                long r1 = r3.f24149f
                r0.sendMessageAtTime(r4, r1)
                return
        }

        @Override // p037bd.i
        public final void g(android.graphics.drawable.Drawable r1) {
                r0 = this;
                r1 = 0
                r0.f24150g = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();
    }

    /* JADX INFO: compiled from: MusicApp */
    public class c implements android.os.Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Vc.f f24151a;

        public c(Vc.f r1) {
                r0 = this;
                r0.<init>()
                r0.f24151a = r1
                return
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                Vc.f r2 = r2.f24151a
                r1 = 1
                if (r0 != r1) goto Lf
                java.lang.Object r3 = r3.obj
                Vc.f$a r3 = (Vc.f.a) r3
                r2.b(r3)
                return r1
            Lf:
                r1 = 2
                if (r0 != r1) goto L1b
                java.lang.Object r3 = r3.obj
                Vc.f$a r3 = (Vc.f.a) r3
                com.bumptech.glide.l r2 = r2.f24134d
                r2.n(r3)
            L1b:
                r2 = 0
                return r2
        }
    }

    public f(com.bumptech.glide.c r5, Gc.e r6, int r7, int r8, Qc.b r9, android.graphics.Bitmap r10) {
            r4 = this;
            Lc.b r0 = r5.f52344a
            com.bumptech.glide.e r5 = r5.f52346c
            android.content.Context r1 = r5.getBaseContext()
            com.bumptech.glide.l r1 = com.bumptech.glide.c.d(r1)
            android.content.Context r5 = r5.getBaseContext()
            com.bumptech.glide.l r5 = com.bumptech.glide.c.d(r5)
            com.bumptech.glide.k r5 = r5.j()
            Kc.l$b r2 = Kc.l.f10846a
            ad.h r3 = new ad.h
            r3.<init>()
            ad.a r2 = r3.g(r2)
            ad.h r2 = (p015ad.h) r2
            ad.a r2 = r2.H()
            ad.h r2 = (p015ad.h) r2
            r3 = 1
            ad.a r2 = r2.A(r3)
            ad.h r2 = (p015ad.h) r2
            ad.a r7 = r2.t(r7, r8)
            com.bumptech.glide.k r5 = r5.J(r7)
            r4.<init>()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r4.f24133c = r7
            r4.f24134d = r1
            android.os.Handler r7 = new android.os.Handler
            android.os.Looper r8 = android.os.Looper.getMainLooper()
            Vc.f$c r1 = new Vc.f$c
            r1.<init>(r4)
            r7.<init>(r8, r1)
            r4.f24135e = r0
            r4.f24132b = r7
            r4.f24138h = r5
            r4.f24131a = r6
            r4.c(r9, r10)
            return
    }

    public final void a() {
            r7 = this;
            boolean r0 = r7.f24136f
            if (r0 == 0) goto L73
            boolean r0 = r7.f24137g
            if (r0 == 0) goto L9
            goto L73
        L9:
            Vc.f$a r0 = r7.f24143n
            r1 = 0
            if (r0 == 0) goto L14
            r7.f24143n = r1
            r7.b(r0)
            return
        L14:
            r0 = 1
            r7.f24137g = r0
            Gc.e r0 = r7.f24131a
            Gc.c r2 = r0.l
            int r3 = r2.f5267c
            if (r3 <= 0) goto L35
            int r4 = r0.f5290k
            if (r4 >= 0) goto L24
            goto L35
        L24:
            if (r4 < 0) goto L33
            if (r4 >= r3) goto L33
            java.util.ArrayList r2 = r2.f5269e
            java.lang.Object r2 = r2.get(r4)
            Gc.b r2 = (Gc.b) r2
            int r2 = r2.f5262i
            goto L36
        L33:
            r2 = -1
            goto L36
        L35:
            r2 = 0
        L36:
            long r3 = android.os.SystemClock.uptimeMillis()
            long r5 = (long) r2
            long r3 = r3 + r5
            r0.b()
            Vc.f$a r2 = new Vc.f$a
            int r5 = r0.f5290k
            android.os.Handler r6 = r7.f24132b
            r2.<init>(r6, r5, r3)
            r7.f24141k = r2
            com.bumptech.glide.k<android.graphics.Bitmap> r2 = r7.f24138h
            dd.d r3 = new dd.d
            double r4 = java.lang.Math.random()
            java.lang.Double r4 = java.lang.Double.valueOf(r4)
            r3.<init>(r4)
            ad.h r4 = new ad.h
            r4.<init>()
            ad.a r3 = r4.z(r3)
            ad.h r3 = (p015ad.h) r3
            com.bumptech.glide.k r2 = r2.J(r3)
            com.bumptech.glide.k r0 = r2.S(r0)
            Vc.f$a r7 = r7.f24141k
            ed.e$a r2 = p103ed.e.f57228a
            r0.P(r7, r1, r0, r2)
        L73:
            return
    }

    public final void b(Vc.f.a r6) {
            r5 = this;
            r0 = 0
            r5.f24137g = r0
            boolean r0 = r5.f24140j
            r1 = 2
            android.os.Handler r2 = r5.f24132b
            if (r0 == 0) goto L12
            android.os.Message r5 = r2.obtainMessage(r1, r6)
            r5.sendToTarget()
            return
        L12:
            boolean r0 = r5.f24136f
            if (r0 != 0) goto L19
            r5.f24143n = r6
            return
        L19:
            android.graphics.Bitmap r0 = r6.f24150g
            if (r0 == 0) goto L4c
            android.graphics.Bitmap r0 = r5.l
            if (r0 == 0) goto L29
            Lc.b r3 = r5.f24135e
            r3.c(r0)
            r0 = 0
            r5.l = r0
        L29:
            Vc.f$a r0 = r5.f24139i
            r5.f24139i = r6
            java.util.ArrayList r6 = r5.f24133c
            int r3 = r6.size()
            int r3 = r3 + (-1)
        L35:
            if (r3 < 0) goto L43
            java.lang.Object r4 = r6.get(r3)
            Vc.f$b r4 = (Vc.f.b) r4
            r4.a()
            int r3 = r3 + (-1)
            goto L35
        L43:
            if (r0 == 0) goto L4c
            android.os.Message r6 = r2.obtainMessage(r1, r0)
            r6.sendToTarget()
        L4c:
            r5.a()
            return
    }

    public final void c(Ic.m<android.graphics.Bitmap> r4, android.graphics.Bitmap r5) {
            r3 = this;
            java.lang.String r0 = "Argument must not be null"
            P0.o.h(r4, r0)
            r3.f24142m = r4
            P0.o.h(r5, r0)
            r3.l = r5
            com.bumptech.glide.k<android.graphics.Bitmap> r0 = r3.f24138h
            ad.h r1 = new ad.h
            r1.<init>()
            r2 = 1
            ad.a r4 = r1.E(r4, r2)
            com.bumptech.glide.k r4 = r0.J(r4)
            r3.f24138h = r4
            int r4 = p103ed.l.c(r5)
            r3.f24144o = r4
            int r4 = r5.getWidth()
            r3.f24145p = r4
            int r4 = r5.getHeight()
            r3.f24146q = r4
            return
    }
}
