package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class y<Data> implements Oc.r<java.lang.String, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Oc.r<android.net.Uri, Data> f15007a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<java.lang.String, android.content.res.AssetFileDescriptor> {
        @Override // Oc.s
        public final Oc.r<java.lang.String, android.content.res.AssetFileDescriptor> c(Oc.v r3) {
                r2 = this;
                Oc.y r2 = new Oc.y
                java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
                java.lang.Class<android.content.res.AssetFileDescriptor> r1 = android.content.res.AssetFileDescriptor.class
                Oc.r r3 = r3.b(r0, r1)
                r2.<init>(r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements Oc.s<java.lang.String, android.os.ParcelFileDescriptor> {
        @Override // Oc.s
        public final Oc.r<java.lang.String, android.os.ParcelFileDescriptor> c(Oc.v r3) {
                r2 = this;
                Oc.y r2 = new Oc.y
                java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
                java.lang.Class<android.os.ParcelFileDescriptor> r1 = android.os.ParcelFileDescriptor.class
                Oc.r r3 = r3.b(r0, r1)
                r2.<init>(r3)
                return r2
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c implements Oc.s<java.lang.String, java.io.InputStream> {
        @Override // Oc.s
        public final Oc.r<java.lang.String, java.io.InputStream> c(Oc.v r3) {
                r2 = this;
                Oc.y r2 = new Oc.y
                java.lang.Class<android.net.Uri> r0 = android.net.Uri.class
                java.lang.Class<java.io.InputStream> r1 = java.io.InputStream.class
                Oc.r r3 = r3.b(r0, r1)
                r2.<init>(r3)
                return r2
        }
    }

    public y(Oc.r<android.net.Uri, Data> r1) {
            r0 = this;
            r0.<init>()
            r0.f15007a = r1
            return
    }

    @Override // Oc.r
    public final /* bridge */ /* synthetic */ boolean a(java.lang.String r1) {
            r0 = this;
            java.lang.String r1 = (java.lang.String) r1
            r0 = 1
            return r0
    }

    @Override // Oc.r
    public final Oc.r.a b(java.lang.String r4, int r5, int r6, Ic.i r7) {
            r3 = this;
            java.lang.String r4 = (java.lang.String) r4
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 == 0) goto Lb
            r4 = r1
            goto L33
        Lb:
            r0 = 0
            char r0 = r4.charAt(r0)
            r2 = 47
            if (r0 != r2) goto L1e
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            android.net.Uri r4 = android.net.Uri.fromFile(r0)
            goto L33
        L1e:
            android.net.Uri r0 = android.net.Uri.parse(r4)
            java.lang.String r2 = r0.getScheme()
            if (r2 != 0) goto L32
            java.io.File r0 = new java.io.File
            r0.<init>(r4)
            android.net.Uri r4 = android.net.Uri.fromFile(r0)
            goto L33
        L32:
            r4 = r0
        L33:
            if (r4 == 0) goto L43
            Oc.r<android.net.Uri, Data> r3 = r3.f15007a
            boolean r0 = r3.a(r4)
            if (r0 != 0) goto L3e
            goto L43
        L3e:
            Oc.r$a r3 = r3.b(r4, r5, r6, r7)
            return r3
        L43:
            return r1
    }
}
