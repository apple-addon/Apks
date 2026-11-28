package A3;

import C3.d0;
import J3.C1366x;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f201a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final a f202e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f204b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f205c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f206d;

        public a(int i10, int i11, int i12) {
            this.f203a = i10;
            this.f204b = i11;
            this.f205c = i12;
            this.f206d = d0.I(i12) ? d0.s(i12) * i11 : -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f203a == aVar.f203a && this.f204b == aVar.f204b && this.f205c == aVar.f205c;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f203a), Integer.valueOf(this.f204b), Integer.valueOf(this.f205c));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
            sb2.append(this.f203a);
            sb2.append(", channelCount=");
            sb2.append(this.f204b);
            sb2.append(", encoding=");
            return C1366x.d(sb2, this.f205c, ']');
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final b f207b = new b(0);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f208a;

        public b(long j10) {
            F3.m.n(j10 >= 0);
            this.f208a = j10;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
        public c(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public c(String str, a aVar) {
            super(str + " " + aVar);
        }
    }

    a a(a aVar) throws c;

    default void c(b bVar) {
        flush();
    }

    @Deprecated
    default void flush() {
        throw new IllegalStateException("AudioProcessor must implement at least one #flush() overload.");
    }

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();

    default long b(long j10) {
        return j10;
    }
}
