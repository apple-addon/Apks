package com.bumptech.glide.load.data;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p118F9.C1357c;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16288g extends FilterInputStream {

    /* JADX INFO: renamed from: c */
    public static final byte[] f53853c = {-1, -31, 0, 28, 69, 120, 105, 102, 0, 0, 77, 77, 0, 0, 0, 0, 0, 8, 0, 1, 1, 18, 0, 2, 0, 0, 0, 1, 0};

    /* JADX INFO: renamed from: d */
    public static final int f53854d = 31;

    /* JADX INFO: renamed from: a */
    public final byte f53855a;

    /* JADX INFO: renamed from: b */
    public int f53856b;

    public C16288g(int i10, InputStream inputStream) {
        super(inputStream);
        if (i10 < -1 || i10 > 8) {
            throw new IllegalArgumentException(C1357c.m2282a(i10, "Cannot add invalid orientation: "));
        }
        this.f53855a = (byte) i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void mark(int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final boolean markSupported() {
        return false;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read() throws IOException {
        int i10;
        int i11;
        int i12 = this.f53856b;
        if (i12 < 2 || i12 > (i11 = f53854d)) {
            i10 = super.read();
        } else {
            i10 = i12 == i11 ? this.f53855a : f53853c[i12 - 2] & 255;
        }
        if (i10 != -1) {
            this.f53856b++;
        }
        return i10;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final void reset() throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final long skip(long j10) throws IOException {
        long jSkip = super.skip(j10);
        if (jSkip > 0) {
            this.f53856b = (int) (((long) this.f53856b) + jSkip);
        }
        return jSkip;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public final int read(byte[] bArr, int i10, int i11) throws IOException {
        int i12;
        int i13 = this.f53856b;
        int i14 = f53854d;
        if (i13 > i14) {
            i12 = super.read(bArr, i10, i11);
        } else if (i13 == i14) {
            bArr[i10] = this.f53855a;
            i12 = 1;
        } else if (i13 < 2) {
            i12 = super.read(bArr, i10, 2 - i13);
        } else {
            int iMin = Math.min(i14 - i13, i11);
            System.arraycopy(f53853c, this.f53856b - 2, bArr, i10, iMin);
            i12 = iMin;
        }
        if (i12 > 0) {
            this.f53856b += i12;
        }
        return i12;
    }
}
