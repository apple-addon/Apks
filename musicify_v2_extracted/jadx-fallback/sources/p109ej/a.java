package p109ej;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements p109ej.p {

    /* JADX INFO: renamed from: ej.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0676a<BuilderType extends p109ej.a.AbstractC0676a> implements ej.p.a {

        /* JADX INFO: renamed from: ej.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0677a extends java.io.FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57349a;

            public C0677a(java.io.ByteArrayInputStream r1, int r2) {
                    r0 = this;
                    r0.<init>(r1)
                    r0.f57349a = r2
                    return
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws java.io.IOException {
                    r1 = this;
                    int r0 = super.available()
                    int r1 = r1.f57349a
                    int r1 = java.lang.Math.min(r0, r1)
                    return r1
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws java.io.IOException {
                    r2 = this;
                    int r0 = r2.f57349a
                    if (r0 > 0) goto L6
                    r2 = -1
                    return r2
                L6:
                    int r0 = super.read()
                    if (r0 < 0) goto L12
                    int r1 = r2.f57349a
                    int r1 = r1 + (-1)
                    r2.f57349a = r1
                L12:
                    return r0
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] r2, int r3, int r4) throws java.io.IOException {
                    r1 = this;
                    int r0 = r1.f57349a
                    if (r0 > 0) goto L6
                    r1 = -1
                    return r1
                L6:
                    int r4 = java.lang.Math.min(r4, r0)
                    int r2 = super.read(r2, r3, r4)
                    if (r2 < 0) goto L15
                    int r3 = r1.f57349a
                    int r3 = r3 - r2
                    r1.f57349a = r3
                L15:
                    return r2
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long r3) throws java.io.IOException {
                    r2 = this;
                    int r0 = r2.f57349a
                    long r0 = (long) r0
                    long r3 = java.lang.Math.min(r3, r0)
                    long r3 = super.skip(r3)
                    r0 = 0
                    int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                    if (r0 < 0) goto L18
                    int r0 = r2.f57349a
                    long r0 = (long) r0
                    long r0 = r0 - r3
                    int r0 = (int) r0
                    r2.f57349a = r0
                L18:
                    return r3
            }
        }

        public abstract BuilderType b(p109ej.d r1, p109ej.f r2) throws java.io.IOException;

        @Override // ej.p.a
        public /* bridge */ /* synthetic */ ej.p.a d0(p109ej.d r1, p109ej.f r2) throws java.io.IOException {
                r0 = this;
                ej.a$a r0 = r0.b(r1, r2)
                return r0
        }
    }

    public a() {
            r0 = this;
            r0.<init>()
            return
    }
}
