package p521Z3;

import p047C3.C0519d0;
import p047C3.C0551y;
import p112F3.C1255m;

/* JADX INFO: renamed from: Z3.C */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8173C implements InterfaceC8176F {

    /* JADX INFO: renamed from: a */
    public final C0551y f28353a;

    /* JADX INFO: renamed from: b */
    public final C0551y f28354b;

    /* JADX INFO: renamed from: c */
    public long f28355c;

    public C8173C(long j10, long[] jArr, long[] jArr2) {
        C1255m.m2200n(jArr.length == jArr2.length);
        int length = jArr2.length;
        if (length <= 0 || jArr2[0] <= 0) {
            this.f28353a = new C0551y(length);
            this.f28354b = new C0551y(length);
        } else {
            int i10 = length + 1;
            C0551y c0551y = new C0551y(i10);
            this.f28353a = c0551y;
            C0551y c0551y2 = new C0551y(i10);
            this.f28354b = c0551y2;
            c0551y.m1064a(0L);
            c0551y2.m1064a(0L);
        }
        this.f28353a.m1065b(jArr);
        this.f28354b.m1065b(jArr2);
        this.f28355c = j10;
    }

    @Override // p521Z3.InterfaceC8176F
    public final long getDurationUs() {
        return this.f28355c;
    }

    @Override // p521Z3.InterfaceC8176F
    public final InterfaceC8176F.a getSeekPoints(long j10) {
        C0551y c0551y = this.f28354b;
        if (c0551y.f1827a == 0) {
            C8177G c8177g = C8177G.f28375c;
            return new InterfaceC8176F.a(c8177g, c8177g);
        }
        int iM986c = C0519d0.m986c(c0551y, j10);
        long jM1066c = c0551y.m1066c(iM986c);
        C0551y c0551y2 = this.f28353a;
        C8177G c8177g2 = new C8177G(jM1066c, c0551y2.m1066c(iM986c));
        if (jM1066c == j10 || iM986c == c0551y.f1827a - 1) {
            return new InterfaceC8176F.a(c8177g2, c8177g2);
        }
        int i10 = iM986c + 1;
        return new InterfaceC8176F.a(c8177g2, new C8177G(c0551y.m1066c(i10), c0551y2.m1066c(i10)));
    }

    @Override // p521Z3.InterfaceC8176F
    public final boolean isSeekable() {
        return this.f28354b.f1827a > 0;
    }
}
