package p237L3;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Objects;
import p020Ak.C0201s;
import p047C3.C0507V;
import p047C3.C0519d0;
import p112F3.C1256n;
import p112F3.InterfaceC1241C;
import p112F3.InterfaceC1248f;
import p195J3.C2478R0;
import p256M3.C3600b;
import p256M3.C3602d;
import p256M3.C3611m;
import p360R3.C4979b;
import p381S3.AbstractC5727a;
import p381S3.AbstractC5728b;
import p381S3.AbstractC5729c;
import p381S3.AbstractC5730d;
import p381S3.InterfaceC5731e;
import p422U3.AbstractC6586c;
import p422U3.InterfaceC6600q;
import p434Uf.AbstractC6765E;
import p434Uf.AbstractC6772L;
import p434Uf.C6809l0;
import p441V3.InterfaceC7035i;
import p512Yf.C7992b;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: L3.f */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C3447f {

    /* JADX INFO: renamed from: a */
    public final C3445d f11521a;

    /* JADX INFO: renamed from: b */
    public final InterfaceC1248f f11522b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC1248f f11523c;

    /* JADX INFO: renamed from: d */
    public final C3457p f11524d;

    /* JADX INFO: renamed from: e */
    public final C3611m[] f11525e;

    /* JADX INFO: renamed from: f */
    public final C25739r[] f11526f;

    /* JADX INFO: renamed from: g */
    public final C3600b f11527g;

    /* JADX INFO: renamed from: h */
    public final C25713N f11528h;

    /* JADX INFO: renamed from: i */
    public final List<C25739r> f11529i;

    /* JADX INFO: renamed from: k */
    public final C2478R0 f11531k;

    /* JADX INFO: renamed from: l */
    public boolean f11532l;

    /* JADX INFO: renamed from: n */
    public C4979b f11534n;

    /* JADX INFO: renamed from: o */
    public Uri f11535o;

    /* JADX INFO: renamed from: p */
    public Uri f11536p;

    /* JADX INFO: renamed from: q */
    public boolean f11537q;

    /* JADX INFO: renamed from: r */
    public InterfaceC6600q f11538r;

    /* JADX INFO: renamed from: j */
    public final C0201s f11530j = new C0201s();

    /* JADX INFO: renamed from: m */
    public byte[] f11533m = C0519d0.f1718f;

    /* JADX INFO: renamed from: s */
    public long f11539s = C16311C.TIME_UNSET;

    /* JADX INFO: renamed from: L3.f$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a extends AbstractC5729c {

        /* JADX INFO: renamed from: l */
        public byte[] f11540l;
    }

    /* JADX INFO: renamed from: L3.f$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public AbstractC5728b f11541a;

        /* JADX INFO: renamed from: b */
        public boolean f11542b;

        /* JADX INFO: renamed from: c */
        public Uri f11543c;
    }

    /* JADX INFO: renamed from: L3.f$c */
    /* JADX INFO: compiled from: MusicApp */
    public static final class c extends AbstractC5727a {

        /* JADX INFO: renamed from: d */
        public final List<C3602d.f> f11544d;

        /* JADX INFO: renamed from: e */
        public final long f11545e;

        public c(long j10, List list) {
            super(list.size() - 1);
            this.f11545e = j10;
            this.f11544d = list;
        }

        @Override // p381S3.InterfaceC5731e
        public final long getChunkEndTimeUs() {
            long j10 = this.f19348c;
            if (j10 < 0 || j10 > this.f19347b) {
                throw new NoSuchElementException();
            }
            C3602d.f fVar = this.f11544d.get((int) j10);
            return this.f11545e + fVar.f12235e + fVar.f12233c;
        }

        @Override // p381S3.InterfaceC5731e
        public final long getChunkStartTimeUs() {
            long j10 = this.f19348c;
            if (j10 < 0 || j10 > this.f19347b) {
                throw new NoSuchElementException();
            }
            return this.f11545e + this.f11544d.get((int) j10).f12235e;
        }
    }

    /* JADX INFO: renamed from: L3.f$d */
    /* JADX INFO: compiled from: MusicApp */
    public static final class d extends AbstractC6586c {

        /* JADX INFO: renamed from: g */
        public int f11546g;

        @Override // p422U3.InterfaceC6600q
        /* JADX INFO: renamed from: b */
        public final void mo5345b(long j10, long j11, long j12, List<? extends AbstractC5730d> list, InterfaceC5731e[] interfaceC5731eArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (mo8920a(this.f11546g, jElapsedRealtime)) {
                for (int i10 = this.f22190b - 1; i10 >= 0; i10--) {
                    if (!mo8920a(i10, jElapsedRealtime)) {
                        this.f11546g = i10;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // p422U3.InterfaceC6600q
        public final int getSelectedIndex() {
            return this.f11546g;
        }

        @Override // p422U3.InterfaceC6600q
        public final Object getSelectionData() {
            return null;
        }

        @Override // p422U3.InterfaceC6600q
        public final int getSelectionReason() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: L3.f$e */
    /* JADX INFO: compiled from: MusicApp */
    public static final class e {

        /* JADX INFO: renamed from: a */
        public final C3602d.f f11547a;

        /* JADX INFO: renamed from: b */
        public final long f11548b;

        /* JADX INFO: renamed from: c */
        public final int f11549c;

        /* JADX INFO: renamed from: d */
        public final boolean f11550d;

        public e(C3602d.f fVar, long j10, int i10) {
            this.f11547a = fVar;
            this.f11548b = j10;
            this.f11549c = i10;
            this.f11550d = (fVar instanceof C3602d.c) && ((C3602d.c) fVar).f12225y;
        }
    }

    public C3447f(C3445d c3445d, C3600b c3600b, C3611m[] c3611mArr, C25739r[] c25739rArr, C3444c c3444c, InterfaceC1241C interfaceC1241C, C3457p c3457p, List list, C2478R0 c2478r0) {
        this.f11521a = c3445d;
        this.f11527g = c3600b;
        this.f11525e = c3611mArr;
        this.f11526f = c25739rArr;
        this.f11524d = c3457p;
        this.f11529i = list;
        this.f11531k = c2478r0;
        InterfaceC1248f interfaceC1248fCreateDataSource = c3444c.f11516a.createDataSource();
        this.f11522b = interfaceC1248fCreateDataSource;
        if (interfaceC1241C != null) {
            interfaceC1248fCreateDataSource.mo2165a(interfaceC1241C);
        }
        this.f11523c = c3444c.f11516a.createDataSource();
        this.f11528h = new C25713N("", c25739rArr);
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (int i11 = 0; i11 < c3611mArr.length; i11++) {
            if ((c25739rArr[i11].f88838f & C16311C.ROLE_FLAG_HAS_CHAPTER_TRACK) == 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        C25713N c25713n = this.f11528h;
        int[] iArrM10454n1 = C7992b.m10454n1(arrayList);
        d dVar = new d(c25713n, iArrM10454n1);
        C25739r c25739r = c25713n.f88475d[iArrM10454n1[0]];
        while (i10 < dVar.f22190b) {
            if (dVar.f22192d[i10] == c25739r) {
                dVar.f11546g = i10;
                this.f11538r = dVar;
            }
            i10++;
        }
        i10 = -1;
        dVar.f11546g = i10;
        this.f11538r = dVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f */
    public static e m5338f(C3602d c3602d, long j10, int i10) {
        int i11 = (int) (j10 - c3602d.f12165k);
        AbstractC6765E abstractC6765E = c3602d.f12172r;
        int size = abstractC6765E.size();
        AbstractC6765E abstractC6765E2 = c3602d.f12173s;
        if (i11 == size) {
            if (i10 == -1) {
                i10 = 0;
            }
            if (i10 < abstractC6765E2.size()) {
                return new e((C3602d.f) abstractC6765E2.get(i10), j10, i10);
            }
            return null;
        }
        C3602d.e eVar = (C3602d.e) abstractC6765E.get(i11);
        if (i10 == -1) {
            return new e(eVar, j10, -1);
        }
        if (i10 < eVar.f12230y.size()) {
            return new e((C3602d.f) eVar.f12230y.get(i10), j10, i10);
        }
        int i12 = i11 + 1;
        if (i12 < abstractC6765E.size()) {
            return new e((C3602d.f) abstractC6765E.get(i12), j10 + 1, -1);
        }
        if (abstractC6765E2.isEmpty()) {
            return null;
        }
        return new e((C3602d.f) abstractC6765E2.get(0), j10 + 1, 0);
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC7035i.a m5339a(Uri uri) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C3600b c3600b = this.f11527g;
        C3611m c3611mM5585h = c3600b.m5585h(uri);
        c3611mM5585h.getClass();
        HashMap<String, Uri> map = c3611mM5585h.f12370b;
        int size = map.size();
        Iterator it = AbstractC6772L.m9153y(map.values()).iterator();
        int i10 = 0;
        while (it.hasNext()) {
            if (c3600b.m5589m((Uri) it.next(), jElapsedRealtime)) {
                i10++;
            }
        }
        return new InterfaceC7035i.a(size, i10, this.f11538r.length(), m5342d(jElapsedRealtime));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final InterfaceC5731e[] m5340b(C3448g c3448g, long j10) {
        int i10;
        List listUnmodifiableList;
        C3447f c3447f = this;
        C3448g c3448g2 = c3448g;
        int iM32106b = c3448g2 == null ? -1 : c3447f.f11528h.m32106b(c3448g2.f19352d);
        int length = c3447f.f11538r.length();
        InterfaceC5731e[] interfaceC5731eArr = new InterfaceC5731e[length];
        boolean z10 = false;
        int i11 = 0;
        while (i11 < length) {
            int indexInTrackGroup = c3447f.f11538r.getIndexInTrackGroup(i11);
            Uri uriM5624c = c3447f.f11525e[indexInTrackGroup].m5624c();
            C3600b c3600b = c3447f.f11527g;
            if (c3600b.m5590n(uriM5624c)) {
                C3602d c3602dM5584g = c3600b.m5584g(uriM5624c, z10);
                c3602dM5584g.getClass();
                long j11 = c3602dM5584g.f12162h - c3600b.f12125U;
                Pair<Long, Integer> pairM5343e = c3447f.m5343e(c3448g2, indexInTrackGroup != iM32106b ? true : z10, c3602dM5584g, j11, j10);
                long jLongValue = ((Long) pairM5343e.first).longValue();
                int iIntValue = ((Integer) pairM5343e.second).intValue();
                i10 = i11;
                int i12 = (int) (jLongValue - c3602dM5584g.f12165k);
                if (i12 >= 0) {
                    AbstractC6765E abstractC6765E = c3602dM5584g.f12172r;
                    if (abstractC6765E.size() < i12) {
                        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
                        listUnmodifiableList = C6809l0.f23112e;
                    } else {
                        ArrayList arrayList = new ArrayList();
                        if (i12 < abstractC6765E.size()) {
                            if (iIntValue != -1) {
                                C3602d.e eVar = (C3602d.e) abstractC6765E.get(i12);
                                if (iIntValue == 0) {
                                    arrayList.add(eVar);
                                } else if (iIntValue < eVar.f12230y.size()) {
                                    AbstractC6765E abstractC6765E2 = eVar.f12230y;
                                    arrayList.addAll(abstractC6765E2.subList(iIntValue, abstractC6765E2.size()));
                                }
                                i12++;
                            }
                            arrayList.addAll(abstractC6765E.subList(i12, abstractC6765E.size()));
                            iIntValue = 0;
                        }
                        if (c3602dM5584g.f12168n != C16311C.TIME_UNSET) {
                            if (iIntValue == -1) {
                                iIntValue = 0;
                            }
                            AbstractC6765E abstractC6765E3 = c3602dM5584g.f12173s;
                            if (iIntValue < abstractC6765E3.size()) {
                                arrayList.addAll(abstractC6765E3.subList(iIntValue, abstractC6765E3.size()));
                            }
                        }
                        listUnmodifiableList = Collections.unmodifiableList(arrayList);
                    }
                } else {
                    AbstractC6765E.b bVar2 = AbstractC6765E.f22962b;
                    listUnmodifiableList = C6809l0.f23112e;
                }
                interfaceC5731eArr[i10] = new c(j11, listUnmodifiableList);
            } else {
                interfaceC5731eArr[i11] = InterfaceC5731e.f19361a;
                i10 = i11;
            }
            i11 = i10 + 1;
            c3447f = this;
            c3448g2 = c3448g;
            z10 = false;
        }
        return interfaceC5731eArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final int m5341c(C3448g c3448g) {
        if (c3448g.f11568o == -1) {
            return 1;
        }
        C3602d c3602dM5584g = this.f11527g.m5584g(c3448g.f11566m, false);
        c3602dM5584g.getClass();
        int i10 = (int) (c3448g.f19360j - c3602dM5584g.f12165k);
        if (i10 < 0) {
            return 1;
        }
        AbstractC6765E abstractC6765E = c3602dM5584g.f12172r;
        AbstractC6765E abstractC6765E2 = i10 < abstractC6765E.size() ? ((C3602d.e) abstractC6765E.get(i10)).f12230y : c3602dM5584g.f12173s;
        int size = abstractC6765E2.size();
        int i11 = c3448g.f11568o;
        if (i11 >= size) {
            return 2;
        }
        C3602d.c cVar = (C3602d.c) abstractC6765E2.get(i11);
        if (cVar.f12225y) {
            return 0;
        }
        return Objects.equals(Uri.parse(C0507V.m938c(c3602dM5584g.f12277a, cVar.f12231a)), c3448g.f19350b.f3770a) ? 1 : 2;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0020  */
    /* JADX INFO: renamed from: d */
    public final int m5342d(long j10) {
        InterfaceC6600q interfaceC6600q = this.f11538r;
        int length = interfaceC6600q.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            int indexInTrackGroup = interfaceC6600q.getIndexInTrackGroup(i11);
            if (interfaceC6600q.mo8920a(i11, j10)) {
                i10++;
            } else {
                if (this.f11527g.m5588l(this.f11525e[indexInTrackGroup], j10)) {
                    i10++;
                }
            }
        }
        return i10;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b4  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    public final Pair<Long, Integer> m5343e(C3448g c3448g, boolean z10, C3602d c3602d, long j10, long j11) {
        int i10;
        AbstractC6765E abstractC6765E;
        boolean z11 = true;
        if (c3448g != null && !z10) {
            boolean z12 = c3448g.f11559H;
            long j12 = c3448g.f19360j;
            int i11 = c3448g.f11568o;
            if (!z12) {
                return new Pair<>(Long.valueOf(j12), Integer.valueOf(i11));
            }
            if (i11 == -1) {
                j12 = j12 != -1 ? j12 + 1 : -1L;
            }
            return new Pair<>(Long.valueOf(j12), Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j13 = j10 + c3602d.f12175u;
        long j14 = (c3448g == null || this.f11537q) ? j11 : c3448g.f19355g;
        boolean z13 = c3602d.f12169o;
        long j15 = c3602d.f12165k;
        AbstractC6765E abstractC6765E2 = c3602d.f12172r;
        if (!z13 && j14 >= j13) {
            return new Pair<>(Long.valueOf(j15 + ((long) abstractC6765E2.size())), -1);
        }
        long j16 = j14 - j10;
        Long lValueOf = Long.valueOf(j16);
        C3600b c3600b = this.f11527g;
        if (c3600b.f12124T && c3448g != null) {
            z11 = false;
        }
        int iM988d = C0519d0.m988d(abstractC6765E2, lValueOf, z11);
        long j17 = ((long) iM988d) + j15;
        if (!c3600b.f12124T) {
            return new Pair<>(Long.valueOf(j17), -1);
        }
        if (iM988d >= 0) {
            boolean zIsEmpty = abstractC6765E2.isEmpty();
            AbstractC6765E abstractC6765E3 = c3602d.f12173s;
            if (zIsEmpty) {
                abstractC6765E = abstractC6765E3;
            } else {
                C3602d.e eVar = (C3602d.e) abstractC6765E2.get(iM988d);
                if (j16 < eVar.f12235e + eVar.f12233c) {
                    abstractC6765E = eVar.f12230y;
                } else {
                    abstractC6765E = abstractC6765E3;
                }
            }
            for (int i12 = 0; i12 < abstractC6765E.size(); i12++) {
                C3602d.c cVar = (C3602d.c) abstractC6765E.get(i12);
                if (j16 < cVar.f12235e + cVar.f12233c) {
                    if (cVar.f12224x) {
                        j17 += (abstractC6765E != abstractC6765E3 || abstractC6765E2.isEmpty()) ? 0L : 1L;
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

    /* JADX INFO: renamed from: g */
    public final a m5344g(Uri uri, int i10, boolean z10) {
        if (uri == null) {
            return null;
        }
        C0201s c0201s = this.f11530j;
        byte[] bArrRemove = ((C3446e) c0201s.f662a).remove(uri);
        if (bArrRemove != null) {
            ((C3446e) c0201s.f662a).put(uri, bArrRemove);
            return null;
        }
        C1256n c1256n = new C1256n(uri, 1, null, 0L, 0L, -1L, null, 1, Collections.EMPTY_MAP);
        C25739r c25739r = this.f11526f[i10];
        int selectionReason = this.f11538r.getSelectionReason();
        Object selectionData = this.f11538r.getSelectionData();
        byte[] bArr = this.f11533m;
        a aVar = new a(this.f11523c, c1256n, 3, c25739r, selectionReason, selectionData, C16311C.TIME_UNSET, C16311C.TIME_UNSET);
        if (bArr == null) {
            bArr = C0519d0.f1718f;
        }
        aVar.f19358j = bArr;
        return aVar;
    }
}
