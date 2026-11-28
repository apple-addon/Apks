package p094e4;

import C3.K;
import Z3.AbstractC2797e;
import Z3.C2802j;
import Z3.s;
import Z3.v;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.nio.ByteOrder;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends AbstractC2797e {

    /* JADX INFO: renamed from: e4.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0668a implements AbstractC2797e.f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final v f57097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f57098b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final s.a f57099c = new s.a();

        public C0668a(v vVar, int i10) {
            this.f57097a = vVar;
            this.f57098b = i10;
        }

        @Override // Z3.AbstractC2797e.f
        public final AbstractC2797e.C0311e a(C2802j c2802j, long j10) throws IOException {
            long j11 = c2802j.f28092d;
            long jB = b(c2802j);
            long peekPosition = c2802j.getPeekPosition();
            c2802j.c(Math.max(6, this.f57097a.f28126c), false);
            long jB2 = b(c2802j);
            long peekPosition2 = c2802j.getPeekPosition();
            if (jB > j10 || jB2 <= j10) {
                return jB2 <= j10 ? new AbstractC2797e.C0311e(-2, jB2, peekPosition2) : new AbstractC2797e.C0311e(-1, jB, j11);
            }
            return new AbstractC2797e.C0311e(0, C.TIME_UNSET, peekPosition);
        }

        public final long b(C2802j c2802j) throws IOException {
            long j10;
            long j11;
            s.a aVar;
            v vVar;
            boolean zA;
            int iE;
            while (true) {
                long peekPosition = c2802j.getPeekPosition();
                j10 = c2802j.f28091c;
                j11 = 6;
                long j12 = j10 - 6;
                aVar = this.f57099c;
                vVar = this.f57097a;
                if (peekPosition >= j12) {
                    j11 = 6;
                    break;
                }
                long peekPosition2 = c2802j.getPeekPosition();
                K k10 = new K(17);
                c2802j.peekFully(k10.f1638a, 0, 2, false);
                char cG = k10.g(0, ByteOrder.BIG_ENDIAN);
                int i10 = this.f57098b;
                if (cG != i10) {
                    c2802j.f28094f = 0;
                    c2802j.c((int) (peekPosition2 - c2802j.f28092d), false);
                    zA = false;
                } else {
                    byte[] bArr = k10.f1638a;
                    int i11 = 0;
                    while (i11 < 15 && (iE = c2802j.e(bArr, 2 + i11, 15 - i11)) != -1) {
                        i11 += iE;
                    }
                    k10.M(i11 + 2);
                    c2802j.f28094f = 0;
                    c2802j.c((int) (peekPosition2 - c2802j.f28092d), false);
                    zA = s.a(k10, vVar, i10, aVar);
                }
                if (zA) {
                    break;
                }
                c2802j.c(1, false);
            }
            if (c2802j.getPeekPosition() < j10 - j11) {
                return aVar.f28121a;
            }
            c2802j.c((int) (j10 - c2802j.getPeekPosition()), false);
            return vVar.f28133j;
        }
    }
}
