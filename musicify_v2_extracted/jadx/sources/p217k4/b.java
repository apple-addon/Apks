package p217k4;

import C3.K;
import java.nio.ByteBuffer;
import java.util.Arrays;
import p082de.AbstractC4927f;
import p176i4.a;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends AbstractC4927f {
    public static a h1(K k10) {
        String strV = k10.v();
        strV.getClass();
        String strV2 = k10.v();
        strV2.getClass();
        return new a(strV, strV2, k10.u(), k10.u(), Arrays.copyOfRange(k10.f1638a, k10.f1639b, k10.f1640c));
    }

    @Override // p082de.AbstractC4927f
    public final z K0(a aVar, ByteBuffer byteBuffer) {
        return new z(h1(new K(byteBuffer.array(), byteBuffer.limit())));
    }
}
