package R3;

import Uf.l0;
import java.util.List;

/* JADX INFO: renamed from: R3.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C1858h implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l0 f16756a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16757b;

    /* JADX INFO: renamed from: R3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements K {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final K f16758a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uf.E<Integer> f16759b;

        public a(K k10, List<Integer> list) {
            this.f16758a = k10;
            this.f16759b = Uf.E.y(list);
        }

        @Override // R3.K
        public final boolean a(androidx.media3.exoplayer.f fVar) {
            return this.f16758a.a(fVar);
        }

        @Override // R3.K
        public final long getBufferedPositionUs() {
            return this.f16758a.getBufferedPositionUs();
        }

        @Override // R3.K
        public final long getNextLoadPositionUs() {
            return this.f16758a.getNextLoadPositionUs();
        }

        @Override // R3.K
        public final boolean isLoading() {
            return this.f16758a.isLoading();
        }

        @Override // R3.K
        public final void reevaluateBuffer(long j10) {
            this.f16758a.reevaluateBuffer(j10);
        }
    }

    public C1858h(List<? extends K> list, List<List<Integer>> list2) {
        Uf.E.b bVar = Uf.E.f22670b;
        Uf.E.a aVar = new Uf.E.a();
        F3.m.n(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVar.c(new a(list.get(i10), list2.get(i10)));
        }
        this.f16756a = aVar.g();
        this.f16757b = com.google.android.exoplayer2.C.TIME_UNSET;
    }

    @Override // R3.K
    public final boolean a(androidx.media3.exoplayer.f fVar) {
        boolean zA;
        boolean z10 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z10;
            }
            int i10 = 0;
            zA = false;
            while (true) {
                l0 l0Var = this.f16756a;
                if (i10 >= l0Var.f22822d) {
                    break;
                }
                long nextLoadPositionUs2 = ((a) l0Var.get(i10)).f16758a.getNextLoadPositionUs();
                boolean z11 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= fVar.f31985a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z11) {
                    zA |= ((a) l0Var.get(i10)).f16758a.a(fVar);
                }
                i10++;
            }
            z10 |= zA;
        } while (zA);
        return z10;
    }

    @Override // R3.K
    public final long getBufferedPositionUs() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            l0 l0Var = this.f16756a;
            if (i10 >= l0Var.f22822d) {
                break;
            }
            a aVar = (a) l0Var.get(i10);
            long bufferedPositionUs = aVar.f16758a.getBufferedPositionUs();
            Uf.E<Integer> e10 = aVar.f16759b;
            if ((e10.contains(1) || e10.contains(2) || e10.contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
            i10++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f16757b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f16757b;
        return j10 != com.google.android.exoplayer2.C.TIME_UNSET ? j10 : jMin2;
    }

    @Override // R3.K
    public final long getNextLoadPositionUs() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            l0 l0Var = this.f16756a;
            if (i10 >= l0Var.f22822d) {
                break;
            }
            long nextLoadPositionUs = ((a) l0Var.get(i10)).f16758a.getNextLoadPositionUs();
            if (nextLoadPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, nextLoadPositionUs);
            }
            i10++;
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // R3.K
    public final boolean isLoading() {
        int i10 = 0;
        while (true) {
            l0 l0Var = this.f16756a;
            if (i10 >= l0Var.f22822d) {
                return false;
            }
            if (((a) l0Var.get(i10)).f16758a.isLoading()) {
                return true;
            }
            i10++;
        }
    }

    @Override // R3.K
    public final void reevaluateBuffer(long j10) {
        int i10 = 0;
        while (true) {
            l0 l0Var = this.f16756a;
            if (i10 >= l0Var.f22822d) {
                return;
            }
            ((a) l0Var.get(i10)).reevaluateBuffer(j10);
            i10++;
        }
    }
}
