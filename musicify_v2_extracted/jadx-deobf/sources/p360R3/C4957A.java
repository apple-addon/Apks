package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.apple.android.music.library3.C12957W;
import com.google.android.exoplayer2.C16311C;
import java.io.IOException;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import p112F3.C1255m;
import p163Hd.C1960w;
import p174I3.C2180A0;
import p422U3.C6602s;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.C6778S;
import p434Uf.C6809l0;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: R3.A */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4957A implements InterfaceC4998u, InterfaceC4998u.a {

    /* JADX INFO: renamed from: a */
    public final InterfaceC4998u[] f16681a;

    /* JADX INFO: renamed from: b */
    public final boolean[] f16682b;

    /* JADX INFO: renamed from: c */
    public final IdentityHashMap<InterfaceC4966J, Integer> f16683c;

    /* JADX INFO: renamed from: d */
    public final C12957W f16684d;

    /* JADX INFO: renamed from: e */
    public final ArrayList<InterfaceC4998u> f16685e = new ArrayList<>();

    /* JADX INFO: renamed from: f */
    public final HashMap<C25713N, C25713N> f16686f = new HashMap<>();

    /* JADX INFO: renamed from: g */
    public InterfaceC4998u.a f16687g;

    /* JADX INFO: renamed from: h */
    public C4975T f16688h;

    /* JADX INFO: renamed from: j */
    public InterfaceC4998u[] f16689j;

    /* JADX INFO: renamed from: k */
    public C4985h f16690k;

    /* JADX INFO: renamed from: R3.A$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends C6602s {

        /* JADX INFO: renamed from: b */
        public final C25713N f16691b;

        public a(InterfaceC6600q interfaceC6600q, C25713N c25713n) {
            super(interfaceC6600q);
            this.f16691b = c25713n;
        }

        @Override // p422U3.C6602s
        public final boolean equals(Object obj) {
            if (super.equals(obj) && (obj instanceof a)) {
                return this.f16691b.equals(((a) obj).f16691b);
            }
            return false;
        }

        @Override // p422U3.C6602s, p422U3.InterfaceC6604u
        public final C25739r getFormat(int i10) {
            return this.f16691b.f88475d[this.f22325a.getIndexInTrackGroup(i10)];
        }

        @Override // p422U3.C6602s, p422U3.InterfaceC6600q
        public final C25739r getSelectedFormat() {
            return this.f16691b.f88475d[this.f22325a.getSelectedIndexInTrackGroup()];
        }

        @Override // p422U3.C6602s, p422U3.InterfaceC6604u
        public final C25713N getTrackGroup() {
            return this.f16691b;
        }

        @Override // p422U3.C6602s
        public final int hashCode() {
            return this.f16691b.hashCode() + (this.f22325a.hashCode() * 31);
        }
    }

    public C4957A(C12957W c12957w, long[] jArr, InterfaceC4998u... interfaceC4998uArr) {
        this.f16684d = c12957w;
        this.f16681a = interfaceC4998uArr;
        c12957w.getClass();
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        C6809l0 c6809l0 = C6809l0.f23112e;
        this.f16690k = new C4985h(c6809l0, c6809l0);
        this.f16683c = new IdentityHashMap<>();
        this.f16689j = new InterfaceC4998u[0];
        this.f16682b = new boolean[interfaceC4998uArr.length];
        for (int i10 = 0; i10 < interfaceC4998uArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f16682b[i10] = true;
                this.f16681a[i10] = new C4973Q(interfaceC4998uArr[i10], j10);
            }
        }
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        ArrayList<InterfaceC4998u> arrayList = this.f16685e;
        if (arrayList.isEmpty()) {
            return this.f16690k.mo5351a(c9229f);
        }
        int size = arrayList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.get(i10).mo5351a(c9229f);
        }
        return false;
    }

    @Override // p360R3.InterfaceC4998u.a
    /* JADX INFO: renamed from: b */
    public final void mo7197b(InterfaceC4998u interfaceC4998u) {
        ArrayList<InterfaceC4998u> arrayList = this.f16685e;
        arrayList.remove(interfaceC4998u);
        if (arrayList.isEmpty()) {
            InterfaceC4998u[] interfaceC4998uArr = this.f16681a;
            int i10 = 0;
            for (InterfaceC4998u interfaceC4998u2 : interfaceC4998uArr) {
                i10 += interfaceC4998u2.getTrackGroups().f16906a;
            }
            C25713N[] c25713nArr = new C25713N[i10];
            int i11 = 0;
            for (int i12 = 0; i12 < interfaceC4998uArr.length; i12++) {
                C4975T trackGroups = interfaceC4998uArr[i12].getTrackGroups();
                int i13 = trackGroups.f16906a;
                int i14 = 0;
                while (i14 < i13) {
                    C25713N c25713nM7255a = trackGroups.m7255a(i14);
                    int i15 = c25713nM7255a.f88472a;
                    C25739r[] c25739rArr = new C25739r[i15];
                    int i16 = 0;
                    while (i16 < i15) {
                        C25739r c25739r = c25713nM7255a.f88475d[i16];
                        C25739r.a aVarM32155a = c25739r.m32155a();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(i12);
                        sb2.append(":");
                        InterfaceC4998u[] interfaceC4998uArr2 = interfaceC4998uArr;
                        String str = c25739r.f88833a;
                        if (str == null) {
                            str = "";
                        }
                        sb2.append(str);
                        aVarM32155a.f88880a = sb2.toString();
                        String str2 = c25739r.f88845m;
                        if (str2 != null) {
                            aVarM32155a.f88891l = i12 + ":" + str2;
                        }
                        c25739rArr[i16] = new C25739r(aVarM32155a);
                        i16++;
                        interfaceC4998uArr = interfaceC4998uArr2;
                    }
                    InterfaceC4998u[] interfaceC4998uArr3 = interfaceC4998uArr;
                    C25713N c25713n = new C25713N(i12 + ":" + c25713nM7255a.f88473b, c25739rArr);
                    this.f16686f.put(c25713n, c25713nM7255a);
                    c25713nArr[i11] = c25713n;
                    i14++;
                    i11++;
                    interfaceC4998uArr = interfaceC4998uArr3;
                }
            }
            this.f16688h = new C4975T(c25713nArr);
            InterfaceC4998u.a aVar = this.f16687g;
            aVar.getClass();
            aVar.mo7197b(this);
        }
    }

    @Override // p360R3.InterfaceC4967K.a
    /* JADX INFO: renamed from: c */
    public final void mo5359c(InterfaceC4967K interfaceC4967K) {
        InterfaceC4998u.a aVar = this.f16687g;
        aVar.getClass();
        aVar.mo5359c(this);
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: d */
    public final void mo5354d(InterfaceC4998u.a aVar, long j10) {
        this.f16687g = aVar;
        ArrayList<InterfaceC4998u> arrayList = this.f16685e;
        InterfaceC4998u[] interfaceC4998uArr = this.f16681a;
        Collections.addAll(arrayList, interfaceC4998uArr);
        for (InterfaceC4998u interfaceC4998u : interfaceC4998uArr) {
            interfaceC4998u.mo5354d(this, j10);
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final void discardBuffer(long j10, boolean z10) {
        for (InterfaceC4998u interfaceC4998u : this.f16689j) {
            interfaceC4998u.discardBuffer(j10, z10);
        }
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: g */
    public final long mo5355g(InterfaceC6600q[] interfaceC6600qArr, boolean[] zArr, InterfaceC4966J[] interfaceC4966JArr, boolean[] zArr2, long j10) {
        IdentityHashMap<InterfaceC4966J, Integer> identityHashMap;
        int[] iArr = new int[interfaceC6600qArr.length];
        int[] iArr2 = new int[interfaceC6600qArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = interfaceC6600qArr.length;
            identityHashMap = this.f16683c;
            if (i11 >= length) {
                break;
            }
            InterfaceC4966J interfaceC4966J = interfaceC4966JArr[i11];
            Integer num = interfaceC4966J == null ? null : identityHashMap.get(interfaceC4966J);
            iArr[i11] = num == null ? -1 : num.intValue();
            InterfaceC6600q interfaceC6600q = interfaceC6600qArr[i11];
            if (interfaceC6600q != null) {
                String str = interfaceC6600q.getTrackGroup().f88473b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        identityHashMap.clear();
        int length2 = interfaceC6600qArr.length;
        InterfaceC4966J[] interfaceC4966JArr2 = new InterfaceC4966J[length2];
        InterfaceC4966J[] interfaceC4966JArr3 = new InterfaceC4966J[interfaceC6600qArr.length];
        InterfaceC6600q[] interfaceC6600qArr2 = new InterfaceC6600q[interfaceC6600qArr.length];
        InterfaceC4998u[] interfaceC4998uArr = this.f16681a;
        ArrayList arrayList = new ArrayList(interfaceC4998uArr.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < interfaceC4998uArr.length) {
            int i13 = i10;
            while (i13 < interfaceC6600qArr.length) {
                interfaceC4966JArr3[i13] = iArr[i13] == i12 ? interfaceC4966JArr[i13] : null;
                if (iArr2[i13] == i12) {
                    InterfaceC6600q interfaceC6600q2 = interfaceC6600qArr[i13];
                    interfaceC6600q2.getClass();
                    C25713N c25713n = this.f16686f.get(interfaceC6600q2.getTrackGroup());
                    c25713n.getClass();
                    interfaceC6600qArr2[i13] = new a(interfaceC6600q2, c25713n);
                } else {
                    interfaceC6600qArr2[i13] = null;
                }
                i13++;
                iArr = iArr;
            }
            int[] iArr3 = iArr;
            InterfaceC4998u[] interfaceC4998uArr2 = interfaceC4998uArr;
            int i14 = i12;
            long jMo5355g = interfaceC4998uArr2[i12].mo5355g(interfaceC6600qArr2, zArr, interfaceC4966JArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = jMo5355g;
            } else if (jMo5355g != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < interfaceC6600qArr.length; i15++) {
                if (iArr2[i15] == i14) {
                    InterfaceC4966J interfaceC4966J2 = interfaceC4966JArr3[i15];
                    interfaceC4966J2.getClass();
                    interfaceC4966JArr2[i15] = interfaceC4966JArr3[i15];
                    identityHashMap.put(interfaceC4966J2, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr3[i15] == i14) {
                    C1255m.m2211y(interfaceC4966JArr3[i15] == null);
                }
            }
            if (z10) {
                arrayList.add(interfaceC4998uArr2[i14]);
            }
            i12 = i14 + 1;
            interfaceC4998uArr = interfaceC4998uArr2;
            iArr = iArr3;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(interfaceC4966JArr2, i16, interfaceC4966JArr, i16, length2);
        this.f16689j = (InterfaceC4998u[]) arrayList.toArray(new InterfaceC4998u[i16]);
        AbstractList abstractListM9160a = C6778S.m9160a(new C1960w(4), arrayList);
        this.f16684d.getClass();
        this.f16690k = new C4985h(arrayList, abstractListM9160a);
        return j11;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        return this.f16690k.getBufferedPositionUs();
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        return this.f16690k.getNextLoadPositionUs();
    }

    @Override // p360R3.InterfaceC4998u
    public final C4975T getTrackGroups() {
        C4975T c4975t = this.f16688h;
        c4975t.getClass();
        return c4975t;
    }

    @Override // p360R3.InterfaceC4998u
    /* JADX INFO: renamed from: i */
    public final long mo5357i(long j10, C2180A0 c2180a0) {
        InterfaceC4998u[] interfaceC4998uArr = this.f16689j;
        return (interfaceC4998uArr.length > 0 ? interfaceC4998uArr[0] : this.f16681a[0]).mo5357i(j10, c2180a0);
    }

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        return this.f16690k.isLoading();
    }

    @Override // p360R3.InterfaceC4998u
    public final void maybeThrowPrepareError() throws IOException {
        for (InterfaceC4998u interfaceC4998u : this.f16681a) {
            interfaceC4998u.maybeThrowPrepareError();
        }
    }

    @Override // p360R3.InterfaceC4998u
    public final long readDiscontinuity() {
        long j10 = -9223372036854775807L;
        for (InterfaceC4998u interfaceC4998u : this.f16689j) {
            long discontinuity = interfaceC4998u.readDiscontinuity();
            if (discontinuity == C16311C.TIME_UNSET) {
                if (j10 != C16311C.TIME_UNSET && interfaceC4998u.seekToUs(j10) != j10) {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else if (j10 == C16311C.TIME_UNSET) {
                for (InterfaceC4998u interfaceC4998u2 : this.f16689j) {
                    if (interfaceC4998u2 == interfaceC4998u) {
                        break;
                    }
                    if (interfaceC4998u2.seekToUs(discontinuity) != discontinuity) {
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

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        this.f16690k.reevaluateBuffer(j10);
    }

    @Override // p360R3.InterfaceC4998u
    public final long seekToUs(long j10) {
        long jSeekToUs = this.f16689j[0].seekToUs(j10);
        int i10 = 1;
        while (true) {
            InterfaceC4998u[] interfaceC4998uArr = this.f16689j;
            if (i10 >= interfaceC4998uArr.length) {
                return jSeekToUs;
            }
            if (interfaceC4998uArr[i10].seekToUs(jSeekToUs) != jSeekToUs) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
            i10++;
        }
    }
}
