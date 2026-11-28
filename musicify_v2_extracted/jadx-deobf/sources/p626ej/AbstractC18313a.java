package p626ej;

import java.io.ByteArrayInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: ej.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC18313a implements InterfaceC18328p {

    /* JADX INFO: renamed from: ej.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static abstract class a<BuilderType extends a> implements InterfaceC18328p.a {
        @Override // p626ej.InterfaceC18328p.a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public abstract BuilderType mo10463d0(C18316d c18316d, C18318f c18318f) throws IOException;

        /* JADX INFO: renamed from: ej.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26214a extends FilterInputStream {

            /* JADX INFO: renamed from: a */
            public int f58870a;

            public C26214a(ByteArrayInputStream byteArrayInputStream, int i10) {
                super(byteArrayInputStream);
                this.f58870a = i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int available() throws IOException {
                return Math.min(super.available(), this.f58870a);
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read() throws IOException {
                if (this.f58870a <= 0) {
                    return -1;
                }
                int i10 = super.read();
                if (i10 >= 0) {
                    this.f58870a--;
                }
                return i10;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final long skip(long j10) throws IOException {
                long jSkip = super.skip(Math.min(j10, this.f58870a));
                if (jSkip >= 0) {
                    this.f58870a = (int) (((long) this.f58870a) - jSkip);
                }
                return jSkip;
            }

            @Override // java.io.FilterInputStream, java.io.InputStream
            public final int read(byte[] bArr, int i10, int i11) throws IOException {
                int i12 = this.f58870a;
                if (i12 <= 0) {
                    return -1;
                }
                int i13 = super.read(bArr, i10, Math.min(i11, i12));
                if (i13 >= 0) {
                    this.f58870a -= i13;
                }
                return i13;
            }
        }
    }
}
