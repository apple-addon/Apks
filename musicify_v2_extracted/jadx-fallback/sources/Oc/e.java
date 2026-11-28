package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e<Model, Data> implements Oc.r<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.e.b.a f14931a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a<Data> implements com.bumptech.glide.load.data.d<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f14932a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Oc.e.b.a f14933b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public java.io.ByteArrayInputStream f14934c;

        public a(java.lang.String r1, Oc.e.b.a r2) {
                r0 = this;
                r0.<init>()
                r0.f14932a = r1
                r0.f14933b = r2
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<Data> a() {
                r0 = this;
                java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r0 = this;
                java.io.ByteArrayInputStream r0 = r0.f14934c     // Catch: java.io.IOException -> L5
                r0.close()     // Catch: java.io.IOException -> L5
            L5:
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
                Oc.e$b$a r2 = r1.f14933b     // Catch: java.lang.IllegalArgumentException -> Le
                java.lang.String r0 = r1.f14932a     // Catch: java.lang.IllegalArgumentException -> Le
                java.io.ByteArrayInputStream r2 = r2.a(r0)     // Catch: java.lang.IllegalArgumentException -> Le
                r1.f14934c = r2     // Catch: java.lang.IllegalArgumentException -> Le
                r3.f(r2)     // Catch: java.lang.IllegalArgumentException -> Le
                return
            Le:
                r1 = move-exception
                r3.c(r1)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b<Model> implements Oc.s<Model, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Oc.e.b.a f14935a;

        /* JADX INFO: compiled from: MusicApp */
        public class a {
            public final java.io.ByteArrayInputStream a(java.lang.String r4) throws java.lang.IllegalArgumentException {
                    r3 = this;
                    java.lang.String r3 = "data:image"
                    boolean r3 = r4.startsWith(r3)
                    if (r3 == 0) goto L3e
                    r3 = 44
                    int r3 = r4.indexOf(r3)
                    r0 = -1
                    if (r3 == r0) goto L36
                    r0 = 0
                    java.lang.String r1 = r4.substring(r0, r3)
                    java.lang.String r2 = ";base64"
                    boolean r1 = r1.endsWith(r2)
                    if (r1 == 0) goto L2e
                    int r3 = r3 + 1
                    java.lang.String r3 = r4.substring(r3)
                    byte[] r3 = android.util.Base64.decode(r3, r0)
                    java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
                    r4.<init>(r3)
                    return r4
                L2e:
                    java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                    java.lang.String r4 = "Not a base64 image data URL."
                    r3.<init>(r4)
                    throw r3
                L36:
                    java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                    java.lang.String r4 = "Missing comma in data URL."
                    r3.<init>(r4)
                    throw r3
                L3e:
                    java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                    java.lang.String r4 = "Not a valid image data URL."
                    r3.<init>(r4)
                    throw r3
            }
        }

        public b() {
                r1 = this;
                r1.<init>()
                Oc.e$b$a r0 = new Oc.e$b$a
                r0.<init>()
                r1.f14935a = r0
                return
        }

        @Override // Oc.s
        public final Oc.r<Model, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Oc.e r1 = new Oc.e
                Oc.e$b$a r0 = r0.f14935a
                r1.<init>(r0)
                return r1
        }
    }

    public e(Oc.e.b.a r1) {
            r0 = this;
            r0.<init>()
            r0.f14931a = r1
            return
    }

    @Override // Oc.r
    public final boolean a(Model r1) {
            r0 = this;
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "data:image"
            boolean r0 = r0.startsWith(r1)
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a<Data> b(Model r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            Oc.r$a r2 = new Oc.r$a
            dd.d r3 = new dd.d
            r3.<init>(r1)
            Oc.e$a r4 = new Oc.e$a
            java.lang.String r1 = r1.toString()
            Oc.e$b$a r0 = r0.f14931a
            r4.<init>(r1, r0)
            r2.<init>(r3, r4)
            return r2
    }
}
