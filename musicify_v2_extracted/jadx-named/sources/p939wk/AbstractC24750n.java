package p939wk;

import java.io.IOException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.n */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24750n implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24734I f84281a;

    public AbstractC24750n(InterfaceC24734I delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f84281a = delegate;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f84281a.close();
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public long mo395m0(C24742f sink, long j10) throws IOException {
        C19981l.m26525g(sink, "sink");
        return this.f84281a.mo395m0(sink, j10);
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84281a.mo26910q();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f84281a + ')';
    }
}
