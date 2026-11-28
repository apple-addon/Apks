package L3;

import C3.K;
import C3.U;
import G4.C1133a;
import G4.C1136d;
import G4.C1139g;
import G4.C1141i;
import G4.J;
import Gj.C1149a;
import J3.R0;
import Uf.E;
import Uf.l0;
import Z3.C2802j;
import Z3.InterfaceC2806n;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.hls.HlsMediaChunk;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import p509z3.A;
import p509z3.C7053p;
import p509z3.r;
import p509z3.z;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class g extends S3.d {

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final AtomicInteger f11423M = new AtomicInteger();

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final boolean f11424A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final boolean f11425B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public h f11426C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public m f11427D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public int f11428E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f11429F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public volatile boolean f11430G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f11431H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public l0 f11432I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public boolean f11433J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public long f11434K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public boolean f11435L;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f11436k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f11437m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f11438n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f11439o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final F3.f f11440p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final F3.n f11441q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final h f11442r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f11443s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f11444t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final U f11445u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final d f11446v;
    public final List<r> w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final C7053p f11447x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p274n4.g f11448y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final K f11449z;

    public g(d dVar, F3.f fVar, F3.n nVar, r rVar, boolean z10, F3.f fVar2, F3.n nVar2, boolean z11, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, U u9, C7053p c7053p, h hVar, p274n4.g gVar, K k10, boolean z15, boolean z16, R0 r10) {
        super(fVar, nVar, rVar, i10, obj, j10, j11, j12);
        this.f11424A = z10;
        this.f11439o = i11;
        this.f11434K = z12 ? j11 - j10 : C.TIME_UNSET;
        this.l = i12;
        this.f11441q = nVar2;
        this.f11440p = fVar2;
        this.f11429F = nVar2 != null;
        this.f11425B = z11;
        this.f11437m = uri;
        this.f11443s = z14;
        this.f11445u = u9;
        this.f11444t = z13;
        this.f11446v = dVar;
        this.w = list;
        this.f11447x = c7053p;
        this.f11442r = hVar;
        this.f11448y = gVar;
        this.f11449z = k10;
        this.f11435L = z15;
        this.f11438n = z16;
        E.b bVar = E.f22670b;
        this.f11432I = l0.f22820e;
        this.f11436k = f11423M.getAndIncrement();
    }

    public final void a(F3.f fVar, F3.n nVar, boolean z10, boolean z11) throws IOException {
        F3.n nVarB;
        boolean z12;
        long j10;
        long j11;
        if (z10) {
            z12 = this.f11428E != 0;
            nVarB = nVar;
        } else {
            long j12 = this.f11428E;
            long j13 = nVar.f3765g;
            nVarB = nVar.b(j12, j13 != -1 ? j13 - j12 : -1L);
            z12 = false;
        }
        try {
            C2802j c2802jD = d(fVar, nVarB, z11);
            if (z12) {
                c2802jD.h(this.f11428E, false);
            }
            while (!this.f11430G) {
                try {
                    try {
                        if (((b) this.f11426C).f11385a.c(c2802jD, b.f11384f) != 0) {
                            break;
                        }
                    } catch (EOFException e10) {
                        if ((this.f19107d.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                            throw e10;
                        }
                        ((b) this.f11426C).f11385a.seek(0L, 0L);
                        j10 = c2802jD.f28092d;
                        j11 = nVar.f3764f;
                    }
                } catch (Throwable th2) {
                    this.f11428E = (int) (c2802jD.f28092d - nVar.f3764f);
                    throw th2;
                }
            }
            j10 = c2802jD.f28092d;
            j11 = nVar.f3764f;
            this.f11428E = (int) (j10 - j11);
            F3.m.z(fVar);
        } catch (Throwable th3) {
            F3.m.z(fVar);
            throw th3;
        }
    }

    public final int b(int i10) {
        F3.m.y(!this.f11435L);
        l0 l0Var = this.f11432I;
        if (i10 >= l0Var.f22822d) {
            return 0;
        }
        return ((Integer) l0Var.get(i10)).intValue();
    }

    public final boolean c() {
        return this.f11434K != C.TIME_UNSET;
    }

    @Override // V3.j.d
    public final void cancelLoad() {
        this.f11430G = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[PHI: r17 r18
      0x0082: PHI (r17v1 int) = (r17v0 int), (r17v3 int), (r17v3 int) binds: [B:40:0x00d2, B:22:0x0080, B:37:0x00b6] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r18v1 long) = (r18v0 long), (r18v3 long), (r18v3 long) binds: [B:40:0x00d2, B:22:0x0080, B:37:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Multi-variable type inference failed */
    public final C2802j d(F3.f fVar, F3.n nVar, boolean z10) throws Throwable {
        int i10;
        int i11;
        int i12;
        long j10;
        long jU;
        b bVar;
        U u9;
        InterfaceC2806n c1133a;
        boolean zB;
        w4.n.a aVar;
        int i13;
        List<r> listSingletonList;
        int i14;
        int i15;
        int i16;
        InterfaceC2806n dVar;
        z.a aVar2;
        long jB = fVar.b(nVar);
        long j11 = this.f19110g;
        U u10 = this.f11445u;
        if (z10) {
            try {
                u10.g(j11, this.f11443s);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        C2802j c2802j = new C2802j(fVar, nVar.f3764f, jB);
        if (this.f11426C == null) {
            K k10 = this.f11449z;
            c2802j.f28094f = 0;
            try {
                k10.K(10);
                c2802j.peekFully(k10.f1638a, 0, 10, false);
                i12 = 4;
                if (k10.D() != 4801587) {
                    jU = C.TIME_UNSET;
                    j10 = C.TIME_UNSET;
                } else {
                    k10.O(3);
                    int iZ = k10.z();
                    int i17 = iZ + 10;
                    byte[] bArr = k10.f1638a;
                    j10 = C.TIME_UNSET;
                    if (i17 > bArr.length) {
                        k10.K(i17);
                        System.arraycopy(bArr, 0, k10.f1638a, 0, 10);
                    }
                    c2802j.peekFully(k10.f1638a, 10, iZ, false);
                    z zVarH1 = this.f11448y.h1(iZ, k10.f1638a);
                    if (zVarH1 == null) {
                        jU = j10;
                    } else {
                        z.a[] aVarArr = zVarH1.f87227a;
                        int length = aVarArr.length;
                        int i18 = 0;
                        while (true) {
                            if (i18 >= length) {
                                aVar2 = null;
                                break;
                            }
                            z.a aVar3 = aVarArr[i18];
                            if (p274n4.l.class.isAssignableFrom(aVar3.getClass())) {
                                aVar2 = (z.a) p274n4.l.class.cast(aVar3);
                                if (!((p274n4.l) aVar2).f65718b.equals(HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER)) {
                                    aVar2 = null;
                                }
                            } else {
                                aVar2 = null;
                            }
                            if (aVar2 != null) {
                                break;
                            }
                            i18++;
                        }
                        p274n4.l lVar = (p274n4.l) aVar2;
                        if (lVar == null) {
                            jU = j10;
                        } else {
                            System.arraycopy(lVar.f65719c, 0, k10.f1638a, 0, 8);
                            k10.N(0);
                            k10.M(8);
                            jU = k10.u() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused2) {
                i12 = 4;
                j10 = C.TIME_UNSET;
            }
            c2802j.f28094f = 0;
            h hVar = this.f11442r;
            if (hVar == null) {
                Map<String, List<String>> responseHeaders = fVar.getResponseHeaders();
                d dVar2 = this.f11446v;
                dVar2.getClass();
                r rVar = this.f19107d;
                int iO = C1149a.o(rVar.f86915o);
                List<String> list = responseHeaders.get("Content-Type");
                int iO2 = C1149a.o((list == null || list.isEmpty()) ? null : list.get(0));
                int iP = C1149a.p(nVar.f3759a);
                ArrayList arrayList = new ArrayList(7);
                d.a(iO, arrayList);
                d.a(iO2, arrayList);
                d.a(iP, arrayList);
                int[] iArr = d.f11391d;
                int i19 = 1;
                int i20 = 0;
                for (int i21 = 7; i20 < i21; i21 = 7) {
                    d.a(iArr[i20], arrayList);
                    i20++;
                }
                c2802j.f28094f = 0;
                int i22 = 0;
                InterfaceC2806n interfaceC2806n = null;
                while (true) {
                    int size = arrayList.size();
                    U u11 = this.f11445u;
                    if (i22 >= size) {
                        j11 = j11;
                        i10 = 0;
                        interfaceC2806n.getClass();
                        bVar = new b(interfaceC2806n, rVar, u11, dVar2.f11392a, dVar2.f11393b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i22)).intValue();
                    int i23 = i22;
                    if (iIntValue == 0) {
                        u9 = u11;
                        j11 = j11;
                        arrayList = arrayList;
                        c1133a = new C1133a();
                    } else if (iIntValue == i19) {
                        u9 = u11;
                        j11 = j11;
                        arrayList = arrayList;
                        c1133a = new C1136d();
                    } else if (iIntValue == 2) {
                        u9 = u11;
                        j11 = j11;
                        arrayList = arrayList;
                        c1133a = new C1139g();
                    } else if (iIntValue != 7) {
                        w4.n.a.C0861a c0861a = w4.n.a.f80233a;
                        List<r> list2 = this.w;
                        if (iIntValue == 8) {
                            u9 = u11;
                            j11 = j11;
                            arrayList = arrayList;
                            p450w4.e eVar = dVar2.f11392a;
                            boolean z11 = dVar2.f11393b;
                            int i24 = dVar2.f11394c;
                            if (z11) {
                                aVar = eVar;
                                i13 = i12;
                            } else {
                                i13 = 36;
                                aVar = c0861a;
                            }
                            byte[] bArr2 = p394t4.d.f75911O;
                            int i25 = (i24 & 1) != 0 ? 64 : 0;
                            if ((i24 & 2) != 0) {
                                i25 |= 128;
                            }
                            c1133a = new p394t4.d(aVar, i13 | i25, u9, list2 != null ? list2 : l0.f22820e);
                        } else if (iIntValue == 11) {
                            p450w4.e eVar2 = dVar2.f11392a;
                            boolean z12 = dVar2.f11393b;
                            if (list2 != null) {
                                i14 = 48;
                                listSingletonList = list2;
                            } else {
                                r.a aVar4 = new r.a();
                                aVar4.f86959n = A.n(MimeTypes.APPLICATION_CEA608);
                                listSingletonList = Collections.singletonList(new r(aVar4));
                                i14 = 16;
                            }
                            String str = rVar.f86912k;
                            if (!TextUtils.isEmpty(str)) {
                                if (A.b(str, MimeTypes.AUDIO_AAC) == null) {
                                    i14 |= 2;
                                }
                                if (A.b(str, MimeTypes.VIDEO_H264) == null) {
                                    i14 |= 4;
                                }
                            }
                            u9 = u11;
                            c1133a = new J(2, !z12 ? 1 : 0, !z12 ? c0861a : eVar2, u11, new C1141i(i14, listSingletonList));
                        } else if (iIntValue != 13) {
                            u9 = u11;
                            c1133a = null;
                        } else {
                            c1133a = new q(rVar.f86905d, u11, dVar2.f11392a, dVar2.f11393b);
                            u9 = u11;
                        }
                    } else {
                        u9 = u11;
                        j11 = j11;
                        arrayList = arrayList;
                        c1133a = new p375s4.d(0L);
                    }
                    c1133a.getClass();
                    try {
                        zB = c1133a.b(c2802j);
                        i10 = 0;
                        c2802j.f28094f = 0;
                    } catch (EOFException unused3) {
                        i10 = 0;
                        c2802j.f28094f = 0;
                        zB = false;
                    } catch (Throwable th2) {
                        c2802j.f28094f = 0;
                        throw th2;
                    }
                    if (zB) {
                        bVar = new b(c1133a, rVar, u9, dVar2.f11392a, dVar2.f11393b);
                        break;
                    }
                    r rVar2 = rVar;
                    if (interfaceC2806n == null && (iIntValue == iO || iIntValue == iO2 || iIntValue == iP || iIntValue == 11)) {
                        interfaceC2806n = c1133a;
                    }
                    rVar = rVar2;
                    i22 = i23 + 1;
                    arrayList = arrayList;
                    j11 = j11;
                    i19 = 1;
                }
            } else {
                b bVar2 = (b) hVar;
                InterfaceC2806n interfaceC2806n2 = bVar2.f11385a;
                InterfaceC2806n interfaceC2806nD = interfaceC2806n2.d();
                F3.m.y(!((interfaceC2806nD instanceof J) || (interfaceC2806nD instanceof p394t4.d)));
                Object[] objArr = interfaceC2806n2.d() == interfaceC2806n2;
                Class<?> cls = interfaceC2806n2.getClass();
                if (objArr != true) {
                    throw new IllegalStateException(Bd.c.k("Can't recreate wrapped extractors. Outer type: %s", cls));
                }
                if (interfaceC2806n2 instanceof q) {
                    dVar = new q(bVar2.f11386b.f86905d, bVar2.f11387c, bVar2.f11388d, bVar2.f11389e);
                } else if (interfaceC2806n2 instanceof C1139g) {
                    dVar = new C1139g();
                } else if (interfaceC2806n2 instanceof C1133a) {
                    dVar = new C1133a();
                } else if (interfaceC2806n2 instanceof C1136d) {
                    dVar = new C1136d();
                } else {
                    if (!(interfaceC2806n2 instanceof p375s4.d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(interfaceC2806n2.getClass().getSimpleName()));
                    }
                    dVar = new p375s4.d();
                }
                bVar = new b(dVar, bVar2.f11386b, bVar2.f11387c, bVar2.f11388d, bVar2.f11389e);
                j11 = j11;
                i10 = 0;
            }
            b bVar3 = bVar;
            this.f11426C = bVar3;
            InterfaceC2806n interfaceC2806nD2 = bVar3.f11385a.d();
            if ((((interfaceC2806nD2 instanceof C1139g) || (interfaceC2806nD2 instanceof C1133a) || (interfaceC2806nD2 instanceof C1136d) || (interfaceC2806nD2 instanceof p375s4.d)) ? 1 : i10) != 0) {
                m mVar = this.f11427D;
                long jB2 = jU != j10 ? u10.b(jU) : j11;
                if (mVar.f11533z0 != jB2) {
                    mVar.f11533z0 = jB2;
                    m.b[] bVarArr = mVar.f11494Y;
                    int length2 = bVarArr.length;
                    int i26 = i10;
                    while (i26 < length2) {
                        m.b bVar4 = bVarArr[i26];
                        if (bVar4.f16609H != jB2) {
                            bVar4.f16609H = jB2;
                            i16 = 1;
                            bVar4.f16603B = true;
                        } else {
                            i16 = 1;
                        }
                        i26 += i16;
                    }
                }
            } else {
                m mVar2 = this.f11427D;
                if (mVar2.f11533z0 != 0) {
                    mVar2.f11533z0 = 0L;
                    m.b[] bVarArr2 = mVar2.f11494Y;
                    int length3 = bVarArr2.length;
                    int i27 = i10;
                    while (i27 < length3) {
                        m.b bVar5 = bVarArr2[i27];
                        if (bVar5.f16609H != 0) {
                            bVar5.f16609H = 0L;
                            i15 = 1;
                            bVar5.f16603B = true;
                        } else {
                            i15 = 1;
                        }
                        i27 += i15;
                    }
                }
            }
            this.f11427D.f11497a0.clear();
            ((b) this.f11426C).f11385a.a(this.f11427D);
        } else {
            i10 = 0;
        }
        m mVar3 = this.f11427D;
        C7053p c7053p = mVar3.f11483A0;
        C7053p c7053p2 = this.f11447x;
        if (!Objects.equals(c7053p, c7053p2)) {
            mVar3.f11483A0 = c7053p2;
            int i28 = i10;
            while (true) {
                m.b[] bVarArr3 = mVar3.f11494Y;
                if (i28 >= bVarArr3.length) {
                    break;
                }
                if (mVar3.f11523r0[i28]) {
                    m.b bVar6 = bVarArr3[i28];
                    bVar6.f11542K = c7053p2;
                    i11 = 1;
                    bVar6.f16603B = true;
                } else {
                    i11 = 1;
                }
                i28 += i11;
            }
        }
        return c2802j;
    }

    @Override // V3.j.d
    public final void load() throws IOException {
        h hVar;
        this.f11427D.getClass();
        if (this.f11426C == null && (hVar = this.f11442r) != null) {
            InterfaceC2806n interfaceC2806nD = ((b) hVar).f11385a.d();
            if ((interfaceC2806nD instanceof J) || (interfaceC2806nD instanceof p394t4.d)) {
                this.f11426C = this.f11442r;
                this.f11429F = false;
            }
        }
        if (this.f11429F) {
            F3.f fVar = this.f11440p;
            fVar.getClass();
            F3.n nVar = this.f11441q;
            nVar.getClass();
            a(fVar, nVar, this.f11425B, false);
            this.f11428E = 0;
            this.f11429F = false;
        }
        if (this.f11430G) {
            return;
        }
        if (!this.f11444t) {
            a(this.f19112i, this.f19105b, this.f11424A, true);
        }
        this.f11431H = !this.f11430G;
    }
}
