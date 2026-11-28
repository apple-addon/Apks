package p939wk;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.C19981l;
import p047C3.C0496J;

/* JADX INFO: renamed from: wk.J */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public class C24735J {

    /* JADX INFO: renamed from: d */
    public static final a f84237d = new a();

    /* JADX INFO: renamed from: a */
    public boolean f84238a;

    /* JADX INFO: renamed from: b */
    public long f84239b;

    /* JADX INFO: renamed from: c */
    public long f84240c;

    /* JADX INFO: renamed from: a */
    public C24735J mo30771a() {
        this.f84238a = false;
        return this;
    }

    /* JADX INFO: renamed from: b */
    public C24735J mo30772b() {
        this.f84240c = 0L;
        return this;
    }

    /* JADX INFO: renamed from: c */
    public long mo30773c() {
        if (this.f84238a) {
            return this.f84239b;
        }
        throw new IllegalStateException("No deadline");
    }

    /* JADX INFO: renamed from: d */
    public C24735J mo30774d(long j10) {
        this.f84238a = true;
        this.f84239b = j10;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public boolean mo30775e() {
        return this.f84238a;
    }

    /* JADX INFO: renamed from: f */
    public void mo30776f() throws IOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.f84238a && this.f84239b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    /* JADX INFO: renamed from: g */
    public C24735J mo30777g(long j10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        C19981l.m26525g(unit, "unit");
        if (j10 < 0) {
            throw new IllegalArgumentException(C0496J.m865b(j10, "timeout < 0: ").toString());
        }
        this.f84240c = unit.toNanos(j10);
        return this;
    }

    /* JADX INFO: renamed from: wk.J$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C24735J {
        @Override // p939wk.C24735J
        /* JADX INFO: renamed from: g */
        public final C24735J mo30777g(long j10) {
            TimeUnit unit = TimeUnit.MILLISECONDS;
            C19981l.m26525g(unit, "unit");
            return this;
        }

        @Override // p939wk.C24735J
        /* JADX INFO: renamed from: f */
        public final void mo30776f() {
        }

        @Override // p939wk.C24735J
        /* JADX INFO: renamed from: d */
        public final C24735J mo30774d(long j10) {
            return this;
        }
    }
}
