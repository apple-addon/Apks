package wk;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C f82443a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Inflater f82444b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f82445c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f82446d;

    public q(C c10, Inflater inflater) {
        this.f82443a = c10;
        this.f82444b = inflater;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f82446d) {
            return;
        }
        this.f82444b.end();
        this.f82446d = true;
        this.f82443a.close();
    }

    @Override // wk.I
    public final long m0(C6716f sink, long j10) throws IOException {
        long j11;
        kotlin.jvm.internal.l.g(sink, "sink");
        while (j10 >= 0) {
            if (this.f82446d) {
                throw new IllegalStateException("closed");
            }
            C c10 = this.f82443a;
            Inflater inflater = this.f82444b;
            if (j10 == 0) {
                j11 = 0;
            } else {
                try {
                    D dS = sink.S(1);
                    int iMin = (int) Math.min(j10, 8192 - dS.f82382c);
                    if (inflater.needsInput() && !c10.a()) {
                        D d10 = c10.f82377b.f82413a;
                        kotlin.jvm.internal.l.d(d10);
                        int i10 = d10.f82382c;
                        int i11 = d10.f82381b;
                        int i12 = i10 - i11;
                        this.f82445c = i12;
                        inflater.setInput(d10.f82380a, i11, i12);
                    }
                    int iInflate = inflater.inflate(dS.f82380a, dS.f82382c, iMin);
                    int i13 = this.f82445c;
                    if (i13 != 0) {
                        int remaining = i13 - inflater.getRemaining();
                        this.f82445c -= remaining;
                        c10.r(remaining);
                    }
                    if (iInflate > 0) {
                        dS.f82382c += iInflate;
                        j11 = iInflate;
                        sink.f82414b += j11;
                    } else {
                        if (dS.f82381b == dS.f82382c) {
                            sink.f82413a = dS.a();
                            E.a(dS);
                        }
                        j11 = 0;
                    }
                } catch (DataFormatException e10) {
                    throw new IOException(e10);
                }
            }
            if (j11 > 0) {
                return j11;
            }
            if (inflater.finished() || inflater.needsDictionary()) {
                return -1L;
            }
            if (c10.a()) {
                throw new EOFException("source exhausted prematurely");
            }
        }
        throw new IllegalArgumentException(C3.J.b(j10, "byteCount < 0: ").toString());
    }

    @Override // wk.I
    public final J q() {
        return this.f82443a.f82376a.q();
    }
}
