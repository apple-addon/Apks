package p109ej;

import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements p {

    /* JADX INFO: renamed from: ej.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class AbstractC0676a<BuilderType extends AbstractC0676a> implements p.a {
        @Override // ej.p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType d0(d dVar, f fVar) throws IOException;

        /* JADX INFO: renamed from: ej.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0677a extends FilterInputStream {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public int f57349a;

            public C0677a(ByteArrayInputStream byteArrayInputStream, int i10) {
                super(byteArrayInputStream);
                this.f57349a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f57349a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f57349a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f57349a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f57349a));
                if (jSkip >= 0) {
                    this.f57349a = (int) (((long) this.f57349a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f57349a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f57349a -= i13;
                }
                return i13;
            }
        }
    }
}
