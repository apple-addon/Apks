package p274n4;

import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f65699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f65700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f65701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte[] f65702e;

    public f(String str, String str2, String str3, byte[] bArr) {
        super(GeobFrame.ID);
        this.f65699b = str;
        this.f65700c = str2;
        this.f65701d = str3;
        this.f65702e = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && f.class == obj.getClass()) {
            f fVar = (f) obj;
            if (Objects.equals(this.f65699b, fVar.f65699b) && Objects.equals(this.f65700c, fVar.f65700c) && Objects.equals(this.f65701d, fVar.f65701d) && Arrays.equals(this.f65702e, fVar.f65702e)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.f65699b;
        int iHashCode = (527 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f65700c;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.f65701d;
        return Arrays.hashCode(this.f65702e) + ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31);
    }

    @Override // p274n4.h
    public final String toString() {
        return this.f65708a + ": mimeType=" + this.f65699b + ", filename=" + this.f65700c + ", description=" + this.f65701d;
    }
}
