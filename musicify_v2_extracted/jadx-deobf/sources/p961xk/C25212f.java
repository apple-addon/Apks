package p961xk;

import ai.C8535l;
import ai.C8543t;
import bi.C10077p;
import bi.C10080s;
import bi.C10083v;
import com.apple.android.music.collection.mediaapi.fragment.C10809D0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.C19981l;
import p149Gj.C1708A;
import p149Gj.C1732w;
import p939wk.AbstractC24746j;
import p939wk.AbstractC24748l;
import p939wk.C24745i;
import p939wk.C24747k;
import p939wk.C24756t;
import p939wk.C24758v;
import p939wk.C24762z;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;

/* JADX INFO: renamed from: xk.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C25212f extends AbstractC24748l {

    /* JADX INFO: renamed from: e */
    public static final C24762z f86013e;

    /* JADX INFO: renamed from: b */
    public final ClassLoader f86014b;

    /* JADX INFO: renamed from: c */
    public final AbstractC24748l f86015c;

    /* JADX INFO: renamed from: d */
    public final C8543t f86016d;

    /* JADX INFO: renamed from: xk.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static final boolean m31321a(C24762z c24762z) {
            C24762z c24762z2 = C25212f.f86013e;
            c24762z.getClass();
            C24745i c24745i = C25209c.f86003a;
            C24745i c24745iM30815y = c24762z.f84301a;
            int iM30814u = C24745i.m30814u(c24745iM30815y, c24745i);
            if (iM30814u == -1) {
                iM30814u = C24745i.m30814u(c24745iM30815y, C25209c.f86004b);
            }
            if (iM30814u != -1) {
                c24745iM30815y = C24745i.m30815y(c24745iM30815y, iM30814u + 1, 0, 2);
            } else if (c24762z.m30847q() != null && c24745iM30815y.mo30760n() == 2) {
                c24745iM30815y = C24745i.f84261d;
            }
            return !C1732w.m2979x(c24745iM30815y.m30816A(), ".class", true);
        }
    }

    static {
        String str = C24762z.f84300b;
        f86013e = C24762z.a.m30848a("/");
    }

    public C25212f(ClassLoader classLoader) {
        C24756t systemFileSystem = AbstractC24748l.f84279a;
        C19981l.m26525g(systemFileSystem, "systemFileSystem");
        this.f86014b = classLoader;
        this.f86015c = systemFileSystem;
        this.f86016d = C8535l.m11031b(new C10809D0(this, 1));
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: a */
    public final void mo10952a(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: d */
    public final List<C24762z> mo10953d(C24762z dir) throws FileNotFoundException {
        C19981l.m26525g(dir, "dir");
        C24762z c24762z = f86013e;
        c24762z.getClass();
        String strM30816A = C25209c.m31316b(c24762z, dir, true).m30843g(c24762z).f84301a.m30816A();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair pair : (List) this.f86016d.getValue()) {
            AbstractC24748l abstractC24748l = (AbstractC24748l) pair.component1();
            C24762z c24762z2 = (C24762z) pair.component2();
            try {
                List<C24762z> listMo10953d = abstractC24748l.mo10953d(c24762z2.m30844n(strM30816A));
                ArrayList<C24762z> arrayList = new ArrayList();
                for (Object obj : listMo10953d) {
                    if (a.m31321a((C24762z) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(C10077p.m14397A(arrayList, 10));
                for (C24762z c24762z3 : arrayList) {
                    C19981l.m26525g(c24762z3, "<this>");
                    arrayList2.add(c24762z.m30844n(C1732w.m2971C(C1708A.m2865V(c24762z3.f84301a.m30816A(), c24762z2.f84301a.m30816A()), '\\', '/')));
                }
                C10080s.m14400D(arrayList2, linkedHashSet);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return C10083v.m14426M0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: f */
    public final C24747k mo10954f(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        if (!a.m31321a(path)) {
            return null;
        }
        C24762z c24762z = f86013e;
        c24762z.getClass();
        String strM30816A = C25209c.m31316b(c24762z, path, true).m30843g(c24762z).f84301a.m30816A();
        for (Pair pair : (List) this.f86016d.getValue()) {
            C24747k c24747kMo10954f = ((AbstractC24748l) pair.component1()).mo10954f(((C24762z) pair.component2()).m30844n(strM30816A));
            if (c24747kMo10954f != null) {
                return c24747kMo10954f;
            }
        }
        return null;
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: g */
    public final AbstractC24746j mo10955g(C24762z file) throws FileNotFoundException {
        C19981l.m26525g(file, "file");
        if (!a.m31321a(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        C24762z c24762z = f86013e;
        c24762z.getClass();
        String strM30816A = C25209c.m31316b(c24762z, file, true).m30843g(c24762z).f84301a.m30816A();
        Iterator it = ((List) this.f86016d.getValue()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((AbstractC24748l) pair.component1()).mo10955g(((C24762z) pair.component2()).m30844n(strM30816A));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: h */
    public final InterfaceC24732G mo10956h(C24762z file) throws IOException {
        C19981l.m26525g(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: i */
    public final InterfaceC24734I mo10957i(C24762z file) throws FileNotFoundException {
        C19981l.m26525g(file, "file");
        if (!a.m31321a(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        C24762z c24762z = f86013e;
        c24762z.getClass();
        InputStream resourceAsStream = this.f86014b.getResourceAsStream(C25209c.m31316b(c24762z, file, false).m30843g(c24762z).f84301a.m30816A());
        if (resourceAsStream != null) {
            return C24758v.m30839f(resourceAsStream);
        }
        throw new FileNotFoundException("file not found: " + file);
    }
}
