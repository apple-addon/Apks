package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A<Data> implements Oc.r<android.net.Uri, Data> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final java.util.Set<java.lang.String> f14914b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f14915a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<android.net.Uri, android.content.res.AssetFileDescriptor>, Oc.A.c<android.content.res.AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f14916a;

        public a(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f14916a = r1
                return
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<android.content.res.AssetFileDescriptor> a(android.net.Uri r2) {
                r1 = this;
                com.bumptech.glide.load.data.a r0 = new com.bumptech.glide.load.data.a
                android.content.ContentResolver r1 = r1.f14916a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, android.content.res.AssetFileDescriptor> c(Oc.v r1) {
                r0 = this;
                Oc.A r1 = new Oc.A
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Oc.s<android.net.Uri, android.os.ParcelFileDescriptor>, Oc.A.c<android.os.ParcelFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f14917a;

        public b(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f14917a = r1
                return
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<android.os.ParcelFileDescriptor> a(android.net.Uri r2) {
                r1 = this;
                com.bumptech.glide.load.data.i r0 = new com.bumptech.glide.load.data.i
                android.content.ContentResolver r1 = r1.f14917a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, android.os.ParcelFileDescriptor> c(Oc.v r1) {
                r0 = this;
                Oc.A r1 = new Oc.A
                r1.<init>(r0)
                return r1
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c<Data> {
        com.bumptech.glide.load.data.d<Data> a(android.net.Uri r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class d implements Oc.s<android.net.Uri, java.io.InputStream>, Oc.A.c<java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.ContentResolver f14918a;

        public d(android.content.ContentResolver r1) {
                r0 = this;
                r0.<init>()
                r0.f14918a = r1
                return
        }

        @Override // Oc.A.c
        public final com.bumptech.glide.load.data.d<java.io.InputStream> a(android.net.Uri r2) {
                r1 = this;
                com.bumptech.glide.load.data.n r0 = new com.bumptech.glide.load.data.n
                android.content.ContentResolver r1 = r1.f14918a
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r1) {
                r0 = this;
                Oc.A r1 = new Oc.A
                r1.<init>(r0)
                return r1
        }
    }

    static {
            java.util.HashSet r0 = new java.util.HashSet
            java.lang.String r1 = "content"
            java.lang.String r2 = "android.resource"
            java.lang.String r3 = "file"
            java.lang.String[] r1 = new java.lang.String[]{r3, r1, r2}
            java.util.List r1 = java.util.Arrays.asList(r1)
            r0.<init>(r1)
            java.util.Set r0 = java.util.Collections.unmodifiableSet(r0)
            Oc.A.f14914b = r0
            return
    }

    public A(Oc.A.c<Data> r1) {
            r0 = this;
            r0.<init>()
            r0.f14915a = r1
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r1) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.util.Set<java.lang.String> r0 = Oc.A.f14914b
            java.lang.String r1 = r1.getScheme()
            boolean r0 = r0.contains(r1)
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(android.net.Uri r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            Oc.r$a r2 = new Oc.r$a
            dd.d r3 = new dd.d
            r3.<init>(r1)
            java.lang.Object r0 = r0.f14915a
            com.bumptech.glide.load.data.d r0 = r0.a(r1)
            r2.<init>(r3, r0)
            return r2
    }
}
