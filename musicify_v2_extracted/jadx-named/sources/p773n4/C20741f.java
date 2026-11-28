package p773n4;

import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: renamed from: n4.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20741f extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final String f67355b;

    /* JADX INFO: renamed from: c */
    public final String f67356c;

    /* JADX INFO: renamed from: d */
    public final String f67357d;

    /* JADX INFO: renamed from: e */
    public final byte[] f67358e;

    public C20741f(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.f53949ID);
        this.f67355b = str;
        this.f67356c = str2;
        this.f67357d = str3;
        this.f67358e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20741f.class == obj.getClass()) {
            C20741f c20741f = (C20741f) obj;
            if (Objects.equals(this.f67355b, c20741f.f67355b) && Objects.equals(this.f67356c, c20741f.f67356c) && Objects.equals(this.f67357d, c20741f.f67357d) && Arrays.equals(this.f67358e, c20741f.f67358e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f67355b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f67356c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f67357d;
        return Arrays.hashCode(this.f67358e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p773n4.AbstractC20743h
    public final String toString() {
        return this.f67364a + ": mimeType=" + this.f67355b + ", filename=" + this.f67356c + ", description=" + this.f67357d;
    }
}
