package O4;

import O4.G;
import android.os.Bundle;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class S<D extends G> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C1812w.a f14694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f14695b;

    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: compiled from: MusicApp */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    public abstract D a();

    public final U b() {
        C1812w.a aVar = this.f14694a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    public void d(List<C1808s> list, L l, a aVar) {
        Fj.e.a aVar2 = new Fj.e.a(Fj.t.C(Fj.t.H(p042bi.v.Q(list), new L0.i(this, l, aVar, 1)), new Fj.q(0)));
        while (aVar2.hasNext()) {
            b().h((C1808s) aVar2.next());
        }
    }

    public void e(C1812w.a aVar) {
        this.f14694a = aVar;
        this.f14695b = true;
    }

    public void f(C1808s c1808s) {
        G g10 = c1808s.f14721b;
        if (g10 == null) {
            g10 = null;
        }
        if (g10 == null) {
            return;
        }
        M m10 = new M();
        m10.f14668b = true;
        Unit unit = Unit.f62964a;
        boolean z10 = m10.f14668b;
        L.a aVar = m10.f14667a;
        aVar.f14658a = z10;
        aVar.f14659b = m10.f14669c;
        int i10 = m10.f14670d;
        boolean z11 = m10.f14671e;
        aVar.f14660c = i10;
        aVar.f14661d = false;
        aVar.f14662e = z11;
        c(g10, null, aVar.a(), null);
        b().c(c1808s);
    }

    public Bundle h() {
        return null;
    }

    public void i(C1808s c1808s, boolean z10) {
        List list = (List) b().f14702e.f16135a.getValue();
        if (!list.contains(c1808s)) {
            throw new IllegalStateException(("popBackStack was called with " + c1808s + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C1808s c1808s2 = null;
        while (j()) {
            c1808s2 = (C1808s) listIterator.previous();
            if (kotlin.jvm.internal.l.c(c1808s2, c1808s)) {
                break;
            }
        }
        if (c1808s2 != null) {
            b().e(c1808s2, z10);
        }
    }

    public boolean j() {
        return true;
    }

    public void g(Bundle bundle) {
    }

    public G c(D d10, Bundle bundle, L l, a aVar) {
        return d10;
    }
}
