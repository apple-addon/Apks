package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.Set;
import md.C20652a;
import p035Bd.AbstractC0365n;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p915vd.AbstractC23742d;
import p954xd.C25100c;
import p954xd.C25101d;
import p996zd.AbstractC25813U;
import p996zd.AbstractC25822d;

/* JADX INFO: renamed from: yd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25376b extends AbstractC25822d {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: x */
    public final AbstractC25822d f87100x;

    public C25376b(C25376b c25376b, Set set) {
        super(c25376b, (Set<String>) set);
        this.f87100x = c25376b;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && this.f89349d.length == 1) {
            m31392y(obj, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        abstractC16302f.mo20139h(obj);
        m31392y(obj, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p996zd.AbstractC25822d, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        if (this.f89354j != null) {
            m32219o(obj, abstractC16302f, abstractC21205w, abstractC23742d);
            return;
        }
        abstractC16302f.mo20139h(obj);
        C20652a c20652aM32221q = m32221q(abstractC23742d, obj, EnumC16307k.START_ARRAY);
        abstractC23742d.mo30095e(abstractC16302f, c20652aM32221q);
        m31392y(obj, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aM32221q);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: h */
    public final AbstractC21194l<Object> mo27949h(AbstractC0365n abstractC0365n) {
        return this.f87100x.mo27949h(abstractC0365n);
    }

    public final String toString() {
        return "BeanAsArraySerializer for ".concat(this.f89335a.getName());
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: v */
    public final AbstractC25822d mo31206v(Object obj) {
        return new C25376b(this, this.f89354j, obj);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: w */
    public final AbstractC25822d mo31207w(Set set) {
        return new C25376b(this, set);
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: x */
    public final AbstractC25822d mo31208x(C25384j c25384j) {
        return this.f87100x.mo31208x(c25384j);
    }

    /* JADX INFO: renamed from: y */
    public final void m31392y(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (this.f89350e != null) {
            abstractC21205w.getClass();
        }
        C25100c[] c25100cArr = this.f89349d;
        int i10 = 0;
        try {
            int length = c25100cArr.length;
            while (i10 < length) {
                C25100c c25100c = c25100cArr[i10];
                if (c25100c == null) {
                    abstractC16302f.mo638p();
                } else {
                    c25100c.mo31202i(obj, abstractC16302f, abstractC21205w);
                }
                i10++;
            }
        } catch (Exception e10) {
            AbstractC25813U.m32212n(abstractC21205w, e10, obj, i10 != c25100cArr.length ? c25100cArr[i10].f85647c.f62695a : "[anySetter]");
            throw null;
        } catch (StackOverflowError e11) {
            C21191i c21191i = new C21191i(abstractC16302f, "Infinite recursion (StackOverflowError)", e11);
            c21191i.m27943d(new C21191i.a(obj, i10 != c25100cArr.length ? c25100cArr[i10].f85647c.f62695a : "[anySetter]"));
            throw c21191i;
        }
    }

    public C25376b(C25376b c25376b, C25384j c25384j, Object obj) {
        super(c25376b, c25384j, obj);
        this.f87100x = c25376b;
    }

    public C25376b(C25101d c25101d) {
        super(c25101d, null, c25101d.f89352g);
        this.f87100x = c25101d;
    }

    @Override // p996zd.AbstractC25822d
    /* JADX INFO: renamed from: r */
    public final AbstractC25822d mo31205r() {
        return this;
    }
}
