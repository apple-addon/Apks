package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class P extends d0<long[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f58277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58278b;

    @Override // fk.d0
    public final long[] a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f58277a, this.f58278b);
        kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        long[] jArr = this.f58277a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
            this.f58277a = jArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58278b;
    }
}
