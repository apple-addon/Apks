package U3;

import C3.d0;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p509z3.N;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final N f21909a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21910b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int[] f21911c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p509z3.r[] f21912d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long[] f21913e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f21914f;

    public c(N n10, int[] iArr) {
        int i10 = 0;
        F3.m.y(iArr.length > 0);
        n10.getClass();
        this.f21909a = n10;
        int length = iArr.length;
        this.f21910b = length;
        this.f21912d = new p509z3.r[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f21912d[i11] = n10.f86553d[iArr[i11]];
        }
        Arrays.sort(this.f21912d, new b());
        this.f21911c = new int[this.f21910b];
        while (true) {
            int i12 = this.f21910b;
            if (i10 >= i12) {
                this.f21913e = new long[i12];
                return;
            } else {
                this.f21911c[i10] = n10.b(this.f21912d[i10]);
                i10++;
            }
        }
    }

    @Override // U3.q
    public final boolean a(int i10, long j10) {
        return this.f21913e[i10] > j10;
    }

    @Override // U3.q
    public final boolean c(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zA = a(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f21910b && !zA) {
            zA = (i11 == i10 || a(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zA) {
            return false;
        }
        long[] jArr = this.f21913e;
        jArr[i10] = Math.max(jArr[i10], d0.a(jElapsedRealtime, j10));
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            c cVar = (c) obj;
            if (this.f21909a.equals(cVar.f21909a) && Arrays.equals(this.f21911c, cVar.f21911c)) {
                return true;
            }
        }
        return false;
    }

    @Override // U3.q
    public int evaluateQueueSize(long j10, List<? extends S3.d> list) {
        return list.size();
    }

    @Override // U3.u
    public final p509z3.r getFormat(int i10) {
        return this.f21912d[i10];
    }

    @Override // U3.u
    public final int getIndexInTrackGroup(int i10) {
        return this.f21911c[i10];
    }

    @Override // U3.q
    public final p509z3.r getSelectedFormat() {
        return this.f21912d[getSelectedIndex()];
    }

    @Override // U3.q
    public final int getSelectedIndexInTrackGroup() {
        return this.f21911c[getSelectedIndex()];
    }

    @Override // U3.u
    public final N getTrackGroup() {
        return this.f21909a;
    }

    public final int hashCode() {
        if (this.f21914f == 0) {
            this.f21914f = Arrays.hashCode(this.f21911c) + (System.identityHashCode(this.f21909a) * 31);
        }
        return this.f21914f;
    }

    @Override // U3.u
    public final int indexOf(int i10) {
        for (int i11 = 0; i11 < this.f21910b; i11++) {
            if (this.f21911c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // U3.u
    public final int length() {
        return this.f21911c.length;
    }

    @Override // U3.q
    public void disable() {
    }

    @Override // U3.q
    public void enable() {
    }

    @Override // U3.q
    public final void e(boolean z10) {
    }

    @Override // U3.q
    public void onPlaybackSpeed(float f10) {
    }
}
