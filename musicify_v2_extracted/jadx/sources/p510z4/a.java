package p510z4;

import C3.InterfaceC0997o;
import C3.K;
import C3.d0;
import android.graphics.Bitmap;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.zip.Inflater;
import p450w4.c;
import p450w4.n;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f87229a = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final K f87230b = new K();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C0919a f87231c = new C0919a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Inflater f87232d;

    /* JADX INFO: renamed from: z4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0919a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f87233a = new K();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int[] f87234b = new int[256];

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f87235c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f87236d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f87237e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f87238f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f87239g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f87240h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f87241i;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:21:0x0081  */
    @Override // p450w4.n
    public final void b(byte[] bArr, int i10, int i11, n.b bVar, InterfaceC0997o<c> interfaceC0997o) {
        K k10;
        int i12;
        B3.a aVarA;
        int i13;
        int i14;
        int i15;
        K k11;
        int i16;
        int i17;
        int iD;
        int i18 = 4;
        int i19 = 128;
        K k12 = this.f87229a;
        k12.L(bArr, i10 + i11);
        k12.N(i10);
        if (this.f87232d == null) {
            this.f87232d = new Inflater();
        }
        Inflater inflater = this.f87232d;
        int i20 = d0.f1720a;
        if (k12.a() > 0 && k12.j() == 120) {
            K k13 = this.f87230b;
            if (d0.G(k12, k13, inflater)) {
                k12.L(k13.f1638a, k13.f1640c);
            }
        }
        C0919a c0919a = this.f87231c;
        int i21 = 0;
        c0919a.f87236d = 0;
        c0919a.f87237e = 0;
        c0919a.f87238f = 0;
        c0919a.f87239g = 0;
        c0919a.f87240h = 0;
        c0919a.f87241i = 0;
        K k14 = c0919a.f87233a;
        k14.K(0);
        c0919a.f87235c = false;
        ArrayList arrayList = new ArrayList();
        while (k12.a() >= 3) {
            int i22 = k12.f1640c;
            int iA = k12.A();
            int iH = k12.H();
            int i23 = k12.f1639b + iH;
            if (i23 > i22) {
                k12.N(i22);
                i13 = i21;
                i12 = i19;
                k10 = k14;
                aVarA = null;
            } else {
                int[] iArr = c0919a.f87234b;
                if (iA != i19) {
                    switch (iA) {
                        case 20:
                            if (iH % 5 == 2) {
                                k12.O(2);
                                Arrays.fill(iArr, i21);
                                int i24 = iH / 5;
                                int i25 = i21;
                                while (i25 < i24) {
                                    int iA2 = k12.A();
                                    double dA = k12.A();
                                    double dA2 = k12.A() - i19;
                                    double dA3 = k12.A() - 128;
                                    iArr[iA2] = (d0.j((int) ((dA - (0.34414d * dA3)) - (dA2 * 0.71414d)), 0, 255) << 8) | (k12.A() << 24) | (d0.j((int) ((1.402d * dA2) + dA), 0, 255) << 16) | d0.j((int) ((1.772d * dA3) + dA), 0, 255);
                                    i25++;
                                    k14 = k14;
                                    i19 = i19;
                                }
                                i15 = i19;
                                k11 = k14;
                                c0919a.f87235c = true;
                            } else {
                                i15 = i19;
                                k11 = k14;
                            }
                            break;
                        case 21:
                            if (iH >= i18) {
                                k12.O(3);
                                int i26 = iH - 4;
                                if (((k12.A() & i19) != 0 ? 1 : i21) == 0) {
                                    i16 = k14.f1639b;
                                    i17 = k14.f1640c;
                                    if (i16 < i17 && i26 > 0) {
                                        int iMin = Math.min(i26, i17 - i16);
                                        k12.k(k14.f1638a, i16, iMin);
                                        k14.N(i16 + iMin);
                                    }
                                } else if (i26 >= 7 && (iD = k12.D()) >= i18) {
                                    c0919a.f87240h = k12.H();
                                    c0919a.f87241i = k12.H();
                                    k14.K(iD - i18);
                                    i26 = iH - 11;
                                    i16 = k14.f1639b;
                                    i17 = k14.f1640c;
                                    if (i16 < i17) {
                                        int iMin2 = Math.min(i26, i17 - i16);
                                        k12.k(k14.f1638a, i16, iMin2);
                                        k14.N(i16 + iMin2);
                                    }
                                }
                            }
                            i15 = i19;
                            k11 = k14;
                            break;
                        case 22:
                            if (iH >= 19) {
                                c0919a.f87236d = k12.H();
                                c0919a.f87237e = k12.H();
                                k12.O(11);
                                c0919a.f87238f = k12.H();
                                c0919a.f87239g = k12.H();
                            }
                            i15 = i19;
                            k11 = k14;
                            break;
                        default:
                            i15 = i19;
                            k11 = k14;
                            break;
                    }
                    k10 = k11;
                    i12 = i15;
                    i13 = 0;
                    aVarA = null;
                } else {
                    int i27 = i19;
                    K k15 = k14;
                    if (c0919a.f87236d == 0 || c0919a.f87237e == 0 || c0919a.f87240h == 0 || c0919a.f87241i == 0) {
                        k10 = k15;
                    } else {
                        k10 = k15;
                        int i28 = k10.f1640c;
                        if (i28 != 0 && k10.f1639b == i28 && c0919a.f87235c) {
                            k10.N(0);
                            int i29 = c0919a.f87240h * c0919a.f87241i;
                            int[] iArr2 = new int[i29];
                            int i30 = 0;
                            while (i30 < i29) {
                                int iA3 = k10.A();
                                if (iA3 != 0) {
                                    iArr2[i30] = iArr[iA3];
                                    i30++;
                                } else {
                                    int iA4 = k10.A();
                                    if (iA4 != 0) {
                                        i14 = i27;
                                        int iA5 = ((iA4 & 64) == 0 ? iA4 & 63 : ((iA4 & 63) << 8) | k10.A()) + i30;
                                        Arrays.fill(iArr2, i30, iA5, (iA4 & i14) == 0 ? iArr[0] : iArr[k10.A()]);
                                        i30 = iA5;
                                    }
                                    i27 = i14;
                                }
                                i14 = i27;
                                i27 = i14;
                            }
                            i12 = i27;
                            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iArr2, c0919a.f87240h, c0919a.f87241i, Bitmap.Config.ARGB_8888);
                            B3.a.C0012a c0012a = new B3.a.C0012a();
                            c0012a.f852b = bitmapCreateBitmap;
                            c0012a.f851a = null;
                            float f10 = c0919a.f87238f;
                            float f11 = c0919a.f87236d;
                            c0012a.f858h = f10 / f11;
                            c0012a.f859i = 0;
                            float f12 = c0919a.f87239g;
                            float f13 = c0919a.f87237e;
                            c0012a.f855e = f12 / f13;
                            c0012a.f856f = 0;
                            c0012a.f857g = 0;
                            c0012a.l = c0919a.f87240h / f11;
                            c0012a.f862m = c0919a.f87241i / f13;
                            aVarA = c0012a.a();
                        }
                        i13 = 0;
                        c0919a.f87236d = 0;
                        c0919a.f87237e = 0;
                        c0919a.f87238f = 0;
                        c0919a.f87239g = 0;
                        c0919a.f87240h = 0;
                        c0919a.f87241i = 0;
                        k10.K(0);
                        c0919a.f87235c = false;
                    }
                    i12 = i27;
                    aVarA = null;
                    i13 = 0;
                    c0919a.f87236d = 0;
                    c0919a.f87237e = 0;
                    c0919a.f87238f = 0;
                    c0919a.f87239g = 0;
                    c0919a.f87240h = 0;
                    c0919a.f87241i = 0;
                    k10.K(0);
                    c0919a.f87235c = false;
                }
                k12.N(i23);
            }
            if (aVarA != null) {
                arrayList.add(aVarA);
            }
            k14 = k10;
            i21 = i13;
            i19 = i12;
            i18 = 4;
        }
        interfaceC0997o.accept(new c(arrayList, C.TIME_UNSET, C.TIME_UNSET));
    }
}
