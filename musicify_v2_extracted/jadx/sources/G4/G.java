package G4;

import C3.U;
import C3.d0;
import Z3.AbstractC2797e;
import Z3.C2802j;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class G extends AbstractC2797e {

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements AbstractC2797e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U f4663a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final C3.K f4664b = new C3.K();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f4665c;

        public a(int i10, U u9) {
            this.f4665c = i10;
            this.f4663a = u9;
        }

        @Override // Z3.AbstractC2797e.f
        public final AbstractC2797e.C0311e a(C2802j c2802j, long j10) throws IOException {
            long j11;
            long j12 = c2802j.f28092d;
            int iMin = (int) Math.min(112800, c2802j.f28091c - j12);
            C3.K k10 = this.f4664b;
            k10.K(iMin);
            c2802j.peekFully(k10.f1638a, 0, iMin, false);
            int i10 = k10.f1640c;
            long j13 = -1;
            long j14 = -1;
            long j15 = com.google.android.exoplayer2.C.TIME_UNSET;
            while (true) {
                if (k10.a() < 188) {
                    j11 = com.google.android.exoplayer2.C.TIME_UNSET;
                    break;
                }
                byte[] bArr = k10.f1638a;
                int i11 = k10.f1639b;
                while (true) {
                    if (i11 >= i10) {
                        j11 = com.google.android.exoplayer2.C.TIME_UNSET;
                        break;
                    }
                    byte b10 = bArr[i11];
                    j11 = com.google.android.exoplayer2.C.TIME_UNSET;
                    if (b10 == 71) {
                        break;
                    }
                    i11++;
                }
                int i12 = i11 + 188;
                if (i12 > i10) {
                    break;
                }
                long jE = L.e(k10, i11, this.f4665c);
                if (jE != j11) {
                    long jB = this.f4663a.b(jE);
                    if (jB > j10) {
                        return j15 == j11 ? new AbstractC2797e.C0311e(-1, jB, j12) : new AbstractC2797e.C0311e(0, com.google.android.exoplayer2.C.TIME_UNSET, j12 + j14);
                    }
                    j15 = jB;
                    if (100000 + j15 > j10) {
                        return new AbstractC2797e.C0311e(0, com.google.android.exoplayer2.C.TIME_UNSET, j12 + ((long) i11));
                    }
                    j14 = i11;
                }
                k10.N(i12);
                j13 = i12;
            }
            return j15 != j11 ? new AbstractC2797e.C0311e(-2, j15, j12 + j13) : AbstractC2797e.C0311e.f28070d;
        }

        @Override // Z3.AbstractC2797e.f
        public final void onSeekFinished() {
            byte[] bArr = d0.f1725f;
            C3.K k10 = this.f4664b;
            k10.getClass();
            k10.L(bArr, bArr.length);
        }
    }
}
