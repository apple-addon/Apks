package p521Z3;

import p118F9.C1365k;

/* JADX INFO: renamed from: Z3.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8177G {

    /* JADX INFO: renamed from: c */
    public static final C8177G f28375c = new C8177G(0, 0);

    /* JADX INFO: renamed from: a */
    public final long f28376a;

    /* JADX INFO: renamed from: b */
    public final long f28377b;

    public C8177G(long j10, long j11) {
        this.f28376a = j10;
        this.f28377b = j11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C8177G.class == obj.getClass()) {
            C8177G c8177g = (C8177G) obj;
            if (this.f28376a == c8177g.f28376a && this.f28377b == c8177g.f28377b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (((int) this.f28376a) * 31) + ((int) this.f28377b);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[timeUs=");
        sb2.append(this.f28376a);
        sb2.append(", position=");
        return C1365k.m2298b(this.f28377b, "]", sb2);
    }
}
