package p545a6;

import bi.C10073l;
import bi.C10080s;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.C19965G;
import kotlin.jvm.internal.C19981l;
import p939wk.AbstractC24746j;
import p939wk.AbstractC24748l;
import p939wk.C24747k;
import p939wk.C24756t;
import p939wk.C24762z;
import p939wk.InterfaceC24732G;
import p939wk.InterfaceC24734I;
import vi.InterfaceC23815d;

/* JADX INFO: renamed from: a6.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8424c extends AbstractC24748l {

    /* JADX INFO: renamed from: b */
    public final C24756t f29223b;

    public C8424c(C24756t delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f29223b = delegate;
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: a */
    public final void mo10952a(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        this.f29223b.mo10952a(path);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: d */
    public final List mo10953d(C24762z dir) throws IOException {
        C19981l.m26525g(dir, "dir");
        List<C24762z> listMo10953d = this.f29223b.mo10953d(dir);
        ArrayList arrayList = new ArrayList();
        for (C24762z path : listMo10953d) {
            C19981l.m26525g(path, "path");
            arrayList.add(path);
        }
        C10080s.m14411O(arrayList);
        return arrayList;
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: f */
    public final C24747k mo10954f(C24762z path) throws IOException {
        C19981l.m26525g(path, "path");
        C24747k c24747kMo10954f = this.f29223b.mo10954f(path);
        if (c24747kMo10954f == null) {
            return null;
        }
        C24762z c24762z = c24747kMo10954f.f84273c;
        if (c24762z == null) {
            return c24747kMo10954f;
        }
        Map<InterfaceC23815d<?>, Object> extras = c24747kMo10954f.f84278h;
        C19981l.m26525g(extras, "extras");
        return new C24747k(c24747kMo10954f.f84271a, c24747kMo10954f.f84272b, c24762z, c24747kMo10954f.f84274d, c24747kMo10954f.f84275e, c24747kMo10954f.f84276f, c24747kMo10954f.f84277g, extras);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: g */
    public final AbstractC24746j mo10955g(C24762z file) throws IOException {
        C19981l.m26525g(file, "file");
        return this.f29223b.mo10955g(file);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: h */
    public final InterfaceC24732G mo10956h(C24762z c24762z) throws IOException {
        C24747k c24747kMo10954f;
        C24762z c24762zM30842e = c24762z.m30842e();
        if (c24762zM30842e != null) {
            C10073l<C24762z> c10073l = new C10073l();
            while (c24762zM30842e != null && !m30828c(c24762zM30842e)) {
                c10073l.addFirst(c24762zM30842e);
                c24762zM30842e = c24762zM30842e.m30842e();
            }
            for (C24762z dir : c10073l) {
                C19981l.m26525g(dir, "dir");
                C24756t c24756t = this.f29223b;
                c24756t.getClass();
                if (!dir.m30845o().mkdir() && ((c24747kMo10954f = c24756t.mo10954f(dir)) == null || !c24747kMo10954f.f84272b)) {
                    throw new IOException("failed to create directory: " + dir);
                }
            }
        }
        return this.f29223b.mo10956h(c24762z);
    }

    @Override // p939wk.AbstractC24748l
    /* JADX INFO: renamed from: i */
    public final InterfaceC24734I mo10957i(C24762z file) throws IOException {
        C19981l.m26525g(file, "file");
        return this.f29223b.mo10957i(file);
    }

    /* JADX INFO: renamed from: j */
    public final void m10958j(C24762z source, C24762z target) throws IOException {
        C19981l.m26525g(source, "source");
        C19981l.m26525g(target, "target");
        this.f29223b.mo30832j(source, target);
    }

    public final String toString() {
        return C19965G.f64588a.mo26494b(getClass()).mo26515i() + '(' + this.f29223b + ')';
    }
}
