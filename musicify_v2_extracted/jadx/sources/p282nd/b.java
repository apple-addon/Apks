package p282nd;

import com.apple.android.music.playback.BR;
import java.lang.ref.SoftReference;
import p205jd.a;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f65860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal<SoftReference<a>> f65861b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadLocal<SoftReference<p205jd.b>> f65862c;

    static {
        f65860a = "true".equals(System.getProperty("com.fasterxml.jackson.core.util.BufferRecyclers.trackReusableBuffers")) ? i.a.f65895a : null;
        f65861b = new ThreadLocal<>();
        f65862c = new ThreadLocal<>();
    }

    public static p205jd.b a() {
        ThreadLocal<SoftReference<p205jd.b>> threadLocal = f65862c;
        SoftReference<p205jd.b> softReference = threadLocal.get();
        p205jd.b bVar = softReference == null ? null : softReference.get();
        if (bVar != null) {
            return bVar;
        }
        p205jd.b bVar2 = new p205jd.b();
        threadLocal.set(new SoftReference<>(bVar2));
        return bVar2;
    }

    public static byte[] b(String str) {
        int i10;
        int i11;
        int i12;
        p205jd.b bVarA = a();
        c cVar = bVarA.f61100b;
        if (cVar == null) {
            cVar = new c(null);
            bVarA.f61100b = cVar;
        }
        int length = str.length();
        cVar.reset();
        byte[] bArr = cVar.f65867d;
        int i13 = 0;
        int i14 = 0;
        loop0: while (i13 < length) {
            int[] iArr = a.f61095d;
            while (true) {
                char cCharAt = str.charAt(i13);
                if (cCharAt > 127 || iArr[cCharAt] != 0) {
                    break;
                }
                if (i14 >= bArr.length) {
                    cVar.a();
                    bArr = cVar.f65867d;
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
                cVar.a();
                bArr = cVar.f65867d;
                i14 = 0;
            }
            int i16 = i13 + 1;
            int iCharAt = str.charAt(i13);
            if (iCharAt <= 127) {
                int i17 = iArr[iCharAt];
                cVar.f65868e = i14;
                cVar.b(92);
                if (i17 < 0) {
                    cVar.b(BR.downloaded);
                    byte[] bArr2 = p205jd.b.f61098e;
                    if (iCharAt > 255) {
                        cVar.b(bArr2[iCharAt >> 12]);
                        cVar.b(bArr2[(iCharAt >> 8) & 15]);
                        iCharAt &= 255;
                    } else {
                        cVar.b(48);
                        cVar.b(48);
                    }
                    cVar.b(bArr2[iCharAt >> 4]);
                    cVar.b(bArr2[iCharAt & 15]);
                } else {
                    cVar.b((byte) i17);
                }
                i14 = cVar.f65868e;
                bArr = cVar.f65867d;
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
                            cVar.a();
                            bArr = cVar.f65867d;
                            i18 = 0;
                        }
                        bArr[i18] = (byte) (((iCharAt >> 6) & 63) | 128);
                        i10 = i18 + 1;
                        i11 = (iCharAt & 63) | 128;
                    } else {
                        if (iCharAt > 56319) {
                            p205jd.b.b(iCharAt);
                            throw null;
                        }
                        if (i16 >= length) {
                            p205jd.b.b(iCharAt);
                            throw null;
                        }
                        int i19 = i13 + 2;
                        int iA = p205jd.b.a(iCharAt, str.charAt(i16));
                        if (iA > 1114111) {
                            p205jd.b.b(iA);
                            throw null;
                        }
                        int i20 = i14 + 1;
                        bArr[i14] = (byte) ((iA >> 18) | 240);
                        if (i20 >= bArr.length) {
                            cVar.a();
                            bArr = cVar.f65867d;
                            i20 = 0;
                        }
                        int i21 = i20 + 1;
                        bArr[i20] = (byte) (((iA >> 12) & 63) | 128);
                        if (i21 >= bArr.length) {
                            cVar.a();
                            bArr = cVar.f65867d;
                            i21 = 0;
                        }
                        int i22 = i21 + 1;
                        bArr[i21] = (byte) (((iA >> 6) & 63) | 128);
                        i11 = (iA & 63) | 128;
                        i10 = i22;
                        i16 = i19;
                    }
                    i12 = i10;
                }
                if (i12 >= bArr.length) {
                    cVar.a();
                    bArr = cVar.f65867d;
                    i12 = 0;
                }
                bArr[i12] = (byte) i11;
                i14 = i12 + 1;
            }
            i13 = i16;
        }
        c cVar2 = bVarA.f61100b;
        cVar2.f65868e = i14;
        return cVar2.c();
    }
}
