package p133G3;

import java.io.BufferedOutputStream;
import java.io.OutputStream;
import p047C3.C0519d0;
import p112F3.C1255m;

/* JADX INFO: renamed from: G3.p */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1501p extends BufferedOutputStream {

    /* JADX INFO: renamed from: a */
    public boolean f4638a;

    /* JADX INFO: renamed from: a */
    public final void m2582a(OutputStream outputStream) {
        C1255m.m2211y(this.f4638a);
        ((BufferedOutputStream) this).out = outputStream;
        ((BufferedOutputStream) this).count = 0;
        this.f4638a = false;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws Throwable {
        this.f4638a = true;
        flush();
        th = null;
        try {
            ((BufferedOutputStream) this).out.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        if (th == null) {
            return;
        }
        int i10 = C0519d0.f1713a;
        throw th;
    }
}
