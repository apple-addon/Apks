package Gc;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteBuffer f5277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public c f5278c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5276a = new byte[256];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5279d = 0;

    public final boolean a() {
        return this.f5278c.f5266b != 0;
    }

    public final c b() {
        byte[] bArr;
        if (this.f5277b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (a()) {
            return this.f5278c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f5278c.f5270f = this.f5277b.getShort();
            this.f5278c.f5271g = this.f5277b.getShort();
            int iC = c();
            c cVar = this.f5278c;
            cVar.f5272h = (iC & 128) != 0;
            cVar.f5273i = (int) Math.pow(2.0d, (iC & 7) + 1);
            this.f5278c.f5274j = c();
            c cVar2 = this.f5278c;
            c();
            cVar2.getClass();
            if (this.f5278c.f5272h && !a()) {
                c cVar3 = this.f5278c;
                cVar3.f5265a = e(cVar3.f5273i);
                c cVar4 = this.f5278c;
                cVar4.f5275k = cVar4.f5265a[cVar4.f5274j];
            }
        } else {
            this.f5278c.f5266b = 1;
        }
        if (!a()) {
            boolean z10 = false;
            while (!z10 && !a() && this.f5278c.f5267c <= Integer.MAX_VALUE) {
                int iC2 = c();
                if (iC2 == 33) {
                    int iC3 = c();
                    if (iC3 == 1) {
                        f();
                    } else if (iC3 == 249) {
                        this.f5278c.f5268d = new b();
                        c();
                        int iC4 = c();
                        b bVar = this.f5278c.f5268d;
                        int i11 = (iC4 & 28) >> 2;
                        bVar.f5260g = i11;
                        if (i11 == 0) {
                            bVar.f5260g = 1;
                        }
                        bVar.f5259f = (iC4 & 1) != 0;
                        short s10 = this.f5277b.getShort();
                        if (s10 < 2) {
                            s10 = 10;
                        }
                        b bVar2 = this.f5278c.f5268d;
                        bVar2.f5262i = s10 * 10;
                        bVar2.f5261h = c();
                        c();
                    } else if (iC3 == 254) {
                        f();
                    } else if (iC3 != 255) {
                        f();
                    } else {
                        d();
                        StringBuilder sb3 = new StringBuilder();
                        int i12 = 0;
                        while (true) {
                            bArr = this.f5276a;
                            if (i12 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i12]);
                            i12++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                d();
                                if (bArr[0] == 1) {
                                    byte b10 = bArr[1];
                                    byte b11 = bArr[2];
                                    this.f5278c.getClass();
                                }
                                if (this.f5279d <= 0) {
                                    break;
                                }
                            } while (!a());
                        } else {
                            f();
                        }
                    }
                } else if (iC2 == 44) {
                    c cVar5 = this.f5278c;
                    if (cVar5.f5268d == null) {
                        cVar5.f5268d = new b();
                    }
                    this.f5278c.f5268d.f5254a = this.f5277b.getShort();
                    this.f5278c.f5268d.f5255b = this.f5277b.getShort();
                    this.f5278c.f5268d.f5256c = this.f5277b.getShort();
                    this.f5278c.f5268d.f5257d = this.f5277b.getShort();
                    int iC5 = c();
                    boolean z11 = (iC5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iC5 & 7) + 1);
                    b bVar3 = this.f5278c.f5268d;
                    bVar3.f5258e = (iC5 & 64) != 0;
                    if (z11) {
                        bVar3.f5264k = e(iPow);
                    } else {
                        bVar3.f5264k = null;
                    }
                    this.f5278c.f5268d.f5263j = this.f5277b.position();
                    c();
                    f();
                    if (!a()) {
                        c cVar6 = this.f5278c;
                        cVar6.f5267c++;
                        cVar6.f5269e.add(cVar6.f5268d);
                    }
                } else if (iC2 != 59) {
                    this.f5278c.f5266b = 1;
                } else {
                    z10 = true;
                }
            }
            c cVar7 = this.f5278c;
            if (cVar7.f5267c < 0) {
                cVar7.f5266b = 1;
            }
        }
        return this.f5278c;
    }

    public final int c() {
        try {
            return this.f5277b.get() & 255;
        } catch (Exception unused) {
            this.f5278c.f5266b = 1;
            return 0;
        }
    }

    public final void d() {
        int iC = c();
        this.f5279d = iC;
        if (iC <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f5279d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f5277b.get(this.f5276a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f5278c.f5266b = 1;
                return;
            }
        }
    }

    public final int[] e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f5277b.get(bArr);
            iArr = new int[256];
            int i11 = 0;
            int i12 = 0;
            while (i11 < i10) {
                int i13 = bArr[i12] & 255;
                int i14 = i12 + 2;
                int i15 = bArr[i12 + 1] & 255;
                i12 += 3;
                int i16 = i11 + 1;
                iArr[i11] = (i15 << 8) | (i13 << 16) | (-16777216) | (bArr[i14] & 255);
                i11 = i16;
            }
            return iArr;
        } catch (BufferUnderflowException unused) {
            Log.isLoggable("GifHeaderParser", 3);
            this.f5278c.f5266b = 1;
            return iArr;
        }
    }

    public final void f() {
        int iC;
        do {
            iC = c();
            this.f5277b.position(Math.min(this.f5277b.position() + iC, this.f5277b.limit()));
        } while (iC > 0);
    }
}
