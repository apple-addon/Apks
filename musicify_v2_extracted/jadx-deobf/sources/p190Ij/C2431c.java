package p190Ij;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: Ij.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2431c implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a */
    public long f7921a;

    /* JADX INFO: renamed from: b */
    public long f7922b;

    public C2431c(long j10, long j11) {
        this.f7921a = j10;
        this.f7922b = j11;
    }

    private final Object readResolve() {
        long j10 = this.f7921a;
        long j11 = this.f7922b;
        return (j10 == 0 && j11 == 0) ? C2429a.f7918c : new C2429a(j10, j11);
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) {
        C19981l.m26525g(input, "input");
        this.f7921a = input.readLong();
        this.f7922b = input.readLong();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        C19981l.m26525g(output, "output");
        output.writeLong(this.f7921a);
        output.writeLong(this.f7922b);
    }

    public C2431c() {
        this(0L, 0L);
    }
}
