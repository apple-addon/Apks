package p939wk;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.j */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC24746j implements Closeable {

    /* JADX INFO: renamed from: a */
    public boolean f84265a;

    /* JADX INFO: renamed from: b */
    public int f84266b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f84267c = new ReentrantLock();

    /* JADX INFO: renamed from: wk.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC24734I {

        /* JADX INFO: renamed from: a */
        public final AbstractC24746j f84268a;

        /* JADX INFO: renamed from: b */
        public long f84269b;

        /* JADX INFO: renamed from: c */
        public boolean f84270c;

        public a(AbstractC24746j fileHandle, long j10) {
            C19981l.m26525g(fileHandle, "fileHandle");
            this.f84268a = fileHandle;
            this.f84269b = j10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f84270c) {
                return;
            }
            this.f84270c = true;
            AbstractC24746j abstractC24746j = this.f84268a;
            ReentrantLock reentrantLock = abstractC24746j.f84267c;
            reentrantLock.lock();
            try {
                int i10 = abstractC24746j.f84266b - 1;
                abstractC24746j.f84266b = i10;
                if (i10 == 0 && abstractC24746j.f84265a) {
                    Unit unit = Unit.f64582a;
                    reentrantLock.unlock();
                    abstractC24746j.mo30822a();
                    return;
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: m0 */
        public final long mo395m0(C24742f sink, long j10) throws IOException {
            long j11;
            long j12;
            C19981l.m26525g(sink, "sink");
            if (this.f84270c) {
                throw new IllegalStateException("closed");
            }
            long j13 = this.f84269b;
            AbstractC24746j abstractC24746j = this.f84268a;
            abstractC24746j.getClass();
            if (j10 < 0) {
                throw new IllegalArgumentException(C0496J.m865b(j10, "byteCount < 0: ").toString());
            }
            long j14 = j10 + j13;
            long j15 = j13;
            while (true) {
                if (j15 < j14) {
                    C24729D c24729dM30789S = sink.m30789S(1);
                    int i10 = c24729dM30789S.f84226c;
                    j11 = -1;
                    long j16 = j14;
                    int iMo30823b = abstractC24746j.mo30823b(j15, c24729dM30789S.f84224a, i10, (int) Math.min(j14 - j15, 8192 - i10));
                    if (iMo30823b == -1) {
                        if (c24729dM30789S.f84225b == c24729dM30789S.f84226c) {
                            sink.f84258a = c24729dM30789S.m30749a();
                            C24730E.m30753a(c24729dM30789S);
                        }
                        if (j13 == j15) {
                            j12 = -1;
                            break;
                        }
                    } else {
                        c24729dM30789S.f84226c += iMo30823b;
                        long j17 = iMo30823b;
                        j15 += j17;
                        sink.f84259b += j17;
                        j14 = j16;
                    }
                } else {
                    j11 = -1;
                }
                j12 = j15 - j13;
                break;
            }
            if (j12 != j11) {
                this.f84269b += j12;
            }
            return j12;
        }

        @Override // p939wk.InterfaceC24734I
        /* JADX INFO: renamed from: q */
        public final C24735J mo26910q() {
            return C24735J.f84237d;
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo30822a() throws IOException;

    /* JADX INFO: renamed from: b */
    public abstract int mo30823b(long j10, byte[] bArr, int i10, int i11) throws IOException;

    /* JADX INFO: renamed from: c */
    public abstract long mo30824c() throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f84267c;
        reentrantLock.lock();
        try {
            if (this.f84265a) {
                reentrantLock.unlock();
                return;
            }
            this.f84265a = true;
            if (this.f84266b != 0) {
                reentrantLock.unlock();
                return;
            }
            Unit unit = Unit.f64582a;
            reentrantLock.unlock();
            mo30822a();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: h */
    public final long m30825h() throws IOException {
        ReentrantLock reentrantLock = this.f84267c;
        reentrantLock.lock();
        try {
            if (this.f84265a) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f64582a;
            reentrantLock.unlock();
            return mo30824c();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    /* JADX INFO: renamed from: i */
    public final a m30826i(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f84267c;
        reentrantLock.lock();
        try {
            if (this.f84265a) {
                throw new IllegalStateException("closed");
            }
            this.f84266b++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
