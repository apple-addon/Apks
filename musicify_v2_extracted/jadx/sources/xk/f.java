package xk;

import Gj.A;
import Gj.w;
import com.apple.android.music.collection.mediaapi.fragment.D0;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Pair;
import p020ai.t;
import p042bi.p;
import p042bi.s;
import p042bi.v;
import wk.AbstractC6720j;
import wk.C6719i;
import wk.C6721k;
import wk.G;
import wk.I;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends wk.l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final z f84151e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClassLoader f84152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final wk.l f84153c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f84154d;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {
        public static final boolean a(z zVar) {
            z zVar2 = f.f84151e;
            zVar.getClass();
            C6719i c6719i = c.f84141a;
            C6719i c6719iY = zVar.f82456a;
            int iU = C6719i.u(c6719iY, c6719i);
            if (iU == -1) {
                iU = C6719i.u(c6719iY, c.f84142b);
            }
            if (iU != -1) {
                c6719iY = C6719i.y(c6719iY, iU + 1, 0, 2);
            } else if (zVar.q() != null && c6719iY.n() == 2) {
                c6719iY = C6719i.f82416d;
            }
            return !w.x(c6719iY.A(), ".class", true);
        }
    }

    static {
        String str = z.f82455b;
        f84151e = z.a.a("/");
    }

    public f(ClassLoader classLoader) {
        wk.t systemFileSystem = wk.l.f82434a;
        kotlin.jvm.internal.l.g(systemFileSystem, "systemFileSystem");
        this.f84152b = classLoader;
        this.f84153c = systemFileSystem;
        this.f84154d = p020ai.l.b(new D0(this, 1));
    }

    @Override // wk.l
    public final void a(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        throw new IOException(this + " is read-only");
    }

    @Override // wk.l
    public final List<z> d(z dir) throws FileNotFoundException {
        kotlin.jvm.internal.l.g(dir, "dir");
        z zVar = f84151e;
        zVar.getClass();
        String strA = c.b(zVar, dir, true).g(zVar).f82456a.A();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        boolean z10 = false;
        for (Pair pair : (List) this.f84154d.getValue()) {
            wk.l lVar = (wk.l) pair.component1();
            z zVar2 = (z) pair.component2();
            try {
                List<z> listD = lVar.d(zVar2.n(strA));
                ArrayList<z> arrayList = new ArrayList();
                for (Object obj : listD) {
                    if (a.a((z) obj)) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(p.A(arrayList, 10));
                for (z zVar3 : arrayList) {
                    kotlin.jvm.internal.l.g(zVar3, "<this>");
                    arrayList2.add(zVar.n(w.C(A.V(zVar3.f82456a.A(), zVar2.f82456a.A()), '\\', '/')));
                }
                s.D(arrayList2, linkedHashSet);
                z10 = true;
            } catch (IOException unused) {
            }
        }
        if (z10) {
            return v.M0(linkedHashSet);
        }
        throw new FileNotFoundException("file not found: " + dir);
    }

    @Override // wk.l
    public final C6721k f(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        if (!a.a(path)) {
            return null;
        }
        z zVar = f84151e;
        zVar.getClass();
        String strA = c.b(zVar, path, true).g(zVar).f82456a.A();
        for (Pair pair : (List) this.f84154d.getValue()) {
            C6721k c6721kF = ((wk.l) pair.component1()).f(((z) pair.component2()).n(strA));
            if (c6721kF != null) {
                return c6721kF;
            }
        }
        return null;
    }

    @Override // wk.l
    public final AbstractC6720j g(z file) throws FileNotFoundException {
        kotlin.jvm.internal.l.g(file, "file");
        if (!a.a(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        z zVar = f84151e;
        zVar.getClass();
        String strA = c.b(zVar, file, true).g(zVar).f82456a.A();
        Iterator it = ((List) this.f84154d.getValue()).iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            try {
                return ((wk.l) pair.component1()).g(((z) pair.component2()).n(strA));
            } catch (FileNotFoundException unused) {
            }
        }
        throw new FileNotFoundException("file not found: " + file);
    }

    @Override // wk.l
    public final G h(z file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        throw new IOException(this + " is read-only");
    }

    @Override // wk.l
    public final I i(z file) throws FileNotFoundException {
        kotlin.jvm.internal.l.g(file, "file");
        if (!a.a(file)) {
            throw new FileNotFoundException("file not found: " + file);
        }
        z zVar = f84151e;
        zVar.getClass();
        InputStream resourceAsStream = this.f84152b.getResourceAsStream(c.b(zVar, file, false).g(zVar).f82456a.A());
        if (resourceAsStream != null) {
            return wk.v.f(resourceAsStream);
        }
        throw new FileNotFoundException("file not found: " + file);
    }
}
