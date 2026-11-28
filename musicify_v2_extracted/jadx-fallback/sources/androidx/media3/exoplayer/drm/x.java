package androidx.media3.exoplayer.drm;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface x {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final R3.C1867q f31969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.e f31970c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0377a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final byte[] f31971a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public R3.C1867q f31972b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public androidx.media3.exoplayer.drm.e f31973c;

            public C0377a(byte[] r1) {
                    r0 = this;
                    r0.<init>()
                    r0.f31971a = r1
                    return
            }
        }

        public a(androidx.media3.exoplayer.drm.x.a.C0377a r2) {
                r1 = this;
                r1.<init>()
                byte[] r0 = r2.f31971a
                r1.f31968a = r0
                R3.q r0 = r2.f31972b
                r1.f31969b = r0
                androidx.media3.exoplayer.drm.e r2 = r2.f31973c
                r1.f31970c = r2
                return
        }

        public a(byte[] r1) {
                r0 = this;
                r0.<init>()
                r0.f31968a = r1
                r1 = 0
                r0.f31969b = r1
                r0.f31970c = r1
                return
        }
    }

    default androidx.media3.exoplayer.drm.x.a executeCertRequest(java.util.UUID r1) throws androidx.media3.exoplayer.drm.y {
            r0 = this;
            androidx.media3.exoplayer.drm.x$a r0 = new androidx.media3.exoplayer.drm.x$a
            r1 = 0
            byte[] r1 = new byte[r1]
            r0.<init>(r1)
            return r0
    }

    default androidx.media3.exoplayer.drm.x.a executeLicenseKeyRequest(java.util.UUID r1, androidx.media3.exoplayer.drm.p.a r2) throws androidx.media3.exoplayer.drm.y {
            r0 = this;
            r0 = 0
            return r0
    }

    androidx.media3.exoplayer.drm.x.a executeProvisionRequest(java.util.UUID r1, androidx.media3.exoplayer.drm.p.b r2) throws androidx.media3.exoplayer.drm.y;
}
