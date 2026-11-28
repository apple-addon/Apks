package Oc;

/* JADX INFO: renamed from: Oc.a, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1815a<Data> implements Oc.r<android.net.Uri, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.res.AssetManager f14921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.Object f14922b;

    /* JADX INFO: renamed from: Oc.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0153a<Data> {
        com.bumptech.glide.load.data.d<Data> a(android.content.res.AssetManager r1, java.lang.String r2);
    }

    /* JADX INFO: renamed from: Oc.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Oc.s<android.net.Uri, android.content.res.AssetFileDescriptor>, Oc.C1815a.InterfaceC0153a<android.content.res.AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.AssetManager f14923a;

        public b(android.content.res.AssetManager r1) {
                r0 = this;
                r0.<init>()
                r0.f14923a = r1
                return
        }

        @Override // Oc.C1815a.InterfaceC0153a
        public final com.bumptech.glide.load.data.d<android.content.res.AssetFileDescriptor> a(android.content.res.AssetManager r1, java.lang.String r2) {
                r0 = this;
                com.bumptech.glide.load.data.h r0 = new com.bumptech.glide.load.data.h
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, android.content.res.AssetFileDescriptor> c(Oc.v r2) {
                r1 = this;
                Oc.a r2 = new Oc.a
                android.content.res.AssetManager r0 = r1.f14923a
                r2.<init>(r0, r1)
                return r2
        }
    }

    /* JADX INFO: renamed from: Oc.a$c */
    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Oc.s<android.net.Uri, java.io.InputStream>, Oc.C1815a.InterfaceC0153a<java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.AssetManager f14924a;

        public c(android.content.res.AssetManager r1) {
                r0 = this;
                r0.<init>()
                r0.f14924a = r1
                return
        }

        @Override // Oc.C1815a.InterfaceC0153a
        public final com.bumptech.glide.load.data.d<java.io.InputStream> a(android.content.res.AssetManager r1, java.lang.String r2) {
                r0 = this;
                com.bumptech.glide.load.data.m r0 = new com.bumptech.glide.load.data.m
                r0.<init>(r1, r2)
                return r0
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r2) {
                r1 = this;
                Oc.a r2 = new Oc.a
                android.content.res.AssetManager r0 = r1.f14924a
                r2.<init>(r0, r1)
                return r2
        }
    }

    public C1815a(android.content.res.AssetManager r1, Oc.C1815a.InterfaceC0153a<Data> r2) {
            r0 = this;
            r0.<init>()
            r0.f14921a = r1
            r0.f14922b = r2
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r2) {
            r1 = this;
            android.net.Uri r2 = (android.net.Uri) r2
            java.lang.String r1 = r2.getScheme()
            java.lang.String r0 = "file"
            boolean r1 = r0.equals(r1)
            r0 = 0
            if (r1 == 0) goto L2b
            java.util.List r1 = r2.getPathSegments()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L2b
            java.util.List r1 = r2.getPathSegments()
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r2 = "android_asset"
            boolean r1 = r2.equals(r1)
            if (r1 == 0) goto L2b
            r1 = 1
            return r1
        L2b:
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(android.net.Uri r1, int r2, int r3, Ic.i r4) {
            r0 = this;
            android.net.Uri r1 = (android.net.Uri) r1
            java.lang.String r2 = r1.toString()
            r3 = 22
            java.lang.String r2 = r2.substring(r3)
            Oc.r$a r3 = new Oc.r$a
            dd.d r4 = new dd.d
            r4.<init>(r1)
            java.lang.Object r1 = r0.f14922b
            android.content.res.AssetManager r0 = r0.f14921a
            com.bumptech.glide.load.data.d r0 = r1.a(r0, r2)
            r3.<init>(r4, r0)
            return r3
    }
}
