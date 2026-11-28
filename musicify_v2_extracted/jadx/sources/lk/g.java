package lk;

import java.io.EOFException;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.internal.n;
import p308oi.l;
import wk.C6716f;
import wk.G;
import wk.m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f64604b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f64605c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public g(G delegate, l<? super IOException, Unit> lVar) {
        super(delegate);
        kotlin.jvm.internal.l.g(delegate, "delegate");
        this.f64604b = (n) lVar;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // wk.m, wk.G
    public final void a0(C6716f source, long j10) throws EOFException {
        kotlin.jvm.internal.l.g(source, "source");
        if (this.f64605c) {
            source.C(j10);
            return;
        }
        try {
            super.a0(source, j10);
        } catch (IOException e10) {
            this.f64605c = true;
            this.f64604b.invoke(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // wk.m, wk.G, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f64605c) {
            return;
        }
        try {
            super.close();
        } catch (IOException e10) {
            this.f64605c = true;
            this.f64604b.invoke(e10);
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [kotlin.jvm.internal.n, oi.l] */
    @Override // wk.m, wk.G, java.io.Flushable
    public final void flush() {
        if (this.f64605c) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e10) {
            this.f64605c = true;
            this.f64604b.invoke(e10);
        }
    }
}
