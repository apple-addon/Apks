package I;

import com.apple.android.music.playback.BR;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class R0<T> implements A<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f6669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final B f6671c;

    public R0() {
        this(0, (B) null, 7);
    }

    @Override // I.InterfaceC1249l
    public final j1 a(S0 s10) {
        return new w1(this.f6669a, this.f6670b, this.f6671c);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof R0) {
            R0 r10 = (R0) obj;
            if (r10.f6669a == this.f6669a && r10.f6670b == this.f6670b && kotlin.jvm.internal.l.c(r10.f6671c, this.f6671c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f6671c.hashCode() + (this.f6669a * 31)) * 31) + this.f6670b;
    }

    public R0(int i10, B b10, int i11) {
        this((i11 & 1) != 0 ? BR.negativeOptionDrawable : i10, 0, (i11 & 4) != 0 ? D.f6594a : b10);
    }

    @Override // I.A, I.InterfaceC1249l
    public final n1 a(S0 s10) {
        return new w1(this.f6669a, this.f6670b, this.f6671c);
    }

    public R0(int i10, int i11, B b10) {
        this.f6669a = i10;
        this.f6670b = i11;
        this.f6671c = b10;
    }
}
