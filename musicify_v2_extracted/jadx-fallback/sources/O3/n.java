package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.HashSet<android.media.MediaCodec> f14475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final H.C1151a f14476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public android.media.LoudnessCodecController f14477c;

    /* JADX INFO: compiled from: MusicApp */
    public class a implements android.media.LoudnessCodecController$OnLoudnessCodecUpdateListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ O3.n f14478a;

        public a(O3.n r1) {
                r0 = this;
                r0.<init>()
                r0.f14478a = r1
                return
        }

        public final android.os.Bundle onLoudnessCodecUpdate(android.media.MediaCodec r1, android.os.Bundle r2) {
                r0 = this;
                O3.n r0 = r0.f14478a
                H.a r0 = r0.f14476b
                r0.getClass()
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface b {

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public static final H.C1151a f14479n = null;

        static {
                H.a r0 = new H.a
                r1 = 3
                r0.<init>(r1)
                O3.n.b.f14479n = r0
                return
        }
    }

    public n() {
            r2 = this;
            H.a r0 = O3.n.b.f14479n
            r2.<init>()
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            r2.f14475a = r1
            r2.f14476b = r0
            return
    }

    public final void a(android.media.MediaCodec r2) {
            r1 = this;
            java.util.HashSet<android.media.MediaCodec> r0 = r1.f14475a
            boolean r0 = r0.remove(r2)
            if (r0 == 0) goto Lf
            android.media.LoudnessCodecController r1 = r1.f14477c
            if (r1 == 0) goto Lf
            O3.k.a(r1, r2)
        Lf:
            return
    }

    public final void b(int r3) {
            r2 = this;
            android.media.LoudnessCodecController r0 = r2.f14477c
            if (r0 == 0) goto La
            O3.l.a(r0)
            r0 = 0
            r2.f14477c = r0
        La:
            Zf.h r0 = Zf.h.INSTANCE
            O3.n$a r1 = new O3.n$a
            r1.<init>(r2)
            android.media.LoudnessCodecController r3 = O3.m.a(r3, r0, r1)
            r2.f14477c = r3
            java.util.HashSet<android.media.MediaCodec> r2 = r2.f14475a
            java.util.Iterator r2 = r2.iterator()
        L1d:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            android.media.MediaCodec r0 = (android.media.MediaCodec) r0
            boolean r0 = O3.j.b(r3, r0)
            if (r0 != 0) goto L1d
            r2.remove()
            goto L1d
        L33:
            return
    }
}
