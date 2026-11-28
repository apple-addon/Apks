package p195J3;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.exoplayer.C9200c;
import java.util.Objects;
import p174I3.C2214e;
import p360R3.C4997t;
import p360R3.InterfaceC4999v;
import p987z3.AbstractC25712M;
import p987z3.C25703D;
import p987z3.C25721W;
import p987z3.C25738q;

/* JADX INFO: renamed from: J3.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC2489b {

    /* JADX INFO: renamed from: J3.b$a */
    /* JADX INFO: compiled from: MusicApp */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f8040a;

        /* JADX INFO: renamed from: b */
        public final AbstractC25712M f8041b;

        /* JADX INFO: renamed from: c */
        public final int f8042c;

        /* JADX INFO: renamed from: d */
        public final InterfaceC4999v.b f8043d;

        /* JADX INFO: renamed from: e */
        public final long f8044e;

        /* JADX INFO: renamed from: f */
        public final AbstractC25712M f8045f;

        /* JADX INFO: renamed from: g */
        public final int f8046g;

        /* JADX INFO: renamed from: h */
        public final InterfaceC4999v.b f8047h;

        /* JADX INFO: renamed from: i */
        public final long f8048i;

        /* JADX INFO: renamed from: j */
        public final long f8049j;

        public a(long j10, AbstractC25712M abstractC25712M, int i10, InterfaceC4999v.b bVar, long j11, AbstractC25712M abstractC25712M2, int i11, InterfaceC4999v.b bVar2, long j12, long j13) {
            this.f8040a = j10;
            this.f8041b = abstractC25712M;
            this.f8042c = i10;
            this.f8043d = bVar;
            this.f8044e = j11;
            this.f8045f = abstractC25712M2;
            this.f8046g = i11;
            this.f8047h = bVar2;
            this.f8048i = j12;
            this.f8049j = j13;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && a.class == obj.getClass()) {
                a aVar = (a) obj;
                if (this.f8040a == aVar.f8040a && this.f8042c == aVar.f8042c && this.f8044e == aVar.f8044e && this.f8046g == aVar.f8046g && this.f8048i == aVar.f8048i && this.f8049j == aVar.f8049j && Objects.equals(this.f8041b, aVar.f8041b) && Objects.equals(this.f8043d, aVar.f8043d) && Objects.equals(this.f8045f, aVar.f8045f) && Objects.equals(this.f8047h, aVar.f8047h)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(Long.valueOf(this.f8040a), this.f8041b, Integer.valueOf(this.f8042c), this.f8043d, Long.valueOf(this.f8044e), this.f8045f, Integer.valueOf(this.f8046g), this.f8047h, Long.valueOf(this.f8048i), Long.valueOf(this.f8049j));
        }
    }

    /* JADX INFO: renamed from: J3.b$b */
    /* JADX INFO: compiled from: MusicApp */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public final C25738q f8050a;

        /* JADX INFO: renamed from: b */
        public final SparseArray<a> f8051b;

        public b(C25738q c25738q, SparseArray<a> sparseArray) {
            this.f8050a = c25738q;
            SparseBooleanArray sparseBooleanArray = c25738q.f88763a;
            SparseArray<a> sparseArray2 = new SparseArray<>(sparseBooleanArray.size());
            for (int i10 = 0; i10 < sparseBooleanArray.size(); i10++) {
                int iM32149b = c25738q.m32149b(i10);
                a aVar = sparseArray.get(iM32149b);
                aVar.getClass();
                sparseArray2.append(iM32149b, aVar);
            }
            this.f8051b = sparseArray2;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m3970a(int i10) {
            return this.f8050a.f88763a.get(i10);
        }
    }

    /* JADX INFO: renamed from: a */
    default void mo3935a(C2214e c2214e) {
    }

    /* JADX INFO: renamed from: d */
    default void mo3938d(C4997t c4997t) {
    }

    default void onPlayerError(C25703D c25703d) {
    }

    default void onPositionDiscontinuity(int i10) {
    }

    default void onVideoSizeChanged(C25721W c25721w) {
    }

    /* JADX INFO: renamed from: b */
    default void mo3936b(a aVar, C4997t c4997t) {
    }

    /* JADX INFO: renamed from: e */
    default void mo3939e(C9200c c9200c, b bVar) {
    }

    /* JADX INFO: renamed from: c */
    default void mo3937c(a aVar, int i10, long j10) {
    }
}
