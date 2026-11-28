package p414u4;

import C3.K;
import Z3.C2802j;
import Z3.F;
import Z3.InterfaceC2808p;
import Z3.M;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public M f76454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public InterfaceC2808p f76455c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public f f76456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f76457e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f76458f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f76459g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f76460h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f76461i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long f76463k;
    public boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f76464m;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f76453a = new d();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f76462j = new a();

    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public r f76465a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public u4.b.a f76466b;
    }

    public void a(long j10) {
        this.f76459g = j10;
    }

    public abstract long b(K k10);

    public abstract boolean c(K k10, long j10, a aVar) throws IOException;

    public void d(boolean z10) {
        if (z10) {
            this.f76462j = new a();
            this.f76458f = 0L;
            this.f76460h = 0;
        } else {
            this.f76460h = 1;
        }
        this.f76457e = -1L;
        this.f76459g = 0L;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements f {
        @Override // p414u4.f
        public final long a(C2802j c2802j) {
            return -1L;
        }

        @Override // p414u4.f
        public final F createSeekMap() {
            return new F.b(C.TIME_UNSET);
        }

        @Override // p414u4.f
        public final void startSeek(long j10) {
        }
    }
}
