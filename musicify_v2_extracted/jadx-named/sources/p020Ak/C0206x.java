package p020Ak;

import java.io.IOException;
import java.util.Iterator;

/* JADX INFO: renamed from: Ak.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0206x extends AbstractC0208z<Iterable<Object>> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0208z f686a;

    public C0206x(AbstractC0208z abstractC0208z) {
        this.f686a = abstractC0208z;
    }

    @Override // p020Ak.AbstractC0208z
    /* JADX INFO: renamed from: a */
    public final void mo396a(C0174C c0174c, Iterable<Object> iterable) throws IOException {
        Iterable<Object> iterable2 = iterable;
        if (iterable2 == null) {
            return;
        }
        Iterator<Object> it = iterable2.iterator();
        while (it.hasNext()) {
            this.f686a.mo396a(c0174c, it.next());
        }
    }
}
