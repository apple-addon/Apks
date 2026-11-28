package p976yd;

import com.fasterxml.jackson.core.AbstractC16302f;
import java.io.IOException;
import p798od.AbstractC21205w;
import p798od.C21191i;
import p954xd.AbstractC25106i;
import p996zd.AbstractC25813U;

/* JADX INFO: renamed from: yd.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25377c extends AbstractC25813U<Object> {

    /* JADX INFO: renamed from: c */
    public final String f87101c;

    public C25377c() {
        super(Object.class);
        this.f87101c = "Null key for a Map not allowed in JSON (use a converting NullKeySerializer?)";
    }

    @Override // p798od.AbstractC21194l
    /* JADX INFO: renamed from: f */
    public final void mo27947f(Object obj, AbstractC16302f abstractC16302f, AbstractC21205w abstractC21205w) throws IOException {
        abstractC21205w.getClass();
        throw new C21191i(((AbstractC25106i) abstractC21205w).f85669L, this.f87101c, null);
    }
}
