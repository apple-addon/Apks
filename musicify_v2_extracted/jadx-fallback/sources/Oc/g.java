package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g<Data> implements Oc.r<java.io.File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.g.d<Data> f14946a;

    /* JADX INFO: compiled from: MusicApp */
    public static class a<Data> implements Oc.s<java.io.File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Oc.g.d<Data> f14947a;

        public a(Oc.g.d<Data> r1) {
                r0 = this;
                r0.<init>()
                r0.f14947a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<java.io.File, Data> c(Oc.v r1) {
                r0 = this;
                Oc.g r1 = new Oc.g
                Oc.g$d<Data> r0 = r0.f14947a
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b extends Oc.g.a<android.os.ParcelFileDescriptor> {
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.io.File f14948a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oc.g.d<Data> f14949b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Data f14950c;

        public c(java.io.File r1, Oc.g.d<Data> r2) {
                r0 = this;
                r0.<init>()
                r0.f14948a = r1
                r0.f14949b = r2
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<Data> a() {
                r0 = this;
                Oc.g$d<Data> r0 = r0.f14949b
                java.lang.Class r0 = r0.a()
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r1 = this;
                Data r0 = r1.f14950c
                if (r0 == 0) goto L9
                Oc.g$d<Data> r1 = r1.f14949b     // Catch: java.io.IOException -> L9
                r1.b(r0)     // Catch: java.io.IOException -> L9
            L9:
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
        public final void e(com.bumptech.glide.g r2, com.bumptech.glide.load.data.d.a<? super Data> r3) {
                r1 = this;
                Oc.g$d<Data> r2 = r1.f14949b     // Catch: java.io.FileNotFoundException -> Le
                java.io.File r0 = r1.f14948a     // Catch: java.io.FileNotFoundException -> Le
                java.lang.Object r2 = r2.c(r0)     // Catch: java.io.FileNotFoundException -> Le
                r1.f14950c = r2     // Catch: java.io.FileNotFoundException -> Le
                r3.f(r2)     // Catch: java.io.FileNotFoundException -> Le
                return
            Le:
                r1 = move-exception
                java.lang.String r2 = "FileLoader"
                r0 = 3
                android.util.Log.isLoggable(r2, r0)
                r3.c(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface d<Data> {
        java.lang.Class<Data> a();

        void b(Data r1) throws java.io.IOException;

        Data c(java.io.File r1) throws java.io.FileNotFoundException;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class e extends Oc.g.a<java.io.InputStream> {
    }

    public g(Oc.g.d<Data> r1) {
            r0 = this;
            r0.<init>()
            r0.f14946a = r1
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(java.io.File r1) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(java.io.File r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            java.io.File r1 = (java.io.File) r1
            Oc.r$a r2 = new Oc.r$a
            dd.d r3 = new dd.d
            r3.<init>(r1)
            Oc.g$c r4 = new Oc.g$c
            Oc.g$d<Data> r0 = r0.f14946a
            r4.<init>(r1, r0)
            r2.<init>(r3, r4)
            return r2
    }
}
