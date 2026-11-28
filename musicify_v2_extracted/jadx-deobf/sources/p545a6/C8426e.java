package p545a6;

import java.io.EOFException;
import java.io.IOException;
import p939wk.AbstractC24749m;
import p939wk.C24742f;
import p939wk.InterfaceC24732G;

/* JADX INFO: renamed from: a6.e */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8426e extends AbstractC24749m {

    /* JADX INFO: renamed from: b */
    public final C8425d f29226b;

    /* JADX INFO: renamed from: c */
    public boolean f29227c;

    public C8426e(InterfaceC24732G interfaceC24732G, C8425d c8425d) {
        super(interfaceC24732G);
        this.f29226b = c8425d;
    }

    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f c24742f, long j10) throws EOFException {
        if (this.f29227c) {
            c24742f.m30783C(j10);
            return;
        }
        try {
            super.mo10959a0(c24742f, j10);
        } catch (IOException e10) {
            this.f29227c = true;
            this.f29226b.invoke(e10);
        }
    }

    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        try {
            super.close();
        } catch (IOException e10) {
            this.f29227c = true;
            this.f29226b.invoke(e10);
        }
    }

    @Override // p939wk.AbstractC24749m, p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() {
        try {
            super.flush();
        } catch (IOException e10) {
            this.f29227c = true;
            this.f29226b.invoke(e10);
        }
    }
}
