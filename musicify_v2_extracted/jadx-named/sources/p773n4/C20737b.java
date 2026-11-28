package p773n4;

import java.util.Arrays;
import p195J3.C2448C;

/* JADX INFO: renamed from: n4.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20737b extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final byte[] f67340b;

    public C20737b(String str, byte[] bArr) {
        super(str);
        this.f67340b = bArr;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20737b.class == obj.getClass()) {
            C20737b c20737b = (C20737b) obj;
            if (this.f67364a.equals(c20737b.f67364a) && Arrays.equals(this.f67340b, c20737b.f67340b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f67340b) + C2448C.m3853a(527, 31, this.f67364a);
    }
}
