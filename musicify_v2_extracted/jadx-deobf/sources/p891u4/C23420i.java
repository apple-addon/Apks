package p891u4;

import com.google.android.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import p047C3.C0497K;
import p047C3.C0550x;
import p434Uf.AbstractC6765E;
import p521Z3.C8185O;
import p521Z3.C8186P;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: u4.i */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23420i extends AbstractC23419h {

    /* JADX INFO: renamed from: n */
    public a f78215n;

    /* JADX INFO: renamed from: o */
    public int f78216o;

    /* JADX INFO: renamed from: p */
    public boolean f78217p;

    /* JADX INFO: renamed from: q */
    public C8186P.c f78218q;

    /* JADX INFO: renamed from: r */
    public C8186P.a f78219r;

    /* JADX INFO: renamed from: u4.i$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final C8186P.c f78220a;

        /* JADX INFO: renamed from: b */
        public final C8186P.a f78221b;

        /* JADX INFO: renamed from: c */
        public final byte[] f78222c;

        /* JADX INFO: renamed from: d */
        public final C8186P.b[] f78223d;

        /* JADX INFO: renamed from: e */
        public final int f78224e;

        public a(C8186P.c cVar, C8186P.a aVar, byte[] bArr, C8186P.b[] bVarArr, int i10) {
            this.f78220a = cVar;
            this.f78221b = aVar;
            this.f78222c = bArr;
            this.f78223d = bVarArr;
            this.f78224e = i10;
        }
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: a */
    public final void mo29712a(long j10) {
        this.f78206g = j10;
        this.f78217p = j10 != 0;
        C8186P.c cVar = this.f78218q;
        this.f78216o = cVar != null ? cVar.f28412e : 0;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: b */
    public final long mo29703b(C0497K c0497k) {
        byte b10 = c0497k.f1631a[0];
        if ((b10 & 1) == 1) {
            return -1L;
        }
        a aVar = this.f78215n;
        aVar.getClass();
        boolean z10 = aVar.f78223d[(b10 >> 1) & (255 >>> (8 - aVar.f78224e))].f28407a;
        C8186P.c cVar = aVar.f78220a;
        int i10 = !z10 ? cVar.f28412e : cVar.f28413f;
        long j10 = this.f78217p ? (this.f78216o + i10) / 4 : 0;
        byte[] bArr = c0497k.f1631a;
        int length = bArr.length;
        int i11 = c0497k.f1633c + 4;
        if (length < i11) {
            byte[] bArrCopyOf = Arrays.copyOf(bArr, i11);
            c0497k.m881L(bArrCopyOf, bArrCopyOf.length);
        } else {
            c0497k.m882M(i11);
        }
        byte[] bArr2 = c0497k.f1631a;
        int i12 = c0497k.f1633c;
        bArr2[i12 - 4] = (byte) (j10 & 255);
        bArr2[i12 - 3] = (byte) ((j10 >>> 8) & 255);
        bArr2[i12 - 2] = (byte) ((j10 >>> 16) & 255);
        bArr2[i12 - 1] = (byte) ((j10 >>> 24) & 255);
        this.f78217p = true;
        this.f78216o = i10;
        return j10;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0373 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:156:0x0376  */
    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: c */
    public final boolean mo29704c(C0497K c0497k, long j10, AbstractC23419h.a aVar) throws IOException {
        a aVar2;
        int i10;
        if (this.f78215n != null) {
            aVar.f78213a.getClass();
            return false;
        }
        C8186P.c cVar = this.f78218q;
        int i11 = 1;
        int i12 = 4;
        if (cVar != null) {
            C8186P.a aVar3 = this.f78219r;
            if (aVar3 == null) {
                this.f78219r = C8186P.m10706c(c0497k, true, true);
            } else {
                int i13 = c0497k.f1633c;
                byte[] bArr = new byte[i13];
                System.arraycopy(c0497k.f1631a, 0, bArr, 0, i13);
                int i14 = 5;
                C8186P.m10707d(5, c0497k, false);
                int iM870A = c0497k.m870A() + 1;
                C8185O c8185o = new C8185O(c0497k.f1631a);
                int i15 = 8;
                c8185o.m10703c(c0497k.f1632b * 8);
                int i16 = 0;
                while (true) {
                    int i17 = 2;
                    int i18 = 16;
                    if (i16 < iM870A) {
                        int i19 = i15;
                        if (c8185o.m10702b(24) != 5653314) {
                            throw C25701B.m32071a(null, "expected code book to start with [0x56, 0x43, 0x42] at " + ((c8185o.f28404c * 8) + c8185o.f28405d));
                        }
                        int iM10702b = c8185o.m10702b(16);
                        int iM10702b2 = c8185o.m10702b(24);
                        if (c8185o.m10701a()) {
                            c8185o.m10703c(5);
                            for (int iM10702b3 = 0; iM10702b3 < iM10702b2; iM10702b3 += c8185o.m10702b(C8186P.m10704a(iM10702b2 - iM10702b3))) {
                            }
                        } else {
                            boolean zM10701a = c8185o.m10701a();
                            for (int i20 = 0; i20 < iM10702b2; i20++) {
                                if (!zM10701a) {
                                    c8185o.m10703c(5);
                                } else if (c8185o.m10701a()) {
                                    c8185o.m10703c(5);
                                }
                            }
                        }
                        int iM10702b4 = c8185o.m10702b(4);
                        if (iM10702b4 > 2) {
                            throw C25701B.m32071a(null, "lookup type greater than 2 not decodable: " + iM10702b4);
                        }
                        if (iM10702b4 == 1 || iM10702b4 == 2) {
                            c8185o.m10703c(32);
                            c8185o.m10703c(32);
                            int iM10702b5 = c8185o.m10702b(4) + 1;
                            c8185o.m10703c(1);
                            c8185o.m10703c((int) ((iM10702b4 == 1 ? iM10702b != 0 ? (long) Math.floor(Math.pow(iM10702b2, 1.0d / ((double) iM10702b))) : 0L : ((long) iM10702b) * ((long) iM10702b2)) * ((long) iM10702b5)));
                        }
                        i16++;
                        i15 = i19;
                    } else {
                        int i21 = i15;
                        int i22 = 6;
                        int iM10702b6 = c8185o.m10702b(6) + 1;
                        for (int i23 = 0; i23 < iM10702b6; i23++) {
                            if (c8185o.m10702b(16) != 0) {
                                throw C25701B.m32071a(null, "placeholder of time domain transforms not zeroed out");
                            }
                        }
                        int iM10702b7 = c8185o.m10702b(6) + 1;
                        int i24 = 0;
                        while (true) {
                            int i25 = 3;
                            if (i24 >= iM10702b7) {
                                int i26 = i11;
                                int iM10702b8 = c8185o.m10702b(i22) + 1;
                                int i27 = 0;
                                while (i27 < iM10702b8) {
                                    if (c8185o.m10702b(16) > 2) {
                                        throw C25701B.m32071a(null, "residueType greater than 2 is not decodable");
                                    }
                                    c8185o.m10703c(24);
                                    c8185o.m10703c(24);
                                    c8185o.m10703c(24);
                                    int iM10702b9 = c8185o.m10702b(i22) + 1;
                                    int i28 = 8;
                                    c8185o.m10703c(8);
                                    int[] iArr = new int[iM10702b9];
                                    for (int i29 = 0; i29 < iM10702b9; i29++) {
                                        iArr[i29] = ((c8185o.m10701a() ? c8185o.m10702b(5) : 0) * 8) + c8185o.m10702b(3);
                                    }
                                    int i30 = 0;
                                    while (i30 < iM10702b9) {
                                        int i31 = 0;
                                        while (i31 < i28) {
                                            if ((iArr[i30] & (i26 << i31)) != 0) {
                                                c8185o.m10703c(i28);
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
                                int iM10702b10 = c8185o.m10702b(i22) + 1;
                                int i32 = 0;
                                while (i32 < iM10702b10) {
                                    int iM10702b11 = c8185o.m10702b(16);
                                    if (iM10702b11 != 0) {
                                        C0550x.m1059d("mapping type other than 0 not supported: " + iM10702b11);
                                    } else {
                                        int iM10702b12 = c8185o.m10701a() ? c8185o.m10702b(4) + 1 : i26;
                                        boolean zM10701a2 = c8185o.m10701a();
                                        int i33 = cVar.f28408a;
                                        if (zM10701a2) {
                                            int iM10702b13 = c8185o.m10702b(8) + 1;
                                            for (int i34 = 0; i34 < iM10702b13; i34++) {
                                                int i35 = i33 - 1;
                                                c8185o.m10703c(C8186P.m10704a(i35));
                                                c8185o.m10703c(C8186P.m10704a(i35));
                                            }
                                        }
                                        if (c8185o.m10702b(2) != 0) {
                                            throw C25701B.m32071a(null, "to reserved bits must be zero after mapping coupling steps");
                                        }
                                        if (iM10702b12 > i26) {
                                            for (int i36 = 0; i36 < i33; i36++) {
                                                c8185o.m10703c(4);
                                            }
                                        }
                                        for (int i37 = 0; i37 < iM10702b12; i37++) {
                                            c8185o.m10703c(8);
                                            c8185o.m10703c(8);
                                            c8185o.m10703c(8);
                                        }
                                    }
                                    i32++;
                                    i26 = 1;
                                }
                                int iM10702b14 = c8185o.m10702b(6);
                                int i38 = iM10702b14 + 1;
                                C8186P.b[] bVarArr = new C8186P.b[i38];
                                for (int i39 = 0; i39 < i38; i39++) {
                                    boolean zM10701a3 = c8185o.m10701a();
                                    c8185o.m10702b(16);
                                    c8185o.m10702b(16);
                                    c8185o.m10702b(8);
                                    bVarArr[i39] = new C8186P.b(zM10701a3);
                                }
                                if (!c8185o.m10701a()) {
                                    throw C25701B.m32071a(null, "framing bit after modes not set as expected");
                                }
                                aVar2 = new a(cVar, aVar3, bArr, bVarArr, C8186P.m10704a(iM10702b14));
                                break;
                            }
                            int iM10702b15 = c8185o.m10702b(i18);
                            if (iM10702b15 == 0) {
                                int i40 = i21;
                                i10 = i11;
                                c8185o.m10703c(i40);
                                c8185o.m10703c(16);
                                c8185o.m10703c(16);
                                c8185o.m10703c(6);
                                c8185o.m10703c(i40);
                                int iM10702b16 = c8185o.m10702b(4) + 1;
                                int i41 = 0;
                                while (i41 < iM10702b16) {
                                    c8185o.m10703c(i40);
                                    i41++;
                                    i40 = 8;
                                }
                            } else {
                                if (iM10702b15 != i11) {
                                    throw C25701B.m32071a(null, "floor type greater than 1 not decodable: " + iM10702b15);
                                }
                                int iM10702b17 = c8185o.m10702b(i14);
                                i10 = i11;
                                int[] iArr2 = new int[iM10702b17];
                                int i42 = -1;
                                for (int i43 = 0; i43 < iM10702b17; i43++) {
                                    int iM10702b18 = c8185o.m10702b(i12);
                                    iArr2[i43] = iM10702b18;
                                    if (iM10702b18 > i42) {
                                        i42 = iM10702b18;
                                    }
                                }
                                int i44 = i42 + 1;
                                int[] iArr3 = new int[i44];
                                int i45 = 0;
                                while (i45 < i44) {
                                    iArr3[i45] = c8185o.m10702b(i25) + 1;
                                    int iM10702b19 = c8185o.m10702b(i17);
                                    int i46 = i21;
                                    if (iM10702b19 > 0) {
                                        c8185o.m10703c(i46);
                                    }
                                    int i47 = 0;
                                    while (i47 < (i10 << iM10702b19)) {
                                        c8185o.m10703c(i46);
                                        i47++;
                                        i46 = 8;
                                    }
                                    i45++;
                                    i21 = 8;
                                    i17 = 2;
                                    i25 = 3;
                                }
                                c8185o.m10703c(i17);
                                int iM10702b20 = c8185o.m10702b(4);
                                int i48 = 0;
                                int i49 = 0;
                                for (int i50 = 0; i50 < iM10702b17; i50++) {
                                    i48 += iArr3[iArr2[i50]];
                                    while (i49 < i48) {
                                        c8185o.m10703c(iM10702b20);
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
            this.f78215n = aVar2;
            if (aVar2 == null) {
                return true;
            }
            ArrayList arrayList = new ArrayList();
            C8186P.c cVar2 = aVar2.f78220a;
            arrayList.add(cVar2.f28414g);
            arrayList.add(aVar2.f78222c);
            C25747z c25747zM10705b = C8186P.m10705b(AbstractC6765E.m9117A(aVar2.f78221b.f28406a));
            C25739r.a aVar4 = new C25739r.a();
            aVar4.f88892m = C25700A.m32069n("audio/ogg");
            aVar4.f88893n = C25700A.m32069n(MimeTypes.AUDIO_VORBIS);
            aVar4.f88887h = cVar2.f28411d;
            aVar4.f88888i = cVar2.f28410c;
            aVar4.f88864F = cVar2.f28408a;
            aVar4.f88865G = cVar2.f28409b;
            aVar4.f88896q = arrayList;
            aVar4.f88890k = c25747zM10705b;
            aVar.f78213a = new C25739r(aVar4);
            return true;
        }
        C8186P.m10707d(1, c0497k, false);
        c0497k.m900s();
        int iM870A2 = c0497k.m870A();
        int iM900s = c0497k.m900s();
        int iM896o = c0497k.m896o();
        int i51 = iM896o <= 0 ? -1 : iM896o;
        int iM896o2 = c0497k.m896o();
        int i52 = iM896o2 <= 0 ? -1 : iM896o2;
        c0497k.m896o();
        int iM870A3 = c0497k.m870A();
        int iPow = (int) Math.pow(2.0d, iM870A3 & 15);
        int iPow2 = (int) Math.pow(2.0d, (iM870A3 & 240) >> 4);
        c0497k.m870A();
        this.f78218q = new C8186P.c(iM870A2, iM900s, i51, i52, iPow, iPow2, Arrays.copyOf(c0497k.f1631a, c0497k.f1633c));
        aVar2 = null;
        this.f78215n = aVar2;
        if (aVar2 == null) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        C8186P.c cVar3 = aVar2.f78220a;
        arrayList2.add(cVar3.f28414g);
        arrayList2.add(aVar2.f78222c);
        C25747z c25747zM10705b2 = C8186P.m10705b(AbstractC6765E.m9117A(aVar2.f78221b.f28406a));
        C25739r.a aVar5 = new C25739r.a();
        aVar5.f88892m = C25700A.m32069n("audio/ogg");
        aVar5.f88893n = C25700A.m32069n(MimeTypes.AUDIO_VORBIS);
        aVar5.f88887h = cVar3.f28411d;
        aVar5.f88888i = cVar3.f28410c;
        aVar5.f88864F = cVar3.f28408a;
        aVar5.f88865G = cVar3.f28409b;
        aVar5.f88896q = arrayList2;
        aVar5.f88890k = c25747zM10705b2;
        aVar.f78213a = new C25739r(aVar5);
        return true;
    }

    @Override // p891u4.AbstractC23419h
    /* JADX INFO: renamed from: d */
    public final void mo29705d(boolean z10) {
        super.mo29705d(z10);
        if (z10) {
            this.f78215n = null;
            this.f78218q = null;
            this.f78219r = null;
        }
        this.f78216o = 0;
        this.f78217p = false;
    }
}
