package p274n4;

import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f65713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f65714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f65715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int[] f65716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int[] f65717f;

    public k(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.ID);
        this.f65713b = i10;
        this.f65714c = i11;
        this.f65715d = i12;
        this.f65716e = iArr;
        this.f65717f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && k.class == obj.getClass()) {
            k kVar = (k) obj;
            if (this.f65713b == kVar.f65713b && this.f65714c == kVar.f65714c && this.f65715d == kVar.f65715d && Arrays.equals(this.f65716e, kVar.f65716e) && Arrays.equals(this.f65717f, kVar.f65717f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f65717f) + ((Arrays.hashCode(this.f65716e) + ((((((527 + this.f65713b) * 31) + this.f65714c) * 31) + this.f65715d) * 31)) * 31);
    }
}
