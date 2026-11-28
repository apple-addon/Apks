package Gc;

import Lc.g;
import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f5280a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a.InterfaceC0057a f5282c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ByteBuffer f5283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f5284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public short[] f5285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public byte[] f5286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f5287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f5288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f5289j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5290k;
    public c l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Bitmap f5291m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5292n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5293o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5294p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f5295q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f5296r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Boolean f5297s;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f5281b = new int[256];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public Bitmap.Config f5298t = Bitmap.Config.ARGB_8888;

    public e(a.InterfaceC0057a interfaceC0057a, c cVar, ByteBuffer byteBuffer, int i10) {
        this.f5282c = interfaceC0057a;
        this.l = new c();
        synchronized (this) {
            try {
                if (i10 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
                }
                int iHighestOneBit = Integer.highestOneBit(i10);
                this.f5293o = 0;
                this.l = cVar;
                this.f5290k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f5283d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f5283d.order(ByteOrder.LITTLE_ENDIAN);
                this.f5292n = false;
                Iterator it = cVar.f5269e.iterator();
                while (it.hasNext()) {
                    if (((b) it.next()).f5260g == 3) {
                        this.f5292n = true;
                        break;
                    }
                }
                this.f5294p = iHighestOneBit;
                int i11 = cVar.f5270f;
                this.f5296r = i11 / iHighestOneBit;
                int i12 = cVar.f5271g;
                this.f5295q = i12 / iHighestOneBit;
                int i13 = i11 * i12;
                g gVar = ((Vc.b) this.f5282c).f24118b;
                this.f5288i = gVar == null ? new byte[i13] : (byte[]) gVar.d(i13, byte[].class);
                a.InterfaceC0057a interfaceC0057a2 = this.f5282c;
                int i14 = this.f5296r * this.f5295q;
                g gVar2 = ((Vc.b) interfaceC0057a2).f24118b;
                this.f5289j = gVar2 == null ? new int[i14] : (int[]) gVar2.d(i14, int[].class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // Gc.a
    public final synchronized Bitmap a() {
        try {
            if (this.l.f5267c <= 0 || this.f5290k < 0) {
                if (Log.isLoggable("e", 3)) {
                    int i10 = this.l.f5267c;
                }
                this.f5293o = 1;
            }
            int i11 = this.f5293o;
            if (i11 != 1 && i11 != 2) {
                this.f5293o = 0;
                if (this.f5284e == null) {
                    g gVar = ((Vc.b) this.f5282c).f24118b;
                    this.f5284e = gVar == null ? new byte[255] : (byte[]) gVar.d(255, byte[].class);
                }
                b bVar = (b) this.l.f5269e.get(this.f5290k);
                int i12 = this.f5290k - 1;
                b bVar2 = i12 >= 0 ? (b) this.l.f5269e.get(i12) : null;
                int[] iArr = bVar.f5264k;
                if (iArr == null) {
                    iArr = this.l.f5265a;
                }
                this.f5280a = iArr;
                if (iArr == null) {
                    Log.isLoggable("e", 3);
                    this.f5293o = 1;
                    return null;
                }
                if (bVar.f5259f) {
                    System.arraycopy(iArr, 0, this.f5281b, 0, iArr.length);
                    int[] iArr2 = this.f5281b;
                    this.f5280a = iArr2;
                    iArr2[bVar.f5261h] = 0;
                    if (bVar.f5260g == 2 && this.f5290k == 0) {
                        this.f5297s = Boolean.TRUE;
                    }
                }
                return e(bVar, bVar2);
            }
            Log.isLoggable("e", 3);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final void b() {
        this.f5290k = (this.f5290k + 1) % this.l.f5267c;
    }

    public final Bitmap c() {
        Boolean bool = this.f5297s;
        Bitmap bitmapB = ((Vc.b) this.f5282c).f24117a.b(this.f5296r, this.f5295q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f5298t);
        bitmapB.setHasAlpha(true);
        return bitmapB;
    }

    public final void d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f5298t = config;
            return;
        }
        throw new IllegalArgumentException("Unsupported format: " + config + ", must be one of " + config3 + " or " + config2);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0048  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v19, types: [short] */
    /* JADX WARN: Type inference failed for: r6v21 */
    public final Bitmap e(b bVar, b bVar2) {
        byte b10;
        int i10;
        int i11;
        int i12;
        int i13;
        int[] iArr;
        int i14;
        int i15;
        short s10;
        int i16;
        Bitmap bitmap;
        int i17;
        int[] iArr2 = this.f5289j;
        a.InterfaceC0057a interfaceC0057a = this.f5282c;
        byte b11 = 0;
        if (bVar2 == null) {
            Bitmap bitmap2 = this.f5291m;
            if (bitmap2 != null) {
                ((Vc.b) interfaceC0057a).f24117a.c(bitmap2);
            }
            this.f5291m = null;
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && bVar2.f5260g == 3 && this.f5291m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (bVar2 != null && (i16 = bVar2.f5260g) > 0) {
            if (i16 == 2) {
                if (bVar.f5259f) {
                    i17 = 0;
                } else {
                    c cVar = this.l;
                    i17 = cVar.f5275k;
                    if (bVar.f5264k != null && cVar.f5274j == bVar.f5261h) {
                        i17 = 0;
                    }
                }
                int i18 = bVar2.f5257d;
                int i19 = this.f5294p;
                int i20 = i18 / i19;
                int i21 = bVar2.f5255b / i19;
                int i22 = bVar2.f5256c / i19;
                int i23 = bVar2.f5254a / i19;
                int i24 = this.f5296r;
                int i25 = (i21 * i24) + i23;
                int i26 = (i20 * i24) + i25;
                while (i25 < i26) {
                    int i27 = i25 + i22;
                    for (int i28 = i25; i28 < i27; i28++) {
                        iArr2[i28] = i17;
                    }
                    i25 += this.f5296r;
                }
            } else if (i16 == 3 && (bitmap = this.f5291m) != null) {
                int i29 = this.f5296r;
                bitmap.getPixels(iArr2, 0, i29, 0, 0, i29, this.f5295q);
            }
        }
        int[] iArr3 = iArr2;
        this.f5283d.position(bVar.f5263j);
        int i30 = bVar.f5256c * bVar.f5257d;
        byte[] bArr = this.f5288i;
        if (bArr == null || bArr.length < i30) {
            g gVar = ((Vc.b) interfaceC0057a).f24118b;
            this.f5288i = gVar == null ? new byte[i30] : (byte[]) gVar.d(i30, byte[].class);
        }
        byte[] bArr2 = this.f5288i;
        if (this.f5285f == null) {
            this.f5285f = new short[4096];
        }
        short[] sArr = this.f5285f;
        if (this.f5286g == null) {
            this.f5286g = new byte[4096];
        }
        byte[] bArr3 = this.f5286g;
        if (this.f5287h == null) {
            this.f5287h = new byte[4097];
        }
        byte[] bArr4 = this.f5287h;
        int i31 = this.f5283d.get() & 255;
        int i32 = 1;
        int i33 = 1 << i31;
        int i34 = i33 + 1;
        int i35 = i33 + 2;
        int i36 = i31 + 1;
        int i37 = (1 << i36) - 1;
        int i38 = 0;
        while (i38 < i33) {
            sArr[i38] = 0;
            bArr3[i38] = (byte) i38;
            i38++;
            i32 = i32;
        }
        int i39 = i32;
        byte[] bArr5 = this.f5284e;
        int i40 = i36;
        int i41 = 0;
        int i42 = 0;
        int i43 = 0;
        int i44 = 0;
        int i45 = 0;
        int i46 = 0;
        int i47 = 0;
        int i48 = 0;
        int i49 = i35;
        int i50 = i37;
        int i51 = -1;
        while (true) {
            if (i41 >= i30) {
                iArr3 = iArr3;
                b10 = b11;
                break;
            }
            if (i42 == 0) {
                i15 = -1;
                int i52 = this.f5283d.get() & 255;
                if (i52 > 0) {
                    ByteBuffer byteBuffer = this.f5283d;
                    byteBuffer.get(this.f5284e, 0, Math.min(i52, byteBuffer.remaining()));
                }
                if (i52 <= 0) {
                    this.f5293o = 3;
                    b10 = 0;
                    break;
                }
                i42 = i52;
                i43 = 0;
            } else {
                iArr3 = iArr3;
                sArr = sArr;
                i15 = -1;
            }
            i45 += (bArr5[i43] & 255) << i44;
            i43++;
            i42--;
            i44 += 8;
            i49 = i49;
            i40 = i40;
            i51 = i51;
            i47 = i47;
            while (true) {
                i44 = i44;
                if (i44 < i40) {
                    b11 = 0;
                    break;
                }
                int i53 = i45 & i50;
                i45 >>= i40;
                i44 -= i40;
                if (i53 == i33) {
                    i40 = i36;
                    i49 = i35;
                    i50 = i37;
                    i44 = i44;
                    i51 = i15;
                } else {
                    if (i53 == i34) {
                        b11 = 0;
                        break;
                    }
                    int i54 = i41;
                    if (i51 == i15) {
                        bArr2[i46] = bArr3[i53];
                        i46++;
                        i41 = i54 + 1;
                        i51 = i53;
                        i47 = i51;
                    } else {
                        if (i53 >= i49) {
                            bArr4[i48] = (byte) i47;
                            i48++;
                            s10 = i51;
                        } else {
                            s10 = i53;
                        }
                        while (s10 >= i33) {
                            bArr4[i48] = bArr3[s10];
                            i48++;
                            s10 = sArr[s10];
                        }
                        i47 = bArr3[s10] & 255;
                        byte b12 = (byte) i47;
                        bArr2[i46] = b12;
                        while (true) {
                            i46++;
                            i54++;
                            if (i48 <= 0) {
                                break;
                            }
                            i48--;
                            bArr2[i46] = bArr4[i48];
                        }
                        if (i49 < 4096) {
                            sArr[i49] = (short) i51;
                            bArr3[i49] = b12;
                            i49++;
                            if ((i49 & i50) == 0 && i49 < 4096) {
                                i40++;
                                i50 += i49;
                            }
                        }
                        i41 = i54;
                        i51 = i53;
                    }
                    i15 = -1;
                }
            }
        }
        Arrays.fill(bArr2, i46, i30, b10);
        if (bVar.f5258e || this.f5294p != i39) {
            int[] iArr4 = this.f5289j;
            int i55 = bVar.f5257d;
            int i56 = this.f5294p;
            int i57 = i55 / i56;
            int i58 = bVar.f5255b / i56;
            int i59 = bVar.f5256c / i56;
            int i60 = bVar.f5254a / i56;
            boolean z10 = this.f5290k == 0;
            int i61 = this.f5296r;
            int i62 = this.f5295q;
            byte[] bArr6 = this.f5288i;
            int[] iArr5 = this.f5280a;
            Boolean bool = this.f5297s;
            int i63 = 8;
            int i64 = 0;
            int i65 = 1;
            int i66 = 0;
            while (i66 < i57) {
                int[] iArr6 = iArr4;
                if (bVar.f5258e) {
                    if (i64 >= i57) {
                        i65++;
                        if (i65 == 2) {
                            i64 = 4;
                        } else if (i65 == 3) {
                            i63 = 4;
                            i64 = 2;
                        } else if (i65 == 4) {
                            i64 = 1;
                            i63 = 2;
                        }
                    }
                    i10 = i64 + i63;
                } else {
                    i10 = i64;
                    i64 = i66;
                }
                int i67 = i64 + i58;
                int i68 = i10;
                boolean z11 = i56 == 1;
                if (i67 < i62) {
                    int i69 = i67 * i61;
                    int i70 = i69 + i60;
                    boolean z12 = z11;
                    int i71 = i70 + i59;
                    int i72 = i69 + i61;
                    if (i72 < i71) {
                        i71 = i72;
                    }
                    i11 = i57;
                    int i73 = i66 * i56 * bVar.f5256c;
                    if (z12) {
                        int i74 = i70;
                        while (i74 < i71) {
                            int i75 = i74;
                            int i76 = iArr5[bArr6[i73] & 255];
                            if (i76 != 0) {
                                iArr6[i75] = i76;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i73 += i56;
                            i74 = i75 + 1;
                        }
                    } else {
                        int i77 = ((i71 - i70) * i56) + i73;
                        i12 = i56;
                        int i78 = i70;
                        while (i78 < i71) {
                            int i79 = i71;
                            int i80 = bVar.f5256c;
                            int i81 = i78;
                            int i82 = i73;
                            int i83 = 0;
                            int i84 = 0;
                            int i85 = 0;
                            int i86 = 0;
                            int i87 = 0;
                            while (true) {
                                if (i82 >= this.f5294p + i73) {
                                    i13 = i58;
                                    break;
                                }
                                byte[] bArr7 = this.f5288i;
                                i13 = i58;
                                if (i82 >= bArr7.length || i82 >= i77) {
                                    break;
                                }
                                int i88 = this.f5280a[bArr7[i82] & 255];
                                if (i88 != 0) {
                                    i83 += (i88 >> 24) & 255;
                                    i84 += (i88 >> 16) & 255;
                                    i85 += (i88 >> 8) & 255;
                                    i86 += i88 & 255;
                                    i87++;
                                }
                                i82++;
                                i58 = i13;
                            }
                            int i89 = i73 + i80;
                            int i90 = i89;
                            while (i90 < this.f5294p + i89) {
                                byte[] bArr8 = this.f5288i;
                                int i91 = i89;
                                if (i90 >= bArr8.length || i90 >= i77) {
                                    break;
                                }
                                int i92 = this.f5280a[bArr8[i90] & 255];
                                if (i92 != 0) {
                                    i83 += (i92 >> 24) & 255;
                                    i84 += (i92 >> 16) & 255;
                                    i85 += (i92 >> 8) & 255;
                                    i86 += i92 & 255;
                                    i87++;
                                }
                                i90++;
                                i89 = i91;
                            }
                            int i93 = i87 == 0 ? 0 : ((i83 / i87) << 24) | ((i84 / i87) << 16) | ((i85 / i87) << 8) | (i86 / i87);
                            if (i93 != 0) {
                                iArr6[i81] = i93;
                            } else if (z10 && bool == null) {
                                bool = Boolean.TRUE;
                            }
                            i73 += i12;
                            i78 = i81 + 1;
                            i71 = i79;
                            i58 = i13;
                        }
                    }
                    i66++;
                    iArr4 = iArr6;
                    i64 = i68;
                    i56 = i12;
                    i57 = i11;
                    i58 = i58;
                } else {
                    i11 = i57;
                }
                i12 = i56;
                i66++;
                iArr4 = iArr6;
                i64 = i68;
                i56 = i12;
                i57 = i11;
                i58 = i58;
            }
            if (this.f5297s == null) {
                this.f5297s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr7 = this.f5289j;
            int i94 = bVar.f5257d;
            int i95 = bVar.f5255b;
            int i96 = bVar.f5256c;
            int i97 = bVar.f5254a;
            byte b13 = this.f5290k == 0 ? (byte) 1 : b10;
            int i98 = this.f5296r;
            byte[] bArr9 = this.f5288i;
            int[] iArr8 = this.f5280a;
            byte b14 = -1;
            for (int i99 = b10; i99 < i94; i99++) {
                int i100 = (i99 + i95) * i98;
                int i101 = i100 + i97;
                int i102 = i101 + i96;
                int i103 = i100 + i98;
                if (i103 < i102) {
                    i102 = i103;
                }
                int i104 = bVar.f5256c * i99;
                while (i101 < i102) {
                    int[] iArr9 = iArr7;
                    byte b15 = bArr9[i104];
                    int i105 = i94;
                    int i106 = b15 & 255;
                    if (i106 != b14) {
                        int i107 = iArr8[i106];
                        if (i107 != 0) {
                            iArr9[i101] = i107;
                        } else {
                            b14 = b15;
                        }
                    }
                    i104++;
                    i101++;
                    iArr7 = iArr9;
                    i94 = i105;
                }
            }
            Boolean bool2 = this.f5297s;
            this.f5297s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || !(this.f5297s != null || b13 == 0 || b14 == -1));
        }
        if (this.f5292n && ((i14 = bVar.f5260g) == 0 || i14 == 1)) {
            if (this.f5291m == null) {
                this.f5291m = c();
            }
            Bitmap bitmap3 = this.f5291m;
            int i108 = this.f5296r;
            iArr = iArr3;
            bitmap3.setPixels(iArr, 0, i108, 0, 0, i108, this.f5295q);
        } else {
            iArr = iArr3;
        }
        Bitmap bitmapC = c();
        int i109 = this.f5296r;
        bitmapC.setPixels(iArr, 0, i109, 0, 0, i109, this.f5295q);
        return bitmapC;
    }
}
