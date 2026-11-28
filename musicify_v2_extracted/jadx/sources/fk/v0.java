package fk;

import java.util.Arrays;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class v0 extends d0<p020ai.A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f58365a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f58366b;

    @Override // fk.d0
    public final p020ai.A a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f58365a, this.f58366b);
        kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
        return new p020ai.A(jArrCopyOf);
    }

    @Override // fk.d0
    public final void b(int i10) {
        long[] jArr = this.f58365a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            kotlin.jvm.internal.l.f(jArrCopyOf, "copyOf(...)");
            this.f58365a = jArrCopyOf;
        }
    }

    @Override // fk.d0
    public final int d() {
        return this.f58366b;
    }
}
