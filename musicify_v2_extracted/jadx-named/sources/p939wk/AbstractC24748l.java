package p939wk;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.C19981l;
import p961xk.C25212f;

/* JADX INFO: renamed from: wk.l */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24748l {

    /* JADX INFO: renamed from: a */
    public static final C24756t f84279a;

    static {
        C24756t c24756t;
        try {
            Class.forName("java.nio.file.Files");
            c24756t = new C24757u();
        } catch (ClassNotFoundException unused) {
            c24756t = new C24756t();
        }
        f84279a = c24756t;
        String str = C24762z.f84300b;
        String property = System.getProperty("java.io.tmpdir");
        C19981l.m26524f(property, "getProperty(...)");
        C24762z.a.m30848a(property);
        ClassLoader classLoader = C25212f.class.getClassLoader();
        C19981l.m26524f(classLoader, "getClassLoader(...)");
        new C25212f(classLoader);
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo10952a(C24762z c24762z) throws IOException;

    /* JADX INFO: renamed from: b */
    public final void m30827b(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        mo10952a(path);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m30828c(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        return mo10954f(path) != null;
    }

    /* JADX INFO: renamed from: d */
    public abstract List<C24762z> mo10953d(C24762z c24762z) throws IOException;

    /* JADX INFO: renamed from: e */
    public final C24747k m30829e(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        C24747k c24747kMo10954f = mo10954f(path);
        if (c24747kMo10954f != null) {
            return c24747kMo10954f;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    /* JADX INFO: renamed from: f */
    public abstract C24747k mo10954f(C24762z c24762z) throws IOException;

    /* JADX INFO: renamed from: g */
    public abstract AbstractC24746j mo10955g(C24762z c24762z) throws IOException;

    /* JADX INFO: renamed from: h */
    public abstract InterfaceC24732G mo10956h(C24762z c24762z) throws IOException;

    /* JADX INFO: renamed from: i */
    public abstract InterfaceC24734I mo10957i(C24762z c24762z) throws IOException;
}
