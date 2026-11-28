package p468x2;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class U {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public x2.U.c f82808a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p272n2.b f82809a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p272n2.b f82810b;

        public a(android.view.WindowInsetsAnimation.Bounds r2) {
                r1 = this;
                r1.<init>()
                android.graphics.Insets r0 = r2.getLowerBound()
                n2.b r0 = p272n2.b.b(r0)
                r1.f82809a = r0
                android.graphics.Insets r2 = r2.getUpperBound()
                n2.b r2 = p272n2.b.b(r2)
                r1.f82810b = r2
                return
        }

        public a(p272n2.b r1, p272n2.b r2) {
                r0 = this;
                r0.<init>()
                r0.f82809a = r1
                r0.f82810b = r2
                return
        }

        public final java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Bounds{lower="
                r0.<init>(r1)
                n2.b r1 = r2.f82809a
                r0.append(r1)
                java.lang.String r1 = " upper="
                r0.append(r1)
                n2.b r2 = r2.f82810b
                r0.append(r2)
                java.lang.String r2 = "}"
                r0.append(r2)
                java.lang.String r2 = r0.toString()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static abstract class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f82811a;

        public b(int r1) {
                r0 = this;
                r0.<init>()
                r0.f82811a = r1
                return
        }

        public void a(p468x2.U r1) {
                r0 = this;
                return
        }

        public void b() {
                r0 = this;
                return
        }

        public abstract p468x2.V c(p468x2.V r1, java.util.List<p468x2.U> r2);

        public abstract x2.U.a d(p468x2.U r1, x2.U.a r2);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c extends x2.U.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.view.WindowInsetsAnimation f82812a;

        /* JADX INFO: compiled from: MusicApp */
        public static class a extends android.view.WindowInsetsAnimation.Callback {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final x2.U.b f82813a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public java.util.List<p468x2.U> f82814b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public java.util.ArrayList<p468x2.U> f82815c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            public final java.util.HashMap<android.view.WindowInsetsAnimation, p468x2.U> f82816d;

            public a(x2.U.b r2) {
                    r1 = this;
                    int r0 = r2.f82811a
                    r1.<init>(r0)
                    java.util.HashMap r0 = new java.util.HashMap
                    r0.<init>()
                    r1.f82816d = r0
                    r1.f82813a = r2
                    return
            }

            public final p468x2.U a(android.view.WindowInsetsAnimation r8) {
                    r7 = this;
                    java.util.HashMap<android.view.WindowInsetsAnimation, x2.U> r7 = r7.f82816d
                    java.lang.Object r0 = r7.get(r8)
                    x2.U r0 = (p468x2.U) r0
                    if (r0 != 0) goto L29
                    x2.U r0 = new x2.U
                    r1 = 0
                    r2 = 0
                    r4 = 0
                    r0.<init>()
                    x2.U$c r5 = new x2.U$c
                    android.view.WindowInsetsAnimation r6 = new android.view.WindowInsetsAnimation
                    r6.<init>(r4, r1, r2)
                    r5.<init>(r6)
                    r0.f82808a = r5
                    x2.U$c r1 = new x2.U$c
                    r1.<init>(r8)
                    r0.f82808a = r1
                    r7.put(r8, r0)
                L29:
                    return r0
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onEnd(android.view.WindowInsetsAnimation r3) {
                    r2 = this;
                    x2.U r0 = r2.a(r3)
                    x2.U$b r1 = r2.f82813a
                    r1.a(r0)
                    java.util.HashMap<android.view.WindowInsetsAnimation, x2.U> r2 = r2.f82816d
                    r2.remove(r3)
                    return
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final void onPrepare(android.view.WindowInsetsAnimation r1) {
                    r0 = this;
                    r0.a(r1)
                    x2.U$b r0 = r0.f82813a
                    r0.b()
                    return
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final android.view.WindowInsets onProgress(android.view.WindowInsets r5, java.util.List<android.view.WindowInsetsAnimation> r6) {
                    r4 = this;
                    java.util.ArrayList<x2.U> r0 = r4.f82815c
                    if (r0 != 0) goto L16
                    java.util.ArrayList r0 = new java.util.ArrayList
                    int r1 = r6.size()
                    r0.<init>(r1)
                    r4.f82815c = r0
                    java.util.List r0 = java.util.Collections.unmodifiableList(r0)
                    r4.f82814b = r0
                    goto L19
                L16:
                    r0.clear()
                L19:
                    int r0 = r6.size()
                    int r0 = r0 + (-1)
                L1f:
                    if (r0 < 0) goto L3e
                    java.lang.Object r1 = r6.get(r0)
                    android.view.WindowInsetsAnimation r1 = (android.view.WindowInsetsAnimation) r1
                    x2.U r2 = r4.a(r1)
                    float r1 = r1.getFraction()
                    x2.U$c r3 = r2.f82808a
                    android.view.WindowInsetsAnimation r3 = r3.f82812a
                    r3.setFraction(r1)
                    java.util.ArrayList<x2.U> r1 = r4.f82815c
                    r1.add(r2)
                    int r0 = r0 + (-1)
                    goto L1f
                L3e:
                    r6 = 0
                    x2.V r5 = p468x2.V.h(r6, r5)
                    java.util.List<x2.U> r6 = r4.f82814b
                    x2.U$b r4 = r4.f82813a
                    x2.V r4 = r4.c(r5, r6)
                    android.view.WindowInsets r4 = r4.g()
                    return r4
            }

            @Override // android.view.WindowInsetsAnimation.Callback
            public final android.view.WindowInsetsAnimation.Bounds onStart(android.view.WindowInsetsAnimation r2, android.view.WindowInsetsAnimation.Bounds r3) {
                    r1 = this;
                    x2.U r2 = r1.a(r2)
                    x2.U$a r0 = new x2.U$a
                    r0.<init>(r3)
                    x2.U$b r1 = r1.f82813a
                    x2.U$a r1 = r1.d(r2, r0)
                    r1.getClass()
                    android.view.WindowInsetsAnimation$Bounds r2 = new android.view.WindowInsetsAnimation$Bounds
                    n2.b r3 = r1.f82809a
                    android.graphics.Insets r3 = r3.c()
                    n2.b r1 = r1.f82810b
                    android.graphics.Insets r1 = r1.c()
                    r2.<init>(r3, r1)
                    return r2
            }
        }

        public c(android.view.WindowInsetsAnimation r1) {
                r0 = this;
                r0.<init>()
                r0.f82812a = r1
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d {
    }
}
