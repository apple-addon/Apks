package qk;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f74646a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f74647b = new int[10];

    public final int a() {
        if ((this.f74646a & 128) != 0) {
            return this.f74647b[7];
        }
        return 65535;
    }

    public final void b(v other) {
        kotlin.jvm.internal.l.g(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (((1 << i10) & other.f74646a) != 0) {
                c(i10, other.f74647b[i10]);
            }
        }
    }

    public final void c(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f74647b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f74646a = (1 << i10) | this.f74646a;
            iArr[i10] = i11;
        }
    }
}
