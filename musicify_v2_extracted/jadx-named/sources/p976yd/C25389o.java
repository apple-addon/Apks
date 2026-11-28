package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import md.C20652a;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p996zd.AbstractC25804K;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: yd.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25389o extends AbstractC25804K<Collection<String>> {

    /* JADX INFO: renamed from: d */
    public static final C25389o f87146d = new C25389o(Collection.class);

    /* JADX INFO: renamed from: p */
    public static void m31409p(Collection collection, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        int i10 = 0;
        try {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    abstractC16302f.mo637o0(str);
                }
                i10++;
            }
        } catch (Exception e10) {
            AbstractC25813U.m32211m(abstractC21205w, e10, collection, i10);
            throw null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001a  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
    
        if (r2 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        Collection collection = (Collection) obj;
        abstractC16302f.mo20139h(collection);
        if (collection.size() == 1) {
            Boolean bool = this.f89325c;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            m31409p(collection, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        m31409p(collection, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Collection collection = (Collection) obj;
        abstractC16302f.mo20139h(collection);
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(collection, EnumC16307k.START_ARRAY));
        m31409p(collection, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    @Override // p996zd.AbstractC25804K
    /* JADX INFO: renamed from: o */
    public final AbstractC21194l<?> mo31397o(InterfaceC21185c interfaceC21185c, Boolean bool) {
        return new C25389o(this, bool);
    }
}
