package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final android.net.Uri f36564a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p178i6.k f36565b;

    /* JADX INFO: renamed from: c6.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0446a implements c6.h.a<android.net.Uri> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r1, p178i6.k r2) {
                r0 = this;
                android.net.Uri r1 = (android.net.Uri) r1
                boolean r0 = p276n6.g.d(r1)
                if (r0 != 0) goto La
                r0 = 0
                return r0
            La:
                c6.a r0 = new c6.a
                r0.<init>(r1, r2)
                return r0
        }
    }

    public a(android.net.Uri r1, p178i6.k r2) {
            r0 = this;
            r0.<init>()
            r0.f36564a = r1
            r0.f36565b = r2
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r7) {
            r6 = this;
            android.net.Uri r7 = r6.f36564a
            java.util.List r7 = r7.getPathSegments()
            java.lang.Iterable r7 = (java.lang.Iterable) r7
            r0 = 1
            java.util.List r7 = p042bi.v.V(r7, r0)
            r0 = r7
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r3 = 0
            r4 = 0
            java.lang.String r1 = "/"
            r2 = 0
            r5 = 62
            java.lang.String r7 = p042bi.v.j0(r0, r1, r2, r3, r4, r5)
            c6.m r0 = new c6.m
            i6.k r6 = r6.f36565b
            android.content.Context r1 = r6.f59636a
            android.content.res.AssetManager r1 = r1.getAssets()
            java.io.InputStream r1 = r1.open(r7)
            wk.r r1 = wk.v.f(r1)
            wk.C r1 = wk.v.b(r1)
            Z5.a r2 = new Z5.a
            r2.<init>()
            Z5.t r3 = new Z5.t
            Z5.r r4 = new Z5.r
            android.content.Context r6 = r6.f59636a
            r4.<init>(r6)
            r3.<init>(r1, r4, r2)
            android.webkit.MimeTypeMap r6 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r6 = p276n6.g.b(r6, r7)
            Z5.f r7 = Z5.f.DISK
            r0.<init>(r3, r6, r7)
            return r0
    }
}
