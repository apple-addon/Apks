package R3;

import I3.A0;
import Uf.l0;
import com.apple.android.music.library3.W;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class A implements InterfaceC1870u, InterfaceC1870u.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1870u[] f16480a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean[] f16481b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IdentityHashMap<J, Integer> f16482c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final W f16483d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList<InterfaceC1870u> f16484e = new ArrayList<>();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final HashMap<p509z3.N, p509z3.N> f16485f = new HashMap<>();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public InterfaceC1870u.a f16486g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public T f16487h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public InterfaceC1870u[] f16488j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C1858h f16489k;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends U3.s {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final p509z3.N f16490b;

        public a(U3.q qVar, p509z3.N n10) {
            super(qVar);
            this.f16490b = n10;
        }

        @Override // U3.s
        public final boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f16490b.equals(((a) obj).f16490b);
            }
            return false;
        }

        @Override // U3.s, U3.u
        public final p509z3.r getFormat(int i10) {
            return this.f16490b.f86553d[this.f22042a.getIndexInTrackGroup(i10)];
        }

        @Override // U3.s, U3.q
        public final p509z3.r getSelectedFormat() {
            return this.f16490b.f86553d[this.f22042a.getSelectedIndexInTrackGroup()];
        }

        @Override // U3.s, U3.u
        public final p509z3.N getTrackGroup() {
            return this.f16490b;
        }

        @Override // U3.s
        public final int hashCode() {
            return this.f16490b.hashCode() + (this.f22042a.hashCode() * 31);
        }
    }

    public A(W w, long[] jArr, InterfaceC1870u... interfaceC1870uArr) {
        this.f16483d = w;
        this.f16480a = interfaceC1870uArr;
        w.getClass();
        Uf.E.b bVar = Uf.E.f22670b;
        l0 l0Var = l0.f22820e;
        this.f16489k = new C1858h(l0Var, l0Var);
        this.f16482c = new IdentityHashMap<>();
        this.f16488j = new InterfaceC1870u[0];
        this.f16481b = new boolean[interfaceC1870uArr.length];
        for (int i10 = 0; i10 < interfaceC1870uArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f16481b[i10] = true;
                this.f16480a[i10] = new Q(interfaceC1870uArr[i10], j10);
            }
        }
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        ArrayList<InterfaceC1870u> arrayList = this.f16484e;
        if (arrayList.isEmpty()) {
            return this.f16489k.a(fVar);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).a(fVar);
        }
        return false;
    }

    @Override // R3.InterfaceC1870u.a
    public final void b(InterfaceC1870u interfaceC1870u) {
        ArrayList<InterfaceC1870u> arrayList = this.f16484e;
        arrayList.remove(interfaceC1870u);
        if (arrayList.isEmpty()) {
            InterfaceC1870u[] interfaceC1870uArr = this.f16480a;
            int i10 = 0;
            for (InterfaceC1870u interfaceC1870u2 : interfaceC1870uArr) {
                i10 += interfaceC1870u2.getTrackGroups().f16696a;
            }
            p509z3.N[] nArr = new p509z3.N[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < interfaceC1870uArr.length; i12++) {
                T trackGroups = interfaceC1870uArr[i12].getTrackGroups();
                int i13 = trackGroups.f16696a;
                int i14 = 0;
                while (i14 < i13) {
                    p509z3.N nA = trackGroups.a(i14);
                    int i15 = nA.f86550a;
                    p509z3.r[] rVarArr = new p509z3.r[i15];
                    int i16 = 0;
                    while (i16 < i15) {
                        p509z3.r rVar = nA.f86553d[i16];
                        z3.r.a aVarA = rVar.a();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i12);
                        sb2.append(":");
                        InterfaceC1870u[] interfaceC1870uArr2 = interfaceC1870uArr;
                        String str = rVar.f86902a;
                        if (str == null) {
                            str = "";
                        }
                        sb2.append(str);
                        aVarA.f86947a = sb2.toString();
                        String str2 = rVar.f86913m;
                        if (str2 != null) {
                            aVarA.l = i12 + ":" + str2;
                        }
                        rVarArr[i16] = new p509z3.r(aVarA);
                        i16++;
                        interfaceC1870uArr = interfaceC1870uArr2;
                    }
                    InterfaceC1870u[] interfaceC1870uArr3 = interfaceC1870uArr;
                    p509z3.N n10 = new p509z3.N(i12 + ":" + nA.f86551b, rVarArr);
                    this.f16485f.put(n10, nA);
                    nArr[i11] = n10;
                    i14++;
                    i11++;
                    interfaceC1870uArr = interfaceC1870uArr3;
                }
            }
            this.f16487h = new T(nArr);
            InterfaceC1870u.a aVar = this.f16486g;
            aVar.getClass();
            aVar.b(this);
        }
    }

    @Override // R3.K.a
    public final void c(K k10) {
        InterfaceC1870u.a aVar = this.f16486g;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // R3.InterfaceC1870u
    public final void d(InterfaceC1870u.a aVar, long j10) {
        this.f16486g = aVar;
        ArrayList<InterfaceC1870u> arrayList = this.f16484e;
        InterfaceC1870u[] interfaceC1870uArr = this.f16480a;
        Collections.addAll(arrayList, interfaceC1870uArr);
        for (InterfaceC1870u interfaceC1870u : interfaceC1870uArr) {
            interfaceC1870u.d(this, j10);
        }
    }

    @Override // R3.InterfaceC1870u
    public final void discardBuffer(long j10, boolean z10) {
        for (InterfaceC1870u interfaceC1870u : this.f16488j) {
            interfaceC1870u.discardBuffer(j10, z10);
        }
    }

    @Override // R3.InterfaceC1870u
    public final long g(U3.q[] qVarArr, boolean[] zArr, J[] jArr, boolean[] zArr2, long j10) {
        IdentityHashMap<J, Integer> identityHashMap;
        int[] iArr = new int[qVarArr.length];
        int[] iArr2 = new int[qVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = qVarArr.length;
            identityHashMap = this.f16482c;
            if (i11 >= length) {
                break;
            }
            J j11 = jArr[i11];
            Integer num = j11 == null ? null : identityHashMap.get(j11);
            iArr[i11] = num == null ? -1 : num.intValue();
            U3.q qVar = qVarArr[i11];
            if (qVar != null) {
                String str = qVar.getTrackGroup().f86551b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        identityHashMap.clear();
        int length2 = qVarArr.length;
        J[] jArr2 = new J[length2];
        J[] jArr3 = new J[qVarArr.length];
        U3.q[] qVarArr2 = new U3.q[qVarArr.length];
        InterfaceC1870u[] interfaceC1870uArr = this.f16480a;
        ArrayList arrayList = new ArrayList(interfaceC1870uArr.length);
        long j12 = j10;
        int i12 = 0;
        while (i12 < interfaceC1870uArr.length) {
            int i13 = i10;
            while (i13 < qVarArr.length) {
                jArr3[i13] = iArr[i13] == i12 ? jArr[i13] : null;
                if (iArr2[i13] == i12) {
                    U3.q qVar2 = qVarArr[i13];
                    qVar2.getClass();
                    p509z3.N n10 = this.f16485f.get(qVar2.getTrackGroup());
                    n10.getClass();
                    qVarArr2[i13] = new a(qVar2, n10);
                } else {
                    qVarArr2[i13] = null;
                }
                i13++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            InterfaceC1870u[] interfaceC1870uArr2 = interfaceC1870uArr;
            int i14 = i12;
            long jG = interfaceC1870uArr2[i12].g(qVarArr2, zArr, jArr3, zArr2, j12);
            if (i14 == 0) {
                j12 = jG;
            } else if (jG != j12) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < qVarArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    J j13 = jArr3[i15];
                    j13.getClass();
                    jArr2[i15] = jArr3[i15];
                    identityHashMap.put(j13, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr3[i15] == i14) {
                    F3.m.y(jArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(interfaceC1870uArr2[i14]);
            }
            i12 = i14 + 1;
            interfaceC1870uArr = interfaceC1870uArr2;
            iArr = iArr3;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(jArr2, i16, jArr, i16, length2);
        this.f16488j = (InterfaceC1870u[]) arrayList.toArray(new InterfaceC1870u[i16]);
        AbstractList abstractListA = Uf.S.a(new Hd.w(4), arrayList);
        this.f16483d.getClass();
        this.f16489k = new C1858h(arrayList, abstractListA);
        return j12;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        return this.f16489k.getBufferedPositionUs();
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        return this.f16489k.getNextLoadPositionUs();
    }

    @Override // R3.InterfaceC1870u
    public final T getTrackGroups() {
        T t9 = this.f16487h;
        t9.getClass();
        return t9;
    }

    @Override // R3.InterfaceC1870u
    public final long i(long j10, A0 a10) {
        InterfaceC1870u[] interfaceC1870uArr = this.f16488j;
        return (interfaceC1870uArr.length > 0 ? interfaceC1870uArr[0] : this.f16480a[0]).i(j10, a10);
    }

    @Override // R3.K
    public final boolean isLoading() {
        return this.f16489k.isLoading();
    }

    @Override // R3.InterfaceC1870u
    public final void maybeThrowPrepareError() throws IOException {
        for (InterfaceC1870u interfaceC1870u : this.f16480a) {
            interfaceC1870u.maybeThrowPrepareError();
        }
    }

    @Override // R3.InterfaceC1870u
    public final long readDiscontinuity() {
        long j10 = -9223372036854775807L;
        for (InterfaceC1870u interfaceC1870u : this.f16488j) {
            long discontinuity = interfaceC1870u.readDiscontinuity();
            if (discontinuity == com.google.android.exoplayer2.C.TIME_UNSET) {
                if (j10 != com.google.android.exoplayer2.C.TIME_UNSET && interfaceC1870u.seekToUs(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == com.google.android.exoplayer2.C.TIME_UNSET) {
                for (InterfaceC1870u interfaceC1870u2 : this.f16488j) {
                    if (interfaceC1870u2 == interfaceC1870u) {
                        break;
                    }
                    if (interfaceC1870u2.seekToUs(discontinuity) != discontinuity) {
                        throw new IllegalStateException("Unexpected child seekToUs result.");
                    }
                }
                j10 = discontinuity;
            } else if (discontinuity != j10) {
                throw new IllegalStateException("Conflicting discontinuities.");
            }
        }
        return j10;
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        this.f16489k.reevaluateBuffer(j10);
    }

    @Override // R3.InterfaceC1870u
    public final long seekToUs(long j10) {
        long jSeekToUs = this.f16488j[0].seekToUs(j10);
        int i10 = 1;
        while (true) {
            InterfaceC1870u[] interfaceC1870uArr = this.f16488j;
            if (i10 >= interfaceC1870uArr.length) {
                return jSeekToUs;
            }
            if (interfaceC1870uArr[i10].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }
}
