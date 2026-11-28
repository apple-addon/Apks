package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d implements Oc.r<java.io.File, java.nio.ByteBuffer> {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements com.bumptech.glide.load.data.d<java.nio.ByteBuffer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.File f14930a;

        public a(java.io.File r1) {
                r0 = this;
                r0.<init>()
                r0.f14930a = r1
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<java.nio.ByteBuffer> a() {
                r0 = this;
                java.lang.Class<java.nio.ByteBuffer> r0 = java.nio.ByteBuffer.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final void cancel() {
                r0 = this;
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final Ic.a d() {
                r0 = this;
                Ic.a r0 = Ic.a.LOCAL
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void e(com.bumptech.glide.g r2, com.bumptech.glide.load.data.d.a<? super java.nio.ByteBuffer> r3) {
                r1 = this;
                java.io.File r1 = r1.f14930a     // Catch: java.io.IOException -> La
                java.nio.MappedByteBuffer r1 = p103ed.a.a(r1)     // Catch: java.io.IOException -> La
                r3.f(r1)     // Catch: java.io.IOException -> La
                return
            La:
                r1 = move-exception
                java.lang.String r2 = "ByteBufferFileLoader"
                r0 = 3
                android.util.Log.isLoggable(r2, r0)
                r3.c(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Oc.s<java.io.File, java.nio.ByteBuffer> {
        @Override // Oc.s
        public final Oc.r<java.io.File, java.nio.ByteBuffer> c(Oc.v r1) {
                r0 = this;
                Oc.d r0 = new Oc.d
                r0.<init>()
                return r0
        }
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(java.io.File r1) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<java.nio.ByteBuffer> b(java.io.File r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            Oc.r$a r0 = new Oc.r$a
            dd.d r2 = new dd.d
            r2.<init>(r1)
            Oc.d$a r3 = new Oc.d$a
            r3.<init>(r1)
            r0.<init>(r2, r3)
            return r0
    }
}
