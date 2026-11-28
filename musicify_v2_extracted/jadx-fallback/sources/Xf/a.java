package Xf;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Uf.F<java.lang.String, java.lang.String> f26374f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Tf.c.a f26375g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final java.util.HashMap f26376h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Xf.a f26377i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Tf.f.a f26378j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.lang.String f26379a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final java.lang.String f26380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uf.F<java.lang.String, java.lang.String> f26381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public java.lang.String f26382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f26383e;

    static {
            java.nio.charset.Charset r0 = Tf.d.f21486a
            java.lang.String r0 = r0.name()
            java.lang.String r0 = Fi.i.l(r0)
            Uf.s r1 = Uf.C2492s.a()
            java.lang.String r2 = "charset"
            Fi.i.c(r2, r0)
            java.lang.Object r3 = r1.get(r2)
            java.util.Collection r3 = (java.util.Collection) r3
            if (r3 != 0) goto L23
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r1.put(r2, r3)
        L23:
            r3.add(r0)
            java.util.Set r0 = r1.entrySet()
            r1 = r0
            java.util.AbstractCollection r1 = (java.util.AbstractCollection) r1
            boolean r1 = r1.isEmpty()
            if (r1 == 0) goto L36
            Uf.x r0 = Uf.C2497x.f22901g
            goto L7c
        L36:
            Uf.G$a r1 = new Uf.G$a
            Uf.s$a r0 = (Uf.C2492s.a) r0
            Uf.s r2 = r0.f22871a
            int r2 = r2.size()
            r1.<init>(r2)
            java.util.Iterator r0 = r0.iterator()
            r2 = 0
        L48:
            boolean r3 = r0.hasNext()
            if (r3 == 0) goto L72
            java.lang.Object r3 = r0.next()
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3
            java.lang.Object r4 = r3.getKey()
            java.lang.Object r3 = r3.getValue()
            java.util.Collection r3 = (java.util.Collection) r3
            Uf.E r3 = Uf.E.y(r3)
            boolean r5 = r3.isEmpty()
            if (r5 != 0) goto L48
            r1.d(r4, r3)
            int r3 = r3.size()
            int r3 = r3 + r2
            r2 = r3
            goto L48
        L72:
            Uf.F r0 = new Uf.F
            r3 = 1
            Uf.m0 r1 = r1.a(r3)
            r0.<init>(r1, r2)
        L7c:
            Xf.a.f26374f = r0
            Tf.c$d r0 = Tf.c.d.f21477b
            Tf.c$i r1 = Tf.c.i.f21482b
            r1.getClass()
            Tf.c$l r2 = new Tf.c$l
            r2.<init>(r1)
            r0.getClass()
            Tf.c$a r1 = new Tf.c$a
            r1.<init>(r0, r2)
            Tf.c$h r2 = new Tf.c$h
            r3 = 32
            r2.<init>(r3)
            Tf.c$a r3 = new Tf.c$a
            r3.<init>(r1, r2)
            java.lang.String r1 = "()<>@,;:\\\"/[]?="
            Tf.c r1 = Tf.c.b(r1)
            Tf.c r1 = r1.d()
            Tf.c$a r2 = new Tf.c$a
            r2.<init>(r3, r1)
            Xf.a.f26375g = r2
            java.lang.String r1 = "\"\\\r"
            Tf.c r1 = Tf.c.b(r1)
            Tf.c r1 = r1.d()
            Tf.c$a r2 = new Tf.c$a
            r2.<init>(r0, r1)
            java.lang.String r0 = " \t\r\n"
            Tf.c.b(r0)
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            Xf.a.f26376h = r0
            java.lang.String r0 = "*"
            a(r0, r0)
            java.lang.String r1 = "text"
            a(r1, r0)
            java.lang.String r2 = "image"
            a(r2, r0)
            java.lang.String r3 = "audio"
            a(r3, r0)
            java.lang.String r4 = "video"
            a(r4, r0)
            java.lang.String r5 = "application"
            a(r5, r0)
            java.lang.String r6 = "font"
            a(r6, r0)
            java.lang.String r0 = "cache-manifest"
            b(r1, r0)
            java.lang.String r0 = "css"
            b(r1, r0)
            java.lang.String r0 = "csv"
            b(r1, r0)
            java.lang.String r0 = "html"
            b(r1, r0)
            java.lang.String r0 = "calendar"
            b(r1, r0)
            java.lang.String r0 = "plain"
            b(r1, r0)
            java.lang.String r0 = "javascript"
            b(r1, r0)
            java.lang.String r7 = "tab-separated-values"
            b(r1, r7)
            java.lang.String r7 = "vcard"
            b(r1, r7)
            java.lang.String r7 = "vnd.wap.wml"
            b(r1, r7)
            java.lang.String r7 = "xml"
            b(r1, r7)
            java.lang.String r8 = "vtt"
            b(r1, r8)
            java.lang.String r1 = "bmp"
            a(r2, r1)
            java.lang.String r1 = "x-canon-crw"
            a(r2, r1)
            java.lang.String r1 = "gif"
            a(r2, r1)
            java.lang.String r1 = "vnd.microsoft.icon"
            a(r2, r1)
            java.lang.String r1 = "jpeg"
            a(r2, r1)
            java.lang.String r1 = "png"
            a(r2, r1)
            java.lang.String r1 = "vnd.adobe.photoshop"
            a(r2, r1)
            java.lang.String r1 = "svg+xml"
            b(r2, r1)
            java.lang.String r1 = "tiff"
            a(r2, r1)
            java.lang.String r1 = "webp"
            a(r2, r1)
            java.lang.String r1 = "heif"
            a(r2, r1)
            java.lang.String r1 = "jp2"
            a(r2, r1)
            java.lang.String r1 = "mp4"
            a(r3, r1)
            java.lang.String r2 = "mpeg"
            a(r3, r2)
            java.lang.String r8 = "ogg"
            a(r3, r8)
            java.lang.String r9 = "webm"
            a(r3, r9)
            java.lang.String r10 = "l16"
            a(r3, r10)
            java.lang.String r10 = "l24"
            a(r3, r10)
            java.lang.String r10 = "basic"
            a(r3, r10)
            java.lang.String r10 = "aac"
            a(r3, r10)
            java.lang.String r10 = "vorbis"
            a(r3, r10)
            java.lang.String r10 = "x-ms-wma"
            a(r3, r10)
            java.lang.String r10 = "x-ms-wax"
            a(r3, r10)
            java.lang.String r10 = "vnd.rn-realaudio"
            a(r3, r10)
            java.lang.String r10 = "vnd.wave"
            a(r3, r10)
            a(r4, r1)
            a(r4, r2)
            a(r4, r8)
            java.lang.String r1 = "quicktime"
            a(r4, r1)
            a(r4, r9)
            java.lang.String r1 = "x-ms-wmv"
            a(r4, r1)
            java.lang.String r1 = "x-flv"
            a(r4, r1)
            java.lang.String r1 = "3gpp"
            a(r4, r1)
            java.lang.String r1 = "3gpp2"
            a(r4, r1)
            b(r5, r7)
            java.lang.String r1 = "atom+xml"
            b(r5, r1)
            java.lang.String r1 = "x-bzip2"
            a(r5, r1)
            java.lang.String r1 = "dart"
            b(r5, r1)
            java.lang.String r1 = "vnd.apple.pkpass"
            a(r5, r1)
            java.lang.String r1 = "vnd.ms-fontobject"
            a(r5, r1)
            java.lang.String r1 = "epub+zip"
            a(r5, r1)
            java.lang.String r1 = "x-www-form-urlencoded"
            a(r5, r1)
            java.lang.String r1 = "pkcs12"
            a(r5, r1)
            java.lang.String r1 = "binary"
            a(r5, r1)
            java.lang.String r1 = "geo+json"
            a(r5, r1)
            java.lang.String r1 = "x-gzip"
            a(r5, r1)
            java.lang.String r1 = "hal+json"
            a(r5, r1)
            b(r5, r0)
            java.lang.String r0 = "jose"
            a(r5, r0)
            java.lang.String r0 = "jose+json"
            a(r5, r0)
            java.lang.String r0 = "json"
            Xf.a r0 = b(r5, r0)
            Xf.a.f26377i = r0
            java.lang.String r0 = "manifest+json"
            b(r5, r0)
            java.lang.String r0 = "vnd.google-earth.kml+xml"
            a(r5, r0)
            java.lang.String r0 = "vnd.google-earth.kmz"
            a(r5, r0)
            java.lang.String r0 = "mbox"
            a(r5, r0)
            java.lang.String r0 = "x-apple-aspen-config"
            a(r5, r0)
            java.lang.String r0 = "vnd.ms-excel"
            a(r5, r0)
            java.lang.String r0 = "vnd.ms-outlook"
            a(r5, r0)
            java.lang.String r0 = "vnd.ms-powerpoint"
            a(r5, r0)
            java.lang.String r0 = "msword"
            a(r5, r0)
            java.lang.String r0 = "dash+xml"
            a(r5, r0)
            java.lang.String r0 = "wasm"
            a(r5, r0)
            java.lang.String r0 = "x-nacl"
            a(r5, r0)
            java.lang.String r0 = "x-pnacl"
            a(r5, r0)
            java.lang.String r0 = "octet-stream"
            a(r5, r0)
            a(r5, r8)
            java.lang.String r0 = "vnd.openxmlformats-officedocument.wordprocessingml.document"
            a(r5, r0)
            java.lang.String r0 = "vnd.openxmlformats-officedocument.presentationml.presentation"
            a(r5, r0)
            java.lang.String r0 = "vnd.openxmlformats-officedocument.spreadsheetml.sheet"
            a(r5, r0)
            java.lang.String r0 = "vnd.oasis.opendocument.graphics"
            a(r5, r0)
            java.lang.String r0 = "vnd.oasis.opendocument.presentation"
            a(r5, r0)
            java.lang.String r0 = "vnd.oasis.opendocument.spreadsheet"
            a(r5, r0)
            java.lang.String r0 = "vnd.oasis.opendocument.text"
            a(r5, r0)
            java.lang.String r0 = "opensearchdescription+xml"
            b(r5, r0)
            java.lang.String r0 = "pdf"
            a(r5, r0)
            java.lang.String r0 = "postscript"
            a(r5, r0)
            java.lang.String r0 = "protobuf"
            a(r5, r0)
            java.lang.String r0 = "rdf+xml"
            b(r5, r0)
            java.lang.String r0 = "rtf"
            b(r5, r0)
            java.lang.String r0 = "font-sfnt"
            a(r5, r0)
            java.lang.String r0 = "x-shockwave-flash"
            a(r5, r0)
            java.lang.String r0 = "vnd.sketchup.skp"
            a(r5, r0)
            java.lang.String r0 = "soap+xml"
            b(r5, r0)
            java.lang.String r0 = "x-tar"
            a(r5, r0)
            java.lang.String r0 = "font-woff"
            a(r5, r0)
            java.lang.String r0 = "font-woff2"
            a(r5, r0)
            java.lang.String r0 = "xhtml+xml"
            b(r5, r0)
            java.lang.String r0 = "xrd+xml"
            b(r5, r0)
            java.lang.String r0 = "zip"
            a(r5, r0)
            java.lang.String r0 = "collection"
            a(r6, r0)
            java.lang.String r0 = "otf"
            a(r6, r0)
            java.lang.String r0 = "sfnt"
            a(r6, r0)
            java.lang.String r0 = "ttf"
            a(r6, r0)
            java.lang.String r0 = "woff"
            a(r6, r0)
            java.lang.String r0 = "woff2"
            a(r6, r0)
            Tf.f r0 = new Tf.f
            java.lang.String r1 = "; "
            r0.<init>(r1)
            Tf.f$a r1 = new Tf.f$a
            r1.<init>(r0)
            Xf.a.f26378j = r1
            return
    }

    public a(java.lang.String r1, java.lang.String r2, Uf.F<java.lang.String, java.lang.String> r3) {
            r0 = this;
            r0.<init>()
            r0.f26379a = r1
            r0.f26380b = r2
            r0.f26381c = r3
            return
    }

    public static void a(java.lang.String r2, java.lang.String r3) {
            Xf.a r0 = new Xf.a
            Uf.x r1 = Uf.C2497x.f22901g
            r0.<init>(r2, r3, r1)
            java.util.HashMap r2 = Xf.a.f26376h
            r2.put(r0, r0)
            Tf.a<java.lang.Object> r2 = Tf.a.f21469a
            return
    }

    public static Xf.a b(java.lang.String r2, java.lang.String r3) {
            Xf.a r0 = new Xf.a
            Uf.F<java.lang.String, java.lang.String> r1 = Xf.a.f26374f
            r0.<init>(r2, r3, r1)
            java.util.HashMap r2 = Xf.a.f26376h
            r2.put(r0, r0)
            java.nio.charset.Charset r2 = Tf.d.f21486a
            Tf.m r3 = new Tf.m
            r2.getClass()
            r3.<init>(r2)
            return r0
    }

    public final Uf.Y.e c() {
            r2 = this;
            Uf.F<java.lang.String, java.lang.String> r2 = r2.f26381c
            Uf.m0 r2 = r2.f22690e
            Hd.a r0 = new Hd.a
            r1 = 3
            r0.<init>(r1)
            Uf.X r1 = new Uf.X
            r1.<init>(r0)
            Uf.Y$e r0 = new Uf.Y$e
            r0.<init>(r2, r1)
            return r0
    }

    public final boolean equals(java.lang.Object r3) {
            r2 = this;
            if (r3 != r2) goto L3
            goto L2b
        L3:
            boolean r0 = r3 instanceof Xf.a
            if (r0 == 0) goto L2d
            Xf.a r3 = (Xf.a) r3
            java.lang.String r0 = r3.f26379a
            java.lang.String r1 = r2.f26379a
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2d
            java.lang.String r0 = r2.f26380b
            java.lang.String r1 = r3.f26380b
            boolean r0 = r0.equals(r1)
            if (r0 == 0) goto L2d
            Uf.Y$e r2 = r2.c()
            Uf.Y$e r3 = r3.c()
            boolean r2 = r2.equals(r3)
            if (r2 == 0) goto L2d
        L2b:
            r2 = 1
            return r2
        L2d:
            r2 = 0
            return r2
    }

    public final int hashCode() {
            r3 = this;
            int r0 = r3.f26383e
            if (r0 != 0) goto L16
            Uf.Y$e r0 = r3.c()
            java.lang.String r1 = r3.f26379a
            java.lang.String r2 = r3.f26380b
            java.lang.Object[] r0 = new java.lang.Object[]{r1, r2, r0}
            int r0 = java.util.Arrays.hashCode(r0)
            r3.f26383e = r0
        L16:
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            java.lang.String r0 = r4.f26382d
            if (r0 != 0) goto L52
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = r4.f26379a
            r0.append(r1)
            r1 = 47
            r0.append(r1)
            java.lang.String r1 = r4.f26380b
            r0.append(r1)
            Uf.F<java.lang.String, java.lang.String> r1 = r4.f26381c
            int r2 = r1.f22691f
            if (r2 != 0) goto L1f
            goto L44
        L1f:
            java.lang.String r2 = "; "
            r0.append(r2)
            A3.f r2 = new A3.f
            r3 = 4
            r2.<init>(r3)
            Uf.X r3 = new Uf.X
            r3.<init>(r2)
            Uf.d0 r2 = new Uf.d0
            r2.<init>(r1, r3)
            java.util.Collection r1 = r2.a()
            Tf.f$a r2 = Xf.a.f26378j
            r2.getClass()
            java.util.Iterator r1 = r1.iterator()
            r2.a(r0, r1)     // Catch: java.io.IOException -> L4b
        L44:
            java.lang.String r0 = r0.toString()
            r4.f26382d = r0
            return r0
        L4b:
            r4 = move-exception
            java.lang.AssertionError r0 = new java.lang.AssertionError
            r0.<init>(r4)
            throw r0
        L52:
            return r0
    }
}
