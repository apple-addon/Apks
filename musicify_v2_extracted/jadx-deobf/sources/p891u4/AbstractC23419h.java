package p891u4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0497K;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8202p;
import p987z3.C25739r;

/* JADX INFO: renamed from: u4.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC23419h {

    /* JADX INFO: renamed from: b */
    public InterfaceC8183M f78201b;

    /* JADX INFO: renamed from: c */
    public InterfaceC8202p f78202c;

    /* JADX INFO: renamed from: d */
    public InterfaceC23417f f78203d;

    /* JADX INFO: renamed from: e */
    public long f78204e;

    /* JADX INFO: renamed from: f */
    public long f78205f;

    /* JADX INFO: renamed from: g */
    public long f78206g;

    /* JADX INFO: renamed from: h */
    public int f78207h;

    /* JADX INFO: renamed from: i */
    public int f78208i;

    /* JADX INFO: renamed from: k */
    public long f78210k;

    /* JADX INFO: renamed from: l */
    public boolean f78211l;

    /* JADX INFO: renamed from: m */
    public boolean f78212m;

    /* JADX INFO: renamed from: a */
    public final C23415d f78200a = new C23415d();

    /* JADX INFO: renamed from: j */
    public a f78209j = new a();

    /* JADX INFO: renamed from: u4.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a {

        /* JADX INFO: renamed from: a */
        public C25739r f78213a;

        /* JADX INFO: renamed from: b */
        public C23413b.a f78214b;
    }

    /* JADX INFO: renamed from: a */
    public void mo29712a(long j10) {
        this.f78206g = j10;
    }

    /* JADX INFO: renamed from: b */
    public abstract long mo29703b(C0497K c0497k);

    /* JADX INFO: renamed from: c */
    public abstract boolean mo29704c(C0497K c0497k, long j10, a aVar) throws IOException;

    /* JADX INFO: renamed from: d */
    public void mo29705d(boolean z10) {
        if (z10) {
            this.f78209j = new a();
            this.f78205f = 0L;
            this.f78207h = 0;
        } else {
            this.f78207h = 1;
        }
        this.f78204e = -1L;
        this.f78206g = 0L;
    }

    /* JADX INFO: renamed from: u4.h$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements InterfaceC23417f {
        @Override // p891u4.InterfaceC23417f
        /* JADX INFO: renamed from: a */
        public final long mo29702a(C8196j c8196j) {
            return -1L;
        }

        @Override // p891u4.InterfaceC23417f
        public final InterfaceC8176F createSeekMap() {
            return new InterfaceC8176F.b(C16311C.TIME_UNSET);
        }

        @Override // p891u4.InterfaceC23417f
        public final void startSeek(long j10) {
        }
    }
}
