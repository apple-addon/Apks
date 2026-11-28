package p360R3;

import android.util.SparseArray;
import androidx.media3.exoplayer.drm.InterfaceC9207f;
import androidx.media3.exoplayer.drm.InterfaceC9211j;
import androidx.media3.exoplayer.drm.InterfaceC9212k;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.EOFException;
import java.io.IOException;
import java.util.Objects;
import p047C3.C0497K;
import p047C3.C0550x;
import p112F3.C1255m;
import p154H3.C1890f;
import p174I3.C2209b0;
import p195J3.C2452E;
import p441V3.C7027a;
import p441V3.InterfaceC7028b;
import p521Z3.InterfaceC8183M;
import p987z3.C25700A;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.InterfaceC25734m;

/* JADX INFO: renamed from: R3.I */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class C4965I implements InterfaceC8183M {

    /* JADX INFO: renamed from: B */
    public boolean f16808B;

    /* JADX INFO: renamed from: C */
    public C25739r f16809C;

    /* JADX INFO: renamed from: D */
    public C25739r f16810D;

    /* JADX INFO: renamed from: E */
    public long f16811E;

    /* JADX INFO: renamed from: G */
    public boolean f16813G;

    /* JADX INFO: renamed from: H */
    public long f16814H;

    /* JADX INFO: renamed from: I */
    public boolean f16815I;

    /* JADX INFO: renamed from: a */
    public final C4964H f16816a;

    /* JADX INFO: renamed from: d */
    public final InterfaceC9212k f16819d;

    /* JADX INFO: renamed from: e */
    public final InterfaceC9211j.a f16820e;

    /* JADX INFO: renamed from: f */
    public Object f16821f;

    /* JADX INFO: renamed from: g */
    public C25739r f16822g;

    /* JADX INFO: renamed from: h */
    public InterfaceC9207f f16823h;

    /* JADX INFO: renamed from: p */
    public int f16831p;

    /* JADX INFO: renamed from: q */
    public int f16832q;

    /* JADX INFO: renamed from: r */
    public int f16833r;

    /* JADX INFO: renamed from: s */
    public int f16834s;

    /* JADX INFO: renamed from: y */
    public boolean f16840y;

    /* JADX INFO: renamed from: b */
    public final a f16817b = new a();

    /* JADX INFO: renamed from: i */
    public int f16824i = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

    /* JADX INFO: renamed from: j */
    public long[] f16825j = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: k */
    public long[] f16826k = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: n */
    public long[] f16829n = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: m */
    public int[] f16828m = new int[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: l */
    public int[] f16827l = new int[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: o */
    public InterfaceC8183M.a[] f16830o = new InterfaceC8183M.a[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: c */
    public final C4972P<b> f16818c = new C4972P<>(new C2452E(1));

    /* JADX INFO: renamed from: t */
    public long f16835t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v */
    public long f16837v = Long.MIN_VALUE;

    /* JADX INFO: renamed from: w */
    public long f16838w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: A */
    public boolean f16807A = true;

    /* JADX INFO: renamed from: z */
    public boolean f16841z = true;

    /* JADX INFO: renamed from: F */
    public boolean f16812F = true;

    /* JADX INFO: renamed from: u */
    public long f16836u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: x */
    public int f16839x = -1;

    /* JADX INFO: renamed from: R3.I$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f16842a;

        /* JADX INFO: renamed from: b */
        public long f16843b;

        /* JADX INFO: renamed from: c */
        public InterfaceC8183M.a f16844c;
    }

    /* JADX INFO: renamed from: R3.I$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C25739r f16845a;

        /* JADX INFO: renamed from: b */
        public final InterfaceC9212k.b f16846b;

        public b(C25739r c25739r, InterfaceC9212k.b bVar) {
            this.f16845a = c25739r;
            this.f16846b = bVar;
        }
    }

    /* JADX INFO: renamed from: R3.I$c */
    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        /* JADX INFO: renamed from: k */
        void mo5370k();
    }

    public C4965I(InterfaceC7028b interfaceC7028b, InterfaceC9212k interfaceC9212k, InterfaceC9211j.a aVar) {
        this.f16819d = interfaceC9212k;
        this.f16820e = aVar;
        this.f16816a = new C4964H(interfaceC7028b);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0085 */
    /* JADX INFO: renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized boolean m7230A(long j10, boolean z10) throws Throwable {
        Throwable th2;
        C4965I c4965i;
        int iM7241q;
        long jMin;
        int i10;
        long j11;
        C4965I c4965i2;
        int iM7238m;
        try {
            try {
                synchronized (this) {
                    try {
                        try {
                            synchronized (this) {
                                try {
                                    this.f16834s = 0;
                                    C4964H c4964h = this.f16816a;
                                    c4964h.f16800e = c4964h.f16799d;
                                    try {
                                    } catch (Throwable th3) {
                                        th = th3;
                                        c4965i = this;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    c4965i = this;
                                    while (true) {
                                        try {
                                            throw th;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            th2 = th;
                                            throw th2;
                                        }
                                    }
                                }
                            }
                            return false;
                        } catch (Throwable th6) {
                            th = th6;
                            c4965i = this;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                    }
                }
                int i11 = this.f16831p;
                if (!(i10 != i11) || j10 < this.f16829n[iM7241q] || (j10 > jMin && !z10)) {
                    return false;
                }
                if (this.f16812F) {
                    int i12 = i11 - i10;
                    c4965i = this;
                    j11 = j10;
                    try {
                        iM7238m = c4965i.m7237l(iM7241q, i12, j11, z10);
                        c4965i2 = c4965i;
                    } catch (Throwable th8) {
                        th = th8;
                        th2 = th;
                        throw th2;
                    }
                } else {
                    j11 = j10;
                    int i13 = i11 - i10;
                    c4965i2 = this;
                    iM7238m = c4965i2.m7238m(iM7241q, i13, j11, true);
                }
                if (iM7238m == -1) {
                    return false;
                }
                c4965i2.f16835t = j11;
                c4965i2.f16834s += iM7238m;
                return true;
            } catch (Throwable th9) {
                th = th9;
                c4965i = this;
            }
            iM7241q = m7241q(0);
            long j12 = this.f16836u;
            if (j12 != Long.MIN_VALUE) {
                try {
                    jMin = Math.min(this.f16838w, j12);
                } catch (Throwable th10) {
                    th2 = th10;
                    c4965i = this;
                }
            } else {
                jMin = this.f16838w;
            }
            i10 = this.f16834s;
        } catch (Throwable th11) {
            th = th11;
            c4965i = this;
            th2 = th;
        }
        throw th2;
    }

    /* JADX INFO: renamed from: B */
    public final synchronized void m7231B(long j10) throws Throwable {
        Throwable th2;
        C4965I c4965i;
        long j11;
        int iM7237l;
        try {
            try {
                if (j10 == this.f16836u) {
                    return;
                }
                int i10 = -1;
                if (j10 != Long.MIN_VALUE) {
                    if (j10 <= this.f16838w) {
                        c4965i = this;
                        j11 = j10;
                        iM7237l = c4965i.m7237l(this.f16833r, this.f16831p, j11, false);
                    } else {
                        c4965i = this;
                        j11 = j10;
                        iM7237l = -1;
                    }
                    if (iM7237l != -1) {
                        i10 = c4965i.f16832q + iM7237l;
                    }
                    c4965i.f16839x = i10;
                    c4965i.f16836u = j11;
                    return;
                }
                try {
                    this.f16839x = -1;
                    return;
                } catch (Throwable th3) {
                    th2 = th3;
                }
            } catch (Throwable th4) {
                th = th4;
                th2 = th;
            }
        } catch (Throwable th5) {
            th = th5;
            th2 = th;
        }
        throw th2;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x000e  */
    /* JADX INFO: renamed from: C */
    public final synchronized void m7232C(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f16834s + i10 <= this.f16831p) {
                    z10 = true;
                } else {
                    z10 = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        } else {
            z10 = false;
        }
        C1255m.m2200n(z10);
        this.f16834s += i10;
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: c */
    public final int mo5382c(InterfaceC25734m interfaceC25734m, int i10, boolean z10) throws IOException {
        C4964H c4964h = this.f16816a;
        int iM7229b = c4964h.m7229b(i10);
        C4964H.a aVar = c4964h.f16801f;
        C7027a c7027a = aVar.f16805c;
        int i11 = interfaceC25734m.read(c7027a.f23673a, ((int) (c4964h.f16802g - aVar.f16803a)) + c7027a.f23674b, iM7229b);
        if (i11 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = c4964h.f16802g + ((long) i11);
        c4964h.f16802g = j10;
        C4964H.a aVar2 = c4964h.f16801f;
        if (j10 == aVar2.f16804b) {
            c4964h.f16801f = aVar2.f16806d;
        }
        return i11;
    }

    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: d */
    public final void mo5383d(C0497K c0497k, int i10, int i11) {
        while (true) {
            C4964H c4964h = this.f16816a;
            if (i10 <= 0) {
                c4964h.getClass();
                return;
            }
            int iM7229b = c4964h.m7229b(i10);
            C4964H.a aVar = c4964h.f16801f;
            C7027a c7027a = aVar.f16805c;
            c0497k.m892k(c7027a.f23673a, ((int) (c4964h.f16802g - aVar.f16803a)) + c7027a.f23674b, iM7229b);
            i10 -= iM7229b;
            long j10 = c4964h.f16802g + ((long) iM7229b);
            c4964h.f16802g = j10;
            C4964H.a aVar2 = c4964h.f16801f;
            if (j10 == aVar2.f16804b) {
                c4964h.f16801f = aVar2.f16806d;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0174 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:104:0x017a  */
    /* JADX WARN: Code duplicated, block: B:105:0x017c  */
    /* JADX WARN: Code duplicated, block: B:109:0x0188 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0193  */
    /* JADX WARN: Code duplicated, block: B:112:0x0195  */
    /* JADX WARN: Code duplicated, block: B:115:0x019b A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0051  */
    /* JADX WARN: Code duplicated, block: B:96:0x0150 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0159 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    /* JADX WARN: Code duplicated, block: B:99:0x0160 A[Catch: all -> 0x00dc, TryCatch #1 {all -> 0x00dc, blocks: (B:69:0x00be, B:71:0x00c2, B:75:0x00d8, B:78:0x00df, B:82:0x00e7, B:84:0x00f9, B:88:0x0101, B:89:0x0108, B:94:0x0137, B:117:0x01ac, B:119:0x01b5, B:96:0x0150, B:98:0x0159, B:100:0x0162, B:102:0x0174, B:106:0x017d, B:107:0x0182, B:109:0x0188, B:113:0x0196, B:115:0x019b, B:116:0x01a9, B:99:0x0160), top: B:125:0x00be }] */
    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: e */
    public void mo5384e(long j10, int i10, int i11, int i12, InterfaceC8183M.a aVar) {
        int i13;
        C25739r c25739r;
        InterfaceC9212k interfaceC9212k;
        InterfaceC9212k.b bVarMo12976c;
        C4972P<b> c4972p;
        int i14;
        int i15;
        SparseArray<b> sparseArray;
        int iKeyAt;
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f16808B) {
            C25739r c25739r2 = this.f16809C;
            c25739r2.getClass();
            mo5385f(c25739r2);
        }
        int i16 = i10 & 1;
        boolean z13 = i16 != 0;
        if (this.f16841z) {
            if (!z13) {
                return;
            } else {
                this.f16841z = false;
            }
        }
        long j11 = j10 + this.f16814H;
        if (!this.f16812F) {
            i13 = i10;
        } else {
            if (j11 < this.f16835t) {
                return;
            }
            if (i16 == 0) {
                if (!this.f16813G) {
                    C0550x.m1062g("Overriding unexpected non-sync sample for format: " + this.f16810D);
                    this.f16813G = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f16815I) {
            if (!z13) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f16831p == 0) {
                        z12 = j11 > this.f16837v;
                    } else {
                        synchronized (this) {
                            long jMax = Math.max(this.f16837v, m7239o(this.f16834s));
                            if (jMax >= j11) {
                                z12 = false;
                            } else {
                                int i17 = this.f16831p;
                                int iM7241q = m7241q(i17 - 1);
                                while (i17 > this.f16834s && this.f16829n[iM7241q] >= j11) {
                                    i17--;
                                    iM7241q--;
                                    if (iM7241q == -1) {
                                        iM7241q = this.f16824i - 1;
                                    }
                                }
                                m7236k(this.f16832q + i17);
                                z12 = true;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            if (!z12) {
                return;
            } else {
                this.f16815I = false;
            }
        }
        long j12 = (this.f16816a.f16802g - ((long) i11)) - ((long) i12);
        synchronized (this) {
            try {
                int i18 = this.f16831p;
                if (i18 > 0) {
                    int iM7241q2 = m7241q(i18 - 1);
                    C1255m.m2200n(this.f16826k[iM7241q2] + ((long) this.f16827l[iM7241q2]) <= j12);
                }
                this.f16840y = (536870912 & i13) != 0;
                this.f16838w = Math.max(this.f16838w, j11);
                long j13 = this.f16836u;
                if (j13 != Long.MIN_VALUE && this.f16839x == -1 && j11 >= j13) {
                    this.f16839x = this.f16832q + this.f16831p;
                }
                int iM7241q3 = m7241q(this.f16831p);
                this.f16829n[iM7241q3] = j11;
                this.f16826k[iM7241q3] = j12;
                this.f16827l[iM7241q3] = i11;
                this.f16828m[iM7241q3] = i13;
                this.f16830o[iM7241q3] = aVar;
                this.f16825j[iM7241q3] = this.f16811E;
                if (this.f16818c.f16895b.size() == 0) {
                    c25739r = this.f16810D;
                    c25739r.getClass();
                    interfaceC9212k = this.f16819d;
                    if (interfaceC9212k != null) {
                        bVarMo12976c = interfaceC9212k.mo12976c(this.f16820e, c25739r);
                    } else {
                        bVarMo12976c = InterfaceC9212k.b.f32423r;
                    }
                    c4972p = this.f16818c;
                    i14 = this.f16832q + this.f16831p;
                    b bVar = new b(c25739r, bVarMo12976c);
                    i15 = c4972p.f16894a;
                    sparseArray = c4972p.f16895b;
                    if (i15 == -1) {
                        if (sparseArray.size() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        C1255m.m2211y(z11);
                        c4972p.f16894a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i14 >= iKeyAt) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        C1255m.m2200n(z10);
                        if (iKeyAt == i14) {
                            c4972p.f16896c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i14, bVar);
                } else {
                    SparseArray<b> sparseArray2 = this.f16818c.f16895b;
                    if (!sparseArray2.valueAt(sparseArray2.size() - 1).f16845a.equals(this.f16810D)) {
                        c25739r = this.f16810D;
                        c25739r.getClass();
                        interfaceC9212k = this.f16819d;
                        if (interfaceC9212k != null) {
                            bVarMo12976c = interfaceC9212k.mo12976c(this.f16820e, c25739r);
                        } else {
                            bVarMo12976c = InterfaceC9212k.b.f32423r;
                        }
                        c4972p = this.f16818c;
                        i14 = this.f16832q + this.f16831p;
                        b bVar2 = new b(c25739r, bVarMo12976c);
                        i15 = c4972p.f16894a;
                        sparseArray = c4972p.f16895b;
                        if (i15 == -1) {
                            if (sparseArray.size() == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            C1255m.m2211y(z11);
                            c4972p.f16894a = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i14 >= iKeyAt) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            C1255m.m2200n(z10);
                            if (iKeyAt == i14) {
                                c4972p.f16896c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i14, bVar2);
                    }
                }
                int i19 = this.f16831p + 1;
                this.f16831p = i19;
                int i20 = this.f16824i;
                if (i19 == i20) {
                    int i21 = i20 + ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                    long[] jArr = new long[i21];
                    long[] jArr2 = new long[i21];
                    long[] jArr3 = new long[i21];
                    int[] iArr = new int[i21];
                    int[] iArr2 = new int[i21];
                    InterfaceC8183M.a[] aVarArr = new InterfaceC8183M.a[i21];
                    int i22 = this.f16833r;
                    int i23 = i20 - i22;
                    System.arraycopy(this.f16826k, i22, jArr2, 0, i23);
                    System.arraycopy(this.f16829n, this.f16833r, jArr3, 0, i23);
                    System.arraycopy(this.f16828m, this.f16833r, iArr, 0, i23);
                    System.arraycopy(this.f16827l, this.f16833r, iArr2, 0, i23);
                    System.arraycopy(this.f16830o, this.f16833r, aVarArr, 0, i23);
                    System.arraycopy(this.f16825j, this.f16833r, jArr, 0, i23);
                    int i24 = this.f16833r;
                    System.arraycopy(this.f16826k, 0, jArr2, i23, i24);
                    System.arraycopy(this.f16829n, 0, jArr3, i23, i24);
                    System.arraycopy(this.f16828m, 0, iArr, i23, i24);
                    System.arraycopy(this.f16827l, 0, iArr2, i23, i24);
                    System.arraycopy(this.f16830o, 0, aVarArr, i23, i24);
                    System.arraycopy(this.f16825j, 0, jArr, i23, i24);
                    this.f16826k = jArr2;
                    this.f16829n = jArr3;
                    this.f16828m = iArr;
                    this.f16827l = iArr2;
                    this.f16830o = aVarArr;
                    this.f16825j = jArr;
                    this.f16833r = 0;
                    this.f16824i = i21;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:4:0x000c, B:8:0x0019, B:13:0x0029, B:15:0x0040, B:26:0x0087, B:28:0x0095, B:32:0x009e, B:18:0x0056, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:25:0x0085), top: B:42:0x000c }] */
    /* JADX WARN: Type inference failed for: r5v1, types: [R3.I$c, java.lang.Object] */
    @Override // p521Z3.InterfaceC8183M
    /* JADX INFO: renamed from: f */
    public final void mo5385f(C25739r c25739r) {
        C25739r c25739r2;
        C25739r c25739rMo5386n = mo5386n(c25739r);
        boolean z10 = false;
        this.f16808B = false;
        this.f16809C = c25739r;
        synchronized (this) {
            try {
                this.f16807A = false;
                if (!Objects.equals(c25739rMo5386n, this.f16810D)) {
                    if (this.f16818c.f16895b.size() == 0) {
                        if (c25739rMo5386n.f88821L == -1) {
                            C0550x.m1061f("keeping accessibility channel " + this.f16810D.f88821L);
                            C25739r.a aVarM32155a = c25739rMo5386n.m32155a();
                            aVarM32155a.f88869K = this.f16810D.f88821L;
                            c25739rMo5386n = new C25739r(aVarM32155a);
                        }
                        this.f16810D = c25739rMo5386n;
                    } else {
                        SparseArray<b> sparseArray = this.f16818c.f16895b;
                        if (sparseArray.valueAt(sparseArray.size() - 1).f16845a.equals(c25739rMo5386n)) {
                            SparseArray<b> sparseArray2 = this.f16818c.f16895b;
                            this.f16810D = sparseArray2.valueAt(sparseArray2.size() - 1).f16845a;
                        } else {
                            if (c25739rMo5386n.f88821L == -1 && (c25739r2 = this.f16810D) != null && c25739r2.f88821L != -1) {
                                C0550x.m1061f("keeping accessibility channel " + this.f16810D.f88821L);
                                C25739r.a aVarM32155a2 = c25739rMo5386n.m32155a();
                                aVarM32155a2.f88869K = this.f16810D.f88821L;
                                c25739rMo5386n = new C25739r(aVarM32155a2);
                            }
                            this.f16810D = c25739rMo5386n;
                        }
                    }
                    boolean z11 = this.f16812F;
                    C25739r c25739r3 = this.f16810D;
                    String str = c25739r3.f88847o;
                    this.f16812F = z11 & (C25700A.m32063h(str) == 1 && C25700A.m32056a(str, c25739r3.f88843k));
                    this.f16813G = false;
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ?? r10 = this.f16821f;
        if (r10 == 0 || !z10) {
            return;
        }
        r10.mo5370k();
    }

    /* JADX INFO: renamed from: h */
    public final long m7233h(int i10) {
        this.f16837v = Math.max(this.f16837v, m7239o(i10));
        this.f16831p -= i10;
        int i11 = this.f16832q + i10;
        this.f16832q = i11;
        int i12 = this.f16833r + i10;
        this.f16833r = i12;
        int i13 = this.f16824i;
        if (i12 >= i13) {
            this.f16833r = i12 - i13;
        }
        int i14 = this.f16834s - i10;
        this.f16834s = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f16834s = 0;
        }
        while (true) {
            C4972P<b> c4972p = this.f16818c;
            SparseArray<b> sparseArray = c4972p.f16895b;
            if (i15 >= sparseArray.size() - 1) {
                break;
            }
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            c4972p.f16896c.accept(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = c4972p.f16894a;
            if (i17 > 0) {
                c4972p.f16894a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f16831p != 0) {
            return this.f16826k[this.f16833r];
        }
        int i18 = this.f16833r;
        if (i18 == 0) {
            i18 = this.f16824i;
        }
        int i19 = i18 - 1;
        return this.f16826k[i19] + ((long) this.f16827l[i19]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    /* JADX INFO: renamed from: i */
    public final void m7234i(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        C4964H c4964h = this.f16816a;
        synchronized (this) {
            try {
                try {
                    int i10 = this.f16831p;
                    long jM7233h = -1;
                    if (i10 != 0) {
                        long[] jArr = this.f16829n;
                        int i11 = this.f16833r;
                        if (j10 >= jArr[i11]) {
                            if (z11) {
                                try {
                                    int i12 = this.f16834s;
                                    if (i12 != i10) {
                                        i10 = i12 + 1;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                            int iM7238m = m7238m(i11, i10, j10, z10);
                            if (iM7238m != -1) {
                                jM7233h = m7233h(iM7238m);
                            }
                        }
                    }
                    c4964h.m7228a(jM7233h);
                } catch (Throwable th4) {
                    th = th4;
                    th2 = th;
                    throw th2;
                }
            } catch (Throwable th5) {
                th = th5;
                th2 = th;
                throw th2;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7235j() {
        long jM7233h;
        C4964H c4964h = this.f16816a;
        synchronized (this) {
            int i10 = this.f16831p;
            jM7233h = i10 == 0 ? -1L : m7233h(i10);
        }
        c4964h.m7228a(jM7233h);
    }

    /* JADX INFO: renamed from: k */
    public final long m7236k(int i10) {
        int i11 = this.f16832q;
        int i12 = this.f16831p;
        int i13 = (i11 + i12) - i10;
        boolean z10 = false;
        C1255m.m2200n(i13 >= 0 && i13 <= i12 - this.f16834s);
        int i14 = this.f16831p - i13;
        this.f16831p = i14;
        this.f16838w = Math.max(this.f16837v, m7239o(i14));
        if (i13 == 0 && this.f16840y) {
            z10 = true;
        }
        this.f16840y = z10;
        int i15 = this.f16839x;
        if (i15 != -1 && i10 < i15) {
            this.f16839x = -1;
        }
        C4972P<b> c4972p = this.f16818c;
        SparseArray<b> sparseArray = c4972p.f16895b;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            c4972p.f16896c.accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        c4972p.f16894a = sparseArray.size() > 0 ? Math.min(c4972p.f16894a, sparseArray.size() - 1) : -1;
        int i16 = this.f16831p;
        if (i16 == 0) {
            return 0L;
        }
        int iM7241q = m7241q(i16 - 1);
        return this.f16826k[iM7241q] + ((long) this.f16827l[iM7241q]);
    }

    /* JADX INFO: renamed from: l */
    public final int m7237l(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f16829n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f16824i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    public final int m7238m(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f16829n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f16828m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f16824i) {
                i10 = 0;
            }
        }
        return i12;
    }

    /* JADX INFO: renamed from: n */
    public C25739r mo5386n(C25739r c25739r) {
        if (this.f16814H == 0 || c25739r.f88852t == Long.MAX_VALUE) {
            return c25739r;
        }
        C25739r.a aVarM32155a = c25739r.m32155a();
        aVarM32155a.f88898s = c25739r.f88852t + this.f16814H;
        return new C25739r(aVarM32155a);
    }

    /* JADX INFO: renamed from: o */
    public final long m7239o(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iM7241q = m7241q(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f16829n[iM7241q]);
            if ((this.f16828m[iM7241q] & 1) != 0) {
                return jMax;
            }
            iM7241q--;
            if (iM7241q == -1) {
                iM7241q = this.f16824i - 1;
            }
        }
        return jMax;
    }

    /* JADX INFO: renamed from: p */
    public final int m7240p() {
        return this.f16832q + this.f16834s;
    }

    /* JADX INFO: renamed from: q */
    public final int m7241q(int i10) {
        int i11 = this.f16833r + i10;
        int i12 = this.f16824i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    /* JADX INFO: renamed from: r */
    public final synchronized int m7242r(long j10, boolean z10) throws Throwable {
        try {
            try {
                int iM7241q = m7241q(this.f16834s);
                int i10 = this.f16834s;
                int i11 = this.f16831p;
                if (!(i10 != i11) || j10 < this.f16829n[iM7241q]) {
                    return 0;
                }
                if (j10 > this.f16838w && z10) {
                    return i11 - i10;
                }
                int iM7238m = m7238m(iM7241q, i11 - i10, j10, true);
                if (iM7238m == -1) {
                    return 0;
                }
                return iM7238m;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    public final synchronized C25739r m7243s() {
        return this.f16807A ? null : this.f16810D;
    }

    /* JADX INFO: renamed from: t */
    public final synchronized boolean m7244t(boolean z10) {
        C25739r c25739r;
        int iM7240p = m7240p();
        int i10 = this.f16839x;
        boolean z11 = true;
        if (i10 != -1 && iM7240p >= i10) {
            return true;
        }
        if (this.f16834s != this.f16831p) {
            if (this.f16818c.m7254a(iM7240p).f16845a != this.f16822g) {
                return true;
            }
            return m7245u(m7241q(this.f16834s));
        }
        if (!z10 && !this.f16840y && ((c25739r = this.f16810D) == null || c25739r == this.f16822g)) {
            z11 = false;
        }
        return z11;
    }

    /* JADX INFO: renamed from: u */
    public final boolean m7245u(int i10) {
        InterfaceC9207f interfaceC9207f = this.f16823h;
        if (interfaceC9207f == null || interfaceC9207f.getState() == 4) {
            return true;
        }
        return (this.f16828m[i10] & C16311C.BUFFER_FLAG_ENCRYPTED) == 0 && this.f16823h.playClearSamplesWithoutKeys();
    }

    /* JADX INFO: renamed from: v */
    public final void m7246v(C25739r c25739r, C2209b0 c2209b0) {
        C25739r c25739r2;
        C25739r c25739r3 = this.f16822g;
        boolean z10 = c25739r3 == null;
        C25737p c25737p = c25739r3 == null ? null : c25739r3.f88851s;
        this.f16822g = c25739r;
        C25737p c25737p2 = c25739r.f88851s;
        InterfaceC9212k interfaceC9212k = this.f16819d;
        if (interfaceC9212k != null) {
            int iMo12974a = interfaceC9212k.mo12974a(c25739r);
            C25739r.a aVarM32155a = c25739r.m32155a();
            aVarM32155a.f88873O = iMo12974a;
            c25739r2 = new C25739r(aVarM32155a);
        } else {
            c25739r2 = c25739r;
        }
        c2209b0.f7086b = c25739r2;
        c2209b0.f7085a = this.f16823h;
        if (interfaceC9212k == null) {
            return;
        }
        if (z10 || !Objects.equals(c25737p, c25737p2)) {
            InterfaceC9207f interfaceC9207f = this.f16823h;
            InterfaceC9211j.a aVar = this.f16820e;
            InterfaceC9207f interfaceC9207fMo12975b = interfaceC9212k.mo12975b(aVar, c25739r);
            this.f16823h = interfaceC9207fMo12975b;
            c2209b0.f7085a = interfaceC9207fMo12975b;
            if (interfaceC9207f != null) {
                interfaceC9207f.mo12962d(aVar);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public final synchronized long m7247w() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16834s != this.f16831p ? this.f16825j[m7241q(this.f16834s)] : this.f16811E;
    }

    /* JADX INFO: renamed from: x */
    public final int m7248x(C2209b0 c2209b0, C1890f c1890f, int i10, boolean z10) {
        int i11;
        boolean z11 = (i10 & 2) != 0;
        a aVar = this.f16817b;
        synchronized (this) {
            c1890f.f6119e = false;
            int iM7240p = m7240p();
            int i12 = this.f16839x;
            boolean z12 = i12 != -1 && iM7240p >= i12;
            i11 = -5;
            if ((this.f16834s != this.f16831p) && !z12) {
                C25739r c25739r = this.f16818c.m7254a(iM7240p).f16845a;
                if (z11 || c25739r != this.f16822g) {
                    m7246v(c25739r, c2209b0);
                } else {
                    int iM7241q = m7241q(this.f16834s);
                    if (m7245u(iM7241q)) {
                        c1890f.f6103a = this.f16828m[iM7241q];
                        if (this.f16834s == this.f16831p - 1 && (z10 || this.f16840y)) {
                            c1890f.m3176a(536870912);
                        }
                        c1890f.f6120f = this.f16829n[iM7241q];
                        aVar.f16842a = this.f16827l[iM7241q];
                        aVar.f16843b = this.f16826k[iM7241q];
                        aVar.f16844c = this.f16830o[iM7241q];
                        i11 = -4;
                    } else {
                        c1890f.f6119e = true;
                        i11 = -3;
                    }
                }
            } else if (z10 || this.f16840y || z12) {
                c1890f.f6103a = 4;
                c1890f.f6120f = Long.MIN_VALUE;
                i11 = -4;
            } else {
                C25739r c25739r2 = this.f16810D;
                if (c25739r2 == null || (!z11 && c25739r2 == this.f16822g)) {
                    i11 = -3;
                } else {
                    m7246v(c25739r2, c2209b0);
                }
            }
        }
        if (i11 == -4 && !c1890f.m3177e(4)) {
            boolean z13 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z13) {
                    C4964H c4964h = this.f16816a;
                    C4964H.m7227e(c4964h.f16800e, c1890f, this.f16817b, c4964h.f16798c);
                } else {
                    C4964H c4964h2 = this.f16816a;
                    c4964h2.f16800e = C4964H.m7227e(c4964h2.f16800e, c1890f, this.f16817b, c4964h2.f16798c);
                }
            }
            if (!z13) {
                this.f16834s++;
            }
        }
        return i11;
    }

    /* JADX INFO: renamed from: y */
    public final void m7249y(boolean z10) {
        C4972P<b> c4972p;
        SparseArray<b> sparseArray;
        C4964H c4964h = this.f16816a;
        C4964H.a aVar = c4964h.f16799d;
        C7027a c7027a = aVar.f16805c;
        InterfaceC7028b interfaceC7028b = c4964h.f16796a;
        if (c7027a != null) {
            interfaceC7028b.mo9528b(aVar);
            aVar.f16805c = null;
            aVar.f16806d = null;
        }
        C4964H.a aVar2 = c4964h.f16799d;
        int i10 = 0;
        C1255m.m2211y(aVar2.f16805c == null);
        aVar2.f16803a = 0L;
        aVar2.f16804b = c4964h.f16797b;
        C4964H.a aVar3 = c4964h.f16799d;
        c4964h.f16800e = aVar3;
        c4964h.f16801f = aVar3;
        c4964h.f16802g = 0L;
        interfaceC7028b.trim();
        this.f16831p = 0;
        this.f16832q = 0;
        this.f16833r = 0;
        this.f16834s = 0;
        this.f16839x = -1;
        this.f16841z = true;
        this.f16835t = Long.MIN_VALUE;
        this.f16837v = Long.MIN_VALUE;
        this.f16838w = Long.MIN_VALUE;
        this.f16840y = false;
        while (true) {
            c4972p = this.f16818c;
            sparseArray = c4972p.f16895b;
            if (i10 >= sparseArray.size()) {
                break;
            }
            c4972p.f16896c.accept(sparseArray.valueAt(i10));
            i10++;
        }
        c4972p.f16894a = -1;
        sparseArray.clear();
        if (z10) {
            this.f16809C = null;
            this.f16810D = null;
            this.f16807A = true;
            this.f16812F = true;
        }
    }

    /* JADX INFO: renamed from: z */
    public final synchronized boolean m7250z(int i10) {
        synchronized (this) {
            this.f16834s = 0;
            C4964H c4964h = this.f16816a;
            c4964h.f16800e = c4964h.f16799d;
        }
        int i11 = this.f16832q;
        if (i10 >= i11 && i10 <= this.f16831p + i11) {
            int i12 = this.f16839x;
            if (i12 != -1 && i10 >= i12) {
                return false;
            }
            this.f16835t = Long.MIN_VALUE;
            this.f16834s = i10 - i11;
            return true;
        }
        return false;
    }
}
