package p877t4;

import android.util.Pair;
import android.util.SparseArray;
import com.apple.mediaservices.amskit.bindings.IMescalProvider;
import com.google.android.exoplayer2.C16311C;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.UUID;
import p003A3.C0051f;
import p046C2.C0476b;
import p046C2.C0477c;
import p047C3.C0497K;
import p047C3.C0506U;
import p047C3.C0519d0;
import p047C3.C0550x;
import p069D3.AbstractC0776d;
import p069D3.C0779g;
import p069D3.C0782j;
import p112F3.C1255m;
import p195J3.C2495e;
import p291Ni.C4006E;
import p292Nj.C4130u0;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;
import p521Z3.C8175E;
import p521Z3.C8189c;
import p521Z3.C8193g;
import p521Z3.C8194h;
import p521Z3.C8196j;
import p521Z3.C8212z;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8180J;
import p521Z3.InterfaceC8183M;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;
import p924w4.C24309o;
import p924w4.InterfaceC24308n;
import p987z3.C25700A;
import p987z3.C25701B;
import p987z3.C25737p;
import p987z3.C25739r;
import p987z3.C25747z;

/* JADX INFO: renamed from: t4.d */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23269d implements InterfaceC8200n {

    /* JADX INFO: renamed from: O */
    public static final byte[] f77648O = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, IMescalProvider.accountCreate, -115, -12};

    /* JADX INFO: renamed from: P */
    public static final C25739r f77649P;

    /* JADX INFO: renamed from: A */
    public long f77650A;

    /* JADX INFO: renamed from: B */
    public b f77651B;

    /* JADX INFO: renamed from: C */
    public int f77652C;

    /* JADX INFO: renamed from: D */
    public int f77653D;

    /* JADX INFO: renamed from: E */
    public int f77654E;

    /* JADX INFO: renamed from: F */
    public boolean f77655F;

    /* JADX INFO: renamed from: G */
    public boolean f77656G;

    /* JADX INFO: renamed from: H */
    public InterfaceC8202p f77657H;

    /* JADX INFO: renamed from: I */
    public InterfaceC8183M[] f77658I;

    /* JADX INFO: renamed from: J */
    public InterfaceC8183M[] f77659J;

    /* JADX INFO: renamed from: K */
    public int[] f77660K;

    /* JADX INFO: renamed from: L */
    public boolean f77661L;

    /* JADX INFO: renamed from: M */
    public boolean f77662M;

    /* JADX INFO: renamed from: N */
    public long f77663N;

    /* JADX INFO: renamed from: a */
    public final InterfaceC24308n.a f77664a;

    /* JADX INFO: renamed from: b */
    public final int f77665b;

    /* JADX INFO: renamed from: c */
    public final List<C25739r> f77666c;

    /* JADX INFO: renamed from: h */
    public final byte[] f77671h;

    /* JADX INFO: renamed from: i */
    public final C0497K f77672i;

    /* JADX INFO: renamed from: j */
    public final C0506U f77673j;

    /* JADX INFO: renamed from: o */
    public final C0782j f77678o;

    /* JADX INFO: renamed from: p */
    public final C8194h f77679p;

    /* JADX INFO: renamed from: q */
    public C6809l0 f77680q;

    /* JADX INFO: renamed from: r */
    public int f77681r;

    /* JADX INFO: renamed from: s */
    public int f77682s;

    /* JADX INFO: renamed from: t */
    public long f77683t;

    /* JADX INFO: renamed from: u */
    public int f77684u;

    /* JADX INFO: renamed from: v */
    public C0497K f77685v;

    /* JADX INFO: renamed from: w */
    public long f77686w;

    /* JADX INFO: renamed from: x */
    public int f77687x;

    /* JADX INFO: renamed from: y */
    public long f77688y;

    /* JADX INFO: renamed from: z */
    public long f77689z;

    /* JADX INFO: renamed from: k */
    public final C4006E f77674k = new C4006E();

    /* JADX INFO: renamed from: l */
    public final C0497K f77675l = new C0497K(16);

    /* JADX INFO: renamed from: e */
    public final C0497K f77668e = new C0497K(C0779g.f2556a);

    /* JADX INFO: renamed from: f */
    public final C0497K f77669f = new C0497K(6);

    /* JADX INFO: renamed from: g */
    public final C0497K f77670g = new C0497K();

    /* JADX INFO: renamed from: m */
    public final ArrayDeque<AbstractC0776d.a> f77676m = new ArrayDeque<>();

    /* JADX INFO: renamed from: n */
    public final ArrayDeque<a> f77677n = new ArrayDeque<>();

    /* JADX INFO: renamed from: d */
    public final SparseArray<b> f77667d = new SparseArray<>();

    /* JADX INFO: renamed from: t4.d$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f77690a;

        /* JADX INFO: renamed from: b */
        public final boolean f77691b;

        /* JADX INFO: renamed from: c */
        public final int f77692c;

        public a(int i10, long j10, boolean z10) {
            this.f77690a = j10;
            this.f77691b = z10;
            this.f77692c = i10;
        }
    }

    /* JADX INFO: renamed from: t4.d$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final InterfaceC8183M f77693a;

        /* JADX INFO: renamed from: d */
        public C23280o f77696d;

        /* JADX INFO: renamed from: e */
        public C23268c f77697e;

        /* JADX INFO: renamed from: f */
        public int f77698f;

        /* JADX INFO: renamed from: g */
        public int f77699g;

        /* JADX INFO: renamed from: h */
        public int f77700h;

        /* JADX INFO: renamed from: i */
        public int f77701i;

        /* JADX INFO: renamed from: j */
        public final C25739r f77702j;

        /* JADX INFO: renamed from: m */
        public boolean f77705m;

        /* JADX INFO: renamed from: b */
        public final C23279n f77694b = new C23279n();

        /* JADX INFO: renamed from: c */
        public final C0497K f77695c = new C0497K();

        /* JADX INFO: renamed from: k */
        public final C0497K f77703k = new C0497K(1);

        /* JADX INFO: renamed from: l */
        public final C0497K f77704l = new C0497K();

        public b(InterfaceC8183M interfaceC8183M, C23280o c23280o, C23268c c23268c, C25739r c25739r) {
            this.f77693a = interfaceC8183M;
            this.f77696d = c23280o;
            this.f77697e = c23268c;
            this.f77702j = c25739r;
            this.f77696d = c23280o;
            this.f77697e = c23268c;
            interfaceC8183M.mo5385f(c25739r);
            m29579e();
        }

        /* JADX INFO: renamed from: a */
        public final int m29575a() {
            int i10;
            if (this.f77705m) {
                i10 = this.f77694b.f77788j[this.f77698f] ? 1 : 0;
            } else {
                i10 = this.f77696d.f77802g[this.f77698f];
            }
            return m29576b() != null ? 1073741824 | i10 : i10;
        }

        /* JADX INFO: renamed from: b */
        public final C23278m m29576b() {
            if (!this.f77705m) {
                return null;
            }
            C23279n c23279n = this.f77694b;
            C23268c c23268c = c23279n.f77779a;
            int i10 = C0519d0.f1713a;
            int i11 = c23268c.f77644a;
            C23278m c23278m = c23279n.f77791m;
            if (c23278m == null) {
                c23278m = this.f77696d.f77796a.f77773l[i11];
            }
            if (c23278m == null || !c23278m.f77774a) {
                return null;
            }
            return c23278m;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m29577c() {
            this.f77698f++;
            if (!this.f77705m) {
                return false;
            }
            int i10 = this.f77699g + 1;
            this.f77699g = i10;
            int[] iArr = this.f77694b.f77785g;
            int i11 = this.f77700h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.f77700h = i11 + 1;
            this.f77699g = 0;
            return false;
        }

        /* JADX INFO: renamed from: d */
        public final int m29578d(int i10, int i11) {
            C0497K c0497k;
            C23278m c23278mM29576b = m29576b();
            if (c23278mM29576b == null) {
                return 0;
            }
            C23279n c23279n = this.f77694b;
            int length = c23278mM29576b.f77777d;
            if (length != 0) {
                c0497k = c23279n.f77792n;
            } else {
                int i12 = C0519d0.f1713a;
                byte[] bArr = c23278mM29576b.f77778e;
                int length2 = bArr.length;
                C0497K c0497k2 = this.f77704l;
                c0497k2.m881L(bArr, length2);
                length = bArr.length;
                c0497k = c0497k2;
            }
            boolean z10 = c23279n.f77789k && c23279n.f77790l[this.f77698f];
            boolean z11 = z10 || i11 != 0;
            C0497K c0497k3 = this.f77703k;
            c0497k3.f1631a[0] = (byte) ((z11 ? 128 : 0) | length);
            c0497k3.m883N(0);
            InterfaceC8183M interfaceC8183M = this.f77693a;
            interfaceC8183M.mo5383d(c0497k3, 1, 1);
            interfaceC8183M.mo5383d(c0497k, length, 1);
            if (!z11) {
                return length + 1;
            }
            C0497K c0497k4 = this.f77695c;
            if (!z10) {
                c0497k4.m880K(8);
                byte[] bArr2 = c0497k4.f1631a;
                bArr2[0] = 0;
                bArr2[1] = 1;
                bArr2[2] = (byte) 0;
                bArr2[3] = (byte) (i11 & 255);
                bArr2[4] = (byte) ((i10 >> 24) & 255);
                bArr2[5] = (byte) ((i10 >> 16) & 255);
                bArr2[6] = (byte) ((i10 >> 8) & 255);
                bArr2[7] = (byte) (i10 & 255);
                interfaceC8183M.mo5383d(c0497k4, 8, 1);
                return length + 9;
            }
            C0497K c0497k5 = c23279n.f77792n;
            int iM877H = c0497k5.m877H();
            c0497k5.m884O(-2);
            int i13 = (iM877H * 6) + 2;
            if (i11 != 0) {
                c0497k4.m880K(i13);
                byte[] bArr3 = c0497k4.f1631a;
                c0497k5.m892k(bArr3, 0, i13);
                int i14 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i11;
                bArr3[2] = (byte) ((i14 >> 8) & 255);
                bArr3[3] = (byte) (i14 & 255);
            } else {
                c0497k4 = c0497k5;
            }
            interfaceC8183M.mo5383d(c0497k4, i13, 1);
            return length + 1 + i13;
        }

        /* JADX INFO: renamed from: e */
        public final void m29579e() {
            C23279n c23279n = this.f77694b;
            c23279n.f77782d = 0;
            c23279n.f77794p = 0L;
            c23279n.f77795q = false;
            c23279n.f77789k = false;
            c23279n.f77793o = false;
            c23279n.f77791m = null;
            this.f77698f = 0;
            this.f77700h = 0;
            this.f77699g = 0;
            this.f77701i = 0;
            this.f77705m = false;
        }
    }

    static {
        C25739r.a aVar = new C25739r.a();
        aVar.f88893n = C25700A.m32069n(MimeTypes.APPLICATION_EMSG);
        f77649P = new C25739r(aVar);
    }

    public C23269d(InterfaceC24308n.a aVar, int i10, C0506U c0506u, List list) {
        this.f77664a = aVar;
        this.f77665b = i10;
        this.f77673j = c0506u;
        this.f77666c = Collections.unmodifiableList(list);
        byte[] bArr = new byte[16];
        this.f77671h = bArr;
        this.f77672i = new C0497K(bArr);
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        this.f77680q = C6809l0.f23112e;
        this.f77689z = C16311C.TIME_UNSET;
        this.f77688y = C16311C.TIME_UNSET;
        this.f77650A = C16311C.TIME_UNSET;
        this.f77657H = InterfaceC8202p.f28517q;
        this.f77658I = new InterfaceC8183M[0];
        this.f77659J = new InterfaceC8183M[0];
        this.f77660K = new int[]{-1};
        this.f77678o = new C0782j(new C0477c(this, 10));
        this.f77679p = new C8194h();
        this.f77663N = -1L;
    }

    /* JADX INFO: renamed from: g */
    public static C25737p m29570g(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC0776d.b bVar = (AbstractC0776d.b) arrayList.get(i10);
            if (bVar.f2546a == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bVar.f2550b.f1631a;
                C23274i.a aVarM29589c = C23274i.m29589c(bArr);
                UUID uuid = aVarM29589c == null ? null : aVarM29589c.f77751a;
                if (uuid == null) {
                    C0550x.m1062g("Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new C25737p.b(uuid, null, MimeTypes.VIDEO_MP4, bArr, null, null, null));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C25737p(arrayList2);
    }

    /* JADX INFO: renamed from: h */
    public static void m29571h(C0497K c0497k, int i10, C23279n c23279n) throws C25701B {
        c0497k.m883N(i10 + 8);
        int iM894m = c0497k.m894m();
        byte[] bArr = C23267b.f77611a;
        if ((iM894m & 1) != 0) {
            throw C25701B.m32073c("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z10 = (iM894m & 2) != 0;
        int iM874E = c0497k.m874E();
        if (iM874E == 0) {
            Arrays.fill(c23279n.f77790l, 0, c23279n.f77783e, false);
            return;
        }
        if (iM874E != c23279n.f77783e) {
            StringBuilder sbM3981c = C2495e.m3981c(iM874E, "Senc sample count ", " is different from fragment sample count");
            sbM3981c.append(c23279n.f77783e);
            throw C25701B.m32071a(null, sbM3981c.toString());
        }
        Arrays.fill(c23279n.f77790l, 0, iM874E, z10);
        int iM885a = c0497k.m885a();
        C0497K c0497k2 = c23279n.f77792n;
        c0497k2.m880K(iM885a);
        c23279n.f77789k = true;
        c23279n.f77793o = true;
        c0497k.m892k(c0497k2.f1631a, 0, c0497k2.f1633c);
        c0497k2.m883N(0);
        c23279n.f77793o = false;
    }

    /* JADX INFO: renamed from: i */
    public static Pair m29572i(long j10, C0497K c0497k) throws C25701B {
        long jM876G;
        long jM876G2;
        C0497K c0497k2 = c0497k;
        c0497k2.m883N(8);
        int iM29561e = C23267b.m29561e(c0497k2.m894m());
        c0497k2.m884O(4);
        long jM872C = c0497k2.m872C();
        if (iM29561e == 0) {
            jM876G = c0497k2.m872C();
            jM876G2 = c0497k2.m872C();
        } else {
            jM876G = c0497k2.m876G();
            jM876G2 = c0497k2.m876G();
        }
        long j11 = jM876G2 + j10;
        int i10 = C0519d0.f1713a;
        long jM977V = C0519d0.m977V(jM876G, 1000000L, jM872C, RoundingMode.DOWN);
        c0497k2.m884O(2);
        int iM877H = c0497k2.m877H();
        int[] iArr = new int[iM877H];
        long[] jArr = new long[iM877H];
        long[] jArr2 = new long[iM877H];
        long[] jArr3 = new long[iM877H];
        long j12 = j11;
        long j13 = jM977V;
        int i11 = 0;
        while (i11 < iM877H) {
            int iM894m = c0497k2.m894m();
            if ((Integer.MIN_VALUE & iM894m) != 0) {
                throw C25701B.m32071a(null, "Unhandled indirect reference");
            }
            long jM872C2 = c0497k2.m872C();
            iArr[i11] = iM894m & Log.LOG_LEVEL_OFF;
            jArr[i11] = j12;
            jArr3[i11] = j13;
            jM876G += jM872C2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jM977V2 = C0519d0.m977V(jM876G, 1000000L, jM872C, RoundingMode.DOWN);
            jArr4[i11] = jM977V2 - jArr5[i11];
            c0497k2.m884O(4);
            j12 += (long) iArr[i11];
            i11++;
            iM877H = iM877H;
            c0497k2 = c0497k;
            j13 = jM977V2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jM977V), new C8193g(iArr, jArr, jArr2, jArr3));
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        int i10;
        int i11 = this.f77665b;
        if ((i11 & 32) == 0) {
            interfaceC8202p = new C24309o(interfaceC8202p, this.f77664a);
        }
        this.f77657H = interfaceC8202p;
        m29573f();
        InterfaceC8183M[] interfaceC8183MArr = new InterfaceC8183M[2];
        this.f77658I = interfaceC8183MArr;
        int i12 = 0;
        int i13 = 100;
        if ((i11 & 4) != 0) {
            interfaceC8183MArr[0] = this.f77657H.track(100, 5);
            i10 = 1;
            i13 = 101;
        } else {
            i10 = 0;
        }
        InterfaceC8183M[] interfaceC8183MArr2 = (InterfaceC8183M[]) C0519d0.m971P(this.f77658I, i10);
        this.f77658I = interfaceC8183MArr2;
        for (InterfaceC8183M interfaceC8183M : interfaceC8183MArr2) {
            interfaceC8183M.mo5385f(f77649P);
        }
        List<C25739r> list = this.f77666c;
        this.f77659J = new InterfaceC8183M[list.size()];
        this.f77660K = new int[list.size()];
        while (i12 < this.f77659J.length) {
            InterfaceC8183M interfaceC8183MTrack = this.f77657H.track(i13, 3);
            interfaceC8183MTrack.mo5385f(list.get(i12));
            this.f77659J[i12] = interfaceC8183MTrack;
            this.f77660K[i12] = i13;
            i12++;
            i13++;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        C6809l0 c6809l0M9119E;
        InterfaceC8180J interfaceC8180JM29592b = C23276k.m29592b(interfaceC8201o, true, false);
        if (interfaceC8180JM29592b != null) {
            c6809l0M9119E = AbstractC6765E.m9119E(interfaceC8180JM29592b);
        } else {
            AbstractC6765E.b bVar = AbstractC6765E.f22962b;
            c6809l0M9119E = C6809l0.f23112e;
        }
        this.f77680q = c6809l0M9119E;
        return interfaceC8180JM29592b == null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:118:0x0237  */
    /* JADX WARN: Code duplicated, block: B:126:0x0262  */
    /* JADX WARN: Code duplicated, block: B:149:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:150:0x02af A[FALL_THROUGH] */
    /* JADX WARN: Code duplicated, block: B:151:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:483:0x02d4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:139:0x0281. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        C0782j c0782j;
        C0497K c0497k;
        ArrayDeque<a> arrayDeque;
        C0506U c0506u;
        int i10;
        String str;
        String strM903v;
        String strM903v2;
        long jM977V;
        long jM872C;
        long j10;
        long jM977V2;
        long j11;
        int i11;
        b bVar;
        int i12;
        int i13;
        ArrayDeque<a> arrayDeque2;
        C0506U c0506u2;
        String str2;
        int iMo7218a;
        C23277l c23277l;
        int i14;
        int i15;
        int iM894m;
        boolean z10;
        String strM1412c;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        InterfaceC8201o interfaceC8201o2 = interfaceC8201o;
        String str3 = MimeTypes.VIDEO_H265;
        String str4 = MimeTypes.VIDEO_H264;
        int i22 = 2;
        loop0: while (true) {
            int i23 = 1;
            while (true) {
                int i24 = this.f77681r;
                ArrayDeque<AbstractC0776d.a> arrayDeque3 = this.f77676m;
                SparseArray<b> sparseArray = this.f77667d;
                c0782j = this.f77678o;
                c0497k = this.f77672i;
                C8194h c8194h = this.f77679p;
                if (i24 != 0) {
                    arrayDeque = this.f77677n;
                    c0506u = this.f77673j;
                    i10 = this.f77665b;
                    if (i24 == i23) {
                        int i25 = i22;
                        int i26 = (int) (this.f77683t - ((long) this.f77684u));
                        C0497K c0497k2 = this.f77685v;
                        if (c0497k2 != null) {
                            ((C8196j) interfaceC8201o2).readFully(c0497k2.f1631a, 8, i26, false);
                            int i27 = this.f77682s;
                            AbstractC0776d.b bVar2 = new AbstractC0776d.b(i27, c0497k2);
                            if (!arrayDeque3.isEmpty()) {
                                arrayDeque3.peek().f2548c.add(bVar2);
                            } else if (i27 == 1936286840) {
                                C8196j c8196j = (C8196j) interfaceC8201o2;
                                Pair pairM29572i = m29572i(c8196j.f28489d, c0497k2);
                                c8194h.m10723a((C8193g) pairM29572i.second);
                                this.f77650A = ((Long) pairM29572i.first).longValue();
                                boolean z11 = this.f77662M;
                                LinkedHashMap linkedHashMap = (LinkedHashMap) c8194h.f28477a;
                                if (z11) {
                                    i11 = 1;
                                } else {
                                    i11 = 1;
                                    this.f77657H.mo5365b(linkedHashMap.size() == 1 ? (InterfaceC8176F) pairM29572i.second : c8194h.m10724b());
                                    this.f77661L = true;
                                }
                                if ((i10 & 256) != 0 && !this.f77662M && linkedHashMap.size() > i11) {
                                    this.f77663N = c8196j.f28489d;
                                }
                            } else if (i27 == 1701671783 && this.f77658I.length != 0) {
                                c0497k2.m883N(8);
                                int iM29561e = C23267b.m29561e(c0497k2.m894m());
                                if (iM29561e == 0) {
                                    strM903v = c0497k2.m903v();
                                    strM903v.getClass();
                                    strM903v2 = c0497k2.m903v();
                                    strM903v2.getClass();
                                    long jM872C2 = c0497k2.m872C();
                                    long jM872C3 = c0497k2.m872C();
                                    RoundingMode roundingMode = RoundingMode.DOWN;
                                    long jM977V3 = C0519d0.m977V(jM872C3, 1000000L, jM872C2, roundingMode);
                                    long j12 = this.f77650A;
                                    jM977V = j12 != C16311C.TIME_UNSET ? j12 + jM977V3 : -9223372036854775807L;
                                    long jM977V4 = C0519d0.m977V(c0497k2.m872C(), 1000L, jM872C2, roundingMode);
                                    jM872C = c0497k2.m872C();
                                    j10 = jM977V3;
                                    jM977V2 = jM977V4;
                                    j11 = -9223372036854775807L;
                                } else if (iM29561e != 1) {
                                    C0051f.m134f(iM29561e, "Skipping unsupported emsg version: ");
                                } else {
                                    long jM872C4 = c0497k2.m872C();
                                    long jM876G = c0497k2.m876G();
                                    RoundingMode roundingMode2 = RoundingMode.DOWN;
                                    jM977V = C0519d0.m977V(jM876G, 1000000L, jM872C4, roundingMode2);
                                    jM977V2 = C0519d0.m977V(c0497k2.m872C(), 1000L, jM872C4, roundingMode2);
                                    long jM872C5 = c0497k2.m872C();
                                    strM903v = c0497k2.m903v();
                                    strM903v.getClass();
                                    strM903v2 = c0497k2.m903v();
                                    strM903v2.getClass();
                                    j11 = -9223372036854775807L;
                                    jM872C = jM872C5;
                                    j10 = -9223372036854775807L;
                                }
                                long jM929a = jM977V;
                                byte[] bArr = new byte[c0497k2.m885a()];
                                str = str4;
                                c0497k2.m892k(bArr, 0, c0497k2.m885a());
                                C4006E c4006e = this.f77674k;
                                ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) c4006e.f13660b;
                                byteArrayOutputStream.reset();
                                DataOutputStream dataOutputStream = (DataOutputStream) c4006e.f13661c;
                                try {
                                    dataOutputStream.writeBytes(strM903v);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeBytes(strM903v2);
                                    dataOutputStream.writeByte(0);
                                    dataOutputStream.writeLong(jM977V2);
                                    dataOutputStream.writeLong(jM872C);
                                    dataOutputStream.write(bArr);
                                    dataOutputStream.flush();
                                    C0497K c0497k3 = new C0497K(byteArrayOutputStream.toByteArray());
                                    int iM885a = c0497k3.m885a();
                                    for (InterfaceC8183M interfaceC8183M : this.f77658I) {
                                        c0497k3.m883N(0);
                                        interfaceC8183M.mo7219b(iM885a, c0497k3);
                                    }
                                    if (jM929a == j11) {
                                        arrayDeque.addLast(new a(iM885a, j10, true));
                                        this.f77687x += iM885a;
                                    } else if (!arrayDeque.isEmpty()) {
                                        arrayDeque.addLast(new a(iM885a, jM929a, false));
                                        this.f77687x += iM885a;
                                    } else if (c0506u == null || c0506u.m933e()) {
                                        if (c0506u != null) {
                                            jM929a = c0506u.m929a(jM929a);
                                        }
                                        long j13 = jM929a;
                                        for (InterfaceC8183M interfaceC8183M2 : this.f77658I) {
                                            interfaceC8183M2.mo5384e(j13, 1, iM885a, 0, null);
                                        }
                                    } else {
                                        arrayDeque.addLast(new a(iM885a, jM929a, false));
                                        this.f77687x += iM885a;
                                    }
                                } catch (IOException e10) {
                                    throw new RuntimeException(e10);
                                }
                            }
                            str = str4;
                        } else {
                            str = str4;
                            ((C8196j) interfaceC8201o).m10730h(i26, false);
                        }
                        m29574j(((C8196j) interfaceC8201o).f28489d);
                        interfaceC8201o2 = interfaceC8201o;
                        i22 = i25;
                        str4 = str;
                        break;
                    }
                    long j14 = Long.MAX_VALUE;
                    if (i24 == i22) {
                        int i28 = i22;
                        int size = sparseArray.size();
                        b bVarValueAt = null;
                        for (int i29 = 0; i29 < size; i29++) {
                            C23279n c23279n = sparseArray.valueAt(i29).f77694b;
                            if (c23279n.f77793o) {
                                long j15 = c23279n.f77781c;
                                if (j15 < j14) {
                                    bVarValueAt = sparseArray.valueAt(i29);
                                    j14 = j15;
                                }
                            }
                        }
                        if (bVarValueAt == null) {
                            this.f77681r = 3;
                        } else {
                            int i30 = (int) (j14 - ((C8196j) interfaceC8201o2).f28489d);
                            if (i30 < 0) {
                                throw C25701B.m32071a(null, "Offset to encryption data was negative.");
                            }
                            C8196j c8196j2 = (C8196j) interfaceC8201o2;
                            c8196j2.m10730h(i30, false);
                            C23279n c23279n2 = bVarValueAt.f77694b;
                            C0497K c0497k4 = c23279n2.f77792n;
                            c8196j2.readFully(c0497k4.f1631a, 0, c0497k4.f1633c, false);
                            c0497k4.m883N(0);
                            c23279n2.f77793o = false;
                        }
                        i22 = i28;
                        break;
                    }
                    bVar = this.f77651B;
                    if (bVar != null) {
                        i12 = i22;
                        i13 = i23;
                        break loop0;
                    }
                    int size2 = sparseArray.size();
                    i12 = i22;
                    i13 = i23;
                    b bVar3 = null;
                    int i31 = 0;
                    while (i31 < size2) {
                        b bVarValueAt2 = sparseArray.valueAt(i31);
                        boolean z12 = bVarValueAt2.f77705m;
                        if (z12) {
                            i18 = i31;
                        } else {
                            i18 = i31;
                            if (bVarValueAt2.f77698f == bVarValueAt2.f77696d.f77797b) {
                                i19 = size2;
                            }
                            i31 = i18 + 1;
                            size2 = i19;
                        }
                        C23279n c23279n3 = bVarValueAt2.f77694b;
                        if (z12) {
                            i19 = size2;
                            if (bVarValueAt2.f77700h == c23279n3.f77782d) {
                            }
                            i31 = i18 + 1;
                            size2 = i19;
                        } else {
                            i19 = size2;
                        }
                        long j16 = !z12 ? bVarValueAt2.f77696d.f77798c[bVarValueAt2.f77698f] : c23279n3.f77784f[bVarValueAt2.f77700h];
                        if (j16 < j14) {
                            j14 = j16;
                            bVar3 = bVarValueAt2;
                        }
                        i31 = i18 + 1;
                        size2 = i19;
                    }
                    if (bVar3 != null) {
                        int i32 = (int) ((!bVar3.f77705m ? bVar3.f77696d.f77798c[bVar3.f77698f] : bVar3.f77694b.f77784f[bVar3.f77700h]) - ((C8196j) interfaceC8201o2).f28489d);
                        if (i32 < 0) {
                            C0550x.m1062g("Ignoring negative offset to sample data.");
                            i32 = 0;
                        }
                        ((C8196j) interfaceC8201o2).m10730h(i32, false);
                        this.f77651B = bVar3;
                        bVar = bVar3;
                        break loop0;
                    }
                    int i33 = (int) (this.f77686w - ((C8196j) interfaceC8201o2).f28489d);
                    if (i33 < 0) {
                        throw C25701B.m32071a(null, "Offset to end of mdat was negative.");
                    }
                    ((C8196j) interfaceC8201o2).m10730h(i33, false);
                    m29573f();
                    i22 = i12;
                    i23 = i13;
                } else {
                    String str5 = str3;
                    String str6 = str4;
                    int i34 = i22;
                    int i35 = this.f77684u;
                    C0497K c0497k5 = this.f77675l;
                    if (i35 == 0) {
                        if (!((C8196j) interfaceC8201o).readFully(c0497k5.f1631a, 0, 8, true)) {
                            long j17 = this.f77663N;
                            if (j17 == -1) {
                                c0782j.m1435b(0);
                                return -1;
                            }
                            c8175e.f28370a = j17;
                            this.f77663N = -1L;
                            this.f77657H.mo5365b(c8194h.m10724b());
                            this.f77662M = true;
                            return 1;
                        }
                        this.f77684u = 8;
                        c0497k5.m883N(0);
                        this.f77683t = c0497k5.m872C();
                        this.f77682s = c0497k5.m894m();
                    }
                    long j18 = this.f77683t;
                    if (j18 == 1) {
                        ((C8196j) interfaceC8201o).readFully(c0497k5.f1631a, 8, 8, false);
                        this.f77684u += 8;
                        this.f77683t = c0497k5.m876G();
                    } else if (j18 == 0) {
                        long j19 = ((C8196j) interfaceC8201o).f28488c;
                        if (j19 == -1 && !arrayDeque3.isEmpty()) {
                            j19 = arrayDeque3.peek().f2547b;
                        }
                        if (j19 != -1) {
                            this.f77683t = (j19 - ((C8196j) interfaceC8201o).f28489d) + ((long) this.f77684u);
                        }
                    }
                    long j20 = this.f77683t;
                    int i36 = this.f77684u;
                    long j21 = i36;
                    if (j20 < j21) {
                        if (this.f77682s != 1718773093 || i36 != 8) {
                            throw C25701B.m32073c("Atom size less than header length (unsupported).");
                        }
                        this.f77683t = j21;
                    }
                    if (this.f77663N != -1) {
                        if (this.f77682s == 1936286840) {
                            c0497k.m880K((int) this.f77683t);
                            System.arraycopy(c0497k5.f1631a, 0, c0497k.f1631a, 0, 8);
                            ((C8196j) interfaceC8201o).readFully(c0497k.f1631a, 8, (int) (this.f77683t - ((long) this.f77684u)), false);
                            c8194h.m10723a((C8193g) m29572i(((C8196j) interfaceC8201o).getPeekPosition(), c0497k).second);
                        } else {
                            ((C8196j) interfaceC8201o).m10730h((int) (this.f77683t - j21), true);
                        }
                        m29573f();
                        i20 = i34;
                    } else {
                        long j22 = ((C8196j) interfaceC8201o).f28489d - ((long) i36);
                        int i37 = this.f77682s;
                        if ((i37 == 1836019558 || i37 == 1835295092) && !this.f77661L) {
                            this.f77657H.mo5365b(new InterfaceC8176F.b(this.f77689z, j22));
                            this.f77661L = true;
                        }
                        if (this.f77682s == 1836019558) {
                            int size3 = sparseArray.size();
                            for (int i38 = 0; i38 < size3; i38++) {
                                C23279n c23279n4 = sparseArray.valueAt(i38).f77694b;
                                c23279n4.getClass();
                                c23279n4.f77781c = j22;
                                c23279n4.f77780b = j22;
                            }
                        }
                        int i39 = this.f77682s;
                        if (i39 == 1835295092) {
                            this.f77651B = null;
                            this.f77686w = j22 + this.f77683t;
                            i20 = i34;
                            this.f77681r = i20;
                        } else {
                            i20 = i34;
                            if (i39 == 1836019574 || i39 == 1953653099 || i39 == 1835297121 || i39 == 1835626086 || i39 == 1937007212 || i39 == 1836019558 || i39 == 1953653094 || i39 == 1836475768 || i39 == 1701082227 || i39 == 1835365473) {
                                i21 = 1;
                                C8196j c8196j3 = (C8196j) interfaceC8201o;
                                long j23 = c8196j3.f28489d;
                                long j24 = this.f77683t;
                                long j25 = (j23 + j24) - 8;
                                if (j24 != this.f77684u && i39 == 1835365473) {
                                    c0497k.m880K(8);
                                    c8196j3.peekFully(c0497k.f1631a, 0, 8, false);
                                    C23267b.m29557a(c0497k);
                                    c8196j3.m10730h(c0497k.f1632b, false);
                                    c8196j3.f28491f = 0;
                                }
                                arrayDeque3.push(new AbstractC0776d.a(this.f77682s, j25));
                                if (this.f77683t == this.f77684u) {
                                    m29574j(j25);
                                } else {
                                    m29573f();
                                }
                            } else if (i39 == 1751411826 || i39 == 1835296868 || i39 == 1836476516 || i39 == 1936286840 || i39 == 1937011556 || i39 == 1937011827 || i39 == 1668576371 || i39 == 1937011555 || i39 == 1937011578 || i39 == 1937013298 || i39 == 1937007471 || i39 == 1668232756 || i39 == 1937011571 || i39 == 1952867444 || i39 == 1952868452 || i39 == 1953196132 || i39 == 1953654136 || i39 == 1953658222 || i39 == 1886614376 || i39 == 1935763834 || i39 == 1935763823 || i39 == 1936027235 || i39 == 1970628964 || i39 == 1935828848 || i39 == 1936158820 || i39 == 1701606260 || i39 == 1835362404 || i39 == 1701671783 || i39 == 1969517665 || i39 == 1801812339 || i39 == 1768715124) {
                                if (this.f77684u != 8) {
                                    throw C25701B.m32073c("Leaf atom defines extended atom size (unsupported).");
                                }
                                if (this.f77683t > 2147483647L) {
                                    throw C25701B.m32073c("Leaf atom with length > 2147483647 (unsupported).");
                                }
                                C0497K c0497k6 = new C0497K((int) this.f77683t);
                                System.arraycopy(c0497k5.f1631a, 0, c0497k6.f1631a, 0, 8);
                                this.f77685v = c0497k6;
                                i21 = 1;
                                this.f77681r = 1;
                            } else {
                                if (this.f77683t > 2147483647L) {
                                    throw C25701B.m32073c("Skipping atom with length > 2147483647 (unsupported).");
                                }
                                this.f77685v = null;
                                i21 = 1;
                                this.f77681r = 1;
                            }
                        }
                        interfaceC8201o2 = interfaceC8201o;
                        i22 = i20;
                        i23 = i21;
                        str4 = str6;
                        str3 = str5;
                    }
                    i21 = 1;
                    interfaceC8201o2 = interfaceC8201o;
                    i22 = i20;
                    i23 = i21;
                    str4 = str6;
                    str3 = str5;
                }
            }
            str3 = str3;
        }
        int i40 = this.f77681r;
        InterfaceC8183M interfaceC8183M3 = bVar.f77693a;
        C23279n c23279n5 = bVar.f77694b;
        if (i40 == 3) {
            this.f77652C = !bVar.f77705m ? bVar.f77696d.f77799d[bVar.f77698f] : c23279n5.f77786h[bVar.f77698f];
            C25739r c25739r = bVar.f77696d.f77796a.f77768g;
            this.f77655F = ((!Objects.equals(c25739r.f88847o, str4) ? !(!Objects.equals(c25739r.f88847o, str3) || (i10 & 128) == 0) : (i10 & 64) != 0) ? 0 : i13) ^ 1;
            if (bVar.f77698f < bVar.f77701i) {
                ((C8196j) interfaceC8201o2).m10730h(this.f77652C, false);
                C23278m c23278mM29576b = bVar.m29576b();
                if (c23278mM29576b != null) {
                    C0497K c0497k7 = c23279n5.f77792n;
                    int i41 = c23278mM29576b.f77777d;
                    if (i41 != 0) {
                        c0497k7.m884O(i41);
                    }
                    int i42 = bVar.f77698f;
                    if (c23279n5.f77789k && c23279n5.f77790l[i42]) {
                        c0497k7.m884O(c0497k7.m877H() * 6);
                    }
                }
                if (!bVar.m29577c()) {
                    this.f77651B = null;
                }
                this.f77681r = 3;
                return 0;
            }
            if (bVar.f77696d.f77796a.f77769h == i13) {
                this.f77652C -= 8;
                ((C8196j) interfaceC8201o2).m10730h(8, false);
            }
            if (MimeTypes.AUDIO_AC4.equals(bVar.f77696d.f77796a.f77768g.f88847o)) {
                this.f77653D = bVar.m29578d(this.f77652C, 7);
                C8189c.m10711a(this.f77652C, c0497k);
                interfaceC8183M3.mo7219b(7, c0497k);
                this.f77653D += 7;
                i17 = 0;
            } else {
                i17 = 0;
                this.f77653D = bVar.m29578d(this.f77652C, 0);
            }
            this.f77652C += this.f77653D;
            this.f77681r = 4;
            this.f77654E = i17;
        }
        C23280o c23280o = bVar.f77696d;
        long jM929a2 = !bVar.f77705m ? c23280o.f77801f[bVar.f77698f] : c23279n5.f77787i[bVar.f77698f];
        if (c0506u != null) {
            jM929a2 = c0506u.m929a(jM929a2);
        }
        C23277l c23277l2 = c23280o.f77796a;
        int i43 = c23277l2.f77772k;
        if (i43 == 0) {
            arrayDeque2 = arrayDeque;
            bVar = bVar;
            c0506u2 = c0506u;
            while (true) {
                int i44 = this.f77653D;
                int i45 = this.f77652C;
                if (i44 >= i45) {
                    break;
                }
                this.f77653D += interfaceC8183M3.mo7218a(interfaceC8201o2, i45 - i44, false);
            }
        } else {
            C0497K c0497k8 = this.f77669f;
            byte[] bArr2 = c0497k8.f1631a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[i12] = 0;
            int i46 = 4 - i43;
            while (true) {
                bVar = bVar;
                if (this.f77653D < this.f77652C) {
                    int i47 = this.f77654E;
                    C25739r c25739r2 = c23277l2.f77768g;
                    if (i47 == 0) {
                        int length = this.f77659J.length;
                        int i48 = c23277l2.f77772k;
                        if (length <= 0) {
                            c23277l = c23277l2;
                            if (this.f77655F) {
                                i14 = i48;
                            }
                            ((C8196j) interfaceC8201o2).readFully(bArr2, i46, i14 + i15, false);
                            c0497k8.m883N(0);
                            iM894m = c0497k8.m894m();
                            if (iM894m >= 0) {
                                throw C25701B.m32071a(null, "Invalid NAL length");
                            }
                            this.f77654E = iM894m - i15;
                            C0497K c0497k9 = this.f77668e;
                            c0497k9.m883N(0);
                            interfaceC8183M3.mo7219b(4, c0497k9);
                            this.f77653D += 4;
                            this.f77652C += i46;
                            if (this.f77659J.length <= 0 && i15 > 0 && (strM1412c = C0779g.m1412c(c25739r2)) != null) {
                                switch (strM1412c.hashCode()) {
                                    case -1662541442:
                                        if (strM1412c.equals(str3)) {
                                            i16 = 0;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    case 1331836730:
                                        if (strM1412c.equals(str4)) {
                                            i16 = 1;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    case 1331856911:
                                        if (strM1412c.equals("video/vvc")) {
                                            i16 = i12;
                                        } else {
                                            i16 = -1;
                                        }
                                        break;
                                    default:
                                        i16 = -1;
                                        break;
                                }
                                switch (i16) {
                                    case 0:
                                        if (((bArr2[4] & 126) >> 1) == 39) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    case 1:
                                        if ((bArr2[4] & 31) == 6) {
                                            z10 = true;
                                        } else {
                                            z10 = false;
                                        }
                                        break;
                                    case 2:
                                        if (((bArr2[5] & 248) >> 3) == 23) {
                                            z10 = true;
                                            break;
                                        }
                                    default:
                                        z10 = false;
                                        break;
                                }
                            } else {
                                z10 = false;
                            }
                            this.f77656G = z10;
                            interfaceC8183M3.mo7219b(i15, c0497k8);
                            this.f77653D += i15;
                            if (i15 > 0 && !this.f77655F && C0779g.m1413d(bArr2, i15, c25739r2)) {
                                this.f77655F = true;
                            }
                            c23277l2 = c23277l;
                        } else {
                            c23277l = c23277l2;
                        }
                        int iM1414e = C0779g.m1414e(c25739r2);
                        i14 = i48;
                        i15 = i48 + iM1414e <= this.f77652C - this.f77653D ? iM1414e : 0;
                        ((C8196j) interfaceC8201o2).readFully(bArr2, i46, i14 + i15, false);
                        c0497k8.m883N(0);
                        iM894m = c0497k8.m894m();
                        if (iM894m >= 0) {
                            throw C25701B.m32071a(null, "Invalid NAL length");
                        }
                        this.f77654E = iM894m - i15;
                        C0497K c0497k10 = this.f77668e;
                        c0497k10.m883N(0);
                        interfaceC8183M3.mo7219b(4, c0497k10);
                        this.f77653D += 4;
                        this.f77652C += i46;
                        if (this.f77659J.length <= 0) {
                            z10 = false;
                        } else {
                            z10 = false;
                        }
                        this.f77656G = z10;
                        interfaceC8183M3.mo7219b(i15, c0497k8);
                        this.f77653D += i15;
                        if (i15 > 0) {
                            this.f77655F = true;
                        }
                        c23277l2 = c23277l;
                    } else {
                        C23277l c23277l3 = c23277l2;
                        if (this.f77656G) {
                            C0497K c0497k11 = this.f77670g;
                            c0497k11.m880K(i47);
                            str2 = str3;
                            ((C8196j) interfaceC8201o2).readFully(c0497k11.f1631a, 0, this.f77654E, false);
                            interfaceC8183M3.mo7219b(this.f77654E, c0497k11);
                            iMo7218a = this.f77654E;
                            int iM1422m = C0779g.m1422m(c0497k11.f1631a, c0497k11.f1633c);
                            c0497k11.m883N(0);
                            c0497k11.m882M(iM1422m);
                            int i49 = c25739r2.f88849q;
                            if (i49 == -1) {
                                if (c0782j.f2651e != 0) {
                                    c0782j.m1436c(0);
                                }
                            } else if (c0782j.f2651e != i49) {
                                c0782j.m1436c(i49);
                            }
                            c0782j.m1434a(jM929a2, c0497k11);
                            if ((bVar.m29575a() & 4) != 0) {
                                c0782j.m1435b(0);
                            }
                        } else {
                            str2 = str3;
                            iMo7218a = interfaceC8183M3.mo7218a(interfaceC8201o2, i47, false);
                        }
                        this.f77653D += iMo7218a;
                        this.f77654E -= iMo7218a;
                        c23277l2 = c23277l3;
                        str3 = str2;
                    }
                    arrayDeque = arrayDeque;
                    c0506u = c0506u;
                } else {
                    arrayDeque2 = arrayDeque;
                    c0506u2 = c0506u;
                }
            }
        }
        int iM29575a = bVar.m29575a();
        if (!this.f77655F) {
            iM29575a |= 67108864;
        }
        int i50 = iM29575a;
        C23278m c23278mM29576b2 = bVar.m29576b();
        long j26 = jM929a2;
        interfaceC8183M3.mo5384e(j26, i50, this.f77652C, 0, c23278mM29576b2 != null ? c23278mM29576b2.f77776c : null);
        while (!arrayDeque2.isEmpty()) {
            a aVarRemoveFirst = arrayDeque2.removeFirst();
            this.f77687x -= aVarRemoveFirst.f77692c;
            boolean z13 = aVarRemoveFirst.f77691b;
            long jM929a3 = aVarRemoveFirst.f77690a;
            if (z13) {
                jM929a3 += j26;
            }
            C0506U c0506u3 = c0506u2;
            if (c0506u2 != null) {
                jM929a3 = c0506u3.m929a(jM929a3);
            }
            long j27 = jM929a3;
            for (InterfaceC8183M interfaceC8183M4 : this.f77658I) {
                interfaceC8183M4.mo5384e(j27, 1, aVarRemoveFirst.f77692c, this.f77687x, null);
            }
            c0506u2 = c0506u3;
        }
        if (!bVar.m29577c()) {
            this.f77651B = null;
        }
        this.f77681r = 3;
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: e */
    public final List mo10740e() {
        return this.f77680q;
    }

    /* JADX INFO: renamed from: f */
    public final void m29573f() {
        this.f77681r = 0;
        this.f77684u = 0;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0389  */
    /* JADX INFO: renamed from: j */
    public final void m29574j(long j10) throws C25701B {
        C25747z c25747z;
        C23268c c23268c;
        String str;
        int i10;
        long j11;
        C23268c c23268c2;
        int i11;
        int i12;
        ArrayList arrayList;
        int i13;
        int i14;
        ArrayList arrayList2;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        byte[] bArr;
        int i20;
        boolean z10;
        int i21;
        boolean z11;
        long[] jArr;
        while (true) {
            ArrayDeque<AbstractC0776d.a> arrayDeque = this.f77676m;
            if (arrayDeque.isEmpty() || arrayDeque.peek().f2547b != j10) {
                break;
            }
            AbstractC0776d.a aVarPop = arrayDeque.pop();
            int i22 = aVarPop.f2546a;
            SparseArray<b> sparseArray = this.f77667d;
            ArrayList arrayList3 = aVarPop.f2548c;
            int i23 = this.f77665b;
            int i24 = 12;
            int i25 = 2;
            int i26 = 16;
            if (i22 == 1836019574) {
                C25737p c25737pM29570g = m29570g(arrayList3);
                AbstractC0776d.a aVarM1408b = aVarPop.m1408b(Atom.TYPE_mvex);
                aVarM1408b.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList4 = aVarM1408b.f2548c;
                int size = arrayList4.size();
                int i27 = 0;
                long jM872C = C16311C.TIME_UNSET;
                while (i27 < size) {
                    AbstractC0776d.b bVar = (AbstractC0776d.b) arrayList4.get(i27);
                    int i28 = bVar.f2546a;
                    C0497K c0497k = bVar.f2550b;
                    if (i28 == 1953654136) {
                        c0497k.m883N(i24);
                        i12 = i27;
                        Pair pairCreate = Pair.create(Integer.valueOf(c0497k.m894m()), new C23268c(c0497k.m894m() - 1, c0497k.m894m(), c0497k.m894m(), c0497k.m894m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (C23268c) pairCreate.second);
                    } else {
                        i12 = i27;
                        if (i28 == 1835362404) {
                            c0497k.m883N(8);
                            jM872C = C23267b.m29561e(c0497k.m894m()) == 0 ? c0497k.m872C() : c0497k.m876G();
                        }
                    }
                    i27 = i12 + 1;
                    i24 = 12;
                }
                int i29 = 0;
                AbstractC0776d.a aVarM1408b2 = aVarPop.m1408b(Atom.TYPE_meta);
                C25747z c25747zM29562f = aVarM1408b2 != null ? C23267b.m29562f(aVarM1408b2) : null;
                C8212z c8212z = new C8212z();
                AbstractC0776d.b bVarM1409c = aVarPop.m1409c(Atom.TYPE_udta);
                if (bVarM1409c != null) {
                    C25747z c25747zM29566j = C23267b.m29566j(bVarM1409c);
                    c8212z.m10751b(c25747zM29566j);
                    c25747z = c25747zM29566j;
                } else {
                    c25747z = null;
                }
                AbstractC0776d.b bVarM1409c2 = aVarPop.m1409c(Atom.TYPE_mvhd);
                bVarM1409c2.getClass();
                C25747z c25747z2 = new C25747z(C23267b.m29563g(bVarM1409c2.f2550b));
                ArrayList arrayListM29565i = C23267b.m29565i(aVarPop, c8212z, jM872C, c25737pM29570g, (i23 & 16) != 0, false, new C0476b(this, 9), false);
                int size2 = arrayListM29565i.size();
                if (sparseArray.size() == 0) {
                    String strM6266j = C4130u0.m6266j(arrayListM29565i);
                    int i30 = 0;
                    while (i30 < size2) {
                        C23280o c23280o = (C23280o) arrayListM29565i.get(i30);
                        C23277l c23277l = c23280o.f77796a;
                        int i31 = c23277l.f77763b;
                        C25739r c25739r = c23277l.f77768g;
                        if (i31 == 3 && MimeTypes.APPLICATION_MP4CEA608.equals(c25739r.f88847o) && this.f77660K.length > 0) {
                            int i32 = i29;
                            while (true) {
                                List<C25739r> list = this.f77666c;
                                str = strM6266j;
                                if (i32 >= list.size()) {
                                    i10 = this.f77660K[i29];
                                    break;
                                } else if (Objects.equals(list.get(i32).f88836d, c25739r.f88836d)) {
                                    i10 = this.f77660K[i32];
                                    break;
                                } else {
                                    i32++;
                                    strM6266j = str;
                                }
                            }
                        } else {
                            str = strM6266j;
                            i10 = i30;
                        }
                        InterfaceC8202p interfaceC8202p = this.f77657H;
                        int i33 = c23277l.f77763b;
                        InterfaceC8183M interfaceC8183MTrack = interfaceC8202p.track(i10, i33);
                        ArrayList arrayList5 = arrayListM29565i;
                        int i34 = size2;
                        long j12 = c23277l.f77766e;
                        interfaceC8183MTrack.mo10697g(j12);
                        int i35 = i30;
                        C25739r.a aVarM32155a = c25739r.m32155a();
                        aVarM32155a.f88892m = C25700A.m32069n(str);
                        if (i33 == 1) {
                            int i36 = c8212z.f28538a;
                            j11 = j12;
                            if (i36 != -1 && (i11 = c8212z.f28539b) != -1) {
                                aVarM32155a.f88867I = i36;
                                aVarM32155a.f88868J = i11;
                            }
                        } else {
                            j11 = j12;
                        }
                        C23271f.m29585f(i33, c25747zM29562f, aVarM32155a, c25739r.f88844l, c25747z, c25747z2);
                        int size3 = sparseArray2.size();
                        int i37 = c23277l.f77762a;
                        if (size3 == 1) {
                            c23268c2 = (C23268c) sparseArray2.valueAt(i29);
                        } else {
                            c23268c2 = (C23268c) sparseArray2.get(i37);
                            c23268c2.getClass();
                        }
                        sparseArray.put(i37, new b(interfaceC8183MTrack, c23280o, c23268c2, new C25739r(aVarM32155a)));
                        this.f77689z = Math.max(this.f77689z, j11);
                        i30 = i35 + 1;
                        strM6266j = str;
                        size2 = i34;
                        arrayListM29565i = arrayList5;
                        i29 = 0;
                    }
                    this.f77657H.endTracks();
                } else {
                    ArrayList arrayList6 = arrayListM29565i;
                    C1255m.m2211y(sparseArray.size() == size2);
                    int i38 = 0;
                    while (i38 < size2) {
                        ArrayList arrayList7 = arrayList6;
                        C23280o c23280o2 = (C23280o) arrayList7.get(i38);
                        C23277l c23277l2 = c23280o2.f77796a;
                        b bVar2 = sparseArray.get(c23277l2.f77762a);
                        if (sparseArray2.size() == 1) {
                            c23268c = (C23268c) sparseArray2.valueAt(0);
                        } else {
                            c23268c = (C23268c) sparseArray2.get(c23277l2.f77762a);
                            c23268c.getClass();
                        }
                        bVar2.f77696d = c23280o2;
                        bVar2.f77697e = c23268c;
                        bVar2.f77693a.mo5385f(bVar2.f77702j);
                        bVar2.m29579e();
                        i38++;
                        arrayList6 = arrayList7;
                    }
                }
            } else {
                int i39 = 4;
                if (i22 == 1836019558) {
                    ArrayList arrayList8 = aVarPop.f2549d;
                    int size4 = arrayList8.size();
                    int i40 = 0;
                    while (i40 < size4) {
                        AbstractC0776d.a aVar = (AbstractC0776d.a) arrayList8.get(i40);
                        if (aVar.f2546a == 1953653094) {
                            AbstractC0776d.b bVarM1409c3 = aVar.m1409c(Atom.TYPE_tfhd);
                            bVarM1409c3.getClass();
                            C0497K c0497k2 = bVarM1409c3.f2550b;
                            c0497k2.m883N(8);
                            int iM894m = c0497k2.m894m();
                            byte[] bArr2 = C23267b.f77611a;
                            b bVar3 = sparseArray.get(c0497k2.m894m());
                            if (bVar3 == null) {
                                bVar3 = null;
                            } else {
                                int i41 = iM894m & 1;
                                C23279n c23279n = bVar3.f77694b;
                                if (i41 != 0) {
                                    long jM876G = c0497k2.m876G();
                                    c23279n.f77780b = jM876G;
                                    c23279n.f77781c = jM876G;
                                }
                                C23268c c23268c3 = bVar3.f77697e;
                                c23279n.f77779a = new C23268c((iM894m & 2) != 0 ? c0497k2.m894m() - 1 : c23268c3.f77644a, (iM894m & 8) != 0 ? c0497k2.m894m() : c23268c3.f77645b, (iM894m & 16) != 0 ? c0497k2.m894m() : c23268c3.f77646c, (iM894m & 32) != 0 ? c0497k2.m894m() : c23268c3.f77647d);
                            }
                            if (bVar3 == null) {
                                arrayList = arrayList8;
                                i13 = size4;
                                i14 = i40;
                                arrayList2 = arrayList3;
                                i15 = i23;
                                i16 = i26;
                                i17 = i39;
                            } else {
                                C23279n c23279n2 = bVar3.f77694b;
                                long j13 = c23279n2.f77794p;
                                boolean z12 = c23279n2.f77795q;
                                bVar3.m29579e();
                                bVar3.f77705m = true;
                                AbstractC0776d.b bVarM1409c4 = aVar.m1409c(Atom.TYPE_tfdt);
                                if (bVarM1409c4 == null || (i23 & 2) != 0) {
                                    c23279n2.f77794p = j13;
                                    c23279n2.f77795q = z12;
                                } else {
                                    C0497K c0497k3 = bVarM1409c4.f2550b;
                                    c0497k3.m883N(8);
                                    c23279n2.f77794p = C23267b.m29561e(c0497k3.m894m()) == 1 ? c0497k3.m876G() : c0497k3.m872C();
                                    c23279n2.f77795q = true;
                                }
                                ArrayList arrayList9 = aVar.f2548c;
                                int size5 = arrayList9.size();
                                int i42 = 0;
                                int i43 = 0;
                                int i44 = 0;
                                while (true) {
                                    i18 = Atom.TYPE_trun;
                                    if (i42 >= size5) {
                                        break;
                                    }
                                    ArrayList arrayList10 = arrayList8;
                                    AbstractC0776d.b bVar4 = (AbstractC0776d.b) arrayList9.get(i42);
                                    int i45 = size4;
                                    if (bVar4.f2546a == 1953658222) {
                                        C0497K c0497k4 = bVar4.f2550b;
                                        c0497k4.m883N(12);
                                        int iM874E = c0497k4.m874E();
                                        if (iM874E > 0) {
                                            i44 += iM874E;
                                            i43++;
                                        }
                                    }
                                    i42++;
                                    size4 = i45;
                                    arrayList8 = arrayList10;
                                }
                                arrayList = arrayList8;
                                i13 = size4;
                                bVar3.f77700h = 0;
                                bVar3.f77699g = 0;
                                bVar3.f77698f = 0;
                                c23279n2.f77782d = i43;
                                c23279n2.f77783e = i44;
                                if (c23279n2.f77785g.length < i43) {
                                    c23279n2.f77784f = new long[i43];
                                    c23279n2.f77785g = new int[i43];
                                }
                                if (c23279n2.f77786h.length < i44) {
                                    int i46 = (i44 * 125) / 100;
                                    c23279n2.f77786h = new int[i46];
                                    c23279n2.f77787i = new long[i46];
                                    c23279n2.f77788j = new boolean[i46];
                                    c23279n2.f77790l = new boolean[i46];
                                }
                                int i47 = 0;
                                int i48 = 0;
                                int i49 = 0;
                                while (i47 < size5) {
                                    long j14 = 0;
                                    AbstractC0776d.b bVar5 = (AbstractC0776d.b) arrayList9.get(i47);
                                    if (bVar5.f2546a == i18) {
                                        int i50 = i48 + 1;
                                        C0497K c0497k5 = bVar5.f2550b;
                                        c0497k5.m883N(8);
                                        int iM894m2 = c0497k5.m894m();
                                        byte[] bArr3 = C23267b.f77611a;
                                        C23280o c23280o3 = bVar3.f77696d;
                                        int i51 = i48;
                                        C23268c c23268c4 = c23279n2.f77779a;
                                        int i52 = C0519d0.f1713a;
                                        c23279n2.f77785g[i51] = c0497k5.m874E();
                                        long[] jArr2 = c23279n2.f77784f;
                                        int i53 = i49;
                                        long j15 = c23279n2.f77780b;
                                        jArr2[i51] = j15;
                                        if ((iM894m2 & 1) != 0) {
                                            jArr2[i51] = j15 + ((long) c0497k5.m894m());
                                        }
                                        boolean z13 = (iM894m2 & 4) != 0;
                                        int iM894m3 = c23268c4.f77647d;
                                        if (z13) {
                                            iM894m3 = c0497k5.m894m();
                                        }
                                        boolean z14 = (iM894m2 & 256) != 0;
                                        boolean z15 = z13;
                                        boolean z16 = (iM894m2 & 512) != 0;
                                        boolean z17 = (iM894m2 & 1024) != 0;
                                        boolean z18 = (iM894m2 & C16311C.ROLE_FLAG_ENHANCED_DIALOG_INTELLIGIBILITY) != 0;
                                        C23277l c23277l3 = c23280o3.f77796a;
                                        boolean z19 = z17;
                                        long[] jArr3 = c23277l3.f77770i;
                                        int i54 = iM894m3;
                                        if (jArr3 == null || jArr3.length != 1 || (jArr = c23277l3.f77771j) == null) {
                                            z11 = z14;
                                        } else {
                                            long j16 = jArr3[0];
                                            if (j16 == 0) {
                                                z11 = z14;
                                            } else {
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                z11 = z14;
                                                if (C0519d0.m977V(j16, 1000000L, c23277l3.f77765d, roundingMode) + C0519d0.m977V(jArr[0], 1000000L, c23277l3.f77764c, roundingMode) >= c23277l3.f77766e) {
                                                }
                                            }
                                            j14 = jArr[0];
                                        }
                                        int[] iArr = c23279n2.f77786h;
                                        long[] jArr4 = c23279n2.f77787i;
                                        boolean[] zArr = c23279n2.f77788j;
                                        boolean z20 = c23277l3.f77763b == i25 && (i23 & 1) != 0;
                                        int i55 = i53 + c23279n2.f77785g[i51];
                                        long j17 = c23279n2.f77794p;
                                        int i56 = i53;
                                        while (i56 < i55) {
                                            int iM894m4 = z11 ? c0497k5.m894m() : c23268c4.f77645b;
                                            int i57 = i55;
                                            if (iM894m4 < 0) {
                                                throw C25701B.m32071a(null, "Unexpected negative value: " + iM894m4);
                                            }
                                            int iM894m5 = z16 ? c0497k5.m894m() : c23268c4.f77646c;
                                            if (iM894m5 < 0) {
                                                throw C25701B.m32071a(null, "Unexpected negative value: " + iM894m5);
                                            }
                                            int iM894m6 = z19 ? c0497k5.m894m() : (i56 == 0 && z15) ? i54 : c23268c4.f77647d;
                                            int i58 = i23;
                                            boolean z21 = z18;
                                            long jM977V = C0519d0.m977V((((long) (z18 ? c0497k5.m894m() : 0)) + j17) - j14, 1000000L, c23277l3.f77764c, RoundingMode.DOWN);
                                            jArr4[i56] = jM977V;
                                            if (!c23279n2.f77795q) {
                                                jArr4[i56] = jM977V + bVar3.f77696d.f77804i;
                                            }
                                            iArr[i56] = iM894m5;
                                            zArr[i56] = ((iM894m6 >> 16) & 1) == 0 && (!z20 || i56 == 0);
                                            j17 += (long) iM894m4;
                                            i56++;
                                            i55 = i57;
                                            z20 = z20;
                                            zArr = zArr;
                                            c23268c4 = c23268c4;
                                            i23 = i58;
                                            z18 = z21;
                                        }
                                        i21 = i23;
                                        c23279n2.f77794p = j17;
                                        i49 = i55;
                                        i48 = i50;
                                    } else {
                                        i21 = i23;
                                    }
                                    i47++;
                                    i40 = i40;
                                    size5 = size5;
                                    arrayList3 = arrayList3;
                                    i23 = i21;
                                    i18 = Atom.TYPE_trun;
                                    i25 = 2;
                                }
                                i14 = i40;
                                arrayList2 = arrayList3;
                                i15 = i23;
                                C23280o c23280o4 = bVar3.f77696d;
                                C23268c c23268c5 = c23279n2.f77779a;
                                c23268c5.getClass();
                                C23278m c23278m = c23280o4.f77796a.f77773l[c23268c5.f77644a];
                                AbstractC0776d.b bVarM1409c5 = aVar.m1409c(Atom.TYPE_saiz);
                                if (bVarM1409c5 != null) {
                                    c23278m.getClass();
                                    C0497K c0497k6 = bVarM1409c5.f2550b;
                                    c0497k6.m883N(8);
                                    int iM894m7 = c0497k6.m894m();
                                    byte[] bArr4 = C23267b.f77611a;
                                    if ((iM894m7 & 1) == 1) {
                                        c0497k6.m884O(8);
                                    }
                                    int iM870A = c0497k6.m870A();
                                    int iM874E2 = c0497k6.m874E();
                                    if (iM874E2 > c23279n2.f77783e) {
                                        StringBuilder sbM3981c = C2495e.m3981c(iM874E2, "Saiz sample count ", " is greater than fragment sample count");
                                        sbM3981c.append(c23279n2.f77783e);
                                        throw C25701B.m32071a(null, sbM3981c.toString());
                                    }
                                    int i59 = c23278m.f77777d;
                                    if (iM870A == 0) {
                                        boolean[] zArr2 = c23279n2.f77790l;
                                        i20 = 0;
                                        for (int i60 = 0; i60 < iM874E2; i60++) {
                                            int iM870A2 = c0497k6.m870A();
                                            i20 += iM870A2;
                                            zArr2[i60] = iM870A2 > i59;
                                        }
                                        z10 = false;
                                    } else {
                                        boolean z22 = iM870A > i59;
                                        i20 = iM870A * iM874E2;
                                        z10 = false;
                                        Arrays.fill(c23279n2.f77790l, 0, iM874E2, z22);
                                    }
                                    Arrays.fill(c23279n2.f77790l, iM874E2, c23279n2.f77783e, z10);
                                    if (i20 > 0) {
                                        c23279n2.f77792n.m880K(i20);
                                        c23279n2.f77789k = true;
                                        c23279n2.f77793o = true;
                                    }
                                }
                                AbstractC0776d.b bVarM1409c6 = aVar.m1409c(Atom.TYPE_saio);
                                if (bVarM1409c6 != null) {
                                    C0497K c0497k7 = bVarM1409c6.f2550b;
                                    c0497k7.m883N(8);
                                    int iM894m8 = c0497k7.m894m();
                                    byte[] bArr5 = C23267b.f77611a;
                                    if ((iM894m8 & 1) == 1) {
                                        c0497k7.m884O(8);
                                    }
                                    int iM874E3 = c0497k7.m874E();
                                    if (iM874E3 != 1) {
                                        throw C25701B.m32071a(null, "Unexpected saio entry count: " + iM874E3);
                                    }
                                    c23279n2.f77781c += C23267b.m29561e(iM894m8) == 0 ? c0497k7.m872C() : c0497k7.m876G();
                                }
                                AbstractC0776d.b bVarM1409c7 = aVar.m1409c(Atom.TYPE_senc);
                                if (bVarM1409c7 != null) {
                                    m29571h(bVarM1409c7.f2550b, 0, c23279n2);
                                }
                                String str2 = c23278m != null ? c23278m.f77775b : null;
                                C0497K c0497k8 = null;
                                C0497K c0497k9 = null;
                                for (int i61 = 0; i61 < arrayList9.size(); i61++) {
                                    AbstractC0776d.b bVar6 = (AbstractC0776d.b) arrayList9.get(i61);
                                    C0497K c0497k10 = bVar6.f2550b;
                                    int i62 = bVar6.f2546a;
                                    if (i62 == 1935828848) {
                                        c0497k10.m883N(12);
                                        if (c0497k10.m894m() == 1936025959) {
                                            c0497k8 = c0497k10;
                                        }
                                    } else if (i62 == 1936158820) {
                                        c0497k10.m883N(12);
                                        if (c0497k10.m894m() == 1936025959) {
                                            c0497k9 = c0497k10;
                                        }
                                    }
                                }
                                if (c0497k8 == null || c0497k9 == null) {
                                    i17 = i39;
                                    i25 = 2;
                                } else {
                                    c0497k8.m883N(8);
                                    int iM29561e = C23267b.m29561e(c0497k8.m894m());
                                    i17 = i39;
                                    c0497k8.m884O(i17);
                                    if (iM29561e == 1) {
                                        c0497k8.m884O(i17);
                                    }
                                    if (c0497k8.m894m() != 1) {
                                        throw C25701B.m32073c("Entry count in sbgp != 1 (unsupported).");
                                    }
                                    c0497k9.m883N(8);
                                    int iM29561e2 = C23267b.m29561e(c0497k9.m894m());
                                    c0497k9.m884O(i17);
                                    if (iM29561e2 != 1) {
                                        i19 = 2;
                                        if (iM29561e2 >= 2) {
                                            c0497k9.m884O(i17);
                                        }
                                    } else {
                                        if (c0497k9.m872C() == 0) {
                                            throw C25701B.m32073c("Variable length description in sgpd found (unsupported)");
                                        }
                                        i19 = 2;
                                    }
                                    if (c0497k9.m872C() != 1) {
                                        throw C25701B.m32073c("Entry count in sgpd != 1 (unsupported).");
                                    }
                                    c0497k9.m884O(1);
                                    int iM870A3 = c0497k9.m870A();
                                    int i63 = (iM870A3 & 240) >> 4;
                                    int i64 = iM870A3 & 15;
                                    i25 = i19;
                                    boolean z23 = c0497k9.m870A() == 1;
                                    if (z23) {
                                        int iM870A4 = c0497k9.m870A();
                                        int i65 = i26;
                                        byte[] bArr6 = new byte[i65];
                                        c0497k9.m892k(bArr6, 0, i65);
                                        if (iM870A4 == 0) {
                                            int iM870A5 = c0497k9.m870A();
                                            byte[] bArr7 = new byte[iM870A5];
                                            c0497k9.m892k(bArr7, 0, iM870A5);
                                            bArr = bArr7;
                                        } else {
                                            bArr = null;
                                        }
                                        c23279n2.f77789k = true;
                                        c23279n2.f77791m = new C23278m(z23, str2, iM870A4, bArr6, i63, i64, bArr);
                                    }
                                }
                                int size6 = arrayList9.size();
                                for (int i66 = 0; i66 < size6; i66++) {
                                    AbstractC0776d.b bVar7 = (AbstractC0776d.b) arrayList9.get(i66);
                                    if (bVar7.f2546a == 1970628964) {
                                        C0497K c0497k11 = bVar7.f2550b;
                                        c0497k11.m883N(8);
                                        byte[] bArr8 = this.f77671h;
                                        c0497k11.m892k(bArr8, 0, 16);
                                        if (Arrays.equals(bArr8, f77648O)) {
                                            m29571h(c0497k11, 16, c23279n2);
                                        }
                                    }
                                }
                                i16 = 16;
                            }
                        } else {
                            arrayList = arrayList8;
                            i13 = size4;
                            i14 = i40;
                            arrayList2 = arrayList3;
                            i15 = i23;
                            i16 = i26;
                            i17 = i39;
                        }
                        i40 = i14 + 1;
                        i26 = i16;
                        i39 = i17;
                        size4 = i13;
                        arrayList8 = arrayList;
                        arrayList3 = arrayList2;
                        i23 = i15;
                    }
                    C25737p c25737pM29570g2 = m29570g(arrayList3);
                    if (c25737pM29570g2 != null) {
                        int size7 = sparseArray.size();
                        for (int i67 = 0; i67 < size7; i67++) {
                            b bVarValueAt = sparseArray.valueAt(i67);
                            C23280o c23280o5 = bVarValueAt.f77696d;
                            C23268c c23268c6 = bVarValueAt.f77694b.f77779a;
                            int i68 = C0519d0.f1713a;
                            C23278m c23278m2 = c23280o5.f77796a.f77773l[c23268c6.f77644a];
                            C25737p c25737pM32146a = c25737pM29570g2.m32146a(c23278m2 != null ? c23278m2.f77775b : null);
                            C25739r.a aVarM32155a2 = bVarValueAt.f77702j.m32155a();
                            aVarM32155a2.f88897r = c25737pM32146a;
                            bVarValueAt.f77693a.mo5385f(new C25739r(aVarM32155a2));
                        }
                    }
                    if (this.f77688y != C16311C.TIME_UNSET) {
                        int size8 = sparseArray.size();
                        for (int i69 = 0; i69 < size8; i69++) {
                            b bVarValueAt2 = sparseArray.valueAt(i69);
                            long j18 = this.f77688y;
                            int i70 = bVarValueAt2.f77698f;
                            while (true) {
                                C23279n c23279n3 = bVarValueAt2.f77694b;
                                if (i70 >= c23279n3.f77783e || c23279n3.f77787i[i70] > j18) {
                                    break;
                                }
                                if (c23279n3.f77788j[i70]) {
                                    bVarValueAt2.f77701i = i70;
                                }
                                i70++;
                            }
                        }
                        this.f77688y = C16311C.TIME_UNSET;
                    }
                } else if (!arrayDeque.isEmpty()) {
                    arrayDeque.peek().f2549d.add(aVarPop);
                }
            }
        }
        m29573f();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        SparseArray<b> sparseArray = this.f77667d;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).m29579e();
        }
        this.f77677n.clear();
        this.f77687x = 0;
        this.f77678o.f2650d.clear();
        this.f77688y = j11;
        this.f77676m.clear();
        m29573f();
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
