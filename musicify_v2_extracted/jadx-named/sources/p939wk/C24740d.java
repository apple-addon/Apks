package p939wk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: wk.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24740d implements InterfaceC24734I {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24733H f84256a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24754r f84257b;

    public C24740d(C24733H c24733h, C24754r c24754r) {
        this.f84256a = c24733h;
        this.f84257b = c24754r;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C24754r c24754r = this.f84257b;
        C24733H c24733h = this.f84256a;
        c24733h.m30778h();
        try {
            try {
                c24754r.close();
                Unit unit = Unit.f64582a;
                if (c24733h.m30779i()) {
                    throw c24733h.m30770k(null);
                }
            } catch (IOException e10) {
                if (!c24733h.m30779i()) {
                    throw e10;
                }
                throw c24733h.m30770k(e10);
            }
        } catch (Throwable th2) {
            c24733h.m30779i();
            throw th2;
        }
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: m0 */
    public final long mo395m0(C24742f sink, long j10) throws IOException {
        C19981l.m26525g(sink, "sink");
        C24754r c24754r = this.f84257b;
        C24733H c24733h = this.f84256a;
        c24733h.m30778h();
        try {
            try {
                long jMo395m0 = c24754r.mo395m0(sink, j10);
                if (c24733h.m30779i()) {
                    throw c24733h.m30770k(null);
                }
                return jMo395m0;
            } catch (IOException e10) {
                if (c24733h.m30779i()) {
                    throw c24733h.m30770k(e10);
                }
                throw e10;
            }
        } catch (Throwable th2) {
            c24733h.m30779i();
            throw th2;
        }
    }

    @Override // p939wk.InterfaceC24734I
    /* JADX INFO: renamed from: q */
    public final C24735J mo26910q() {
        return this.f84256a;
    }

    public final String toString() {
        return "AsyncTimeout.source(" + this.f84257b + ')';
    }
}
