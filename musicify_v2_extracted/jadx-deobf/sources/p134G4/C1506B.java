package p134G4;

import android.util.SparseArray;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import p047C3.C0495I;
import p047C3.C0497K;
import p047C3.C0506U;
import p521Z3.AbstractC8191e;
import p521Z3.C8175E;
import p521Z3.C8196j;
import p521Z3.InterfaceC8176F;
import p521Z3.InterfaceC8200n;
import p521Z3.InterfaceC8201o;
import p521Z3.InterfaceC8202p;

/* JADX INFO: renamed from: G4.B */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1506B implements InterfaceC8200n {

    /* JADX INFO: renamed from: e */
    public boolean f4659e;

    /* JADX INFO: renamed from: f */
    public boolean f4660f;

    /* JADX INFO: renamed from: g */
    public boolean f4661g;

    /* JADX INFO: renamed from: h */
    public long f4662h;

    /* JADX INFO: renamed from: i */
    public C1543y f4663i;

    /* JADX INFO: renamed from: j */
    public InterfaceC8202p f4664j;

    /* JADX INFO: renamed from: k */
    public boolean f4665k;

    /* JADX INFO: renamed from: a */
    public final C0506U f4655a = new C0506U(0);

    /* JADX INFO: renamed from: c */
    public final C0497K f4657c = new C0497K(4096);

    /* JADX INFO: renamed from: b */
    public final SparseArray<a> f4656b = new SparseArray<>();

    /* JADX INFO: renamed from: d */
    public final C1544z f4658d = new C1544z();

    /* JADX INFO: renamed from: G4.B$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC1530l f4666a;

        /* JADX INFO: renamed from: b */
        public final C0506U f4667b;

        /* JADX INFO: renamed from: c */
        public final C0495I f4668c = new C0495I(new byte[64], 64);

        /* JADX INFO: renamed from: d */
        public boolean f4669d;

        /* JADX INFO: renamed from: e */
        public boolean f4670e;

        /* JADX INFO: renamed from: f */
        public boolean f4671f;

        /* JADX INFO: renamed from: g */
        public long f4672g;

        public a(InterfaceC1530l interfaceC1530l, C0506U c0506u) {
            this.f4666a = interfaceC1530l;
            this.f4667b = c0506u;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: a */
    public final void mo2597a(InterfaceC8202p interfaceC8202p) {
        this.f4664j = interfaceC8202p;
    }

    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: b */
    public final boolean mo2598b(InterfaceC8201o interfaceC8201o) throws IOException {
        byte[] bArr = new byte[14];
        C8196j c8196j = (C8196j) interfaceC8201o;
        c8196j.peekFully(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            c8196j.m10725c(bArr[13] & 7, false);
            c8196j.peekFully(bArr, 0, 3, false);
            if (1 == (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p521Z3.InterfaceC8200n
    /* JADX INFO: renamed from: c */
    public final int mo2599c(InterfaceC8201o interfaceC8201o, C8175E c8175e) throws IOException {
        ?? r10;
        C0497K c0497k;
        InterfaceC1530l c1531m;
        this.f4664j.getClass();
        long j10 = ((C8196j) interfaceC8201o).f28488c;
        long j11 = C16311C.TIME_UNSET;
        C1544z c1544z = this.f4658d;
        if (j10 != -1 && !c1544z.f5048c) {
            boolean z10 = c1544z.f5050e;
            C0497K c0497k2 = c1544z.f5047b;
            if (!z10) {
                C8196j c8196j = (C8196j) interfaceC8201o;
                long j12 = c8196j.f28488c;
                int iMin = (int) Math.min(20000L, j12);
                long j13 = j12 - ((long) iMin);
                if (c8196j.f28489d != j13) {
                    c8175e.f28370a = j13;
                    return 1;
                }
                c0497k2.m880K(iMin);
                c8196j.f28491f = 0;
                c8196j.peekFully(c0497k2.f1631a, 0, iMin, false);
                int i10 = c0497k2.f1632b;
                for (int i11 = c0497k2.f1633c - 4; i11 >= i10; i11--) {
                    if (C1544z.m2655b(c0497k2.f1631a, i11) == 442) {
                        c0497k2.m883N(i11 + 4);
                        long jM2656c = C1544z.m2656c(c0497k2);
                        if (jM2656c != C16311C.TIME_UNSET) {
                            j11 = jM2656c;
                            break;
                        }
                    }
                }
                c1544z.f5052g = j11;
                c1544z.f5050e = true;
                return 0;
            }
            if (c1544z.f5052g == C16311C.TIME_UNSET) {
                c1544z.m2657a((C8196j) interfaceC8201o);
                return 0;
            }
            if (c1544z.f5049d) {
                long j14 = c1544z.f5051f;
                if (j14 == C16311C.TIME_UNSET) {
                    c1544z.m2657a((C8196j) interfaceC8201o);
                    return 0;
                }
                C0506U c0506u = c1544z.f5046a;
                c1544z.f5053h = c0506u.m931c(c1544z.f5052g) - c0506u.m930b(j14);
                c1544z.m2657a((C8196j) interfaceC8201o);
                return 0;
            }
            C8196j c8196j2 = (C8196j) interfaceC8201o;
            int iMin2 = (int) Math.min(20000L, c8196j2.f28488c);
            long j15 = 0;
            if (c8196j2.f28489d != j15) {
                c8175e.f28370a = j15;
                return 1;
            }
            c0497k2.m880K(iMin2);
            c8196j2.f28491f = 0;
            c8196j2.peekFully(c0497k2.f1631a, 0, iMin2, false);
            int i12 = c0497k2.f1633c;
            for (int i13 = c0497k2.f1632b; i13 < i12 - 3; i13++) {
                if (C1544z.m2655b(c0497k2.f1631a, i13) == 442) {
                    c0497k2.m883N(i13 + 4);
                    long jM2656c2 = C1544z.m2656c(c0497k2);
                    if (jM2656c2 != C16311C.TIME_UNSET) {
                        j11 = jM2656c2;
                        break;
                    }
                }
            }
            c1544z.f5051f = j11;
            c1544z.f5049d = true;
            return 0;
        }
        if (this.f4665k) {
            r10 = 0;
        } else {
            this.f4665k = true;
            long j16 = c1544z.f5053h;
            if (j16 != C16311C.TIME_UNSET) {
                r10 = 0;
                C1543y c1543y = new C1543y(new AbstractC8191e.b(), new C1543y.a(c1544z.f5046a), j16, j16 + 1, 0L, j10, 188L, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                this.f4663i = c1543y;
                this.f4664j.mo5365b(c1543y.f28449a);
            } else {
                r10 = 0;
                this.f4664j.mo5365b(new InterfaceC8176F.b(j16));
            }
        }
        C1543y c1543y2 = this.f4663i;
        if (c1543y2 != null && c1543y2.f28451c != null) {
            return c1543y2.m10718a((C8196j) interfaceC8201o, c8175e);
        }
        C8196j c8196j3 = (C8196j) interfaceC8201o;
        c8196j3.f28491f = r10;
        long peekPosition = j10 != -1 ? j10 - c8196j3.getPeekPosition() : -1L;
        if (peekPosition != -1 && peekPosition < 4) {
            return -1;
        }
        C0497K c0497k3 = this.f4657c;
        if (!c8196j3.peekFully(c0497k3.f1631a, r10, 4, true)) {
            return -1;
        }
        c0497k3.m883N(r10);
        int iM894m = c0497k3.m894m();
        if (iM894m == 441) {
            return -1;
        }
        if (iM894m == 442) {
            c8196j3.peekFully(c0497k3.f1631a, r10, 10, r10);
            c0497k3.m883N(9);
            c8196j3.m10730h((c0497k3.m870A() & 7) + 14, r10);
            return r10;
        }
        if (iM894m == 443) {
            c8196j3.peekFully(c0497k3.f1631a, r10, 2, r10);
            c0497k3.m883N(r10);
            c8196j3.m10730h(c0497k3.m877H() + 6, r10);
            return r10;
        }
        if (((iM894m & (-256)) >> 8) != 1) {
            c8196j3.m10730h(1, r10);
            return r10;
        }
        int i14 = iM894m & 255;
        SparseArray<a> sparseArray = this.f4656b;
        a aVar = sparseArray.get(i14);
        if (!this.f4659e) {
            if (aVar == null) {
                if (i14 == 189) {
                    c1531m = new C1520b("video/mp2p");
                    this.f4660f = true;
                    this.f4662h = c8196j3.f28489d;
                } else if ((iM894m & 224) == 192) {
                    c1531m = new C1537s(null, r10, "video/mp2p");
                    this.f4660f = true;
                    this.f4662h = c8196j3.f28489d;
                } else if ((iM894m & 240) == 224) {
                    c1531m = new C1531m(null, "video/mp2p");
                    this.f4661g = true;
                    this.f4662h = c8196j3.f28489d;
                } else {
                    c1531m = null;
                }
                if (c1531m != null) {
                    c1531m.mo2623d(this.f4664j, new InterfaceC1515K.c(i14, 256));
                    aVar = new a(c1531m, this.f4655a);
                    sparseArray.put(i14, aVar);
                }
            }
            if (c8196j3.f28489d > ((this.f4660f && this.f4661g) ? this.f4662h + 8192 : 1048576L)) {
                this.f4659e = true;
                this.f4664j.endTracks();
            }
        }
        c8196j3.peekFully(c0497k3.f1631a, r10, 2, r10);
        c0497k3.m883N(r10);
        int iM877H = c0497k3.m877H() + 6;
        if (aVar == null) {
            c8196j3.m10730h(iM877H, r10);
            return r10;
        }
        c0497k3.m880K(iM877H);
        c8196j3.readFully(c0497k3.f1631a, r10, iM877H, r10);
        c0497k3.m883N(6);
        C0495I c0495i = aVar.f4668c;
        c0497k3.m892k(c0495i.f1623a, r10, 3);
        c0495i.m861m(r10);
        c0495i.m863o(8);
        aVar.f4669d = c0495i.m854f();
        aVar.f4670e = c0495i.m854f();
        c0495i.m863o(6);
        c0497k3.m892k(c0495i.f1623a, r10, c0495i.m855g(8));
        c0495i.m861m(r10);
        aVar.f4672g = 0L;
        if (aVar.f4669d) {
            c0495i.m863o(4);
            long jM855g = ((long) c0495i.m855g(3)) << 30;
            c0495i.m863o(1);
            long jM855g2 = jM855g | ((long) (c0495i.m855g(15) << 15));
            c0495i.m863o(1);
            long jM855g3 = jM855g2 | ((long) c0495i.m855g(15));
            c0495i.m863o(1);
            boolean z11 = aVar.f4671f;
            C0506U c0506u2 = aVar.f4667b;
            if (!z11 && aVar.f4670e) {
                c0495i.m863o(4);
                long jM855g4 = ((long) c0495i.m855g(3)) << 30;
                c0495i.m863o(1);
                long jM855g5 = jM855g4 | ((long) (c0495i.m855g(15) << 15));
                c0495i.m863o(1);
                long jM855g6 = jM855g5 | ((long) c0495i.m855g(15));
                c0495i.m863o(1);
                c0506u2.m930b(jM855g6);
                aVar.f4671f = true;
            }
            aVar.f4672g = c0506u2.m930b(jM855g3);
            c0497k = c0497k3;
        } else {
            c0497k = c0497k3;
        }
        long j17 = aVar.f4672g;
        InterfaceC1530l interfaceC1530l = aVar.f4666a;
        interfaceC1530l.packetStarted(j17, 4);
        interfaceC1530l.mo2621b(c0497k);
        interfaceC1530l.mo2622c(false);
        c0497k.m882M(c0497k.f1631a.length);
        return 0;
    }

    @Override // p521Z3.InterfaceC8200n
    public final void seek(long j10, long j11) {
        long j12;
        C0506U c0506u = this.f4655a;
        synchronized (c0506u) {
            j12 = c0506u.f1688b;
        }
        boolean z10 = j12 == C16311C.TIME_UNSET;
        if (!z10) {
            long jM932d = c0506u.m932d();
            z10 = (jM932d == C16311C.TIME_UNSET || jM932d == 0 || jM932d == j11) ? false : true;
        }
        if (z10) {
            c0506u.m934f(j11);
        }
        C1543y c1543y = this.f4663i;
        if (c1543y != null) {
            c1543y.m10719c(j11);
        }
        int i10 = 0;
        while (true) {
            SparseArray<a> sparseArray = this.f4656b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            a aVarValueAt = sparseArray.valueAt(i10);
            aVarValueAt.f4671f = false;
            aVarValueAt.f4666a.seek();
            i10++;
        }
    }

    @Override // p521Z3.InterfaceC8200n
    public final void release() {
    }
}
