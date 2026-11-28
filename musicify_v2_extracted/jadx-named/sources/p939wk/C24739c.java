package p939wk;

import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p088E0.C0938x;

/* JADX INFO: renamed from: wk.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C24739c implements InterfaceC24732G {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24733H f84254a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C24761y f84255b;

    public C24739c(C24733H c24733h, C24761y c24761y) {
        this.f84254a = c24733h;
        this.f84255b = c24761y;
    }

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: a0 */
    public final void mo10959a0(C24742f source, long j10) throws IOException {
        C19981l.m26525g(source, "source");
        C0938x.m1638l(source.f84259b, 0L, j10);
        while (true) {
            long j11 = 0;
            if (j10 <= 0) {
                return;
            }
            C24729D c24729d = source.f84258a;
            C19981l.m26522d(c24729d);
            while (j11 < 65536) {
                j11 += (long) (c24729d.f84226c - c24729d.f84225b);
                if (j11 >= j10) {
                    j11 = j10;
                    break;
                } else {
                    c24729d = c24729d.f84229f;
                    C19981l.m26522d(c24729d);
                }
            }
            C24761y c24761y = this.f84255b;
            C24733H c24733h = this.f84254a;
            c24733h.m30778h();
            try {
                try {
                    c24761y.mo10959a0(source, j11);
                    Unit unit = Unit.f64582a;
                    if (c24733h.m30779i()) {
                        throw c24733h.m30770k(null);
                    }
                    j10 -= j11;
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
    }

    @Override // p939wk.InterfaceC24732G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        C24761y c24761y = this.f84255b;
        C24733H c24733h = this.f84254a;
        c24733h.m30778h();
        try {
            try {
                c24761y.close();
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

    @Override // p939wk.InterfaceC24732G, java.io.Flushable
    public final void flush() throws IOException {
        C24761y c24761y = this.f84255b;
        C24733H c24733h = this.f84254a;
        c24733h.m30778h();
        try {
            try {
                c24761y.flush();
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

    @Override // p939wk.InterfaceC24732G
    /* JADX INFO: renamed from: q */
    public final C24735J mo28326q() {
        return this.f84254a;
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.f84255b + ')';
    }
}
