package p869s7;

import p006A6.C0087m;
import p118F9.C1361g;
import p118F9.C1362h;
import p134G4.C1505A;
import p170I.C2084W;
import p174I3.C2212d;
import p295O1.C4292f;
import p438V0.C7009q;
import p438V0.C7017y;

/* JADX INFO: renamed from: s7.b */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C23094b {

    /* JADX INFO: renamed from: g */
    public static final float f77074g = (float) 0.75d;

    /* JADX INFO: renamed from: h */
    public static final float f77075h = 20;

    /* JADX INFO: renamed from: a */
    public final long f77076a;

    /* JADX INFO: renamed from: b */
    public final long f77077b;

    /* JADX INFO: renamed from: c */
    public final long f77078c;

    /* JADX INFO: renamed from: d */
    public final int f77079d;

    /* JADX INFO: renamed from: e */
    public final long f77080e;

    /* JADX INFO: renamed from: f */
    public final long f77081f;

    public C23094b(long j10, long j11, long j12, int i10, long j13, long j14) {
        this.f77076a = j10;
        this.f77077b = j11;
        this.f77078c = j12;
        this.f77079d = i10;
        this.f77080e = j13;
        this.f77081f = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23094b)) {
            return false;
        }
        C23094b c23094b = (C23094b) obj;
        if (!C7017y.m9470c(this.f77076a, c23094b.f77076a) || !C7017y.m9470c(this.f77077b, c23094b.f77077b) || !C7017y.m9470c(this.f77078c, c23094b.f77078c)) {
            return false;
        }
        float f10 = f77074g;
        if (!C4292f.m6472e(f10, f10) || this.f77079d != c23094b.f77079d) {
            return false;
        }
        float f11 = f77075h;
        return C4292f.m6472e(f11, f11) && C7017y.m9470c(this.f77080e, c23094b.f77080e) && C7017y.m9470c(this.f77081f, c23094b.f77081f);
    }

    public final int hashCode() {
        int i10 = C7017y.f23613j;
        return Long.hashCode(this.f77081f) + C1362h.m2292b(C1361g.m2290b(f77075h, C2084W.m3470a(this.f77079d, C1361g.m2290b(f77074g, C1362h.m2292b(C1362h.m2292b(Long.hashCode(this.f77076a) * 31, 31, this.f77077b), 31, this.f77078c), 31), 31), 31), 31, this.f77080e);
    }

    public final String toString() {
        String strM9476i = C7017y.m9476i(this.f77076a);
        String strM9476i2 = C7017y.m9476i(this.f77077b);
        String strM9476i3 = C7017y.m9476i(this.f77078c);
        String strM6473g = C4292f.m6473g(f77074g);
        String strM9457b = C7009q.m9457b(this.f77079d);
        String strM6473g2 = C4292f.m6473g(f77075h);
        String strM9476i4 = C7017y.m9476i(this.f77080e);
        String strM9476i5 = C7017y.m9476i(this.f77081f);
        StringBuilder sbM226b = C0087m.m226b("CollectionActionButtonStyle(baseFillColor=", strM9476i, ", topFillColor=", strM9476i2, ", strokeColor=");
        C1505A.m2596c(sbM226b, strM9476i3, ", strokeWidth=", strM6473g, ", blendMode=");
        C1505A.m2596c(sbM226b, strM9457b, ", blurRadius=", strM6473g2, ", contentTintColor=");
        return C2212d.m3578e(sbM226b, strM9476i4, ", contentTrackColor=", strM9476i5, ")");
    }
}
