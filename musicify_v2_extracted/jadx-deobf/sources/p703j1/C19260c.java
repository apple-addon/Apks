package p703j1;

import java.util.Arrays;
import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: j1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19260c {

    /* JADX INFO: renamed from: a */
    public int f61555a;

    /* JADX INFO: renamed from: b */
    public long[] f61556b;

    /* JADX INFO: renamed from: a */
    public final void m25613a(long j10) {
        if (m25614b(j10)) {
            return;
        }
        int i10 = this.f61555a;
        long[] jArrCopyOf = this.f61556b;
        if (i10 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i10 + 1, jArrCopyOf.length * 2));
            C19981l.m26524f(jArrCopyOf, "copyOf(...)");
            this.f61556b = jArrCopyOf;
        }
        jArrCopyOf[i10] = j10;
        if (i10 >= this.f61555a) {
            this.f61555a = i10 + 1;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25614b(long j10) {
        int i10 = this.f61555a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f61556b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public final void m25615c(long j10) {
        int i10 = this.f61555a;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f61556b[i11]) {
                int i12 = this.f61555a - 1;
                while (i11 < i12) {
                    long[] jArr = this.f61556b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f61555a--;
                return;
            }
            i11++;
        }
    }
}
