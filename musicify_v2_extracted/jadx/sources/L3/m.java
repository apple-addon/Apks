package L3;

import Ak.s;
import C3.C1005x;
import C3.U;
import C3.V;
import C3.d0;
import F3.w;
import J3.C1330c;
import J3.G;
import J4.p4;
import R3.C1852b;
import R3.C1867q;
import R3.C1869t;
import R3.H;
import R3.I;
import R3.InterfaceC1871v;
import R3.K;
import R3.T;
import R3.y;
import R3.z;
import Uf.E;
import Uf.l0;
import Z3.C2804l;
import Z3.F;
import Z3.InterfaceC2808p;
import Z3.M;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.source.hls.HlsMediaChunk;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import p509z3.A;
import p509z3.C7053p;
import p509z3.InterfaceC7050m;
import p509z3.N;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class m implements V3.j.a<S3.b>, V3.j.e, K, InterfaceC2808p, I.c {

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final Set<Integer> f11482C0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public C7053p f11483A0;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public g f11484B0;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final f.b f11485H;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final ArrayList<g> f11486L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public final List<g> f11487M;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public final k f11488Q;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public final p4 f11489T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public final Handler f11490U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final ArrayList<j> f11491V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public final Map<String, C7053p> f11492W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public S3.b f11493X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public b[] f11494Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public int[] f11495Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11496a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final HashSet f11497a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f11498b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final SparseIntArray f11499b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i.a f11500c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public a f11501c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final f f11502d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public int f11503d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final V3.b f11504e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public int f11505e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r f11506f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public boolean f11507f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List<r> f11508g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public boolean f11509g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.k f11510h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f11511h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public r f11512i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.j.a f11513j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public r f11514j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final V3.h f11515k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public boolean f11516k0;
    public final V3.j l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public T f11517l0;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public Set<N> f11518m0;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public int[] f11519n0;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public int f11520o0;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public boolean f11521p0;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public boolean[] f11522q0;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public boolean[] f11523r0;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public long f11524s0;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public long f11525t0;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public boolean f11526u0;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public boolean f11527v0;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public boolean f11528w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final z.a f11529x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public long f11530x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f11531y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public boolean f11532y0;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public long f11533z0;

    /* JADX INFO: compiled from: MusicApp */
    public static class a implements M {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final r f11534f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final r f11535g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M f11536a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f11537b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public r f11538c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public byte[] f11539d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f11540e;

        static {
            r.a aVar = new r.a();
            aVar.f86959n = A.n(MimeTypes.APPLICATION_ID3);
            f11534f = new r(aVar);
            r.a aVar2 = new r.a();
            aVar2.f86959n = A.n(MimeTypes.APPLICATION_EMSG);
            f11535g = new r(aVar2);
        }

        public a(M m10, int i10) {
            this.f11536a = m10;
            if (i10 == 1) {
                this.f11537b = f11534f;
            } else {
                if (i10 != 3) {
                    throw new IllegalArgumentException(F9.c.a(i10, "Unknown metadataType: "));
                }
                this.f11537b = f11535g;
            }
            this.f11539d = new byte[0];
            this.f11540e = 0;
        }

        @Override // Z3.M
        public final int c(InterfaceC7050m interfaceC7050m, int i10, boolean z10) throws IOException {
            int i11 = this.f11540e + i10;
            byte[] bArr = this.f11539d;
            if (bArr.length < i11) {
                this.f11539d = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            int i12 = interfaceC7050m.read(this.f11539d, this.f11540e, i10);
            if (i12 != -1) {
                this.f11540e += i12;
                return i12;
            }
            if (z10) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // Z3.M
        public final void d(C3.K k10, int i10, int i11) {
            int i12 = this.f11540e + i10;
            byte[] bArr = this.f11539d;
            if (bArr.length < i12) {
                this.f11539d = Arrays.copyOf(bArr, (i12 / 2) + i12);
            }
            k10.k(this.f11539d, this.f11540e, i10);
            this.f11540e += i10;
        }

        @Override // Z3.M
        public final void e(long j10, int i10, int i11, int i12, M.a aVar) {
            this.f11538c.getClass();
            int i13 = this.f11540e - i12;
            C3.K k10 = new C3.K(Arrays.copyOfRange(this.f11539d, i13 - i11, i13));
            byte[] bArr = this.f11539d;
            System.arraycopy(bArr, i13, bArr, 0, i12);
            this.f11540e = i12;
            String str = this.f11538c.f86915o;
            r rVar = this.f11537b;
            if (!Objects.equals(str, rVar.f86915o)) {
                if (!MimeTypes.APPLICATION_EMSG.equals(this.f11538c.f86915o)) {
                    C1005x.g("Ignoring sample for unsupported format: " + this.f11538c.f86915o);
                    return;
                }
                p217k4.a aVarH1 = p217k4.b.h1(k10);
                r wrappedMetadataFormat = aVarH1.getWrappedMetadataFormat();
                String str2 = rVar.f86915o;
                if (wrappedMetadataFormat == null || !Objects.equals(str2, wrappedMetadataFormat.f86915o)) {
                    C1005x.g("Ignoring EMSG. Expected it to contain wrapped " + str2 + " but actual wrapped format: " + aVarH1.getWrappedMetadataFormat());
                    return;
                }
                byte[] wrappedMetadataBytes = aVarH1.getWrappedMetadataBytes();
                wrappedMetadataBytes.getClass();
                k10 = new C3.K(wrappedMetadataBytes);
            }
            int iA = k10.a();
            M m10 = this.f11536a;
            m10.b(iA, k10);
            m10.e(j10, i10, iA, 0, aVar);
        }

        @Override // Z3.M
        public final void f(r rVar) {
            this.f11538c = rVar;
            this.f11536a.f(this.f11537b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b extends I {

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public final Map<String, C7053p> f11541J;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public C7053p f11542K;

        public b() {
            throw null;
        }

        public b(V3.b bVar, androidx.media3.exoplayer.drm.k kVar, androidx.media3.exoplayer.drm.j.a aVar, Map map) {
            super(bVar, kVar, aVar);
            this.f11541J = map;
        }

        @Override // R3.I
        public final r n(r rVar) {
            C7053p c7053p;
            C7053p c7053p2 = this.f11542K;
            if (c7053p2 == null) {
                c7053p2 = rVar.f86919s;
            }
            if (c7053p2 != null && (c7053p = this.f11541J.get(c7053p2.f86822c)) != null) {
                c7053p2 = c7053p;
            }
            p509z3.z zVar = rVar.l;
            p509z3.z zVar2 = null;
            if (zVar == null) {
                zVar = zVar2;
            } else {
                z3.z.a[] aVarArr = zVar.f87227a;
                int length = aVarArr.length;
                int i10 = 0;
                int i11 = 0;
                while (true) {
                    if (i11 >= length) {
                        i11 = -1;
                        break;
                    }
                    z3.z.a aVar = aVarArr[i11];
                    if ((aVar instanceof p274n4.l) && HlsMediaChunk.PRIV_TIMESTAMP_FRAME_OWNER.equals(((p274n4.l) aVar).f65718b)) {
                        break;
                    }
                    i11++;
                }
                if (i11 != -1) {
                    if (length != 1) {
                        z3.z.a[] aVarArr2 = new z3.z.a[length - 1];
                        while (i10 < length) {
                            if (i10 != i11) {
                                aVarArr2[i10 < i11 ? i10 : i10 - 1] = aVarArr[i10];
                            }
                            i10++;
                        }
                        zVar2 = new p509z3.z(aVarArr2);
                    }
                    zVar = zVar2;
                }
            }
            r.a aVarA = rVar.a();
            if (c7053p2 != rVar.f86919s || zVar != rVar.l) {
                aVarA.f86963r = c7053p2;
                aVarA.f86957k = zVar;
            }
            return super.n(new r(aVarA));
        }
    }

    /* JADX WARN: Type inference failed for: r5v19, types: [L3.k] */
    public m(String str, int i10, i.a aVar, f fVar, Map map, V3.b bVar, long j10, r rVar, List list, androidx.media3.exoplayer.drm.k kVar, androidx.media3.exoplayer.drm.j.a aVar2, V3.h hVar, z.a aVar3, int i11, W3.a aVar4) {
        StringBuilder sbC = G.c("HlsSampleStreamWrapper() uid: ", i10, str, " trackType: ", " positionUs: ");
        sbC.append(j10);
        C1005x.b(sbC.toString());
        this.f11496a = str;
        this.f11498b = i10;
        this.f11500c = aVar;
        this.f11502d = fVar;
        this.f11492W = map;
        this.f11504e = bVar;
        this.f11506f = rVar;
        this.f11508g = list;
        this.f11510h = kVar;
        this.f11513j = aVar2;
        this.f11515k = hVar;
        this.f11529x = aVar3;
        this.f11531y = i11;
        this.l = aVar4 != null ? new V3.j(aVar4) : new V3.j("Loader:HlsSampleStreamWrapper");
        f.b bVar2 = new f.b();
        bVar2.f11413a = null;
        bVar2.f11414b = false;
        bVar2.f11415c = null;
        this.f11485H = bVar2;
        this.f11495Z = new int[0];
        Set<Integer> set = f11482C0;
        this.f11497a0 = new HashSet(set.size());
        this.f11499b0 = new SparseIntArray(set.size());
        this.f11494Y = new b[0];
        this.f11523r0 = new boolean[0];
        this.f11522q0 = new boolean[0];
        ArrayList<g> arrayList = new ArrayList<>();
        this.f11486L = arrayList;
        this.f11487M = Collections.unmodifiableList(arrayList);
        this.f11491V = new ArrayList<>();
        this.f11488Q = new Runnable() { // from class: L3.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f11480a.u();
            }
        };
        this.f11489T = new p4(this, 1);
        this.f11490U = d0.p(null);
        this.f11524s0 = j10;
        this.f11525t0 = j10;
        this.f11530x0 = Long.MIN_VALUE;
    }

    public static C2804l n(int i10, int i11) {
        C1005x.g("Unmapped track with id " + i10 + " of type " + i11);
        return new C2804l();
    }

    public static r p(r rVar, r rVar2, boolean z10) {
        String strD;
        String strU;
        if (rVar == null) {
            return rVar2;
        }
        String str = rVar2.f86915o;
        int iH = A.h(str);
        String str2 = rVar.f86912k;
        if (d0.t(iH, str2) == 1) {
            strU = d0.u(str2, iH);
            strD = A.d(strU);
        } else {
            String strB = A.b(str2, str);
            strD = str;
            strU = strB;
        }
        r.a aVarA = rVar2.a();
        aVarA.f86947a = rVar.f86902a;
        aVarA.f86948b = rVar.f86903b;
        aVarA.f86949c = E.y(rVar.f86904c);
        aVarA.f86950d = rVar.f86905d;
        aVarA.f86951e = rVar.f86906e;
        aVarA.f86952f = rVar.f86907f;
        aVarA.f86954h = z10 ? rVar.f86909h : -1;
        aVarA.f86955i = z10 ? rVar.f86910i : -1;
        aVarA.f86956j = strU;
        if (iH == 2) {
            aVarA.f86966u = rVar.f86922v;
            aVarA.f86967v = rVar.w;
            aVarA.f86969y = rVar.f86925z;
            aVarA.f86942Q = rVar.f86896R;
            aVarA.f86944S = rVar.f86898T;
            aVarA.f86943R = rVar.f86897S;
            aVarA.f86941P = rVar.f86895Q;
            aVarA.f86946U = rVar.f86900V;
        }
        if (strD != null) {
            aVarA.f86959n = A.n(strD);
        }
        int i10 = rVar.f86885G;
        if (i10 != -1 && iH == 1) {
            aVarA.f86931F = i10;
        }
        p509z3.z zVarB = rVar.l;
        if (zVarB != null) {
            p509z3.z zVar = rVar2.l;
            if (zVar != null) {
                zVarB = zVar.b(zVarB);
            }
            aVarA.f86957k = zVarB;
        }
        String str3 = rVar.f86899U;
        if (str3 != null) {
            aVarA.f86945T = str3;
        }
        return new r(aVarA);
    }

    public static int s(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 != 2) {
            return i10 != 3 ? 0 : 1;
        }
        return 3;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:107:0x0211  */
    /* JADX WARN: Code duplicated, block: B:108:0x021a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0220  */
    /* JADX WARN: Code duplicated, block: B:112:0x0224  */
    /* JADX WARN: Code duplicated, block: B:113:0x022a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x022c  */
    /* JADX WARN: Code duplicated, block: B:117:0x0236  */
    /* JADX WARN: Code duplicated, block: B:118:0x024c A[PHI: r1
      0x024c: PHI (r1v19 L3.f$e) = (r1v18 L3.f$e), (r1v26 L3.f$e) binds: [B:109:0x021e, B:117:0x0236] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:122:0x025d  */
    /* JADX WARN: Code duplicated, block: B:127:0x026a  */
    /* JADX WARN: Code duplicated, block: B:131:0x0276  */
    /* JADX WARN: Code duplicated, block: B:133:0x027a  */
    /* JADX WARN: Code duplicated, block: B:135:0x027d  */
    /* JADX WARN: Code duplicated, block: B:139:0x028e  */
    /* JADX WARN: Code duplicated, block: B:141:0x0294  */
    /* JADX WARN: Code duplicated, block: B:143:0x029b  */
    /* JADX WARN: Code duplicated, block: B:148:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:149:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:152:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:154:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:156:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:159:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:161:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:166:0x02ce A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:168:0x02d2  */
    /* JADX WARN: Code duplicated, block: B:170:0x02ea  */
    /* JADX WARN: Code duplicated, block: B:171:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:173:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:174:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:177:0x030f  */
    /* JADX WARN: Code duplicated, block: B:178:0x0311  */
    /* JADX WARN: Code duplicated, block: B:181:0x0320 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:185:0x0328  */
    /* JADX WARN: Code duplicated, block: B:188:0x0351  */
    /* JADX WARN: Code duplicated, block: B:189:0x0354  */
    /* JADX WARN: Code duplicated, block: B:191:0x0358  */
    /* JADX WARN: Code duplicated, block: B:192:0x0362  */
    /* JADX WARN: Code duplicated, block: B:195:0x0367  */
    /* JADX WARN: Code duplicated, block: B:196:0x0372  */
    /* JADX WARN: Code duplicated, block: B:199:0x0378 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:200:0x037a  */
    /* JADX WARN: Code duplicated, block: B:201:0x037c  */
    /* JADX WARN: Code duplicated, block: B:203:0x037f  */
    /* JADX WARN: Code duplicated, block: B:205:0x038b  */
    /* JADX WARN: Code duplicated, block: B:208:0x03b1  */
    /* JADX WARN: Code duplicated, block: B:209:0x03bb  */
    /* JADX WARN: Code duplicated, block: B:211:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:214:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:216:0x03d9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:224:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:227:0x03fb  */
    /* JADX WARN: Code duplicated, block: B:230:0x0401  */
    /* JADX WARN: Code duplicated, block: B:232:0x0404 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:238:0x0413  */
    /* JADX WARN: Code duplicated, block: B:241:0x0420  */
    /* JADX WARN: Code duplicated, block: B:244:0x0446  */
    /* JADX WARN: Code duplicated, block: B:248:0x0488  */
    /* JADX WARN: Code duplicated, block: B:250:0x0490 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:251:0x0492 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x0494  */
    /* JADX WARN: Code duplicated, block: B:254:0x04a0 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:257:0x04a8  */
    /* JADX WARN: Code duplicated, block: B:260:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:262:0x04be  */
    /* JADX WARN: Code duplicated, block: B:263:0x04ca  */
    /* JADX WARN: Code duplicated, block: B:266:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:270:0x04dc  */
    /* JADX WARN: Code duplicated, block: B:273:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:274:0x04ed  */
    /* JADX WARN: Code duplicated, block: B:280:0x051c A[LOOP:2: B:279:0x051a->B:280:0x051c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:283:0x053d  */
    /* JADX WARN: Code duplicated, block: B:285:0x054b  */
    /* JADX WARN: Code duplicated, block: B:286:0x054f  */
    /* JADX WARN: Code duplicated, block: B:297:0x04ff A[EDGE_INSN: B:297:0x04ff->B:278:0x04ff BREAK  A[LOOP:1: B:269:0x04da->B:277:0x04fa], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:298:0x04fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0115  */
    /* JADX WARN: Code duplicated, block: B:71:0x0127  */
    /* JADX WARN: Code duplicated, block: B:72:0x012a  */
    /* JADX WARN: Code duplicated, block: B:76:0x0147  */
    /* JADX WARN: Code duplicated, block: B:77:0x014a  */
    /* JADX WARN: Code duplicated, block: B:80:0x015c  */
    /* JADX WARN: Code duplicated, block: B:81:0x0162  */
    /* JADX WARN: Code duplicated, block: B:83:0x0173  */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:87:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:88:0x01aa A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        long jMax;
        List<g> list;
        boolean z10;
        long j10;
        long j11;
        long j12;
        long j13;
        boolean z11;
        long jMax2;
        long j14;
        long j15;
        long jMax3;
        long j16;
        int i10;
        g gVar;
        int selectedIndexInTrackGroup;
        boolean z12;
        M3.m[] mVarArr;
        Uri uriC;
        M3.b bVar;
        M3.d dVarG;
        long j17;
        long j18;
        long jLongValue;
        int iIntValue;
        f.e eVarF;
        long j19;
        f.e eVarF2;
        M3.d.f fVar2;
        M3.d.e eVar;
        Uri uriD;
        f.a aVarG;
        String str;
        Uri uriD2;
        f.a aVarG2;
        boolean z13;
        boolean z14;
        boolean z15;
        long j20;
        boolean z16;
        boolean z17;
        r rVar;
        s sVar;
        byte[] bArr;
        byte[] bArr2;
        boolean z18;
        Map map;
        String str2;
        int i11;
        boolean z19;
        byte[] bArrJ;
        F3.f fVar3;
        F3.f aVar;
        M3.d.e eVar2;
        F3.n nVar;
        F3.f fVar4;
        boolean z20;
        int i12;
        p274n4.g gVar2;
        h hVar;
        C3.K k10;
        SparseArray sparseArray;
        U u9;
        F3.n nVar2;
        boolean z21;
        boolean z22;
        h hVar2;
        boolean z23;
        byte[] bArrJ2;
        F3.f aVar2;
        String str3;
        E e10;
        boolean z24;
        S3.b bVar2;
        Uri uri;
        g gVar3;
        ArrayList<g> arrayList;
        E.a aVar3;
        int i13;
        b[] bVarArr;
        int length;
        int i14;
        b bVar3;
        int i15;
        int size;
        long j21;
        long j22;
        boolean z25 = true;
        if (!this.f11528w0) {
            V3.j jVar = this.l;
            if (!jVar.b()) {
                if (jVar.f23422c != null) {
                    return false;
                }
                boolean zT = t();
                long j23 = C.TIME_UNSET;
                if (zT) {
                    List<g> list2 = Collections.EMPTY_LIST;
                    long j24 = this.f11525t0;
                    for (b bVar4 : this.f11494Y) {
                        bVar4.f16629t = this.f11525t0;
                    }
                    z10 = true;
                    list = list2;
                    j10 = -9223372036854775807L;
                    j11 = j24;
                    j12 = j11;
                } else {
                    g gVarR = r();
                    boolean z26 = gVarR.f11431H;
                    long j25 = gVarR.f19110g;
                    if (z26 && gVarR.c()) {
                        long j26 = gVarR.f11434K;
                        jMax = j26 != C.TIME_UNSET ? j25 + j26 : -9223372036854775807L;
                    } else {
                        jMax = Math.max(this.f11524s0, j25);
                    }
                    long jMax4 = this.f11524s0;
                    boolean z27 = this.f11507f0;
                    list = this.f11487M;
                    if (z27) {
                        b[] bVarArr2 = this.f11494Y;
                        int length2 = bVarArr2.length;
                        int i16 = 0;
                        while (i16 < length2) {
                            b bVar5 = bVarArr2[i16];
                            synchronized (bVar5) {
                                j13 = j23;
                                z11 = z25;
                                jMax2 = Math.max(bVar5.f16631v, bVar5.o(bVar5.f16628s));
                            }
                            jMax4 = Math.max(jMax4, jMax2);
                            i16++;
                            j23 = j13;
                            z25 = z11;
                        }
                    }
                    z10 = z25;
                    j10 = j23;
                    j11 = jMax;
                    j12 = jMax4;
                }
                f.b bVar6 = this.f11485H;
                bVar6.f11413a = null;
                bVar6.f11414b = false;
                bVar6.f11415c = null;
                boolean z28 = (this.f11509g0 || !list.isEmpty()) ? z10 : false;
                f fVar5 = this.f11502d;
                fVar5.getClass();
                g gVar4 = list.isEmpty() ? null : (g) Re.M.d(list);
                int iB = gVar4 == null ? -1 : fVar5.f11402h.b(gVar4.f19107d);
                long j27 = fVar.f31985a;
                long jMax5 = j11 - j27;
                long j28 = fVar5.f11412s;
                long j29 = j28 != j10 ? j28 - j27 : j10;
                if (gVar4 != null && !fVar5.f11410q) {
                    j14 = j29;
                    long j30 = gVar4.f19111h - gVar4.f19110g;
                    j15 = j27;
                    jMax5 = Math.max(0L, jMax5 - j30);
                    if (j14 != j10) {
                        jMax3 = Math.max(0L, j14 - j30);
                    }
                    S3.e[] eVarArrB = fVar5.b(gVar4, j11);
                    if (iB != -1) {
                        U3.q qVar = fVar5.f11411r;
                        j16 = j11;
                        boolean z29 = qVar.a(qVar.indexOf(iB), SystemClock.elapsedRealtime()) ? z10 : false;
                        boolean z30 = z29;
                        i10 = iB;
                        gVar = gVar4;
                        fVar5.f11411r.b(j15, jMax5, jMax3, list, eVarArrB);
                        selectedIndexInTrackGroup = fVar5.f11411r.getSelectedIndexInTrackGroup();
                        if (i10 != selectedIndexInTrackGroup) {
                            z12 = z10;
                        } else {
                            z12 = false;
                        }
                        mVarArr = fVar5.f11399e;
                        uriC = mVarArr[selectedIndexInTrackGroup].c();
                        bVar = fVar5.f11401g;
                        if (bVar.n(uriC)) {
                            dVarG = bVar.g(uriC, z10);
                            dVarG.getClass();
                            fVar5.f11410q = dVarG.f12130c;
                            if (dVarG.f12025o) {
                                j17 = j10;
                            } else {
                                j17 = (dVarG.f12019h + dVarG.f12031u) - bVar.f11984U;
                            }
                            fVar5.f11412s = j17;
                            j18 = dVarG.f12019h - bVar.f11984U;
                            Pair<Long, Integer> pairE = fVar5.e(gVar, z12, dVarG, j18, j16);
                            jLongValue = ((Long) pairE.first).longValue();
                            iIntValue = ((Integer) pairE.second).intValue();
                            if (z12 && !z30 && gVar != null && (jLongValue < dVarG.f12022k || ((eVarF = f.f(dVarG, jLongValue, iIntValue)) != null && j18 + eVarF.f11419a.f12088e < j12))) {
                                Uri uriC2 = mVarArr[i10].c();
                                M3.d dVarG2 = bVar.g(uriC2, true);
                                dVarG2.getClass();
                                j18 = dVarG2.f12019h - bVar.f11984U;
                                Pair<Long, Integer> pairE2 = fVar5.e(gVar, false, dVarG2, j18, j16);
                                long jLongValue2 = ((Long) pairE2.first).longValue();
                                iIntValue = ((Integer) pairE2.second).intValue();
                                uriC = uriC2;
                                jLongValue = jLongValue2;
                                dVarG = dVarG2;
                                selectedIndexInTrackGroup = i10;
                            }
                            if (selectedIndexInTrackGroup != i10 && i10 != -1) {
                                bVar.b(mVarArr[i10].c());
                            }
                            j19 = dVarG.f12022k;
                            if (jLongValue < j19) {
                                fVar5.f11407n = new C1852b();
                            } else {
                                eVarF2 = f.f(dVarG, jLongValue, iIntValue);
                                if (eVarF2 != null) {
                                    r20.f11409p = null;
                                    SystemClock.elapsedRealtime();
                                    fVar2 = eVarF2.f11419a;
                                    eVar = fVar2.f12085b;
                                    if (eVar != null || (str3 = eVar.f12090g) == null) {
                                        uriD = null;
                                    } else {
                                        uriD = V.d(dVarG.f12128a, str3);
                                    }
                                    aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                    bVar6.f11413a = aVarG;
                                    if (aVarG == null) {
                                        str = fVar2.f12090g;
                                        if (str == null) {
                                            uriD2 = null;
                                        } else {
                                            uriD2 = V.d(dVarG.f12128a, str);
                                        }
                                        aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                        bVar6.f11413a = aVarG2;
                                        if (aVarG2 == null) {
                                            z13 = fVar2 instanceof M3.d.c;
                                            z14 = dVarG.f12130c;
                                            if (z13) {
                                                z15 = z14;
                                            } else if (!((M3.d.c) fVar2).f12077x || (eVarF2.f11421c == 0 && z14)) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            j20 = fVar2.f12088e;
                                            if (gVar == 0) {
                                                AtomicInteger atomicInteger = g.f11423M;
                                            } else {
                                                if (uriC.equals(gVar.f11437m) || !gVar.f11431H) {
                                                    z16 = z15 || j18 + j20 < j16;
                                                }
                                                z17 = eVarF2.f11422d;
                                                if (z16 || !z17) {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason = r20.f11411r.getSelectionReason();
                                                    Object selectionData = r20.f11411r.getSelectionData();
                                                    boolean z31 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger2 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z32 = z18;
                                                    Uri uriD3 = V.d(str2, fVar2.f12084a);
                                                    if (!z17 || z32) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 0;
                                                    }
                                                    F3.m.u(uriD3, "The uri must be set.");
                                                    F3.n nVar3 = new F3.n(uriD3, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str4 = fVar2.f12091h;
                                                        str4.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str4);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str5 = eVar2.f12091h;
                                                            str5.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str5);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z33 = z23;
                                                        Uri uriD4 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD4, "The uri must be set.");
                                                        F3.n nVar4 = new F3.n(uriD4, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z33;
                                                        fVar4 = aVar2;
                                                        nVar = nVar4;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j31 = j18 + j20;
                                                    long j32 = j31 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2 || (nVar != null && nVar2 != null && nVar.f3759a.equals(nVar2.f3759a) && nVar.f3764f == nVar2.f3764f)) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = false;
                                                        }
                                                        if (uriC.equals(gVar.f11437m) || !gVar.f11431H) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = true;
                                                        }
                                                        if (z21 || !z22 || gVar.f11433J || gVar.l != i12) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = gVar.f11426C;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar5 = gVar2;
                                                    boolean z34 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar3, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason, selectionData, j31, j32, eVarF2.f11420b, eVarF2.f11421c, z34, i12, fVar2.l, z31, u9, fVar2.f12089f, hVar, gVar5, k10, z16, z15, r20.f11405k);
                                                }
                                            }
                                            z17 = eVarF2.f11422d;
                                            if (z16) {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason2 = r20.f11411r.getSelectionReason();
                                                Object selectionData2 = r20.f11411r.getSelectionData();
                                                boolean z35 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger3 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z36 = z18;
                                                Uri uriD5 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD5, "The uri must be set.");
                                                F3.n nVar5 = new F3.n(uriD5, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str6 = fVar2.f12091h;
                                                    str6.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str6);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str7 = eVar2.f12091h;
                                                        str7.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str7);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z37 = z23;
                                                    Uri uriD6 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD6, "The uri must be set.");
                                                    F3.n nVar6 = new F3.n(uriD6, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z37;
                                                    fVar4 = aVar2;
                                                    nVar = nVar6;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j33 = j18 + j20;
                                                long j34 = j33 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar6 = gVar2;
                                                boolean z38 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar5, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason2, selectionData2, j33, j34, eVarF2.f11420b, eVarF2.f11421c, z38, i12, fVar2.l, z35, u9, fVar2.f12089f, hVar, gVar6, k10, z16, z15, r20.f11405k);
                                            } else {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason3 = r20.f11411r.getSelectionReason();
                                                Object selectionData3 = r20.f11411r.getSelectionData();
                                                boolean z39 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger4 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z310 = z18;
                                                Uri uriD7 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD7, "The uri must be set.");
                                                F3.n nVar7 = new F3.n(uriD7, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str8 = fVar2.f12091h;
                                                    str8.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str8);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str9 = eVar2.f12091h;
                                                        str9.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str9);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z311 = z23;
                                                    Uri uriD8 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD8, "The uri must be set.");
                                                    F3.n nVar8 = new F3.n(uriD8, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z311;
                                                    fVar4 = aVar2;
                                                    nVar = nVar8;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j35 = j18 + j20;
                                                long j36 = j35 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar7 = gVar2;
                                                boolean z312 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar7, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason3, selectionData3, j35, j36, eVarF2.f11420b, eVarF2.f11421c, z312, i12, fVar2.l, z39, u9, fVar2.f12089f, hVar, gVar7, k10, z16, z15, r20.f11405k);
                                            }
                                        }
                                    }
                                } else if (dVarG.f12025o) {
                                    if (!z28) {
                                        e10 = dVarG.f12028r;
                                        if (e10.isEmpty()) {
                                            eVarF2 = new f.e((M3.d.f) Re.M.d(e10), (j19 + ((long) e10.size())) - 1, -1);
                                            r20.f11409p = null;
                                            SystemClock.elapsedRealtime();
                                            fVar2 = eVarF2.f11419a;
                                            eVar = fVar2.f12085b;
                                            if (eVar != null) {
                                                uriD = null;
                                            } else {
                                                uriD = null;
                                            }
                                            aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                            bVar6.f11413a = aVarG;
                                            if (aVarG == null) {
                                                str = fVar2.f12090g;
                                                if (str == null) {
                                                    uriD2 = null;
                                                } else {
                                                    uriD2 = V.d(dVarG.f12128a, str);
                                                }
                                                aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                                bVar6.f11413a = aVarG2;
                                                if (aVarG2 == null) {
                                                    z13 = fVar2 instanceof M3.d.c;
                                                    z14 = dVarG.f12130c;
                                                    if (z13) {
                                                        z15 = z14;
                                                    } else if (((M3.d.c) fVar2).f12077x) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = true;
                                                    }
                                                    j20 = fVar2.f12088e;
                                                    if (gVar == 0) {
                                                        AtomicInteger atomicInteger5 = g.f11423M;
                                                    } else {
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            if (z15) {
                                                            }
                                                        } else if (z15) {
                                                        }
                                                        z17 = eVarF2.f11422d;
                                                        if (z16) {
                                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                            int selectionReason4 = r20.f11411r.getSelectionReason();
                                                            Object selectionData4 = r20.f11411r.getSelectionData();
                                                            boolean z313 = r20.l;
                                                            sVar = r20.f11404j;
                                                            if (uriD2 == null) {
                                                                sVar.getClass();
                                                                bArr = null;
                                                            } else {
                                                                bArr = ((e) sVar.f685a).get(uriD2);
                                                            }
                                                            if (uriD == null) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                                            }
                                                            AtomicInteger atomicInteger6 = g.f11423M;
                                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            map = Collections.EMPTY_MAP;
                                                            str2 = dVarG.f12128a;
                                                            boolean z314 = z18;
                                                            Uri uriD9 = V.d(str2, fVar2.f12084a);
                                                            if (z17) {
                                                                i11 = 8;
                                                            } else {
                                                                i11 = 8;
                                                            }
                                                            F3.m.u(uriD9, "The uri must be set.");
                                                            F3.n nVar9 = new F3.n(uriD9, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                            if (bArr != null) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                            if (z19) {
                                                                String str10 = fVar2.f12091h;
                                                                str10.getClass();
                                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str10);
                                                            } else {
                                                                bArrJ = null;
                                                            }
                                                            fVar3 = r20.f11396b;
                                                            if (bArr != null) {
                                                                bArrJ.getClass();
                                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                                            } else {
                                                                aVar = fVar3;
                                                            }
                                                            eVar2 = fVar2.f12085b;
                                                            if (eVar2 != null) {
                                                                if (bArr2 != null) {
                                                                    z23 = true;
                                                                } else {
                                                                    z23 = false;
                                                                }
                                                                if (z23) {
                                                                    String str11 = eVar2.f12091h;
                                                                    str11.getClass();
                                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11);
                                                                } else {
                                                                    bArrJ2 = null;
                                                                }
                                                                boolean z315 = z23;
                                                                Uri uriD10 = V.d(str2, eVar2.f12084a);
                                                                F3.m.u(uriD10, "The uri must be set.");
                                                                F3.n nVar10 = new F3.n(uriD10, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                                if (bArr2 != null) {
                                                                    bArrJ2.getClass();
                                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                                } else {
                                                                    aVar2 = fVar3;
                                                                }
                                                                z20 = z315;
                                                                fVar4 = aVar2;
                                                                nVar = nVar10;
                                                            } else {
                                                                nVar = null;
                                                                fVar4 = null;
                                                                z20 = false;
                                                            }
                                                            long j37 = j18 + j20;
                                                            long j38 = j37 + fVar2.f12086c;
                                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                                            if (gVar != 0) {
                                                                nVar2 = gVar.f11441q;
                                                                if (nVar != nVar2) {
                                                                    z21 = true;
                                                                } else {
                                                                    z21 = true;
                                                                }
                                                                if (uriC.equals(gVar.f11437m)) {
                                                                    z22 = false;
                                                                } else {
                                                                    z22 = false;
                                                                }
                                                                if (z21) {
                                                                    hVar2 = null;
                                                                } else {
                                                                    hVar2 = null;
                                                                }
                                                                gVar2 = gVar.f11448y;
                                                                k10 = gVar.f11449z;
                                                                hVar = hVar2;
                                                            } else {
                                                                gVar2 = new p274n4.g(null);
                                                                hVar = null;
                                                                k10 = new C3.K(10);
                                                            }
                                                            p274n4.g gVar8 = gVar2;
                                                            boolean z316 = !z17;
                                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                            u9 = (U) sparseArray.get(i12);
                                                            if (u9 == null) {
                                                                u9 = new U(9223372036854775806L);
                                                                sparseArray.put(i12, u9);
                                                            }
                                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar9, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason4, selectionData4, j37, j38, eVarF2.f11420b, eVarF2.f11421c, z316, i12, fVar2.l, z313, u9, fVar2.f12089f, hVar, gVar8, k10, z16, z15, r20.f11405k);
                                                        } else {
                                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                            int selectionReason5 = r20.f11411r.getSelectionReason();
                                                            Object selectionData5 = r20.f11411r.getSelectionData();
                                                            boolean z317 = r20.l;
                                                            sVar = r20.f11404j;
                                                            if (uriD2 == null) {
                                                                sVar.getClass();
                                                                bArr = null;
                                                            } else {
                                                                bArr = ((e) sVar.f685a).get(uriD2);
                                                            }
                                                            if (uriD == null) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                                            }
                                                            AtomicInteger atomicInteger7 = g.f11423M;
                                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                                z18 = true;
                                                            } else {
                                                                z18 = false;
                                                            }
                                                            map = Collections.EMPTY_MAP;
                                                            str2 = dVarG.f12128a;
                                                            boolean z318 = z18;
                                                            Uri uriD11 = V.d(str2, fVar2.f12084a);
                                                            if (z17) {
                                                                i11 = 8;
                                                            } else {
                                                                i11 = 8;
                                                            }
                                                            F3.m.u(uriD11, "The uri must be set.");
                                                            F3.n nVar11 = new F3.n(uriD11, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                            if (bArr != null) {
                                                                z19 = true;
                                                            } else {
                                                                z19 = false;
                                                            }
                                                            if (z19) {
                                                                String str12 = fVar2.f12091h;
                                                                str12.getClass();
                                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str12);
                                                            } else {
                                                                bArrJ = null;
                                                            }
                                                            fVar3 = r20.f11396b;
                                                            if (bArr != null) {
                                                                bArrJ.getClass();
                                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                                            } else {
                                                                aVar = fVar3;
                                                            }
                                                            eVar2 = fVar2.f12085b;
                                                            if (eVar2 != null) {
                                                                if (bArr2 != null) {
                                                                    z23 = true;
                                                                } else {
                                                                    z23 = false;
                                                                }
                                                                if (z23) {
                                                                    String str13 = eVar2.f12091h;
                                                                    str13.getClass();
                                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str13);
                                                                } else {
                                                                    bArrJ2 = null;
                                                                }
                                                                boolean z319 = z23;
                                                                Uri uriD12 = V.d(str2, eVar2.f12084a);
                                                                F3.m.u(uriD12, "The uri must be set.");
                                                                F3.n nVar12 = new F3.n(uriD12, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                                if (bArr2 != null) {
                                                                    bArrJ2.getClass();
                                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                                } else {
                                                                    aVar2 = fVar3;
                                                                }
                                                                z20 = z319;
                                                                fVar4 = aVar2;
                                                                nVar = nVar12;
                                                            } else {
                                                                nVar = null;
                                                                fVar4 = null;
                                                                z20 = false;
                                                            }
                                                            long j39 = j18 + j20;
                                                            long j310 = j39 + fVar2.f12086c;
                                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                                            if (gVar != 0) {
                                                                nVar2 = gVar.f11441q;
                                                                if (nVar != nVar2) {
                                                                    z21 = true;
                                                                } else {
                                                                    z21 = true;
                                                                }
                                                                if (uriC.equals(gVar.f11437m)) {
                                                                    z22 = false;
                                                                } else {
                                                                    z22 = false;
                                                                }
                                                                if (z21) {
                                                                    hVar2 = null;
                                                                } else {
                                                                    hVar2 = null;
                                                                }
                                                                gVar2 = gVar.f11448y;
                                                                k10 = gVar.f11449z;
                                                                hVar = hVar2;
                                                            } else {
                                                                gVar2 = new p274n4.g(null);
                                                                hVar = null;
                                                                k10 = new C3.K(10);
                                                            }
                                                            p274n4.g gVar9 = gVar2;
                                                            boolean z3110 = !z17;
                                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                            u9 = (U) sparseArray.get(i12);
                                                            if (u9 == null) {
                                                                u9 = new U(9223372036854775806L);
                                                                sparseArray.put(i12, u9);
                                                            }
                                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar11, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason5, selectionData5, j39, j310, eVarF2.f11420b, eVarF2.f11421c, z3110, i12, fVar2.l, z317, u9, fVar2.f12089f, hVar, gVar9, k10, z16, z15, r20.f11405k);
                                                        }
                                                    }
                                                    z17 = eVarF2.f11422d;
                                                    if (z16) {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason6 = r20.f11411r.getSelectionReason();
                                                        Object selectionData6 = r20.f11411r.getSelectionData();
                                                        boolean z3111 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger8 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z3112 = z18;
                                                        Uri uriD13 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD13, "The uri must be set.");
                                                        F3.n nVar13 = new F3.n(uriD13, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str14 = fVar2.f12091h;
                                                            str14.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str14);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str15 = eVar2.f12091h;
                                                                str15.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str15);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z3113 = z23;
                                                            Uri uriD14 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD14, "The uri must be set.");
                                                            F3.n nVar14 = new F3.n(uriD14, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z3113;
                                                            fVar4 = aVar2;
                                                            nVar = nVar14;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j311 = j18 + j20;
                                                        long j312 = j311 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar10 = gVar2;
                                                        boolean z3114 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar13, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason6, selectionData6, j311, j312, eVarF2.f11420b, eVarF2.f11421c, z3114, i12, fVar2.l, z3111, u9, fVar2.f12089f, hVar, gVar10, k10, z16, z15, r20.f11405k);
                                                    } else {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason7 = r20.f11411r.getSelectionReason();
                                                        Object selectionData7 = r20.f11411r.getSelectionData();
                                                        boolean z3115 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger9 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z3116 = z18;
                                                        Uri uriD15 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD15, "The uri must be set.");
                                                        F3.n nVar15 = new F3.n(uriD15, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str16 = fVar2.f12091h;
                                                            str16.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str16);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str17 = eVar2.f12091h;
                                                                str17.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str17);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z3117 = z23;
                                                            Uri uriD16 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD16, "The uri must be set.");
                                                            F3.n nVar16 = new F3.n(uriD16, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z3117;
                                                            fVar4 = aVar2;
                                                            nVar = nVar16;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j313 = j18 + j20;
                                                        long j314 = j313 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar11 = gVar2;
                                                        boolean z3118 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar15, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason7, selectionData7, j313, j314, eVarF2.f11420b, eVarF2.f11421c, z3118, i12, fVar2.l, z3115, u9, fVar2.f12089f, hVar, gVar11, k10, z16, z15, r20.f11405k);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    bVar6.f11414b = true;
                                } else {
                                    bVar6.f11415c = uriC;
                                    r20.f11409p = uriC;
                                }
                            }
                        } else {
                            bVar6.f11415c = uriC;
                            fVar5.f11409p = uriC;
                        }
                        z24 = bVar6.f11414b;
                        bVar2 = bVar6.f11413a;
                        uri = bVar6.f11415c;
                        if (z24) {
                            this.f11525t0 = j10;
                            this.f11528w0 = true;
                            return true;
                        }
                        if (bVar2 == null) {
                            if (uri != null) {
                                return false;
                            }
                            i.this.f11464b.q(uri);
                            return false;
                        }
                        if (bVar2 instanceof g) {
                            gVar3 = (g) bVar2;
                            arrayList = this.f11486L;
                            if (!arrayList.isEmpty()) {
                                if (!r().c()) {
                                    q(arrayList.size() - 1);
                                }
                                if (gVar3.f11438n && gVar3.f11435L) {
                                    for (size = arrayList.size() - 1; size >= 0; size--) {
                                        j21 = arrayList.get(size).f19110g;
                                        j22 = gVar3.f19110g;
                                        if (j21 >= j22) {
                                            break;
                                        }
                                        if (j21 != j22 && m(size)) {
                                            q(size);
                                            gVar3.f11435L = false;
                                            break;
                                        }
                                    }
                                }
                            }
                            this.f11484B0 = gVar3;
                            this.f11512i0 = gVar3.f19107d;
                            this.f11525t0 = C.TIME_UNSET;
                            arrayList.add(gVar3);
                            E.b bVar7 = E.f22670b;
                            aVar3 = new E.a();
                            for (b bVar8 : this.f11494Y) {
                                aVar3.c(Integer.valueOf(bVar8.f16626q + bVar8.f16625p));
                            }
                            l0 l0VarG = aVar3.g();
                            gVar3.f11427D = this;
                            gVar3.f11432I = l0VarG;
                            bVarArr = this.f11494Y;
                            length = bVarArr.length;
                            i14 = 0;
                            while (i14 < length) {
                                bVar3 = bVarArr[i14];
                                bVar3.getClass();
                                bVar3.f16606E = gVar3.f11436k;
                                if (gVar3.f11435L) {
                                    i15 = 1;
                                    bVar3.f16610I = true;
                                } else {
                                    i15 = 1;
                                }
                                i14 += i15;
                            }
                        }
                        this.f11493X = bVar2;
                        jVar.d(bVar2, this, this.f11515k.getMinimumLoadableRetryCount(bVar2.f19106c));
                        return true;
                    }
                    j16 = j11;
                    boolean z320 = z29;
                    i10 = iB;
                    gVar = gVar4;
                    fVar5.f11411r.b(j15, jMax5, jMax3, list, eVarArrB);
                    selectedIndexInTrackGroup = fVar5.f11411r.getSelectedIndexInTrackGroup();
                    if (i10 != selectedIndexInTrackGroup) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    mVarArr = fVar5.f11399e;
                    uriC = mVarArr[selectedIndexInTrackGroup].c();
                    bVar = fVar5.f11401g;
                    if (bVar.n(uriC)) {
                        bVar6.f11415c = uriC;
                        fVar5.f11409p = uriC;
                    } else {
                        dVarG = bVar.g(uriC, z10);
                        dVarG.getClass();
                        fVar5.f11410q = dVarG.f12130c;
                        if (dVarG.f12025o) {
                            j17 = j10;
                        } else {
                            j17 = (dVarG.f12019h + dVarG.f12031u) - bVar.f11984U;
                        }
                        fVar5.f11412s = j17;
                        j18 = dVarG.f12019h - bVar.f11984U;
                        Pair<Long, Integer> pairE3 = fVar5.e(gVar, z12, dVarG, j18, j16);
                        jLongValue = ((Long) pairE3.first).longValue();
                        iIntValue = ((Integer) pairE3.second).intValue();
                        if (z12) {
                            Uri uriC3 = mVarArr[i10].c();
                            M3.d dVarG3 = bVar.g(uriC3, true);
                            dVarG3.getClass();
                            j18 = dVarG3.f12019h - bVar.f11984U;
                            Pair<Long, Integer> pairE4 = fVar5.e(gVar, false, dVarG3, j18, j16);
                            long jLongValue3 = ((Long) pairE4.first).longValue();
                            iIntValue = ((Integer) pairE4.second).intValue();
                            uriC = uriC3;
                            jLongValue = jLongValue3;
                            dVarG = dVarG3;
                            selectedIndexInTrackGroup = i10;
                        }
                        if (selectedIndexInTrackGroup != i10) {
                            bVar.b(mVarArr[i10].c());
                        }
                        j19 = dVarG.f12022k;
                        if (jLongValue < j19) {
                            fVar5.f11407n = new C1852b();
                        } else {
                            eVarF2 = f.f(dVarG, jLongValue, iIntValue);
                            if (eVarF2 != null) {
                                r20.f11409p = null;
                                SystemClock.elapsedRealtime();
                                fVar2 = eVarF2.f11419a;
                                eVar = fVar2.f12085b;
                                if (eVar != null) {
                                    uriD = null;
                                } else {
                                    uriD = null;
                                }
                                aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                bVar6.f11413a = aVarG;
                                if (aVarG == null) {
                                    str = fVar2.f12090g;
                                    if (str == null) {
                                        uriD2 = null;
                                    } else {
                                        uriD2 = V.d(dVarG.f12128a, str);
                                    }
                                    aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                    bVar6.f11413a = aVarG2;
                                    if (aVarG2 == null) {
                                        z13 = fVar2 instanceof M3.d.c;
                                        z14 = dVarG.f12130c;
                                        if (z13) {
                                            z15 = z14;
                                        } else if (((M3.d.c) fVar2).f12077x) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        j20 = fVar2.f12088e;
                                        if (gVar == 0) {
                                            AtomicInteger atomicInteger10 = g.f11423M;
                                        } else {
                                            if (uriC.equals(gVar.f11437m)) {
                                                if (z15) {
                                                }
                                            } else if (z15) {
                                            }
                                            z17 = eVarF2.f11422d;
                                            if (z16) {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason8 = r20.f11411r.getSelectionReason();
                                                Object selectionData8 = r20.f11411r.getSelectionData();
                                                boolean z3119 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger11 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z31110 = z18;
                                                Uri uriD17 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD17, "The uri must be set.");
                                                F3.n nVar17 = new F3.n(uriD17, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str18 = fVar2.f12091h;
                                                    str18.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str18);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str19 = eVar2.f12091h;
                                                        str19.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str19);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z31111 = z23;
                                                    Uri uriD18 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD18, "The uri must be set.");
                                                    F3.n nVar18 = new F3.n(uriD18, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z31111;
                                                    fVar4 = aVar2;
                                                    nVar = nVar18;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j315 = j18 + j20;
                                                long j316 = j315 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar12 = gVar2;
                                                boolean z31112 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar17, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason8, selectionData8, j315, j316, eVarF2.f11420b, eVarF2.f11421c, z31112, i12, fVar2.l, z3119, u9, fVar2.f12089f, hVar, gVar12, k10, z16, z15, r20.f11405k);
                                            } else {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason9 = r20.f11411r.getSelectionReason();
                                                Object selectionData9 = r20.f11411r.getSelectionData();
                                                boolean z31113 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger12 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z31114 = z18;
                                                Uri uriD19 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD19, "The uri must be set.");
                                                F3.n nVar19 = new F3.n(uriD19, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str110 = fVar2.f12091h;
                                                    str110.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str110);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str111 = eVar2.f12091h;
                                                        str111.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z31115 = z23;
                                                    Uri uriD110 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD110, "The uri must be set.");
                                                    F3.n nVar110 = new F3.n(uriD110, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z31115;
                                                    fVar4 = aVar2;
                                                    nVar = nVar110;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j317 = j18 + j20;
                                                long j318 = j317 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar13 = gVar2;
                                                boolean z31116 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar19, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason9, selectionData9, j317, j318, eVarF2.f11420b, eVarF2.f11421c, z31116, i12, fVar2.l, z31113, u9, fVar2.f12089f, hVar, gVar13, k10, z16, z15, r20.f11405k);
                                            }
                                        }
                                        z17 = eVarF2.f11422d;
                                        if (z16) {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason10 = r20.f11411r.getSelectionReason();
                                            Object selectionData10 = r20.f11411r.getSelectionData();
                                            boolean z31117 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger13 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z31118 = z18;
                                            Uri uriD111 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD111, "The uri must be set.");
                                            F3.n nVar111 = new F3.n(uriD111, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str112 = fVar2.f12091h;
                                                str112.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str112);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str113 = eVar2.f12091h;
                                                    str113.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str113);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z31119 = z23;
                                                Uri uriD112 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD112, "The uri must be set.");
                                                F3.n nVar112 = new F3.n(uriD112, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z31119;
                                                fVar4 = aVar2;
                                                nVar = nVar112;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j319 = j18 + j20;
                                            long j3110 = j319 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar14 = gVar2;
                                            boolean z311110 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar111, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason10, selectionData10, j319, j3110, eVarF2.f11420b, eVarF2.f11421c, z311110, i12, fVar2.l, z31117, u9, fVar2.f12089f, hVar, gVar14, k10, z16, z15, r20.f11405k);
                                        } else {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason11 = r20.f11411r.getSelectionReason();
                                            Object selectionData11 = r20.f11411r.getSelectionData();
                                            boolean z311111 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger14 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z311112 = z18;
                                            Uri uriD113 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD113, "The uri must be set.");
                                            F3.n nVar113 = new F3.n(uriD113, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str114 = fVar2.f12091h;
                                                str114.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str114);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str115 = eVar2.f12091h;
                                                    str115.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str115);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z311113 = z23;
                                                Uri uriD114 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD114, "The uri must be set.");
                                                F3.n nVar114 = new F3.n(uriD114, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z311113;
                                                fVar4 = aVar2;
                                                nVar = nVar114;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j3111 = j18 + j20;
                                            long j3112 = j3111 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar15 = gVar2;
                                            boolean z311114 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar113, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason11, selectionData11, j3111, j3112, eVarF2.f11420b, eVarF2.f11421c, z311114, i12, fVar2.l, z311111, u9, fVar2.f12089f, hVar, gVar15, k10, z16, z15, r20.f11405k);
                                        }
                                    }
                                }
                            } else if (dVarG.f12025o) {
                                bVar6.f11415c = uriC;
                                r20.f11409p = uriC;
                            } else {
                                if (!z28) {
                                    e10 = dVarG.f12028r;
                                    if (e10.isEmpty()) {
                                        eVarF2 = new f.e((M3.d.f) Re.M.d(e10), (j19 + ((long) e10.size())) - 1, -1);
                                        r20.f11409p = null;
                                        SystemClock.elapsedRealtime();
                                        fVar2 = eVarF2.f11419a;
                                        eVar = fVar2.f12085b;
                                        if (eVar != null) {
                                            uriD = null;
                                        } else {
                                            uriD = null;
                                        }
                                        aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                        bVar6.f11413a = aVarG;
                                        if (aVarG == null) {
                                            str = fVar2.f12090g;
                                            if (str == null) {
                                                uriD2 = null;
                                            } else {
                                                uriD2 = V.d(dVarG.f12128a, str);
                                            }
                                            aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                            bVar6.f11413a = aVarG2;
                                            if (aVarG2 == null) {
                                                z13 = fVar2 instanceof M3.d.c;
                                                z14 = dVarG.f12130c;
                                                if (z13) {
                                                    z15 = z14;
                                                } else if (((M3.d.c) fVar2).f12077x) {
                                                    z15 = true;
                                                } else {
                                                    z15 = true;
                                                }
                                                j20 = fVar2.f12088e;
                                                if (gVar == 0) {
                                                    AtomicInteger atomicInteger15 = g.f11423M;
                                                } else {
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        if (z15) {
                                                        }
                                                    } else if (z15) {
                                                    }
                                                    z17 = eVarF2.f11422d;
                                                    if (z16) {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason12 = r20.f11411r.getSelectionReason();
                                                        Object selectionData12 = r20.f11411r.getSelectionData();
                                                        boolean z311115 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger16 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z311116 = z18;
                                                        Uri uriD115 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD115, "The uri must be set.");
                                                        F3.n nVar115 = new F3.n(uriD115, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str116 = fVar2.f12091h;
                                                            str116.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str116);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str117 = eVar2.f12091h;
                                                                str117.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str117);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z311117 = z23;
                                                            Uri uriD116 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD116, "The uri must be set.");
                                                            F3.n nVar116 = new F3.n(uriD116, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z311117;
                                                            fVar4 = aVar2;
                                                            nVar = nVar116;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j3113 = j18 + j20;
                                                        long j3114 = j3113 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar16 = gVar2;
                                                        boolean z311118 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar115, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason12, selectionData12, j3113, j3114, eVarF2.f11420b, eVarF2.f11421c, z311118, i12, fVar2.l, z311115, u9, fVar2.f12089f, hVar, gVar16, k10, z16, z15, r20.f11405k);
                                                    } else {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason13 = r20.f11411r.getSelectionReason();
                                                        Object selectionData13 = r20.f11411r.getSelectionData();
                                                        boolean z311119 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger17 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z3111110 = z18;
                                                        Uri uriD117 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD117, "The uri must be set.");
                                                        F3.n nVar117 = new F3.n(uriD117, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str118 = fVar2.f12091h;
                                                            str118.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str118);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str119 = eVar2.f12091h;
                                                                str119.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str119);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z3111111 = z23;
                                                            Uri uriD118 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD118, "The uri must be set.");
                                                            F3.n nVar118 = new F3.n(uriD118, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z3111111;
                                                            fVar4 = aVar2;
                                                            nVar = nVar118;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j3115 = j18 + j20;
                                                        long j3116 = j3115 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar17 = gVar2;
                                                        boolean z3111112 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar117, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason13, selectionData13, j3115, j3116, eVarF2.f11420b, eVarF2.f11421c, z3111112, i12, fVar2.l, z311119, u9, fVar2.f12089f, hVar, gVar17, k10, z16, z15, r20.f11405k);
                                                    }
                                                }
                                                z17 = eVarF2.f11422d;
                                                if (z16) {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason14 = r20.f11411r.getSelectionReason();
                                                    Object selectionData14 = r20.f11411r.getSelectionData();
                                                    boolean z3111113 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger18 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z3111114 = z18;
                                                    Uri uriD119 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD119, "The uri must be set.");
                                                    F3.n nVar119 = new F3.n(uriD119, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1110 = fVar2.f12091h;
                                                        str1110.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str1110);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1111 = eVar2.f12091h;
                                                            str1111.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1111);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z3111115 = z23;
                                                        Uri uriD1110 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD1110, "The uri must be set.");
                                                        F3.n nVar1110 = new F3.n(uriD1110, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z3111115;
                                                        fVar4 = aVar2;
                                                        nVar = nVar1110;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j3117 = j18 + j20;
                                                    long j3118 = j3117 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar18 = gVar2;
                                                    boolean z3111116 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar119, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason14, selectionData14, j3117, j3118, eVarF2.f11420b, eVarF2.f11421c, z3111116, i12, fVar2.l, z3111113, u9, fVar2.f12089f, hVar, gVar18, k10, z16, z15, r20.f11405k);
                                                } else {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason15 = r20.f11411r.getSelectionReason();
                                                    Object selectionData15 = r20.f11411r.getSelectionData();
                                                    boolean z3111117 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger19 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z3111118 = z18;
                                                    Uri uriD1111 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD1111, "The uri must be set.");
                                                    F3.n nVar1111 = new F3.n(uriD1111, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1112 = fVar2.f12091h;
                                                        str1112.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str1112);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1113 = eVar2.f12091h;
                                                            str1113.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1113);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z3111119 = z23;
                                                        Uri uriD1112 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD1112, "The uri must be set.");
                                                        F3.n nVar1112 = new F3.n(uriD1112, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z3111119;
                                                        fVar4 = aVar2;
                                                        nVar = nVar1112;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j3119 = j18 + j20;
                                                    long j31110 = j3119 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar19 = gVar2;
                                                    boolean z31111110 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar1111, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason15, selectionData15, j3119, j31110, eVarF2.f11420b, eVarF2.f11421c, z31111110, i12, fVar2.l, z3111117, u9, fVar2.f12089f, hVar, gVar19, k10, z16, z15, r20.f11405k);
                                                }
                                            }
                                        }
                                    }
                                }
                                bVar6.f11414b = true;
                            }
                        }
                    }
                    z24 = bVar6.f11414b;
                    bVar2 = bVar6.f11413a;
                    uri = bVar6.f11415c;
                    if (z24) {
                        this.f11525t0 = j10;
                        this.f11528w0 = true;
                        return true;
                    }
                    if (bVar2 == null) {
                        if (uri != null) {
                            return false;
                        }
                        i.this.f11464b.q(uri);
                        return false;
                    }
                    if (bVar2 instanceof g) {
                        gVar3 = (g) bVar2;
                        arrayList = this.f11486L;
                        if (!arrayList.isEmpty()) {
                            if (!r().c()) {
                                q(arrayList.size() - 1);
                            }
                            if (gVar3.f11438n) {
                                while (size >= 0) {
                                    j21 = arrayList.get(size).f19110g;
                                    j22 = gVar3.f19110g;
                                    if (j21 >= j22) {
                                        break;
                                        break;
                                    }
                                    if (j21 != j22) {
                                    }
                                }
                            }
                        }
                        this.f11484B0 = gVar3;
                        this.f11512i0 = gVar3.f19107d;
                        this.f11525t0 = C.TIME_UNSET;
                        arrayList.add(gVar3);
                        E.b bVar9 = E.f22670b;
                        aVar3 = new E.a();
                        while (i13 < r6) {
                            aVar3.c(Integer.valueOf(bVar8.f16626q + bVar8.f16625p));
                        }
                        l0 l0VarG2 = aVar3.g();
                        gVar3.f11427D = this;
                        gVar3.f11432I = l0VarG2;
                        bVarArr = this.f11494Y;
                        length = bVarArr.length;
                        i14 = 0;
                        while (i14 < length) {
                            bVar3 = bVarArr[i14];
                            bVar3.getClass();
                            bVar3.f16606E = gVar3.f11436k;
                            if (gVar3.f11435L) {
                                i15 = 1;
                                bVar3.f16610I = true;
                            } else {
                                i15 = 1;
                            }
                            i14 += i15;
                        }
                    }
                    this.f11493X = bVar2;
                    jVar.d(bVar2, this, this.f11515k.getMinimumLoadableRetryCount(bVar2.f19106c));
                    return true;
                }
                j14 = j29;
                j15 = j27;
                jMax3 = j14;
                S3.e[] eVarArrB2 = fVar5.b(gVar4, j11);
                if (iB != -1) {
                    U3.q qVar2 = fVar5.f11411r;
                    j16 = j11;
                    if (qVar2.a(qVar2.indexOf(iB), SystemClock.elapsedRealtime())) {
                    }
                    boolean z321 = z29;
                    i10 = iB;
                    gVar = gVar4;
                    fVar5.f11411r.b(j15, jMax5, jMax3, list, eVarArrB2);
                    selectedIndexInTrackGroup = fVar5.f11411r.getSelectedIndexInTrackGroup();
                    if (i10 != selectedIndexInTrackGroup) {
                        z12 = z10;
                    } else {
                        z12 = false;
                    }
                    mVarArr = fVar5.f11399e;
                    uriC = mVarArr[selectedIndexInTrackGroup].c();
                    bVar = fVar5.f11401g;
                    if (bVar.n(uriC)) {
                        bVar6.f11415c = uriC;
                        fVar5.f11409p = uriC;
                    } else {
                        dVarG = bVar.g(uriC, z10);
                        dVarG.getClass();
                        fVar5.f11410q = dVarG.f12130c;
                        if (dVarG.f12025o) {
                            j17 = j10;
                        } else {
                            j17 = (dVarG.f12019h + dVarG.f12031u) - bVar.f11984U;
                        }
                        fVar5.f11412s = j17;
                        j18 = dVarG.f12019h - bVar.f11984U;
                        Pair<Long, Integer> pairE5 = fVar5.e(gVar, z12, dVarG, j18, j16);
                        jLongValue = ((Long) pairE5.first).longValue();
                        iIntValue = ((Integer) pairE5.second).intValue();
                        if (z12) {
                            Uri uriC4 = mVarArr[i10].c();
                            M3.d dVarG4 = bVar.g(uriC4, true);
                            dVarG4.getClass();
                            j18 = dVarG4.f12019h - bVar.f11984U;
                            Pair<Long, Integer> pairE6 = fVar5.e(gVar, false, dVarG4, j18, j16);
                            long jLongValue4 = ((Long) pairE6.first).longValue();
                            iIntValue = ((Integer) pairE6.second).intValue();
                            uriC = uriC4;
                            jLongValue = jLongValue4;
                            dVarG = dVarG4;
                            selectedIndexInTrackGroup = i10;
                        }
                        if (selectedIndexInTrackGroup != i10) {
                            bVar.b(mVarArr[i10].c());
                        }
                        j19 = dVarG.f12022k;
                        if (jLongValue < j19) {
                            fVar5.f11407n = new C1852b();
                        } else {
                            eVarF2 = f.f(dVarG, jLongValue, iIntValue);
                            if (eVarF2 != null) {
                                r20.f11409p = null;
                                SystemClock.elapsedRealtime();
                                fVar2 = eVarF2.f11419a;
                                eVar = fVar2.f12085b;
                                if (eVar != null) {
                                    uriD = null;
                                } else {
                                    uriD = null;
                                }
                                aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                bVar6.f11413a = aVarG;
                                if (aVarG == null) {
                                    str = fVar2.f12090g;
                                    if (str == null) {
                                        uriD2 = null;
                                    } else {
                                        uriD2 = V.d(dVarG.f12128a, str);
                                    }
                                    aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                    bVar6.f11413a = aVarG2;
                                    if (aVarG2 == null) {
                                        z13 = fVar2 instanceof M3.d.c;
                                        z14 = dVarG.f12130c;
                                        if (z13) {
                                            z15 = z14;
                                        } else if (((M3.d.c) fVar2).f12077x) {
                                            z15 = true;
                                        } else {
                                            z15 = true;
                                        }
                                        j20 = fVar2.f12088e;
                                        if (gVar == 0) {
                                            AtomicInteger atomicInteger110 = g.f11423M;
                                        } else {
                                            if (uriC.equals(gVar.f11437m)) {
                                                if (z15) {
                                                }
                                            } else if (z15) {
                                            }
                                            z17 = eVarF2.f11422d;
                                            if (z16) {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason16 = r20.f11411r.getSelectionReason();
                                                Object selectionData16 = r20.f11411r.getSelectionData();
                                                boolean z31111111 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger111 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z31111112 = z18;
                                                Uri uriD1113 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD1113, "The uri must be set.");
                                                F3.n nVar1113 = new F3.n(uriD1113, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1114 = fVar2.f12091h;
                                                    str1114.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str1114);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1115 = eVar2.f12091h;
                                                        str1115.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1115);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z31111113 = z23;
                                                    Uri uriD1114 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD1114, "The uri must be set.");
                                                    F3.n nVar1114 = new F3.n(uriD1114, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z31111113;
                                                    fVar4 = aVar2;
                                                    nVar = nVar1114;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j31111 = j18 + j20;
                                                long j31112 = j31111 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar110 = gVar2;
                                                boolean z31111114 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar1113, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason16, selectionData16, j31111, j31112, eVarF2.f11420b, eVarF2.f11421c, z31111114, i12, fVar2.l, z31111111, u9, fVar2.f12089f, hVar, gVar110, k10, z16, z15, r20.f11405k);
                                            } else {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason17 = r20.f11411r.getSelectionReason();
                                                Object selectionData17 = r20.f11411r.getSelectionData();
                                                boolean z31111115 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger112 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z31111116 = z18;
                                                Uri uriD1115 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD1115, "The uri must be set.");
                                                F3.n nVar1115 = new F3.n(uriD1115, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1116 = fVar2.f12091h;
                                                    str1116.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str1116);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1117 = eVar2.f12091h;
                                                        str1117.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1117);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z31111117 = z23;
                                                    Uri uriD1116 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD1116, "The uri must be set.");
                                                    F3.n nVar1116 = new F3.n(uriD1116, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z31111117;
                                                    fVar4 = aVar2;
                                                    nVar = nVar1116;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j31113 = j18 + j20;
                                                long j31114 = j31113 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar111 = gVar2;
                                                boolean z31111118 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar1115, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason17, selectionData17, j31113, j31114, eVarF2.f11420b, eVarF2.f11421c, z31111118, i12, fVar2.l, z31111115, u9, fVar2.f12089f, hVar, gVar111, k10, z16, z15, r20.f11405k);
                                            }
                                        }
                                        z17 = eVarF2.f11422d;
                                        if (z16) {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason18 = r20.f11411r.getSelectionReason();
                                            Object selectionData18 = r20.f11411r.getSelectionData();
                                            boolean z31111119 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger113 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z311111110 = z18;
                                            Uri uriD1117 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD1117, "The uri must be set.");
                                            F3.n nVar1117 = new F3.n(uriD1117, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str1118 = fVar2.f12091h;
                                                str1118.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str1118);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str1119 = eVar2.f12091h;
                                                    str1119.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1119);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z311111111 = z23;
                                                Uri uriD1118 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD1118, "The uri must be set.");
                                                F3.n nVar1118 = new F3.n(uriD1118, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z311111111;
                                                fVar4 = aVar2;
                                                nVar = nVar1118;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j31115 = j18 + j20;
                                            long j31116 = j31115 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar112 = gVar2;
                                            boolean z311111112 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar1117, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason18, selectionData18, j31115, j31116, eVarF2.f11420b, eVarF2.f11421c, z311111112, i12, fVar2.l, z31111119, u9, fVar2.f12089f, hVar, gVar112, k10, z16, z15, r20.f11405k);
                                        } else {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason19 = r20.f11411r.getSelectionReason();
                                            Object selectionData19 = r20.f11411r.getSelectionData();
                                            boolean z311111113 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger114 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z311111114 = z18;
                                            Uri uriD1119 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD1119, "The uri must be set.");
                                            F3.n nVar1119 = new F3.n(uriD1119, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str11110 = fVar2.f12091h;
                                                str11110.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str11110);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str11111 = eVar2.f12091h;
                                                    str11111.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11111);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z311111115 = z23;
                                                Uri uriD11110 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD11110, "The uri must be set.");
                                                F3.n nVar11110 = new F3.n(uriD11110, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z311111115;
                                                fVar4 = aVar2;
                                                nVar = nVar11110;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j31117 = j18 + j20;
                                            long j31118 = j31117 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar113 = gVar2;
                                            boolean z311111116 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar1119, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason19, selectionData19, j31117, j31118, eVarF2.f11420b, eVarF2.f11421c, z311111116, i12, fVar2.l, z311111113, u9, fVar2.f12089f, hVar, gVar113, k10, z16, z15, r20.f11405k);
                                        }
                                    }
                                }
                            } else if (dVarG.f12025o) {
                                bVar6.f11415c = uriC;
                                r20.f11409p = uriC;
                            } else {
                                if (!z28) {
                                    e10 = dVarG.f12028r;
                                    if (e10.isEmpty()) {
                                        eVarF2 = new f.e((M3.d.f) Re.M.d(e10), (j19 + ((long) e10.size())) - 1, -1);
                                        r20.f11409p = null;
                                        SystemClock.elapsedRealtime();
                                        fVar2 = eVarF2.f11419a;
                                        eVar = fVar2.f12085b;
                                        if (eVar != null) {
                                            uriD = null;
                                        } else {
                                            uriD = null;
                                        }
                                        aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                        bVar6.f11413a = aVarG;
                                        if (aVarG == null) {
                                            str = fVar2.f12090g;
                                            if (str == null) {
                                                uriD2 = null;
                                            } else {
                                                uriD2 = V.d(dVarG.f12128a, str);
                                            }
                                            aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                            bVar6.f11413a = aVarG2;
                                            if (aVarG2 == null) {
                                                z13 = fVar2 instanceof M3.d.c;
                                                z14 = dVarG.f12130c;
                                                if (z13) {
                                                    z15 = z14;
                                                } else if (((M3.d.c) fVar2).f12077x) {
                                                    z15 = true;
                                                } else {
                                                    z15 = true;
                                                }
                                                j20 = fVar2.f12088e;
                                                if (gVar == 0) {
                                                    AtomicInteger atomicInteger115 = g.f11423M;
                                                } else {
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        if (z15) {
                                                        }
                                                    } else if (z15) {
                                                    }
                                                    z17 = eVarF2.f11422d;
                                                    if (z16) {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason110 = r20.f11411r.getSelectionReason();
                                                        Object selectionData110 = r20.f11411r.getSelectionData();
                                                        boolean z311111117 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger116 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z311111118 = z18;
                                                        Uri uriD11111 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD11111, "The uri must be set.");
                                                        F3.n nVar11111 = new F3.n(uriD11111, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str11112 = fVar2.f12091h;
                                                            str11112.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str11112);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str11113 = eVar2.f12091h;
                                                                str11113.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11113);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z311111119 = z23;
                                                            Uri uriD11112 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD11112, "The uri must be set.");
                                                            F3.n nVar11112 = new F3.n(uriD11112, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z311111119;
                                                            fVar4 = aVar2;
                                                            nVar = nVar11112;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j31119 = j18 + j20;
                                                        long j311110 = j31119 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar114 = gVar2;
                                                        boolean z3111111110 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar11111, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason110, selectionData110, j31119, j311110, eVarF2.f11420b, eVarF2.f11421c, z3111111110, i12, fVar2.l, z311111117, u9, fVar2.f12089f, hVar, gVar114, k10, z16, z15, r20.f11405k);
                                                    } else {
                                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                        int selectionReason111 = r20.f11411r.getSelectionReason();
                                                        Object selectionData111 = r20.f11411r.getSelectionData();
                                                        boolean z3111111111 = r20.l;
                                                        sVar = r20.f11404j;
                                                        if (uriD2 == null) {
                                                            sVar.getClass();
                                                            bArr = null;
                                                        } else {
                                                            bArr = ((e) sVar.f685a).get(uriD2);
                                                        }
                                                        if (uriD == null) {
                                                            bArr2 = null;
                                                        } else {
                                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                                        }
                                                        AtomicInteger atomicInteger117 = g.f11423M;
                                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                            z18 = true;
                                                        } else {
                                                            z18 = false;
                                                        }
                                                        map = Collections.EMPTY_MAP;
                                                        str2 = dVarG.f12128a;
                                                        boolean z3111111112 = z18;
                                                        Uri uriD11113 = V.d(str2, fVar2.f12084a);
                                                        if (z17) {
                                                            i11 = 8;
                                                        } else {
                                                            i11 = 8;
                                                        }
                                                        F3.m.u(uriD11113, "The uri must be set.");
                                                        F3.n nVar11113 = new F3.n(uriD11113, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                        if (bArr != null) {
                                                            z19 = true;
                                                        } else {
                                                            z19 = false;
                                                        }
                                                        if (z19) {
                                                            String str11114 = fVar2.f12091h;
                                                            str11114.getClass();
                                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str11114);
                                                        } else {
                                                            bArrJ = null;
                                                        }
                                                        fVar3 = r20.f11396b;
                                                        if (bArr != null) {
                                                            bArrJ.getClass();
                                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                                        } else {
                                                            aVar = fVar3;
                                                        }
                                                        eVar2 = fVar2.f12085b;
                                                        if (eVar2 != null) {
                                                            if (bArr2 != null) {
                                                                z23 = true;
                                                            } else {
                                                                z23 = false;
                                                            }
                                                            if (z23) {
                                                                String str11115 = eVar2.f12091h;
                                                                str11115.getClass();
                                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11115);
                                                            } else {
                                                                bArrJ2 = null;
                                                            }
                                                            boolean z3111111113 = z23;
                                                            Uri uriD11114 = V.d(str2, eVar2.f12084a);
                                                            F3.m.u(uriD11114, "The uri must be set.");
                                                            F3.n nVar11114 = new F3.n(uriD11114, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                            if (bArr2 != null) {
                                                                bArrJ2.getClass();
                                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                            } else {
                                                                aVar2 = fVar3;
                                                            }
                                                            z20 = z3111111113;
                                                            fVar4 = aVar2;
                                                            nVar = nVar11114;
                                                        } else {
                                                            nVar = null;
                                                            fVar4 = null;
                                                            z20 = false;
                                                        }
                                                        long j311111 = j18 + j20;
                                                        long j311112 = j311111 + fVar2.f12086c;
                                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                                        if (gVar != 0) {
                                                            nVar2 = gVar.f11441q;
                                                            if (nVar != nVar2) {
                                                                z21 = true;
                                                            } else {
                                                                z21 = true;
                                                            }
                                                            if (uriC.equals(gVar.f11437m)) {
                                                                z22 = false;
                                                            } else {
                                                                z22 = false;
                                                            }
                                                            if (z21) {
                                                                hVar2 = null;
                                                            } else {
                                                                hVar2 = null;
                                                            }
                                                            gVar2 = gVar.f11448y;
                                                            k10 = gVar.f11449z;
                                                            hVar = hVar2;
                                                        } else {
                                                            gVar2 = new p274n4.g(null);
                                                            hVar = null;
                                                            k10 = new C3.K(10);
                                                        }
                                                        p274n4.g gVar115 = gVar2;
                                                        boolean z3111111114 = !z17;
                                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                        u9 = (U) sparseArray.get(i12);
                                                        if (u9 == null) {
                                                            u9 = new U(9223372036854775806L);
                                                            sparseArray.put(i12, u9);
                                                        }
                                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar11113, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason111, selectionData111, j311111, j311112, eVarF2.f11420b, eVarF2.f11421c, z3111111114, i12, fVar2.l, z3111111111, u9, fVar2.f12089f, hVar, gVar115, k10, z16, z15, r20.f11405k);
                                                    }
                                                }
                                                z17 = eVarF2.f11422d;
                                                if (z16) {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason112 = r20.f11411r.getSelectionReason();
                                                    Object selectionData112 = r20.f11411r.getSelectionData();
                                                    boolean z3111111115 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger118 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z3111111116 = z18;
                                                    Uri uriD11115 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD11115, "The uri must be set.");
                                                    F3.n nVar11115 = new F3.n(uriD11115, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str11116 = fVar2.f12091h;
                                                        str11116.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str11116);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str11117 = eVar2.f12091h;
                                                            str11117.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11117);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z3111111117 = z23;
                                                        Uri uriD11116 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD11116, "The uri must be set.");
                                                        F3.n nVar11116 = new F3.n(uriD11116, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z3111111117;
                                                        fVar4 = aVar2;
                                                        nVar = nVar11116;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j311113 = j18 + j20;
                                                    long j311114 = j311113 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar116 = gVar2;
                                                    boolean z3111111118 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar11115, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason112, selectionData112, j311113, j311114, eVarF2.f11420b, eVarF2.f11421c, z3111111118, i12, fVar2.l, z3111111115, u9, fVar2.f12089f, hVar, gVar116, k10, z16, z15, r20.f11405k);
                                                } else {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason113 = r20.f11411r.getSelectionReason();
                                                    Object selectionData113 = r20.f11411r.getSelectionData();
                                                    boolean z3111111119 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger119 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z31111111110 = z18;
                                                    Uri uriD11117 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD11117, "The uri must be set.");
                                                    F3.n nVar11117 = new F3.n(uriD11117, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str11118 = fVar2.f12091h;
                                                        str11118.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str11118);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str11119 = eVar2.f12091h;
                                                            str11119.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str11119);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z31111111111 = z23;
                                                        Uri uriD11118 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD11118, "The uri must be set.");
                                                        F3.n nVar11118 = new F3.n(uriD11118, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z31111111111;
                                                        fVar4 = aVar2;
                                                        nVar = nVar11118;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j311115 = j18 + j20;
                                                    long j311116 = j311115 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar117 = gVar2;
                                                    boolean z31111111112 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar11117, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason113, selectionData113, j311115, j311116, eVarF2.f11420b, eVarF2.f11421c, z31111111112, i12, fVar2.l, z3111111119, u9, fVar2.f12089f, hVar, gVar117, k10, z16, z15, r20.f11405k);
                                                }
                                            }
                                        }
                                    }
                                }
                                bVar6.f11414b = true;
                            }
                        }
                    }
                    z24 = bVar6.f11414b;
                    bVar2 = bVar6.f11413a;
                    uri = bVar6.f11415c;
                    if (z24) {
                        this.f11525t0 = j10;
                        this.f11528w0 = true;
                        return true;
                    }
                    if (bVar2 == null) {
                        if (uri != null) {
                            return false;
                        }
                        i.this.f11464b.q(uri);
                        return false;
                    }
                    if (bVar2 instanceof g) {
                        gVar3 = (g) bVar2;
                        arrayList = this.f11486L;
                        if (!arrayList.isEmpty()) {
                            if (!r().c()) {
                                q(arrayList.size() - 1);
                            }
                            if (gVar3.f11438n) {
                                while (size >= 0) {
                                    j21 = arrayList.get(size).f19110g;
                                    j22 = gVar3.f19110g;
                                    if (j21 >= j22) {
                                        break;
                                        break;
                                    }
                                    if (j21 != j22) {
                                    }
                                }
                            }
                        }
                        this.f11484B0 = gVar3;
                        this.f11512i0 = gVar3.f19107d;
                        this.f11525t0 = C.TIME_UNSET;
                        arrayList.add(gVar3);
                        E.b bVar10 = E.f22670b;
                        aVar3 = new E.a();
                        while (i13 < r6) {
                            aVar3.c(Integer.valueOf(bVar8.f16626q + bVar8.f16625p));
                        }
                        l0 l0VarG3 = aVar3.g();
                        gVar3.f11427D = this;
                        gVar3.f11432I = l0VarG3;
                        bVarArr = this.f11494Y;
                        length = bVarArr.length;
                        i14 = 0;
                        while (i14 < length) {
                            bVar3 = bVarArr[i14];
                            bVar3.getClass();
                            bVar3.f16606E = gVar3.f11436k;
                            if (gVar3.f11435L) {
                                i15 = 1;
                                bVar3.f16610I = true;
                            } else {
                                i15 = 1;
                            }
                            i14 += i15;
                        }
                    }
                    this.f11493X = bVar2;
                    jVar.d(bVar2, this, this.f11515k.getMinimumLoadableRetryCount(bVar2.f19106c));
                    return true;
                }
                j16 = j11;
                boolean z322 = z29;
                i10 = iB;
                gVar = gVar4;
                fVar5.f11411r.b(j15, jMax5, jMax3, list, eVarArrB2);
                selectedIndexInTrackGroup = fVar5.f11411r.getSelectedIndexInTrackGroup();
                if (i10 != selectedIndexInTrackGroup) {
                    z12 = z10;
                } else {
                    z12 = false;
                }
                mVarArr = fVar5.f11399e;
                uriC = mVarArr[selectedIndexInTrackGroup].c();
                bVar = fVar5.f11401g;
                if (bVar.n(uriC)) {
                    bVar6.f11415c = uriC;
                    fVar5.f11409p = uriC;
                } else {
                    dVarG = bVar.g(uriC, z10);
                    dVarG.getClass();
                    fVar5.f11410q = dVarG.f12130c;
                    if (dVarG.f12025o) {
                        j17 = j10;
                    } else {
                        j17 = (dVarG.f12019h + dVarG.f12031u) - bVar.f11984U;
                    }
                    fVar5.f11412s = j17;
                    j18 = dVarG.f12019h - bVar.f11984U;
                    Pair<Long, Integer> pairE7 = fVar5.e(gVar, z12, dVarG, j18, j16);
                    jLongValue = ((Long) pairE7.first).longValue();
                    iIntValue = ((Integer) pairE7.second).intValue();
                    if (z12) {
                        Uri uriC5 = mVarArr[i10].c();
                        M3.d dVarG5 = bVar.g(uriC5, true);
                        dVarG5.getClass();
                        j18 = dVarG5.f12019h - bVar.f11984U;
                        Pair<Long, Integer> pairE8 = fVar5.e(gVar, false, dVarG5, j18, j16);
                        long jLongValue5 = ((Long) pairE8.first).longValue();
                        iIntValue = ((Integer) pairE8.second).intValue();
                        uriC = uriC5;
                        jLongValue = jLongValue5;
                        dVarG = dVarG5;
                        selectedIndexInTrackGroup = i10;
                    }
                    if (selectedIndexInTrackGroup != i10) {
                        bVar.b(mVarArr[i10].c());
                    }
                    j19 = dVarG.f12022k;
                    if (jLongValue < j19) {
                        fVar5.f11407n = new C1852b();
                    } else {
                        eVarF2 = f.f(dVarG, jLongValue, iIntValue);
                        if (eVarF2 != null) {
                            r20.f11409p = null;
                            SystemClock.elapsedRealtime();
                            fVar2 = eVarF2.f11419a;
                            eVar = fVar2.f12085b;
                            if (eVar != null) {
                                uriD = null;
                            } else {
                                uriD = null;
                            }
                            aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                            bVar6.f11413a = aVarG;
                            if (aVarG == null) {
                                str = fVar2.f12090g;
                                if (str == null) {
                                    uriD2 = null;
                                } else {
                                    uriD2 = V.d(dVarG.f12128a, str);
                                }
                                aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                bVar6.f11413a = aVarG2;
                                if (aVarG2 == null) {
                                    z13 = fVar2 instanceof M3.d.c;
                                    z14 = dVarG.f12130c;
                                    if (z13) {
                                        z15 = z14;
                                    } else if (((M3.d.c) fVar2).f12077x) {
                                        z15 = true;
                                    } else {
                                        z15 = true;
                                    }
                                    j20 = fVar2.f12088e;
                                    if (gVar == 0) {
                                        AtomicInteger atomicInteger1110 = g.f11423M;
                                    } else {
                                        if (uriC.equals(gVar.f11437m)) {
                                            if (z15) {
                                            }
                                        } else if (z15) {
                                        }
                                        z17 = eVarF2.f11422d;
                                        if (z16) {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason114 = r20.f11411r.getSelectionReason();
                                            Object selectionData114 = r20.f11411r.getSelectionData();
                                            boolean z31111111113 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger1111 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z31111111114 = z18;
                                            Uri uriD11119 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD11119, "The uri must be set.");
                                            F3.n nVar11119 = new F3.n(uriD11119, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str111110 = fVar2.f12091h;
                                                str111110.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str111110);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str111111 = eVar2.f12091h;
                                                    str111111.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111111);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z31111111115 = z23;
                                                Uri uriD111110 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD111110, "The uri must be set.");
                                                F3.n nVar111110 = new F3.n(uriD111110, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z31111111115;
                                                fVar4 = aVar2;
                                                nVar = nVar111110;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j311117 = j18 + j20;
                                            long j311118 = j311117 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar118 = gVar2;
                                            boolean z31111111116 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar11119, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason114, selectionData114, j311117, j311118, eVarF2.f11420b, eVarF2.f11421c, z31111111116, i12, fVar2.l, z31111111113, u9, fVar2.f12089f, hVar, gVar118, k10, z16, z15, r20.f11405k);
                                        } else {
                                            rVar = r20.f11400f[selectedIndexInTrackGroup];
                                            int selectionReason115 = r20.f11411r.getSelectionReason();
                                            Object selectionData115 = r20.f11411r.getSelectionData();
                                            boolean z31111111117 = r20.l;
                                            sVar = r20.f11404j;
                                            if (uriD2 == null) {
                                                sVar.getClass();
                                                bArr = null;
                                            } else {
                                                bArr = ((e) sVar.f685a).get(uriD2);
                                            }
                                            if (uriD == null) {
                                                bArr2 = null;
                                            } else {
                                                bArr2 = ((e) sVar.f685a).get(uriD);
                                            }
                                            AtomicInteger atomicInteger1112 = g.f11423M;
                                            if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                z18 = true;
                                            } else {
                                                z18 = false;
                                            }
                                            map = Collections.EMPTY_MAP;
                                            str2 = dVarG.f12128a;
                                            boolean z31111111118 = z18;
                                            Uri uriD111111 = V.d(str2, fVar2.f12084a);
                                            if (z17) {
                                                i11 = 8;
                                            } else {
                                                i11 = 8;
                                            }
                                            F3.m.u(uriD111111, "The uri must be set.");
                                            F3.n nVar111111 = new F3.n(uriD111111, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                            if (bArr != null) {
                                                z19 = true;
                                            } else {
                                                z19 = false;
                                            }
                                            if (z19) {
                                                String str111112 = fVar2.f12091h;
                                                str111112.getClass();
                                                bArrJ = com.apple.android.music.library3.librarypin.q.j(str111112);
                                            } else {
                                                bArrJ = null;
                                            }
                                            fVar3 = r20.f11396b;
                                            if (bArr != null) {
                                                bArrJ.getClass();
                                                aVar = new L3.a(fVar3, bArr, bArrJ);
                                            } else {
                                                aVar = fVar3;
                                            }
                                            eVar2 = fVar2.f12085b;
                                            if (eVar2 != null) {
                                                if (bArr2 != null) {
                                                    z23 = true;
                                                } else {
                                                    z23 = false;
                                                }
                                                if (z23) {
                                                    String str111113 = eVar2.f12091h;
                                                    str111113.getClass();
                                                    bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111113);
                                                } else {
                                                    bArrJ2 = null;
                                                }
                                                boolean z31111111119 = z23;
                                                Uri uriD111112 = V.d(str2, eVar2.f12084a);
                                                F3.m.u(uriD111112, "The uri must be set.");
                                                F3.n nVar111112 = new F3.n(uriD111112, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                if (bArr2 != null) {
                                                    bArrJ2.getClass();
                                                    aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                } else {
                                                    aVar2 = fVar3;
                                                }
                                                z20 = z31111111119;
                                                fVar4 = aVar2;
                                                nVar = nVar111112;
                                            } else {
                                                nVar = null;
                                                fVar4 = null;
                                                z20 = false;
                                            }
                                            long j311119 = j18 + j20;
                                            long j3111110 = j311119 + fVar2.f12086c;
                                            i12 = dVarG.f12021j + fVar2.f12087d;
                                            if (gVar != 0) {
                                                nVar2 = gVar.f11441q;
                                                if (nVar != nVar2) {
                                                    z21 = true;
                                                } else {
                                                    z21 = true;
                                                }
                                                if (uriC.equals(gVar.f11437m)) {
                                                    z22 = false;
                                                } else {
                                                    z22 = false;
                                                }
                                                if (z21) {
                                                    hVar2 = null;
                                                } else {
                                                    hVar2 = null;
                                                }
                                                gVar2 = gVar.f11448y;
                                                k10 = gVar.f11449z;
                                                hVar = hVar2;
                                            } else {
                                                gVar2 = new p274n4.g(null);
                                                hVar = null;
                                                k10 = new C3.K(10);
                                            }
                                            p274n4.g gVar119 = gVar2;
                                            boolean z311111111110 = !z17;
                                            sparseArray = (SparseArray) r20.f11398d.f11556a;
                                            u9 = (U) sparseArray.get(i12);
                                            if (u9 == null) {
                                                u9 = new U(9223372036854775806L);
                                                sparseArray.put(i12, u9);
                                            }
                                            bVar6.f11413a = new g(r20.f11395a, aVar, nVar111111, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason115, selectionData115, j311119, j3111110, eVarF2.f11420b, eVarF2.f11421c, z311111111110, i12, fVar2.l, z31111111117, u9, fVar2.f12089f, hVar, gVar119, k10, z16, z15, r20.f11405k);
                                        }
                                    }
                                    z17 = eVarF2.f11422d;
                                    if (z16) {
                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                        int selectionReason116 = r20.f11411r.getSelectionReason();
                                        Object selectionData116 = r20.f11411r.getSelectionData();
                                        boolean z311111111111 = r20.l;
                                        sVar = r20.f11404j;
                                        if (uriD2 == null) {
                                            sVar.getClass();
                                            bArr = null;
                                        } else {
                                            bArr = ((e) sVar.f685a).get(uriD2);
                                        }
                                        if (uriD == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                        }
                                        AtomicInteger atomicInteger1113 = g.f11423M;
                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        map = Collections.EMPTY_MAP;
                                        str2 = dVarG.f12128a;
                                        boolean z311111111112 = z18;
                                        Uri uriD111113 = V.d(str2, fVar2.f12084a);
                                        if (z17) {
                                            i11 = 8;
                                        } else {
                                            i11 = 8;
                                        }
                                        F3.m.u(uriD111113, "The uri must be set.");
                                        F3.n nVar111113 = new F3.n(uriD111113, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                        if (bArr != null) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        if (z19) {
                                            String str111114 = fVar2.f12091h;
                                            str111114.getClass();
                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str111114);
                                        } else {
                                            bArrJ = null;
                                        }
                                        fVar3 = r20.f11396b;
                                        if (bArr != null) {
                                            bArrJ.getClass();
                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                        } else {
                                            aVar = fVar3;
                                        }
                                        eVar2 = fVar2.f12085b;
                                        if (eVar2 != null) {
                                            if (bArr2 != null) {
                                                z23 = true;
                                            } else {
                                                z23 = false;
                                            }
                                            if (z23) {
                                                String str111115 = eVar2.f12091h;
                                                str111115.getClass();
                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111115);
                                            } else {
                                                bArrJ2 = null;
                                            }
                                            boolean z311111111113 = z23;
                                            Uri uriD111114 = V.d(str2, eVar2.f12084a);
                                            F3.m.u(uriD111114, "The uri must be set.");
                                            F3.n nVar111114 = new F3.n(uriD111114, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                            if (bArr2 != null) {
                                                bArrJ2.getClass();
                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                            } else {
                                                aVar2 = fVar3;
                                            }
                                            z20 = z311111111113;
                                            fVar4 = aVar2;
                                            nVar = nVar111114;
                                        } else {
                                            nVar = null;
                                            fVar4 = null;
                                            z20 = false;
                                        }
                                        long j3111111 = j18 + j20;
                                        long j3111112 = j3111111 + fVar2.f12086c;
                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                        if (gVar != 0) {
                                            nVar2 = gVar.f11441q;
                                            if (nVar != nVar2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (uriC.equals(gVar.f11437m)) {
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                            }
                                            if (z21) {
                                                hVar2 = null;
                                            } else {
                                                hVar2 = null;
                                            }
                                            gVar2 = gVar.f11448y;
                                            k10 = gVar.f11449z;
                                            hVar = hVar2;
                                        } else {
                                            gVar2 = new p274n4.g(null);
                                            hVar = null;
                                            k10 = new C3.K(10);
                                        }
                                        p274n4.g gVar1110 = gVar2;
                                        boolean z311111111114 = !z17;
                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                        u9 = (U) sparseArray.get(i12);
                                        if (u9 == null) {
                                            u9 = new U(9223372036854775806L);
                                            sparseArray.put(i12, u9);
                                        }
                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar111113, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason116, selectionData116, j3111111, j3111112, eVarF2.f11420b, eVarF2.f11421c, z311111111114, i12, fVar2.l, z311111111111, u9, fVar2.f12089f, hVar, gVar1110, k10, z16, z15, r20.f11405k);
                                    } else {
                                        rVar = r20.f11400f[selectedIndexInTrackGroup];
                                        int selectionReason117 = r20.f11411r.getSelectionReason();
                                        Object selectionData117 = r20.f11411r.getSelectionData();
                                        boolean z311111111115 = r20.l;
                                        sVar = r20.f11404j;
                                        if (uriD2 == null) {
                                            sVar.getClass();
                                            bArr = null;
                                        } else {
                                            bArr = ((e) sVar.f685a).get(uriD2);
                                        }
                                        if (uriD == null) {
                                            bArr2 = null;
                                        } else {
                                            bArr2 = ((e) sVar.f685a).get(uriD);
                                        }
                                        AtomicInteger atomicInteger1114 = g.f11423M;
                                        if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                            z18 = true;
                                        } else {
                                            z18 = false;
                                        }
                                        map = Collections.EMPTY_MAP;
                                        str2 = dVarG.f12128a;
                                        boolean z311111111116 = z18;
                                        Uri uriD111115 = V.d(str2, fVar2.f12084a);
                                        if (z17) {
                                            i11 = 8;
                                        } else {
                                            i11 = 8;
                                        }
                                        F3.m.u(uriD111115, "The uri must be set.");
                                        F3.n nVar111115 = new F3.n(uriD111115, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                        if (bArr != null) {
                                            z19 = true;
                                        } else {
                                            z19 = false;
                                        }
                                        if (z19) {
                                            String str111116 = fVar2.f12091h;
                                            str111116.getClass();
                                            bArrJ = com.apple.android.music.library3.librarypin.q.j(str111116);
                                        } else {
                                            bArrJ = null;
                                        }
                                        fVar3 = r20.f11396b;
                                        if (bArr != null) {
                                            bArrJ.getClass();
                                            aVar = new L3.a(fVar3, bArr, bArrJ);
                                        } else {
                                            aVar = fVar3;
                                        }
                                        eVar2 = fVar2.f12085b;
                                        if (eVar2 != null) {
                                            if (bArr2 != null) {
                                                z23 = true;
                                            } else {
                                                z23 = false;
                                            }
                                            if (z23) {
                                                String str111117 = eVar2.f12091h;
                                                str111117.getClass();
                                                bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111117);
                                            } else {
                                                bArrJ2 = null;
                                            }
                                            boolean z311111111117 = z23;
                                            Uri uriD111116 = V.d(str2, eVar2.f12084a);
                                            F3.m.u(uriD111116, "The uri must be set.");
                                            F3.n nVar111116 = new F3.n(uriD111116, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                            if (bArr2 != null) {
                                                bArrJ2.getClass();
                                                aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                            } else {
                                                aVar2 = fVar3;
                                            }
                                            z20 = z311111111117;
                                            fVar4 = aVar2;
                                            nVar = nVar111116;
                                        } else {
                                            nVar = null;
                                            fVar4 = null;
                                            z20 = false;
                                        }
                                        long j3111113 = j18 + j20;
                                        long j3111114 = j3111113 + fVar2.f12086c;
                                        i12 = dVarG.f12021j + fVar2.f12087d;
                                        if (gVar != 0) {
                                            nVar2 = gVar.f11441q;
                                            if (nVar != nVar2) {
                                                z21 = true;
                                            } else {
                                                z21 = true;
                                            }
                                            if (uriC.equals(gVar.f11437m)) {
                                                z22 = false;
                                            } else {
                                                z22 = false;
                                            }
                                            if (z21) {
                                                hVar2 = null;
                                            } else {
                                                hVar2 = null;
                                            }
                                            gVar2 = gVar.f11448y;
                                            k10 = gVar.f11449z;
                                            hVar = hVar2;
                                        } else {
                                            gVar2 = new p274n4.g(null);
                                            hVar = null;
                                            k10 = new C3.K(10);
                                        }
                                        p274n4.g gVar1111 = gVar2;
                                        boolean z311111111118 = !z17;
                                        sparseArray = (SparseArray) r20.f11398d.f11556a;
                                        u9 = (U) sparseArray.get(i12);
                                        if (u9 == null) {
                                            u9 = new U(9223372036854775806L);
                                            sparseArray.put(i12, u9);
                                        }
                                        bVar6.f11413a = new g(r20.f11395a, aVar, nVar111115, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason117, selectionData117, j3111113, j3111114, eVarF2.f11420b, eVarF2.f11421c, z311111111118, i12, fVar2.l, z311111111115, u9, fVar2.f12089f, hVar, gVar1111, k10, z16, z15, r20.f11405k);
                                    }
                                }
                            }
                        } else if (dVarG.f12025o) {
                            bVar6.f11415c = uriC;
                            r20.f11409p = uriC;
                        } else {
                            if (!z28) {
                                e10 = dVarG.f12028r;
                                if (e10.isEmpty()) {
                                    eVarF2 = new f.e((M3.d.f) Re.M.d(e10), (j19 + ((long) e10.size())) - 1, -1);
                                    r20.f11409p = null;
                                    SystemClock.elapsedRealtime();
                                    fVar2 = eVarF2.f11419a;
                                    eVar = fVar2.f12085b;
                                    if (eVar != null) {
                                        uriD = null;
                                    } else {
                                        uriD = null;
                                    }
                                    aVarG = r20.g(uriD, selectedIndexInTrackGroup, true);
                                    bVar6.f11413a = aVarG;
                                    if (aVarG == null) {
                                        str = fVar2.f12090g;
                                        if (str == null) {
                                            uriD2 = null;
                                        } else {
                                            uriD2 = V.d(dVarG.f12128a, str);
                                        }
                                        aVarG2 = r20.g(uriD2, selectedIndexInTrackGroup, false);
                                        bVar6.f11413a = aVarG2;
                                        if (aVarG2 == null) {
                                            z13 = fVar2 instanceof M3.d.c;
                                            z14 = dVarG.f12130c;
                                            if (z13) {
                                                z15 = z14;
                                            } else if (((M3.d.c) fVar2).f12077x) {
                                                z15 = true;
                                            } else {
                                                z15 = true;
                                            }
                                            j20 = fVar2.f12088e;
                                            if (gVar == 0) {
                                                AtomicInteger atomicInteger1115 = g.f11423M;
                                            } else {
                                                if (uriC.equals(gVar.f11437m)) {
                                                    if (z15) {
                                                    }
                                                } else if (z15) {
                                                }
                                                z17 = eVarF2.f11422d;
                                                if (z16) {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason118 = r20.f11411r.getSelectionReason();
                                                    Object selectionData118 = r20.f11411r.getSelectionData();
                                                    boolean z311111111119 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger1116 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z3111111111110 = z18;
                                                    Uri uriD111117 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD111117, "The uri must be set.");
                                                    F3.n nVar111117 = new F3.n(uriD111117, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str111118 = fVar2.f12091h;
                                                        str111118.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str111118);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str111119 = eVar2.f12091h;
                                                            str111119.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str111119);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z3111111111111 = z23;
                                                        Uri uriD111118 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD111118, "The uri must be set.");
                                                        F3.n nVar111118 = new F3.n(uriD111118, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z3111111111111;
                                                        fVar4 = aVar2;
                                                        nVar = nVar111118;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j3111115 = j18 + j20;
                                                    long j3111116 = j3111115 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar1112 = gVar2;
                                                    boolean z3111111111112 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar111117, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason118, selectionData118, j3111115, j3111116, eVarF2.f11420b, eVarF2.f11421c, z3111111111112, i12, fVar2.l, z311111111119, u9, fVar2.f12089f, hVar, gVar1112, k10, z16, z15, r20.f11405k);
                                                } else {
                                                    rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                    int selectionReason119 = r20.f11411r.getSelectionReason();
                                                    Object selectionData119 = r20.f11411r.getSelectionData();
                                                    boolean z3111111111113 = r20.l;
                                                    sVar = r20.f11404j;
                                                    if (uriD2 == null) {
                                                        sVar.getClass();
                                                        bArr = null;
                                                    } else {
                                                        bArr = ((e) sVar.f685a).get(uriD2);
                                                    }
                                                    if (uriD == null) {
                                                        bArr2 = null;
                                                    } else {
                                                        bArr2 = ((e) sVar.f685a).get(uriD);
                                                    }
                                                    AtomicInteger atomicInteger1117 = g.f11423M;
                                                    if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                        z18 = true;
                                                    } else {
                                                        z18 = false;
                                                    }
                                                    map = Collections.EMPTY_MAP;
                                                    str2 = dVarG.f12128a;
                                                    boolean z3111111111114 = z18;
                                                    Uri uriD111119 = V.d(str2, fVar2.f12084a);
                                                    if (z17) {
                                                        i11 = 8;
                                                    } else {
                                                        i11 = 8;
                                                    }
                                                    F3.m.u(uriD111119, "The uri must be set.");
                                                    F3.n nVar111119 = new F3.n(uriD111119, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                    if (bArr != null) {
                                                        z19 = true;
                                                    } else {
                                                        z19 = false;
                                                    }
                                                    if (z19) {
                                                        String str1111110 = fVar2.f12091h;
                                                        str1111110.getClass();
                                                        bArrJ = com.apple.android.music.library3.librarypin.q.j(str1111110);
                                                    } else {
                                                        bArrJ = null;
                                                    }
                                                    fVar3 = r20.f11396b;
                                                    if (bArr != null) {
                                                        bArrJ.getClass();
                                                        aVar = new L3.a(fVar3, bArr, bArrJ);
                                                    } else {
                                                        aVar = fVar3;
                                                    }
                                                    eVar2 = fVar2.f12085b;
                                                    if (eVar2 != null) {
                                                        if (bArr2 != null) {
                                                            z23 = true;
                                                        } else {
                                                            z23 = false;
                                                        }
                                                        if (z23) {
                                                            String str1111111 = eVar2.f12091h;
                                                            str1111111.getClass();
                                                            bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1111111);
                                                        } else {
                                                            bArrJ2 = null;
                                                        }
                                                        boolean z3111111111115 = z23;
                                                        Uri uriD1111110 = V.d(str2, eVar2.f12084a);
                                                        F3.m.u(uriD1111110, "The uri must be set.");
                                                        F3.n nVar1111110 = new F3.n(uriD1111110, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                        if (bArr2 != null) {
                                                            bArrJ2.getClass();
                                                            aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                        } else {
                                                            aVar2 = fVar3;
                                                        }
                                                        z20 = z3111111111115;
                                                        fVar4 = aVar2;
                                                        nVar = nVar1111110;
                                                    } else {
                                                        nVar = null;
                                                        fVar4 = null;
                                                        z20 = false;
                                                    }
                                                    long j3111117 = j18 + j20;
                                                    long j3111118 = j3111117 + fVar2.f12086c;
                                                    i12 = dVarG.f12021j + fVar2.f12087d;
                                                    if (gVar != 0) {
                                                        nVar2 = gVar.f11441q;
                                                        if (nVar != nVar2) {
                                                            z21 = true;
                                                        } else {
                                                            z21 = true;
                                                        }
                                                        if (uriC.equals(gVar.f11437m)) {
                                                            z22 = false;
                                                        } else {
                                                            z22 = false;
                                                        }
                                                        if (z21) {
                                                            hVar2 = null;
                                                        } else {
                                                            hVar2 = null;
                                                        }
                                                        gVar2 = gVar.f11448y;
                                                        k10 = gVar.f11449z;
                                                        hVar = hVar2;
                                                    } else {
                                                        gVar2 = new p274n4.g(null);
                                                        hVar = null;
                                                        k10 = new C3.K(10);
                                                    }
                                                    p274n4.g gVar1113 = gVar2;
                                                    boolean z3111111111116 = !z17;
                                                    sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                    u9 = (U) sparseArray.get(i12);
                                                    if (u9 == null) {
                                                        u9 = new U(9223372036854775806L);
                                                        sparseArray.put(i12, u9);
                                                    }
                                                    bVar6.f11413a = new g(r20.f11395a, aVar, nVar111119, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason119, selectionData119, j3111117, j3111118, eVarF2.f11420b, eVarF2.f11421c, z3111111111116, i12, fVar2.l, z3111111111113, u9, fVar2.f12089f, hVar, gVar1113, k10, z16, z15, r20.f11405k);
                                                }
                                            }
                                            z17 = eVarF2.f11422d;
                                            if (z16) {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason1110 = r20.f11411r.getSelectionReason();
                                                Object selectionData1110 = r20.f11411r.getSelectionData();
                                                boolean z3111111111117 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger1118 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z3111111111118 = z18;
                                                Uri uriD1111111 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD1111111, "The uri must be set.");
                                                F3.n nVar1111111 = new F3.n(uriD1111111, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1111112 = fVar2.f12091h;
                                                    str1111112.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str1111112);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1111113 = eVar2.f12091h;
                                                        str1111113.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1111113);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z3111111111119 = z23;
                                                    Uri uriD1111112 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD1111112, "The uri must be set.");
                                                    F3.n nVar1111112 = new F3.n(uriD1111112, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z3111111111119;
                                                    fVar4 = aVar2;
                                                    nVar = nVar1111112;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j3111119 = j18 + j20;
                                                long j31111110 = j3111119 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar1114 = gVar2;
                                                boolean z31111111111110 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar1111111, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason1110, selectionData1110, j3111119, j31111110, eVarF2.f11420b, eVarF2.f11421c, z31111111111110, i12, fVar2.l, z3111111111117, u9, fVar2.f12089f, hVar, gVar1114, k10, z16, z15, r20.f11405k);
                                            } else {
                                                rVar = r20.f11400f[selectedIndexInTrackGroup];
                                                int selectionReason1111 = r20.f11411r.getSelectionReason();
                                                Object selectionData1111 = r20.f11411r.getSelectionData();
                                                boolean z31111111111111 = r20.l;
                                                sVar = r20.f11404j;
                                                if (uriD2 == null) {
                                                    sVar.getClass();
                                                    bArr = null;
                                                } else {
                                                    bArr = ((e) sVar.f685a).get(uriD2);
                                                }
                                                if (uriD == null) {
                                                    bArr2 = null;
                                                } else {
                                                    bArr2 = ((e) sVar.f685a).get(uriD);
                                                }
                                                AtomicInteger atomicInteger1119 = g.f11423M;
                                                if ((rVar.f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) != 0) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                map = Collections.EMPTY_MAP;
                                                str2 = dVarG.f12128a;
                                                boolean z31111111111112 = z18;
                                                Uri uriD1111113 = V.d(str2, fVar2.f12084a);
                                                if (z17) {
                                                    i11 = 8;
                                                } else {
                                                    i11 = 8;
                                                }
                                                F3.m.u(uriD1111113, "The uri must be set.");
                                                F3.n nVar1111113 = new F3.n(uriD1111113, 1, null, 0L, fVar2.f12092j, fVar2.f12093k, null, i11, map);
                                                if (bArr != null) {
                                                    z19 = true;
                                                } else {
                                                    z19 = false;
                                                }
                                                if (z19) {
                                                    String str1111114 = fVar2.f12091h;
                                                    str1111114.getClass();
                                                    bArrJ = com.apple.android.music.library3.librarypin.q.j(str1111114);
                                                } else {
                                                    bArrJ = null;
                                                }
                                                fVar3 = r20.f11396b;
                                                if (bArr != null) {
                                                    bArrJ.getClass();
                                                    aVar = new L3.a(fVar3, bArr, bArrJ);
                                                } else {
                                                    aVar = fVar3;
                                                }
                                                eVar2 = fVar2.f12085b;
                                                if (eVar2 != null) {
                                                    if (bArr2 != null) {
                                                        z23 = true;
                                                    } else {
                                                        z23 = false;
                                                    }
                                                    if (z23) {
                                                        String str1111115 = eVar2.f12091h;
                                                        str1111115.getClass();
                                                        bArrJ2 = com.apple.android.music.library3.librarypin.q.j(str1111115);
                                                    } else {
                                                        bArrJ2 = null;
                                                    }
                                                    boolean z31111111111113 = z23;
                                                    Uri uriD1111114 = V.d(str2, eVar2.f12084a);
                                                    F3.m.u(uriD1111114, "The uri must be set.");
                                                    F3.n nVar1111114 = new F3.n(uriD1111114, 1, null, 0L, eVar2.f12092j, eVar2.f12093k, null, 0, map);
                                                    if (bArr2 != null) {
                                                        bArrJ2.getClass();
                                                        aVar2 = new L3.a(fVar3, bArr2, bArrJ2);
                                                    } else {
                                                        aVar2 = fVar3;
                                                    }
                                                    z20 = z31111111111113;
                                                    fVar4 = aVar2;
                                                    nVar = nVar1111114;
                                                } else {
                                                    nVar = null;
                                                    fVar4 = null;
                                                    z20 = false;
                                                }
                                                long j31111111 = j18 + j20;
                                                long j31111112 = j31111111 + fVar2.f12086c;
                                                i12 = dVarG.f12021j + fVar2.f12087d;
                                                if (gVar != 0) {
                                                    nVar2 = gVar.f11441q;
                                                    if (nVar != nVar2) {
                                                        z21 = true;
                                                    } else {
                                                        z21 = true;
                                                    }
                                                    if (uriC.equals(gVar.f11437m)) {
                                                        z22 = false;
                                                    } else {
                                                        z22 = false;
                                                    }
                                                    if (z21) {
                                                        hVar2 = null;
                                                    } else {
                                                        hVar2 = null;
                                                    }
                                                    gVar2 = gVar.f11448y;
                                                    k10 = gVar.f11449z;
                                                    hVar = hVar2;
                                                } else {
                                                    gVar2 = new p274n4.g(null);
                                                    hVar = null;
                                                    k10 = new C3.K(10);
                                                }
                                                p274n4.g gVar1115 = gVar2;
                                                boolean z31111111111114 = !z17;
                                                sparseArray = (SparseArray) r20.f11398d.f11556a;
                                                u9 = (U) sparseArray.get(i12);
                                                if (u9 == null) {
                                                    u9 = new U(9223372036854775806L);
                                                    sparseArray.put(i12, u9);
                                                }
                                                bVar6.f11413a = new g(r20.f11395a, aVar, nVar1111113, rVar, z19, fVar4, nVar, z20, uriC, r20.f11403i, selectionReason1111, selectionData1111, j31111111, j31111112, eVarF2.f11420b, eVarF2.f11421c, z31111111111114, i12, fVar2.l, z31111111111111, u9, fVar2.f12089f, hVar, gVar1115, k10, z16, z15, r20.f11405k);
                                            }
                                        }
                                    }
                                }
                            }
                            bVar6.f11414b = true;
                        }
                    }
                }
                z24 = bVar6.f11414b;
                bVar2 = bVar6.f11413a;
                uri = bVar6.f11415c;
                if (z24) {
                    this.f11525t0 = j10;
                    this.f11528w0 = true;
                    return true;
                }
                if (bVar2 == null) {
                    if (uri != null) {
                        return false;
                    }
                    i.this.f11464b.q(uri);
                    return false;
                }
                if (bVar2 instanceof g) {
                    gVar3 = (g) bVar2;
                    arrayList = this.f11486L;
                    if (!arrayList.isEmpty()) {
                        if (!r().c()) {
                            q(arrayList.size() - 1);
                        }
                        if (gVar3.f11438n) {
                            while (size >= 0) {
                                j21 = arrayList.get(size).f19110g;
                                j22 = gVar3.f19110g;
                                if (j21 >= j22) {
                                    break;
                                    break;
                                }
                                if (j21 != j22) {
                                }
                            }
                        }
                    }
                    this.f11484B0 = gVar3;
                    this.f11512i0 = gVar3.f19107d;
                    this.f11525t0 = C.TIME_UNSET;
                    arrayList.add(gVar3);
                    E.b bVar11 = E.f22670b;
                    aVar3 = new E.a();
                    while (i13 < r6) {
                        aVar3.c(Integer.valueOf(bVar8.f16626q + bVar8.f16625p));
                    }
                    l0 l0VarG4 = aVar3.g();
                    gVar3.f11427D = this;
                    gVar3.f11432I = l0VarG4;
                    bVarArr = this.f11494Y;
                    length = bVarArr.length;
                    i14 = 0;
                    while (i14 < length) {
                        bVar3 = bVarArr[i14];
                        bVar3.getClass();
                        bVar3.f16606E = gVar3.f11436k;
                        if (gVar3.f11435L) {
                            i15 = 1;
                            bVar3.f16610I = true;
                        } else {
                            i15 = 1;
                        }
                        i14 += i15;
                    }
                }
                this.f11493X = bVar2;
                jVar.d(bVar2, this, this.f11515k.getMinimumLoadableRetryCount(bVar2.f19106c));
                return true;
            }
        }
        return false;
    }

    @Override // V3.j.a
    public final void c(V3.j.d dVar, long j10, long j11, boolean z10) {
        S3.b bVar = (S3.b) dVar;
        this.f11493X = null;
        long j12 = bVar.f19104a;
        F3.A a10 = bVar.f19112i;
        C1867q c1867q = new C1867q(bVar.f19105b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f11515k.getClass();
        this.f11529x.b(c1867q, bVar.f19106c, this.f11498b, bVar.f19107d, bVar.f19108e, bVar.f19109f, bVar.f19110g, bVar.f19111h);
        if (z10) {
            return;
        }
        if (t() || this.f11511h0 == 0) {
            x();
        }
        if (this.f11511h0 > 0) {
            this.f11500c.c(this);
        }
    }

    @Override // V3.j.a
    public final void e(V3.j.d dVar, long j10, long j11, int i10) {
        C1867q c1867q;
        S3.b bVar = (S3.b) dVar;
        if (i10 == 0) {
            long j12 = bVar.f19104a;
            c1867q = new C1867q(bVar.f19105b, j10);
        } else {
            long j13 = bVar.f19104a;
            F3.A a10 = bVar.f19112i;
            c1867q = new C1867q(bVar.f19105b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        }
        this.f11529x.e(c1867q, bVar.f19106c, this.f11498b, bVar.f19107d, bVar.f19108e, bVar.f19109f, bVar.f19110g, bVar.f19111h, i10);
    }

    @Override // Z3.InterfaceC2808p
    public final void endTracks() {
        this.f11532y0 = true;
        this.f11490U.post(this.f11489T);
    }

    @Override // V3.j.a
    public final void f(V3.j.d dVar, long j10, long j11) {
        S3.b bVar = (S3.b) dVar;
        this.f11493X = null;
        f fVar = this.f11502d;
        fVar.getClass();
        if (bVar instanceof f.a) {
            f.a aVar = (f.a) bVar;
            fVar.f11406m = aVar.f19113j;
            Uri uri = aVar.f19105b.f3759a;
            byte[] bArr = aVar.l;
            bArr.getClass();
            s sVar = fVar.f11404j;
            sVar.getClass();
            uri.getClass();
            ((e) sVar.f685a).put(uri, bArr);
        }
        long j12 = bVar.f19104a;
        F3.A a10 = bVar.f19112i;
        C1867q c1867q = new C1867q(bVar.f19105b, a10.f3706c, a10.f3707d, j10, j11, a10.f3705b);
        this.f11515k.getClass();
        this.f11529x.c(c1867q, bVar.f19106c, this.f11498b, bVar.f19107d, bVar.f19108e, bVar.f19109f, bVar.f19110g, bVar.f19111h);
        if (this.f11509g0) {
            this.f11500c.c(this);
            return;
        }
        androidx.media3.exoplayer.f.a aVar2 = new androidx.media3.exoplayer.f.a();
        aVar2.f31988a = this.f11524s0;
        a(new androidx.media3.exoplayer.f(aVar2));
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        long j10;
        if (this.f11528w0) {
            return Long.MIN_VALUE;
        }
        if (t()) {
            return this.f11525t0;
        }
        long jMax = this.f11524s0;
        g gVarR = r();
        if (!gVarR.f11431H) {
            ArrayList<g> arrayList = this.f11486L;
            gVarR = arrayList.size() > 1 ? (g) C1330c.b(2, arrayList) : null;
        }
        if (gVarR != null) {
            jMax = Math.max(jMax, gVarR.f19111h);
        }
        if (this.f11507f0) {
            for (b bVar : this.f11494Y) {
                synchronized (bVar) {
                    j10 = bVar.w;
                }
                jMax = Math.max(jMax, j10);
            }
        }
        return jMax;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        if (t()) {
            return this.f11525t0;
        }
        if (this.f11528w0) {
            return Long.MIN_VALUE;
        }
        return r().f19111h;
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.l.b();
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0084  */
    @Override // V3.j.a
    public final V3.j.b j(V3.j.d dVar, long j10, long j11, IOException iOException, int i10) {
        boolean zD;
        boolean z10;
        int iIndexOf;
        V3.j.b bVar;
        int i11;
        S3.b bVar2 = (S3.b) dVar;
        boolean z11 = bVar2 instanceof g;
        if (z11 && !((g) bVar2).c() && (iOException instanceof w) && ((i11 = ((w) iOException).f3811c) == 410 || i11 == 404)) {
            return V3.j.f23417d;
        }
        long j12 = bVar2.f19112i.f3705b;
        F3.A a10 = bVar2.f19112i;
        C1867q c1867q = new C1867q(bVar2.f19105b, a10.f3706c, a10.f3707d, j10, j11, j12);
        d0.e0(bVar2.f19110g);
        d0.e0(bVar2.f19111h);
        V3.i.c cVar = new V3.i.c(i10, iOException);
        f fVar = this.f11502d;
        fVar.getClass();
        boolean z12 = bVar2 instanceof g;
        V3.i.a aVarA = z12 ? fVar.a(((g) bVar2).f11437m) : new V3.i.a(1, 0, fVar.f11411r.length(), fVar.d(SystemClock.elapsedRealtime()));
        V3.h hVar = this.f11515k;
        V3.i.b bVarB = hVar.b(aVarA, cVar);
        if (bVarB == null) {
            z10 = false;
        } else {
            int i12 = bVarB.f23413a;
            long j13 = bVarB.f23414b;
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException(F9.c.a(i12, "Invalid fallback selection type: "));
                }
                int iB = fVar.f11402h.b(bVar2.f19107d);
                if (iB == -1 || (iIndexOf = fVar.f11411r.indexOf(iB)) == -1) {
                    z10 = false;
                } else {
                    zD = fVar.f11411r.c(iIndexOf, j13);
                    z10 = zD;
                }
            } else if (z12) {
                zD = fVar.f11401g.d(((g) bVar2).f11437m, j13);
                z10 = zD;
            } else {
                z10 = false;
            }
        }
        if (z10) {
            if (z11 && j12 == 0) {
                ArrayList<g> arrayList = this.f11486L;
                F3.m.y(arrayList.remove(arrayList.size() - 1) == bVar2);
                if (arrayList.isEmpty()) {
                    this.f11525t0 = this.f11524s0;
                } else {
                    ((g) Re.M.d(arrayList)).f11433J = true;
                }
            }
            bVar = V3.j.f23418e;
        } else {
            long jA = hVar.a(cVar);
            bVar = jA != C.TIME_UNSET ? new V3.j.b(0, jA) : V3.j.f23419f;
        }
        V3.j.b bVar3 = bVar;
        int i13 = bVar3.f23423a;
        boolean z13 = i13 == 0 || i13 == 1;
        this.f11529x.d(c1867q, bVar2.f19106c, this.f11498b, bVar2.f19107d, bVar2.f19108e, bVar2.f19109f, bVar2.f19110g, bVar2.f19111h, iOException, !z13);
        if (!z13) {
            this.f11493X = null;
        }
        if (z10) {
            if (!this.f11509g0) {
                androidx.media3.exoplayer.f.a aVar = new androidx.media3.exoplayer.f.a();
                aVar.f31988a = this.f11524s0;
                a(new androidx.media3.exoplayer.f(aVar));
                return bVar3;
            }
            this.f11500c.c(this);
        }
        return bVar3;
    }

    @Override // R3.I.c
    public final void k() {
        this.f11490U.post(this.f11488Q);
    }

    public final void l() {
        F3.m.y(this.f11509g0);
        this.f11517l0.getClass();
        this.f11518m0.getClass();
    }

    public final boolean m(int i10) {
        int i11 = i10;
        while (true) {
            ArrayList<g> arrayList = this.f11486L;
            if (i11 >= arrayList.size()) {
                g gVar = arrayList.get(i10);
                for (int i12 = 0; i12 < this.f11494Y.length; i12++) {
                    if (this.f11494Y[i12].p() > gVar.b(i12)) {
                        return false;
                    }
                }
                return true;
            }
            if (arrayList.get(i11).f11435L) {
                return false;
            }
            i11++;
        }
    }

    public final T o(N[] nArr) {
        for (int i10 = 0; i10 < nArr.length; i10++) {
            N n10 = nArr[i10];
            r[] rVarArr = new r[n10.f86550a];
            for (int i11 = 0; i11 < n10.f86550a; i11++) {
                r rVar = n10.f86553d[i11];
                int iA = this.f11510h.a(rVar);
                r.a aVarA = rVar.a();
                aVarA.f86940O = iA;
                rVarArr[i11] = new r(aVarA);
            }
            nArr[i10] = new N(n10.f86551b, rVarArr);
        }
        return new T(nArr);
    }

    @Override // V3.j.e
    public final void onLoaderReleased() {
        for (b bVar : this.f11494Y) {
            bVar.y(true);
            androidx.media3.exoplayer.drm.f fVar = bVar.f16618h;
            if (fVar != null) {
                fVar.d(bVar.f16615e);
                bVar.f16618h = null;
                bVar.f16617g = null;
            }
        }
    }

    public final void q(int i10) {
        ArrayList<g> arrayList;
        ArrayList<g> arrayList2;
        F3.m.y(!this.l.b());
        int i11 = i10;
        while (true) {
            arrayList = this.f11486L;
            if (i11 >= arrayList.size()) {
                i11 = -1;
                break;
            } else if (m(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            return;
        }
        long j10 = r().f19111h;
        g gVar = arrayList.get(i11);
        int size = arrayList.size();
        int i12 = d0.f1720a;
        if (i11 < 0 || size > arrayList.size() || i11 > size) {
            throw new IllegalArgumentException();
        }
        if (i11 != size) {
            arrayList.subList(i11, size).clear();
        }
        int i13 = 0;
        while (i13 < this.f11494Y.length) {
            int iB = gVar.b(i13);
            b bVar = this.f11494Y[i13];
            long jK = bVar.k(iB);
            H h3 = bVar.f16611a;
            F3.m.n(jK <= h3.f16597g);
            h3.f16597g = jK;
            V3.b bVar2 = h3.f16591a;
            int i14 = h3.f16592b;
            if (jK != 0) {
                H.a aVar = h3.f16594d;
                arrayList2 = arrayList;
                if (jK != aVar.f16598a) {
                    while (h3.f16597g > aVar.f16599b) {
                        aVar = aVar.f16601d;
                    }
                    H.a aVar2 = aVar.f16601d;
                    aVar2.getClass();
                    if (aVar2.f16600c != null) {
                        bVar2.b(aVar2);
                        aVar2.f16600c = null;
                        aVar2.f16601d = null;
                    }
                    H.a aVar3 = new H.a(aVar.f16599b, i14);
                    aVar.f16601d = aVar3;
                    if (h3.f16597g == aVar.f16599b) {
                        aVar = aVar3;
                    }
                    h3.f16596f = aVar;
                    if (h3.f16595e == aVar2) {
                        h3.f16595e = aVar3;
                    }
                }
                i13++;
                arrayList = arrayList2;
            } else {
                arrayList2 = arrayList;
            }
            H.a aVar4 = h3.f16594d;
            if (aVar4.f16600c != null) {
                bVar2.b(aVar4);
                aVar4.f16600c = null;
                aVar4.f16601d = null;
            }
            H.a aVar5 = new H.a(h3.f16597g, i14);
            h3.f16594d = aVar5;
            h3.f16595e = aVar5;
            h3.f16596f = aVar5;
            i13++;
            arrayList = arrayList2;
        }
        ArrayList<g> arrayList3 = arrayList;
        if (arrayList3.isEmpty()) {
            this.f11525t0 = this.f11524s0;
        } else {
            ((g) Re.M.d(arrayList3)).f11433J = true;
        }
        this.f11528w0 = false;
        int i15 = this.f11503d0;
        long j11 = gVar.f19110g;
        z.a aVar6 = this.f11529x;
        aVar6.getClass();
        C1869t c1869t = new C1869t(1, i15, null, 3, null, d0.e0(j11), d0.e0(j10));
        InterfaceC1871v.b bVar3 = aVar6.f16843b;
        bVar3.getClass();
        aVar6.a(new y(aVar6, bVar3, c1869t));
    }

    public final g r() {
        return (g) C1330c.b(1, this.f11486L);
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        boolean z10;
        V3.j jVar = this.l;
        if (jVar.f23422c == null && !t()) {
            boolean zB = jVar.b();
            f fVar = this.f11502d;
            List<g> list = this.f11487M;
            boolean z11 = false;
            if (zB) {
                this.f11493X.getClass();
                if (fVar.f11407n == null ? fVar.f11411r.d(j10, this.f11493X, list) : false) {
                    jVar.a();
                    return;
                }
                return;
            }
            int size = list.size();
            while (size > 0 && fVar.c(list.get(size - 1)) == 2) {
                size--;
            }
            if (size < list.size()) {
                q(size);
            }
            int size2 = (fVar.f11407n != null || fVar.f11411r.length() < 2) ? list.size() : fVar.f11411r.evaluateQueueSize(j10, list);
            if (size2 < this.f11486L.size()) {
                q(size2);
            }
            if (this.f11507f0 && this.f11530x0 != Long.MIN_VALUE) {
                boolean z12 = true;
                int i10 = 0;
                while (true) {
                    b[] bVarArr = this.f11494Y;
                    if (i10 >= bVarArr.length) {
                        break;
                    }
                    if (this.f11522q0[i10] && (this.f11523r0[i10] || !this.f11521p0)) {
                        b bVar = bVarArr[i10];
                        synchronized (bVar) {
                            z10 = bVar.f16632x != -1;
                        }
                        z12 &= z10;
                    }
                    i10++;
                }
                z11 = z12;
            }
            if (z11) {
                this.f11528w0 = true;
            }
        }
    }

    public final boolean t() {
        return this.f11525t0 != C.TIME_UNSET;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r1v15, types: [L3.m$b[]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [L3.m$b[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [Z3.M] */
    /* JADX WARN: Type inference failed for: r6v4, types: [L3.m$b, R3.I] */
    /* JADX WARN: Type inference failed for: r6v5, types: [Z3.l] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    @Override // Z3.InterfaceC2808p
    public final M track(int i10, int i11) {
        Integer numValueOf = Integer.valueOf(i11);
        Set<Integer> set = f11482C0;
        boolean zContains = set.contains(numValueOf);
        HashSet hashSet = this.f11497a0;
        SparseIntArray sparseIntArray = this.f11499b0;
        ?? bVar = 0;
        bVar = 0;
        if (zContains) {
            F3.m.n(set.contains(Integer.valueOf(i11)));
            int i12 = sparseIntArray.get(i11, -1);
            if (i12 != -1) {
                if (hashSet.add(Integer.valueOf(i11))) {
                    this.f11495Z[i12] = i10;
                }
                bVar = this.f11495Z[i12] == i10 ? this.f11494Y[i12] : n(i10, i11);
            }
        } else {
            int i13 = 0;
            while (true) {
                ?? r10 = this.f11494Y;
                if (i13 >= r10.length) {
                    break;
                }
                if (this.f11495Z[i13] == i10) {
                    bVar = r10[i13];
                    break;
                }
                i13++;
            }
        }
        if (bVar == 0) {
            if (this.f11532y0) {
                return n(i10, i11);
            }
            int length = this.f11494Y.length;
            boolean z10 = i11 == 1 || i11 == 2;
            bVar = new b(this.f11504e, this.f11510h, this.f11513j, this.f11492W);
            bVar.f16629t = this.f11524s0;
            if (z10) {
                bVar.f11542K = this.f11483A0;
                bVar.f16603B = true;
            }
            long j10 = this.f11533z0;
            if (bVar.f16609H != j10) {
                bVar.f16609H = j10;
                bVar.f16603B = true;
            }
            g gVar = this.f11484B0;
            if (gVar != null) {
                bVar.f16606E = gVar.f11436k;
            }
            bVar.f16616f = this;
            int i14 = length + 1;
            int[] iArrCopyOf = Arrays.copyOf(this.f11495Z, i14);
            this.f11495Z = iArrCopyOf;
            iArrCopyOf[length] = i10;
            b[] bVarArr = this.f11494Y;
            int i15 = d0.f1720a;
            ?? CopyOf = Arrays.copyOf(bVarArr, bVarArr.length + 1);
            CopyOf[bVarArr.length] = bVar;
            this.f11494Y = (b[]) CopyOf;
            boolean[] zArrCopyOf = Arrays.copyOf(this.f11523r0, i14);
            this.f11523r0 = zArrCopyOf;
            zArrCopyOf[length] = z10;
            this.f11521p0 |= z10;
            hashSet.add(Integer.valueOf(i11));
            sparseIntArray.append(i11, length);
            if (s(i11) > s(this.f11503d0)) {
                this.f11505e0 = length;
                this.f11503d0 = i11;
            }
            this.f11522q0 = Arrays.copyOf(this.f11522q0, i14);
        }
        if (i11 != 5) {
            return bVar;
        }
        if (this.f11501c0 == null) {
            this.f11501c0 = new a(bVar, this.f11531y);
        }
        return this.f11501c0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void u() {
        List<r> list;
        int i10;
        if (!this.f11516k0 && this.f11519n0 == null && this.f11507f0) {
            int i11 = 0;
            for (b bVar : this.f11494Y) {
                if (bVar.s() == null) {
                    return;
                }
            }
            T t9 = this.f11517l0;
            if (t9 != null) {
                int i12 = t9.f16696a;
                int[] iArr = new int[i12];
                this.f11519n0 = iArr;
                Arrays.fill(iArr, -1);
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = 0;
                    while (true) {
                        b[] bVarArr = this.f11494Y;
                        if (i14 >= bVarArr.length) {
                            break;
                        }
                        r rVarS = bVarArr[i14].s();
                        rVarS.getClass();
                        r rVar = this.f11517l0.a(i13).f86553d[0];
                        String str = rVar.f86915o;
                        String str2 = rVarS.f86915o;
                        int iH = A.h(str2);
                        if (iH == 3) {
                            if ((Objects.equals(str2, str) || ((MimeTypes.APPLICATION_MP4CEA608.equals(str2) || MimeTypes.APPLICATION_CEA608.equals(str2)) && (MimeTypes.APPLICATION_MP4CEA608.equals(str) || MimeTypes.APPLICATION_CEA608.equals(str)))) && ((!MimeTypes.APPLICATION_CEA608.equals(str2) && !MimeTypes.APPLICATION_MP4CEA608.equals(str2) && !MimeTypes.APPLICATION_CEA708.equals(str2)) || rVarS.f86890L == rVar.f86890L)) {
                                this.f11519n0[i13] = i14;
                                break;
                                break;
                            }
                            i14++;
                        } else {
                            if (iH == A.h(str)) {
                                this.f11519n0[i13] = i14;
                                break;
                            }
                            i14++;
                        }
                    }
                }
                Iterator<j> it = this.f11491V.iterator();
                while (it.hasNext()) {
                    it.next().b();
                }
                return;
            }
            int length = this.f11494Y.length;
            int i15 = 0;
            int i16 = -1;
            int i17 = -2;
            while (true) {
                int i18 = 1;
                if (i15 >= length) {
                    break;
                }
                r rVarS2 = this.f11494Y[i15].s();
                rVarS2.getClass();
                String str3 = rVarS2.f86915o;
                if (A.m(str3)) {
                    i18 = 2;
                } else if (!A.i(str3)) {
                    i18 = A.l(str3) ? 3 : -2;
                }
                if (s(i18) > s(i17)) {
                    i16 = i15;
                    i17 = i18;
                } else if (i18 == i17 && i16 != -1) {
                    i16 = -1;
                }
                i15++;
            }
            N n10 = this.f11502d.f11402h;
            int i19 = n10.f86550a;
            this.f11520o0 = -1;
            this.f11519n0 = new int[length];
            for (int i20 = 0; i20 < length; i20++) {
                this.f11519n0[i20] = i20;
            }
            N[] nArr = new N[length];
            int i21 = 0;
            while (i21 < length) {
                r rVarS3 = this.f11494Y[i21].s();
                rVarS3.getClass();
                r rVar2 = this.f11506f;
                String str4 = this.f11496a;
                if (i21 == i16) {
                    r[] rVarArr = new r[i19];
                    for (int i22 = i11; i22 < i19; i22++) {
                        r rVarD = n10.f86553d[i22];
                        if (i17 == 1 && rVar2 != null) {
                            rVarD = rVarD.d(rVar2);
                        }
                        rVarArr[i22] = i19 == 1 ? rVarS3.d(rVarD) : p(rVarD, rVarS3, true);
                    }
                    nArr[i21] = new N(str4, rVarArr);
                    this.f11520o0 = i21;
                    i10 = 0;
                } else {
                    String str5 = rVarS3.f86915o;
                    if (i17 != 2 || !A.i(str5)) {
                        rVar2 = null;
                        if (i17 == 2 && A.l(str5) && (list = this.f11508g) != null && list.size() == 1) {
                            rVar2 = list.get(0);
                        }
                    }
                    StringBuilder sbE = A.e.e(str4, ":muxed:");
                    sbE.append(i21 < i16 ? i21 : i21 - 1);
                    String string = sbE.toString();
                    i10 = 0;
                    r.a aVarA = p(rVar2, rVarS3, false).a();
                    aVarA.l = str4;
                    nArr[i21] = new N(string, new r(aVarA));
                }
                i21++;
                i11 = i10;
            }
            int i23 = i11;
            this.f11517l0 = o(nArr);
            F3.m.y(this.f11518m0 == null ? 1 : i23);
            this.f11518m0 = Collections.EMPTY_SET;
            this.f11509g0 = true;
            this.f11500c.a();
        }
    }

    public final void v() throws IOException {
        IOException iOException;
        V3.j jVar = this.l;
        IOException iOException2 = jVar.f23422c;
        if (iOException2 != null) {
            throw iOException2;
        }
        V3.j.c<? extends V3.j.d> cVar = jVar.f23421b;
        if (cVar != null && (iOException = cVar.f23429e) != null && cVar.f23430f > cVar.f23425a) {
            throw iOException;
        }
        f fVar = this.f11502d;
        C1852b c1852b = fVar.f11407n;
        if (c1852b != null) {
            throw c1852b;
        }
        Uri uri = fVar.f11408o;
        if (uri == null || !uri.equals(fVar.f11409p)) {
            return;
        }
        fVar.f11401g.p(fVar.f11408o);
    }

    public final void w(N[] nArr, int... iArr) {
        this.f11517l0 = o(nArr);
        this.f11518m0 = new HashSet();
        for (int i10 : iArr) {
            this.f11518m0.add(this.f11517l0.a(i10));
        }
        this.f11520o0 = 0;
        Handler handler = this.f11490U;
        final i.a aVar = this.f11500c;
        Objects.requireNonNull(aVar);
        handler.post(new Runnable() { // from class: L3.l
            @Override // java.lang.Runnable
            public final void run() {
                aVar.a();
            }
        });
        this.f11509g0 = true;
    }

    public final void x() {
        for (b bVar : this.f11494Y) {
            bVar.y(this.f11526u0);
        }
        this.f11526u0 = false;
    }

    public final boolean y(long j10, boolean z10) throws Throwable {
        g gVar;
        boolean z11;
        boolean zA;
        this.f11524s0 = j10;
        if (t()) {
            this.f11525t0 = j10;
            return true;
        }
        boolean z12 = this.f11502d.f11410q;
        ArrayList<g> arrayList = this.f11486L;
        if (!z12) {
            gVar = null;
            break;
        }
        int i10 = 0;
        while (true) {
            if (i10 >= arrayList.size()) {
                gVar = null;
                break;
            }
            gVar = arrayList.get(i10);
            if (gVar.f19110g == j10) {
                break;
            }
            i10++;
        }
        if (this.f11507f0 && !z10 && !arrayList.isEmpty()) {
            int length = this.f11494Y.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    z11 = true;
                    break;
                }
                b bVar = this.f11494Y[i11];
                if (gVar != null) {
                    zA = bVar.z(gVar.b(i11));
                } else {
                    long nextLoadPositionUs = getNextLoadPositionUs();
                    zA = bVar.A(j10, nextLoadPositionUs == Long.MIN_VALUE || j10 < nextLoadPositionUs);
                }
                if (!zA && (this.f11523r0[i11] || !this.f11521p0)) {
                    z11 = false;
                    break;
                }
                i11++;
            }
            if (z11) {
                return false;
            }
        }
        this.f11525t0 = j10;
        this.f11528w0 = false;
        arrayList.clear();
        V3.j jVar = this.l;
        if (!jVar.b()) {
            jVar.f23422c = null;
            x();
            return true;
        }
        if (this.f11507f0) {
            for (b bVar2 : this.f11494Y) {
                bVar2.j();
            }
        }
        jVar.a();
        return true;
    }

    @Override // Z3.InterfaceC2808p
    public final void b(F f10) {
    }
}
