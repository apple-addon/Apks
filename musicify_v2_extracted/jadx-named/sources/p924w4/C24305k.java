package p924w4;

import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import p047C3.C0497K;
import p047C3.C0519d0;
import p075D9.C0838o;
import p112F3.C1255m;
import p512Yf.C7992b;
import p521Z3.C8173C;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p987z3.C25701B;
import p987z3.C25739r;

/* JADX INFO: renamed from: w4.k */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C24305k implements InterfaceC8200n {

    /* JADX INFO: renamed from: a */
    public final InterfaceC24308n f82045a;

    /* JADX INFO: renamed from: f */
    public InterfaceC8183M f82050f;

    /* JADX INFO: renamed from: g */
    public int f82051g;

    /* JADX INFO: renamed from: e */
    public byte[] f82049e = C0519d0.f1718f;

    /* JADX INFO: renamed from: d */
    public final C0497K f82048d = new C0497K();

    /* JADX INFO: renamed from: b */
    public final C25739r f82046b = null;

    /* JADX INFO: renamed from: c */
    public final ArrayList f82047c = new ArrayList();

    /* JADX INFO: renamed from: h */
    public int f82052h = 0;

    /* JADX INFO: renamed from: i */
    public long[] f82053i = C0519d0.f1719g;

    /* JADX INFO: renamed from: j */
    public long f82054j = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: w4.k$a */
    /* JADX INFO: compiled from: MusicApp */
    public static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a */
        public final long f82055a;

        /* JADX INFO: renamed from: b */
        public final byte[] f82056b;

        public a(long j10, byte[] bArr) {
            this.f82055a = j10;
            this.f82056b = bArr;
        }

        @Override // java.lang.Comparable
        public final int compareTo(a aVar) {
            return Long.compare(this.f82055a, aVar.f82055a);
        }
    }

    public C24305k(InterfaceC24308n interfaceC24308n) {
        this.f82045a = interfaceC24308n;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        C1255m.m2211y(this.f82052h == 0);
        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(0, 3);
        this.f82050f = interfaceC8183MTrack;
        C25739r c25739r = this.f82046b;
        if (c25739r != null) {
            interfaceC8183MTrack.mo5385f(c25739r);
            interfaceC8202p.endTracks();
            interfaceC8202p.mo5365b(new C8173C(C16311C.TIME_UNSET, new long[]{0}, new long[]{0}));
        }
        this.f82052h = 1;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0086 A[Catch: RuntimeException -> 0x00d2, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x008e A[Catch: RuntimeException -> 0x00d2, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bc A[Catch: RuntimeException -> 0x00d2, LOOP:1: B:39:0x00b6->B:41:0x00bc, LOOP_END, TryCatch #0 {RuntimeException -> 0x00d2, blocks: (B:33:0x0080, B:35:0x0086, B:38:0x0091, B:39:0x00b6, B:41:0x00bc, B:42:0x00cb, B:37:0x008e), top: B:68:0x0080 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0080 A[EXC_TOP_SPLITTER, PHI: r15
      0x0080: PHI (r15v3 long) = (r15v4 long), (r15v5 long) binds: [B:32:0x007e, B:29:0x007a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        long j10;
        long j11;
        InterfaceC24308n.b bVar;
        int i10;
        int i11 = this.f82052h;
        C1255m.m2211y((i11 == 0 || i11 == 5) ? false : true);
        if (this.f82052h == 1) {
            int iM10449i1 = ((C8196j) interfaceC8201o).f28488c != -1 ? C7992b.m10449i1(((C8196j) interfaceC8201o).f28488c) : 1024;
            if (iM10449i1 > this.f82049e.length) {
                this.f82049e = new byte[iM10449i1];
            }
            this.f82051g = 0;
            this.f82052h = 2;
        }
        int i12 = this.f82052h;
        ArrayList arrayList = this.f82047c;
        if (i12 == 2) {
            byte[] bArr = this.f82049e;
            if (bArr.length == this.f82051g) {
                this.f82049e = Arrays.copyOf(bArr, bArr.length + 1024);
            }
            byte[] bArr2 = this.f82049e;
            int i13 = this.f82051g;
            C8196j c8196j = (C8196j) interfaceC8201o;
            int i14 = c8196j.read(bArr2, i13, bArr2.length - i13);
            if (i14 != -1) {
                this.f82051g += i14;
            }
            long j12 = c8196j.f28488c;
            if (j12 != -1) {
                j10 = -1;
                if (this.f82051g == j12) {
                    try {
                        j11 = this.f82054j;
                        if (j11 != C16311C.TIME_UNSET) {
                            bVar = new InterfaceC24308n.b(j11, true);
                        } else {
                            bVar = InterfaceC24308n.b.f82061c;
                        }
                        this.f82045a.mo182b(this.f82049e, 0, this.f82051g, bVar, new C0838o(this, 6));
                        Collections.sort(arrayList);
                        this.f82053i = new long[arrayList.size()];
                        for (i10 = 0; i10 < arrayList.size(); i10++) {
                            this.f82053i[i10] = ((a) arrayList.get(i10)).f82055a;
                        }
                        this.f82049e = C0519d0.f1718f;
                        this.f82052h = 4;
                    } catch (RuntimeException e10) {
                        throw C25701B.m32071a(e10, "SubtitleParser failed.");
                    }
                }
            } else {
                j10 = -1;
            }
            if (i14 == -1) {
                j11 = this.f82054j;
                if (j11 != C16311C.TIME_UNSET) {
                    bVar = new InterfaceC24308n.b(j11, true);
                } else {
                    bVar = InterfaceC24308n.b.f82061c;
                }
                this.f82045a.mo182b(this.f82049e, 0, this.f82051g, bVar, new C0838o(this, 6));
                Collections.sort(arrayList);
                this.f82053i = new long[arrayList.size()];
                while (i10 < arrayList.size()) {
                    this.f82053i[i10] = ((a) arrayList.get(i10)).f82055a;
                }
                this.f82049e = C0519d0.f1718f;
                this.f82052h = 4;
            }
        } else {
            j10 = -1;
        }
        if (this.f82052h == 3) {
            if (((C8196j) interfaceC8201o).m10729g(((C8196j) interfaceC8201o).f28488c != j10 ? C7992b.m10449i1(((C8196j) interfaceC8201o).f28488c) : 1024) == -1) {
                long j13 = this.f82054j;
                for (int iM992f = j13 == C16311C.TIME_UNSET ? 0 : C0519d0.m992f(this.f82053i, j13, true); iM992f < arrayList.size(); iM992f++) {
                    m30521f((a) arrayList.get(iM992f));
                }
                this.f82052h = 4;
            }
        }
        return this.f82052h == 4 ? -1 : 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m30521f(a aVar) {
        this.f82050f.getClass();
        byte[] bArr = aVar.f82056b;
        int length = bArr.length;
        C0497K c0497k = this.f82048d;
        c0497k.getClass();
        c0497k.m881L(bArr, bArr.length);
        this.f82050f.mo7219b(length, c0497k);
        this.f82050f.mo5384e(aVar.f82055a, 1, length, 0, null);
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
        if (this.f82052h == 5) {
            return;
        }
        this.f82045a.reset();
        this.f82052h = 5;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        int i10 = this.f82052h;
        C1255m.m2211y((i10 == 0 || i10 == 5) ? false : true);
        this.f82054j = j11;
        if (this.f82052h == 2) {
            this.f82052h = 1;
        }
        if (this.f82052h == 4) {
            this.f82052h = 3;
        }
    }
}
