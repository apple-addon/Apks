package p985z1;

import ai.C8537n;
import p067D1.AbstractC0751f;
import p067D1.C0759n;
import p067D1.C0760o;
import p067D1.C0761p;
import p131G1.C1483c;
import p131G1.C1484d;
import p214K1.C3069a;
import p214K1.C3073e;
import p214K1.C3077i;
import p214K1.C3080l;
import p214K1.C3081m;
import p214K1.C3082n;
import p214K1.InterfaceC3079k;
import p295O1.C4302p;
import p295O1.C4304r;
import p295O1.EnumC4300n;
import p388Sa.C5797e;
import p438V0.C6989e0;
import p478X0.AbstractC7569f;
import p478X0.C7572i;

/* JADX INFO: renamed from: z1.Y */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25666Y {

    /* JADX INFO: renamed from: z1.Y$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f88252a;

        static {
            int[] iArr = new int[EnumC4300n.values().length];
            try {
                iArr[EnumC4300n.Ltr.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4300n.Rtl.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f88252a = iArr;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final C25665X m31999a(C25665X c25665x, EnumC4300n enumC4300n) {
        C25654L c25654l = c25665x.f88249a;
        InterfaceC3079k interfaceC3079k = C25655M.f88217d;
        InterfaceC3079k interfaceC3079kM4897b = c25654l.f88198a.m4897b(new C5797e(6));
        C4304r[] c4304rArr = C4302p.f14591b;
        long j10 = c25654l.f88199b;
        if ((j10 & 1095216660480L) == 0) {
            j10 = C25655M.f88214a;
        }
        long j11 = j10;
        C0761p c0761p = c25654l.f88200c;
        if (c0761p == null) {
            c0761p = C0761p.f2516d;
        }
        C0761p c0761p2 = c0761p;
        C0759n c0759n = c25654l.f88201d;
        C0759n c0759n2 = new C0759n(c0759n != null ? c0759n.f2512a : 0);
        C0760o c0760o = c25654l.f88202e;
        C0760o c0760o2 = new C0760o(c0760o != null ? c0760o.f2513a : 65535);
        AbstractC0751f abstractC0751f = c25654l.f88203f;
        if (abstractC0751f == null) {
            abstractC0751f = AbstractC0751f.f2495a;
        }
        AbstractC0751f abstractC0751f2 = abstractC0751f;
        String str = c25654l.f88204g;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        long j12 = c25654l.f88205h;
        if ((j12 & 1095216660480L) == 0) {
            j12 = C25655M.f88215b;
        }
        long j13 = j12;
        C3069a c3069a = c25654l.f88206i;
        float f10 = c3069a != null ? c3069a.f9968a : 0.0f;
        C3069a c3069a2 = new C3069a(Float.isNaN(f10) ? 0.0f : f10);
        C3080l c3080l = c25654l.f88207j;
        if (c3080l == null) {
            c3080l = C3080l.f9993c;
        }
        C3080l c3080l2 = c3080l;
        C1483c c1483cM2543a = c25654l.f88208k;
        if (c1483cM2543a == null) {
            C1483c c1483c = C1483c.f4557c;
            c1483cM2543a = C1484d.f4560a.m2543a();
        }
        C1483c c1483c2 = c1483cM2543a;
        long j14 = c25654l.f88209l;
        if (j14 == 16) {
            j14 = C25655M.f88216c;
        }
        long j15 = j14;
        C3077i c3077i = c25654l.f88210m;
        if (c3077i == null) {
            c3077i = C3077i.f9987b;
        }
        C3077i c3077i2 = c3077i;
        C6989e0 c6989e0 = c25654l.f88211n;
        if (c6989e0 == null) {
            c6989e0 = C6989e0.f23546d;
        }
        C6989e0 c6989e1 = c6989e0;
        AbstractC7569f abstractC7569f = c25654l.f88213p;
        if (abstractC7569f == null) {
            abstractC7569f = C7572i.f25725a;
        }
        C25654L c25654l2 = new C25654L(interfaceC3079kM4897b, j11, c0761p2, c0759n2, c0760o2, abstractC0751f2, str2, j13, c3069a2, c3080l2, c1483c2, j15, c3077i2, c6989e1, c25654l.f88212o, abstractC7569f);
        int i10 = C25695z.f88348b;
        C25694y c25694y = c25665x.f88250b;
        int i11 = c25694y.f88338a;
        int i12 = 5;
        int i13 = i11 == 0 ? 5 : i11;
        int i14 = c25694y.f88339b;
        if (i14 == 3) {
            int i15 = a.f88252a[enumC4300n.ordinal()];
            if (i15 == 1) {
                i12 = 4;
            } else if (i15 != 2) {
                throw new C8537n();
            }
            i14 = i12;
        } else if (i14 == 0) {
            int i16 = a.f88252a[enumC4300n.ordinal()];
            if (i16 == 1) {
                i14 = 1;
            } else {
                if (i16 != 2) {
                    throw new C8537n();
                }
                i14 = 2;
            }
        }
        long j16 = c25694y.f88340c;
        if ((j16 & 1095216660480L) == 0) {
            j16 = C25695z.f88347a;
        }
        long j17 = j16;
        C3081m c3081m = c25694y.f88341d;
        if (c3081m == null) {
            c3081m = C3081m.f9996c;
        }
        C3081m c3081m2 = c3081m;
        int i17 = c25694y.f88344g;
        if (i17 == 0) {
            i17 = C3073e.f9973b;
        }
        int i18 = i17;
        int i19 = c25694y.f88345h;
        int i20 = i19 == 0 ? 1 : i19;
        C3082n c3082n = c25694y.f88346i;
        if (c3082n == null) {
            c3082n = C3082n.f9999c;
        }
        return new C25665X(c25654l2, new C25694y(i13, i14, j17, c3081m2, c25694y.f88342e, c25694y.f88343f, i18, i20, c3082n), c25665x.f88251c);
    }
}
