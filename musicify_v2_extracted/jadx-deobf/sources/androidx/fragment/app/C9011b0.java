package androidx.fragment.app;

import java.io.Writer;

/* JADX INFO: renamed from: androidx.fragment.app.b0 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C9011b0 extends Writer {

    /* JADX INFO: renamed from: a */
    public final StringBuilder f31506a = new StringBuilder(128);

    /* JADX INFO: renamed from: a */
    public final void m12308a() {
        StringBuilder sb2 = this.f31506a;
        if (sb2.length() > 0) {
            sb2.toString();
            sb2.delete(0, sb2.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        m12308a();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        m12308a();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i10, int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            char c10 = cArr[i10 + i12];
            if (c10 == '\n') {
                m12308a();
            } else {
                this.f31506a.append(c10);
            }
        }
    }
}
