package androidx.media3.exoplayer.drm;

import java.util.UUID;
import p360R3.C4994q;

/* JADX INFO: renamed from: androidx.media3.exoplayer.drm.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC9225x {
    default a executeCertRequest(UUID uuid) throws C9226y {
        return new a(new byte[0]);
    }

    default a executeLicenseKeyRequest(UUID uuid, InterfaceC9217p.a aVar) throws C9226y {
        return null;
    }

    a executeProvisionRequest(UUID uuid, InterfaceC9217p.b bVar) throws C9226y;

    /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.x$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final byte[] f32444a;

        /* JADX INFO: renamed from: b */
        public final C4994q f32445b;

        /* JADX INFO: renamed from: c */
        public final C9206e f32446c;

        /* JADX INFO: renamed from: androidx.media3.exoplayer.drm.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: MusicApp */
        public static final class C26100a {

            /* JADX INFO: renamed from: a */
            public final byte[] f32447a;

            /* JADX INFO: renamed from: b */
            public C4994q f32448b;

            /* JADX INFO: renamed from: c */
            public C9206e f32449c;

            public C26100a(byte[] bArr) {
                this.f32447a = bArr;
            }
        }

        public a(byte[] bArr) {
            this.f32444a = bArr;
            this.f32445b = null;
            this.f32446c = null;
        }

        public a(C26100a c26100a) {
            this.f32444a = c26100a.f32447a;
            this.f32445b = c26100a.f32448b;
            this.f32446c = c26100a.f32449c;
        }
    }
}
