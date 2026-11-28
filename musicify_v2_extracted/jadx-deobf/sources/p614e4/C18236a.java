package p614e4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.nio.ByteOrder;
import p047C3.C0497K;
import p521Z3.AbstractC8191e;
import p521Z3.C8196j;
import p521Z3.C8205s;
import p521Z3.C8208v;

/* JADX INFO: renamed from: e4.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18236a extends AbstractC8191e {

    /* JADX INFO: renamed from: e4.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements AbstractC8191e.f {

        /* JADX INFO: renamed from: a */
        public final C8208v f58611a;

        /* JADX INFO: renamed from: b */
        public final int f58612b;

        /* JADX INFO: renamed from: c */
        public final C8205s.a f58613c = new C8205s.a();

        public a(C8208v c8208v, int i10) {
            this.f58611a = c8208v;
            this.f58612b = i10;
        }

        @Override // p521Z3.AbstractC8191e.f
        /* JADX INFO: renamed from: a */
        public final AbstractC8191e.e mo2606a(C8196j c8196j, long j10) throws IOException {
            long j11 = c8196j.f28489d;
            long jM24250b = m24250b(c8196j);
            long peekPosition = c8196j.getPeekPosition();
            c8196j.m10725c(Math.max(6, this.f58611a.f28523c), false);
            long jM24250b2 = m24250b(c8196j);
            long peekPosition2 = c8196j.getPeekPosition();
            if (jM24250b > j10 || jM24250b2 <= j10) {
                return jM24250b2 <= j10 ? new AbstractC8191e.e(-2, jM24250b2, peekPosition2) : new AbstractC8191e.e(-1, jM24250b, j11);
            }
            return new AbstractC8191e.e(0, C16311C.TIME_UNSET, peekPosition);
        }

        /* JADX INFO: renamed from: b */
        public final long m24250b(C8196j c8196j) throws IOException {
            long j10;
            long j11;
            C8205s.a aVar;
            C8208v c8208v;
            boolean zM10743a;
            int iM10727e;
            while (true) {
                long peekPosition = c8196j.getPeekPosition();
                j10 = c8196j.f28488c;
                j11 = 6;
                long j12 = j10 - 6;
                aVar = this.f58613c;
                c8208v = this.f58611a;
                if (peekPosition >= j12) {
                    j11 = 6;
                    break;
                }
                long peekPosition2 = c8196j.getPeekPosition();
                C0497K c0497k = new C0497K(17);
                c8196j.peekFully(c0497k.f1631a, 0, 2, false);
                char cM888g = c0497k.m888g(0, ByteOrder.BIG_ENDIAN);
                int i10 = this.f58612b;
                if (cM888g != i10) {
                    c8196j.f28491f = 0;
                    c8196j.m10725c((int) (peekPosition2 - c8196j.f28489d), false);
                    zM10743a = false;
                } else {
                    byte[] bArr = c0497k.f1631a;
                    int i11 = 0;
                    while (i11 < 15 && (iM10727e = c8196j.m10727e(bArr, 2 + i11, 15 - i11)) != -1) {
                        i11 += iM10727e;
                    }
                    c0497k.m882M(i11 + 2);
                    c8196j.f28491f = 0;
                    c8196j.m10725c((int) (peekPosition2 - c8196j.f28489d), false);
                    zM10743a = C8205s.m10743a(c0497k, c8208v, i10, aVar);
                }
                if (zM10743a) {
                    break;
                }
                c8196j.m10725c(1, false);
            }
            if (c8196j.getPeekPosition() < j10 - j11) {
                return aVar.f28518a;
            }
            c8196j.m10725c((int) (j10 - c8196j.getPeekPosition()), false);
            return c8208v.f28530j;
        }
    }
}
