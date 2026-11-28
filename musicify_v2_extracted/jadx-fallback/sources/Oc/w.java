package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class w<Data> implements Oc.r<java.lang.Integer, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.r<android.net.Uri, Data> f14998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final android.content.res.Resources f14999b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<java.lang.Integer, android.content.res.AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources f15000a;

        public a(android.content.res.Resources r1) {
                r0 = this;
                r0.<init>()
                r0.f15000a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, android.content.res.AssetFileDescriptor> c(Oc.v r4) {
                r3 = this;
                Oc.w r0 = new Oc.w
                java.lang.Class<android.net.Uri> r1 = android.net.Uri.class
                java.lang.Class<android.content.res.AssetFileDescriptor> r2 = android.content.res.AssetFileDescriptor.class
                Oc.r r4 = r4.b(r1, r2)
                android.content.res.Resources r3 = r3.f15000a
                r0.<init>(r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Oc.s<java.lang.Integer, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources f15001a;

        public b(android.content.res.Resources r1) {
                r0 = this;
                r0.<init>()
                r0.f15001a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, java.io.InputStream> c(Oc.v r4) {
                r3 = this;
                Oc.w r0 = new Oc.w
                java.lang.Class<android.net.Uri> r1 = android.net.Uri.class
                java.lang.Class<java.io.InputStream> r2 = java.io.InputStream.class
                Oc.r r4 = r4.b(r1, r2)
                android.content.res.Resources r3 = r3.f15001a
                r0.<init>(r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Oc.s<java.lang.Integer, android.net.Uri> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.res.Resources f15002a;

        public c(android.content.res.Resources r1) {
                r0 = this;
                r0.<init>()
                r0.f15002a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<java.lang.Integer, android.net.Uri> c(Oc.v r2) {
                r1 = this;
                Oc.w r2 = new Oc.w
                Oc.z<?> r0 = Oc.z.f15008a
                android.content.res.Resources r1 = r1.f15002a
                r2.<init>(r1, r0)
                return r2
        }
    }

    public w(android.content.res.Resources r1, Oc.r<android.net.Uri, Data> r2) {
            r0 = this;
            r0.<init>()
            r0.f14999b = r1
            r0.f14998a = r2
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
    public final Oc.r.a b(java.lang.Integer r6, int r7, int r8, Ic.i r9) {
            r5 = this;
            java.lang.Integer r6 = (java.lang.Integer) r6
            android.content.res.Resources r0 = r5.f14999b
            java.lang.String r1 = "android.resource://"
            r2 = 0
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r3.<init>(r1)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            int r1 = r6.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L3e
            java.lang.String r1 = r0.getResourcePackageName(r1)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r3.append(r1)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r1 = 47
            r3.append(r1)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            int r4 = r6.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L3e
            java.lang.String r4 = r0.getResourceTypeName(r4)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r3.append(r4)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r3.append(r1)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            int r6 = r6.intValue()     // Catch: android.content.res.Resources.NotFoundException -> L3e
            java.lang.String r6 = r0.getResourceEntryName(r6)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            r3.append(r6)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            java.lang.String r6 = r3.toString()     // Catch: android.content.res.Resources.NotFoundException -> L3e
            android.net.Uri r6 = android.net.Uri.parse(r6)     // Catch: android.content.res.Resources.NotFoundException -> L3e
            goto L45
        L3e:
            java.lang.String r6 = "ResourceLoader"
            r0 = 5
            android.util.Log.isLoggable(r6, r0)
            r6 = r2
        L45:
            if (r6 != 0) goto L48
            goto L4e
        L48:
            Oc.r<android.net.Uri, Data> r5 = r5.f14998a
            Oc.r$a r2 = r5.b(r6, r7, r8, r9)
        L4e:
            return r2
    }
}
