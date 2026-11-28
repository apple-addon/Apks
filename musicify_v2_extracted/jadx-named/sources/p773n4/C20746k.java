package p773n4;

import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import java.util.Arrays;

/* JADX INFO: renamed from: n4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C20746k extends AbstractC20743h {

    /* JADX INFO: renamed from: b */
    public final int f67369b;

    /* JADX INFO: renamed from: c */
    public final int f67370c;

    /* JADX INFO: renamed from: d */
    public final int f67371d;

    /* JADX INFO: renamed from: e */
    public final int[] f67372e;

    /* JADX INFO: renamed from: f */
    public final int[] f67373f;

    public C20746k(int i10, int i11, int i12, int[] iArr, int[] iArr2) {
        super(MlltFrame.f53952ID);
        this.f67369b = i10;
        this.f67370c = i11;
        this.f67371d = i12;
        this.f67372e = iArr;
        this.f67373f = iArr2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C20746k.class == obj.getClass()) {
            C20746k c20746k = (C20746k) obj;
            if (this.f67369b == c20746k.f67369b && this.f67370c == c20746k.f67370c && this.f67371d == c20746k.f67371d && Arrays.equals(this.f67372e, c20746k.f67372e) && Arrays.equals(this.f67373f, c20746k.f67373f)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f67373f) + ((Arrays.hashCode(this.f67372e) + ((((((527 + this.f67369b) * 31) + this.f67370c) * 31) + this.f67371d) * 31)) * 31);
    }
}
