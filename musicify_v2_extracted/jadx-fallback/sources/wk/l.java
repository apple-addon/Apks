package wk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final wk.t f82434a = null;

    static {
            java.lang.String r0 = "java.nio.file.Files"
            java.lang.Class.forName(r0)     // Catch: java.lang.ClassNotFoundException -> Lb
            wk.u r0 = new wk.u     // Catch: java.lang.ClassNotFoundException -> Lb
            r0.<init>()     // Catch: java.lang.ClassNotFoundException -> Lb
            goto L10
        Lb:
            wk.t r0 = new wk.t
            r0.<init>()
        L10:
            wk.l.f82434a = r0
            java.lang.String r0 = wk.z.f82455b
            java.lang.String r0 = "java.io.tmpdir"
            java.lang.String r0 = java.lang.System.getProperty(r0)
            java.lang.String r1 = "getProperty(...)"
            kotlin.jvm.internal.l.f(r0, r1)
            wk.z.a.a(r0)
            xk.f r0 = new xk.f
            java.lang.Class<xk.f> r1 = xk.f.class
            java.lang.ClassLoader r1 = r1.getClassLoader()
            java.lang.String r2 = "getClassLoader(...)"
            kotlin.jvm.internal.l.f(r1, r2)
            r0.<init>(r1)
            return
    }

    public l() {
            r0 = this;
            r0.<init>()
            return
    }

    public abstract void a(wk.z r1) throws java.io.IOException;

    public final void b(wk.z r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r2, r0)
            r1.a(r2)
            return
    }

    public final boolean c(wk.z r2) throws java.io.IOException {
            r1 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r2, r0)
            wk.k r1 = r1.f(r2)
            if (r1 == 0) goto Ld
            r1 = 1
            return r1
        Ld:
            r1 = 0
            return r1
    }

    public abstract java.util.List<wk.z> d(wk.z r1) throws java.io.IOException;

    public final wk.C6721k e(wk.z r3) throws java.io.IOException {
            r2 = this;
            java.lang.String r0 = "path"
            kotlin.jvm.internal.l.g(r3, r0)
            wk.k r2 = r2.f(r3)
            if (r2 == 0) goto Lc
            return r2
        Lc:
            java.io.FileNotFoundException r2 = new java.io.FileNotFoundException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "no such file: "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public abstract wk.C6721k f(wk.z r1) throws java.io.IOException;

    public abstract wk.AbstractC6720j g(wk.z r1) throws java.io.IOException;

    public abstract wk.G h(wk.z r1) throws java.io.IOException;

    public abstract wk.I i(wk.z r1) throws java.io.IOException;
}
