package Ij;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f7832a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f7833b;

    public c(long j10, long j11) {
        this.f7832a = j10;
        this.f7833b = j11;
    }

    private final Object readResolve() {
        long j10 = this.f7832a;
        long j11 = this.f7833b;
        return (j10 == 0 && j11 == 0) ? a.f7829c : new a(j10, j11);
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        l.g(input, "input");
        this.f7832a = input.readLong();
        this.f7833b = input.readLong();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        l.g(output, "output");
        output.writeLong(this.f7832a);
        output.writeLong(this.f7833b);
    }

    public c() {
        this(0L, 0L);
    }
}
