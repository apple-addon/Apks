package L3;

import Ak.s;
import C3.V;
import C3.d0;
import J3.R0;
import R3.C1852b;
import Uf.E;
import Uf.L;
import Uf.l0;
import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import p509z3.N;
import p509z3.r;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L3.d f11395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F3.f f11396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F3.f f11397c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p f11398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M3.m[] f11399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final r[] f11400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final M3.b f11401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final N f11402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final List<r> f11403i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final R0 f11405k;
    public boolean l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1852b f11407n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Uri f11408o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Uri f11409p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11410q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public U3.q f11411r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final s f11404j = new s();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public byte[] f11406m = d0.f1725f;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f11412s = C.TIME_UNSET;

    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends S3.c {
        public byte[] l;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public S3.b f11413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f11414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public Uri f11415c;
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends S3.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List<M3.d.f> f11416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final long f11417e;

        public c(long j10, List list) {
            super(list.size() - 1);
            this.f11417e = j10;
            this.f11416d = list;
        }

        @Override // S3.e
        public final long getChunkEndTimeUs() {
            long j10 = this.f19103c;
            if (j10 < 0 || j10 > this.f19102b) {
                throw new NoSuchElementException();
            }
            M3.d.f fVar = this.f11416d.get((int) j10);
            return this.f11417e + fVar.f12088e + fVar.f12086c;
        }

        @Override // S3.e
        public final long getChunkStartTimeUs() {
            long j10 = this.f19103c;
            if (j10 < 0 || j10 > this.f19102b) {
                throw new NoSuchElementException();
            }
            return this.f11417e + this.f11416d.get((int) j10).f12088e;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends U3.c {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f11418g;

        @Override // U3.q
        public final void b(long j10, long j11, long j12, List<? extends S3.d> list, S3.e[] eVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (a(this.f11418g, jElapsedRealtime)) {
                for (int i10 = this.f21910b - 1; i10 >= 0; i10--) {
                    if (!a(i10, jElapsedRealtime)) {
                        this.f11418g = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // U3.q
        public final int getSelectedIndex() {
            return this.f11418g;
        }

        @Override // U3.q
        public final Object getSelectionData() {
            return null;
        }

        @Override // U3.q
        public final int getSelectionReason() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final M3.d.f f11419a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f11420b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f11421c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f11422d;

        public e(M3.d.f fVar, long j10, int i10) {
            this.f11419a = fVar;
            this.f11420b = j10;
            this.f11421c = i10;
            this.f11422d = (fVar instanceof M3.d.c) && ((M3.d.c) fVar).f12078y;
        }
    }

    public f(L3.d dVar, M3.b bVar, M3.m[] mVarArr, r[] rVarArr, L3.c cVar, F3.C c10, p pVar, List list, R0 r10) {
        this.f11395a = dVar;
        this.f11401g = bVar;
        this.f11399e = mVarArr;
        this.f11400f = rVarArr;
        this.f11398d = pVar;
        this.f11403i = list;
        this.f11405k = r10;
        F3.f fVarCreateDataSource = cVar.f11390a.createDataSource();
        this.f11396b = fVarCreateDataSource;
        if (c10 != null) {
            fVarCreateDataSource.a(c10);
        }
        this.f11397c = cVar.f11390a.createDataSource();
        this.f11402h = new N("", rVarArr);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < mVarArr.length; i11++) {
            if ((rVarArr[i11].f86907f & C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        N n10 = this.f11402h;
        int[] iArrN1 = Yf.b.n1(arrayList);
        d dVar2 = new d(n10, iArrN1);
        r rVar = n10.f86553d[iArrN1[0]];
        while (i10 < dVar2.f21910b) {
            if (dVar2.f21912d[i10] == rVar) {
                dVar2.f11418g = i10;
                this.f11411r = dVar2;
            }
            i10++;
        }
        i10 = -1;
        dVar2.f11418g = i10;
        this.f11411r = dVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static e f(M3.d dVar, long j10, int i10) {
        int i11 = (int) (j10 - dVar.f12022k);
        E e10 = dVar.f12028r;
        int size = e10.size();
        E e11 = dVar.f12029s;
        if (i11 == size) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < e11.size()) {
                return new e((M3.d.f) e11.get(i10), j10, i10);
            }
            return null;
        }
        M3.d.e eVar = (M3.d.e) e10.get(i11);
        if (i10 == -1) {
            return new e(eVar, j10, -1);
        }
        if (i10 < eVar.f12083y.size()) {
            return new e((M3.d.f) eVar.f12083y.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < e10.size()) {
            return new e((M3.d.f) e10.get(i12), j10 + 1, -1);
        }
        if (e11.isEmpty()) {
            return null;
        }
        return new e((M3.d.f) e11.get(0), j10 + 1, 0);
    }

    public final V3.i.a a(Uri uri) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        M3.b bVar = this.f11401g;
        M3.m mVarH = bVar.h(uri);
        mVarH.getClass();
        HashMap<String, Uri> map = mVarH.f12219b;
        int size = map.size();
        Iterator it = L.y(map.values()).iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (bVar.m((Uri) it.next(), jElapsedRealtime)) {
                i10++;
            }
        }
        return new V3.i.a(size, i10, this.f11411r.length(), d(jElapsedRealtime));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Multi-variable type inference failed */
    public final S3.e[] b(g gVar, long j10) {
        int i10;
        List listUnmodifiableList;
        f fVar = this;
        g gVar2 = gVar;
        int iB = gVar2 == null ? -1 : fVar.f11402h.b(gVar2.f19107d);
        int length = fVar.f11411r.length();
        S3.e[] eVarArr = new S3.e[length];
        boolean z10 = false;
        int i11 = 0;
        while (i11 < length) {
            int indexInTrackGroup = fVar.f11411r.getIndexInTrackGroup(i11);
            Uri uriC = fVar.f11399e[indexInTrackGroup].c();
            M3.b bVar = fVar.f11401g;
            if (bVar.n(uriC)) {
                M3.d dVarG = bVar.g(uriC, z10);
                dVarG.getClass();
                long j11 = dVarG.f12019h - bVar.f11984U;
                Pair<Long, Integer> pairE = fVar.e(gVar2, indexInTrackGroup != iB ? true : z10, dVarG, j11, j10);
                long jLongValue = ((Long) pairE.first).longValue();
                int iIntValue = ((Integer) pairE.second).intValue();
                i10 = i11;
                int i12 = (int) (jLongValue - dVarG.f12022k);
                if (i12 >= 0) {
                    E e10 = dVarG.f12028r;
                    if (e10.size() < i12) {
                        E.b bVar2 = E.f22670b;
                        listUnmodifiableList = l0.f22820e;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        if (i12 < e10.size()) {
                            if (iIntValue != -1) {
                                M3.d.e eVar = (M3.d.e) e10.get(i12);
                                if (iIntValue == 0) {
                                    arrayList.add(eVar);
                                } else if (iIntValue < eVar.f12083y.size()) {
                                    E e11 = eVar.f12083y;
                                    arrayList.addAll(e11.subList(iIntValue, e11.size()));
                                }
                                i12++;
                            }
                            arrayList.addAll(e10.subList(i12, e10.size()));
                            iIntValue = 0;
                        }
                        if (dVarG.f12024n != C.TIME_UNSET) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            E e12 = dVarG.f12029s;
                            if (iIntValue < e12.size()) {
                                arrayList.addAll(e12.subList(iIntValue, e12.size()));
                            }
                        }
                        listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    }
                } else {
                    E.b bVar3 = E.f22670b;
                    listUnmodifiableList = l0.f22820e;
                }
                eVarArr[i10] = new c(j11, listUnmodifiableList);
            } else {
                eVarArr[i11] = S3.e.f19116a;
                i10 = i11;
            }
            i11 = i10 + 1;
            fVar = this;
            gVar2 = gVar;
            z10 = false;
        }
        return eVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int c(g gVar) {
        if (gVar.f11439o == -1) {
            return 1;
        }
        M3.d dVarG = this.f11401g.g(gVar.f11437m, false);
        dVarG.getClass();
        int i10 = (int) (gVar.f19115j - dVarG.f12022k);
        if (i10 < 0) {
            return 1;
        }
        E e10 = dVarG.f12028r;
        E e11 = i10 < e10.size() ? ((M3.d.e) e10.get(i10)).f12083y : dVarG.f12029s;
        int size = e11.size();
        int i11 = gVar.f11439o;
        if (i11 >= size) {
            return 2;
        }
        M3.d.c cVar = (M3.d.c) e11.get(i11);
        if (cVar.f12078y) {
            return 0;
        }
        return Objects.equals(Uri.parse(V.c(dVarG.f12128a, cVar.f12084a)), gVar.f19105b.f3759a) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    public final int d(long j10) {
        U3.q qVar = this.f11411r;
        int length = qVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int indexInTrackGroup = qVar.getIndexInTrackGroup(i11);
            if (qVar.a(i11, j10)) {
                i10++;
            } else {
                if (this.f11401g.l(this.f11399e[indexInTrackGroup], j10)) {
                    i10++;
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, Integer> e(g gVar, boolean z10, M3.d dVar, long j10, long j11) {
        int i10;
        E e10;
        boolean z11 = true;
        if (gVar != null && !z10) {
            boolean z12 = gVar.f11431H;
            long j12 = gVar.f19115j;
            int i11 = gVar.f11439o;
            if (!z12) {
                return new Pair<>(Long.valueOf(j12), Integer.valueOf(i11));
            }
            if (i11 == -1) {
                j12 = j12 != -1 ? j12 + 1 : -1L;
            }
            return new Pair<>(Long.valueOf(j12), Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j13 = j10 + dVar.f12031u;
        long j14 = (gVar == null || this.f11410q) ? j11 : gVar.f19110g;
        boolean z13 = dVar.f12025o;
        long j15 = dVar.f12022k;
        E e11 = dVar.f12028r;
        if (!z13 && j14 >= j13) {
            return new Pair<>(Long.valueOf(j15 + ((long) e11.size())), -1);
        }
        long j16 = j14 - j10;
        Long lValueOf = Long.valueOf(j16);
        M3.b bVar = this.f11401g;
        if (bVar.f11983T && gVar != null) {
            z11 = false;
        }
        int iD = d0.d(e11, lValueOf, z11);
        long j17 = ((long) iD) + j15;
        if (!bVar.f11983T) {
            return new Pair<>(Long.valueOf(j17), -1);
        }
        if (iD >= 0) {
            boolean zIsEmpty = e11.isEmpty();
            E e12 = dVar.f12029s;
            if (zIsEmpty) {
                e10 = e12;
            } else {
                M3.d.e eVar = (M3.d.e) e11.get(iD);
                if (j16 < eVar.f12088e + eVar.f12086c) {
                    e10 = eVar.f12083y;
                } else {
                    e10 = e12;
                }
            }
            for (int i12 = 0; i12 < e10.size(); i12++) {
                M3.d.c cVar = (M3.d.c) e10.get(i12);
                if (j16 < cVar.f12088e + cVar.f12086c) {
                    if (cVar.f12077x) {
                        j17 += (e10 != e12 || e11.isEmpty()) ? 0L : 1L;
                        i10 = i12;
                    }
                }
            }
            i10 = -1;
        } else {
            i10 = -1;
        }
        return new Pair<>(Long.valueOf(j17), Integer.valueOf(i10));
    }

    public final a g(Uri uri, int i10, boolean z10) {
        if (uri == null) {
            return null;
        }
        s sVar = this.f11404j;
        byte[] bArrRemove = ((L3.e) sVar.f685a).remove(uri);
        if (bArrRemove != null) {
            ((L3.e) sVar.f685a).put(uri, bArrRemove);
            return null;
        }
        F3.n nVar = new F3.n(uri, 1, null, 0L, 0L, -1L, null, 1, Collections.EMPTY_MAP);
        r rVar = this.f11400f[i10];
        int selectionReason = this.f11411r.getSelectionReason();
        Object selectionData = this.f11411r.getSelectionData();
        byte[] bArr = this.f11406m;
        a aVar = new a(this.f11397c, nVar, 3, rVar, selectionReason, selectionData, C.TIME_UNSET, C.TIME_UNSET);
        if (bArr == null) {
            bArr = d0.f1725f;
        }
        aVar.f19113j = bArr;
        return aVar;
    }
}
