package p414u4;

import C3.C1005x;
import C3.K;
import Uf.E;
import Z3.O;
import Z3.P;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p509z3.A;
import p509z3.B;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class i extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public a f76467n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f76468o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f76469p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public P.c f76470q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public P.a f76471r;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final P.c f76472a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final P.a f76473b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f76474c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final P.b[] f76475d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f76476e;

        public a(P.c cVar, P.a aVar, byte[] bArr, P.b[] bVarArr, int i10) {
            this.f76472a = cVar;
            this.f76473b = aVar;
            this.f76474c = bArr;
            this.f76475d = bVarArr;
            this.f76476e = i10;
        }
    }

    @Override // p414u4.h
    public final void a(long j10) {
        this.f76459g = j10;
        this.f76469p = j10 != 0;
        P.c cVar = this.f76470q;
        this.f76468o = cVar != null ? cVar.f28016e : 0;
    }

    @Override // p414u4.h
    public final long b(K k10) {
        byte b10 = k10.f1638a[0];
        if ((b10 & 1) == 1) {
            return -1L;
        }
        a aVar = this.f76467n;
        aVar.getClass();
        boolean z10 = aVar.f76475d[(b10 >> 1) & (255 >>> (8 - aVar.f76476e))].f28011a;
        P.c cVar = aVar.f76472a;
        int i10 = !z10 ? cVar.f28016e : cVar.f28017f;
        long j10 = this.f76469p ? (this.f76468o + i10) / 4 : 0;
        byte[] bArr = k10.f1638a;
        int length = bArr.length;
        int i11 = k10.f1640c + 4;
        if (length < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            k10.L(bArrCopyOf, bArrCopyOf.length);
        } else {
            k10.M(i11);
        }
        byte[] bArr2 = k10.f1638a;
        int i12 = k10.f1640c;
        bArr2[i12 - 4] = (byte) (j10 & 255);
        bArr2[i12 - 3] = (byte) ((j10 >>> 8) & 255);
        bArr2[i12 - 2] = (byte) ((j10 >>> 16) & 255);
        bArr2[i12 - 1] = (byte) ((j10 >>> 24) & 255);
        this.f76469p = true;
        this.f76468o = i10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0373 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x0376  */
    @Override // p414u4.h
    public final boolean c(K k10, long j10, h.a aVar) throws IOException {
        a aVar2;
        int i10;
        if (this.f76467n != null) {
            aVar.f76465a.getClass();
            return false;
        }
        P.c cVar = this.f76470q;
        int i11 = 1;
        int i12 = 4;
        if (cVar != null) {
            P.a aVar3 = this.f76471r;
            if (aVar3 == null) {
                this.f76471r = P.c(k10, true, true);
            } else {
                int i13 = k10.f1640c;
                byte[] bArr = new byte[i13];
                System.arraycopy(k10.f1638a, 0, bArr, 0, i13);
                int i14 = 5;
                P.d(5, k10, false);
                int iA = k10.A() + 1;
                O o10 = new O(k10.f1638a);
                int i15 = 8;
                o10.c(k10.f1639b * 8);
                int i16 = 0;
                while (true) {
                    int i17 = 2;
                    int i18 = 16;
                    if (i16 < iA) {
                        int i19 = i15;
                        if (o10.b(24) != 5653314) {
                            throw B.a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((o10.f28008c * 8) + o10.f28009d));
                        }
                        int iB = o10.b(16);
                        int iB2 = o10.b(24);
                        if (o10.a()) {
                            o10.c(5);
                            for (int iB3 = 0; iB3 < iB2; iB3 += o10.b(P.a(iB2 - iB3))) {
                            }
                        } else {
                            boolean zA = o10.a();
                            for (int i20 = 0; i20 < iB2; i20++) {
                                if (!zA) {
                                    o10.c(5);
                                } else if (o10.a()) {
                                    o10.c(5);
                                }
                            }
                        }
                        int iB4 = o10.b(4);
                        if (iB4 > 2) {
                            throw B.a(null, "lookup type greater than 2 not decodable: " + iB4);
                        }
                        if (iB4 == 1 || iB4 == 2) {
                            o10.c(32);
                            o10.c(32);
                            int iB5 = o10.b(4) + 1;
                            o10.c(1);
                            o10.c((int) ((iB4 == 1 ? iB != 0 ? (long) Math.floor(Math.pow(iB2, 1.0d / ((double) iB))) : 0L : ((long) iB) * ((long) iB2)) * ((long) iB5)));
                        }
                        i16++;
                        i15 = i19;
                    } else {
                        int i21 = i15;
                        int i22 = 6;
                        int iB6 = o10.b(6) + 1;
                        for (int i23 = 0; i23 < iB6; i23++) {
                            if (o10.b(16) != 0) {
                                throw B.a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int iB7 = o10.b(6) + 1;
                        int i24 = 0;
                        while (true) {
                            int i25 = 3;
                            if (i24 >= iB7) {
                                int i26 = i11;
                                int iB8 = o10.b(i22) + 1;
                                int i27 = 0;
                                while (i27 < iB8) {
                                    if (o10.b(16) > 2) {
                                        throw B.a(null, "residueType greater than 2 is not decodable");
                                    }
                                    o10.c(24);
                                    o10.c(24);
                                    o10.c(24);
                                    int iB9 = o10.b(i22) + 1;
                                    int i28 = 8;
                                    o10.c(8);
                                    int[] iArr = new int[iB9];
                                    for (int i29 = 0; i29 < iB9; i29++) {
                                        iArr[i29] = ((o10.a() ? o10.b(5) : 0) * 8) + o10.b(3);
                                    }
                                    int i30 = 0;
                                    while (i30 < iB9) {
                                        int i31 = 0;
                                        while (i31 < i28) {
                                            if ((iArr[i30] & (i26 << i31)) != 0) {
                                                o10.c(i28);
                                            }
                                            i31++;
                                            i28 = 8;
                                        }
                                        i30++;
                                        i28 = 8;
                                    }
                                    i27++;
                                    i22 = 6;
                                }
                                int iB10 = o10.b(i22) + 1;
                                int i32 = 0;
                                while (i32 < iB10) {
                                    int iB11 = o10.b(16);
                                    if (iB11 != 0) {
                                        C1005x.d("mapping type other than 0 not supported: " + iB11);
                                    } else {
                                        int iB12 = o10.a() ? o10.b(4) + 1 : i26;
                                        boolean zA2 = o10.a();
                                        int i33 = cVar.f28012a;
                                        if (zA2) {
                                            int iB13 = o10.b(8) + 1;
                                            for (int i34 = 0; i34 < iB13; i34++) {
                                                int i35 = i33 - 1;
                                                o10.c(P.a(i35));
                                                o10.c(P.a(i35));
                                            }
                                        }
                                        if (o10.b(2) != 0) {
                                            throw B.a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (iB12 > i26) {
                                            for (int i36 = 0; i36 < i33; i36++) {
                                                o10.c(4);
                                            }
                                        }
                                        for (int i37 = 0; i37 < iB12; i37++) {
                                            o10.c(8);
                                            o10.c(8);
                                            o10.c(8);
                                        }
                                    }
                                    i32++;
                                    i26 = 1;
                                }
                                int iB14 = o10.b(6);
                                int i38 = iB14 + 1;
                                P.b[] bVarArr = new P.b[i38];
                                for (int i39 = 0; i39 < i38; i39++) {
                                    boolean zA3 = o10.a();
                                    o10.b(16);
                                    o10.b(16);
                                    o10.b(8);
                                    bVarArr[i39] = new P.b(zA3);
                                }
                                if (!o10.a()) {
                                    throw B.a(null, "framing bit after modes not set as expected");
                                }
                                aVar2 = new a(cVar, aVar3, bArr, bVarArr, P.a(iB14));
                                break;
                            }
                            int iB15 = o10.b(i18);
                            if (iB15 == 0) {
                                int i40 = i21;
                                i10 = i11;
                                o10.c(i40);
                                o10.c(16);
                                o10.c(16);
                                o10.c(6);
                                o10.c(i40);
                                int iB16 = o10.b(4) + 1;
                                int i41 = 0;
                                while (i41 < iB16) {
                                    o10.c(i40);
                                    i41++;
                                    i40 = 8;
                                }
                            } else {
                                if (iB15 != i11) {
                                    throw B.a(null, "floor type greater than 1 not decodable: " + iB15);
                                }
                                int iB17 = o10.b(i14);
                                i10 = i11;
                                int[] iArr2 = new int[iB17];
                                int i42 = -1;
                                for (int i43 = 0; i43 < iB17; i43++) {
                                    int iB18 = o10.b(i12);
                                    iArr2[i43] = iB18;
                                    if (iB18 > i42) {
                                        i42 = iB18;
                                    }
                                }
                                int i44 = i42 + 1;
                                int[] iArr3 = new int[i44];
                                int i45 = 0;
                                while (i45 < i44) {
                                    iArr3[i45] = o10.b(i25) + 1;
                                    int iB19 = o10.b(i17);
                                    int i46 = i21;
                                    if (iB19 > 0) {
                                        o10.c(i46);
                                    }
                                    int i47 = 0;
                                    while (i47 < (i10 << iB19)) {
                                        o10.c(i46);
                                        i47++;
                                        i46 = 8;
                                    }
                                    i45++;
                                    i21 = 8;
                                    i17 = 2;
                                    i25 = 3;
                                }
                                o10.c(i17);
                                int iB20 = o10.b(4);
                                int i48 = 0;
                                int i49 = 0;
                                for (int i50 = 0; i50 < iB17; i50++) {
                                    i48 += iArr3[iArr2[i50]];
                                    while (i49 < i48) {
                                        o10.c(iB20);
                                        i49++;
                                    }
                                }
                            }
                            i24++;
                            i11 = i10;
                            i21 = 8;
                            i22 = 6;
                            i17 = 2;
                            i12 = 4;
                            i18 = 16;
                            i14 = 5;
                        }
                    }
                }
            }
            this.f76467n = aVar2;
            if (aVar2 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            P.c cVar2 = aVar2.f76472a;
            arrayList.add(cVar2.f28018g);
            arrayList.add(aVar2.f76474c);
            z zVarB = P.b(E.A(aVar2.f76473b.f28010a));
            r.a aVar4 = new r.a();
            aVar4.f86958m = A.n("audio/ogg");
            aVar4.f86959n = A.n(MimeTypes.AUDIO_VORBIS);
            aVar4.f86954h = cVar2.f28015d;
            aVar4.f86955i = cVar2.f28014c;
            aVar4.f86931F = cVar2.f28012a;
            aVar4.f86932G = cVar2.f28013b;
            aVar4.f86962q = arrayList;
            aVar4.f86957k = zVarB;
            aVar.f76465a = new r(aVar4);
            return true;
        }
        P.d(1, k10, false);
        k10.s();
        int iA2 = k10.A();
        int iS = k10.s();
        int iO = k10.o();
        int i51 = iO <= 0 ? -1 : iO;
        int iO2 = k10.o();
        int i52 = iO2 <= 0 ? -1 : iO2;
        k10.o();
        int iA3 = k10.A();
        int iPow = (int) Math.pow(2.0d, iA3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iA3 & 240) >> 4);
        k10.A();
        this.f76470q = new P.c(iA2, iS, i51, i52, iPow, iPow2, Arrays.copyOf(k10.f1638a, k10.f1640c));
        aVar2 = null;
        this.f76467n = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        P.c cVar3 = aVar2.f76472a;
        arrayList2.add(cVar3.f28018g);
        arrayList2.add(aVar2.f76474c);
        z zVarB2 = P.b(E.A(aVar2.f76473b.f28010a));
        r.a aVar5 = new r.a();
        aVar5.f86958m = A.n("audio/ogg");
        aVar5.f86959n = A.n(MimeTypes.AUDIO_VORBIS);
        aVar5.f86954h = cVar3.f28015d;
        aVar5.f86955i = cVar3.f28014c;
        aVar5.f86931F = cVar3.f28012a;
        aVar5.f86932G = cVar3.f28013b;
        aVar5.f86962q = arrayList2;
        aVar5.f86957k = zVarB2;
        aVar.f76465a = new r(aVar5);
        return true;
    }

    @Override // p414u4.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f76467n = null;
            this.f76470q = null;
            this.f76471r = null;
        }
        this.f76468o = 0;
        this.f76469p = false;
    }
}
