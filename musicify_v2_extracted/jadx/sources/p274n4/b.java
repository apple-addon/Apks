package p274n4;

import J3.C;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f65684b;

    public b(String str, byte[] bArr) {
        super(str);
        this.f65684b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (this.f65708a.equals(bVar.f65708a) && Arrays.equals(this.f65684b, bVar.f65684b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f65684b) + C.a(527, 31, this.f65708a);
    }
}
