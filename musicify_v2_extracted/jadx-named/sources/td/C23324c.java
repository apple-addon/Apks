package td;

import com.fasterxml.jackson.core.AbstractC16302f;
import com.fasterxml.jackson.core.EnumC16307k;
import java.io.IOException;
import java.nio.file.Path;
import md.C20652a;
import p798od.AbstractC21205w;
import p915vd.AbstractC23742d;
import p996zd.AbstractC25812T;

/* JADX INFO: renamed from: td.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23324c extends AbstractC25812T<Path> {
    private static final long serialVersionUID = 1;

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC16302f.mo637o0(((Path) obj).toUri().toString());
    }

    @Override // p996zd.AbstractC25812T, p798od.AbstractC21194l
    /* JADX INFO: renamed from: g */
    public final void mo27948g(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w, AbstractC23742d abstractC23742d) throws IOException {
        Path path = (Path) obj;
        C20652a c20652aM30094d = abstractC23742d.m30094d(path, EnumC16307k.VALUE_STRING);
        c20652aM30094d.f67116b = Path.class;
        C20652a c20652aMo30095e = abstractC23742d.mo30095e(abstractC16302f, c20652aM30094d);
        abstractC16302f.mo637o0(path.toUri().toString());
        abstractC23742d.mo30096f(abstractC16302f, c20652aMo30095e);
    }
}
