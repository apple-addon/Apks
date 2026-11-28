package p020Ak;

import java.io.IOException;
import java.lang.reflect.Array;

/* JADX INFO: renamed from: Ak.y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C0207y extends AbstractC0208z<Object> {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC0208z f687a;

    public C0207y(AbstractC0208z abstractC0208z) {
        this.f687a = abstractC0208z;
    }

    @Override // p020Ak.AbstractC0208z
    /* JADX INFO: renamed from: a */
    public final void mo396a(C0174C c0174c, Object obj) throws IOException {
        if (obj == null) {
            return;
        }
        int length = Array.getLength(obj);
        for (int i10 = 0; i10 < length; i10++) {
            this.f687a.mo396a(c0174c, Array.get(obj, i10));
        }
    }
}
