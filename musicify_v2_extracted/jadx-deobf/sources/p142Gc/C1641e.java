package p142Gc;

import android.graphics.Bitmap;
import android.util.Log;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Iterator;
import p245Lc.C3498g;
import p450Vc.C7174b;

/* JADX INFO: renamed from: Gc.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1641e implements InterfaceC1637a {

    /* JADX INFO: renamed from: a */
    public int[] f5318a;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1637a.a f5320c;

    /* JADX INFO: renamed from: d */
    public ByteBuffer f5321d;

    /* JADX INFO: renamed from: e */
    public byte[] f5322e;

    /* JADX INFO: renamed from: f */
    public short[] f5323f;

    /* JADX INFO: renamed from: g */
    public byte[] f5324g;

    /* JADX INFO: renamed from: h */
    public byte[] f5325h;

    /* JADX INFO: renamed from: i */
    public byte[] f5326i;

    /* JADX INFO: renamed from: j */
    public final int[] f5327j;

    /* JADX INFO: renamed from: k */
    public int f5328k;

    /* JADX INFO: renamed from: l */
    public C1639c f5329l;

    /* JADX INFO: renamed from: m */
    public Bitmap f5330m;

    /* JADX INFO: renamed from: n */
    public final boolean f5331n;

    /* JADX INFO: renamed from: o */
    public int f5332o;

    /* JADX INFO: renamed from: p */
    public final int f5333p;

    /* JADX INFO: renamed from: q */
    public final int f5334q;

    /* JADX INFO: renamed from: r */
    public final int f5335r;

    /* JADX INFO: renamed from: s */
    public Boolean f5336s;

    /* JADX INFO: renamed from: b */
    public final int[] f5319b = new int[256];

    /* JADX INFO: renamed from: t */
    public Bitmap.Config f5337t = Bitmap.Config.ARGB_8888;

    public C1641e(InterfaceC1637a.a aVar, C1639c c1639c, ByteBuffer byteBuffer, int i10) {
        this.f5320c = aVar;
        this.f5329l = new C1639c();
        synchronized (this) {
            try {
                if (i10 <= 0) {
                    throw new IllegalArgumentException("Sample size must be >=0, not: " + i10);
                }
                int iHighestOneBit = Integer.highestOneBit(i10);
                this.f5332o = 0;
                this.f5329l = c1639c;
                this.f5328k = -1;
                ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
                this.f5321d = byteBufferAsReadOnlyBuffer;
                byteBufferAsReadOnlyBuffer.position(0);
                this.f5321d.order(ByteOrder.LITTLE_ENDIAN);
                this.f5331n = false;
                Iterator it = c1639c.f5307e.iterator();
                while (it.hasNext()) {
                    if (((C1638b) it.next()).f5298g == 3) {
                        this.f5331n = true;
                        break;
                    }
                }
                this.f5333p = iHighestOneBit;
                int i11 = c1639c.f5308f;
                this.f5335r = i11 / iHighestOneBit;
                int i12 = c1639c.f5309g;
                this.f5334q = i12 / iHighestOneBit;
                int i13 = i11 * i12;
                C3498g c3498g = ((C7174b) this.f5320c).f24436b;
                this.f5326i = c3498g == null ? new byte[i13] : (byte[]) c3498g.m5425d(i13, byte[].class);
                InterfaceC1637a.a aVar2 = this.f5320c;
                int i14 = this.f5335r * this.f5334q;
                C3498g c3498g2 = ((C7174b) aVar2).f24436b;
                this.f5327j = c3498g2 == null ? new int[i14] : (int[]) c3498g2.m5425d(i14, int[].class);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p142Gc.InterfaceC1637a
    /* JADX INFO: renamed from: a */
    public final synchronized Bitmap mo2742a() {
        try {
            if (this.f5329l.f5305c <= 0 || this.f5328k < 0) {
                if (Log.isLoggable("e", 3)) {
                    int i10 = this.f5329l.f5305c;
                }
                this.f5332o = 1;
            }
            int i11 = this.f5332o;
            if (i11 != 1 && i11 != 2) {
                this.f5332o = 0;
                if (this.f5322e == null) {
                    C3498g c3498g = ((C7174b) this.f5320c).f24436b;
                    this.f5322e = c3498g == null ? new byte[255] : (byte[]) c3498g.m5425d(255, byte[].class);
                }
                C1638b c1638b = (C1638b) this.f5329l.f5307e.get(this.f5328k);
                int i12 = this.f5328k - 1;
                C1638b c1638b2 = i12 >= 0 ? (C1638b) this.f5329l.f5307e.get(i12) : null;
                int[] iArr = c1638b.f5302k;
                if (iArr == null) {
                    iArr = this.f5329l.f5303a;
                }
                this.f5318a = iArr;
                if (iArr == null) {
                    Log.isLoggable("e", 3);
                    this.f5332o = 1;
                    return null;
                }
                if (c1638b.f5297f) {
                    System.arraycopy(iArr, 0, this.f5319b, 0, iArr.length);
                    int[] iArr2 = this.f5319b;
                    this.f5318a = iArr2;
                    iArr2[c1638b.f5299h] = 0;
                    if (c1638b.f5298g == 2 && this.f5328k == 0) {
                        this.f5336s = Boolean.TRUE;
                    }
                }
                return m2752e(c1638b, c1638b2);
            }
            Log.isLoggable("e", 3);
            return null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m2749b() {
        this.f5328k = (this.f5328k + 1) % this.f5329l.f5305c;
    }

    /* JADX INFO: renamed from: c */
    public final Bitmap m2750c() {
        Boolean bool = this.f5336s;
        Bitmap bitmapMo5415b = ((C7174b) this.f5320c).f24435a.mo5415b(this.f5335r, this.f5334q, (bool == null || bool.booleanValue()) ? Bitmap.Config.ARGB_8888 : this.f5337t);
        bitmapMo5415b.setHasAlpha(true);
        return bitmapMo5415b;
    }

    /* JADX INFO: renamed from: d */
    public final void m2751d(Bitmap.Config config) {
        Bitmap.Config config2;
        Bitmap.Config config3 = Bitmap.Config.ARGB_8888;
        if (config == config3 || config == (config2 = Bitmap.Config.RGB_565)) {
            this.f5337t = config;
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
    /* JADX INFO: renamed from: e */
    public final Bitmap m2752e(C1638b c1638b, C1638b c1638b2) {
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
        int[] iArr2 = this.f5327j;
        InterfaceC1637a.a aVar = this.f5320c;
        byte b11 = 0;
        if (c1638b2 == null) {
            Bitmap bitmap2 = this.f5330m;
            if (bitmap2 != null) {
                ((C7174b) aVar).f24435a.mo5416c(bitmap2);
            }
            this.f5330m = null;
            Arrays.fill(iArr2, 0);
        }
        if (c1638b2 != null && c1638b2.f5298g == 3 && this.f5330m == null) {
            Arrays.fill(iArr2, 0);
        }
        if (c1638b2 != null && (i16 = c1638b2.f5298g) > 0) {
            if (i16 == 2) {
                if (c1638b.f5297f) {
                    i17 = 0;
                } else {
                    C1639c c1639c = this.f5329l;
                    i17 = c1639c.f5313k;
                    if (c1638b.f5302k != null && c1639c.f5312j == c1638b.f5299h) {
                        i17 = 0;
                    }
                }
                int i18 = c1638b2.f5295d;
                int i19 = this.f5333p;
                int i20 = i18 / i19;
                int i21 = c1638b2.f5293b / i19;
                int i22 = c1638b2.f5294c / i19;
                int i23 = c1638b2.f5292a / i19;
                int i24 = this.f5335r;
                int i25 = (i21 * i24) + i23;
                int i26 = (i20 * i24) + i25;
                while (i25 < i26) {
                    int i27 = i25 + i22;
                    for (int i28 = i25; i28 < i27; i28++) {
                        iArr2[i28] = i17;
                    }
                    i25 += this.f5335r;
                }
            } else if (i16 == 3 && (bitmap = this.f5330m) != null) {
                int i29 = this.f5335r;
                bitmap.getPixels(iArr2, 0, i29, 0, 0, i29, this.f5334q);
            }
        }
        int[] iArr3 = iArr2;
        this.f5321d.position(c1638b.f5301j);
        int i30 = c1638b.f5294c * c1638b.f5295d;
        byte[] bArr = this.f5326i;
        if (bArr == null || bArr.length < i30) {
            C3498g c3498g = ((C7174b) aVar).f24436b;
            this.f5326i = c3498g == null ? new byte[i30] : (byte[]) c3498g.m5425d(i30, byte[].class);
        }
        byte[] bArr2 = this.f5326i;
        if (this.f5323f == null) {
            this.f5323f = new short[4096];
        }
        short[] sArr = this.f5323f;
        if (this.f5324g == null) {
            this.f5324g = new byte[4096];
        }
        byte[] bArr3 = this.f5324g;
        if (this.f5325h == null) {
            this.f5325h = new byte[4097];
        }
        byte[] bArr4 = this.f5325h;
        int i31 = this.f5321d.get() & 255;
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
        byte[] bArr5 = this.f5322e;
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
                int i52 = this.f5321d.get() & 255;
                if (i52 > 0) {
                    ByteBuffer byteBuffer = this.f5321d;
                    byteBuffer.get(this.f5322e, 0, Math.min(i52, byteBuffer.remaining()));
                }
                if (i52 <= 0) {
                    this.f5332o = 3;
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
        if (c1638b.f5296e || this.f5333p != i39) {
            int[] iArr4 = this.f5327j;
            int i55 = c1638b.f5295d;
            int i56 = this.f5333p;
            int i57 = i55 / i56;
            int i58 = c1638b.f5293b / i56;
            int i59 = c1638b.f5294c / i56;
            int i60 = c1638b.f5292a / i56;
            boolean z10 = this.f5328k == 0;
            int i61 = this.f5335r;
            int i62 = this.f5334q;
            byte[] bArr6 = this.f5326i;
            int[] iArr5 = this.f5318a;
            Boolean bool = this.f5336s;
            int i63 = 8;
            int i64 = 0;
            int i65 = 1;
            int i66 = 0;
            while (i66 < i57) {
                int[] iArr6 = iArr4;
                if (c1638b.f5296e) {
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
                    int i73 = i66 * i56 * c1638b.f5294c;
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
                            int i80 = c1638b.f5294c;
                            int i81 = i78;
                            int i82 = i73;
                            int i83 = 0;
                            int i84 = 0;
                            int i85 = 0;
                            int i86 = 0;
                            int i87 = 0;
                            while (true) {
                                if (i82 >= this.f5333p + i73) {
                                    i13 = i58;
                                    break;
                                }
                                byte[] bArr7 = this.f5326i;
                                i13 = i58;
                                if (i82 >= bArr7.length || i82 >= i77) {
                                    break;
                                }
                                int i88 = this.f5318a[bArr7[i82] & 255];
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
                            while (i90 < this.f5333p + i89) {
                                byte[] bArr8 = this.f5326i;
                                int i91 = i89;
                                if (i90 >= bArr8.length || i90 >= i77) {
                                    break;
                                }
                                int i92 = this.f5318a[bArr8[i90] & 255];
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
            if (this.f5336s == null) {
                this.f5336s = Boolean.valueOf(bool == null ? false : bool.booleanValue());
            }
        } else {
            int[] iArr7 = this.f5327j;
            int i94 = c1638b.f5295d;
            int i95 = c1638b.f5293b;
            int i96 = c1638b.f5294c;
            int i97 = c1638b.f5292a;
            byte b13 = this.f5328k == 0 ? (byte) 1 : b10;
            int i98 = this.f5335r;
            byte[] bArr9 = this.f5326i;
            int[] iArr8 = this.f5318a;
            byte b14 = -1;
            for (int i99 = b10; i99 < i94; i99++) {
                int i100 = (i99 + i95) * i98;
                int i101 = i100 + i97;
                int i102 = i101 + i96;
                int i103 = i100 + i98;
                if (i103 < i102) {
                    i102 = i103;
                }
                int i104 = c1638b.f5294c * i99;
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
            Boolean bool2 = this.f5336s;
            this.f5336s = Boolean.valueOf((bool2 != null && bool2.booleanValue()) || !(this.f5336s != null || b13 == 0 || b14 == -1));
        }
        if (this.f5331n && ((i14 = c1638b.f5298g) == 0 || i14 == 1)) {
            if (this.f5330m == null) {
                this.f5330m = m2750c();
            }
            Bitmap bitmap3 = this.f5330m;
            int i108 = this.f5335r;
            iArr = iArr3;
            bitmap3.setPixels(iArr, 0, i108, 0, 0, i108, this.f5334q);
        } else {
            iArr = iArr3;
        }
        Bitmap bitmapM2750c = m2750c();
        int i109 = this.f5335r;
        bitmapM2750c.setPixels(iArr, 0, i109, 0, 0, i109, this.f5334q);
        return bitmapM2750c;
    }
}
