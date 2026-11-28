package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.util.List;
import md.C20652a;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;
import p996zd.AbstractC25804K;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: yd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25381g extends AbstractC25804K<List<String>> {

    /* JADX INFO: renamed from: d */
    public static final C25381g f87106d = new C25381g(List.class);
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: p */
    public static void m31396p(List list, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, int i10) throws IOException {
        abstractC16302f.mo20139h(list);
        for (int i11 = 0; i11 < i10; i11++) {
            try {
                String str = (String) list.get(i11);
                if (str == null) {
                    abstractC21205w.m27968h(abstractC16302f);
                } else {
                    abstractC16302f.mo637o0(str);
                }
            } catch (Exception e10) {
                AbstractC25813U.m32211m(abstractC21205w, e10, list, i11);
                throw null;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r4 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        List list = (List) obj;
        int size = list.size();
        if (size == 1) {
            Boolean bool = this.f89325c;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            m31396p(list, abstractC16302f, abstractC21205w, 1);
            return;
        }
        abstractC16302f.mo627e0();
        m31396p(list, abstractC16302f, abstractC21205w, size);
        abstractC16302f.mo632l();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        List list = (List) obj;
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(list, EnumC16307k.START_ARRAY));
        m31396p(list, abstractC16302f, abstractC21205w, list.size());
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }

    @Override // p996zd.AbstractC25804K
    /* JADX INFO: renamed from: o */
    public final AbstractC21194l<?> mo31397o(InterfaceC21185c interfaceC21185c, Boolean bool) {
        return new C25381g(this, bool);
    }
}
