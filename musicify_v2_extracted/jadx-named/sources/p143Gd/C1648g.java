package p143Gd;

import java.util.Arrays;

/* JADX INFO: renamed from: Gd.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1648g extends AbstractC1658q {

    /* JADX INFO: renamed from: a */
    public final byte[] f5405a;

    /* JADX INFO: renamed from: b */
    public final byte[] f5406b;

    public C1648g(byte[] bArr, byte[] bArr2) {
        this.f5405a = bArr;
        this.f5406b = bArr2;
    }

    @Override // p143Gd.AbstractC1658q
    /* JADX INFO: renamed from: a */
    public final byte[] mo2770a() {
        return this.f5405a;
    }

    @Override // p143Gd.AbstractC1658q
    /* JADX INFO: renamed from: b */
    public final byte[] mo2771b() {
        return this.f5406b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC1658q)) {
            return false;
        }
        AbstractC1658q abstractC1658q = (AbstractC1658q) obj;
        boolean z10 = abstractC1658q instanceof C1648g;
        if (Arrays.equals(this.f5405a, z10 ? ((C1648g) abstractC1658q).f5405a : abstractC1658q.mo2770a())) {
            return Arrays.equals(this.f5406b, z10 ? ((C1648g) abstractC1658q).f5406b : abstractC1658q.mo2771b());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f5406b) ^ ((Arrays.hashCode(this.f5405a) ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ExperimentIds{clearBlob=" + Arrays.toString(this.f5405a) + ", encryptedBlob=" + Arrays.toString(this.f5406b) + "}";
    }
}
