package p237L3;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.C16311C;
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
import p035Bd.C0354c;
import p047C3.C0497K;
import p047C3.C0506U;
import p112F3.C1255m;
import p112F3.C1256n;
import p112F3.InterfaceC1248f;
import p134G4.C1514J;
import p134G4.C1519a;
import p134G4.C1522d;
import p134G4.C1525g;
import p134G4.C1527i;
import p149Gj.C1710a;
import p195J3.C2478R0;
import p381S3.AbstractC5730d;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.C8196j;
import p521Z3.InterfaceC8200n;
import p773n4.C20742g;
import p773n4.C20747l;
import p866s4.C23023d;
import p877t4.C23269d;
import p924w4.C24299e;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: L3.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3448g extends AbstractC5730d {

    /* JADX INFO: renamed from: M */
    public static final AtomicInteger f11551M = new AtomicInteger();

    /* JADX INFO: renamed from: A */
    public final boolean f11552A;

    /* JADX INFO: renamed from: B */
    public final boolean f11553B;

    /* JADX INFO: renamed from: C */
    public InterfaceC3449h f11554C;

    /* JADX INFO: renamed from: D */
    public C3454m f11555D;

    /* JADX INFO: renamed from: E */
    public int f11556E;

    /* JADX INFO: renamed from: F */
    public boolean f11557F;

    /* JADX INFO: renamed from: G */
    public volatile boolean f11558G;

    /* JADX INFO: renamed from: H */
    public boolean f11559H;

    /* JADX INFO: renamed from: I */
    public C6809l0 f11560I;

    /* JADX INFO: renamed from: J */
    public boolean f11561J;

    /* JADX INFO: renamed from: K */
    public long f11562K;

    /* JADX INFO: renamed from: L */
    public boolean f11563L;

    /* JADX INFO: renamed from: k */
    public final int f11564k;

    /* JADX INFO: renamed from: l */
    public final int f11565l;

    /* JADX INFO: renamed from: m */
    public final Uri f11566m;

    /* JADX INFO: renamed from: n */
    public final boolean f11567n;

    /* JADX INFO: renamed from: o */
    public final int f11568o;

    /* JADX INFO: renamed from: p */
    public final InterfaceC1248f f11569p;

    /* JADX INFO: renamed from: q */
    public final C1256n f11570q;

    /* JADX INFO: renamed from: r */
    public final InterfaceC3449h f11571r;

    /* JADX INFO: renamed from: s */
    public final boolean f11572s;

    /* JADX INFO: renamed from: t */
    public final boolean f11573t;

    /* JADX INFO: renamed from: u */
    public final C0506U f11574u;

    /* JADX INFO: renamed from: v */
    public final C3445d f11575v;

    /* JADX INFO: renamed from: w */
    public final List<C25739r> f11576w;

    /* JADX INFO: renamed from: x */
    public final C25737p f11577x;

    /* JADX INFO: renamed from: y */
    public final C20742g f11578y;

    /* JADX INFO: renamed from: z */
    public final C0497K f11579z;

    public C3448g(C3445d c3445d, InterfaceC1248f interfaceC1248f, C1256n c1256n, C25739r c25739r, boolean z10, InterfaceC1248f interfaceC1248f2, C1256n c1256n2, boolean z11, Uri uri, List list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, C0506U c0506u, C25737p c25737p, InterfaceC3449h interfaceC3449h, C20742g c20742g, C0497K c0497k, boolean z15, boolean z16, C2478R0 c2478r0) {
        super(interfaceC1248f, c1256n, c25739r, i10, obj, j10, j11, j12);
        this.f11552A = z10;
        this.f11568o = i11;
        this.f11562K = z12 ? j11 - j10 : C16311C.TIME_UNSET;
        this.f11565l = i12;
        this.f11570q = c1256n2;
        this.f11569p = interfaceC1248f2;
        this.f11557F = c1256n2 != null;
        this.f11553B = z11;
        this.f11566m = uri;
        this.f11572s = z14;
        this.f11574u = c0506u;
        this.f11573t = z13;
        this.f11575v = c3445d;
        this.f11576w = list;
        this.f11577x = c25737p;
        this.f11571r = interfaceC3449h;
        this.f11578y = c20742g;
        this.f11579z = c0497k;
        this.f11563L = z15;
        this.f11567n = z16;
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        this.f11560I = C6809l0.f23112e;
        this.f11564k = f11551M.getAndIncrement();
    }

    /* JADX INFO: renamed from: a */
    public final void m5346a(InterfaceC1248f interfaceC1248f, C1256n c1256n, boolean z10, boolean z11) throws IOException {
        C1256n c1256nM2214b;
        boolean z12;
        long j10;
        long j11;
        if (z10) {
            z12 = this.f11556E != 0;
            c1256nM2214b = c1256n;
        } else {
            long j12 = this.f11556E;
            long j13 = c1256n.f3776g;
            c1256nM2214b = c1256n.m2214b(j12, j13 != -1 ? j13 - j12 : -1L);
            z12 = false;
        }
        try {
            C8196j c8196jM5349d = m5349d(interfaceC1248f, c1256nM2214b, z11);
            if (z12) {
                c8196jM5349d.m10730h(this.f11556E, false);
            }
            while (!this.f11558G) {
                try {
                    try {
                        if (((C3443b) this.f11554C).f11511a.mo2599c(c8196jM5349d, C3443b.f11510f) != 0) {
                            break;
                        }
                    } catch (EOFException e10) {
                        if ((this.f19352d.f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                            throw e10;
                        }
                        ((C3443b) this.f11554C).f11511a.seek(0L, 0L);
                        j10 = c8196jM5349d.f28489d;
                        j11 = c1256n.f3775f;
                    }
                } catch (Throwable th2) {
                    this.f11556E = (int) (c8196jM5349d.f28489d - c1256n.f3775f);
                    throw th2;
                }
            }
            j10 = c8196jM5349d.f28489d;
            j11 = c1256n.f3775f;
            this.f11556E = (int) (j10 - j11);
            C1255m.m2212z(interfaceC1248f);
        } catch (Throwable th3) {
            C1255m.m2212z(interfaceC1248f);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: b */
    public final int m5347b(int i10) {
        C1255m.m2211y(!this.f11563L);
        C6809l0 c6809l0 = this.f11560I;
        if (i10 >= c6809l0.f23114d) {
            return 0;
        }
        return ((Integer) c6809l0.get(i10)).intValue();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m5348c() {
        return this.f11562K != C16311C.TIME_UNSET;
    }

    @Override // p441V3.C7036j.d
    public final void cancelLoad() {
        this.f11558G = true;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[PHI: r17 r18
      0x0082: PHI (r17v1 int) = (r17v0 int), (r17v3 int), (r17v3 int) binds: [B:40:0x00d2, B:22:0x0080, B:37:0x00b6] A[DONT_GENERATE, DONT_INLINE]
      0x0082: PHI (r18v1 long) = (r18v0 long), (r18v3 long), (r18v3 long) binds: [B:40:0x00d2, B:22:0x0080, B:37:0x00b6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:31:0x00ad  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    public final C8196j m5349d(InterfaceC1248f interfaceC1248f, C1256n c1256n, boolean z10) throws Throwable {
        int i10;
        int i11;
        int i12;
        long j10;
        long jM902u;
        C3443b c3443b;
        C0506U c0506u;
        InterfaceC8200n c1519a;
        boolean zMo2598b;
        InterfaceC24308n.a aVar;
        int i13;
        List<C25739r> listSingletonList;
        int i14;
        int i15;
        int i16;
        InterfaceC8200n c23023d;
        C25747z.a aVar2;
        long jMo2166b = interfaceC1248f.mo2166b(c1256n);
        long j11 = this.f19355g;
        C0506U c0506u2 = this.f11574u;
        if (z10) {
            try {
                c0506u2.m935g(j11, this.f11572s);
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            } catch (TimeoutException e10) {
                throw new IOException(e10);
            }
        }
        C8196j c8196j = new C8196j(interfaceC1248f, c1256n.f3775f, jMo2166b);
        if (this.f11554C == null) {
            C0497K c0497k = this.f11579z;
            c8196j.f28491f = 0;
            try {
                c0497k.m880K(10);
                c8196j.peekFully(c0497k.f1631a, 0, 10, false);
                i12 = 4;
                if (c0497k.m873D() != 4801587) {
                    jM902u = C16311C.TIME_UNSET;
                    j10 = C16311C.TIME_UNSET;
                } else {
                    c0497k.m884O(3);
                    int iM907z = c0497k.m907z();
                    int i17 = iM907z + 10;
                    byte[] bArr = c0497k.f1631a;
                    j10 = C16311C.TIME_UNSET;
                    if (i17 > bArr.length) {
                        c0497k.m880K(i17);
                        System.arraycopy(bArr, 0, c0497k.f1631a, 0, 10);
                    }
                    c8196j.peekFully(c0497k.f1631a, 10, iM907z, false);
                    C25747z c25747zM27332h1 = this.f11578y.m27332h1(iM907z, c0497k.f1631a);
                    if (c25747zM27332h1 == null) {
                        jM902u = j10;
                    } else {
                        C25747z.a[] aVarArr = c25747zM27332h1.f89172a;
                        int length = aVarArr.length;
                        int i18 = 0;
                        while (true) {
                            if (i18 >= length) {
                                aVar2 = null;
                                break;
                            }
                            C25747z.a aVar3 = aVarArr[i18];
                            if (C20747l.class.isAssignableFrom(aVar3.getClass())) {
                                aVar2 = (C25747z.a) C20747l.class.cast(aVar3);
                                if (!((C20747l) aVar2).f67374b.equals(HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER)) {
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
                        C20747l c20747l = (C20747l) aVar2;
                        if (c20747l == null) {
                            jM902u = j10;
                        } else {
                            System.arraycopy(c20747l.f67375c, 0, c0497k.f1631a, 0, 8);
                            c0497k.m883N(0);
                            c0497k.m882M(8);
                            jM902u = c0497k.m902u() & 8589934591L;
                        }
                    }
                }
            } catch (EOFException unused2) {
                i12 = 4;
                j10 = C16311C.TIME_UNSET;
            }
            c8196j.f28491f = 0;
            InterfaceC3449h interfaceC3449h = this.f11571r;
            if (interfaceC3449h == null) {
                Map<String, List<String>> responseHeaders = interfaceC1248f.getResponseHeaders();
                C3445d c3445d = this.f11575v;
                c3445d.getClass();
                C25739r c25739r = this.f19352d;
                int iM2901o = C1710a.m2901o(c25739r.f88847o);
                List<String> list = responseHeaders.get("Content-Type");
                int iM2901o2 = C1710a.m2901o((list == null || list.isEmpty()) ? null : list.get(0));
                int iM2902p = C1710a.m2902p(c1256n.f3770a);
                ArrayList arrayList = new ArrayList(7);
                C3445d.m5336a(iM2901o, arrayList);
                C3445d.m5336a(iM2901o2, arrayList);
                C3445d.m5336a(iM2902p, arrayList);
                int[] iArr = C3445d.f11517d;
                int i19 = 1;
                int i20 = 0;
                for (int i21 = 7; i20 < i21; i21 = 7) {
                    C3445d.m5336a(iArr[i20], arrayList);
                    i20++;
                }
                c8196j.f28491f = 0;
                int i22 = 0;
                InterfaceC8200n interfaceC8200n = null;
                while (true) {
                    int size = arrayList.size();
                    C0506U c0506u3 = this.f11574u;
                    if (i22 >= size) {
                        j11 = j11;
                        i10 = 0;
                        interfaceC8200n.getClass();
                        c3443b = new C3443b(interfaceC8200n, c25739r, c0506u3, c3445d.f11518a, c3445d.f11519b);
                        break;
                    }
                    int iIntValue = ((Integer) arrayList.get(i22)).intValue();
                    int i23 = i22;
                    if (iIntValue == 0) {
                        c0506u = c0506u3;
                        j11 = j11;
                        arrayList = arrayList;
                        c1519a = new C1519a();
                    } else if (iIntValue == i19) {
                        c0506u = c0506u3;
                        j11 = j11;
                        arrayList = arrayList;
                        c1519a = new C1522d();
                    } else if (iIntValue == 2) {
                        c0506u = c0506u3;
                        j11 = j11;
                        arrayList = arrayList;
                        c1519a = new C1525g();
                    } else if (iIntValue != 7) {
                        InterfaceC24308n.a.C26279a c26279a = InterfaceC24308n.a.f82060a;
                        List<C25739r> list2 = this.f11576w;
                        if (iIntValue == 8) {
                            c0506u = c0506u3;
                            j11 = j11;
                            arrayList = arrayList;
                            C24299e c24299e = c3445d.f11518a;
                            boolean z11 = c3445d.f11519b;
                            int i24 = c3445d.f11520c;
                            if (z11) {
                                aVar = c24299e;
                                i13 = i12;
                            } else {
                                i13 = 36;
                                aVar = c26279a;
                            }
                            byte[] bArr2 = C23269d.f77648O;
                            int i25 = (i24 & 1) != 0 ? 64 : 0;
                            if ((i24 & 2) != 0) {
                                i25 |= 128;
                            }
                            c1519a = new C23269d(aVar, i13 | i25, c0506u, list2 != null ? list2 : C6809l0.f23112e);
                        } else if (iIntValue == 11) {
                            C24299e c24299e2 = c3445d.f11518a;
                            boolean z12 = c3445d.f11519b;
                            if (list2 != null) {
                                i14 = 48;
                                listSingletonList = list2;
                            } else {
                                C25739r.a aVar4 = new C25739r.a();
                                aVar4.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_CEA608);
                                listSingletonList = Collections.singletonList(new C25739r(aVar4));
                                i14 = 16;
                            }
                            String str = c25739r.f88843k;
                            if (!TextUtils.isEmpty(str)) {
                                if (C25700A.m32057b(str, MimeTypes.AUDIO_AAC) == null) {
                                    i14 |= 2;
                                }
                                if (C25700A.m32057b(str, MimeTypes.VIDEO_H264) == null) {
                                    i14 |= 4;
                                }
                            }
                            c0506u = c0506u3;
                            c1519a = new C1514J(2, !z12 ? 1 : 0, !z12 ? c26279a : c24299e2, c0506u3, new C1527i(i14, listSingletonList));
                        } else if (iIntValue != 13) {
                            c0506u = c0506u3;
                            c1519a = null;
                        } else {
                            c1519a = new C3458q(c25739r.f88836d, c0506u3, c3445d.f11518a, c3445d.f11519b);
                            c0506u = c0506u3;
                        }
                    } else {
                        c0506u = c0506u3;
                        j11 = j11;
                        arrayList = arrayList;
                        c1519a = new C23023d(0L);
                    }
                    c1519a.getClass();
                    try {
                        zMo2598b = c1519a.mo2598b(c8196j);
                        i10 = 0;
                        c8196j.f28491f = 0;
                    } catch (EOFException unused3) {
                        i10 = 0;
                        c8196j.f28491f = 0;
                        zMo2598b = false;
                    } catch (Throwable th2) {
                        c8196j.f28491f = 0;
                        throw th2;
                    }
                    if (zMo2598b) {
                        c3443b = new C3443b(c1519a, c25739r, c0506u, c3445d.f11518a, c3445d.f11519b);
                        break;
                    }
                    C25739r c25739r2 = c25739r;
                    if (interfaceC8200n == null && (iIntValue == iM2901o || iIntValue == iM2901o2 || iIntValue == iM2902p || iIntValue == 11)) {
                        interfaceC8200n = c1519a;
                    }
                    c25739r = c25739r2;
                    i22 = i23 + 1;
                    arrayList = arrayList;
                    j11 = j11;
                    i19 = 1;
                }
            } else {
                C3443b c3443b2 = (C3443b) interfaceC3449h;
                InterfaceC8200n interfaceC8200n2 = c3443b2.f11511a;
                InterfaceC8200n interfaceC8200nM10739d = interfaceC8200n2.m10739d();
                C1255m.m2211y(!((interfaceC8200nM10739d instanceof C1514J) || (interfaceC8200nM10739d instanceof C23269d)));
                Object[] objArr = interfaceC8200n2.m10739d() == interfaceC8200n2;
                Class<?> cls = interfaceC8200n2.getClass();
                if (objArr != true) {
                    throw new IllegalStateException(C0354c.m567k("Can't recreate wrapped extractors. Outer type: %s", cls));
                }
                if (interfaceC8200n2 instanceof C3458q) {
                    c23023d = new C3458q(c3443b2.f11512b.f88836d, c3443b2.f11513c, c3443b2.f11514d, c3443b2.f11515e);
                } else if (interfaceC8200n2 instanceof C1525g) {
                    c23023d = new C1525g();
                } else if (interfaceC8200n2 instanceof C1519a) {
                    c23023d = new C1519a();
                } else if (interfaceC8200n2 instanceof C1522d) {
                    c23023d = new C1522d();
                } else {
                    if (!(interfaceC8200n2 instanceof C23023d)) {
                        throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(interfaceC8200n2.getClass().getSimpleName()));
                    }
                    c23023d = new C23023d();
                }
                c3443b = new C3443b(c23023d, c3443b2.f11512b, c3443b2.f11513c, c3443b2.f11514d, c3443b2.f11515e);
                j11 = j11;
                i10 = 0;
            }
            C3443b c3443b3 = c3443b;
            this.f11554C = c3443b3;
            InterfaceC8200n interfaceC8200nM10739d2 = c3443b3.f11511a.m10739d();
            if ((((interfaceC8200nM10739d2 instanceof C1525g) || (interfaceC8200nM10739d2 instanceof C1519a) || (interfaceC8200nM10739d2 instanceof C1522d) || (interfaceC8200nM10739d2 instanceof C23023d)) ? 1 : i10) != 0) {
                C3454m c3454m = this.f11555D;
                long jM930b = jM902u != j10 ? c0506u2.m930b(jM902u) : j11;
                if (c3454m.f11665z0 != jM930b) {
                    c3454m.f11665z0 = jM930b;
                    C3454m.b[] bVarArr = c3454m.f11625Y;
                    int length2 = bVarArr.length;
                    int i26 = i10;
                    while (i26 < length2) {
                        C3454m.b bVar = bVarArr[i26];
                        if (bVar.f16814H != jM930b) {
                            bVar.f16814H = jM930b;
                            i16 = 1;
                            bVar.f16808B = true;
                        } else {
                            i16 = 1;
                        }
                        i26 += i16;
                    }
                }
            } else {
                C3454m c3454m2 = this.f11555D;
                if (c3454m2.f11665z0 != 0) {
                    c3454m2.f11665z0 = 0L;
                    C3454m.b[] bVarArr2 = c3454m2.f11625Y;
                    int length3 = bVarArr2.length;
                    int i27 = i10;
                    while (i27 < length3) {
                        C3454m.b bVar2 = bVarArr2[i27];
                        if (bVar2.f16814H != 0) {
                            bVar2.f16814H = 0L;
                            i15 = 1;
                            bVar2.f16808B = true;
                        } else {
                            i15 = 1;
                        }
                        i27 += i15;
                    }
                }
            }
            this.f11555D.f11628a0.clear();
            ((C3443b) this.f11554C).f11511a.mo2597a(this.f11555D);
        } else {
            i10 = 0;
        }
        C3454m c3454m3 = this.f11555D;
        C25737p c25737p = c3454m3.f11614A0;
        C25737p c25737p2 = this.f11577x;
        if (!Objects.equals(c25737p, c25737p2)) {
            c3454m3.f11614A0 = c25737p2;
            int i28 = i10;
            while (true) {
                C3454m.b[] bVarArr3 = c3454m3.f11625Y;
                if (i28 >= bVarArr3.length) {
                    break;
                }
                if (c3454m3.f11655r0[i28]) {
                    C3454m.b bVar3 = bVarArr3[i28];
                    bVar3.f11674K = c25737p2;
                    i11 = 1;
                    bVar3.f16808B = true;
                } else {
                    i11 = 1;
                }
                i28 += i11;
            }
        }
        return c8196j;
    }

    @Override // p441V3.C7036j.d
    public final void load() throws IOException {
        InterfaceC3449h interfaceC3449h;
        this.f11555D.getClass();
        if (this.f11554C == null && (interfaceC3449h = this.f11571r) != null) {
            InterfaceC8200n interfaceC8200nM10739d = ((C3443b) interfaceC3449h).f11511a.m10739d();
            if ((interfaceC8200nM10739d instanceof C1514J) || (interfaceC8200nM10739d instanceof C23269d)) {
                this.f11554C = this.f11571r;
                this.f11557F = false;
            }
        }
        if (this.f11557F) {
            InterfaceC1248f interfaceC1248f = this.f11569p;
            interfaceC1248f.getClass();
            C1256n c1256n = this.f11570q;
            c1256n.getClass();
            m5346a(interfaceC1248f, c1256n, this.f11553B, false);
            this.f11556E = 0;
            this.f11557F = false;
        }
        if (this.f11558G) {
            return;
        }
        if (!this.f11573t) {
            m5346a(this.f19357i, this.f19350b, this.f11552A, true);
        }
        this.f11559H = !this.f11558G;
    }
}
