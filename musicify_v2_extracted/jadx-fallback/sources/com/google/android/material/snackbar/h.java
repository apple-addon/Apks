package com.google.android.material.snackbar;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.google.android.material.snackbar.h f55083e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f55084a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.os.Handler f55085b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public com.google.android.material.snackbar.h.c f55086c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public com.google.android.material.snackbar.h.c f55087d;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.os.Handler.Callback {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ com.google.android.material.snackbar.h f55088a;

        public a(com.google.android.material.snackbar.h r1) {
                r0 = this;
                r0.<init>()
                r0.f55088a = r1
                return
        }

        @Override // android.os.Handler.Callback
        public final boolean handleMessage(android.os.Message r3) {
                r2 = this;
                int r0 = r3.what
                if (r0 == 0) goto L6
                r2 = 0
                return r2
            L6:
                com.google.android.material.snackbar.h r2 = r2.f55088a
                java.lang.Object r3 = r3.obj
                com.google.android.material.snackbar.h$c r3 = (com.google.android.material.snackbar.h.c) r3
                java.lang.Object r0 = r2.f55084a
                monitor-enter(r0)
                com.google.android.material.snackbar.h$c r1 = r2.f55086c     // Catch: java.lang.Throwable -> L18
                if (r1 == r3) goto L1a
                com.google.android.material.snackbar.h$c r1 = r2.f55087d     // Catch: java.lang.Throwable -> L18
                if (r1 != r3) goto L1e
                goto L1a
            L18:
                r2 = move-exception
                goto L21
            L1a:
                r1 = 2
                r2.a(r3, r1)     // Catch: java.lang.Throwable -> L18
            L1e:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                r2 = 1
                return r2
            L21:
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
                throw r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {
        void a();

        void b(int r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.ref.WeakReference<com.google.android.material.snackbar.h.b> f55089a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f55090b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f55091c;

        public c(int r2, com.google.android.material.snackbar.BaseTransientBottomBar.c r3) {
                r1 = this;
                r1.<init>()
                java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
                r0.<init>(r3)
                r1.f55089a = r0
                r1.f55090b = r2
                return
        }
    }

    public h() {
            r3 = this;
            r3.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r3.f55084a = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            com.google.android.material.snackbar.h$a r2 = new com.google.android.material.snackbar.h$a
            r2.<init>(r3)
            r0.<init>(r1, r2)
            r3.f55085b = r0
            return
    }

    public static com.google.android.material.snackbar.h b() {
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.f55083e
            if (r0 != 0) goto Lb
            com.google.android.material.snackbar.h r0 = new com.google.android.material.snackbar.h
            r0.<init>()
            com.google.android.material.snackbar.h.f55083e = r0
        Lb:
            com.google.android.material.snackbar.h r0 = com.google.android.material.snackbar.h.f55083e
            return r0
    }

    public final boolean a(com.google.android.material.snackbar.h.c r2, int r3) {
            r1 = this;
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r0 = r2.f55089a
            java.lang.Object r0 = r0.get()
            com.google.android.material.snackbar.h$b r0 = (com.google.android.material.snackbar.h.b) r0
            if (r0 == 0) goto L14
            android.os.Handler r1 = r1.f55085b
            r1.removeCallbacksAndMessages(r2)
            r0.b(r3)
            r1 = 1
            return r1
        L14:
            r1 = 0
            return r1
    }

    public final boolean c(com.google.android.material.snackbar.h.b r1) {
            r0 = this;
            com.google.android.material.snackbar.h$c r0 = r0.f55086c
            if (r0 == 0) goto L10
            if (r1 == 0) goto L10
            java.lang.ref.WeakReference<com.google.android.material.snackbar.h$b> r0 = r0.f55089a
            java.lang.Object r0 = r0.get()
            if (r0 != r1) goto L10
            r0 = 1
            return r0
        L10:
            r0 = 0
            return r0
    }

    public final void d(com.google.android.material.snackbar.BaseTransientBottomBar.c r3) {
            r2 = this;
            java.lang.Object r0 = r2.f55084a
            monitor-enter(r0)
            boolean r3 = r2.c(r3)     // Catch: java.lang.Throwable -> L18
            if (r3 == 0) goto L1a
            com.google.android.material.snackbar.h$c r3 = r2.f55086c     // Catch: java.lang.Throwable -> L18
            boolean r1 = r3.f55091c     // Catch: java.lang.Throwable -> L18
            if (r1 != 0) goto L1a
            r1 = 1
            r3.f55091c = r1     // Catch: java.lang.Throwable -> L18
            android.os.Handler r2 = r2.f55085b     // Catch: java.lang.Throwable -> L18
            r2.removeCallbacksAndMessages(r3)     // Catch: java.lang.Throwable -> L18
            goto L1a
        L18:
            r2 = move-exception
            goto L1c
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            return
        L1c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L18
            throw r2
    }

    public final void e(com.google.android.material.snackbar.BaseTransientBottomBar.c r3) {
            r2 = this;
            java.lang.Object r0 = r2.f55084a
            monitor-enter(r0)
            boolean r3 = r2.c(r3)     // Catch: java.lang.Throwable -> L16
            if (r3 == 0) goto L18
            com.google.android.material.snackbar.h$c r3 = r2.f55086c     // Catch: java.lang.Throwable -> L16
            boolean r1 = r3.f55091c     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L18
            r1 = 0
            r3.f55091c = r1     // Catch: java.lang.Throwable -> L16
            r2.f(r3)     // Catch: java.lang.Throwable -> L16
            goto L18
        L16:
            r2 = move-exception
            goto L1a
        L18:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            return
        L1a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L16
            throw r2
    }

    public final void f(com.google.android.material.snackbar.h.c r3) {
            r2 = this;
            int r0 = r3.f55090b
            r1 = -2
            if (r0 != r1) goto L6
            return
        L6:
            if (r0 <= 0) goto L9
            goto L11
        L9:
            r1 = -1
            if (r0 != r1) goto Lf
            r0 = 1500(0x5dc, float:2.102E-42)
            goto L11
        Lf:
            r0 = 2750(0xabe, float:3.854E-42)
        L11:
            android.os.Handler r2 = r2.f55085b
            r2.removeCallbacksAndMessages(r3)
            r1 = 0
            android.os.Message r3 = android.os.Message.obtain(r2, r1, r3)
            long r0 = (long) r0
            r2.sendMessageDelayed(r3, r0)
            return
    }
}
