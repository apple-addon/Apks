package wk;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f82434a;

    static {
        t tVar;
        try {
            Class.forName("java.nio.file.Files");
            tVar = new u();
        } catch (ClassNotFoundException unused) {
            tVar = new t();
        }
        f82434a = tVar;
        String str = z.f82455b;
        String property = System.getProperty("java.io.tmpdir");
        kotlin.jvm.internal.l.f(property, "getProperty(...)");
        z.a.a(property);
        ClassLoader classLoader = xk.f.class.getClassLoader();
        kotlin.jvm.internal.l.f(classLoader, "getClassLoader(...)");
        new xk.f(classLoader);
    }

    public abstract void a(z zVar) throws IOException;

    public final void b(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        a(path);
    }

    public final boolean c(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        return f(path) != null;
    }

    public abstract List<z> d(z zVar) throws IOException;

    public final C6721k e(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        C6721k c6721kF = f(path);
        if (c6721kF != null) {
            return c6721kF;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public abstract C6721k f(z zVar) throws IOException;

    public abstract AbstractC6720j g(z zVar) throws IOException;

    public abstract G h(z zVar) throws IOException;

    public abstract I i(z zVar) throws IOException;
}
