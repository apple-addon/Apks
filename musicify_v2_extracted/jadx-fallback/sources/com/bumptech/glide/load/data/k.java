package com.bumptech.glide.load.data;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements com.bumptech.glide.load.data.e<java.io.InputStream> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Rc.x f52446a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.bumptech.glide.load.data.e.a<java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Lc.g f52447a;

        public a(Lc.g r1) {
                r0 = this;
                r0.<init>()
                r0.f52447a = r1
                return
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final java.lang.Class<java.io.InputStream> a() {
                r0 = this;
                java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.e.a
        public final com.bumptech.glide.load.data.e<java.io.InputStream> b(java.io.InputStream r2) {
                r1 = this;
                java.io.InputStream r2 = (java.io.InputStream) r2
                com.bumptech.glide.load.data.k r0 = new com.bumptech.glide.load.data.k
                Lc.g r1 = r1.f52447a
                r0.<init>(r2, r1)
                return r0
        }
    }

    public k(java.io.InputStream r2, Lc.g r3) {
            r1 = this;
            r1.<init>()
            Rc.x r0 = new Rc.x
            r0.<init>(r2, r3)
            r1.f52446a = r0
            r1 = 5242880(0x500000, float:7.34684E-39)
            r0.mark(r1)
            return
    }

    @Override // com.bumptech.glide.load.data.e
    public final java.io.InputStream a() throws java.io.IOException {
            r0 = this;
            Rc.x r0 = r0.f52446a
            r0.reset()
            return r0
    }

    @Override // com.bumptech.glide.load.data.e
    public final void b() {
            r0 = this;
            Rc.x r0 = r0.f52446a
            r0.b()
            return
    }
}
