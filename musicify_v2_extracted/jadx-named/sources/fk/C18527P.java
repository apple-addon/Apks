package fk;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: fk.P */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C18527P extends AbstractC18544d0<long[]> {

    /* JADX INFO: renamed from: a */
    public long[] f59827a;

    /* JADX INFO: renamed from: b */
    public int f59828b;

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: a */
    public final long[] mo24713a() {
        long[] jArrCopyOf = Arrays.copyOf(this.f59827a, this.f59828b);
        C19981l.m26524f(jArrCopyOf, "copyOf(...)");
        return jArrCopyOf;
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: b */
    public final void mo24714b(int i10) {
        long[] jArr = this.f59827a;
        if (jArr.length < i10) {
            int length = jArr.length * 2;
            if (i10 < length) {
                i10 = length;
            }
            long[] jArrCopyOf = Arrays.copyOf(jArr, i10);
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f59827a = jArrCopyOf;
        }
    }

    @Override // fk.AbstractC18544d0
    /* JADX INFO: renamed from: d */
    public final int mo24715d() {
        return this.f59828b;
    }
}
