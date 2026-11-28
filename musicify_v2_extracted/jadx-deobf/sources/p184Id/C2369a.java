package p184Id;

import java.util.ArrayList;
import java.util.Arrays;
import p163Hd.AbstractC1953p;

/* JADX INFO: renamed from: Id.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C2369a extends AbstractC2374f {

    /* JADX INFO: renamed from: a */
    public final ArrayList f7675a;

    /* JADX INFO: renamed from: b */
    public final byte[] f7676b;

    public C2369a() {
        throw null;
    }

    public C2369a(ArrayList arrayList, byte[] bArr) {
        this.f7675a = arrayList;
        this.f7676b = bArr;
    }

    @Override // p184Id.AbstractC2374f
    /* JADX INFO: renamed from: a */
    public final Iterable<AbstractC1953p> mo3736a() {
        return this.f7675a;
    }

    @Override // p184Id.AbstractC2374f
    /* JADX INFO: renamed from: b */
    public final byte[] mo3737b() {
        return this.f7676b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC2374f)) {
            return false;
        }
        AbstractC2374f abstractC2374f = (AbstractC2374f) obj;
        if (this.f7675a.equals(abstractC2374f.mo3736a())) {
            return Arrays.equals(this.f7676b, abstractC2374f instanceof C2369a ? ((C2369a) abstractC2374f).f7676b : abstractC2374f.mo3737b());
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f7676b) ^ ((this.f7675a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "BackendRequest{events=" + this.f7675a + ", extras=" + Arrays.toString(this.f7676b) + "}";
    }
}
