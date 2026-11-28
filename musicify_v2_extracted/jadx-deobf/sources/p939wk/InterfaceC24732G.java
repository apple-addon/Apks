package p939wk;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;

/* JADX INFO: renamed from: wk.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC24732G extends Closeable, Flushable {
    /* JADX INFO: renamed from: a0 */
    void mo10959a0(C24742f c24742f, long j10) throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close() throws IOException;

    void flush() throws IOException;

    /* JADX INFO: renamed from: q */
    C24735J mo28326q();
}
