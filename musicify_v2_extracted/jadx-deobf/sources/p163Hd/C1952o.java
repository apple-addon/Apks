package p163Hd;

import java.util.Arrays;
import p101Ed.C1061c;

/* JADX INFO: renamed from: Hd.o */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class C1952o {

    /* JADX INFO: renamed from: a */
    public final C1061c f6340a;

    /* JADX INFO: renamed from: b */
    public final byte[] f6341b;

    public C1952o(C1061c c1061c, byte[] bArr) {
        if (c1061c == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f6340a = c1061c;
        this.f6341b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1952o)) {
            return false;
        }
        C1952o c1952o = (C1952o) obj;
        if (this.f6340a.equals(c1952o.f6340a)) {
            return Arrays.equals(this.f6341b, c1952o.f6341b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6341b) ^ ((this.f6340a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f6340a + ", bytes=[...]}";
    }
}
