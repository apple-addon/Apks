package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Set;
import p013Ad.C0128n;
import p035Bd.AbstractC0365n;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p915vd.AbstractC23742d;
import p996zd.AbstractC25822d;

/* JADX INFO: renamed from: yd.s */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25393s extends AbstractC25822d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x */
    public final AbstractC0365n f87150x;

    public C25393s(AbstractC25822d abstractC25822d, AbstractC0365n abstractC0365n) {
        super(abstractC25822d, abstractC0365n);
        this.f87150x = abstractC0365n;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo20139h(obj);
        if (this.f89354j != null) {
            m32220p(obj, abstractC16302f, abstractC21205w, false);
        } else if (this.f89352g == null) {
            m32222t(obj, abstractC16302f, abstractC21205w);
        } else {
            m32223u(abstractC21205w);
            throw null;
        }
    }

    @Override // p996zd.AbstractC25822d, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS)) {
            Type type = this.f89335a;
            if (type != null) {
                abstractC21205w.m27975o().m302b(null, type, C0128n.f434d);
            }
            abstractC21205w.m27981u("Unwrapped property requires use of type information: cannot serialize without disabling `SerializationFeature.FAIL_ON_UNWRAPPED_TYPE_IDENTIFIERS`");
            throw null;
        }
        abstractC16302f.mo20139h(obj);
        if (this.f89354j != null) {
            m32219o(obj, abstractC16302f, abstractC21205w, abstractC23742d);
        } else if (this.f89352g == null) {
            m32222t(obj, abstractC16302f, abstractC21205w);
        } else {
            m32223u(abstractC21205w);
            throw null;
        }
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> mo27949h(AbstractC0365n abstractC0365n) {
        return new C25393s(this, abstractC0365n);
    }

    public final String toString() {
        return "UnwrappingBeanSerializer for ".concat(this.f89335a.getName());
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: v */
    public final AbstractC25822d mo31206v(Object obj) {
        return new C25393s(this, this.f89354j, obj);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: w */
    public final AbstractC25822d mo31207w(Set<String> set) {
        return new C25393s(this, set);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: x */
    public final AbstractC25822d mo31208x(C25384j c25384j) {
        return new C25393s(this, c25384j);
    }

    public C25393s(C25393s c25393s, C25384j c25384j, Object obj) {
        super(c25393s, c25384j, obj);
        this.f87150x = c25393s.f87150x;
    }

    public C25393s(C25393s c25393s, Set<String> set) {
        super(c25393s, set);
        this.f87150x = c25393s.f87150x;
    }

    public C25393s(C25393s c25393s, C25384j c25384j) {
        super(c25393s, c25384j, c25393s.f89352g);
        this.f87150x = c25393s.f87150x;
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: r */
    public final AbstractC25822d mo31205r() {
        return this;
    }
}
