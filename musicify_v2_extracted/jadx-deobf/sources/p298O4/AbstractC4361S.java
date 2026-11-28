package p298O4;

import android.os.Bundle;
import bi.C10083v;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p128Fj.C1456e;
import p128Fj.C1468q;
import p128Fj.C1471t;
import p234L0.C3416i;
import p298O4.C4350G;

/* JADX INFO: renamed from: O4.S */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC4361S<D extends C4350G> {

    /* JADX INFO: renamed from: a */
    public C4390w.a f14882a;

    /* JADX INFO: renamed from: b */
    public boolean f14883b;

    /* JADX INFO: renamed from: O4.S$a */
    /* JADX INFO: compiled from: MusicApp */
    public interface a {
    }

    /* JADX INFO: renamed from: O4.S$b */
    /* JADX INFO: compiled from: MusicApp */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Retention(RetentionPolicy.RUNTIME)
    public @interface b {
        String value();
    }

    /* JADX INFO: renamed from: a */
    public abstract D mo5671a();

    /* JADX INFO: renamed from: b */
    public final AbstractC4363U m6691b() {
        C4390w.a aVar = this.f14882a;
        if (aVar != null) {
            return aVar;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached");
    }

    /* JADX INFO: renamed from: d */
    public void mo5672d(List<C4386s> list, C4355L c4355l, a aVar) {
        C1456e.a aVar2 = new C1456e.a(C1471t.m2511C(C1471t.m2516H(C10083v.m14430Q(list), new C3416i(this, c4355l, aVar, 1)), new C1468q(0)));
        while (aVar2.hasNext()) {
            m6691b().mo6706h((C4386s) aVar2.next());
        }
    }

    /* JADX INFO: renamed from: e */
    public void mo5673e(C4390w.a aVar) {
        this.f14882a = aVar;
        this.f14883b = true;
    }

    /* JADX INFO: renamed from: f */
    public void mo5674f(C4386s c4386s) {
        C4350G c4350g = c4386s.f14909b;
        if (c4350g == null) {
            c4350g = null;
        }
        if (c4350g == null) {
            return;
        }
        C4356M c4356m = new C4356M();
        c4356m.f14855b = true;
        Unit unit = Unit.f64582a;
        boolean z10 = c4356m.f14855b;
        C4355L.a aVar = c4356m.f14854a;
        aVar.f14845a = z10;
        aVar.f14846b = c4356m.f14856c;
        int i10 = c4356m.f14857d;
        boolean z11 = c4356m.f14858e;
        aVar.f14847c = i10;
        aVar.f14848d = false;
        aVar.f14849e = z11;
        mo6692c(c4350g, null, aVar.m6679a(), null);
        m6691b().m6701c(c4386s);
    }

    /* JADX INFO: renamed from: h */
    public Bundle mo6694h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    public void mo5675i(C4386s c4386s, boolean z10) {
        List list = (List) m6691b().f14890e.f16334a.getValue();
        if (!list.contains(c4386s)) {
            throw new IllegalStateException(("popBackStack was called with " + c4386s + " which does not exist in back stack " + list).toString());
        }
        ListIterator listIterator = list.listIterator(list.size());
        C4386s c4386s2 = null;
        while (mo6695j()) {
            c4386s2 = (C4386s) listIterator.previous();
            if (C19981l.m26521c(c4386s2, c4386s)) {
                break;
            }
        }
        if (c4386s2 != null) {
            m6691b().mo6703e(c4386s2, z10);
        }
    }

    /* JADX INFO: renamed from: j */
    public boolean mo6695j() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public void mo6693g(Bundle bundle) {
    }

    /* JADX INFO: renamed from: c */
    public C4350G mo6692c(D d10, Bundle bundle, C4355L c4355l, a aVar) {
        return d10;
    }
}
