package lk;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p721jk.C19582c;
import p739kk.C19958b;
import p939wk.C24727B;
import p939wk.C24735J;
import p939wk.C24742f;
import p939wk.InterfaceC24734I;
import p939wk.InterfaceC24744h;

/* JADX INFO: renamed from: lk.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C20412b implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public boolean f66198a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ InterfaceC24744h f66199b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C19582c.d f66200c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ C24727B f66201d;

    public C20412b(InterfaceC24744h interfaceC24744h, C19582c.d dVar, C24727B c24727b) {
        this.f66199b = interfaceC24744h;
        this.f66200c = dVar;
        this.f66201d = c24727b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f66198a) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!C19958b.m26466h(this)) {
                this.f66198a = true;
                this.f66200c.m25992a();
            }
        }
        this.f66199b.close();
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws Throwable {
        C19981l.m26525g(sink, "sink");
        try {
            long jMo395m0 = this.f66199b.mo395m0(sink, j10);
            C24727B c24727b = this.f66201d;
            if (jMo395m0 == -1) {
                if (!this.f66198a) {
                    this.f66198a = true;
                    c24727b.close();
                }
                return -1L;
            }
            sink.m30792c(c24727b.f84218b, sink.f84259b - jMo395m0, jMo395m0);
            c24727b.m30724a();
            return jMo395m0;
        } catch (IOException e10) {
            if (this.f66198a) {
                throw e10;
            }
            this.f66198a = true;
            this.f66200c.m25992a();
            throw e10;
        }
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f66199b.mo26910q();
    }
}
