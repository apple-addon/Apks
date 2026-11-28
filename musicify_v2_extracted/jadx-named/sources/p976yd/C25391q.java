package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.lang.reflect.Type;
import p013Ad.C0128n;
import p118F9.C1364j;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p798od.EnumC21204v;
import p915vd.AbstractC23742d;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: yd.q */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25391q extends AbstractC25813U<Object> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return true;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.FAIL_ON_EMPTY_BEANS)) {
            m31410o(obj, abstractC21205w);
            throw null;
        }
        abstractC16302f.mo628f0();
        abstractC16302f.mo634m();
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        if (abstractC21205w.f69085a.m27962j(EnumC21204v.FAIL_ON_EMPTY_BEANS)) {
            m31410o(obj, abstractC21205w);
            throw null;
        }
        abstractC23742d.mo30096f(abstractC16302f, abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(obj, EnumC16307k.START_OBJECT)));
    }

    /* JADX INFO: renamed from: o */
    public final void m31410o(Object obj, AbstractC21205w abstractC21205w) throws C21191i {
        String strM2297c = C1364j.m2297c("No serializer found for class ", obj.getClass().getName(), " and no properties discovered to create BeanSerializer (to avoid exception, disable SerializationFeature.FAIL_ON_EMPTY_BEANS)");
        Type type = this.f89335a;
        if (type != null) {
            abstractC21205w.m27975o().m302b(null, type, C0128n.f434d);
        }
        abstractC21205w.m27981u(strM2297c);
        throw null;
    }
}
