package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f<DataT> implements Oc.r<java.lang.Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f14936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f14937b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<java.lang.Integer, android.content.res.AssetFileDescriptor>, Oc.f.e<android.content.res.AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f14938a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f14938a = r1
                return
        }

        @Override // Oc.f.e
        public final java.lang.Class<android.content.res.AssetFileDescriptor> a() {
                r0 = this;
                java.lang.Class<android.content.res.AssetFileDescriptor> r0 = android.content.res.AssetFileDescriptor.class
                return r0
        }

        @Override // Oc.f.e
        public final void b(android.content.res.AssetFileDescriptor r1) throws java.io.IOException {
                r0 = this;
                android.content.res.AssetFileDescriptor r1 = (android.content.res.AssetFileDescriptor) r1
                r1.close()
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, android.content.res.AssetFileDescriptor> c(Oc.v r2) {
                r1 = this;
                Oc.f r2 = new Oc.f
                android.content.Context r0 = r1.f14938a
                r2.<init>(r0, r1)
                return r2
        }

        @Override // Oc.f.e
        public final java.lang.Object d(int r1, android.content.res.Resources.Theme r2, android.content.res.Resources r3) {
                r0 = this;
                android.content.res.AssetFileDescriptor r0 = r3.openRawResourceFd(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Oc.s<java.lang.Integer, android.graphics.drawable.Drawable>, Oc.f.e<android.graphics.drawable.Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f14939a;

        public b(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f14939a = r1
                return
        }

        @Override // Oc.f.e
        public final java.lang.Class<android.graphics.drawable.Drawable> a() {
                r0 = this;
                java.lang.Class<android.graphics.drawable.Drawable> r0 = android.graphics.drawable.Drawable.class
                return r0
        }

        @Override // Oc.f.e
        public final /* bridge */ /* synthetic */ void b(android.graphics.drawable.Drawable r1) throws java.io.IOException {
                r0 = this;
                android.graphics.drawable.Drawable r1 = (android.graphics.drawable.Drawable) r1
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, android.graphics.drawable.Drawable> c(Oc.v r2) {
                r1 = this;
                Oc.f r2 = new Oc.f
                android.content.Context r0 = r1.f14939a
                r2.<init>(r0, r1)
                return r2
        }

        @Override // Oc.f.e
        public final java.lang.Object d(int r1, android.content.res.Resources.Theme r2, android.content.res.Resources r3) {
                r0 = this;
                android.content.Context r0 = r0.f14939a
                android.graphics.drawable.Drawable r0 = Tc.b.a(r0, r0, r1, r2)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c implements Oc.s<java.lang.Integer, java.io.InputStream>, Oc.f.e<java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f14940a;

        public c(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f14940a = r1
                return
        }

        @Override // Oc.f.e
        public final java.lang.Class<java.io.InputStream> a() {
                r0 = this;
                java.lang.Class<java.io.InputStream> r0 = java.io.InputStream.class
                return r0
        }

        @Override // Oc.f.e
        public final void b(java.io.InputStream r1) throws java.io.IOException {
                r0 = this;
                java.io.InputStream r1 = (java.io.InputStream) r1
                r1.close()
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, java.io.InputStream> c(Oc.v r2) {
                r1 = this;
                Oc.f r2 = new Oc.f
                android.content.Context r0 = r1.f14940a
                r2.<init>(r0, r1)
                return r2
        }

        @Override // Oc.f.e
        public final java.lang.Object d(int r1, android.content.res.Resources.Theme r2, android.content.res.Resources r3) {
                r0 = this;
                java.io.InputStream r0 = r3.openRawResource(r1)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d<DataT> implements com.bumptech.glide.load.data.d<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources.Theme f14941a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final android.content.res.Resources f14942b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final java.lang.Object f14943c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f14944d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public DataT f14945e;

        public d(android.content.res.Resources.Theme r1, android.content.res.Resources r2, Oc.f.e<DataT> r3, int r4) {
                r0 = this;
                r0.<init>()
                r0.f14941a = r1
                r0.f14942b = r2
                r0.f14943c = r3
                r0.f14944d = r4
                return
        }

        @Override // com.bumptech.glide.load.data.d
        public final java.lang.Class<DataT> a() {
                r0 = this;
                java.lang.Object r0 = r0.f14943c
                java.lang.Class r0 = r0.a()
                return r0
        }

        @Override // com.bumptech.glide.load.data.d
        public final void b() {
                r1 = this;
                DataT r0 = r1.f14945e
                if (r0 == 0) goto L9
                java.lang.Object r1 = r1.f14943c     // Catch: java.io.IOException -> L9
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
        public final void e(com.bumptech.glide.g r4, com.bumptech.glide.load.data.d.a<? super DataT> r5) {
                r3 = this;
                java.lang.Object r4 = r3.f14943c     // Catch: android.content.res.Resources.NotFoundException -> L12
                android.content.res.Resources$Theme r0 = r3.f14941a     // Catch: android.content.res.Resources.NotFoundException -> L12
                android.content.res.Resources r1 = r3.f14942b     // Catch: android.content.res.Resources.NotFoundException -> L12
                int r2 = r3.f14944d     // Catch: android.content.res.Resources.NotFoundException -> L12
                java.lang.Object r4 = r4.d(r2, r0, r1)     // Catch: android.content.res.Resources.NotFoundException -> L12
                r3.f14945e = r4     // Catch: android.content.res.Resources.NotFoundException -> L12
                r5.f(r4)     // Catch: android.content.res.Resources.NotFoundException -> L12
                return
            L12:
                r3 = move-exception
                r5.c(r3)
                return
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface e<DataT> {
        java.lang.Class<DataT> a();

        void b(DataT r1) throws java.io.IOException;

        java.lang.Object d(int r1, android.content.res.Resources.Theme r2, android.content.res.Resources r3);
    }

    public f(android.content.Context r1, Oc.f.e<DataT> r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f14936a = r1
            r0.f14937b = r2
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(java.lang.Integer r1) {
            r0 = this;
            java.lang.Integer r1 = (java.lang.Integer) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(java.lang.Integer r3, int r4, int r5, Ic.i r6) {
            r2 = this;
            java.lang.Integer r3 = (java.lang.Integer) r3
            Ic.h<android.content.res.Resources$Theme> r4 = Tc.e.f21452b
            java.lang.Object r4 = r6.c(r4)
            android.content.res.Resources$Theme r4 = (android.content.res.Resources.Theme) r4
            if (r4 == 0) goto L11
            android.content.res.Resources r5 = r4.getResources()
            goto L17
        L11:
            android.content.Context r5 = r2.f14936a
            android.content.res.Resources r5 = r5.getResources()
        L17:
            Oc.r$a r6 = new Oc.r$a
            dd.d r0 = new dd.d
            r0.<init>(r3)
            Oc.f$d r1 = new Oc.f$d
            java.lang.Object r2 = r2.f14937b
            int r3 = r3.intValue()
            r1.<init>(r4, r5, r2, r3)
            r6.<init>(r0, r1)
            return r6
    }
}
