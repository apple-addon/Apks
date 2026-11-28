package S8;

import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f19182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f19183b;

    public a(byte[] bArr, byte[] bArr2) {
        this.f19182a = bArr;
        this.f19183b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return l.c(this.f19182a, aVar.f19182a) && l.c(this.f19183b, aVar.f19183b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19183b) + (Arrays.hashCode(this.f19182a) * 31);
    }

    public final String toString() {
        return super.toString() + " mid.size=" + this.f19182a.length + " otp.size=" + this.f19183b.length;
    }
}
