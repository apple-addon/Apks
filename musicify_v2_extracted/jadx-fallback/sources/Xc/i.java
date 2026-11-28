package Xc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements android.os.Handler.Callback {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Xc.i.a f26297f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile com.bumptech.glide.l f26298a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Xc.i.b f26299b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F.C1093a<android.view.View, androidx.fragment.app.ComponentCallbacksC2867o> f26300c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.apple.android.music.library3.W f26301d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Xc.g f26302e;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements Xc.i.b {
        @Override // Xc.i.b
        public final com.bumptech.glide.l a(com.bumptech.glide.c r1, Xc.d r2, Xc.j r3, android.content.Context r4) {
                r0 = this;
                com.bumptech.glide.l r0 = new com.bumptech.glide.l
                r0.<init>(r1, r2, r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        com.bumptech.glide.l a(com.bumptech.glide.c r1, Xc.d r2, Xc.j r3, android.content.Context r4);
    }

    static {
            Xc.i$a r0 = new Xc.i$a
            r0.<init>()
            Xc.i.f26297f = r0
            return
    }

    public i(Xc.i.b r2) {
            r1 = this;
            r1.<init>()
            F.a r0 = new F.a
            r0.<init>()
            r1.f26300c = r0
            if (r2 == 0) goto Ld
            goto Lf
        Ld:
            Xc.i$a r2 = Xc.i.f26297f
        Lf:
            r1.f26299b = r2
            Xc.g r0 = new Xc.g
            r0.<init>(r2)
            r1.f26302e = r0
            java.io.File r2 = Rc.s.f17141d
            com.apple.android.music.library3.W r2 = new com.apple.android.music.library3.W
            r2.<init>()
            r1.f26301d = r2
            return
    }

    public static android.app.Activity a(android.content.Context r1) {
            boolean r0 = r1 instanceof android.app.Activity
            if (r0 == 0) goto L7
            android.app.Activity r1 = (android.app.Activity) r1
            return r1
        L7:
            boolean r0 = r1 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L16
            android.content.ContextWrapper r1 = (android.content.ContextWrapper) r1
            android.content.Context r1 = r1.getBaseContext()
            android.app.Activity r1 = a(r1)
            return r1
        L16:
            r1 = 0
            return r1
    }

    public static void b(java.util.List r2, F.C1093a r3) {
            if (r2 != 0) goto L3
            goto L33
        L3:
            java.util.Iterator r2 = r2.iterator()
        L7:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            androidx.fragment.app.o r0 = (androidx.fragment.app.ComponentCallbacksC2867o) r0
            if (r0 == 0) goto L7
            android.view.View r1 = r0.getView()
            if (r1 != 0) goto L1c
            goto L7
        L1c:
            android.view.View r1 = r0.getView()
            r3.put(r1, r0)
            androidx.fragment.app.G r0 = r0.getChildFragmentManager()
            androidx.fragment.app.Q r0 = r0.f30883c
            java.util.List r0 = r0.f()
            java.util.List r0 = (java.util.List) r0
            b(r0, r3)
            goto L7
        L33:
            return
    }

    public final com.bumptech.glide.l c(android.content.Context r6) {
            r5 = this;
            if (r6 == 0) goto L6a
            char[] r0 = p103ed.l.f57242a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            if (r0 != r1) goto L37
            boolean r0 = r6 instanceof android.app.Application
            if (r0 != 0) goto L37
            boolean r0 = r6 instanceof androidx.fragment.app.ActivityC2871t
            if (r0 == 0) goto L1d
            androidx.fragment.app.t r6 = (androidx.fragment.app.ActivityC2871t) r6
            com.bumptech.glide.l r5 = r5.d(r6)
            return r5
        L1d:
            boolean r0 = r6 instanceof android.content.ContextWrapper
            if (r0 == 0) goto L37
            r0 = r6
            android.content.ContextWrapper r0 = (android.content.ContextWrapper) r0
            android.content.Context r1 = r0.getBaseContext()
            android.content.Context r1 = r1.getApplicationContext()
            if (r1 == 0) goto L37
            android.content.Context r6 = r0.getBaseContext()
            com.bumptech.glide.l r5 = r5.c(r6)
            return r5
        L37:
            com.bumptech.glide.l r0 = r5.f26298a
            if (r0 != 0) goto L67
            monitor-enter(r5)
            com.bumptech.glide.l r0 = r5.f26298a     // Catch: java.lang.Throwable -> L61
            if (r0 != 0) goto L63
            android.content.Context r0 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L61
            com.bumptech.glide.c r0 = com.bumptech.glide.c.a(r0)     // Catch: java.lang.Throwable -> L61
            Xc.i$b r1 = r5.f26299b     // Catch: java.lang.Throwable -> L61
            M5.c r2 = new M5.c     // Catch: java.lang.Throwable -> L61
            r3 = 3
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L61
            Oc.c r3 = new Oc.c     // Catch: java.lang.Throwable -> L61
            r4 = 4
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L61
            android.content.Context r6 = r6.getApplicationContext()     // Catch: java.lang.Throwable -> L61
            com.bumptech.glide.l r6 = r1.a(r0, r2, r3, r6)     // Catch: java.lang.Throwable -> L61
            r5.f26298a = r6     // Catch: java.lang.Throwable -> L61
            goto L63
        L61:
            r6 = move-exception
            goto L65
        L63:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            goto L67
        L65:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L61
            throw r6
        L67:
            com.bumptech.glide.l r5 = r5.f26298a
            return r5
        L6a:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "You cannot start a load on a null Context"
            r5.<init>(r6)
            throw r5
    }

    public final com.bumptech.glide.l d(androidx.fragment.app.ActivityC2871t r11) {
            r10 = this;
            char[] r0 = p103ed.l.f57242a
            android.os.Looper r0 = android.os.Looper.myLooper()
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r2 = 0
            r3 = 1
            if (r0 != r1) goto L10
            r0 = r3
            goto L11
        L10:
            r0 = r2
        L11:
            if (r0 != 0) goto L1c
            android.content.Context r11 = r11.getApplicationContext()
            com.bumptech.glide.l r10 = r10.c(r11)
            return r10
        L1c:
            boolean r0 = r11.isDestroyed()
            if (r0 != 0) goto L4d
            com.apple.android.music.library3.W r0 = r10.f26301d
            r0.getClass()
            android.app.Activity r0 = a(r11)
            if (r0 == 0) goto L36
            boolean r0 = r0.isFinishing()
            if (r0 != 0) goto L34
            goto L36
        L34:
            r9 = r2
            goto L37
        L36:
            r9 = r3
        L37:
            android.content.Context r0 = r11.getApplicationContext()
            com.bumptech.glide.c r6 = com.bumptech.glide.c.a(r0)
            androidx.fragment.app.H r8 = r11.M()
            Xc.g r4 = r10.f26302e
            androidx.lifecycle.D r7 = r11.f61764a
            r5 = r11
            com.bumptech.glide.l r10 = r4.a(r5, r6, r7, r8, r9)
            return r10
        L4d:
            java.lang.IllegalArgumentException r10 = new java.lang.IllegalArgumentException
            java.lang.String r11 = "You cannot start a load for a destroyed activity"
            r10.<init>(r11)
            throw r10
    }

    @Override // android.os.Handler.Callback
    @java.lang.Deprecated
    public final boolean handleMessage(android.os.Message r1) {
            r0 = this;
            r0 = 0
            return r0
    }
}
