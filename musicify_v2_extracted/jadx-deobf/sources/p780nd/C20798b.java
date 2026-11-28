package p780nd;

import com.apple.android.music.playback.C13449BR;
import java.lang.ref.SoftReference;
import p715jd.C19497a;
import p715jd.C19498b;

/* JADX INFO: renamed from: nd.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20798b {

    /* JADX INFO: renamed from: a */
    public static final C20805i f67516a;

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<SoftReference<C20797a>> f67517b;

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<SoftReference<C19498b>> f67518c;

    static {
        f67516a = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers")) ? C20805i.a.f67551a : null;
        f67517b = new ThreadLocal<>();
        f67518c = new ThreadLocal<>();
    }

    /* JADX INFO: renamed from: a */
    public static C19498b m27377a() {
        ThreadLocal<SoftReference<C19498b>> threadLocal = f67518c;
        SoftReference<C19498b> softReference = threadLocal.get();
        C19498b c19498b = softReference == null ? null : softReference.get();
        if (c19498b != null) {
            return c19498b;
        }
        C19498b c19498b2 = new C19498b();
        threadLocal.set(new SoftReference<>(c19498b2));
        return c19498b2;
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m27378b(String str) {
        int i10;
        int i11;
        int i12;
        C19498b c19498bM27377a = m27377a();
        C20799c c20799c = c19498bM27377a.f62689b;
        if (c20799c == null) {
            c20799c = new C20799c(null);
            c19498bM27377a.f62689b = c20799c;
        }
        int length = str.length();
        c20799c.reset();
        byte[] bArr = c20799c.f67523d;
        int i13 = 0;
        int i14 = 0;
        loop0: while (i13 < length) {
            int[] iArr = C19497a.f62684d;
            while (true) {
                char cCharAt = str.charAt(i13);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (i14 >= bArr.length) {
                    c20799c.m27379a();
                    bArr = c20799c.f67523d;
                    i14 = 0;
                }
                int i15 = i14 + 1;
                bArr[i14] = (byte) cCharAt;
                i13++;
                if (i13 >= length) {
                    i14 = i15;
                    break loop0;
                }
                i14 = i15;
            }
            if (i14 >= bArr.length) {
                c20799c.m27379a();
                bArr = c20799c.f67523d;
                i14 = 0;
            }
            int i16 = i13 + 1;
            int iCharAt = str.charAt(i13);
            if (iCharAt <= 127) {
                int i17 = iArr[iCharAt];
                c20799c.f67524e = i14;
                c20799c.m27380b(92);
                if (i17 < 0) {
                    c20799c.m27380b(C13449BR.downloaded);
                    byte[] bArr2 = C19498b.f62687e;
                    if (iCharAt > 255) {
                        c20799c.m27380b(bArr2[iCharAt >> 12]);
                        c20799c.m27380b(bArr2[(iCharAt >> 8) & 15]);
                        iCharAt &= 255;
                    } else {
                        c20799c.m27380b(48);
                        c20799c.m27380b(48);
                    }
                    c20799c.m27380b(bArr2[iCharAt >> 4]);
                    c20799c.m27380b(bArr2[iCharAt & 15]);
                } else {
                    c20799c.m27380b((byte) i17);
                }
                i14 = c20799c.f67524e;
                bArr = c20799c.f67523d;
            } else {
                if (iCharAt <= 2047) {
                    i12 = i14 + 1;
                    bArr[i14] = (byte) ((iCharAt >> 6) | 192);
                    i11 = (iCharAt & 63) | 128;
                } else {
                    if (iCharAt < 55296 || iCharAt > 57343) {
                        int i18 = i14 + 1;
                        bArr[i14] = (byte) ((iCharAt >> 12) | 224);
                        if (i18 >= bArr.length) {
                            c20799c.m27379a();
                            bArr = c20799c.f67523d;
                            i18 = 0;
                        }
                        bArr[i18] = (byte) (((iCharAt >> 6) & 63) | 128);
                        i10 = i18 + 1;
                        i11 = (iCharAt & 63) | 128;
                    } else {
                        if (iCharAt > 56319) {
                            C19498b.m25857b(iCharAt);
                            throw null;
                        }
                        if (i16 >= length) {
                            C19498b.m25857b(iCharAt);
                            throw null;
                        }
                        int i19 = i13 + 2;
                        int iM25856a = C19498b.m25856a(iCharAt, str.charAt(i16));
                        if (iM25856a > 1114111) {
                            C19498b.m25857b(iM25856a);
                            throw null;
                        }
                        int i20 = i14 + 1;
                        bArr[i14] = (byte) ((iM25856a >> 18) | 240);
                        if (i20 >= bArr.length) {
                            c20799c.m27379a();
                            bArr = c20799c.f67523d;
                            i20 = 0;
                        }
                        int i21 = i20 + 1;
                        bArr[i20] = (byte) (((iM25856a >> 12) & 63) | 128);
                        if (i21 >= bArr.length) {
                            c20799c.m27379a();
                            bArr = c20799c.f67523d;
                            i21 = 0;
                        }
                        int i22 = i21 + 1;
                        bArr[i21] = (byte) (((iM25856a >> 6) & 63) | 128);
                        i11 = (iM25856a & 63) | 128;
                        i10 = i22;
                        i16 = i19;
                    }
                    i12 = i10;
                }
                if (i12 >= bArr.length) {
                    c20799c.m27379a();
                    bArr = c20799c.f67523d;
                    i12 = 0;
                }
                bArr[i12] = (byte) i11;
                i14 = i12 + 1;
            }
            i13 = i16;
        }
        C20799c c20799c2 = c19498bM27377a.f62689b;
        c20799c2.f67524e = i14;
        return c20799c2.m27381c();
    }
}
