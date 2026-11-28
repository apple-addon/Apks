package p898ud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import p674hd.InterfaceC18939i;
import p798od.AbstractC21183a;
import p798od.AbstractC21184b;
import p798od.AbstractC21189g;
import p798od.C21203u;
import p832qd.AbstractC22801f;

/* JADX INFO: renamed from: ud.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23499n extends AbstractC21184b {

    /* JADX INFO: renamed from: j */
    public static final Class<?>[] f78550j = new Class[0];

    /* JADX INFO: renamed from: b */
    public final C23508w f78551b;

    /* JADX INFO: renamed from: c */
    public final AbstractC22801f<?> f78552c;

    /* JADX INFO: renamed from: d */
    public final AbstractC21183a f78553d;

    /* JADX INFO: renamed from: e */
    public final C23486a f78554e;

    /* JADX INFO: renamed from: f */
    public Class<?>[] f78555f;

    /* JADX INFO: renamed from: g */
    public boolean f78556g;

    /* JADX INFO: renamed from: h */
    public List<AbstractC23501p> f78557h;

    /* JADX INFO: renamed from: i */
    public final C23507v f78558i;

    public C23499n(C23508w c23508w) {
        super(c23508w.f78589d);
        this.f78551b = c23508w;
        C21203u c21203u = c23508w.f78586a;
        this.f78552c = c21203u;
        this.f78553d = c21203u.m29121c();
        C23486a c23486a = c23508w.f78590e;
        this.f78554e = c23486a;
        AbstractC21183a abstractC21183a = c23508w.f78592g;
        C23507v c23507vMo27922r = abstractC21183a.mo27922r(c23486a);
        this.f78558i = c23507vMo27922r != null ? abstractC21183a.mo27923s(c23486a, c23507vMo27922r) : c23507vMo27922r;
    }

    /* JADX INFO: renamed from: d */
    public static C23499n m29780d(AbstractC22801f<?> abstractC22801f, AbstractC21189g abstractC21189g, C23486a c23486a) {
        List list = Collections.EMPTY_LIST;
        return new C23499n(abstractC22801f, abstractC21189g, c23486a);
    }

    /* JADX INFO: renamed from: a */
    public final List<AbstractC23501p> m29781a() {
        if (this.f78557h == null) {
            C23508w c23508w = this.f78551b;
            if (!c23508w.f78595j) {
                c23508w.m29802f();
            }
            this.f78557h = new ArrayList(c23508w.f78596k.values());
        }
        return this.f78557h;
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC18939i.d m29782b() {
        InterfaceC18939i.d dVarMo27912h;
        C23486a c23486a = this.f78554e;
        AbstractC21183a abstractC21183a = this.f78553d;
        if (abstractC21183a == null || (dVarMo27912h = abstractC21183a.mo27912h(c23486a)) == null) {
            dVarMo27912h = null;
        }
        InterfaceC18939i.d dVarMo29122d = this.f78552c.mo29122d(c23486a.f78488c);
        if (dVarMo29122d != null) {
            return dVarMo27912h == null ? dVarMo29122d : dVarMo27912h.m25143d(dVarMo29122d);
        }
        return dVarMo27912h;
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC23492g m29783c() {
        C23508w c23508w = this.f78551b;
        if (c23508w != null) {
            if (!c23508w.f78595j) {
                c23508w.m29802f();
            }
            LinkedList<AbstractC23492g> linkedList = c23508w.f78601p;
            if (linkedList != null) {
                if (linkedList.size() <= 1) {
                    return c23508w.f78601p.get(0);
                }
                c23508w.m29803g("Multiple 'as-value' properties defined (%s vs %s)", c23508w.f78601p.get(0), c23508w.f78601p.get(1));
                throw null;
            }
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C23499n(AbstractC22801f abstractC22801f, AbstractC21189g abstractC21189g, C23486a c23486a) {
        super(abstractC21189g);
        List<AbstractC23501p> list = Collections.EMPTY_LIST;
        this.f78551b = null;
        this.f78552c = abstractC22801f;
        if (abstractC22801f == null) {
            this.f78553d = null;
        } else {
            this.f78553d = abstractC22801f.m29121c();
        }
        this.f78554e = c23486a;
        this.f78557h = list;
    }
}
