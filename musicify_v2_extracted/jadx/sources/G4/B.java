package G4;

import C3.U;
import Z3.AbstractC2797e;
import Z3.C2802j;
import Z3.InterfaceC2806n;
import Z3.InterfaceC2807o;
import Z3.InterfaceC2808p;
import android.util.SparseArray;
import com.apple.android.music.remoteclient.generated.ContentItemMetadataProtobuf;
import java.io.IOException;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC2806n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f4638e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f4639f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4640g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4641h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public y f4642i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC2808p f4643j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4644k;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f4634a = new U(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3.K f4636c = new C3.K(4096);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f4635b = new SparseArray<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f4637d = new z();

    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final InterfaceC1144l f4645a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final U f4646b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C3.I f4647c = new C3.I(new byte[64], 64);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f4648d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public boolean f4649e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f4650f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f4651g;

        public a(InterfaceC1144l interfaceC1144l, U u9) {
            this.f4645a = interfaceC1144l;
            this.f4646b = u9;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void a(InterfaceC2808p interfaceC2808p) {
        this.f4643j = interfaceC2808p;
    }

    @Override // Z3.InterfaceC2806n
    public final boolean b(InterfaceC2807o interfaceC2807o) throws IOException {
        byte[] bArr = new byte[14];
        C2802j c2802j = (C2802j) interfaceC2807o;
        c2802j.peekFully(bArr, 0, 14, false);
        if (442 == (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) && (bArr[4] & 196) == 68 && (bArr[6] & 4) == 4 && (bArr[8] & 4) == 4 && (bArr[9] & 1) == 1 && (bArr[12] & 3) == 3) {
            c2802j.c(bArr[13] & 7, false);
            c2802j.peekFully(bArr, 0, 3, false);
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
    @Override // Z3.InterfaceC2806n
    public final int c(InterfaceC2807o interfaceC2807o, Z3.E e10) throws IOException {
        ?? r10;
        C3.K k10;
        InterfaceC1144l c1145m;
        this.f4643j.getClass();
        long j10 = ((C2802j) interfaceC2807o).f28091c;
        long j11 = com.google.android.exoplayer2.C.TIME_UNSET;
        z zVar = this.f4637d;
        if (j10 != -1 && !zVar.f5010c) {
            boolean z10 = zVar.f5012e;
            C3.K k11 = zVar.f5009b;
            if (!z10) {
                C2802j c2802j = (C2802j) interfaceC2807o;
                long j12 = c2802j.f28091c;
                int iMin = (int) Math.min(20000L, j12);
                long j13 = j12 - ((long) iMin);
                if (c2802j.f28092d != j13) {
                    e10.f27974a = j13;
                    return 1;
                }
                k11.K(iMin);
                c2802j.f28094f = 0;
                c2802j.peekFully(k11.f1638a, 0, iMin, false);
                int i10 = k11.f1639b;
                for (int i11 = k11.f1640c - 4; i11 >= i10; i11--) {
                    if (z.b(k11.f1638a, i11) == 442) {
                        k11.N(i11 + 4);
                        long jC = z.c(k11);
                        if (jC != com.google.android.exoplayer2.C.TIME_UNSET) {
                            j11 = jC;
                            break;
                        }
                    }
                }
                zVar.f5014g = j11;
                zVar.f5012e = true;
                return 0;
            }
            if (zVar.f5014g == com.google.android.exoplayer2.C.TIME_UNSET) {
                zVar.a((C2802j) interfaceC2807o);
                return 0;
            }
            if (zVar.f5011d) {
                long j14 = zVar.f5013f;
                if (j14 == com.google.android.exoplayer2.C.TIME_UNSET) {
                    zVar.a((C2802j) interfaceC2807o);
                    return 0;
                }
                U u9 = zVar.f5008a;
                zVar.f5015h = u9.c(zVar.f5014g) - u9.b(j14);
                zVar.a((C2802j) interfaceC2807o);
                return 0;
            }
            C2802j c2802j2 = (C2802j) interfaceC2807o;
            int iMin2 = (int) Math.min(20000L, c2802j2.f28091c);
            long j15 = 0;
            if (c2802j2.f28092d != j15) {
                e10.f27974a = j15;
                return 1;
            }
            k11.K(iMin2);
            c2802j2.f28094f = 0;
            c2802j2.peekFully(k11.f1638a, 0, iMin2, false);
            int i12 = k11.f1640c;
            for (int i13 = k11.f1639b; i13 < i12 - 3; i13++) {
                if (z.b(k11.f1638a, i13) == 442) {
                    k11.N(i13 + 4);
                    long jC2 = z.c(k11);
                    if (jC2 != com.google.android.exoplayer2.C.TIME_UNSET) {
                        j11 = jC2;
                        break;
                    }
                }
            }
            zVar.f5013f = j11;
            zVar.f5011d = true;
            return 0;
        }
        if (this.f4644k) {
            r10 = 0;
        } else {
            this.f4644k = true;
            long j16 = zVar.f5015h;
            if (j16 != com.google.android.exoplayer2.C.TIME_UNSET) {
                r10 = 0;
                y yVar = new y(new AbstractC2797e.b(), new y.a(zVar.f5008a), j16, j16 + 1, 0L, j10, 188L, ContentItemMetadataProtobuf.AudioFormatJustification.BandwidthInsufficient_VALUE);
                this.f4642i = yVar;
                this.f4643j.b(yVar.f28052a);
            } else {
                r10 = 0;
                this.f4643j.b(new Z3.F.b(j16));
            }
        }
        y yVar2 = this.f4642i;
        if (yVar2 != null && yVar2.f28054c != null) {
            return yVar2.a((C2802j) interfaceC2807o, e10);
        }
        C2802j c2802j3 = (C2802j) interfaceC2807o;
        c2802j3.f28094f = r10;
        long peekPosition = j10 != -1 ? j10 - c2802j3.getPeekPosition() : -1L;
        if (peekPosition != -1 && peekPosition < 4) {
            return -1;
        }
        C3.K k12 = this.f4636c;
        if (!c2802j3.peekFully(k12.f1638a, r10, 4, true)) {
            return -1;
        }
        k12.N(r10);
        int iM = k12.m();
        if (iM == 441) {
            return -1;
        }
        if (iM == 442) {
            c2802j3.peekFully(k12.f1638a, r10, 10, r10);
            k12.N(9);
            c2802j3.h((k12.A() & 7) + 14, r10);
            return r10;
        }
        if (iM == 443) {
            c2802j3.peekFully(k12.f1638a, r10, 2, r10);
            k12.N(r10);
            c2802j3.h(k12.H() + 6, r10);
            return r10;
        }
        if (((iM & (-256)) >> 8) != 1) {
            c2802j3.h(1, r10);
            return r10;
        }
        int i14 = iM & 255;
        SparseArray<a> sparseArray = this.f4635b;
        a aVar = sparseArray.get(i14);
        if (!this.f4638e) {
            if (aVar == null) {
                if (i14 == 189) {
                    c1145m = new C1134b("video/mp2p");
                    this.f4639f = true;
                    this.f4641h = c2802j3.f28092d;
                } else if ((iM & 224) == 192) {
                    c1145m = new s(null, r10, "video/mp2p");
                    this.f4639f = true;
                    this.f4641h = c2802j3.f28092d;
                } else if ((iM & 240) == 224) {
                    c1145m = new C1145m(null, "video/mp2p");
                    this.f4640g = true;
                    this.f4641h = c2802j3.f28092d;
                } else {
                    c1145m = null;
                }
                if (c1145m != null) {
                    c1145m.d(this.f4643j, new K.c(i14, 256));
                    aVar = new a(c1145m, this.f4634a);
                    sparseArray.put(i14, aVar);
                }
            }
            if (c2802j3.f28092d > ((this.f4639f && this.f4640g) ? this.f4641h + 8192 : 1048576L)) {
                this.f4638e = true;
                this.f4643j.endTracks();
            }
        }
        c2802j3.peekFully(k12.f1638a, r10, 2, r10);
        k12.N(r10);
        int iH = k12.H() + 6;
        if (aVar == null) {
            c2802j3.h(iH, r10);
            return r10;
        }
        k12.K(iH);
        c2802j3.readFully(k12.f1638a, r10, iH, r10);
        k12.N(6);
        C3.I i15 = aVar.f4647c;
        k12.k(i15.f1630a, r10, 3);
        i15.m(r10);
        i15.o(8);
        aVar.f4648d = i15.f();
        aVar.f4649e = i15.f();
        i15.o(6);
        k12.k(i15.f1630a, r10, i15.g(8));
        i15.m(r10);
        aVar.f4651g = 0L;
        if (aVar.f4648d) {
            i15.o(4);
            long jG = ((long) i15.g(3)) << 30;
            i15.o(1);
            long jG2 = jG | ((long) (i15.g(15) << 15));
            i15.o(1);
            long jG3 = jG2 | ((long) i15.g(15));
            i15.o(1);
            boolean z11 = aVar.f4650f;
            U u10 = aVar.f4646b;
            if (!z11 && aVar.f4649e) {
                i15.o(4);
                long jG4 = ((long) i15.g(3)) << 30;
                i15.o(1);
                long jG5 = jG4 | ((long) (i15.g(15) << 15));
                i15.o(1);
                long jG6 = jG5 | ((long) i15.g(15));
                i15.o(1);
                u10.b(jG6);
                aVar.f4650f = true;
            }
            aVar.f4651g = u10.b(jG3);
            k10 = k12;
        } else {
            k10 = k12;
        }
        long j17 = aVar.f4651g;
        InterfaceC1144l interfaceC1144l = aVar.f4645a;
        interfaceC1144l.packetStarted(j17, 4);
        interfaceC1144l.b(k10);
        interfaceC1144l.c(false);
        k10.M(k10.f1638a.length);
        return 0;
    }

    @Override // Z3.InterfaceC2806n
    public final void seek(long j10, long j11) {
        long j12;
        U u9 = this.f4634a;
        synchronized (u9) {
            j12 = u9.f1695b;
        }
        boolean z10 = j12 == com.google.android.exoplayer2.C.TIME_UNSET;
        if (!z10) {
            long jD = u9.d();
            z10 = (jD == com.google.android.exoplayer2.C.TIME_UNSET || jD == 0 || jD == j11) ? false : true;
        }
        if (z10) {
            u9.f(j11);
        }
        y yVar = this.f4642i;
        if (yVar != null) {
            yVar.c(j11);
        }
        int i10 = 0;
        while (true) {
            SparseArray<a> sparseArray = this.f4635b;
            if (i10 >= sparseArray.size()) {
                return;
            }
            a aVarValueAt = sparseArray.valueAt(i10);
            aVarValueAt.f4650f = false;
            aVarValueAt.f4645a.seek();
            i10++;
        }
    }

    @Override // Z3.InterfaceC2806n
    public final void release() {
    }
}
