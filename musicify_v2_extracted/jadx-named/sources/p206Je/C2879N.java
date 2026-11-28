package p206Je;

import java.util.Arrays;

/* JADX INFO: renamed from: Je.N */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes4.dex */
public final class C2879N extends AbstractC2881P {

    /* JADX INFO: renamed from: a */
    public final long f9456a;

    public C2879N(long j10) {
        this.f9456a = j10;
    }

    @Override // p206Je.AbstractC2881P
    /* JADX INFO: renamed from: a */
    public final int mo4726a() {
        return ((this.f9456a >= 0 ? 0 : 32) >> 5) & 7;
    }

    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        AbstractC2881P abstractC2881P = (AbstractC2881P) obj;
        if (mo4726a() != abstractC2881P.mo4726a()) {
            return mo4726a() - abstractC2881P.mo4726a();
        }
        long jAbs = Math.abs(this.f9456a);
        long jAbs2 = Math.abs(((C2879N) abstractC2881P).f9456a);
        if (jAbs < jAbs2) {
            return -1;
        }
        return jAbs > jAbs2 ? 1 : 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && C2879N.class == obj.getClass() && this.f9456a == ((C2879N) obj).f9456a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(mo4726a()), Long.valueOf(this.f9456a)});
    }

    public final String toString() {
        return Long.toString(this.f9456a);
    }
}
