package p414u4;

import C3.K;
import C3.d0;
import F3.m;
import Z3.C2802j;
import Z3.F;
import Z3.s;
import Z3.t;
import Z3.u;
import Z3.v;
import java.util.Arrays;
import p509z3.A;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class b extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public v f76429n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f76430o;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public v f76431a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public v.a f76432b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f76433c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f76434d;

        @Override // p414u4.f
        public final long a(C2802j c2802j) {
            long j10 = this.f76434d;
            if (j10 < 0) {
                return -1L;
            }
            long j11 = -(j10 + 2);
            this.f76434d = -1L;
            return j11;
        }

        @Override // p414u4.f
        public final F createSeekMap() {
            m.y(this.f76433c != -1);
            return new u(this.f76431a, this.f76433c);
        }

        @Override // p414u4.f
        public final void startSeek(long j10) {
            long[] jArr = this.f76432b.f28135a;
            this.f76434d = jArr[d0.f(jArr, j10, true)];
        }
    }

    @Override // p414u4.h
    public final long b(K k10) {
        byte[] bArr = k10.f1638a;
        if (bArr[0] != -1) {
            return -1L;
        }
        int i10 = (bArr[2] & 255) >> 4;
        if (i10 == 6 || i10 == 7) {
            k10.O(4);
            k10.I();
        }
        int iB = s.b(i10, k10);
        k10.N(0);
        return iB;
    }

    @Override // p414u4.h
    public final boolean c(K k10, long j10, h.a aVar) {
        byte[] bArr = k10.f1638a;
        v vVar = this.f76429n;
        if (vVar == null) {
            v vVar2 = new v(bArr, 17);
            this.f76429n = vVar2;
            r.a aVarA = vVar2.c(Arrays.copyOfRange(bArr, 9, k10.f1640c), null).a();
            aVarA.f86958m = A.n("audio/ogg");
            aVar.f76465a = new r(aVarA);
            return true;
        }
        byte b10 = bArr[0];
        if ((b10 & 127) != 3) {
            if (b10 != -1) {
                return true;
            }
            a aVar2 = this.f76430o;
            if (aVar2 != null) {
                aVar2.f76433c = j10;
                aVar.f76466b = aVar2;
            }
            aVar.f76465a.getClass();
            return false;
        }
        v.a aVarA2 = t.a(k10);
        v vVar3 = new v(vVar.f28124a, vVar.f28125b, vVar.f28126c, vVar.f28127d, vVar.f28128e, vVar.f28130g, vVar.f28131h, vVar.f28133j, aVarA2, vVar.l);
        this.f76429n = vVar3;
        a aVar3 = new a();
        aVar3.f76431a = vVar3;
        aVar3.f76432b = aVarA2;
        aVar3.f76433c = -1L;
        aVar3.f76434d = -1L;
        this.f76430o = aVar3;
        return true;
    }

    @Override // p414u4.h
    public final void d(boolean z10) {
        super.d(z10);
        if (z10) {
            this.f76429n = null;
            this.f76430o = null;
        }
    }
}
