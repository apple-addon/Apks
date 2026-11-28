package Oc;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class x<DataT> implements Oc.r<android.net.Uri, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.content.Context f15003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Oc.r<java.lang.Integer, DataT> f15004b;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements Oc.s<android.net.Uri, android.content.res.AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15005a;

        public a(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f15005a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, android.content.res.AssetFileDescriptor> c(Oc.v r4) {
                r3 = this;
                Oc.x r0 = new Oc.x
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<android.content.res.AssetFileDescriptor> r2 = android.content.res.AssetFileDescriptor.class
                Oc.r r4 = r4.b(r1, r2)
                android.content.Context r3 = r3.f15005a
                r0.<init>(r3, r4)
                return r0
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b implements Oc.s<android.net.Uri, java.io.InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final android.content.Context f15006a;

        public b(android.content.Context r1) {
                r0 = this;
                r0.<init>()
                r0.f15006a = r1
                return
        }

        @Override // Oc.s
        public final Oc.r<android.net.Uri, java.io.InputStream> c(Oc.v r4) {
                r3 = this;
                Oc.x r0 = new Oc.x
                java.lang.Class<java.lang.Integer> r1 = java.lang.Integer.class
                java.lang.Class<java.io.InputStream> r2 = java.io.InputStream.class
                Oc.r r4 = r4.b(r1, r2)
                android.content.Context r3 = r3.f15006a
                r0.<init>(r3, r4)
                return r0
        }
    }

    public x(android.content.Context r1, Oc.r<java.lang.Integer, DataT> r2) {
            r0 = this;
            r0.<init>()
            android.content.Context r1 = r1.getApplicationContext()
            r0.f15003a = r1
            r0.f15004b = r2
            return
    }

    @Override // Oc.r
    public final boolean a(android.net.Uri r3) {
            r2 = this;
            android.net.Uri r3 = (android.net.Uri) r3
            java.lang.String r0 = r3.getScheme()
            java.lang.String r1 = "android.resource"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L20
            android.content.Context r2 = r2.f15003a
            java.lang.String r2 = r2.getPackageName()
            java.lang.String r3 = r3.getAuthority()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L20
            r2 = 1
            return r2
        L20:
            r2 = 0
            return r2
    }

    @Override // Oc.r
    public final Oc.r.a b(android.net.Uri r9, int r10, int r11, Ic.i r12) {
            r8 = this;
            android.net.Uri r9 = (android.net.Uri) r9
            java.util.List r0 = r9.getPathSegments()
            int r1 = r0.size()
            Oc.r<java.lang.Integer, DataT> r2 = r8.f15004b
            r3 = 0
            r4 = 5
            r5 = 0
            java.lang.String r6 = "ResourceUriLoader"
            r7 = 1
            if (r1 != r7) goto L41
            java.util.List r8 = r9.getPathSegments()     // Catch: java.lang.NumberFormatException -> L37
            java.lang.Object r8 = r8.get(r3)     // Catch: java.lang.NumberFormatException -> L37
            java.lang.String r8 = (java.lang.String) r8     // Catch: java.lang.NumberFormatException -> L37
            int r8 = java.lang.Integer.parseInt(r8)     // Catch: java.lang.NumberFormatException -> L37
            if (r8 != 0) goto L2e
            boolean r8 = android.util.Log.isLoggable(r6, r4)     // Catch: java.lang.NumberFormatException -> L37
            if (r8 == 0) goto L84
            r9.toString()     // Catch: java.lang.NumberFormatException -> L37
            return r5
        L2e:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.NumberFormatException -> L37
            Oc.r$a r8 = r2.b(r8, r10, r11, r12)     // Catch: java.lang.NumberFormatException -> L37
            return r8
        L37:
            boolean r8 = android.util.Log.isLoggable(r6, r4)
            if (r8 == 0) goto L84
            java.util.Objects.toString(r9)
            goto L84
        L41:
            int r0 = r0.size()
            r1 = 2
            if (r0 != r1) goto L7b
            java.util.List r0 = r9.getPathSegments()
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.get(r7)
            java.lang.String r0 = (java.lang.String) r0
            android.content.Context r8 = r8.f15003a
            android.content.res.Resources r3 = r8.getResources()
            java.lang.String r8 = r8.getPackageName()
            int r8 = r3.getIdentifier(r0, r1, r8)
            if (r8 != 0) goto L72
            boolean r8 = android.util.Log.isLoggable(r6, r4)
            if (r8 == 0) goto L84
            r9.toString()
            return r5
        L72:
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            Oc.r$a r8 = r2.b(r8, r10, r11, r12)
            return r8
        L7b:
            boolean r8 = android.util.Log.isLoggable(r6, r4)
            if (r8 == 0) goto L84
            r9.toString()
        L84:
            return r5
    }
}
