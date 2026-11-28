package androidx.media3.exoplayer.drm;

import R3.C1867q;
import java.util.UUID;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface x {
    default a executeCertRequest(UUID uuid) throws y {
        return new a(new byte[0]);
    }

    default a executeLicenseKeyRequest(UUID uuid, p.a aVar) throws y {
        return null;
    }

    a executeProvisionRequest(UUID uuid, p.b bVar) throws y;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final byte[] f31968a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C1867q f31969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final e f31970c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C0377a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final byte[] f31971a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public C1867q f31972b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            public e f31973c;

            public C0377a(byte[] bArr) {
                this.f31971a = bArr;
            }
        }

        public a(byte[] bArr) {
            this.f31968a = bArr;
            this.f31969b = null;
            this.f31970c = null;
        }

        public a(C0377a c0377a) {
            this.f31968a = c0377a.f31971a;
            this.f31969b = c0377a.f31972b;
            this.f31970c = c0377a.f31973c;
        }
    }
}
