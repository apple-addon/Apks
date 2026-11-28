package Hd;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes3.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ed.c f6286a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f6287b;

    public o(Ed.c cVar, byte[] bArr) {
        if (cVar == null) {
            throw new NullPointerException("encoding is null");
        }
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        }
        this.f6286a = cVar;
        this.f6287b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (this.f6286a.equals(oVar.f6286a)) {
            return Arrays.equals(this.f6287b, oVar.f6287b);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f6287b) ^ ((this.f6286a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "EncodedPayload{encoding=" + this.f6286a + ", bytes=[...]}";
    }
}
