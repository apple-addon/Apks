package p877t4;

import com.google.android.exoplayer2.C16311C;
import p003A3.C0051f;
import p047C3.C0497K;
import p047C3.C0550x;
import p069D3.AbstractC0776d;
import p069D3.C0774b;
import p118F9.C1357c;
import p434Uf.AbstractC6765E;
import p773n4.AbstractC20743h;
import p773n4.C20736a;
import p773n4.C20740e;
import p773n4.C20748m;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: t4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23271f {
    /* JADX INFO: renamed from: a */
    public static C20736a m29580a(C0497K c0497k) {
        String str;
        int iM894m = c0497k.m894m();
        if (c0497k.m894m() != 1684108385) {
            C0550x.m1062g("Failed to parse cover art attribute");
            return null;
        }
        int iM894m2 = c0497k.m894m();
        byte[] bArr = C23267b.f77611a;
        int i10 = iM894m2 & 16777215;
        if (i10 == 13) {
            str = "image/jpeg";
        } else {
            str = i10 == 14 ? "image/png" : null;
        }
        if (str == null) {
            C0051f.m134f(i10, "Unrecognized cover art flags: ");
            return null;
        }
        c0497k.m884O(4);
        int i11 = iM894m - 16;
        byte[] bArr2 = new byte[i11];
        c0497k.m892k(bArr2, 0, i11);
        return new C20736a(str, null, 3, bArr2);
    }

    /* JADX INFO: renamed from: b */
    public static C20748m m29581b(int i10, C0497K c0497k, String str) {
        int iM894m = c0497k.m894m();
        if (c0497k.m894m() == 1684108385 && iM894m >= 22) {
            c0497k.m884O(10);
            int iM877H = c0497k.m877H();
            if (iM877H > 0) {
                String strM2282a = C1357c.m2282a(iM877H, "");
                int iM877H2 = c0497k.m877H();
                if (iM877H2 > 0) {
                    strM2282a = strM2282a + "/" + iM877H2;
                }
                return new C20748m(str, null, AbstractC6765E.m9119E(strM2282a));
            }
        }
        C0550x.m1062g("Failed to parse index/count attribute: " + AbstractC0776d.m1407a(i10));
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static int m29582c(C0497K c0497k) {
        int iM894m = c0497k.m894m();
        if (c0497k.m894m() == 1684108385) {
            c0497k.m884O(8);
            int i10 = iM894m - 16;
            if (i10 == 1) {
                return c0497k.m870A();
            }
            if (i10 == 2) {
                return c0497k.m877H();
            }
            if (i10 == 3) {
                return c0497k.m873D();
            }
            if (i10 == 4 && (c0497k.m891j() & 128) == 0) {
                return c0497k.m874E();
            }
        }
        C0550x.m1062g("Failed to parse data atom to int");
        return -1;
    }

    /* JADX INFO: renamed from: d */
    public static AbstractC20743h m29583d(int i10, String str, C0497K c0497k, boolean z10, boolean z11) {
        int iM29582c = m29582c(c0497k);
        if (z11) {
            iM29582c = Math.min(1, iM29582c);
        }
        if (iM29582c >= 0) {
            return z10 ? new C20748m(str, null, AbstractC6765E.m9119E(Integer.toString(iM29582c))) : new C20740e(C16311C.LANGUAGE_UNDETERMINED, str, Integer.toString(iM29582c));
        }
        C0550x.m1062g("Failed to parse uint8 attribute: " + AbstractC0776d.m1407a(i10));
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static C20748m m29584e(int i10, C0497K c0497k, String str) {
        int iM894m = c0497k.m894m();
        if (c0497k.m894m() == 1684108385) {
            c0497k.m884O(8);
            return new C20748m(str, null, AbstractC6765E.m9119E(c0497k.m904w(iM894m - 16)));
        }
        C0550x.m1062g("Failed to parse text attribute: " + AbstractC0776d.m1407a(i10));
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static void m29585f(int i10, C25747z c25747z, C25739r.a aVar, C25747z c25747z2, C25747z... c25747zArr) {
        if (c25747z2 == null) {
            c25747z2 = new C25747z(new C25747z.a[0]);
        }
        if (c25747z != null) {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            AbstractC6765E.a aVar2 = new AbstractC6765E.a();
            for (C25747z.a aVar3 : c25747z.f89172a) {
                if (C0774b.class.isAssignableFrom(aVar3.getClass())) {
                    aVar2.m9111c((C25747z.a) C0774b.class.cast(aVar3));
                }
            }
            AbstractC6765E.b bVarListIterator = aVar2.m9128g().listIterator(0);
            while (bVarListIterator.hasNext()) {
                C0774b c0774b = (C0774b) bVarListIterator.next();
                if (!c0774b.f2541a.equals("com.android.capture.fps") || i10 == 2) {
                    c25747z2 = c25747z2.m32176a(c0774b);
                }
            }
        }
        for (C25747z c25747z3 : c25747zArr) {
            c25747z2 = c25747z2.m32177b(c25747z3);
        }
        if (c25747z2.f89172a.length > 0) {
            aVar.f88890k = c25747z2;
        }
    }
}
