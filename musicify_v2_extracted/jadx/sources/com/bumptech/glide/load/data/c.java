package com.bumptech.glide.load.data;

import com.google.android.exoplayer2.C;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c extends OutputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final FileOutputStream f52430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte[] f52431b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Lc.g f52432c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f52433d;

    public c(FileOutputStream fileOutputStream, Lc.g gVar) {
        this.f52430a = fileOutputStream;
        this.f52432c = gVar;
        this.f52431b = (byte[]) gVar.d(C.DEFAULT_BUFFER_SEGMENT_SIZE, byte[].class);
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        FileOutputStream fileOutputStream = this.f52430a;
        try {
            flush();
            fileOutputStream.close();
            byte[] bArr = this.f52431b;
            if (bArr != null) {
                this.f52432c.h(bArr);
                this.f52431b = null;
            }
        } catch (Throwable th2) {
            fileOutputStream.close();
            throw th2;
        }
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public final void flush() throws IOException {
        int i10 = this.f52433d;
        FileOutputStream fileOutputStream = this.f52430a;
        if (i10 > 0) {
            fileOutputStream.write(this.f52431b, 0, i10);
            this.f52433d = 0;
        }
        fileOutputStream.flush();
    }

    @Override // java.io.OutputStream
    public final void write(int i10) throws IOException {
        byte[] bArr = this.f52431b;
        int i11 = this.f52433d;
        int i12 = i11 + 1;
        this.f52433d = i12;
        bArr[i11] = (byte) i10;
        if (i12 != bArr.length || i12 <= 0) {
            return;
        }
        this.f52430a.write(bArr, 0, i12);
        this.f52433d = 0;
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
            int i15 = this.f52433d;
            FileOutputStream fileOutputStream = this.f52430a;
            if (i15 == 0 && i13 >= this.f52431b.length) {
                fileOutputStream.write(bArr, i14, i13);
                return;
            }
            int iMin = Math.min(i13, this.f52431b.length - i15);
            System.arraycopy(bArr, i14, this.f52431b, this.f52433d, iMin);
            int i16 = this.f52433d + iMin;
            this.f52433d = i16;
            i12 += iMin;
            byte[] bArr2 = this.f52431b;
            if (i16 == bArr2.length && i16 > 0) {
                fileOutputStream.write(bArr2, 0, i16);
                this.f52433d = 0;
            }
        } while (i12 < i11);
    }
}
