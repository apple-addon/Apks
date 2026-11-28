package p450w4;

import C3.K;
import C3.d0;
import D9.o;
import F3.m;
import Yf.b;
import Z3.C2802j;
import Z3.E;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import Z3.M;
import com.google.android.exoplayer2.C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p509z3.B;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class k implements InterfaceC2806n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f80218a;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public M f80223f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f80224g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public byte[] f80222e = d0.f1725f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K f80221d = new K();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final r f80219b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f80220c = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f80225h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long[] f80226i = d0.f1726g;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f80227j = C.TIME_UNSET;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f80228a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final byte[] f80229b;

        public a(long j10, byte[] bArr) {
            this.f80228a = j10;
            this.f80229b = bArr;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return Long.compare(this.f80228a, aVar.f80228a);
        }
    }

    public k(n nVar) {
        this.f80218a = nVar;
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        m.y(this.f80225h == 0);
        M mTrack = interfaceC2808p.track(0, 3);
        this.f80223f = mTrack;
        r rVar = this.f80219b;
        if (rVar != null) {
            mTrack.f(rVar);
            interfaceC2808p.endTracks();
            interfaceC2808p.b(new Z3.C(C.TIME_UNSET, new long[]{0}, new long[]{0}));
        }
        this.f80225h = 1;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: RuntimeException -> 0x00d2, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[Catch: RuntimeException -> 0x00d2, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc A[Catch: RuntimeException -> 0x00d2, LOOP:1: B:39:0x00b6->B:41:0x00bc, LOOP_END, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0080 A[EXC_TOP_SPLITTER, PHI: r15
      0x0080: PHI (r15v3 long) = (r15v4 long), (r15v5 long) binds: [B:32:0x007e, B:29:0x007a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, E e10) throws IOException {
        long j10;
        long j11;
        n.b bVar;
        int i10;
        int i11 = this.f80225h;
        m.y((i11 == 0 || i11 == 5) ? false : true);
        if (this.f80225h == 1) {
            int iI1 = ((C2802j) interfaceC2807o).f28091c != -1 ? b.i1(((C2802j) interfaceC2807o).f28091c) : 1024;
            if (iI1 > this.f80222e.length) {
                this.f80222e = new byte[iI1];
            }
            this.f80224g = 0;
            this.f80225h = 2;
        }
        int i12 = this.f80225h;
        ArrayList arrayList = this.f80220c;
        if (i12 == 2) {
            byte[] bArr = this.f80222e;
            if (bArr.length == this.f80224g) {
                this.f80222e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f80222e;
            int i13 = this.f80224g;
            C2802j c2802j = (C2802j) interfaceC2807o;
            int i14 = c2802j.read(bArr2, i13, bArr2.length - i13);
            if (i14 != -1) {
                this.f80224g += i14;
            }
            long j12 = c2802j.f28091c;
            if (j12 != -1) {
                j10 = -1;
                if (this.f80224g == j12) {
                    try {
                        j11 = this.f80227j;
                        if (j11 != C.TIME_UNSET) {
                            bVar = new n.b(j11, true);
                        } else {
                            bVar = n.b.f80234c;
                        }
                        this.f80218a.b(this.f80222e, 0, this.f80224g, bVar, new o(this, 6));
                        Collections.sort(arrayList);
                        this.f80226i = new long[arrayList.size()];
                        for (i10 = 0; i10 < arrayList.size(); i10++) {
                            this.f80226i[i10] = ((a) arrayList.get(i10)).f80228a;
                        }
                        this.f80222e = d0.f1725f;
                        this.f80225h = 4;
                    } catch (RuntimeException e11) {
                        throw B.a(e11, "SubtitleParser failed.");
                    }
                }
            } else {
                j10 = -1;
            }
            if (i14 == -1) {
                j11 = this.f80227j;
                if (j11 != C.TIME_UNSET) {
                    bVar = new n.b(j11, true);
                } else {
                    bVar = n.b.f80234c;
                }
                this.f80218a.b(this.f80222e, 0, this.f80224g, bVar, new o(this, 6));
                Collections.sort(arrayList);
                this.f80226i = new long[arrayList.size()];
                while (i10 < arrayList.size()) {
                    this.f80226i[i10] = ((a) arrayList.get(i10)).f80228a;
                }
                this.f80222e = d0.f1725f;
                this.f80225h = 4;
            }
        } else {
            j10 = -1;
        }
        if (this.f80225h == 3) {
            if (((C2802j) interfaceC2807o).g(((C2802j) interfaceC2807o).f28091c != j10 ? b.i1(((C2802j) interfaceC2807o).f28091c) : 1024) == -1) {
                long j13 = this.f80227j;
                for (int iF = j13 == C.TIME_UNSET ? 0 : d0.f(this.f80226i, j13, true); iF < arrayList.size(); iF++) {
                    f((a) arrayList.get(iF));
                }
                this.f80225h = 4;
            }
        }
        return this.f80225h == 4 ? -1 : 0;
    }

    public final void f(a aVar) {
        this.f80223f.getClass();
        byte[] bArr = aVar.f80229b;
        int length = bArr.length;
        K k10 = this.f80221d;
        k10.getClass();
        k10.L(bArr, bArr.length);
        this.f80223f.b(length, k10);
        this.f80223f.e(aVar.f80228a, 1, length, 0, null);
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
        if (this.f80225h == 5) {
            return;
        }
        this.f80218a.reset();
        this.f80225h = 5;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        int i10 = this.f80225h;
        m.y((i10 == 0 || i10 == 5) ? false : true);
        this.f80227j = j11;
        if (this.f80225h == 2) {
            this.f80225h = 1;
        }
        if (this.f80225h == 4) {
            this.f80225h = 3;
        }
    }
}
