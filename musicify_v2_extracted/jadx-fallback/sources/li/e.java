package li;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class e implements Fj.i<java.lang.String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.BufferedReader f64543a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements java.util.Iterator<java.lang.String>, p328pi.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public java.lang.String f64544a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f64545b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ li.e f64546c;

        public a(li.e r1) {
                r0 = this;
                r0.<init>()
                r0.f64546c = r1
                return
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
                r2 = this;
                java.lang.String r0 = r2.f64544a
                r1 = 1
                if (r0 != 0) goto L17
                boolean r0 = r2.f64545b
                if (r0 != 0) goto L17
                li.e r0 = r2.f64546c
                java.io.BufferedReader r0 = r0.f64543a
                java.lang.String r0 = r0.readLine()
                r2.f64544a = r0
                if (r0 != 0) goto L17
                r2.f64545b = r1
            L17:
                java.lang.String r2 = r2.f64544a
                if (r2 == 0) goto L1c
                return r1
            L1c:
                r2 = 0
                return r2
        }

        @Override // java.util.Iterator
        public final java.lang.String next() {
                r2 = this;
                boolean r0 = r2.hasNext()
                if (r0 == 0) goto Lf
                java.lang.String r0 = r2.f64544a
                r1 = 0
                r2.f64544a = r1
                kotlin.jvm.internal.l.d(r0)
                return r0
            Lf:
                java.util.NoSuchElementException r2 = new java.util.NoSuchElementException
                r2.<init>()
                throw r2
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

    public e(java.io.BufferedReader r1) {
            r0 = this;
            r0.<init>()
            r0.f64543a = r1
            return
    }

    @Override // Fj.i
    public final java.util.Iterator<java.lang.String> iterator() {
            r1 = this;
            li.e$a r0 = new li.e$a
            r0.<init>(r1)
            return r0
    }
}
