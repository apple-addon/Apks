package com.bumptech.glide.load.data;

import com.google.android.exoplayer2.C16311C;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import p245Lc.C3498g;

/* JADX INFO: renamed from: com.bumptech.glide.load.data.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C16284c extends OutputStream {

    /* JADX INFO: renamed from: a */
    public final FileOutputStream f53846a;

    /* JADX INFO: renamed from: b */
    public byte[] f53847b;

    /* JADX INFO: renamed from: c */
    public final C3498g f53848c;

    /* JADX INFO: renamed from: d */
    public int f53849d;

    public C16284c(FileOutputStream fileOutputStream, C3498g c3498g) {
        this.f53846a = fileOutputStream;
        this.f53848c = c3498g;
        this.f53847b = (byte[]) c3498g.m5425d(C16311C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f53846a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f53847b;
            if (bArr != null) {
                this.f53848c.m5429h(bArr);
                this.f53847b = null;
            }
        } catch (Throwable th2) {
            fileOutputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i10 = this.f53849d;
        FileOutputStream fileOutputStream = this.f53846a;
        if (i10 > 0) {
            fileOutputStream.write(this.f53847b, 0, i10);
            this.f53849d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        byte[] bArr = this.f53847b;
        int i11 = this.f53849d;
        int i12 = i11 + 1;
        this.f53849d = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f53846a.write(bArr, 0, i12);
        this.f53849d = 0;
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public final void write(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = 0;
        do {
            int i13 = i11 - i12;
            int i14 = i10 + i12;
            int i15 = this.f53849d;
            FileOutputStream fileOutputStream = this.f53846a;
            if (i15 == 0 && i13 >= this.f53847b.length) {
                fileOutputStream.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f53847b.length - i15);
            System.arraycopy(bArr, i14, this.f53847b, this.f53849d, iMin);
            int i16 = this.f53849d + iMin;
            this.f53849d = i16;
            i12 += iMin;
            byte[] bArr2 = this.f53847b;
            if (i16 == bArr2.length && i16 > 0) {
                fileOutputStream.write(bArr2, 0, i16);
                this.f53849d = 0;
            }
        } while (i12 < i11);
    }
}
