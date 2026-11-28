package p450w4;

import C3.InterfaceC0997o;
import I3.W;
import Uf.E;
import com.google.android.exoplayer2.C;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface n {

    /* JADX INFO: compiled from: MusicApp */
    public interface a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final C0861a f80233a = new C0861a();

        /* JADX INFO: renamed from: w4.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public class C0861a implements a {
            @Override // w4.n.a
            public final boolean a(r rVar) {
                return false;
            }

            @Override // w4.n.a
            public final int b(r rVar) {
                return 1;
            }

            @Override // w4.n.a
            public final n c(r rVar) {
                throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
            }
        }

        boolean a(r rVar);

        int b(r rVar);

        n c(r rVar);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f80234c = new b(C.TIME_UNSET, false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f80235a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f80236b;

        public b(long j10, boolean z10) {
            this.f80235a = j10;
            this.f80236b = z10;
        }
    }

    default h a(byte[] bArr, int i10, int i11) {
        E.b bVar = E.f22670b;
        E.a aVar = new E.a();
        b(bArr, 0, i11, b.f80234c, new W(aVar, 6));
        return new d(aVar.g());
    }

    void b(byte[] bArr, int i10, int i11, b bVar, InterfaceC0997o<c> interfaceC0997o);

    default void reset() {
    }
}
