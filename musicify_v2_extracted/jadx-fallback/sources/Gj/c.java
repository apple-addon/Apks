package Gj;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Fj.i<p425ui.f> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.CharSequence f5520a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5521b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final p308oi.p<java.lang.CharSequence, java.lang.Integer, kotlin.Pair<java.lang.Integer, java.lang.Integer>> f5522c;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<p425ui.f>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f5523a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5524b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5525c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public p425ui.f f5526d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f5527e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final /* synthetic */ Gj.c f5528f;

        public a(Gj.c r2) {
                r1 = this;
                r1.<init>()
                r1.f5528f = r2
                r0 = -1
                r1.f5523a = r0
                r2.getClass()
                java.lang.CharSequence r2 = r2.f5520a
                int r2 = r2.length()
                r0 = 0
                int r2 = p425ui.j.h(r0, r0, r2)
                r1.f5524b = r2
                r1.f5525c = r2
                return
        }

        public final void a() {
                r7 = this;
                int r0 = r7.f5525c
                r1 = 0
                if (r0 >= 0) goto Lb
                r7.f5523a = r1
                r0 = 0
                r7.f5526d = r0
                return
            Lb:
                Gj.c r2 = r7.f5528f
                int r3 = r2.f5521b
                r4 = -1
                r5 = 1
                if (r3 <= 0) goto L1a
                int r6 = r7.f5527e
                int r6 = r6 + r5
                r7.f5527e = r6
                if (r6 >= r3) goto L22
            L1a:
                java.lang.CharSequence r3 = r2.f5520a
                int r3 = r3.length()
                if (r0 <= r3) goto L34
            L22:
                ui.f r0 = new ui.f
                int r1 = r7.f5524b
                java.lang.CharSequence r2 = r2.f5520a
                int r2 = Gj.A.K(r2)
                r0.<init>(r1, r2, r5)
                r7.f5526d = r0
                r7.f5525c = r4
                goto L7d
            L34:
                oi.p<java.lang.CharSequence, java.lang.Integer, kotlin.Pair<java.lang.Integer, java.lang.Integer>> r0 = r2.f5522c
                java.lang.CharSequence r3 = r2.f5520a
                int r6 = r7.f5525c
                java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
                java.lang.Object r0 = r0.invoke(r3, r6)
                kotlin.Pair r0 = (kotlin.Pair) r0
                if (r0 != 0) goto L58
                ui.f r0 = new ui.f
                int r1 = r7.f5524b
                java.lang.CharSequence r2 = r2.f5520a
                int r2 = Gj.A.K(r2)
                r0.<init>(r1, r2, r5)
                r7.f5526d = r0
                r7.f5525c = r4
                goto L7d
            L58:
                java.lang.Object r2 = r0.component1()
                java.lang.Number r2 = (java.lang.Number) r2
                int r2 = r2.intValue()
                java.lang.Object r0 = r0.component2()
                java.lang.Number r0 = (java.lang.Number) r0
                int r0 = r0.intValue()
                int r3 = r7.f5524b
                ui.f r3 = p425ui.j.n(r3, r2)
                r7.f5526d = r3
                int r2 = r2 + r0
                r7.f5524b = r2
                if (r0 != 0) goto L7a
                r1 = r5
            L7a:
                int r2 = r2 + r1
                r7.f5525c = r2
            L7d:
                r7.f5523a = r5
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                int r0 = r2.f5523a
                r1 = -1
                if (r0 != r1) goto L8
                r2.a()
            L8:
                int r2 = r2.f5523a
                r0 = 1
                if (r2 != r0) goto Le
                return r0
            Le:
                r2 = 0
                return r2
        }

        @Override // java.util.Iterator
        public final p425ui.f next() {
                r3 = this;
                int r0 = r3.f5523a
                r1 = -1
                if (r0 != r1) goto L8
                r3.a()
            L8:
                int r0 = r3.f5523a
                if (r0 == 0) goto L19
                ui.f r0 = r3.f5526d
                java.lang.String r2 = "null cannot be cast to non-null type kotlin.ranges.IntRange"
                kotlin.jvm.internal.l.e(r0, r2)
                r2 = 0
                r3.f5526d = r2
                r3.f5523a = r1
                return r0
            L19:
                java.util.NoSuchElementException r3 = new java.util.NoSuchElementException
                r3.<init>()
                throw r3
        }

        @Override // java.util.Iterator
        public final void remove() {
                r1 = this;
                java.lang.UnsupportedOperationException r1 = new java.lang.UnsupportedOperationException
                java.lang.String r0 = "Operation is not supported for read-only collection"
                r1.<init>(r0)
                throw r1
        }
    }

    public c(java.lang.CharSequence r2, int r3, p308oi.p r4) {
            r1 = this;
            java.lang.String r0 = "input"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.<init>()
            r1.f5520a = r2
            r1.f5521b = r3
            r1.f5522c = r4
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<p425ui.f> iterator() {
            r1 = this;
            Gj.c$a r0 = new Gj.c$a
            r0.<init>(r1)
            return r0
    }
}
