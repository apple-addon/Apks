package p954xd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.Set;
import p035Bd.AbstractC0365n;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p976yd.C25376b;
import p976yd.C25384j;
import p976yd.C25393s;
import p996zd.AbstractC25822d;

/* JADX INFO: renamed from: xd.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25101d extends AbstractC25822d {
    private static final long serialVersionUID = 29;

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (this.f89354j != null) {
            abstractC16302f.mo20139h(obj);
            m32220p(obj, abstractC16302f, abstractC21205w, true);
            return;
        }
        abstractC16302f.mo633l0(obj);
        if (this.f89352g != null) {
            m32223u(abstractC21205w);
            throw null;
        }
        m32222t(obj, abstractC16302f, abstractC21205w);
        abstractC16302f.mo634m();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> mo27949h(AbstractC0365n abstractC0365n) {
        return new C25393s(this, abstractC0365n);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: r */
    public final AbstractC25822d mo31205r() {
        return (this.f89354j == null && this.f89351f == null && this.f89352g == null) ? new C25376b(this) : this;
    }

    public final String toString() {
        return "BeanSerializer for ".concat(this.f89335a.getName());
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: v */
    public final AbstractC25822d mo31206v(Object obj) {
        return new C25101d(this, this.f89354j, obj);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: w */
    public final AbstractC25822d mo31207w(Set<String> set) {
        return new C25101d(this, set);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: x */
    public final AbstractC25822d mo31208x(C25384j c25384j) {
        return new C25101d(this, c25384j, this.f89352g);
    }
}
