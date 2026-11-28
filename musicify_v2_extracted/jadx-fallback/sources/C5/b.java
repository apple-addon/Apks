package C5;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.util.ArrayList f1910a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements C5.b.InterfaceC0018b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public D5.c f1911a;

        @Override // C5.b.InterfaceC0018b
        public final android.webkit.WebResourceResponse a(java.lang.String r5) {
                r4 = this;
                r0 = 0
                D5.c r4 = r4.f1911a     // Catch: java.io.IOException -> L43
                r4.getClass()     // Catch: java.io.IOException -> L43
                int r1 = r5.length()     // Catch: java.io.IOException -> L43
                r2 = 1
                if (r1 <= r2) goto L1b
                r1 = 0
                char r1 = r5.charAt(r1)     // Catch: java.io.IOException -> L43
                r3 = 47
                if (r1 != r3) goto L1b
                java.lang.String r1 = r5.substring(r2)     // Catch: java.io.IOException -> L43
                goto L1c
            L1b:
                r1 = r5
            L1c:
                android.content.Context r4 = r4.f2664a     // Catch: java.io.IOException -> L43
                android.content.res.AssetManager r4 = r4.getAssets()     // Catch: java.io.IOException -> L43
                r2 = 2
                java.io.InputStream r4 = r4.open(r1, r2)     // Catch: java.io.IOException -> L43
                java.lang.String r2 = ".svgz"
                boolean r1 = r1.endsWith(r2)     // Catch: java.io.IOException -> L43
                if (r1 == 0) goto L35
                java.util.zip.GZIPInputStream r1 = new java.util.zip.GZIPInputStream     // Catch: java.io.IOException -> L43
                r1.<init>(r4)     // Catch: java.io.IOException -> L43
                r4 = r1
            L35:
                java.lang.String r5 = java.net.URLConnection.guessContentTypeFromName(r5)     // Catch: java.io.IOException -> L43
                if (r5 != 0) goto L3d
                java.lang.String r5 = "text/plain"
            L3d:
                android.webkit.WebResourceResponse r1 = new android.webkit.WebResourceResponse     // Catch: java.io.IOException -> L43
                r1.<init>(r5, r0, r4)     // Catch: java.io.IOException -> L43
                return r1
            L43:
                android.webkit.WebResourceResponse r4 = new android.webkit.WebResourceResponse
                r4.<init>(r0, r0, r0)
                return r4
        }
    }

    /* JADX INFO: renamed from: C5.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public interface InterfaceC0018b {
        android.webkit.WebResourceResponse a(java.lang.String r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f1912a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.lang.String f1913b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C5.b.InterfaceC0018b f1914c;

        public c(java.lang.String r3, C5.b.InterfaceC0018b r4) {
                r2 = this;
                r2.<init>()
                boolean r0 = r3.isEmpty()
                if (r0 != 0) goto L2b
                r0 = 0
                char r0 = r3.charAt(r0)
                r1 = 47
                if (r0 != r1) goto L2b
                java.lang.String r0 = "/"
                boolean r0 = r3.endsWith(r0)
                if (r0 == 0) goto L23
                java.lang.String r0 = "groupactivities.apple.com"
                r2.f1912a = r0
                r2.f1913b = r3
                r2.f1914c = r4
                return
            L23:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Path should end with a slash '/'"
                r2.<init>(r3)
                throw r2
            L2b:
                java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
                java.lang.String r3 = "Path should start with a slash '/'."
                r2.<init>(r3)
                throw r2
        }
    }

    public b(java.util.ArrayList r1) {
            r0 = this;
            r0.<init>()
            r0.f1910a = r1
            return
    }

    public final android.webkit.WebResourceResponse a(android.net.Uri r6) {
            r5 = this;
            java.util.ArrayList r5 = r5.f1910a
            java.util.Iterator r5 = r5.iterator()
        L6:
            boolean r0 = r5.hasNext()
            r1 = 0
            if (r0 == 0) goto L68
            java.lang.Object r0 = r5.next()
            C5.b$c r0 = (C5.b.c) r0
            r0.getClass()
            java.lang.String r2 = r6.getScheme()
            java.lang.String r3 = "http"
            boolean r2 = r2.equals(r3)
            java.lang.String r4 = r0.f1913b
            if (r2 == 0) goto L25
            goto L56
        L25:
            java.lang.String r2 = r6.getScheme()
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3c
            java.lang.String r2 = r6.getScheme()
            java.lang.String r3 = "https"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L3c
            goto L56
        L3c:
            java.lang.String r2 = r6.getAuthority()
            java.lang.String r3 = r0.f1912a
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L49
            goto L56
        L49:
            java.lang.String r2 = r6.getPath()
            boolean r2 = r2.startsWith(r4)
            if (r2 != 0) goto L54
            goto L56
        L54:
            C5.b$b r1 = r0.f1914c
        L56:
            if (r1 != 0) goto L59
            goto L6
        L59:
            java.lang.String r5 = r6.getPath()
            java.lang.String r6 = ""
            java.lang.String r5 = r5.replaceFirst(r4, r6)
            android.webkit.WebResourceResponse r5 = r1.a(r5)
            return r5
        L68:
            return r1
    }
}
