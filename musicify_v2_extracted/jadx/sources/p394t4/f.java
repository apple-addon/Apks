package p394t4;

import C3.C1005x;
import C3.K;
import D3.b;
import D3.d;
import F9.c;
import Uf.E;
import com.google.android.exoplayer2.C;
import p274n4.a;
import p274n4.e;
import p274n4.h;
import p274n4.m;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public static a a(K k10) {
        String str;
        int iM = k10.m();
        if (k10.m() != 1684108385) {
            C1005x.g("Failed to parse cover art attribute");
            return null;
        }
        int iM2 = k10.m();
        byte[] bArr = b.f75874a;
        int i10 = iM2 & 16777215;
        if (i10 == 13) {
            str = "image/jpeg";
        } else {
            str = i10 == 14 ? "image/png" : null;
        }
        if (str == null) {
            A3.f.f(i10, "Unrecognized cover art flags: ");
            return null;
        }
        k10.O(4);
        int i11 = iM - 16;
        byte[] bArr2 = new byte[i11];
        k10.k(bArr2, 0, i11);
        return new a(str, null, 3, bArr2);
    }

    public static m b(int i10, K k10, String str) {
        int iM = k10.m();
        if (k10.m() == 1684108385 && iM >= 22) {
            k10.O(10);
            int iH = k10.H();
            if (iH > 0) {
                String strA = c.a(iH, "");
                int iH2 = k10.H();
                if (iH2 > 0) {
                    strA = strA + "/" + iH2;
                }
                return new m(str, null, E.E(strA));
            }
        }
        C1005x.g("Failed to parse index/count attribute: " + d.a(i10));
        return null;
    }

    public static int c(K k10) {
        int iM = k10.m();
        if (k10.m() == 1684108385) {
            k10.O(8);
            int i10 = iM - 16;
            if (i10 == 1) {
                return k10.A();
            }
            if (i10 == 2) {
                return k10.H();
            }
            if (i10 == 3) {
                return k10.D();
            }
            if (i10 == 4 && (k10.j() & 128) == 0) {
                return k10.E();
            }
        }
        C1005x.g("Failed to parse data atom to int");
        return -1;
    }

    public static h d(int i10, String str, K k10, boolean z10, boolean z11) {
        int iC = c(k10);
        if (z11) {
            iC = Math.min(1, iC);
        }
        if (iC >= 0) {
            return z10 ? new m(str, null, E.E(Integer.toString(iC))) : new e(C.LANGUAGE_UNDETERMINED, str, Integer.toString(iC));
        }
        C1005x.g("Failed to parse uint8 attribute: " + d.a(i10));
        return null;
    }

    public static m e(int i10, K k10, String str) {
        int iM = k10.m();
        if (k10.m() == 1684108385) {
            k10.O(8);
            return new m(str, null, E.E(k10.w(iM - 16)));
        }
        C1005x.g("Failed to parse text attribute: " + d.a(i10));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void f(int i10, z zVar, r.a aVar, z zVar2, z... zVarArr) {
        if (zVar2 == null) {
            zVar2 = new z(new z.a[0]);
        }
        if (zVar != null) {
            E.b bVar = E.f22670b;
            E.a aVar2 = new E.a();
            for (z.a aVar3 : zVar.f87227a) {
                if (b.class.isAssignableFrom(aVar3.getClass())) {
                    aVar2.c((z.a) b.class.cast(aVar3));
                }
            }
            E.b bVarListIterator = aVar2.g().listIterator(0);
            while (bVarListIterator.hasNext()) {
                b bVar2 = (b) bVarListIterator.next();
                if (!bVar2.f2542a.equals("com.android.capture.fps") || i10 == 2) {
                    zVar2 = zVar2.a(bVar2);
                }
            }
        }
        for (z zVar3 : zVarArr) {
            zVar2 = zVar2.b(zVar3);
        }
        if (zVar2.f87227a.length > 0) {
            aVar.f86957k = zVar2;
        }
    }
}
