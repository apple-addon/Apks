package p052c6;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i implements p052c6.h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final java.io.File f36577a;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements c6.h.a<java.io.File> {
        @Override // c6.h.a
        public final p052c6.h a(java.lang.Object r1, p178i6.k r2) {
                r0 = this;
                java.io.File r1 = (java.io.File) r1
                c6.i r0 = new c6.i
                r0.<init>(r1)
                return r0
        }
    }

    public i(java.io.File r1) {
            r0 = this;
            r0.<init>()
            r0.f36577a = r1
            return
    }

    @Override // p052c6.h
    public final java.lang.Object a(kotlin.coroutines.Continuation<? super p052c6.g> r5) {
            r4 = this;
            c6.m r5 = new c6.m
            java.lang.String r0 = wk.z.f82455b
            java.io.File r4 = r4.f36577a
            wk.z r0 = wk.z.a.b(r4)
            wk.t r1 = wk.l.f82434a
            Z5.o r2 = new Z5.o
            r3 = 0
            r2.<init>(r0, r1, r3, r3)
            android.webkit.MimeTypeMap r0 = android.webkit.MimeTypeMap.getSingleton()
            java.lang.String r4 = r4.getName()
            java.lang.String r1 = "getName(...)"
            kotlin.jvm.internal.l.f(r4, r1)
            r1 = 46
            java.lang.String r3 = ""
            java.lang.String r4 = Gj.A.f0(r1, r4, r3)
            java.lang.String r4 = r0.getMimeTypeFromExtension(r4)
            Z5.f r0 = Z5.f.DISK
            r5.<init>(r2, r4, r0)
            return r5
    }
}
