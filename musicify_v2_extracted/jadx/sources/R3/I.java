package R3;

import C3.C1005x;
import I3.C1281b0;
import android.util.SparseArray;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.EOFException;
import java.io.IOException;
import java.util.Objects;
import p509z3.C7053p;
import p509z3.InterfaceC7050m;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public class I implements Z3.M {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f16603B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public p509z3.r f16604C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public p509z3.r f16605D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public long f16606E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f16608G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public long f16609H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f16610I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final H f16611a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f16614d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f16615e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f16616f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p509z3.r f16617g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public androidx.media3.exoplayer.drm.f f16618h;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f16625p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f16626q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f16627r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f16628s;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f16633y;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f16612b = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f16619i = ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long[] f16620j = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f16621k = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long[] f16623n = new long[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int[] f16622m = new int[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];
    public int[] l = new int[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Z3.M.a[] f16624o = new Z3.M.a[ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final P<b> f16613c = new P<>(new J3.E(1));

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f16629t = Long.MIN_VALUE;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f16631v = Long.MIN_VALUE;
    public long w = Long.MIN_VALUE;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f16602A = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f16634z = true;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f16607F = true;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public long f16630u = Long.MIN_VALUE;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f16632x = -1;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public int f16635a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public long f16636b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Z3.M.a f16637c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p509z3.r f16638a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final androidx.media3.exoplayer.drm.k.b f16639b;

        public b(p509z3.r rVar, androidx.media3.exoplayer.drm.k.b bVar) {
            this.f16638a = rVar;
            this.f16639b = bVar;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public interface c {
        void k();
    }

    public I(V3.b bVar, androidx.media3.exoplayer.drm.k kVar, androidx.media3.exoplayer.drm.j.a aVar) {
        this.f16614d = kVar;
        this.f16615e = aVar;
        this.f16611a = new H(bVar);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0085 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized boolean A(long r11, boolean r13) throws java.lang.Throwable {
        /*
            r10 = this;
            monitor-enter(r10)
            monitor-enter(r10)     // Catch: java.lang.Throwable -> L78
            r0 = 0
            r10.f16628s = r0     // Catch: java.lang.Throwable -> L7e
            R3.H r1 = r10.f16611a     // Catch: java.lang.Throwable -> L7e
            R3.H$a r2 = r1.f16594d     // Catch: java.lang.Throwable -> L7e
            r1.f16595e = r2     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r10)     // Catch: java.lang.Throwable -> L7b
            int r4 = r10.q(r0)     // Catch: java.lang.Throwable -> L70
            long r1 = r10.f16630u     // Catch: java.lang.Throwable -> L70
            r5 = -9223372036854775808
            int r3 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r3 == 0) goto L24
            long r5 = r10.w     // Catch: java.lang.Throwable -> L1f
            long r1 = java.lang.Math.min(r5, r1)     // Catch: java.lang.Throwable -> L1f
            goto L26
        L1f:
            r0 = move-exception
            r11 = r0
            r3 = r10
            goto L87
        L24:
            long r1 = r10.w     // Catch: java.lang.Throwable -> L70
        L26:
            int r3 = r10.f16628s     // Catch: java.lang.Throwable -> L78
            int r5 = r10.f16625p     // Catch: java.lang.Throwable -> L75
            r9 = 1
            if (r3 == r5) goto L2f
            r6 = r9
            goto L30
        L2f:
            r6 = r0
        L30:
            if (r6 == 0) goto L40
            long[] r6 = r10.f16623n     // Catch: java.lang.Throwable -> L70
            r6 = r6[r4]     // Catch: java.lang.Throwable -> L70
            int r6 = (r11 > r6 ? 1 : (r11 == r6 ? 0 : -1))
            if (r6 < 0) goto L40
            int r1 = (r11 > r1 ? 1 : (r11 == r1 ? 0 : -1))
            if (r1 <= 0) goto L42
            if (r13 != 0) goto L42
        L40:
            r3 = r10
            goto L73
        L42:
            boolean r1 = r10.f16607F     // Catch: java.lang.Throwable -> L70
            if (r1 == 0) goto L56
            int r5 = r5 - r3
            r3 = r10
            r6 = r11
            r8 = r13
            int r10 = r3.l(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L51
            r11 = r3
            r3 = r11
            goto L5f
        L51:
            r0 = move-exception
            r11 = r3
        L53:
            r10 = r0
            r11 = r10
            goto L87
        L56:
            r6 = r11
            r11 = r10
            int r5 = r5 - r3
            r8 = 1
            r3 = r11
            int r10 = r3.m(r4, r5, r6, r8)     // Catch: java.lang.Throwable -> L6d
        L5f:
            r11 = -1
            if (r10 != r11) goto L64
            monitor-exit(r3)
            return r0
        L64:
            r3.f16629t = r6     // Catch: java.lang.Throwable -> L6d
            int r11 = r3.f16628s     // Catch: java.lang.Throwable -> L6d
            int r11 = r11 + r10
            r3.f16628s = r11     // Catch: java.lang.Throwable -> L6d
            monitor-exit(r3)
            return r9
        L6d:
            r0 = move-exception
        L6e:
            r11 = r0
            goto L87
        L70:
            r0 = move-exception
            r3 = r10
            goto L6e
        L73:
            monitor-exit(r3)
            return r0
        L75:
            r0 = move-exception
            r3 = r10
            goto L53
        L78:
            r0 = move-exception
            r3 = r10
            goto L53
        L7b:
            r0 = move-exception
            r3 = r10
            goto L53
        L7e:
            r0 = move-exception
            r3 = r10
        L80:
            r10 = r0
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L85
            throw r10     // Catch: java.lang.Throwable -> L83
        L83:
            r0 = move-exception
            goto L53
        L85:
            r0 = move-exception
            goto L80
        L87:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6d
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: R3.I.A(long, boolean):boolean");
    }

    public final synchronized void B(long j10) throws Throwable {
        Throwable th2;
        I i10;
        long j11;
        int iL;
        try {
            try {
                if (j10 == this.f16630u) {
                    return;
                }
                int i11 = -1;
                if (j10 != Long.MIN_VALUE) {
                    if (j10 <= this.w) {
                        i10 = this;
                        j11 = j10;
                        iL = i10.l(this.f16627r, this.f16625p, j11, false);
                    } else {
                        i10 = this;
                        j11 = j10;
                        iL = -1;
                    }
                    if (iL != -1) {
                        i11 = i10.f16626q + iL;
                    }
                    i10.f16632x = i11;
                    i10.f16630u = j11;
                    return;
                }
                try {
                    this.f16632x = -1;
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
    public final synchronized void C(int i10) {
        boolean z10;
        if (i10 >= 0) {
            try {
                if (this.f16628s + i10 <= this.f16625p) {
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
        F3.m.n(z10);
        this.f16628s += i10;
    }

    @Override // Z3.M
    public final int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
        H h3 = this.f16611a;
        int iB = h3.b(i10);
        H.a aVar = h3.f16596f;
        V3.a aVar2 = aVar.f16600c;
        int i11 = interfaceC7050m.read(aVar2.f23370a, ((int) (h3.f16597g - aVar.f16598a)) + aVar2.f23371b, iB);
        if (i11 == -1) {
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }
        long j10 = h3.f16597g + ((long) i11);
        h3.f16597g = j10;
        H.a aVar3 = h3.f16596f;
        if (j10 == aVar3.f16599b) {
            h3.f16596f = aVar3.f16601d;
        }
        return i11;
    }

    @Override // Z3.M
    public final void d(C3.K k10, int i10, int i11) {
        while (true) {
            H h3 = this.f16611a;
            if (i10 <= 0) {
                h3.getClass();
                return;
            }
            int iB = h3.b(i10);
            H.a aVar = h3.f16596f;
            V3.a aVar2 = aVar.f16600c;
            k10.k(aVar2.f23370a, ((int) (h3.f16597g - aVar.f16598a)) + aVar2.f23371b, iB);
            i10 -= iB;
            long j10 = h3.f16597g + ((long) iB);
            h3.f16597g = j10;
            H.a aVar3 = h3.f16596f;
            if (j10 == aVar3.f16599b) {
                h3.f16596f = aVar3.f16601d;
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
    @Override // Z3.M
    public void e(long j10, int i10, int i11, int i12, Z3.M.a aVar) {
        int i13;
        p509z3.r rVar;
        androidx.media3.exoplayer.drm.k kVar;
        androidx.media3.exoplayer.drm.k.b bVarC;
        P<b> p8;
        int i14;
        int i15;
        SparseArray<b> sparseArray;
        int iKeyAt;
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.f16603B) {
            p509z3.r rVar2 = this.f16604C;
            rVar2.getClass();
            f(rVar2);
        }
        int i16 = i10 & 1;
        boolean z13 = i16 != 0;
        if (this.f16634z) {
            if (!z13) {
                return;
            } else {
                this.f16634z = false;
            }
        }
        long j11 = j10 + this.f16609H;
        if (!this.f16607F) {
            i13 = i10;
        } else {
            if (j11 < this.f16629t) {
                return;
            }
            if (i16 == 0) {
                if (!this.f16608G) {
                    C1005x.g("Overriding unexpected non-sync sample for format: " + this.f16605D);
                    this.f16608G = true;
                }
                i13 = i10 | 1;
            } else {
                i13 = i10;
            }
        }
        if (this.f16610I) {
            if (!z13) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f16625p == 0) {
                        z12 = j11 > this.f16631v;
                    } else {
                        synchronized (this) {
                            long jMax = Math.max(this.f16631v, o(this.f16628s));
                            if (jMax >= j11) {
                                z12 = false;
                            } else {
                                int i17 = this.f16625p;
                                int iQ = q(i17 - 1);
                                while (i17 > this.f16628s && this.f16623n[iQ] >= j11) {
                                    i17--;
                                    iQ--;
                                    if (iQ == -1) {
                                        iQ = this.f16619i - 1;
                                    }
                                }
                                k(this.f16626q + i17);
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
                this.f16610I = false;
            }
        }
        long j12 = (this.f16611a.f16597g - ((long) i11)) - ((long) i12);
        synchronized (this) {
            try {
                int i18 = this.f16625p;
                if (i18 > 0) {
                    int iQ2 = q(i18 - 1);
                    F3.m.n(this.f16621k[iQ2] + ((long) this.l[iQ2]) <= j12);
                }
                this.f16633y = (536870912 & i13) != 0;
                this.w = Math.max(this.w, j11);
                long j13 = this.f16630u;
                if (j13 != Long.MIN_VALUE && this.f16632x == -1 && j11 >= j13) {
                    this.f16632x = this.f16626q + this.f16625p;
                }
                int iQ3 = q(this.f16625p);
                this.f16623n[iQ3] = j11;
                this.f16621k[iQ3] = j12;
                this.l[iQ3] = i11;
                this.f16622m[iQ3] = i13;
                this.f16624o[iQ3] = aVar;
                this.f16620j[iQ3] = this.f16606E;
                if (this.f16613c.f16685b.size() == 0) {
                    rVar = this.f16605D;
                    rVar.getClass();
                    kVar = this.f16614d;
                    if (kVar != null) {
                        bVarC = kVar.c(this.f16615e, rVar);
                    } else {
                        bVarC = androidx.media3.exoplayer.drm.k.b.f31947r;
                    }
                    p8 = this.f16613c;
                    i14 = this.f16626q + this.f16625p;
                    b bVar = new b(rVar, bVarC);
                    i15 = p8.f16684a;
                    sparseArray = p8.f16685b;
                    if (i15 == -1) {
                        if (sparseArray.size() == 0) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        F3.m.y(z11);
                        p8.f16684a = 0;
                    }
                    if (sparseArray.size() > 0) {
                        iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                        if (i14 >= iKeyAt) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        F3.m.n(z10);
                        if (iKeyAt == i14) {
                            p8.f16686c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                        }
                    }
                    sparseArray.append(i14, bVar);
                } else {
                    SparseArray<b> sparseArray2 = this.f16613c.f16685b;
                    if (!sparseArray2.valueAt(sparseArray2.size() - 1).f16638a.equals(this.f16605D)) {
                        rVar = this.f16605D;
                        rVar.getClass();
                        kVar = this.f16614d;
                        if (kVar != null) {
                            bVarC = kVar.c(this.f16615e, rVar);
                        } else {
                            bVarC = androidx.media3.exoplayer.drm.k.b.f31947r;
                        }
                        p8 = this.f16613c;
                        i14 = this.f16626q + this.f16625p;
                        b bVar2 = new b(rVar, bVarC);
                        i15 = p8.f16684a;
                        sparseArray = p8.f16685b;
                        if (i15 == -1) {
                            if (sparseArray.size() == 0) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            F3.m.y(z11);
                            p8.f16684a = 0;
                        }
                        if (sparseArray.size() > 0) {
                            iKeyAt = sparseArray.keyAt(sparseArray.size() - 1);
                            if (i14 >= iKeyAt) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            F3.m.n(z10);
                            if (iKeyAt == i14) {
                                p8.f16686c.accept(sparseArray.valueAt(sparseArray.size() - 1));
                            }
                        }
                        sparseArray.append(i14, bVar2);
                    }
                }
                int i19 = this.f16625p + 1;
                this.f16625p = i19;
                int i20 = this.f16619i;
                if (i19 == i20) {
                    int i21 = i20 + ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE;
                    long[] jArr = new long[i21];
                    long[] jArr2 = new long[i21];
                    long[] jArr3 = new long[i21];
                    int[] iArr = new int[i21];
                    int[] iArr2 = new int[i21];
                    Z3.M.a[] aVarArr = new Z3.M.a[i21];
                    int i22 = this.f16627r;
                    int i23 = i20 - i22;
                    System.arraycopy(this.f16621k, i22, jArr2, 0, i23);
                    System.arraycopy(this.f16623n, this.f16627r, jArr3, 0, i23);
                    System.arraycopy(this.f16622m, this.f16627r, iArr, 0, i23);
                    System.arraycopy(this.l, this.f16627r, iArr2, 0, i23);
                    System.arraycopy(this.f16624o, this.f16627r, aVarArr, 0, i23);
                    System.arraycopy(this.f16620j, this.f16627r, jArr, 0, i23);
                    int i24 = this.f16627r;
                    System.arraycopy(this.f16621k, 0, jArr2, i23, i24);
                    System.arraycopy(this.f16623n, 0, jArr3, i23, i24);
                    System.arraycopy(this.f16622m, 0, iArr, i23, i24);
                    System.arraycopy(this.l, 0, iArr2, i23, i24);
                    System.arraycopy(this.f16624o, 0, aVarArr, i23, i24);
                    System.arraycopy(this.f16620j, 0, jArr, i23, i24);
                    this.f16621k = jArr2;
                    this.f16623n = jArr3;
                    this.f16622m = iArr;
                    this.l = iArr2;
                    this.f16624o = aVarArr;
                    this.f16620j = jArr;
                    this.f16627r = 0;
                    this.f16619i = i21;
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:4:0x000c, B:8:0x0019, B:13:0x0029, B:15:0x0040, B:26:0x0087, B:28:0x0095, B:32:0x009e, B:18:0x0056, B:20:0x005b, B:22:0x005f, B:24:0x0063, B:25:0x0085), top: B:42:0x000c }] */
    /* JADX WARN: Type inference failed for: r5v1, types: [R3.I$c, java.lang.Object] */
    @Override // Z3.M
    public final void f(p509z3.r rVar) {
        p509z3.r rVar2;
        p509z3.r rVarN = n(rVar);
        boolean z10 = false;
        this.f16603B = false;
        this.f16604C = rVar;
        synchronized (this) {
            try {
                this.f16602A = false;
                if (!Objects.equals(rVarN, this.f16605D)) {
                    if (this.f16613c.f16685b.size() == 0) {
                        if (rVarN.f86890L == -1) {
                            C1005x.f("keeping accessibility channel " + this.f16605D.f86890L);
                            z3.r.a aVarA = rVarN.a();
                            aVarA.f86936K = this.f16605D.f86890L;
                            rVarN = new p509z3.r(aVarA);
                        }
                        this.f16605D = rVarN;
                    } else {
                        SparseArray<b> sparseArray = this.f16613c.f16685b;
                        if (sparseArray.valueAt(sparseArray.size() - 1).f16638a.equals(rVarN)) {
                            SparseArray<b> sparseArray2 = this.f16613c.f16685b;
                            this.f16605D = sparseArray2.valueAt(sparseArray2.size() - 1).f16638a;
                        } else {
                            if (rVarN.f86890L == -1 && (rVar2 = this.f16605D) != null && rVar2.f86890L != -1) {
                                C1005x.f("keeping accessibility channel " + this.f16605D.f86890L);
                                z3.r.a aVarA2 = rVarN.a();
                                aVarA2.f86936K = this.f16605D.f86890L;
                                rVarN = new p509z3.r(aVarA2);
                            }
                            this.f16605D = rVarN;
                        }
                    }
                    boolean z11 = this.f16607F;
                    p509z3.r rVar3 = this.f16605D;
                    String str = rVar3.f86915o;
                    this.f16607F = z11 & (p509z3.A.h(str) == 1 && p509z3.A.a(str, rVar3.f86912k));
                    this.f16608G = false;
                    z10 = true;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        ?? r10 = this.f16616f;
        if (r10 == 0 || !z10) {
            return;
        }
        r10.k();
    }

    public final long h(int i10) {
        this.f16631v = Math.max(this.f16631v, o(i10));
        this.f16625p -= i10;
        int i11 = this.f16626q + i10;
        this.f16626q = i11;
        int i12 = this.f16627r + i10;
        this.f16627r = i12;
        int i13 = this.f16619i;
        if (i12 >= i13) {
            this.f16627r = i12 - i13;
        }
        int i14 = this.f16628s - i10;
        this.f16628s = i14;
        int i15 = 0;
        if (i14 < 0) {
            this.f16628s = 0;
        }
        while (true) {
            P<b> p8 = this.f16613c;
            SparseArray<b> sparseArray = p8.f16685b;
            if (i15 >= sparseArray.size() - 1) {
                break;
            }
            int i16 = i15 + 1;
            if (i11 < sparseArray.keyAt(i16)) {
                break;
            }
            p8.f16686c.accept(sparseArray.valueAt(i15));
            sparseArray.removeAt(i15);
            int i17 = p8.f16684a;
            if (i17 > 0) {
                p8.f16684a = i17 - 1;
            }
            i15 = i16;
        }
        if (this.f16625p != 0) {
            return this.f16621k[this.f16627r];
        }
        int i18 = this.f16627r;
        if (i18 == 0) {
            i18 = this.f16619i;
        }
        int i19 = i18 - 1;
        return this.f16621k[i19] + ((long) this.l[i19]);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    public final void i(long j10, boolean z10, boolean z11) throws Throwable {
        Throwable th2;
        H h3 = this.f16611a;
        synchronized (this) {
            try {
                try {
                    int i10 = this.f16625p;
                    long jH = -1;
                    if (i10 != 0) {
                        long[] jArr = this.f16623n;
                        int i11 = this.f16627r;
                        if (j10 >= jArr[i11]) {
                            if (z11) {
                                try {
                                    int i12 = this.f16628s;
                                    if (i12 != i10) {
                                        i10 = i12 + 1;
                                    }
                                } catch (Throwable th3) {
                                    th2 = th3;
                                    throw th2;
                                }
                            }
                            int iM = m(i11, i10, j10, z10);
                            if (iM != -1) {
                                jH = h(iM);
                            }
                        }
                    }
                    h3.a(jH);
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

    public final void j() {
        long jH;
        H h3 = this.f16611a;
        synchronized (this) {
            int i10 = this.f16625p;
            jH = i10 == 0 ? -1L : h(i10);
        }
        h3.a(jH);
    }

    public final long k(int i10) {
        int i11 = this.f16626q;
        int i12 = this.f16625p;
        int i13 = (i11 + i12) - i10;
        boolean z10 = false;
        F3.m.n(i13 >= 0 && i13 <= i12 - this.f16628s);
        int i14 = this.f16625p - i13;
        this.f16625p = i14;
        this.w = Math.max(this.f16631v, o(i14));
        if (i13 == 0 && this.f16633y) {
            z10 = true;
        }
        this.f16633y = z10;
        int i15 = this.f16632x;
        if (i15 != -1 && i10 < i15) {
            this.f16632x = -1;
        }
        P<b> p8 = this.f16613c;
        SparseArray<b> sparseArray = p8.f16685b;
        for (int size = sparseArray.size() - 1; size >= 0 && i10 < sparseArray.keyAt(size); size--) {
            p8.f16686c.accept(sparseArray.valueAt(size));
            sparseArray.removeAt(size);
        }
        p8.f16684a = sparseArray.size() > 0 ? Math.min(p8.f16684a, sparseArray.size() - 1) : -1;
        int i16 = this.f16625p;
        if (i16 == 0) {
            return 0L;
        }
        int iQ = q(i16 - 1);
        return this.f16621k[iQ] + ((long) this.l[iQ]);
    }

    public final int l(int i10, int i11, long j10, boolean z10) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (this.f16623n[i10] >= j10) {
                return i12;
            }
            i10++;
            if (i10 == this.f16619i) {
                i10 = 0;
            }
        }
        if (z10) {
            return i11;
        }
        return -1;
    }

    public final int m(int i10, int i11, long j10, boolean z10) {
        int i12 = -1;
        for (int i13 = 0; i13 < i11; i13++) {
            long j11 = this.f16623n[i10];
            if (j11 > j10) {
                break;
            }
            if (!z10 || (this.f16622m[i10] & 1) != 0) {
                if (j11 == j10) {
                    return i13;
                }
                i12 = i13;
            }
            i10++;
            if (i10 == this.f16619i) {
                i10 = 0;
            }
        }
        return i12;
    }

    public p509z3.r n(p509z3.r rVar) {
        if (this.f16609H == 0 || rVar.f86920t == Long.MAX_VALUE) {
            return rVar;
        }
        z3.r.a aVarA = rVar.a();
        aVarA.f86964s = rVar.f86920t + this.f16609H;
        return new p509z3.r(aVarA);
    }

    public final long o(int i10) {
        long jMax = Long.MIN_VALUE;
        if (i10 == 0) {
            return Long.MIN_VALUE;
        }
        int iQ = q(i10 - 1);
        for (int i11 = 0; i11 < i10; i11++) {
            jMax = Math.max(jMax, this.f16623n[iQ]);
            if ((this.f16622m[iQ] & 1) != 0) {
                return jMax;
            }
            iQ--;
            if (iQ == -1) {
                iQ = this.f16619i - 1;
            }
        }
        return jMax;
    }

    public final int p() {
        return this.f16626q + this.f16628s;
    }

    public final int q(int i10) {
        int i11 = this.f16627r + i10;
        int i12 = this.f16619i;
        return i11 < i12 ? i11 : i11 - i12;
    }

    public final synchronized int r(long j10, boolean z10) throws Throwable {
        try {
            try {
                int iQ = q(this.f16628s);
                int i10 = this.f16628s;
                int i11 = this.f16625p;
                if (!(i10 != i11) || j10 < this.f16623n[iQ]) {
                    return 0;
                }
                if (j10 > this.w && z10) {
                    return i11 - i10;
                }
                int iM = m(iQ, i11 - i10, j10, true);
                if (iM == -1) {
                    return 0;
                }
                return iM;
            } catch (Throwable th2) {
                th = th2;
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            throw th;
        }
    }

    public final synchronized p509z3.r s() {
        return this.f16602A ? null : this.f16605D;
    }

    public final synchronized boolean t(boolean z10) {
        p509z3.r rVar;
        int iP = p();
        int i10 = this.f16632x;
        boolean z11 = true;
        if (i10 != -1 && iP >= i10) {
            return true;
        }
        if (this.f16628s != this.f16625p) {
            if (this.f16613c.a(iP).f16638a != this.f16617g) {
                return true;
            }
            return u(q(this.f16628s));
        }
        if (!z10 && !this.f16633y && ((rVar = this.f16605D) == null || rVar == this.f16617g)) {
            z11 = false;
        }
        return z11;
    }

    public final boolean u(int i10) {
        androidx.media3.exoplayer.drm.f fVar = this.f16618h;
        if (fVar == null || fVar.getState() == 4) {
            return true;
        }
        return (this.f16622m[i10] & com.google.android.exoplayer2.C.BUFFER_FLAG_ENCRYPTED) == 0 && this.f16618h.playClearSamplesWithoutKeys();
    }

    public final void v(p509z3.r rVar, C1281b0 c1281b0) {
        p509z3.r rVar2;
        p509z3.r rVar3 = this.f16617g;
        boolean z10 = rVar3 == null;
        C7053p c7053p = rVar3 == null ? null : rVar3.f86919s;
        this.f16617g = rVar;
        C7053p c7053p2 = rVar.f86919s;
        androidx.media3.exoplayer.drm.k kVar = this.f16614d;
        if (kVar != null) {
            int iA = kVar.a(rVar);
            z3.r.a aVarA = rVar.a();
            aVarA.f86940O = iA;
            rVar2 = new p509z3.r(aVarA);
        } else {
            rVar2 = rVar;
        }
        c1281b0.f7018b = rVar2;
        c1281b0.f7017a = this.f16618h;
        if (kVar == null) {
            return;
        }
        if (z10 || !Objects.equals(c7053p, c7053p2)) {
            androidx.media3.exoplayer.drm.f fVar = this.f16618h;
            androidx.media3.exoplayer.drm.j.a aVar = this.f16615e;
            androidx.media3.exoplayer.drm.f fVarB = kVar.b(aVar, rVar);
            this.f16618h = fVarB;
            c1281b0.f7017a = fVarB;
            if (fVar != null) {
                fVar.d(aVar);
            }
        }
    }

    public final synchronized long w() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16628s != this.f16625p ? this.f16620j[q(this.f16628s)] : this.f16606E;
    }

    public final int x(C1281b0 c1281b0, H3.f fVar, int i10, boolean z10) {
        int i11;
        boolean z11 = (i10 & 2) != 0;
        a aVar = this.f16612b;
        synchronized (this) {
            fVar.f6069e = false;
            int iP = p();
            int i12 = this.f16632x;
            boolean z12 = i12 != -1 && iP >= i12;
            i11 = -5;
            if ((this.f16628s != this.f16625p) && !z12) {
                p509z3.r rVar = this.f16613c.a(iP).f16638a;
                if (z11 || rVar != this.f16617g) {
                    v(rVar, c1281b0);
                } else {
                    int iQ = q(this.f16628s);
                    if (u(iQ)) {
                        fVar.f6053a = this.f16622m[iQ];
                        if (this.f16628s == this.f16625p - 1 && (z10 || this.f16633y)) {
                            fVar.a(536870912);
                        }
                        fVar.f6070f = this.f16623n[iQ];
                        aVar.f16635a = this.l[iQ];
                        aVar.f16636b = this.f16621k[iQ];
                        aVar.f16637c = this.f16624o[iQ];
                        i11 = -4;
                    } else {
                        fVar.f6069e = true;
                        i11 = -3;
                    }
                }
            } else if (z10 || this.f16633y || z12) {
                fVar.f6053a = 4;
                fVar.f6070f = Long.MIN_VALUE;
                i11 = -4;
            } else {
                p509z3.r rVar2 = this.f16605D;
                if (rVar2 == null || (!z11 && rVar2 == this.f16617g)) {
                    i11 = -3;
                } else {
                    v(rVar2, c1281b0);
                }
            }
        }
        if (i11 == -4 && !fVar.e(4)) {
            boolean z13 = (i10 & 1) != 0;
            if ((i10 & 4) == 0) {
                if (z13) {
                    H h3 = this.f16611a;
                    H.e(h3.f16595e, fVar, this.f16612b, h3.f16593c);
                } else {
                    H h10 = this.f16611a;
                    h10.f16595e = H.e(h10.f16595e, fVar, this.f16612b, h10.f16593c);
                }
            }
            if (!z13) {
                this.f16628s++;
            }
        }
        return i11;
    }

    public final void y(boolean z10) {
        P<b> p8;
        SparseArray<b> sparseArray;
        H h3 = this.f16611a;
        H.a aVar = h3.f16594d;
        V3.a aVar2 = aVar.f16600c;
        V3.b bVar = h3.f16591a;
        if (aVar2 != null) {
            bVar.b(aVar);
            aVar.f16600c = null;
            aVar.f16601d = null;
        }
        H.a aVar3 = h3.f16594d;
        int i10 = 0;
        F3.m.y(aVar3.f16600c == null);
        aVar3.f16598a = 0L;
        aVar3.f16599b = h3.f16592b;
        H.a aVar4 = h3.f16594d;
        h3.f16595e = aVar4;
        h3.f16596f = aVar4;
        h3.f16597g = 0L;
        bVar.trim();
        this.f16625p = 0;
        this.f16626q = 0;
        this.f16627r = 0;
        this.f16628s = 0;
        this.f16632x = -1;
        this.f16634z = true;
        this.f16629t = Long.MIN_VALUE;
        this.f16631v = Long.MIN_VALUE;
        this.w = Long.MIN_VALUE;
        this.f16633y = false;
        while (true) {
            p8 = this.f16613c;
            sparseArray = p8.f16685b;
            if (i10 >= sparseArray.size()) {
                break;
            }
            p8.f16686c.accept(sparseArray.valueAt(i10));
            i10++;
        }
        p8.f16684a = -1;
        sparseArray.clear();
        if (z10) {
            this.f16604C = null;
            this.f16605D = null;
            this.f16602A = true;
            this.f16607F = true;
        }
    }

    public final synchronized boolean z(int i10) {
        synchronized (this) {
            this.f16628s = 0;
            H h3 = this.f16611a;
            h3.f16595e = h3.f16594d;
        }
        int i11 = this.f16626q;
        if (i10 >= i11 && i10 <= this.f16625p + i11) {
            int i12 = this.f16632x;
            if (i12 != -1 && i10 >= i12) {
                return false;
            }
            this.f16629t = Long.MIN_VALUE;
            this.f16628s = i10 - i11;
            return true;
        }
        return false;
    }
}
