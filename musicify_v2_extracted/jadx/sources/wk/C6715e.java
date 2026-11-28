package wk;

import java.io.EOFException;

/* JADX INFO: renamed from: wk.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C6715e implements G {
    @Override // wk.G
    public final void a0(C6716f source, long j10) throws EOFException {
        kotlin.jvm.internal.l.g(source, "source");
        source.C(j10);
    }

    @Override // wk.G
    public final J q() {
        return J.f82393d;
    }

    @Override // wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    @Override // wk.G, java.io.Flushable
    public final void flush() {
    }
}
