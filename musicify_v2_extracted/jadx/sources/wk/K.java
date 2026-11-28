package wk;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class K extends l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f82397e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f82398b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final l f82399c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f82400d;

    static {
        String str = z.f82455b;
        f82397e = z.a.a("/");
    }

    public K(z zVar, l fileSystem, LinkedHashMap linkedHashMap) {
        kotlin.jvm.internal.l.g(fileSystem, "fileSystem");
        this.f82398b = zVar;
        this.f82399c = fileSystem;
        this.f82400d = linkedHashMap;
    }

    @Override // wk.l
    public final void a(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // wk.l
    public final List<z> d(z dir) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        z zVar = f82397e;
        zVar.getClass();
        xk.h hVar = (xk.h) this.f82400d.get(xk.c.b(zVar, dir, true));
        if (hVar != null) {
            return p042bi.v.M0(hVar.f84163h);
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // wk.l
    public final C6721k f(z path) throws Throwable {
        C6721k c6721kE;
        Throwable th2;
        kotlin.jvm.internal.l.g(path, "path");
        z zVar = f82397e;
        zVar.getClass();
        xk.h hVar = (xk.h) this.f82400d.get(xk.c.b(zVar, path, true));
        Throwable th3 = null;
        if (hVar == null) {
            return null;
        }
        boolean z10 = hVar.f84157b;
        C6721k c6721k = new C6721k(!z10, z10, null, z10 ? null : Long.valueOf(hVar.f84159d), null, hVar.f84161f, null);
        long j10 = hVar.f84162g;
        if (j10 == -1) {
            return c6721k;
        }
        AbstractC6720j abstractC6720jG = this.f82399c.g(this.f82398b);
        try {
            C cB = v.b(abstractC6720jG.i(j10));
            try {
                c6721kE = xk.l.e(cB, c6721k);
                kotlin.jvm.internal.l.d(c6721kE);
                try {
                    cB.close();
                    th2 = null;
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                try {
                    cB.close();
                } catch (Throwable th6) {
                    L0.a.g(th5, th6);
                }
                th2 = th5;
                c6721kE = null;
            }
            if (th2 != null) {
                throw th2;
            }
            kotlin.jvm.internal.l.d(c6721kE);
            try {
                abstractC6720jG.close();
            } catch (Throwable th7) {
                th3 = th7;
            }
            if (th3 != null) {
                throw th3;
            }
            kotlin.jvm.internal.l.d(c6721kE);
            return c6721kE;
        } catch (Throwable th8) {
            if (abstractC6720jG != null) {
                try {
                    abstractC6720jG.close();
                } catch (Throwable th9) {
                    L0.a.g(th8, th9);
                }
            }
            c6721kE = null;
            th3 = th8;
        }
    }

    @Override // wk.l
    public final AbstractC6720j g(z file) {
        kotlin.jvm.internal.l.g(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // wk.l
    public final G h(z file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // wk.l
    public final I i(z file) throws Throwable {
        Throwable th2;
        C cB;
        kotlin.jvm.internal.l.g(file, "file");
        z zVar = f82397e;
        zVar.getClass();
        xk.h hVar = (xk.h) this.f82400d.get(xk.c.b(zVar, file, true));
        if (hVar == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC6720j abstractC6720jG = this.f82399c.g(this.f82398b);
        try {
            cB = v.b(abstractC6720jG.i(hVar.f84162g));
            try {
                abstractC6720jG.close();
                th2 = null;
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            if (abstractC6720jG != null) {
                try {
                    abstractC6720jG.close();
                } catch (Throwable th5) {
                    L0.a.g(th4, th5);
                }
            }
            th2 = th4;
            cB = null;
        }
        if (th2 != null) {
            throw th2;
        }
        kotlin.jvm.internal.l.d(cB);
        xk.l.e(cB, null);
        int i10 = hVar.f84160e;
        long j10 = hVar.f84159d;
        if (i10 == 0) {
            return new xk.e(cB, j10, true);
        }
        return new xk.e(new q(v.b(new xk.e(cB, hVar.f84158c, true)), new Inflater(true)), j10, false);
    }
}
