package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import java.util.EnumSet;
import p798od.AbstractC21194l;
import p798od.AbstractC21205w;
import p798od.EnumC21204v;
import p798od.InterfaceC21185c;
import p915vd.AbstractC23742d;
import p954xd.AbstractC25104g;

/* JADX INFO: renamed from: zd.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25832n extends AbstractC25820b<EnumSet<? extends Enum<?>>> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((EnumSet) obj).isEmpty();
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        EnumSet<? extends Enum<?>> enumSet = (EnumSet) obj;
        if (enumSet.size() == 1) {
            Boolean bool = this.f89343f;
            if (bool == null) {
                if (!abstractC21205w.f69085a.m27962j(EnumC21204v.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
            }
            mo31393q(enumSet, abstractC16302f, abstractC21205w);
            return;
        }
        abstractC16302f.mo627e0();
        mo31393q(enumSet, abstractC16302f, abstractC21205w);
        abstractC16302f.mo632l();
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: r */
    public final AbstractC25820b<EnumSet<? extends Enum<?>>> mo31394r(InterfaceC21185c interfaceC21185c, AbstractC23742d abstractC23742d, AbstractC21194l abstractC21194l, Boolean bool) {
        return new C25832n(this, interfaceC21185c, abstractC23742d, abstractC21194l, bool);
    }

    @Override // p996zd.AbstractC25820b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void mo31393q(EnumSet<? extends Enum<?>> enumSet, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        AbstractC21194l<Object> abstractC21194lM27973m = this.f89345h;
        for (Enum<?> r10 : enumSet) {
            if (abstractC21194lM27973m == null) {
                abstractC21194lM27973m = abstractC21205w.m27973m(r10.getDeclaringClass(), this.f89341d);
            }
            abstractC21194lM27973m.mo27947f(r10, abstractC16302f, abstractC21205w);
        }
    }

    @Override // p954xd.AbstractC25104g
    /* JADX INFO: renamed from: o */
    public final AbstractC25104g mo31214o(AbstractC23742d abstractC23742d) {
        return this;
    }
}
