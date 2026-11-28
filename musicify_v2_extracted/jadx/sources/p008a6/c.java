package p008a6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import p042bi.C3148l;
import p042bi.s;
import p445vi.d;
import wk.AbstractC6720j;
import wk.C6721k;
import wk.G;
import wk.I;
import wk.l;
import wk.t;
import wk.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f28813b;

    public c(t delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f28813b = delegate;
    }

    @Override // wk.l
    public final void a(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        this.f28813b.a(path);
    }

    @Override // wk.l
    public final List d(z dir) throws IOException {
        kotlin.jvm.internal.l.g(dir, "dir");
        List<z> listD = this.f28813b.d(dir);
        ArrayList arrayList = new ArrayList();
        for (z path : listD) {
            kotlin.jvm.internal.l.g(path, "path");
            arrayList.add(path);
        }
        s.O(arrayList);
        return arrayList;
    }

    @Override // wk.l
    public final C6721k f(z path) throws IOException {
        kotlin.jvm.internal.l.g(path, "path");
        C6721k c6721kF = this.f28813b.f(path);
        if (c6721kF == null) {
            return null;
        }
        z zVar = c6721kF.f82428c;
        if (zVar == null) {
            return c6721kF;
        }
        Map<d<?>, Object> extras = c6721kF.f82433h;
        kotlin.jvm.internal.l.g(extras, "extras");
        return new C6721k(c6721kF.f82426a, c6721kF.f82427b, zVar, c6721kF.f82429d, c6721kF.f82430e, c6721kF.f82431f, c6721kF.f82432g, extras);
    }

    @Override // wk.l
    public final AbstractC6720j g(z file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        return this.f28813b.g(file);
    }

    @Override // wk.l
    public final G h(z zVar) throws IOException {
        C6721k c6721kF;
        z zVarE = zVar.e();
        if (zVarE != null) {
            C3148l<z> c3148l = new C3148l();
            while (zVarE != null && !c(zVarE)) {
                c3148l.addFirst(zVarE);
                zVarE = zVarE.e();
            }
            for (z dir : c3148l) {
                kotlin.jvm.internal.l.g(dir, "dir");
                t tVar = this.f28813b;
                tVar.getClass();
                if (!dir.o().mkdir() && ((c6721kF = tVar.f(dir)) == null || !c6721kF.f82427b)) {
                    throw new IOException("failed to create directory: " + dir);
                }
            }
        }
        return this.f28813b.h(zVar);
    }

    @Override // wk.l
    public final I i(z file) throws IOException {
        kotlin.jvm.internal.l.g(file, "file");
        return this.f28813b.i(file);
    }

    public final void j(z source, z target) throws IOException {
        kotlin.jvm.internal.l.g(source, "source");
        kotlin.jvm.internal.l.g(target, "target");
        this.f28813b.j(source, target);
    }

    public final String toString() {
        return kotlin.jvm.internal.G.f62970a.b(getClass()).i() + '(' + this.f28813b + ')';
    }
}
