package com.fasterxml.jackson.core;

import java.io.Serializable;
import java.util.Arrays;
import p000A.C0001b;
import p118F9.C1364j;
import p195J3.C2519q;

/* JADX INFO: renamed from: com.fasterxml.jackson.core.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16297a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    public final transient int[] f53868a;

    /* JADX INFO: renamed from: b */
    public final transient char[] f53869b;

    /* JADX INFO: renamed from: c */
    public final transient byte[] f53870c;

    /* JADX INFO: renamed from: d */
    public final String f53871d;

    /* JADX INFO: renamed from: e */
    public final transient boolean f53872e;

    /* JADX INFO: renamed from: f */
    public final transient char f53873f;

    /* JADX INFO: renamed from: g */
    public final transient int f53874g;

    public C16297a(String str, String str2, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f53868a = iArr;
        char[] cArr = new char[64];
        this.f53869b = cArr;
        this.f53870c = new byte[64];
        this.f53871d = str;
        this.f53872e = z10;
        this.f53873f = c10;
        this.f53874g = i10;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException(C2519q.m4021d(length, "Base64Alphabet length must be exactly 64 (was ", ")"));
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < length; i11++) {
            char c11 = this.f53869b[i11];
            this.f53870c[i11] = (byte) c11;
            this.f53868a[c11] = i11;
        }
        if (z10) {
            this.f53868a[c10] = -2;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m20127a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f53870c;
        bArr[i11] = bArr2[(i10 >> 18) & 63];
        bArr[i11 + 1] = bArr2[(i10 >> 12) & 63];
        int i12 = i11 + 3;
        bArr[i11 + 2] = bArr2[(i10 >> 6) & 63];
        int i13 = i11 + 4;
        bArr[i12] = bArr2[i10 & 63];
        return i13;
    }

    /* JADX INFO: renamed from: b */
    public final int m20128b(char[] cArr, int i10, int i11) {
        char[] cArr2 = this.f53869b;
        cArr[i11] = cArr2[(i10 >> 18) & 63];
        cArr[i11 + 1] = cArr2[(i10 >> 12) & 63];
        int i12 = i11 + 3;
        cArr[i11 + 2] = cArr2[(i10 >> 6) & 63];
        int i13 = i11 + 4;
        cArr[i12] = cArr2[i10 & 63];
        return i13;
    }

    /* JADX INFO: renamed from: c */
    public final int m20129c(int i10, int i11, int i12, byte[] bArr) {
        byte[] bArr2 = this.f53870c;
        bArr[i12] = bArr2[(i10 >> 18) & 63];
        int i13 = i12 + 2;
        bArr[i12 + 1] = bArr2[(i10 >> 12) & 63];
        if (!this.f53872e) {
            if (i11 != 2) {
                return i13;
            }
            int i14 = i12 + 3;
            bArr[i13] = bArr2[(i10 >> 6) & 63];
            return i14;
        }
        byte b10 = (byte) this.f53873f;
        int i15 = i12 + 3;
        bArr[i13] = i11 == 2 ? bArr2[(i10 >> 6) & 63] : b10;
        int i16 = i12 + 4;
        bArr[i15] = b10;
        return i16;
    }

    /* JADX INFO: renamed from: d */
    public final int m20130d(int i10, int i11, int i12, char[] cArr) {
        char[] cArr2 = this.f53869b;
        cArr[i12] = cArr2[(i10 >> 18) & 63];
        int i13 = i12 + 2;
        cArr[i12 + 1] = cArr2[(i10 >> 12) & 63];
        if (!this.f53872e) {
            if (i11 != 2) {
                return i13;
            }
            int i14 = i12 + 3;
            cArr[i13] = cArr2[(i10 >> 6) & 63];
            return i14;
        }
        int i15 = i12 + 3;
        char c10 = this.f53873f;
        cArr[i13] = i11 == 2 ? cArr2[(i10 >> 6) & 63] : c10;
        int i16 = i12 + 4;
        cArr[i15] = c10;
        return i16;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.f53871d.hashCode();
    }

    public Object readResolve() {
        C16297a c16297a = C16298b.f53875a;
        String str = c16297a.f53871d;
        String str2 = this.f53871d;
        if (str.equals(str2)) {
            return c16297a;
        }
        C16297a c16297a2 = C16298b.f53876b;
        if (c16297a2.f53871d.equals(str2)) {
            return c16297a2;
        }
        C16297a c16297a3 = C16298b.f53877c;
        if (c16297a3.f53871d.equals(str2)) {
            return c16297a3;
        }
        C16297a c16297a4 = C16298b.f53878d;
        if (c16297a4.f53871d.equals(str2)) {
            return c16297a4;
        }
        throw new IllegalArgumentException(C0001b.m5e("No Base64Variant with name ", str2 == null ? "<null>" : C1364j.m2297c("'", str2, "'")));
    }

    public final String toString() {
        return this.f53871d;
    }

    public C16297a(C16297a c16297a, String str, int i10) {
        int[] iArr = new int[128];
        this.f53868a = iArr;
        char[] cArr = new char[64];
        this.f53869b = cArr;
        byte[] bArr = new byte[64];
        this.f53870c = bArr;
        this.f53871d = str;
        byte[] bArr2 = c16297a.f53870c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = c16297a.f53869b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = c16297a.f53868a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f53872e = true;
        this.f53873f = '=';
        this.f53874g = i10;
    }
}
