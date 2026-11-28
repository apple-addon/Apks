package Sc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements com.bumptech.glide.load.data.e<java.nio.ByteBuffer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.nio.ByteBuffer f20621a;

    /* JADX INFO: renamed from: Sc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static class C0204a implements com.bumptech.glide.load.data.e.a<java.nio.ByteBuffer> {
        @Override // com.bumptech.glide.load.data.e.a
        public final java.lang.Class<java.nio.ByteBuffer> a() {
                r0 = this;
                java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final com.bumptech.glide.load.data.e<java.nio.ByteBuffer> b(java.nio.ByteBuffer r1) {
                r0 = this;
                java.nio.ByteBuffer r1 = (java.nio.ByteBuffer) r1
                Sc.a r0 = new Sc.a
                r0.<init>(r1)
                return r0
        }
    }

    public a(java.nio.ByteBuffer r1) {
            r0 = this;
            r0.<init>()
            r0.f20621a = r1
            return
    }

    @Override // com.bumptech.glide.load.data.e
    public final java.nio.ByteBuffer a() throws java.io.IOException {
            r1 = this;
            java.nio.ByteBuffer r1 = r1.f20621a
            r0 = 0
            r1.position(r0)
            return r1
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
            r0 = this;
            return
    }
}
