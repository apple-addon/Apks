package lk;

import java.io.IOException;
import java.util.concurrent.TimeUnit;
import jk.C5164c;
import kotlin.jvm.internal.l;
import wk.B;
import wk.C6716f;
import wk.I;
import wk.InterfaceC6718h;
import wk.J;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f64552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ InterfaceC6718h f64553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C5164c.d f64554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ B f64555d;

    public b(InterfaceC6718h interfaceC6718h, C5164c.d dVar, B b10) {
        this.f64553b = interfaceC6718h;
        this.f64554c = dVar;
        this.f64555d = b10;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (!this.f64552a) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            if (!kk.b.h(this)) {
                this.f64552a = true;
                this.f64554c.a();
            }
        }
        this.f64553b.close();
    }

    @Override // wk.I
    public final long m0(C6716f sink, long j10) throws Throwable {
        l.g(sink, "sink");
        try {
            long jM0 = this.f64553b.m0(sink, j10);
            B b10 = this.f64555d;
            if (jM0 == -1) {
                if (!this.f64552a) {
                    this.f64552a = true;
                    b10.close();
                }
                return -1L;
            }
            sink.c(b10.f82374b, sink.f82414b - jM0, jM0);
            b10.a();
            return jM0;
        } catch (IOException e10) {
            if (this.f64552a) {
                throw e10;
            }
            this.f64552a = true;
            this.f64554c.a();
            throw e10;
        }
    }

    @Override // wk.I
    public final J q() {
        return this.f64553b.q();
    }
}
