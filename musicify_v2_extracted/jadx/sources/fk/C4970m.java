package fk;

import java.util.Arrays;

/* JADX INFO: renamed from: fk.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C4970m extends d0<char[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public char[] f58332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58333b;

    @Override // fk.d0
    public final char[] a() {
        char[] cArrCopyOf = Arrays.copyOf(this.f58332a, this.f58333b);
        kotlin.jvm.internal.l.f(cArrCopyOf, "copyOf(...)");
        return cArrCopyOf;
    }

    @Override // fk.d0
    public final void b(int i10) {
        char[] cArr = this.f58332a;
        if (cArr.length < i10) {
            int length = cArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            char[] cArrCopyOf = Arrays.copyOf(cArr, i10);
            kotlin.jvm.internal.l.f(cArrCopyOf, "copyOf(...)");
            this.f58332a = cArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58333b;
    }
}
