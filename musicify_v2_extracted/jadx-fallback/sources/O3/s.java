package O3;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static java.lang.Boolean f14498a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static int a(boolean r5) {
                r0 = 0
                z3.r$a r1 = new z3.r$a     // Catch: O3.y.b -> L6e
                r1.<init>()     // Catch: O3.y.b -> L6e
                java.lang.String r2 = "video/avc"
                java.lang.String r2 = p509z3.A.n(r2)     // Catch: O3.y.b -> L6e
                r1.f86959n = r2     // Catch: O3.y.b -> L6e
                z3.r r2 = new z3.r     // Catch: O3.y.b -> L6e
                r2.<init>(r1)     // Catch: O3.y.b -> L6e
                java.lang.String r1 = r2.f86915o     // Catch: O3.y.b -> L6e
                if (r1 == 0) goto L6e
                I.W r1 = O3.v.f14581o     // Catch: O3.y.b -> L6e
                Uf.l0 r5 = O3.y.g(r1, r2, r5, r0)     // Catch: O3.y.b -> L6e
                r1 = r0
            L1e:
                int r2 = r5.f22822d     // Catch: O3.y.b -> L6e
                if (r1 >= r2) goto L6e
                java.lang.Object r2 = r5.get(r1)     // Catch: O3.y.b -> L6e
                O3.r r2 = (O3.r) r2     // Catch: O3.y.b -> L6e
                android.media.MediaCodecInfo$CodecCapabilities r2 = r2.f14490d     // Catch: O3.y.b -> L6e
                if (r2 == 0) goto L6b
                java.lang.Object r2 = r5.get(r1)     // Catch: O3.y.b -> L6e
                O3.r r2 = (O3.r) r2     // Catch: O3.y.b -> L6e
                android.media.MediaCodecInfo$CodecCapabilities r2 = r2.f14490d     // Catch: O3.y.b -> L6e
                android.media.MediaCodecInfo$VideoCapabilities r2 = r2.getVideoCapabilities()     // Catch: O3.y.b -> L6e
                if (r2 == 0) goto L6b
                java.util.List r2 = r2.getSupportedPerformancePoints()     // Catch: O3.y.b -> L6e
                if (r2 == 0) goto L6b
                boolean r3 = r2.isEmpty()     // Catch: O3.y.b -> L6e
                if (r3 != 0) goto L6b
                android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r5 = new android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint     // Catch: O3.y.b -> L6e
                r1 = 60
                r3 = 1280(0x500, float:1.794E-42)
                r4 = 720(0x2d0, float:1.009E-42)
                r5.<init>(r3, r4, r1)     // Catch: O3.y.b -> L6e
                r1 = r0
            L52:
                int r3 = r2.size()     // Catch: O3.y.b -> L6e
                if (r1 >= r3) goto L69
                java.lang.Object r3 = r2.get(r1)     // Catch: O3.y.b -> L6e
                android.media.MediaCodecInfo$VideoCapabilities$PerformancePoint r3 = (android.media.MediaCodecInfo.VideoCapabilities.PerformancePoint) r3     // Catch: O3.y.b -> L6e
                boolean r3 = r3.covers(r5)     // Catch: O3.y.b -> L6e
                if (r3 == 0) goto L66
                r5 = 2
                return r5
            L66:
                int r1 = r1 + 1
                goto L52
            L69:
                r5 = 1
                return r5
            L6b:
                int r1 = r1 + 1
                goto L1e
            L6e:
                return r0
        }
    }
}
