package Id;

import Hd.p;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f7595a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7596b;

    public a() {
        throw null;
    }

    public a(ArrayList arrayList, byte[] bArr) {
        this.f7595a = arrayList;
        this.f7596b = bArr;
    }

    @Override // Id.f
    public final Iterable<p> a() {
        return this.f7595a;
    }

    @Override // Id.f
    public final byte[] b() {
        return this.f7596b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f7595a.equals(fVar.a())) {
            return Arrays.equals(this.f7596b, fVar instanceof a ? ((a) fVar).f7596b : fVar.b());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7596b) ^ ((this.f7595a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f7595a + ", extras=" + Arrays.toString(this.f7596b) + "}";
    }
}
