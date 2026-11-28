package com.fasterxml.jackson.core;

import J3.C1358q;
import java.io.Serializable;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient int[] f52452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final transient char[] f52453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient byte[] f52454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f52455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient boolean f52456e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient char f52457f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f52458g;

    public a(String str, String str2, boolean z10, char c10, int i10) {
        int[] iArr = new int[128];
        this.f52452a = iArr;
        char[] cArr = new char[64];
        this.f52453b = cArr;
        this.f52454c = new byte[64];
        this.f52455d = str;
        this.f52456e = z10;
        this.f52457f = c10;
        this.f52458g = i10;
        int length = str2.length();
        if (length != 64) {
            throw new IllegalArgumentException(C1358q.d(length, "Base64Alphabet length must be exactly 64 (was ", ")"));
        }
        str2.getChars(0, length, cArr, 0);
        Arrays.fill(iArr, -1);
        for (int i11 = 0; i11 < length; i11++) {
            char c11 = this.f52453b[i11];
            this.f52454c[i11] = (byte) c11;
            this.f52452a[c11] = i11;
        }
        if (z10) {
            this.f52452a[c10] = -2;
        }
    }

    public final int a(byte[] bArr, int i10, int i11) {
        byte[] bArr2 = this.f52454c;
        bArr[i11] = bArr2[(i10 >> 18) & 63];
        bArr[i11 + 1] = bArr2[(i10 >> 12) & 63];
        int i12 = i11 + 3;
        bArr[i11 + 2] = bArr2[(i10 >> 6) & 63];
        int i13 = i11 + 4;
        bArr[i12] = bArr2[i10 & 63];
        return i13;
    }

    public final int b(char[] cArr, int i10, int i11) {
        char[] cArr2 = this.f52453b;
        cArr[i11] = cArr2[(i10 >> 18) & 63];
        cArr[i11 + 1] = cArr2[(i10 >> 12) & 63];
        int i12 = i11 + 3;
        cArr[i11 + 2] = cArr2[(i10 >> 6) & 63];
        int i13 = i11 + 4;
        cArr[i12] = cArr2[i10 & 63];
        return i13;
    }

    public final int c(int i10, int i11, int i12, byte[] bArr) {
        byte[] bArr2 = this.f52454c;
        bArr[i12] = bArr2[(i10 >> 18) & 63];
        int i13 = i12 + 2;
        bArr[i12 + 1] = bArr2[(i10 >> 12) & 63];
        if (!this.f52456e) {
            if (i11 != 2) {
                return i13;
            }
            int i14 = i12 + 3;
            bArr[i13] = bArr2[(i10 >> 6) & 63];
            return i14;
        }
        byte b10 = (byte) this.f52457f;
        int i15 = i12 + 3;
        bArr[i13] = i11 == 2 ? bArr2[(i10 >> 6) & 63] : b10;
        int i16 = i12 + 4;
        bArr[i15] = b10;
        return i16;
    }

    public final int d(int i10, int i11, int i12, char[] cArr) {
        char[] cArr2 = this.f52453b;
        cArr[i12] = cArr2[(i10 >> 18) & 63];
        int i13 = i12 + 2;
        cArr[i12 + 1] = cArr2[(i10 >> 12) & 63];
        if (!this.f52456e) {
            if (i11 != 2) {
                return i13;
            }
            int i14 = i12 + 3;
            cArr[i13] = cArr2[(i10 >> 6) & 63];
            return i14;
        }
        int i15 = i12 + 3;
        char c10 = this.f52457f;
        cArr[i13] = i11 == 2 ? cArr2[(i10 >> 6) & 63] : c10;
        int i16 = i12 + 4;
        cArr[i15] = c10;
        return i16;
    }

    public final boolean equals(Object obj) {
        return obj == this;
    }

    public final int hashCode() {
        return this.f52455d.hashCode();
    }

    public Object readResolve() {
        a aVar = b.f52459a;
        String str = aVar.f52455d;
        String str2 = this.f52455d;
        if (str.equals(str2)) {
            return aVar;
        }
        a aVar2 = b.f52460b;
        if (aVar2.f52455d.equals(str2)) {
            return aVar2;
        }
        a aVar3 = b.f52461c;
        if (aVar3.f52455d.equals(str2)) {
            return aVar3;
        }
        a aVar4 = b.f52462d;
        if (aVar4.f52455d.equals(str2)) {
            return aVar4;
        }
        throw new IllegalArgumentException(A.b.e("No Base64Variant with name ", str2 == null ? "<null>" : F9.j.c("'", str2, "'")));
    }

    public final String toString() {
        return this.f52455d;
    }

    public a(a aVar, String str, int i10) {
        int[] iArr = new int[128];
        this.f52452a = iArr;
        char[] cArr = new char[64];
        this.f52453b = cArr;
        byte[] bArr = new byte[64];
        this.f52454c = bArr;
        this.f52455d = str;
        byte[] bArr2 = aVar.f52454c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        char[] cArr2 = aVar.f52453b;
        System.arraycopy(cArr2, 0, cArr, 0, cArr2.length);
        int[] iArr2 = aVar.f52452a;
        System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
        this.f52456e = true;
        this.f52457f = '=';
        this.f52458g = i10;
    }
}
