package p839qk;

import kotlin.jvm.internal.C19981l;

/* JADX INFO: renamed from: qk.v */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C22892v {

    /* JADX INFO: renamed from: a */
    public int f76364a;

    /* JADX INFO: renamed from: b */
    public final int[] f76365b = new int[10];

    /* JADX INFO: renamed from: a */
    public final int m29220a() {
        if ((this.f76364a & 128) != 0) {
            return this.f76365b[7];
        }
        return 65535;
    }

    /* JADX INFO: renamed from: b */
    public final void m29221b(C22892v other) {
        C19981l.m26525g(other, "other");
        for (int i10 = 0; i10 < 10; i10++) {
            if (((1 << i10) & other.f76364a) != 0) {
                m29222c(i10, other.f76365b[i10]);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m29222c(int i10, int i11) {
        if (i10 >= 0) {
            int[] iArr = this.f76365b;
            if (i10 >= iArr.length) {
                return;
            }
            this.f76364a = (1 << i10) | this.f76364a;
            iArr[i10] = i11;
        }
    }
}
