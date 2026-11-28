package p142Gc;

import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: Gc.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1640d {

    /* JADX INFO: renamed from: b */
    public ByteBuffer f5315b;

    /* JADX INFO: renamed from: c */
    public C1639c f5316c;

    /* JADX INFO: renamed from: a */
    public final byte[] f5314a = new byte[256];

    /* JADX INFO: renamed from: d */
    public int f5317d = 0;

    /* JADX INFO: renamed from: a */
    public final boolean m2743a() {
        return this.f5316c.f5304b != 0;
    }

    /* JADX INFO: renamed from: b */
    public final C1639c m2744b() {
        byte[] bArr;
        if (this.f5315b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m2743a()) {
            return this.f5316c;
        }
        StringBuilder sb2 = new StringBuilder();
        for (int i10 = 0; i10 < 6; i10++) {
            sb2.append((char) m2745c());
        }
        if (sb2.toString().startsWith("GIF")) {
            this.f5316c.f5308f = this.f5315b.getShort();
            this.f5316c.f5309g = this.f5315b.getShort();
            int iM2745c = m2745c();
            C1639c c1639c = this.f5316c;
            c1639c.f5310h = (iM2745c & 128) != 0;
            c1639c.f5311i = (int) Math.pow(2.0d, (iM2745c & 7) + 1);
            this.f5316c.f5312j = m2745c();
            C1639c c1639c2 = this.f5316c;
            m2745c();
            c1639c2.getClass();
            if (this.f5316c.f5310h && !m2743a()) {
                C1639c c1639c3 = this.f5316c;
                c1639c3.f5303a = m2747e(c1639c3.f5311i);
                C1639c c1639c4 = this.f5316c;
                c1639c4.f5313k = c1639c4.f5303a[c1639c4.f5312j];
            }
        } else {
            this.f5316c.f5304b = 1;
        }
        if (!m2743a()) {
            boolean z10 = false;
            while (!z10 && !m2743a() && this.f5316c.f5305c <= Integer.MAX_VALUE) {
                int iM2745c2 = m2745c();
                if (iM2745c2 == 33) {
                    int iM2745c3 = m2745c();
                    if (iM2745c3 == 1) {
                        m2748f();
                    } else if (iM2745c3 == 249) {
                        this.f5316c.f5306d = new C1638b();
                        m2745c();
                        int iM2745c4 = m2745c();
                        C1638b c1638b = this.f5316c.f5306d;
                        int i11 = (iM2745c4 & 28) >> 2;
                        c1638b.f5298g = i11;
                        if (i11 == 0) {
                            c1638b.f5298g = 1;
                        }
                        c1638b.f5297f = (iM2745c4 & 1) != 0;
                        short s10 = this.f5315b.getShort();
                        if (s10 < 2) {
                            s10 = 10;
                        }
                        C1638b c1638b2 = this.f5316c.f5306d;
                        c1638b2.f5300i = s10 * 10;
                        c1638b2.f5299h = m2745c();
                        m2745c();
                    } else if (iM2745c3 == 254) {
                        m2748f();
                    } else if (iM2745c3 != 255) {
                        m2748f();
                    } else {
                        m2746d();
                        StringBuilder sb3 = new StringBuilder();
                        int i12 = 0;
                        while (true) {
                            bArr = this.f5314a;
                            if (i12 >= 11) {
                                break;
                            }
                            sb3.append((char) bArr[i12]);
                            i12++;
                        }
                        if (sb3.toString().equals("NETSCAPE2.0")) {
                            do {
                                m2746d();
                                if (bArr[0] == 1) {
                                    byte b10 = bArr[1];
                                    byte b11 = bArr[2];
                                    this.f5316c.getClass();
                                }
                                if (this.f5317d <= 0) {
                                    break;
                                }
                            } while (!m2743a());
                        } else {
                            m2748f();
                        }
                    }
                } else if (iM2745c2 == 44) {
                    C1639c c1639c5 = this.f5316c;
                    if (c1639c5.f5306d == null) {
                        c1639c5.f5306d = new C1638b();
                    }
                    this.f5316c.f5306d.f5292a = this.f5315b.getShort();
                    this.f5316c.f5306d.f5293b = this.f5315b.getShort();
                    this.f5316c.f5306d.f5294c = this.f5315b.getShort();
                    this.f5316c.f5306d.f5295d = this.f5315b.getShort();
                    int iM2745c5 = m2745c();
                    boolean z11 = (iM2745c5 & 128) != 0;
                    int iPow = (int) Math.pow(2.0d, (iM2745c5 & 7) + 1);
                    C1638b c1638b3 = this.f5316c.f5306d;
                    c1638b3.f5296e = (iM2745c5 & 64) != 0;
                    if (z11) {
                        c1638b3.f5302k = m2747e(iPow);
                    } else {
                        c1638b3.f5302k = null;
                    }
                    this.f5316c.f5306d.f5301j = this.f5315b.position();
                    m2745c();
                    m2748f();
                    if (!m2743a()) {
                        C1639c c1639c6 = this.f5316c;
                        c1639c6.f5305c++;
                        c1639c6.f5307e.add(c1639c6.f5306d);
                    }
                } else if (iM2745c2 != 59) {
                    this.f5316c.f5304b = 1;
                } else {
                    z10 = true;
                }
            }
            C1639c c1639c7 = this.f5316c;
            if (c1639c7.f5305c < 0) {
                c1639c7.f5304b = 1;
            }
        }
        return this.f5316c;
    }

    /* JADX INFO: renamed from: c */
    public final int m2745c() {
        try {
            return this.f5315b.get() & 255;
        } catch (Exception unused) {
            this.f5316c.f5304b = 1;
            return 0;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m2746d() {
        int iM2745c = m2745c();
        this.f5317d = iM2745c;
        if (iM2745c <= 0) {
            return;
        }
        int i10 = 0;
        while (true) {
            try {
                int i11 = this.f5317d;
                if (i10 >= i11) {
                    return;
                }
                int i12 = i11 - i10;
                this.f5315b.get(this.f5314a, i10, i12);
                i10 += i12;
            } catch (Exception unused) {
                Log.isLoggable("GifHeaderParser", 3);
                this.f5316c.f5304b = 1;
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final int[] m2747e(int i10) {
        byte[] bArr = new byte[i10 * 3];
        int[] iArr = null;
        try {
            this.f5315b.get(bArr);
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
            this.f5316c.f5304b = 1;
            return iArr;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m2748f() {
        int iM2745c;
        do {
            iM2745c = m2745c();
            this.f5315b.position(Math.min(this.f5315b.position() + iM2745c, this.f5315b.limit()));
        } while (iM2745c > 0);
    }
}
