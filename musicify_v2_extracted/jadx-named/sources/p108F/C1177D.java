package p108F;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: F.D */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1177D extends AbstractC1221p {
    public C1177D(int i10) {
        this.f3671a = i10 == 0 ? C1225t.f3683a : new long[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m2008a(long j10) {
        int i10 = this.f3672b + 1;
        long[] jArr = this.f3671a;
        if (jArr.length < i10) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i10, (jArr.length * 3) / 2));
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f3671a = jArrCopyOf;
        }
        long[] jArr2 = this.f3671a;
        int i11 = this.f3672b;
        jArr2[i11] = j10;
        this.f3672b = i11 + 1;
    }
}
