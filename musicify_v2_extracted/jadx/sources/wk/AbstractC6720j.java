package wk;

import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: renamed from: wk.j, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC6720j implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f82421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ReentrantLock f82422c = new ReentrantLock();

    /* JADX INFO: renamed from: wk.j$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements I {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AbstractC6720j f82423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f82424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f82425c;

        public a(AbstractC6720j fileHandle, long j10) {
            kotlin.jvm.internal.l.g(fileHandle, "fileHandle");
            this.f82423a = fileHandle;
            this.f82424b = j10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f82425c) {
                return;
            }
            this.f82425c = true;
            AbstractC6720j abstractC6720j = this.f82423a;
            ReentrantLock reentrantLock = abstractC6720j.f82422c;
            reentrantLock.lock();
            try {
                int i10 = abstractC6720j.f82421b - 1;
                abstractC6720j.f82421b = i10;
                if (i10 == 0 && abstractC6720j.f82420a) {
                    Unit unit = Unit.f62964a;
                    reentrantLock.unlock();
                    abstractC6720j.a();
                    return;
                }
                reentrantLock.unlock();
            } catch (Throwable th2) {
                reentrantLock.unlock();
                throw th2;
            }
        }

        @Override // wk.I
        public final long m0(C6716f sink, long j10) throws IOException {
            long j11;
            long j12;
            kotlin.jvm.internal.l.g(sink, "sink");
            if (this.f82425c) {
                throw new IllegalStateException("closed");
            }
            long j13 = this.f82424b;
            AbstractC6720j abstractC6720j = this.f82423a;
            abstractC6720j.getClass();
            if (j10 < 0) {
                throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
            }
            long j14 = j10 + j13;
            long j15 = j13;
            while (true) {
                if (j15 < j14) {
                    D dS = sink.S(1);
                    int i10 = dS.f82382c;
                    j11 = -1;
                    long j16 = j14;
                    int iB = abstractC6720j.b(j15, dS.f82380a, i10, (int) Math.min(j14 - j15, 8192 - i10));
                    if (iB == -1) {
                        if (dS.f82381b == dS.f82382c) {
                            sink.f82413a = dS.a();
                            E.a(dS);
                        }
                        if (j13 == j15) {
                            j12 = -1;
                            break;
                        }
                    } else {
                        dS.f82382c += iB;
                        long j17 = iB;
                        j15 += j17;
                        sink.f82414b += j17;
                        j14 = j16;
                    }
                } else {
                    j11 = -1;
                }
                j12 = j15 - j13;
                break;
            }
            if (j12 != j11) {
                this.f82424b += j12;
            }
            return j12;
        }

        @Override // wk.I
        public final J q() {
            return J.f82393d;
        }
    }

    public abstract void a() throws IOException;

    public abstract int b(long j10, byte[] bArr, int i10, int i11) throws IOException;

    public abstract long c() throws IOException;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        ReentrantLock reentrantLock = this.f82422c;
        reentrantLock.lock();
        try {
            if (this.f82420a) {
                reentrantLock.unlock();
                return;
            }
            this.f82420a = true;
            if (this.f82421b != 0) {
                reentrantLock.unlock();
                return;
            }
            Unit unit = Unit.f62964a;
            reentrantLock.unlock();
            a();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final long h() throws IOException {
        ReentrantLock reentrantLock = this.f82422c;
        reentrantLock.lock();
        try {
            if (this.f82420a) {
                throw new IllegalStateException("closed");
            }
            Unit unit = Unit.f62964a;
            reentrantLock.unlock();
            return c();
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }

    public final a i(long j10) throws IOException {
        ReentrantLock reentrantLock = this.f82422c;
        reentrantLock.lock();
        try {
            if (this.f82420a) {
                throw new IllegalStateException("closed");
            }
            this.f82421b++;
            reentrantLock.unlock();
            return new a(this, j10);
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
