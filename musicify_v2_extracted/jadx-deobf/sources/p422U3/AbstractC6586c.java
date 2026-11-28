package p422U3;

import android.os.SystemClock;
import java.util.Arrays;
import java.util.List;
import p047C3.C0519d0;
import p112F3.C1255m;
import p381S3.AbstractC5730d;
import p987z3.C25713N;
import p987z3.C25739r;

/* JADX INFO: renamed from: U3.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6586c implements InterfaceC6600q {

    /* JADX INFO: renamed from: a */
    public final C25713N f22189a;

    /* JADX INFO: renamed from: b */
    public final int f22190b;

    /* JADX INFO: renamed from: c */
    public final int[] f22191c;

    /* JADX INFO: renamed from: d */
    public final C25739r[] f22192d;

    /* JADX INFO: renamed from: e */
    public final long[] f22193e;

    /* JADX INFO: renamed from: f */
    public int f22194f;

    public AbstractC6586c(C25713N c25713n, int[] iArr) {
        int i10 = 0;
        C1255m.m2211y(iArr.length > 0);
        c25713n.getClass();
        this.f22189a = c25713n;
        int length = iArr.length;
        this.f22190b = length;
        this.f22192d = new C25739r[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f22192d[i11] = c25713n.f88475d[iArr[i11]];
        }
        Arrays.sort(this.f22192d, new C6585b());
        this.f22191c = new int[this.f22190b];
        while (true) {
            int i12 = this.f22190b;
            if (i10 >= i12) {
                this.f22193e = new long[i12];
                return;
            } else {
                this.f22191c[i10] = c25713n.m32106b(this.f22192d[i10]);
                i10++;
            }
        }
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: a */
    public final boolean mo8920a(int i10, long j10) {
        return this.f22193e[i10] > j10;
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: c */
    public final boolean mo8921c(int i10, long j10) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean zMo8920a = mo8920a(i10, jElapsedRealtime);
        int i11 = 0;
        while (i11 < this.f22190b && !zMo8920a) {
            zMo8920a = (i11 == i10 || mo8920a(i11, jElapsedRealtime)) ? false : true;
            i11++;
        }
        if (!zMo8920a) {
            return false;
        }
        long[] jArr = this.f22193e;
        jArr[i10] = Math.max(jArr[i10], C0519d0.m982a(jElapsedRealtime, j10));
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            AbstractC6586c abstractC6586c = (AbstractC6586c) obj;
            if (this.f22189a.equals(abstractC6586c.f22189a) && Arrays.equals(this.f22191c, abstractC6586c.f22191c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p422U3.InterfaceC6600q
    public int evaluateQueueSize(long j10, List<? extends AbstractC5730d> list) {
        return list.size();
    }

    @Override // p422U3.InterfaceC6604u
    public final C25739r getFormat(int i10) {
        return this.f22192d[i10];
    }

    @Override // p422U3.InterfaceC6604u
    public final int getIndexInTrackGroup(int i10) {
        return this.f22191c[i10];
    }

    @Override // p422U3.InterfaceC6600q
    public final C25739r getSelectedFormat() {
        return this.f22192d[getSelectedIndex()];
    }

    @Override // p422U3.InterfaceC6600q
    public final int getSelectedIndexInTrackGroup() {
        return this.f22191c[getSelectedIndex()];
    }

    @Override // p422U3.InterfaceC6604u
    public final C25713N getTrackGroup() {
        return this.f22189a;
    }

    public final int hashCode() {
        if (this.f22194f == 0) {
            this.f22194f = Arrays.hashCode(this.f22191c) + (System.identityHashCode(this.f22189a) * 31);
        }
        return this.f22194f;
    }

    @Override // p422U3.InterfaceC6604u
    public final int indexOf(int i10) {
        for (int i11 = 0; i11 < this.f22190b; i11++) {
            if (this.f22191c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // p422U3.InterfaceC6604u
    public final int length() {
        return this.f22191c.length;
    }

    @Override // p422U3.InterfaceC6600q
    public void disable() {
    }

    @Override // p422U3.InterfaceC6600q
    public void enable() {
    }

    @Override // p422U3.InterfaceC6600q
    /* JADX INFO: renamed from: e */
    public final void mo8922e(boolean z10) {
    }

    @Override // p422U3.InterfaceC6600q
    public void onPlaybackSpeed(float f10) {
    }
}
