package p706j4;

import de.AbstractC18125f;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p047C3.C0495I;
import p686i4.C19090a;
import p987z3.C25747z;

/* JADX INFO: renamed from: j4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19301b extends AbstractC18125f {
    @Override // de.AbstractC18125f
    /* JADX INFO: renamed from: K0 */
    public final C25747z mo24105K0(C19090a c19090a, ByteBuffer byteBuffer) {
        if (byteBuffer.get() == 116) {
            C0495I c0495i = new C0495I(byteBuffer.array(), byteBuffer.limit());
            c0495i.m863o(12);
            int iM852d = (c0495i.m852d() + c0495i.m855g(12)) - 4;
            c0495i.m863o(44);
            c0495i.m864p(c0495i.m855g(12));
            c0495i.m863o(16);
            ArrayList arrayList = new ArrayList();
            while (c0495i.m852d() < iM852d) {
                c0495i.m863o(48);
                int iM855g = c0495i.m855g(8);
                c0495i.m863o(4);
                int iM852d2 = c0495i.m852d() + c0495i.m855g(12);
                String str = null;
                String str2 = null;
                while (c0495i.m852d() < iM852d2) {
                    int iM855g2 = c0495i.m855g(8);
                    int iM855g3 = c0495i.m855g(8);
                    int iM852d3 = c0495i.m852d() + iM855g3;
                    if (iM855g2 == 2) {
                        int iM855g4 = c0495i.m855g(16);
                        c0495i.m863o(8);
                        if (iM855g4 == 3) {
                            while (c0495i.m852d() < iM852d3) {
                                int iM855g5 = c0495i.m855g(8);
                                Charset charset = StandardCharsets.US_ASCII;
                                byte[] bArr = new byte[iM855g5];
                                c0495i.m858j(iM855g5, bArr);
                                str = new String(bArr, charset);
                                int iM855g6 = c0495i.m855g(8);
                                for (int i10 = 0; i10 < iM855g6; i10++) {
                                    c0495i.m864p(c0495i.m855g(8));
                                }
                            }
                        }
                    } else if (iM855g2 == 21) {
                        Charset charset2 = StandardCharsets.US_ASCII;
                        byte[] bArr2 = new byte[iM855g3];
                        c0495i.m858j(iM855g3, bArr2);
                        str2 = new String(bArr2, charset2);
                    }
                    c0495i.m861m(iM852d3 * 8);
                }
                c0495i.m861m(iM852d2 * 8);
                if (str != null && str2 != null) {
                    arrayList.add(new C19300a(iM855g, str.concat(str2)));
                }
            }
            if (!arrayList.isEmpty()) {
                return new C25747z(arrayList);
            }
        }
        return null;
    }
}
