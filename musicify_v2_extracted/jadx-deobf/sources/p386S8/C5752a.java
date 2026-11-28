package p386S8;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: S8.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C5752a {

    /* JADX INFO: renamed from: a */
    public final byte[] f19429a;

    /* JADX INFO: renamed from: b */
    public final byte[] f19430b;

    public C5752a(byte[] bArr, byte[] bArr2) {
        this.f19429a = bArr;
        this.f19430b = bArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5752a)) {
            return false;
        }
        C5752a c5752a = (C5752a) obj;
        return C19981l.m26521c(this.f19429a, c5752a.f19429a) && C19981l.m26521c(this.f19430b, c5752a.f19430b);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f19430b) + (Arrays.hashCode(this.f19429a) * 31);
    }

    public final String toString() {
        return super.toString() + " mid.size=" + this.f19429a.length + " otp.size=" + this.f19430b.length;
    }
}
