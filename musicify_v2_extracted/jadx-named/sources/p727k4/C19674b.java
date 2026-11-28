package p727k4;

import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p047C3.C0497K;
import p686i4.C19090a;
import p987z3.C25747z;

/* JADX INFO: renamed from: k4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19674b extends AbstractC18125f {
    /* JADX INFO: renamed from: h1 */
    public static C19673a m26252h1(C0497K c0497k) {
        String strM903v = c0497k.m903v();
        strM903v.getClass();
        String strM903v2 = c0497k.m903v();
        strM903v2.getClass();
        return new C19673a(strM903v, strM903v2, c0497k.m902u(), c0497k.m902u(), Arrays.copyOfRange(c0497k.f1631a, c0497k.f1632b, c0497k.f1633c));
    }

    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: K0 */
    public final C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer) {
        return new C25747z(m26252h1(new C0497K(byteBuffer.array(), byteBuffer.limit())));
    }
}
