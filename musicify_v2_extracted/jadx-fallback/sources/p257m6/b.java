package p257m6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b implements p257m6.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p257m6.d f65109a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.h f65110b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements m6.c.a {
        @Override // m6.c.a
        public final p257m6.c a(p257m6.d r1, p178i6.h r2) {
                r0 = this;
                m6.b r0 = new m6.b
                r0.<init>(r1, r2)
                return r0
        }

        public final boolean equals(java.lang.Object r1) {
                r0 = this;
                boolean r0 = r1 instanceof m6.b.a
                return r0
        }

        public final int hashCode() {
                r0 = this;
                java.lang.Class<m6.b$a> r0 = m6.b.a.class
                int r0 = r0.hashCode()
                return r0
        }
    }

    public b(p257m6.d r1, p178i6.h r2) {
            r0 = this;
            r0.<init>()
            r0.f65109a = r1
            r0.f65110b = r2
            return
    }

    @Override // p257m6.c
    public final void a() {
            r2 = this;
            i6.h r0 = r2.f65110b
            boolean r1 = r0 instanceof p178i6.o
            m6.d r2 = r2.f65109a
            if (r1 == 0) goto L10
            i6.o r0 = (p178i6.o) r0
            android.graphics.drawable.Drawable r0 = r0.f59657a
            r2.a(r0)
            return
        L10:
            boolean r1 = r0 instanceof p178i6.e
            if (r1 == 0) goto L1a
            r0.getClass()
            r2.getClass()
        L1a:
            return
    }
}
