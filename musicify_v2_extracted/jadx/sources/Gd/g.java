package Gd;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class g extends q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f5364a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f5365b;

    public g(byte[] bArr, byte[] bArr2) {
        this.f5364a = bArr;
        this.f5365b = bArr2;
    }

    @Override // Gd.q
    public final byte[] a() {
        return this.f5364a;
    }

    @Override // Gd.q
    public final byte[] b() {
        return this.f5365b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        boolean z10 = qVar instanceof g;
        if (Arrays.equals(this.f5364a, z10 ? ((g) qVar).f5364a : qVar.a())) {
            return Arrays.equals(this.f5365b, z10 ? ((g) qVar).f5365b : qVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5365b) ^ ((Arrays.hashCode(this.f5364a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f5364a) + ", encryptedBlob=" + Arrays.toString(this.f5365b) + "}";
    }
}
