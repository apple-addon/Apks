package p988z4;

import android.graphics.Bitmap;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p025B3.C0229a;
import p047C3.C0497K;
import p047C3.C0519d0;
import p047C3.InterfaceC0540o;
import p924w4.C24297c;
import p924w4.InterfaceC24308n;

/* JADX INFO: renamed from: z4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C25748a implements InterfaceC24308n {

    /* JADX INFO: renamed from: a */
    public final C0497K f89174a = new C0497K();

    /* JADX INFO: renamed from: b */
    public final C0497K f89175b = new C0497K();

    /* JADX INFO: renamed from: c */
    public final a f89176c = new a();

    /* JADX INFO: renamed from: d */
    public Inflater f89177d;

    /* JADX INFO: renamed from: z4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C0497K f89178a = new C0497K();

        /* JADX INFO: renamed from: b */
        public final int[] f89179b = new int[256];

        /* JADX INFO: renamed from: c */
        public boolean f89180c;

        /* JADX INFO: renamed from: d */
        public int f89181d;

        /* JADX INFO: renamed from: e */
        public int f89182e;

        /* JADX INFO: renamed from: f */
        public int f89183f;

        /* JADX INFO: renamed from: g */
        public int f89184g;

        /* JADX INFO: renamed from: h */
        public int f89185h;

        /* JADX INFO: renamed from: i */
        public int f89186i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    @Override // p924w4.InterfaceC24308n
    /* JADX INFO: renamed from: b */
    public final void mo182b(byte[] bArr, int i10, int i11, InterfaceC24308n.b bVar, InterfaceC0540o<C24297c> interfaceC0540o) {
        C0497K c0497k;
        int i12;
        C0229a c0229aM477a;
        int i13;
        int i14;
        int i15;
        C0497K c0497k2;
        int i16;
        int i17;
        int iM873D;
        int i18 = 4;
        int i19 = 128;
        C0497K c0497k3 = this.f89174a;
        c0497k3.m881L(bArr, i10 + i11);
        c0497k3.m883N(i10);
        if (this.f89177d == null) {
            this.f89177d = new Inflater();
        }
        Inflater inflater = this.f89177d;
        int i20 = C0519d0.f1713a;
        if (c0497k3.m885a() > 0 && c0497k3.m891j() == 120) {
            C0497K c0497k4 = this.f89175b;
            if (C0519d0.m962G(c0497k3, c0497k4, inflater)) {
                c0497k3.m881L(c0497k4.f1631a, c0497k4.f1633c);
            }
        }
        a aVar = this.f89176c;
        int i21 = 0;
        aVar.f89181d = 0;
        aVar.f89182e = 0;
        aVar.f89183f = 0;
        aVar.f89184g = 0;
        aVar.f89185h = 0;
        aVar.f89186i = 0;
        C0497K c0497k5 = aVar.f89178a;
        c0497k5.m880K(0);
        aVar.f89180c = false;
        ArrayList arrayList = new ArrayList();
        while (c0497k3.m885a() >= 3) {
            int i22 = c0497k3.f1633c;
            int iM870A = c0497k3.m870A();
            int iM877H = c0497k3.m877H();
            int i23 = c0497k3.f1632b + iM877H;
            if (i23 > i22) {
                c0497k3.m883N(i22);
                i13 = i21;
                i12 = i19;
                c0497k = c0497k5;
                c0229aM477a = null;
            } else {
                int[] iArr = aVar.f89179b;
                if (iM870A != i19) {
                    switch (iM870A) {
                        case 20:
                            if (iM877H % 5 == 2) {
                                c0497k3.m884O(2);
                                Arrays.fill(iArr, i21);
                                int i24 = iM877H / 5;
                                int i25 = i21;
                                while (i25 < i24) {
                                    int iM870A2 = c0497k3.m870A();
                                    double dM870A = c0497k3.m870A();
                                    double dM870A2 = c0497k3.m870A() - i19;
                                    double dM870A3 = c0497k3.m870A() - 128;
                                    iArr[iM870A2] = (C0519d0.m996j((int) ((dM870A - (0.34414d * dM870A3)) - (dM870A2 * 0.71414d)), 0, 255) << 8) | (c0497k3.m870A() << 24) | (C0519d0.m996j((int) ((1.402d * dM870A2) + dM870A), 0, 255) << 16) | C0519d0.m996j((int) ((1.772d * dM870A3) + dM870A), 0, 255);
                                    i25++;
                                    c0497k5 = c0497k5;
                                    i19 = i19;
                                }
                                i15 = i19;
                                c0497k2 = c0497k5;
                                aVar.f89180c = true;
                            } else {
                                i15 = i19;
                                c0497k2 = c0497k5;
                            }
                            break;
                        case 21:
                            if (iM877H >= i18) {
                                c0497k3.m884O(3);
                                int i26 = iM877H - 4;
                                if (((c0497k3.m870A() & i19) != 0 ? 1 : i21) == 0) {
                                    i16 = c0497k5.f1632b;
                                    i17 = c0497k5.f1633c;
                                    if (i16 < i17 && i26 > 0) {
                                        int iMin = Math.min(i26, i17 - i16);
                                        c0497k3.m892k(c0497k5.f1631a, i16, iMin);
                                        c0497k5.m883N(i16 + iMin);
                                    }
                                } else if (i26 >= 7 && (iM873D = c0497k3.m873D()) >= i18) {
                                    aVar.f89185h = c0497k3.m877H();
                                    aVar.f89186i = c0497k3.m877H();
                                    c0497k5.m880K(iM873D - i18);
                                    i26 = iM877H - 11;
                                    i16 = c0497k5.f1632b;
                                    i17 = c0497k5.f1633c;
                                    if (i16 < i17) {
                                        int iMin2 = Math.min(i26, i17 - i16);
                                        c0497k3.m892k(c0497k5.f1631a, i16, iMin2);
                                        c0497k5.m883N(i16 + iMin2);
                                    }
                                }
                            }
                            i15 = i19;
                            c0497k2 = c0497k5;
                            break;
                        case 22:
                            if (iM877H >= 19) {
                                aVar.f89181d = c0497k3.m877H();
                                aVar.f89182e = c0497k3.m877H();
                                c0497k3.m884O(11);
                                aVar.f89183f = c0497k3.m877H();
                                aVar.f89184g = c0497k3.m877H();
                            }
                            i15 = i19;
                            c0497k2 = c0497k5;
                            break;
                        default:
                            i15 = i19;
                            c0497k2 = c0497k5;
                            break;
                    }
                    c0497k = c0497k2;
                    i12 = i15;
                    i13 = 0;
                    c0229aM477a = null;
                } else {
                    int i27 = i19;
                    C0497K c0497k6 = c0497k5;
                    if (aVar.f89181d == 0 || aVar.f89182e == 0 || aVar.f89185h == 0 || aVar.f89186i == 0) {
                        c0497k = c0497k6;
                    } else {
                        c0497k = c0497k6;
                        int i28 = c0497k.f1633c;
                        if (i28 != 0 && c0497k.f1632b == i28 && aVar.f89180c) {
                            c0497k.m883N(0);
                            int i29 = aVar.f89185h * aVar.f89186i;
                            int[] iArr2 = new int[i29];
                            int i30 = 0;
                            while (i30 < i29) {
                                int iM870A3 = c0497k.m870A();
                                if (iM870A3 != 0) {
                                    iArr2[i30] = iArr[iM870A3];
                                    i30++;
                                } else {
                                    int iM870A4 = c0497k.m870A();
                                    if (iM870A4 != 0) {
                                        i14 = i27;
                                        int iM870A5 = ((iM870A4 & 64) == 0 ? iM870A4 & 63 : ((iM870A4 & 63) << 8) | c0497k.m870A()) + i30;
                                        Arrays.fill(iArr2, i30, iM870A5, (iM870A4 & i14) == 0 ? iArr[0] : iArr[c0497k.m870A()]);
                                        i30 = iM870A5;
                                    }
                                    i27 = i14;
                                }
                                i14 = i27;
                                i27 = i14;
                            }
                            i12 = i27;
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, aVar.f89185h, aVar.f89186i, Bitmap.Config.ARGB_8888);
                            C0229a.a aVar2 = new C0229a.a();
                            aVar2.f832b = bitmapCreateBitmap;
                            aVar2.f831a = null;
                            float f10 = aVar.f89183f;
                            float f11 = aVar.f89181d;
                            aVar2.f838h = f10 / f11;
                            aVar2.f839i = 0;
                            float f12 = aVar.f89184g;
                            float f13 = aVar.f89182e;
                            aVar2.f835e = f12 / f13;
                            aVar2.f836f = 0;
                            aVar2.f837g = 0;
                            aVar2.f842l = aVar.f89185h / f11;
                            aVar2.f843m = aVar.f89186i / f13;
                            c0229aM477a = aVar2.m477a();
                        }
                        i13 = 0;
                        aVar.f89181d = 0;
                        aVar.f89182e = 0;
                        aVar.f89183f = 0;
                        aVar.f89184g = 0;
                        aVar.f89185h = 0;
                        aVar.f89186i = 0;
                        c0497k.m880K(0);
                        aVar.f89180c = false;
                    }
                    i12 = i27;
                    c0229aM477a = null;
                    i13 = 0;
                    aVar.f89181d = 0;
                    aVar.f89182e = 0;
                    aVar.f89183f = 0;
                    aVar.f89184g = 0;
                    aVar.f89185h = 0;
                    aVar.f89186i = 0;
                    c0497k.m880K(0);
                    aVar.f89180c = false;
                }
                c0497k3.m883N(i23);
            }
            if (c0229aM477a != null) {
                arrayList.add(c0229aM477a);
            }
            c0497k5 = c0497k;
            i21 = i13;
            i19 = i12;
            i18 = 4;
        }
        interfaceC0540o.accept(new C24297c(arrayList, C16311C.TIME_UNSET, C16311C.TIME_UNSET));
    }
}
