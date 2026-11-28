package p939wk;

import bi.C10083v;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.zip.Inflater;
import kotlin.jvm.internal.C19981l;
import p234L0.C3408a;
import p961xk.C25209c;
import p961xk.C25211e;
import p961xk.C25214h;
import p961xk.C25218l;

/* JADX INFO: renamed from: wk.K */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24736K extends AbstractC24748l {

    /* JADX INFO: renamed from: e */
    public static final C24762z f84241e;

    /* JADX INFO: renamed from: b */
    public final C24762z f84242b;

    /* JADX INFO: renamed from: c */
    public final AbstractC24748l f84243c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f84244d;

    static {
        String str = C24762z.f84300b;
        f84241e = C24762z.a.m30848a("/");
    }

    public C24736K(C24762z c24762z, AbstractC24748l fileSystem, LinkedHashMap linkedHashMap) {
        C19981l.m26525g(fileSystem, "fileSystem");
        this.f84242b = c24762z;
        this.f84243c = fileSystem;
        this.f84244d = linkedHashMap;
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: a */
    public final void mo10952a(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: d */
    public final List<C24762z> mo10953d(C24762z dir) throws IOException {
        C19981l.m26525g(dir, "dir");
        C24762z c24762z = f84241e;
        c24762z.getClass();
        C25214h c25214h = (C25214h) this.f84244d.get(C25209c.m31316b(c24762z, dir, true));
        if (c25214h != null) {
            return C10083v.m14426M0(c25214h.f86025h);
        }
        throw new IOException("not a directory: " + dir);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: f */
    public final C24747k mo10954f(C24762z path) throws Throwable {
        C24747k c24747kM31326e;
        Throwable th2;
        C19981l.m26525g(path, "path");
        C24762z c24762z = f84241e;
        c24762z.getClass();
        C25214h c25214h = (C25214h) this.f84244d.get(C25209c.m31316b(c24762z, path, true));
        Throwable th3 = null;
        if (c25214h == null) {
            return null;
        }
        boolean z10 = c25214h.f86019b;
        C24747k c24747k = new C24747k(!z10, z10, null, z10 ? null : Long.valueOf(c25214h.f86021d), null, c25214h.f86023f, null);
        long j10 = c25214h.f86024g;
        if (j10 == -1) {
            return c24747k;
        }
        AbstractC24746j abstractC24746jMo10955g = this.f84243c.mo10955g(this.f84242b);
        try {
            C24728C c24728cM30835b = C24758v.m30835b(abstractC24746jMo10955g.m30826i(j10));
            try {
                c24747kM31326e = C25218l.m31326e(c24728cM30835b, c24747k);
                C19981l.m26522d(c24747kM31326e);
                try {
                    c24728cM30835b.close();
                    th2 = null;
                } catch (Throwable th4) {
                    th2 = th4;
                }
            } catch (Throwable th5) {
                try {
                    c24728cM30835b.close();
                } catch (Throwable th6) {
                    C3408a.m5302g(th5, th6);
                }
                th2 = th5;
                c24747kM31326e = null;
            }
            if (th2 != null) {
                throw th2;
            }
            C19981l.m26522d(c24747kM31326e);
            try {
                abstractC24746jMo10955g.close();
            } catch (Throwable th7) {
                th3 = th7;
            }
            if (th3 != null) {
                throw th3;
            }
            C19981l.m26522d(c24747kM31326e);
            return c24747kM31326e;
        } catch (Throwable th8) {
            if (abstractC24746jMo10955g != null) {
                try {
                    abstractC24746jMo10955g.close();
                } catch (Throwable th9) {
                    C3408a.m5302g(th8, th9);
                }
            }
            c24747kM31326e = null;
            th3 = th8;
        }
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: g */
    public final AbstractC24746j mo10955g(C24762z file) {
        C19981l.m26525g(file, "file");
        throw new UnsupportedOperationException("not implemented yet!");
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: h */
    public final InterfaceC24732G mo10956h(C24762z file) throws IOException {
        C19981l.m26525g(file, "file");
        throw new IOException("zip file systems are read-only");
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: i */
    public final InterfaceC24734I mo10957i(C24762z file) throws Throwable {
        Throwable th2;
        C24728C c24728cM30835b;
        C19981l.m26525g(file, "file");
        C24762z c24762z = f84241e;
        c24762z.getClass();
        C25214h c25214h = (C25214h) this.f84244d.get(C25209c.m31316b(c24762z, file, true));
        if (c25214h == null) {
            throw new FileNotFoundException("no such file: " + file);
        }
        AbstractC24746j abstractC24746jMo10955g = this.f84243c.mo10955g(this.f84242b);
        try {
            c24728cM30835b = C24758v.m30835b(abstractC24746jMo10955g.m30826i(c25214h.f86024g));
            try {
                abstractC24746jMo10955g.close();
                th2 = null;
            } catch (Throwable th3) {
                th2 = th3;
            }
        } catch (Throwable th4) {
            if (abstractC24746jMo10955g != null) {
                try {
                    abstractC24746jMo10955g.close();
                } catch (Throwable th5) {
                    C3408a.m5302g(th4, th5);
                }
            }
            th2 = th4;
            c24728cM30835b = null;
        }
        if (th2 != null) {
            throw th2;
        }
        C19981l.m26522d(c24728cM30835b);
        C25218l.m31326e(c24728cM30835b, null);
        int i10 = c25214h.f86022e;
        long j10 = c25214h.f86021d;
        if (i10 == 0) {
            return new C25211e(c24728cM30835b, j10, true);
        }
        return new C25211e(new C24753q(C24758v.m30835b(new C25211e(c24728cM30835b, c25214h.f86020c, true)), new Inflater(true)), j10, false);
    }
}
