package p193j1;

import java.util.Arrays;
import kotlin.jvm.internal.l;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f59986b;

    public final void a(long j10) {
        if (b(j10)) {
            return;
        }
        int i10 = this.f59985a;
        long[] jArrCopyOf = this.f59986b;
        if (i10 >= jArrCopyOf.length) {
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, Math.max(i10 + 1, jArrCopyOf.length * 2));
            l.f(jArrCopyOf, "copyOf(...)");
            this.f59986b = jArrCopyOf;
        }
        jArrCopyOf[i10] = j10;
        if (i10 >= this.f59985a) {
            this.f59985a = i10 + 1;
        }
    }

    public final boolean b(long j10) {
        int i10 = this.f59985a;
        for (int i11 = 0; i11 < i10; i11++) {
            if (this.f59986b[i11] == j10) {
                return true;
            }
        }
        return false;
    }

    public final void c(long j10) {
        int i10 = this.f59985a;
        int i11 = 0;
        while (i11 < i10) {
            if (j10 == this.f59986b[i11]) {
                int i12 = this.f59985a - 1;
                while (i11 < i12) {
                    long[] jArr = this.f59986b;
                    int i13 = i11 + 1;
                    jArr[i11] = jArr[i13];
                    i11 = i13;
                }
                this.f59985a--;
                return;
            }
            i11++;
        }
    }
}
