package p008a6;

import java.io.EOFException;
import java.io.IOException;
import wk.C6716f;
import wk.G;
import wk.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class e extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f28816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f28817c;

    public e(G g10, d dVar) {
        super(g10);
        this.f28816b = dVar;
    }

    @Override // wk.m, wk.G
    public final void a0(C6716f c6716f, long j10) throws EOFException {
        if (this.f28817c) {
            c6716f.C(j10);
            return;
        }
        try {
            super.a0(c6716f, j10);
        } catch (IOException e10) {
            this.f28817c = true;
            this.f28816b.invoke(e10);
        }
    }

    @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f28817c = true;
            this.f28816b.invoke(e10);
        }
    }

    @Override // wk.m, wk.G, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f28817c = true;
            this.f28816b.invoke(e10);
        }
    }
}
