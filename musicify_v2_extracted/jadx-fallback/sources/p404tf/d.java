package p404tf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final tf.d.a f76257a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p404tf.b f76258b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final android.view.View f76259c;

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public android.window.OnBackInvokedCallback f76260a;

        public android.window.OnBackInvokedCallback a(p404tf.b r1) {
                r0 = this;
                java.util.Objects.requireNonNull(r1)
                tf.c r0 = new tf.c
                r0.<init>(r1)
                return r0
        }

        public void b(p404tf.b r2, android.view.View r3, boolean r4) {
                r1 = this;
                android.window.OnBackInvokedCallback r0 = r1.f76260a
                if (r0 == 0) goto L5
                goto Lb
            L5:
                android.window.OnBackInvokedDispatcher r3 = A1.t.a(r3)
                if (r3 != 0) goto Lc
            Lb:
                return
            Lc:
                android.window.OnBackInvokedCallback r2 = r1.a(r2)
                r1.f76260a = r2
                if (r4 == 0) goto L18
                r1 = 1000000(0xf4240, float:1.401298E-39)
                goto L19
            L18:
                r1 = 0
            L19:
                A1.u.b(r3, r1, r2)
                return
        }

        public void c(android.view.View r2) {
                r1 = this;
                android.window.OnBackInvokedDispatcher r2 = A1.t.a(r2)
                if (r2 != 0) goto L7
                return
            L7:
                android.window.OnBackInvokedCallback r0 = r1.f76260a
                p212k.o.b(r2, r0)
                r2 = 0
                r1.f76260a = r2
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends tf.d.a {

        /* JADX INFO: compiled from: MusicApp */
        public class a implements android.window.OnBackAnimationCallback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ p404tf.b f76261a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ tf.d.b f76262b;

            public a(tf.d.b r1, p404tf.b r2) {
                    r0 = this;
                    r0.<init>()
                    r0.f76262b = r1
                    r0.f76261a = r2
                    return
            }

            public final void onBackCancelled() {
                    r1 = this;
                    tf.d$b r0 = r1.f76262b
                    android.window.OnBackInvokedCallback r0 = r0.f76260a
                    if (r0 == 0) goto Lb
                    tf.b r1 = r1.f76261a
                    r1.b()
                Lb:
                    return
            }

            public final void onBackInvoked() {
                    r0 = this;
                    tf.b r0 = r0.f76261a
                    r0.d()
                    return
            }

            public final void onBackProgressed(android.window.BackEvent r2) {
                    r1 = this;
                    tf.d$b r0 = r1.f76262b
                    android.window.OnBackInvokedCallback r0 = r0.f76260a
                    if (r0 == 0) goto L10
                    tf.b r1 = r1.f76261a
                    e.b r0 = new e.b
                    r0.<init>(r2)
                    r1.a(r0)
                L10:
                    return
            }

            public final void onBackStarted(android.window.BackEvent r2) {
                    r1 = this;
                    tf.d$b r0 = r1.f76262b
                    android.window.OnBackInvokedCallback r0 = r0.f76260a
                    if (r0 == 0) goto L10
                    tf.b r1 = r1.f76261a
                    e.b r0 = new e.b
                    r0.<init>(r2)
                    r1.c(r0)
                L10:
                    return
            }
        }

        @Override // tf.d.a
        public final android.window.OnBackInvokedCallback a(p404tf.b r2) {
                r1 = this;
                tf.d$b$a r0 = new tf.d$b$a
                r0.<init>(r1, r2)
                return r0
        }
    }

    public d(p404tf.b r3, android.view.View r4) {
            r2 = this;
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            tf.d$b r0 = new tf.d$b
            r0.<init>()
            goto L1a
        Lf:
            r1 = 33
            if (r0 < r1) goto L19
            tf.d$a r0 = new tf.d$a
            r0.<init>()
            goto L1a
        L19:
            r0 = 0
        L1a:
            r2.f76257a = r0
            r2.f76258b = r3
            r2.f76259c = r4
            return
    }

    public final void a(boolean r3) {
            r2 = this;
            tf.d$a r0 = r2.f76257a
            if (r0 == 0) goto Lb
            android.view.View r1 = r2.f76259c
            tf.b r2 = r2.f76258b
            r0.b(r2, r1, r3)
        Lb:
            return
    }
}
