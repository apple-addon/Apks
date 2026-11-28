package p029B7;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: B7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C0257b {

    /* JADX INFO: renamed from: a */
    public final InterfaceC0256a f907a;

    /* JADX INFO: renamed from: b */
    public final boolean f908b;

    public C0257b(InterfaceC0256a interfaceC0256a, boolean z10) {
        this.f907a = interfaceC0256a;
        this.f908b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0257b)) {
            return false;
        }
        C0257b c0257b = (C0257b) obj;
        return C19981l.m26521c(this.f907a, c0257b.f907a) && this.f908b == c0257b.f908b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f908b) + (this.f907a.hashCode() * 31);
    }

    public final String toString() {
        return "CollectionArtworkData(content=" + this.f907a + ", titleInImage=" + this.f908b + ")";
    }
}
