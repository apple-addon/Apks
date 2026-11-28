package U3;

import C3.C1005x;
import C3.InterfaceC0992j;
import C3.Q;
import C3.d0;
import J3.B;
import J3.C1334e;
import Re.M;
import Uf.E;
import android.os.SystemClock;
import com.google.android.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class a extends c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final V3.d f21893g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f21894h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f21895i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f21896j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f21897k;
    public final int l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f21898m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f21899n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final E<C0230a> f21900o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Q f21901p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f21902q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f21903r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f21904s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f21905t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public S3.d f21906u;

    /* JADX INFO: renamed from: U3.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MusicApp */
    public static final class C0230a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f21907a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f21908b;

        public C0230a(long j10, long j11) {
            this.f21907a = j10;
            this.f21908b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0230a)) {
                return false;
            }
            C0230a c0230a = (C0230a) obj;
            return this.f21907a == c0230a.f21907a && this.f21908b == c0230a.f21908b;
        }

        public final int hashCode() {
            return (((int) this.f21907a) * 31) + ((int) this.f21908b);
        }
    }

    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(N n10, int[] iArr, V3.d dVar, long j10, long j11, long j12, E e10) {
        super(n10, iArr);
        Q q2 = InterfaceC0992j.f1768a;
        if (j12 < j10) {
            C1005x.g("Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j12 = j10;
        }
        this.f21893g = dVar;
        this.f21894h = j10 * 1000;
        this.f21895i = j11 * 1000;
        this.f21896j = j12 * 1000;
        this.f21897k = 1279;
        this.l = 719;
        this.f21898m = 0.7f;
        this.f21899n = 0.75f;
        this.f21900o = E.y(e10);
        this.f21901p = q2;
        this.f21902q = 1.0f;
        this.f21904s = 0;
        this.f21905t = C.TIME_UNSET;
    }

    public static void g(ArrayList arrayList, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            E.a aVar = (E.a) arrayList.get(i10);
            if (aVar != null) {
                aVar.c(new C0230a(j10, jArr[i10]));
            }
        }
    }

    public static long i(List list) {
        if (!list.isEmpty()) {
            S3.d dVar = (S3.d) M.d(list);
            long j10 = dVar.f19110g;
            if (j10 != C.TIME_UNSET) {
                long j11 = dVar.f19111h;
                if (j11 != C.TIME_UNSET) {
                    return j11 - j10;
                }
            }
        }
        return C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0084  */
    /* JADX WARN: Code duplicated, block: B:19:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b3 A[EDGE_INSN: B:21:0x00b3->B:22:0x00b4 BREAK  A[LOOP:0: B:24:0x00be->B:29:0x00c7]] */
    /* JADX WARN: Code duplicated, block: B:23:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:26:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c7 A[LOOP:0: B:24:0x00be->B:29:0x00c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:39:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:55:0x0119  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00b4 A[EDGE_INSN: B:62:0x00b4->B:22:0x00b4 BREAK  A[LOOP:0: B:24:0x00be->B:29:0x00c7], SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:17:0x0084, please report this as an issue */
    @Override // U3.q
    public final void b(long j10, long j11, long j12, List<? extends S3.d> list, S3.e[] eVarArr) {
        long jI;
        long chunkEndTimeUs;
        long chunkStartTimeUs;
        int i10;
        p509z3.r[] rVarArr;
        int i11;
        p509z3.r rVar;
        int iH;
        long jMin;
        int i12;
        int i13;
        long j13 = j12;
        StringBuilder sb2 = new StringBuilder("updateSelectedTrack() ");
        sb2.append(this.f21909a.f86551b);
        sb2.append(" reason: ");
        sb2.append(this.f21904s);
        sb2.append(" playbackPositionUs: ");
        sb2.append(j10);
        B.c(sb2, " bufferedDurationUs: ", j11, " availableDurationUs: ");
        sb2.append(j13);
        C1005x.b(sb2.toString());
        this.f21901p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i14 = this.f21903r;
        int i15 = 0;
        if (i14 >= eVarArr.length || !eVarArr[i14].next()) {
            int length = eVarArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    jI = i(list);
                    break;
                }
                S3.e eVar = eVarArr[i16];
                if (eVar.next()) {
                    chunkEndTimeUs = eVar.getChunkEndTimeUs();
                    chunkStartTimeUs = eVar.getChunkStartTimeUs();
                } else {
                    i16++;
                }
            }
            i10 = this.f21904s;
            rVarArr = this.f21912d;
            if (i10 == 0) {
                this.f21904s = 1;
                this.f21903r = h(jElapsedRealtime, jI);
                C1005x.b("updateSelectedTrack() selectedIndex: " + this.f21903r + " " + rVarArr[this.f21903r]);
                return;
            }
            i11 = this.f21903r;
            if (list.isEmpty()) {
                rVar = ((S3.d) M.d(list)).f19107d;
                while (true) {
                    if (i15 < this.f21910b) {
                        i15 = -1;
                        break;
                    } else if (rVarArr[i15] == rVar) {
                        break;
                    } else {
                        i15++;
                    }
                }
            } else {
                i15 = -1;
                break;
            }
            if (i15 != -1) {
                i10 = ((S3.d) M.d(list)).f19108e;
                i11 = i15;
            }
            iH = h(jElapsedRealtime, jI);
            if (iH != i11 && !a(i11, jElapsedRealtime)) {
                p509z3.r rVar2 = rVarArr[i11];
                p509z3.r rVar3 = rVarArr[iH];
                jMin = this.f21894h;
                if (j13 != C.TIME_UNSET) {
                    if (jI != C.TIME_UNSET) {
                        j13 -= jI;
                    }
                    jMin = Math.min((long) (j13 * this.f21899n), jMin);
                }
                i12 = rVar3.f86911j;
                i13 = rVar2.f86911j;
                if ((i12 <= i13 && j11 < jMin) || (i12 < i13 && j11 >= this.f21895i)) {
                }
            }
            if (iH != i11) {
                i10 = 3;
            }
            this.f21904s = i10;
            this.f21903r = iH;
            if (i10 == 3 || iH == i11) {
            }
            StringBuilder sbC = C1334e.c(iH, "updateSelectedTrack() SELECTION_REASON_ADAPTIVE newSelectedIndex: ", " ");
            sbC.append(rVarArr[iH]);
            C1005x.b(sbC.toString());
            return;
        }
        S3.e eVar2 = eVarArr[this.f21903r];
        chunkEndTimeUs = eVar2.getChunkEndTimeUs();
        chunkStartTimeUs = eVar2.getChunkStartTimeUs();
        jI = chunkEndTimeUs - chunkStartTimeUs;
        i10 = this.f21904s;
        rVarArr = this.f21912d;
        if (i10 == 0) {
            this.f21904s = 1;
            this.f21903r = h(jElapsedRealtime, jI);
            C1005x.b("updateSelectedTrack() selectedIndex: " + this.f21903r + " " + rVarArr[this.f21903r]);
            return;
        }
        i11 = this.f21903r;
        if (list.isEmpty()) {
            rVar = ((S3.d) M.d(list)).f19107d;
            while (true) {
                if (i15 < this.f21910b) {
                    i15 = -1;
                    break;
                } else {
                    if (rVarArr[i15] == rVar) {
                        break;
                        break;
                    }
                    i15++;
                }
            }
        } else {
            i15 = -1;
            break;
        }
        if (i15 != -1) {
            i10 = ((S3.d) M.d(list)).f19108e;
            i11 = i15;
        }
        iH = h(jElapsedRealtime, jI);
        if (iH != i11) {
            p509z3.r rVar4 = rVarArr[i11];
            p509z3.r rVar5 = rVarArr[iH];
            jMin = this.f21894h;
            if (j13 != C.TIME_UNSET) {
                if (jI != C.TIME_UNSET) {
                    j13 -= jI;
                }
                jMin = Math.min((long) (j13 * this.f21899n), jMin);
            }
            i12 = rVar5.f86911j;
            i13 = rVar4.f86911j;
            iH = i12 <= i13 ? i11 : i11;
        }
        if (iH != i11) {
            i10 = 3;
        }
        this.f21904s = i10;
        this.f21903r = iH;
        if (i10 == 3) {
        }
    }

    @Override // U3.c, U3.q
    public final void disable() {
        C1005x.b("disable()");
        this.f21906u = null;
    }

    @Override // U3.c, U3.q
    public final void enable() {
        C1005x.b("enable()");
        this.f21905t = C.TIME_UNSET;
        this.f21906u = null;
    }

    @Override // U3.c, U3.q
    public final int evaluateQueueSize(long j10, List<? extends S3.d> list) {
        int i10;
        int i11;
        this.f21901p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = this.f21905t;
        if (j11 != C.TIME_UNSET && jElapsedRealtime - j11 < 1000 && (list.isEmpty() || ((S3.d) M.d(list)).equals(this.f21906u))) {
            return list.size();
        }
        this.f21905t = jElapsedRealtime;
        this.f21906u = list.isEmpty() ? null : (S3.d) M.d(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jB = d0.B(list.get(size - 1).f19110g - j10, this.f21902q);
        long j12 = this.f21896j;
        if (jB >= j12) {
            p509z3.r rVar = this.f21912d[h(jElapsedRealtime, i(list))];
            for (int i12 = 0; i12 < size; i12++) {
                S3.d dVar = list.get(i12);
                p509z3.r rVar2 = dVar.f19107d;
                if (d0.B(dVar.f19110g - j10, this.f21902q) >= j12 && rVar2.f86911j < rVar.f86911j && (i10 = rVar2.w) != -1 && i10 <= this.l && (i11 = rVar2.f86922v) != -1 && i11 <= this.f21897k && i10 < rVar.w) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // U3.q
    public final int getSelectedIndex() {
        return this.f21903r;
    }

    @Override // U3.q
    public final Object getSelectionData() {
        return null;
    }

    @Override // U3.q
    public final int getSelectionReason() {
        return this.f21904s;
    }

    public final int h(long j10, long j11) {
        long bitrateEstimate = (long) (((long) (this.f21893g.getBitrateEstimate() * this.f21898m)) / this.f21902q);
        E<C0230a> e10 = this.f21900o;
        if (!e10.isEmpty()) {
            int i10 = 1;
            while (i10 < e10.size() - 1 && e10.get(i10).f21907a < bitrateEstimate) {
                i10++;
            }
            C0230a c0230a = e10.get(i10 - 1);
            C0230a c0230a2 = e10.get(i10);
            long j12 = c0230a.f21907a;
            float f10 = (bitrateEstimate - j12) / (c0230a2.f21907a - j12);
            long j13 = c0230a2.f21908b;
            long j14 = c0230a.f21908b;
            bitrateEstimate = ((long) (f10 * (j13 - j14))) + j14;
        }
        int i11 = this.f21903r;
        p509z3.r[] rVarArr = this.f21912d;
        String str = rVarArr[i11].f86899U;
        int i12 = this.f21910b;
        if (str != null && !str.isEmpty()) {
            for (int i13 = 0; i13 < i12; i13++) {
                if (j10 == Long.MIN_VALUE || !a(i13, j10)) {
                    p509z3.r rVar = rVarArr[i13];
                    if (str.equalsIgnoreCase(rVar.f86899U) && rVar.f86911j <= bitrateEstimate) {
                        return i13;
                    }
                }
            }
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            if (j10 == Long.MIN_VALUE || !a(i15, j10)) {
                if (rVarArr[i15].f86911j <= bitrateEstimate) {
                    return i15;
                }
                i14 = i15;
            }
        }
        return i14;
    }

    @Override // U3.c, U3.q
    public final void onPlaybackSpeed(float f10) {
        C1005x.b("onPlaybackSpeed() playbackSpeed: " + f10);
        this.f21902q = f10;
    }
}
