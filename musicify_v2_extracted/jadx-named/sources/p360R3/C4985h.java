package p360R3;

import androidx.media3.exoplayer.C9229f;
import com.google.android.exoplayer2.C16311C;
import java.util.List;
import p112F3.C1255m;
import p434Uf.AbstractC6765E;
import p434Uf.C6809l0;

/* JADX INFO: renamed from: R3.h */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C4985h implements InterfaceC4967K {

    /* JADX INFO: renamed from: a */
    public final C6809l0 f16968a;

    /* JADX INFO: renamed from: b */
    public long f16969b;

    /* JADX INFO: renamed from: R3.h$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a implements InterfaceC4967K {

        /* JADX INFO: renamed from: a */
        public final InterfaceC4967K f16970a;

        /* JADX INFO: renamed from: b */
        public final AbstractC6765E<Integer> f16971b;

        public a(InterfaceC4967K interfaceC4967K, List<Integer> list) {
            this.f16970a = interfaceC4967K;
            this.f16971b = AbstractC6765E.m9125y(list);
        }

        @Override // p360R3.InterfaceC4967K
        /* JADX INFO: renamed from: a */
        public final boolean mo5351a(C9229f c9229f) {
            return this.f16970a.mo5351a(c9229f);
        }

        @Override // p360R3.InterfaceC4967K
        public final long getBufferedPositionUs() {
            return this.f16970a.getBufferedPositionUs();
        }

        @Override // p360R3.InterfaceC4967K
        public final long getNextLoadPositionUs() {
            return this.f16970a.getNextLoadPositionUs();
        }

        @Override // p360R3.InterfaceC4967K
        public final boolean isLoading() {
            return this.f16970a.isLoading();
        }

        @Override // p360R3.InterfaceC4967K
        public final void reevaluateBuffer(long j10) {
            this.f16970a.reevaluateBuffer(j10);
        }
    }

    public C4985h(List<? extends InterfaceC4967K> list, List<List<Integer>> list2) {
        AbstractC6765E.b bVar = AbstractC6765E.f22962b;
        AbstractC6765E.a aVar = new AbstractC6765E.a();
        C1255m.m2200n(list.size() == list2.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            aVar.m9111c(new a(list.get(i10), list2.get(i10)));
        }
        this.f16968a = aVar.m9128g();
        this.f16969b = C16311C.TIME_UNSET;
    }

    @Override // p360R3.InterfaceC4967K
    /* JADX INFO: renamed from: a */
    public final boolean mo5351a(C9229f c9229f) {
        boolean zMo5351a;
        boolean z10 = false;
        do {
            long nextLoadPositionUs = getNextLoadPositionUs();
            if (nextLoadPositionUs == Long.MIN_VALUE) {
                return z10;
            }
            int i10 = 0;
            zMo5351a = false;
            while (true) {
                C6809l0 c6809l0 = this.f16968a;
                if (i10 >= c6809l0.f23114d) {
                    break;
                }
                long nextLoadPositionUs2 = ((a) c6809l0.get(i10)).f16970a.getNextLoadPositionUs();
                boolean z11 = nextLoadPositionUs2 != Long.MIN_VALUE && nextLoadPositionUs2 <= c9229f.f32461a;
                if (nextLoadPositionUs2 == nextLoadPositionUs || z11) {
                    zMo5351a |= ((a) c6809l0.get(i10)).f16970a.mo5351a(c9229f);
                }
                i10++;
            }
            z10 |= zMo5351a;
        } while (zMo5351a);
        return z10;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getBufferedPositionUs() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        long jMin2 = Long.MAX_VALUE;
        while (true) {
            C6809l0 c6809l0 = this.f16968a;
            if (i10 >= c6809l0.f23114d) {
                break;
            }
            a aVar = (a) c6809l0.get(i10);
            long bufferedPositionUs = aVar.f16970a.getBufferedPositionUs();
            AbstractC6765E<Integer> abstractC6765E = aVar.f16971b;
            if ((abstractC6765E.contains(1) || abstractC6765E.contains(2) || abstractC6765E.contains(4)) && bufferedPositionUs != Long.MIN_VALUE) {
                jMin = Math.min(jMin, bufferedPositionUs);
            }
            if (bufferedPositionUs != Long.MIN_VALUE) {
                jMin2 = Math.min(jMin2, bufferedPositionUs);
            }
            i10++;
        }
        if (jMin != Long.MAX_VALUE) {
            this.f16969b = jMin;
            return jMin;
        }
        if (jMin2 == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        long j10 = this.f16969b;
        return j10 != C16311C.TIME_UNSET ? j10 : jMin2;
    }

    @Override // p360R3.InterfaceC4967K
    public final long getNextLoadPositionUs() {
        int i10 = 0;
        long jMin = Long.MAX_VALUE;
        while (true) {
            C6809l0 c6809l0 = this.f16968a;
            if (i10 >= c6809l0.f23114d) {
                break;
            }
            long nextLoadPositionUs = ((a) c6809l0.get(i10)).f16970a.getNextLoadPositionUs();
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

    @Override // p360R3.InterfaceC4967K
    public final boolean isLoading() {
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = this.f16968a;
            if (i10 >= c6809l0.f23114d) {
                return false;
            }
            if (((a) c6809l0.get(i10)).f16970a.isLoading()) {
                return true;
            }
            i10++;
        }
    }

    @Override // p360R3.InterfaceC4967K
    public final void reevaluateBuffer(long j10) {
        int i10 = 0;
        while (true) {
            C6809l0 c6809l0 = this.f16968a;
            if (i10 >= c6809l0.f23114d) {
                return;
            }
            ((a) c6809l0.get(i10)).reevaluateBuffer(j10);
            i10++;
        }
    }
}
