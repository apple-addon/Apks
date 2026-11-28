package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class l0 extends d0<short[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public short[] f58330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58331b;

    @Override // fk.d0
    public final short[] a() {
        short[] sArrCopyOf = Arrays.copyOf(this.f58330a, this.f58331b);
        kotlin.jvm.internal.l.f(sArrCopyOf, "copyOf(...)");
        return sArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        short[] sArr = this.f58330a;
        if (sArr.length < i10) {
            int length = sArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            short[] sArrCopyOf = Arrays.copyOf(sArr, i10);
            kotlin.jvm.internal.l.f(sArrCopyOf, "copyOf(...)");
            this.f58330a = sArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58331b;
    }
}
