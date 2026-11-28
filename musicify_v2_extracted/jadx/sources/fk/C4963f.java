package fk;

import java.util.Arrays;

/* JADX INFO: renamed from: fk.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4963f extends d0<boolean[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean[] f58311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58312b;

    @Override // fk.d0
    public final boolean[] a() {
        boolean[] zArrCopyOf = Arrays.copyOf(this.f58311a, this.f58312b);
        kotlin.jvm.internal.l.f(zArrCopyOf, "copyOf(...)");
        return zArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        boolean[] zArr = this.f58311a;
        if (zArr.length < i10) {
            int length = zArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, i10);
            kotlin.jvm.internal.l.f(zArrCopyOf, "copyOf(...)");
            this.f58311a = zArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58312b;
    }
}
