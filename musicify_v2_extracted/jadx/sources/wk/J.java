package wk;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class J {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a f82393d = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f82394a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f82395b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f82396c;

    public J a() {
        this.f82394a = false;
        return this;
    }

    public J b() {
        this.f82396c = 0L;
        return this;
    }

    public long c() {
        if (this.f82394a) {
            return this.f82395b;
        }
        throw new IllegalStateException("No deadline");
    }

    public J d(long j10) {
        this.f82394a = true;
        this.f82395b = j10;
        return this;
    }

    public boolean e() {
        return this.f82394a;
    }

    public void f() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f82394a && this.f82395b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public J g(long j10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.l.g(unit, "unit");
        if (j10 < 0) {
            throw new IllegalArgumentException(C3.J.b(j10, "timeout < 0: ").toString());
        }
        this.f82396c = unit.toNanos(j10);
        return this;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends J {
        @Override // wk.J
        public final J g(long j10) {
            TimeUnit unit = TimeUnit.MILLISECONDS;
            kotlin.jvm.internal.l.g(unit, "unit");
            return this;
        }

        @Override // wk.J
        public final void f() {
        }

        @Override // wk.J
        public final J d(long j10) {
            return this;
        }
    }
}
