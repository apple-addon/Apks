package p996zd;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import md.C20652a;
import p798od.AbstractC21205w;
import p818pd.InterfaceC21625a;
import p915vd.AbstractC23742d;

/* JADX INFO: renamed from: zd.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC21625a
public final class C25824f extends AbstractC25813U<byte[]> {
    private static final long serialVersionUID = 1;

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: d */
    public final boolean mo27945d(Object obj, AbstractC21205w abstractC21205w) {
        return ((byte[]) obj).length == 0;
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        byte[] bArr = (byte[]) obj;
        abstractC16302f.mo630j(abstractC21205w.f69085a.f75995b.f75986f, bArr, 0, bArr.length);
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        byte[] bArr = (byte[]) obj;
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, abstractC23742d.m30094d(bArr, EnumC16307k.VALUE_EMBEDDED_OBJECT));
        abstractC16302f.mo630j(abstractC21205w.f69085a.f75995b.f75986f, bArr, 0, bArr.length);
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }
}
