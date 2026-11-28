package p866s4;

import p047C3.C0519d0;
import p521Z3.C8177G;
import p521Z3.InterfaceC8176F;

/* JADX INFO: renamed from: s4.g */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C23026g implements InterfaceC23025f {

    /* JADX INFO: renamed from: a */
    public final long[] f76943a;

    /* JADX INFO: renamed from: b */
    public final long[] f76944b;

    /* JADX INFO: renamed from: c */
    public final long f76945c;

    /* JADX INFO: renamed from: d */
    public final long f76946d;

    /* JADX INFO: renamed from: e */
    public final int f76947e;

    public C23026g(long[] jArr, long[] jArr2, long j10, long j11, long j12, int i10) {
        this.f76943a = jArr;
        this.f76944b = jArr2;
        this.f76945c = j10;
        this.f76946d = j12;
        this.f76947e = i10;
    }

    @Override // p866s4.InterfaceC23025f
    /* JADX INFO: renamed from: b */
    public final int mo29351b() {
        return this.f76947e;
    }

    @Override // p866s4.InterfaceC23025f
    public final long getDataEndPosition() {
        return this.f76946d;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f76945c;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        long[] jArr = this.f76943a;
        int iM992f = C0519d0.m992f(jArr, j10, true);
        long j11 = jArr[iM992f];
        long[] jArr2 = this.f76944b;
        C8177G c8177g = new C8177G(j11, jArr2[iM992f]);
        if (j11 >= j10 || iM992f == jArr.length - 1) {
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int i10 = iM992f + 1;
        return new InterfaceC8176F.a(c8177g, new C8177G(jArr[i10], jArr2[i10]));
    }

    @Override // p866s4.InterfaceC23025f
    public final long getTimeUs(long j10) {
        return this.f76943a[C0519d0.m992f(this.f76944b, j10, true)];
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return true;
    }
}
