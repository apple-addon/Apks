package p378s7;

import A6.m;
import F9.g;
import F9.h;
import G4.A;
import I.W;
import I3.C1283d;
import O1.f;
import V0.C2551q;
import V0.C2558y;

/* JADX INFO: renamed from: s7.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes2.dex */
public final class C6283b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final float f75346g = (float) 0.75d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final float f75347h = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f75348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f75349b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f75350c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f75351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f75352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f75353f;

    public C6283b(long j10, long j11, long j12, int i10, long j13, long j14) {
        this.f75348a = j10;
        this.f75349b = j11;
        this.f75350c = j12;
        this.f75351d = i10;
        this.f75352e = j13;
        this.f75353f = j14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6283b)) {
            return false;
        }
        C6283b c6283b = (C6283b) obj;
        if (!C2558y.c(this.f75348a, c6283b.f75348a) || !C2558y.c(this.f75349b, c6283b.f75349b) || !C2558y.c(this.f75350c, c6283b.f75350c)) {
            return false;
        }
        float f10 = f75346g;
        if (!f.e(f10, f10) || this.f75351d != c6283b.f75351d) {
            return false;
        }
        float f11 = f75347h;
        return f.e(f11, f11) && C2558y.c(this.f75352e, c6283b.f75352e) && C2558y.c(this.f75353f, c6283b.f75353f);
    }

    public final int hashCode() {
        int i10 = C2558y.f23312j;
        return Long.hashCode(this.f75353f) + h.b(g.b(f75347h, W.a(this.f75351d, g.b(f75346g, h.b(h.b(Long.hashCode(this.f75348a) * 31, 31, this.f75349b), 31, this.f75350c), 31), 31), 31), 31, this.f75352e);
    }

    public final String toString() {
        String strI = C2558y.i(this.f75348a);
        String strI2 = C2558y.i(this.f75349b);
        String strI3 = C2558y.i(this.f75350c);
        String strG = f.g(f75346g);
        String strB = C2551q.b(this.f75351d);
        String strG2 = f.g(f75347h);
        String strI4 = C2558y.i(this.f75352e);
        String strI5 = C2558y.i(this.f75353f);
        StringBuilder sbB = m.b("CollectionActionButtonStyle(baseFillColor=", strI, ", topFillColor=", strI2, ", strokeColor=");
        A.c(sbB, strI3, ", strokeWidth=", strG, ", blendMode=");
        A.c(sbB, strB, ", blurRadius=", strG2, ", contentTintColor=");
        return C1283d.e(sbB, strI4, ", contentTrackColor=", strI5, ")");
    }
}
