package wk;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class o extends J {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J f82437e;

    public o(J delegate) {
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f82437e = delegate;
    }

    @Override // wk.J
    public final J a() {
        return this.f82437e.a();
    }

    @Override // wk.J
    public final J b() {
        return this.f82437e.b();
    }

    @Override // wk.J
    public final long c() {
        return this.f82437e.c();
    }

    @Override // wk.J
    public final J d(long j10) {
        return this.f82437e.d(j10);
    }

    @Override // wk.J
    public final boolean e() {
        return this.f82437e.e();
    }

    @Override // wk.J
    public final void f() throws IOException {
        this.f82437e.f();
    }

    @Override // wk.J
    public final J g(long j10) {
        TimeUnit unit = TimeUnit.MILLISECONDS;
        kotlin.jvm.internal.l.g(unit, "unit");
        return this.f82437e.g(j10);
    }
}
