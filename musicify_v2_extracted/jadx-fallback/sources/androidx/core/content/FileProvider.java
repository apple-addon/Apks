package androidx.core.content;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class FileProvider extends android.content.ContentProvider {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final java.lang.String[] f30483d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final java.io.File f30484e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final java.util.HashMap<java.lang.String, androidx.core.content.FileProvider.a> f30485f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.Object f30486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public java.lang.String f30487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.core.content.FileProvider.a f30488c;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
        android.net.Uri a(java.io.File r1);

        java.io.File b(android.net.Uri r1);
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b implements androidx.core.content.FileProvider.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final java.lang.String f30489a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final java.util.HashMap<java.lang.String, java.io.File> f30490b;

        public b(java.lang.String r2) {
                r1 = this;
                r1.<init>()
                java.util.HashMap r0 = new java.util.HashMap
                r0.<init>()
                r1.f30490b = r0
                r1.f30489a = r2
                return
        }

        @Override // androidx.core.content.FileProvider.a
        public final android.net.Uri a(java.io.File r9) {
                r8 = this;
                java.lang.String r9 = r9.getCanonicalPath()     // Catch: java.io.IOException -> Lc9
                java.util.HashMap<java.lang.String, java.io.File> r0 = r8.f30490b
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
                r1 = 0
            Lf:
                boolean r2 = r0.hasNext()
                r3 = 47
                if (r2 == 0) goto L5c
                java.lang.Object r2 = r0.next()
                java.util.Map$Entry r2 = (java.util.Map.Entry) r2
                java.lang.Object r4 = r2.getValue()
                java.io.File r4 = (java.io.File) r4
                java.lang.String r4 = r4.getPath()
                java.lang.String r5 = androidx.core.content.FileProvider.a(r9)
                java.lang.String r6 = androidx.core.content.FileProvider.a(r4)
                java.lang.StringBuilder r7 = new java.lang.StringBuilder
                r7.<init>()
                r7.append(r6)
                r7.append(r3)
                java.lang.String r3 = r7.toString()
                boolean r3 = r5.startsWith(r3)
                if (r3 == 0) goto Lf
                if (r1 == 0) goto L5a
                int r3 = r4.length()
                java.lang.Object r4 = r1.getValue()
                java.io.File r4 = (java.io.File) r4
                java.lang.String r4 = r4.getPath()
                int r4 = r4.length()
                if (r3 <= r4) goto Lf
            L5a:
                r1 = r2
                goto Lf
            L5c:
                if (r1 == 0) goto Lbd
                java.lang.Object r0 = r1.getValue()
                java.io.File r0 = (java.io.File) r0
                java.lang.String r0 = r0.getPath()
                java.lang.String r2 = "/"
                boolean r4 = r0.endsWith(r2)
                if (r4 == 0) goto L79
                int r0 = r0.length()
                java.lang.String r9 = r9.substring(r0)
                goto L83
            L79:
                int r0 = r0.length()
                int r0 = r0 + 1
                java.lang.String r9 = r9.substring(r0)
            L83:
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                r0.<init>()
                java.lang.Object r1 = r1.getKey()
                java.lang.String r1 = (java.lang.String) r1
                java.lang.String r1 = android.net.Uri.encode(r1)
                r0.append(r1)
                r0.append(r3)
                java.lang.String r9 = android.net.Uri.encode(r9, r2)
                r0.append(r9)
                java.lang.String r9 = r0.toString()
                android.net.Uri$Builder r0 = new android.net.Uri$Builder
                r0.<init>()
                java.lang.String r1 = "content"
                android.net.Uri$Builder r0 = r0.scheme(r1)
                java.lang.String r8 = r8.f30489a
                android.net.Uri$Builder r8 = r0.authority(r8)
                android.net.Uri$Builder r8 = r8.encodedPath(r9)
                android.net.Uri r8 = r8.build()
                return r8
            Lbd:
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Failed to find configured root that contains "
                java.lang.String r9 = A.b.e(r0, r9)
                r8.<init>(r9)
                throw r8
            Lc9:
                java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Failed to resolve canonical path for "
                java.lang.String r9 = J3.G.b(r9, r0)
                r8.<init>(r9)
                throw r8
        }

        @Override // androidx.core.content.FileProvider.a
        public final java.io.File b(android.net.Uri r6) {
                r5 = this;
                java.lang.String r0 = r6.getEncodedPath()
                r1 = 47
                r2 = 1
                int r3 = r0.indexOf(r1, r2)
                r4 = -1
                if (r3 == r4) goto L78
                java.lang.String r4 = r0.substring(r2, r3)
                java.lang.String r4 = android.net.Uri.decode(r4)
                int r3 = r3 + r2
                java.lang.String r0 = r0.substring(r3)
                java.lang.String r0 = android.net.Uri.decode(r0)
                java.util.HashMap<java.lang.String, java.io.File> r5 = r5.f30490b
                java.lang.Object r5 = r5.get(r4)
                java.io.File r5 = (java.io.File) r5
                if (r5 == 0) goto L6c
                java.io.File r6 = new java.io.File
                r6.<init>(r5, r0)
                java.io.File r6 = r6.getCanonicalFile()     // Catch: java.io.IOException -> L60
                java.lang.String r0 = r6.getPath()
                java.lang.String r5 = r5.getPath()
                java.lang.String r0 = androidx.core.content.FileProvider.a(r0)
                java.lang.String r5 = androidx.core.content.FileProvider.a(r5)
                java.lang.StringBuilder r2 = new java.lang.StringBuilder
                r2.<init>()
                r2.append(r5)
                r2.append(r1)
                java.lang.String r5 = r2.toString()
                boolean r5 = r0.startsWith(r5)
                if (r5 == 0) goto L58
                return r6
            L58:
                java.lang.SecurityException r5 = new java.lang.SecurityException
                java.lang.String r6 = "Resolved path jumped beyond configured root"
                r5.<init>(r6)
                throw r5
            L60:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Failed to resolve canonical path for "
                java.lang.String r6 = J3.G.b(r6, r0)
                r5.<init>(r6)
                throw r5
            L6c:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Unable to find configured root for "
                java.lang.String r6 = J3.C.e(r6, r0)
                r5.<init>(r6)
                throw r5
            L78:
                java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "Unable to find path from root: "
                java.lang.String r6 = J3.C.e(r6, r0)
                r5.<init>(r6)
                throw r5
        }
    }

    static {
            java.lang.String r0 = "_display_name"
            java.lang.String r1 = "_size"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            androidx.core.content.FileProvider.f30483d = r0
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "/"
            r0.<init>(r1)
            androidx.core.content.FileProvider.f30484e = r0
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            androidx.core.content.FileProvider.f30485f = r0
            return
    }

    public FileProvider() {
            r1 = this;
            r1.<init>()
            java.lang.Object r0 = new java.lang.Object
            r0.<init>()
            r1.f30486a = r0
            return
    }

    public static java.lang.String a(java.lang.String r3) {
            int r0 = r3.length()
            if (r0 <= 0) goto L19
            int r0 = r3.length()
            r1 = 1
            int r0 = r0 - r1
            char r0 = r3.charAt(r0)
            r2 = 47
            if (r0 != r2) goto L19
            r0 = 0
            java.lang.String r3 = J3.F.c(r1, r0, r3)
        L19:
            return r3
    }

    public static androidx.core.content.FileProvider.a c(android.content.Context r2, java.lang.String r3) {
            java.util.HashMap<java.lang.String, androidx.core.content.FileProvider$a> r0 = androidx.core.content.FileProvider.f30485f
            monitor-enter(r0)
            java.lang.Object r1 = r0.get(r3)     // Catch: java.lang.Throwable -> L13
            androidx.core.content.FileProvider$a r1 = (androidx.core.content.FileProvider.a) r1     // Catch: java.lang.Throwable -> L13
            if (r1 != 0) goto L27
            androidx.core.content.FileProvider$b r1 = e(r2, r3)     // Catch: java.lang.Throwable -> L13 org.xmlpull.v1.XmlPullParserException -> L15 java.io.IOException -> L1e
            r0.put(r3, r1)     // Catch: java.lang.Throwable -> L13
            goto L27
        L13:
            r2 = move-exception
            goto L29
        L15:
            r2 = move-exception
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data"
            r3.<init>(r1, r2)     // Catch: java.lang.Throwable -> L13
            throw r3     // Catch: java.lang.Throwable -> L13
        L1e:
            r2 = move-exception
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> L13
            java.lang.String r1 = "Failed to parse android.support.FILE_PROVIDER_PATHS meta-data"
            r3.<init>(r1, r2)     // Catch: java.lang.Throwable -> L13
            throw r3     // Catch: java.lang.Throwable -> L13
        L27:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            return r1
        L29:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L13
            throw r2
    }

    public static android.net.Uri d(android.content.Context r0, java.io.File r1, java.lang.String r2) {
            androidx.core.content.FileProvider$a r0 = c(r0, r2)
            android.net.Uri r0 = r0.a(r1)
            return r0
    }

    public static androidx.core.content.FileProvider.b e(android.content.Context r7, java.lang.String r8) throws java.io.IOException, org.xmlpull.v1.XmlPullParserException {
            androidx.core.content.FileProvider$b r0 = new androidx.core.content.FileProvider$b
            r0.<init>(r8)
            android.content.pm.PackageManager r1 = r7.getPackageManager()
            r2 = 128(0x80, float:1.8E-43)
            android.content.pm.ProviderInfo r1 = r1.resolveContentProvider(r8, r2)
            if (r1 == 0) goto Ldf
            android.content.pm.PackageManager r8 = r7.getPackageManager()
            java.lang.String r2 = "android.support.FILE_PROVIDER_PATHS"
            android.content.res.XmlResourceParser r8 = r1.loadXmlMetaData(r8, r2)
            if (r8 == 0) goto Ld7
        L1d:
            int r1 = r8.next()
            r2 = 1
            if (r1 == r2) goto Ld6
            r2 = 2
            if (r1 != r2) goto L1d
            java.lang.String r1 = r8.getName()
            r2 = 0
            java.lang.String r3 = "name"
            java.lang.String r3 = r8.getAttributeValue(r2, r3)
            java.lang.String r4 = "path"
            java.lang.String r4 = r8.getAttributeValue(r2, r4)
            java.lang.String r5 = "root-path"
            boolean r5 = r5.equals(r1)
            r6 = 0
            if (r5 == 0) goto L44
            java.io.File r2 = androidx.core.content.FileProvider.f30484e
            goto La0
        L44:
            java.lang.String r5 = "files-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L51
            java.io.File r2 = r7.getFilesDir()
            goto La0
        L51:
            java.lang.String r5 = "cache-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L5e
            java.io.File r2 = r7.getCacheDir()
            goto La0
        L5e:
            java.lang.String r5 = "external-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L6b
            java.io.File r2 = android.os.Environment.getExternalStorageDirectory()
            goto La0
        L6b:
            java.lang.String r5 = "external-files-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L7d
            java.io.File[] r1 = r7.getExternalFilesDirs(r2)
            int r5 = r1.length
            if (r5 <= 0) goto La0
            r2 = r1[r6]
            goto La0
        L7d:
            java.lang.String r5 = "external-cache-path"
            boolean r5 = r5.equals(r1)
            if (r5 == 0) goto L8f
            java.io.File[] r1 = r7.getExternalCacheDirs()
            int r5 = r1.length
            if (r5 <= 0) goto La0
            r2 = r1[r6]
            goto La0
        L8f:
            java.lang.String r5 = "external-media-path"
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto La0
            java.io.File[] r1 = r7.getExternalMediaDirs()
            int r5 = r1.length
            if (r5 <= 0) goto La0
            r2 = r1[r6]
        La0:
            if (r2 == 0) goto L1d
            java.lang.String[] r1 = new java.lang.String[]{r4}
            r1 = r1[r6]
            if (r1 == 0) goto Lb0
            java.io.File r4 = new java.io.File
            r4.<init>(r2, r1)
            r2 = r4
        Lb0:
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto Lce
            java.io.File r1 = r2.getCanonicalFile()     // Catch: java.io.IOException -> Lc1
            java.util.HashMap<java.lang.String, java.io.File> r2 = r0.f30490b
            r2.put(r3, r1)
            goto L1d
        Lc1:
            r7 = move-exception
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Failed to resolve canonical path for "
            java.lang.String r0 = J3.G.b(r2, r0)
            r8.<init>(r0, r7)
            throw r8
        Lce:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Name must not be empty"
            r7.<init>(r8)
            throw r7
        Ld6:
            return r0
        Ld7:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r8 = "Missing android.support.FILE_PROVIDER_PATHS meta-data"
            r7.<init>(r8)
            throw r7
        Ldf:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Couldn't find meta-data for provider with authority "
            java.lang.String r8 = A.b.e(r0, r8)
            r7.<init>(r8)
            throw r7
    }

    @Override // android.content.ContentProvider
    public final void attachInfo(android.content.Context r1, android.content.pm.ProviderInfo r2) {
            r0 = this;
            super.attachInfo(r1, r2)
            boolean r1 = r2.exported
            if (r1 != 0) goto L48
            boolean r1 = r2.grantUriPermissions
            if (r1 == 0) goto L40
            java.lang.String r1 = r2.authority
            if (r1 == 0) goto L38
            java.lang.String r1 = r1.trim()
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L38
            java.lang.String r1 = r2.authority
            java.lang.String r2 = ";"
            java.lang.String[] r1 = r1.split(r2)
            r2 = 0
            r1 = r1[r2]
            java.lang.Object r2 = r0.f30486a
            monitor-enter(r2)
            r0.f30487b = r1     // Catch: java.lang.Throwable -> L35
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            java.util.HashMap<java.lang.String, androidx.core.content.FileProvider$a> r0 = androidx.core.content.FileProvider.f30485f
            monitor-enter(r0)
            r0.remove(r1)     // Catch: java.lang.Throwable -> L32
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            return
        L32:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L32
            throw r1
        L35:
            r0 = move-exception
            monitor-exit(r2)     // Catch: java.lang.Throwable -> L35
            throw r0
        L38:
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.String r1 = "Provider must have a non-empty authority"
            r0.<init>(r1)
            throw r0
        L40:
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.String r1 = "Provider must grant uri permissions"
            r0.<init>(r1)
            throw r0
        L48:
            java.lang.SecurityException r0 = new java.lang.SecurityException
            java.lang.String r1 = "Provider must not be exported"
            r0.<init>(r1)
            throw r0
    }

    public final androidx.core.content.FileProvider.a b() {
            r3 = this;
            java.lang.Object r0 = r3.f30486a
            monitor-enter(r0)
            java.lang.String r1 = r3.f30487b     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = "mAuthority is null. Did you override attachInfo and did not call super.attachInfo()?"
            if (r1 == 0) goto L20
            androidx.core.content.FileProvider$a r1 = r3.f30488c     // Catch: java.lang.Throwable -> L1a
            if (r1 != 0) goto L1c
            android.content.Context r1 = r3.getContext()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r3.f30487b     // Catch: java.lang.Throwable -> L1a
            androidx.core.content.FileProvider$a r1 = c(r1, r2)     // Catch: java.lang.Throwable -> L1a
            r3.f30488c = r1     // Catch: java.lang.Throwable -> L1a
            goto L1c
        L1a:
            r3 = move-exception
            goto L26
        L1c:
            androidx.core.content.FileProvider$a r3 = r3.f30488c     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            return r3
        L20:
            java.lang.NullPointerException r3 = new java.lang.NullPointerException     // Catch: java.lang.Throwable -> L1a
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L1a
            throw r3     // Catch: java.lang.Throwable -> L1a
        L26:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1a
            throw r3
    }

    @Override // android.content.ContentProvider
    public final int delete(android.net.Uri r1, java.lang.String r2, java.lang.String[] r3) {
            r0 = this;
            androidx.core.content.FileProvider$a r0 = r0.b()
            java.io.File r0 = r0.b(r1)
            boolean r0 = r0.delete()
            return r0
    }

    @Override // android.content.ContentProvider
    public final java.lang.String getType(android.net.Uri r2) {
            r1 = this;
            androidx.core.content.FileProvider$a r1 = r1.b()
            java.io.File r1 = r1.b(r2)
            java.lang.String r2 = r1.getName()
            r0 = 46
            int r2 = r2.lastIndexOf(r0)
            if (r2 < 0) goto L29
            java.lang.String r1 = r1.getName()
            int r2 = r2 + 1
            java.lang.String r1 = r1.substring(r2)
            android.webkit.MimeTypeMap r2 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r1 = r2.getMimeTypeFromExtension(r1)
            if (r1 == 0) goto L29
            return r1
        L29:
            java.lang.String r1 = "application/octet-stream"
            return r1
    }

    @Override // android.content.ContentProvider
    public final java.lang.String getTypeAnonymous(android.net.Uri r1) {
            r0 = this;
            java.lang.String r0 = "application/octet-stream"
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.net.Uri insert(android.net.Uri r1, android.content.ContentValues r2) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "No external inserts"
            r0.<init>(r1)
            throw r0
    }

    @Override // android.content.ContentProvider
    public final boolean onCreate() {
            r0 = this;
            r0 = 1
            return r0
    }

    @Override // android.content.ContentProvider
    @android.annotation.SuppressLint({"UnknownNullness"})
    public final android.os.ParcelFileDescriptor openFile(android.net.Uri r1, java.lang.String r2) throws java.io.FileNotFoundException {
            r0 = this;
            androidx.core.content.FileProvider$a r0 = r0.b()
            java.io.File r0 = r0.b(r1)
            java.lang.String r1 = "r"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L13
            r1 = 268435456(0x10000000, float:2.524355E-29)
            goto L53
        L13:
            java.lang.String r1 = "w"
            boolean r1 = r1.equals(r2)
            if (r1 != 0) goto L51
            java.lang.String r1 = "wt"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L24
            goto L51
        L24:
            java.lang.String r1 = "wa"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L2f
            r1 = 704643072(0x2a000000, float:1.1368684E-13)
            goto L53
        L2f:
            java.lang.String r1 = "rw"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L3a
            r1 = 939524096(0x38000000, float:3.0517578E-5)
            goto L53
        L3a:
            java.lang.String r1 = "rwt"
            boolean r1 = r1.equals(r2)
            if (r1 == 0) goto L45
            r1 = 1006632960(0x3c000000, float:0.0078125)
            goto L53
        L45:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Invalid mode: "
            java.lang.String r1 = A.b.e(r1, r2)
            r0.<init>(r1)
            throw r0
        L51:
            r1 = 738197504(0x2c000000, float:1.8189894E-12)
        L53:
            android.os.ParcelFileDescriptor r0 = android.os.ParcelFileDescriptor.open(r0, r1)
            return r0
    }

    @Override // android.content.ContentProvider
    public final android.database.Cursor query(android.net.Uri r7, java.lang.String[] r8, java.lang.String r9, java.lang.String[] r10, java.lang.String r11) {
            r6 = this;
            androidx.core.content.FileProvider$a r6 = r6.b()
            java.io.File r6 = r6.b(r7)
            java.lang.String r9 = "displayName"
            java.lang.String r7 = r7.getQueryParameter(r9)
            if (r8 != 0) goto L12
            java.lang.String[] r8 = androidx.core.content.FileProvider.f30483d
        L12:
            int r9 = r8.length
            java.lang.String[] r9 = new java.lang.String[r9]
            int r10 = r8.length
            java.lang.Object[] r10 = new java.lang.Object[r10]
            int r11 = r8.length
            r0 = 0
            r1 = r0
            r2 = r1
        L1c:
            if (r1 >= r11) goto L52
            r3 = r8[r1]
            java.lang.String r4 = "_display_name"
            boolean r5 = r4.equals(r3)
            if (r5 == 0) goto L38
            r9[r2] = r4
            int r3 = r2 + 1
            if (r7 != 0) goto L33
            java.lang.String r4 = r6.getName()
            goto L34
        L33:
            r4 = r7
        L34:
            r10[r2] = r4
        L36:
            r2 = r3
            goto L4f
        L38:
            java.lang.String r4 = "_size"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L4f
            r9[r2] = r4
            int r3 = r2 + 1
            long r4 = r6.length()
            java.lang.Long r4 = java.lang.Long.valueOf(r4)
            r10[r2] = r4
            goto L36
        L4f:
            int r1 = r1 + 1
            goto L1c
        L52:
            java.lang.String[] r6 = new java.lang.String[r2]
            java.lang.System.arraycopy(r9, r0, r6, r0, r2)
            java.lang.Object[] r7 = new java.lang.Object[r2]
            java.lang.System.arraycopy(r10, r0, r7, r0, r2)
            android.database.MatrixCursor r8 = new android.database.MatrixCursor
            r9 = 1
            r8.<init>(r6, r9)
            r8.addRow(r7)
            return r8
    }

    @Override // android.content.ContentProvider
    public final int update(android.net.Uri r1, android.content.ContentValues r2, java.lang.String r3, java.lang.String[] r4) {
            r0 = this;
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "No external updates"
            r0.<init>(r1)
            throw r0
    }
}
