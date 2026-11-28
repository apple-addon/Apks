package p939wk;

import java.io.IOException;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.m */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24749m implements InterfaceC24732G {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24732G f84280a;

    public AbstractC24749m(InterfaceC24732G delegate) {
        C19981l.m26525g(delegate, "delegate");
        this.f84280a = delegate;
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public void mo10959a0(C24742f source, long j10) throws IOException {
        C19981l.m26525g(source, "source");
        this.f84280a.mo10959a0(source, j10);
    }

    @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f84280a.close();
    }

    @Override // p939wk.InterfaceC24732G, java.io.Flushable
    public void flush() throws IOException {
        this.f84280a.flush();
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: q */
    public final C24735J mo28326q() {
        return this.f84280a.mo28326q();
    }

    public final String toString() {
        return getClass().getSimpleName() + '(' + this.f84280a + ')';
    }
}
