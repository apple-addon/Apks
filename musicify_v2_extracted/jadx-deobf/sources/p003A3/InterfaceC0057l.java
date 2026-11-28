package p003A3;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p195J3.C2533x;

/* JADX INFO: renamed from: A3.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0057l {

    /* JADX INFO: renamed from: a */
    public static final ByteBuffer f162a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    /* JADX INFO: renamed from: A3.l$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: e */
        public static final a f163e = new a(-1, -1, -1);

        /* JADX INFO: renamed from: a */
        public final int f164a;

        /* JADX INFO: renamed from: b */
        public final int f165b;

        /* JADX INFO: renamed from: c */
        public final int f166c;

        /* JADX INFO: renamed from: d */
        public final int f167d;

        public a(int i10, int i11, int i12) {
            this.f164a = i10;
            this.f165b = i11;
            this.f166c = i12;
            this.f167d = C0519d0.m964I(i12) ? C0519d0.m1005s(i12) * i11 : -1;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f164a == aVar.f164a && this.f165b == aVar.f165b && this.f166c == aVar.f166c;
        }

        public final int hashCode() {
            return Objects.hash(Integer.valueOf(this.f164a), Integer.valueOf(this.f165b), Integer.valueOf(this.f166c));
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("AudioFormat[sampleRate=");
            sb2.append(this.f164a);
            sb2.append(", channelCount=");
            sb2.append(this.f165b);
            sb2.append(", encoding=");
            return C2533x.m4043d(sb2, this.f166c, ']');
        }
    }

    /* JADX INFO: renamed from: A3.l$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: b */
        public static final b f168b = new b(0);

        /* JADX INFO: renamed from: a */
        public final long f169a;

        public b(long j10) {
            C1255m.m2200n(j10 >= 0);
            this.f169a = j10;
        }
    }

    /* JADX INFO: renamed from: A3.l$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends Exception {
        public c(a aVar) {
            this("Unhandled input format:", aVar);
        }

        public c(String str, a aVar) {
            super(str + " " + aVar);
        }
    }

    /* JADX INFO: renamed from: a */
    a mo148a(a aVar) throws c;

    /* JADX INFO: renamed from: c */
    default void mo150c(b bVar) {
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

    /* JADX INFO: renamed from: b */
    default long mo149b(long j10) {
        return j10;
    }
}
