package p134G4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p521Z3.AbstractC8191e;
import p521Z3.C8196j;

/* JADX INFO: renamed from: G4.G */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1511G extends AbstractC8191e {

    /* JADX INFO: renamed from: G4.G$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements AbstractC8191e.f {

        /* JADX INFO: renamed from: a */
        public final C0506U f4684a;

        /* JADX INFO: renamed from: b */
        public final C0497K f4685b = new C0497K();

        /* JADX INFO: renamed from: c */
        public final int f4686c;

        public a(int i10, C0506U c0506u) {
            this.f4686c = i10;
            this.f4684a = c0506u;
        }

        @Override // p521Z3.AbstractC8191e.f
        /* JADX INFO: renamed from: a */
        public final AbstractC8191e.e mo2606a(C8196j c8196j, long j10) throws IOException {
            long j11;
            long j12 = c8196j.f28489d;
            int iMin = (int) Math.min(112800, c8196j.f28488c - j12);
            C0497K c0497k = this.f4685b;
            c0497k.m880K(iMin);
            c8196j.peekFully(c0497k.f1631a, 0, iMin, false);
            int i10 = c0497k.f1633c;
            long j13 = -1;
            long j14 = -1;
            long j15 = C16311C.TIME_UNSET;
            while (true) {
                if (c0497k.m885a() < 188) {
                    j11 = C16311C.TIME_UNSET;
                    break;
                }
                byte[] bArr = c0497k.f1631a;
                int i11 = c0497k.f1632b;
                while (true) {
                    if (i11 >= i10) {
                        j11 = C16311C.TIME_UNSET;
                        break;
                    }
                    byte b10 = bArr[i11];
                    j11 = C16311C.TIME_UNSET;
                    if (b10 == 71) {
                        break;
                    }
                    i11++;
                }
                int i12 = i11 + 188;
                if (i12 > i10) {
                    break;
                }
                long jM2616e = C1516L.m2616e(c0497k, i11, this.f4686c);
                if (jM2616e != j11) {
                    long jM930b = this.f4684a.m930b(jM2616e);
                    if (jM930b > j10) {
                        return j15 == j11 ? new AbstractC8191e.e(-1, jM930b, j12) : new AbstractC8191e.e(0, C16311C.TIME_UNSET, j12 + j14);
                    }
                    j15 = jM930b;
                    if (100000 + j15 > j10) {
                        return new AbstractC8191e.e(0, C16311C.TIME_UNSET, j12 + ((long) i11));
                    }
                    j14 = i11;
                }
                c0497k.m883N(i12);
                j13 = i12;
            }
            return j15 != j11 ? new AbstractC8191e.e(-2, j15, j12 + j13) : AbstractC8191e.e.f28467d;
        }

        @Override // p521Z3.AbstractC8191e.f
        public final void onSeekFinished() {
            byte[] bArr = C0519d0.f1718f;
            C0497K c0497k = this.f4685b;
            c0497k.getClass();
            c0497k.m881L(bArr, bArr.length);
        }
    }
}
