package p422U3;

import android.os.SystemClock;
import com.google.android.exoplayer2.C16311C;
import java.util.ArrayList;
import java.util.List;
import p047C3.C0503Q;
import p047C3.C0519d0;
import p047C3.C0550x;
import p047C3.InterfaceC0530j;
import p195J3.C2446B;
import p195J3.C2495e;
import p371Re.C5173M;
import p381S3.AbstractC5730d;
import p381S3.InterfaceC5731e;
import p434Uf.AbstractC6765E;
import p441V3.InterfaceC7030d;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.a */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C6584a extends AbstractC6586c {

    /* JADX INFO: renamed from: g */
    public final InterfaceC7030d f22172g;

    /* JADX INFO: renamed from: h */
    public final long f22173h;

    /* JADX INFO: renamed from: i */
    public final long f22174i;

    /* JADX INFO: renamed from: j */
    public final long f22175j;

    /* JADX INFO: renamed from: k */
    public final int f22176k;

    /* JADX INFO: renamed from: l */
    public final int f22177l;

    /* JADX INFO: renamed from: m */
    public final float f22178m;

    /* JADX INFO: renamed from: n */
    public final float f22179n;

    /* JADX INFO: renamed from: o */
    public final AbstractC6765E<a> f22180o;

    /* JADX INFO: renamed from: p */
    public final C0503Q f22181p;

    /* JADX INFO: renamed from: q */
    public float f22182q;

    /* JADX INFO: renamed from: r */
    public int f22183r;

    /* JADX INFO: renamed from: s */
    public int f22184s;

    /* JADX INFO: renamed from: t */
    public long f22185t;

    /* JADX INFO: renamed from: u */
    public AbstractC5730d f22186u;

    /* JADX INFO: renamed from: U3.a$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f22187a;

        /* JADX INFO: renamed from: b */
        public final long f22188b;

        public a(long j10, long j11) {
            this.f22187a = j10;
            this.f22188b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f22187a == aVar.f22187a && this.f22188b == aVar.f22188b;
        }

        public final int hashCode() {
            return (((int) this.f22187a) * 31) + ((int) this.f22188b);
        }
    }

    /* JADX INFO: renamed from: U3.a$b */
    /* JADX INFO: compiled from: MusicApp */
    public static class b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6584a(C25713N c25713n, int[] iArr, InterfaceC7030d interfaceC7030d, long j10, long j11, long j12, AbstractC6765E abstractC6765E) {
        super(c25713n, iArr);
        C0503Q c0503q = InterfaceC0530j.f1762a;
        if (j12 < j10) {
            C0550x.m1062g("Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j12 = j10;
        }
        this.f22172g = interfaceC7030d;
        this.f22173h = j10 * 1000;
        this.f22174i = j11 * 1000;
        this.f22175j = j12 * 1000;
        this.f22176k = 1279;
        this.f22177l = 719;
        this.f22178m = 0.7f;
        this.f22179n = 0.75f;
        this.f22180o = AbstractC6765E.m9125y(abstractC6765E);
        this.f22181p = c0503q;
        this.f22182q = 1.0f;
        this.f22184s = 0;
        this.f22185t = C16311C.TIME_UNSET;
    }

    /* JADX INFO: renamed from: g */
    public static void m8917g(ArrayList arrayList, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            AbstractC6765E.a aVar = (AbstractC6765E.a) arrayList.get(i10);
            if (aVar != null) {
                aVar.m9111c(new a(j10, jArr[i10]));
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public static long m8918i(List list) {
        if (!list.isEmpty()) {
            AbstractC5730d abstractC5730d = (AbstractC5730d) C5173M.m7511d(list);
            long j10 = abstractC5730d.f19355g;
            if (j10 != C16311C.TIME_UNSET) {
                long j11 = abstractC5730d.f19356h;
                if (j11 != C16311C.TIME_UNSET) {
                    return j11 - j10;
                }
            }
        }
        return C16311C.TIME_UNSET;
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
    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: b */
    public final void mo5345b(long j10, long j11, long j12, List<? extends AbstractC5730d> list, InterfaceC5731e[] interfaceC5731eArr) {
        long jM8918i;
        long chunkEndTimeUs;
        long chunkStartTimeUs;
        int i10;
        C25739r[] c25739rArr;
        int i11;
        C25739r c25739r;
        int iM8919h;
        long jMin;
        int i12;
        int i13;
        long j13 = j12;
        StringBuilder sb2 = new StringBuilder("updateSelectedTrack() ");
        sb2.append(this.f22189a.f88473b);
        sb2.append(" reason: ");
        sb2.append(this.f22184s);
        sb2.append(" playbackPositionUs: ");
        sb2.append(j10);
        C2446B.m3849c(sb2, " bufferedDurationUs: ", j11, " availableDurationUs: ");
        sb2.append(j13);
        C0550x.m1057b(sb2.toString());
        this.f22181p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i14 = this.f22183r;
        int i15 = 0;
        if (i14 >= interfaceC5731eArr.length || !interfaceC5731eArr[i14].next()) {
            int length = interfaceC5731eArr.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    jM8918i = m8918i(list);
                    break;
                }
                InterfaceC5731e interfaceC5731e = interfaceC5731eArr[i16];
                if (interfaceC5731e.next()) {
                    chunkEndTimeUs = interfaceC5731e.getChunkEndTimeUs();
                    chunkStartTimeUs = interfaceC5731e.getChunkStartTimeUs();
                } else {
                    i16++;
                }
            }
            i10 = this.f22184s;
            c25739rArr = this.f22192d;
            if (i10 == 0) {
                this.f22184s = 1;
                this.f22183r = m8919h(jElapsedRealtime, jM8918i);
                C0550x.m1057b("updateSelectedTrack() selectedIndex: " + this.f22183r + " " + c25739rArr[this.f22183r]);
                return;
            }
            i11 = this.f22183r;
            if (list.isEmpty()) {
                c25739r = ((AbstractC5730d) C5173M.m7511d(list)).f19352d;
                while (true) {
                    if (i15 < this.f22190b) {
                        i15 = -1;
                        break;
                    } else if (c25739rArr[i15] == c25739r) {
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
                i10 = ((AbstractC5730d) C5173M.m7511d(list)).f19353e;
                i11 = i15;
            }
            iM8919h = m8919h(jElapsedRealtime, jM8918i);
            if (iM8919h != i11 && !mo8920a(i11, jElapsedRealtime)) {
                C25739r c25739r2 = c25739rArr[i11];
                C25739r c25739r3 = c25739rArr[iM8919h];
                jMin = this.f22173h;
                if (j13 != C16311C.TIME_UNSET) {
                    if (jM8918i != C16311C.TIME_UNSET) {
                        j13 -= jM8918i;
                    }
                    jMin = Math.min((long) (j13 * this.f22179n), jMin);
                }
                i12 = c25739r3.f88842j;
                i13 = c25739r2.f88842j;
                if ((i12 <= i13 && j11 < jMin) || (i12 < i13 && j11 >= this.f22174i)) {
                }
            }
            if (iM8919h != i11) {
                i10 = 3;
            }
            this.f22184s = i10;
            this.f22183r = iM8919h;
            if (i10 == 3 || iM8919h == i11) {
            }
            StringBuilder sbM3981c = C2495e.m3981c(iM8919h, "updateSelectedTrack() SELECTION_REASON_ADAPTIVE newSelectedIndex: ", " ");
            sbM3981c.append(c25739rArr[iM8919h]);
            C0550x.m1057b(sbM3981c.toString());
            return;
        }
        InterfaceC5731e interfaceC5731e2 = interfaceC5731eArr[this.f22183r];
        chunkEndTimeUs = interfaceC5731e2.getChunkEndTimeUs();
        chunkStartTimeUs = interfaceC5731e2.getChunkStartTimeUs();
        jM8918i = chunkEndTimeUs - chunkStartTimeUs;
        i10 = this.f22184s;
        c25739rArr = this.f22192d;
        if (i10 == 0) {
            this.f22184s = 1;
            this.f22183r = m8919h(jElapsedRealtime, jM8918i);
            C0550x.m1057b("updateSelectedTrack() selectedIndex: " + this.f22183r + " " + c25739rArr[this.f22183r]);
            return;
        }
        i11 = this.f22183r;
        if (list.isEmpty()) {
            c25739r = ((AbstractC5730d) C5173M.m7511d(list)).f19352d;
            while (true) {
                if (i15 < this.f22190b) {
                    i15 = -1;
                    break;
                } else {
                    if (c25739rArr[i15] == c25739r) {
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
            i10 = ((AbstractC5730d) C5173M.m7511d(list)).f19353e;
            i11 = i15;
        }
        iM8919h = m8919h(jElapsedRealtime, jM8918i);
        if (iM8919h != i11) {
            C25739r c25739r4 = c25739rArr[i11];
            C25739r c25739r5 = c25739rArr[iM8919h];
            jMin = this.f22173h;
            if (j13 != C16311C.TIME_UNSET) {
                if (jM8918i != C16311C.TIME_UNSET) {
                    j13 -= jM8918i;
                }
                jMin = Math.min((long) (j13 * this.f22179n), jMin);
            }
            i12 = c25739r5.f88842j;
            i13 = c25739r4.f88842j;
            iM8919h = i12 <= i13 ? i11 : i11;
        }
        if (iM8919h != i11) {
            i10 = 3;
        }
        this.f22184s = i10;
        this.f22183r = iM8919h;
        if (i10 == 3) {
        }
    }

    @Override // p422U3.AbstractC6586c, p422U3.InterfaceC6600q
    public final void disable() {
        C0550x.m1057b("disable()");
        this.f22186u = null;
    }

    @Override // p422U3.AbstractC6586c, p422U3.InterfaceC6600q
    public final void enable() {
        C0550x.m1057b("enable()");
        this.f22185t = C16311C.TIME_UNSET;
        this.f22186u = null;
    }

    @Override // p422U3.AbstractC6586c, p422U3.InterfaceC6600q
    public final int evaluateQueueSize(long j10, List<? extends AbstractC5730d> list) {
        int i10;
        int i11;
        this.f22181p.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j11 = this.f22185t;
        if (j11 != C16311C.TIME_UNSET && jElapsedRealtime - j11 < 1000 && (list.isEmpty() || ((AbstractC5730d) C5173M.m7511d(list)).equals(this.f22186u))) {
            return list.size();
        }
        this.f22185t = jElapsedRealtime;
        this.f22186u = list.isEmpty() ? null : (AbstractC5730d) C5173M.m7511d(list);
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long jM957B = C0519d0.m957B(list.get(size - 1).f19355g - j10, this.f22182q);
        long j12 = this.f22175j;
        if (jM957B >= j12) {
            C25739r c25739r = this.f22192d[m8919h(jElapsedRealtime, m8918i(list))];
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC5730d abstractC5730d = list.get(i12);
                C25739r c25739r2 = abstractC5730d.f19352d;
                if (C0519d0.m957B(abstractC5730d.f19355g - j10, this.f22182q) >= j12 && c25739r2.f88842j < c25739r.f88842j && (i10 = c25739r2.f88855w) != -1 && i10 <= this.f22177l && (i11 = c25739r2.f88854v) != -1 && i11 <= this.f22176k && i10 < c25739r.f88855w) {
                    return i12;
                }
            }
        }
        return size;
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectedIndex() {
        return this.f22183r;
    }

    @Override // p422U3.InterfaceC6600q
    public final Object getSelectionData() {
        return null;
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectionReason() {
        return this.f22184s;
    }

    /* JADX INFO: renamed from: h */
    public final int m8919h(long j10, long j11) {
        long bitrateEstimate = (long) (((long) (this.f22172g.getBitrateEstimate() * this.f22178m)) / this.f22182q);
        AbstractC6765E<a> abstractC6765E = this.f22180o;
        if (!abstractC6765E.isEmpty()) {
            int i10 = 1;
            while (i10 < abstractC6765E.size() - 1 && abstractC6765E.get(i10).f22187a < bitrateEstimate) {
                i10++;
            }
            a aVar = abstractC6765E.get(i10 - 1);
            a aVar2 = abstractC6765E.get(i10);
            long j12 = aVar.f22187a;
            float f10 = (bitrateEstimate - j12) / (aVar2.f22187a - j12);
            long j13 = aVar2.f22188b;
            long j14 = aVar.f22188b;
            bitrateEstimate = ((long) (f10 * (j13 - j14))) + j14;
        }
        int i11 = this.f22183r;
        C25739r[] c25739rArr = this.f22192d;
        String str = c25739rArr[i11].f88830U;
        int i12 = this.f22190b;
        if (str != null && !str.isEmpty()) {
            for (int i13 = 0; i13 < i12; i13++) {
                if (j10 == Long.MIN_VALUE || !mo8920a(i13, j10)) {
                    C25739r c25739r = c25739rArr[i13];
                    if (str.equalsIgnoreCase(c25739r.f88830U) && c25739r.f88842j <= bitrateEstimate) {
                        return i13;
                    }
                }
            }
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            if (j10 == Long.MIN_VALUE || !mo8920a(i15, j10)) {
                if (c25739rArr[i15].f88842j <= bitrateEstimate) {
                    return i15;
                }
                i14 = i15;
            }
        }
        return i14;
    }

    @Override // p422U3.AbstractC6586c, p422U3.InterfaceC6600q
    public final void onPlaybackSpeed(float f10) {
        C0550x.m1057b("onPlaybackSpeed() playbackSpeed: " + f10);
        this.f22182q = f10;
    }
}
