package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import md.C20652a;
import p798od.AbstractC21205w;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: zd.F */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25799F<T> extends AbstractC25813U<T> {
    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo626d0(t9.toString());
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(T t9, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(t9, EnumC16307k.VALUE_EMBEDDED_OBJECT));
        mo27947f(t9, abstractC16302f, abstractC21205w);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }
}
