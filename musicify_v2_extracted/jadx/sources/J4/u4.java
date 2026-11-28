package J4;

import android.os.Bundle;
import java.util.Objects;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class u4 {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final z3.F.d f9039k;
    public static final u4 l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f9040m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f9041n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f9042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f9043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f9044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f9045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f9046s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f9047t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f9048u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f9049v;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z3.F.d f9050a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9051b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9052c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9053d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9054e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f9055f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f9056g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f9057h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f9058i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f9059j;

    static {
        z3.F.d dVar = new z3.F.d(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f9039k = dVar;
        l = new u4(dVar, false, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, 0L, 0, 0L, com.google.android.exoplayer2.C.TIME_UNSET, com.google.android.exoplayer2.C.TIME_UNSET, 0L);
        int i10 = C3.d0.f1720a;
        f9040m = Integer.toString(0, 36);
        f9041n = Integer.toString(1, 36);
        f9042o = Integer.toString(2, 36);
        f9043p = Integer.toString(3, 36);
        f9044q = Integer.toString(4, 36);
        f9045r = Integer.toString(5, 36);
        f9046s = Integer.toString(6, 36);
        f9047t = Integer.toString(7, 36);
        f9048u = Integer.toString(8, 36);
        f9049v = Integer.toString(9, 36);
    }

    public u4(z3.F.d dVar, boolean z10, long j10, long j11, long j12, int i10, long j13, long j14, long j15, long j16) {
        F3.m.n(z10 == (dVar.f86476h != -1));
        this.f9050a = dVar;
        this.f9051b = z10;
        this.f9052c = j10;
        this.f9053d = j11;
        this.f9054e = j12;
        this.f9055f = i10;
        this.f9056g = j13;
        this.f9057h = j14;
        this.f9058i = j15;
        this.f9059j = j16;
    }

    public static u4 b(int i10, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f9040m);
        return new u4(bundle2 == null ? f9039k : z3.F.d.c(i10, bundle2), bundle.getBoolean(f9041n, false), bundle.getLong(f9042o, com.google.android.exoplayer2.C.TIME_UNSET), bundle.getLong(f9043p, com.google.android.exoplayer2.C.TIME_UNSET), bundle.getLong(f9044q, 0L), bundle.getInt(f9045r, 0), bundle.getLong(f9046s, 0L), bundle.getLong(f9047t, com.google.android.exoplayer2.C.TIME_UNSET), bundle.getLong(f9048u, com.google.android.exoplayer2.C.TIME_UNSET), bundle.getLong(f9049v, 0L));
    }

    public final u4 a(boolean z10, boolean z11) {
        if (z10 && z11) {
            return this;
        }
        return new u4(this.f9050a.b(z10, z11), z10 && this.f9051b, this.f9052c, z10 ? this.f9053d : com.google.android.exoplayer2.C.TIME_UNSET, z10 ? this.f9054e : 0L, z10 ? this.f9055f : 0, z10 ? this.f9056g : 0L, z10 ? this.f9057h : com.google.android.exoplayer2.C.TIME_UNSET, z10 ? this.f9058i : com.google.android.exoplayer2.C.TIME_UNSET, z10 ? this.f9059j : 0L);
    }

    public final Bundle c(int i10) {
        Bundle bundle = new Bundle();
        z3.F.d dVar = this.f9050a;
        if (i10 < 3 || !f9039k.a(dVar)) {
            bundle.putBundle(f9040m, dVar.d(i10));
        }
        boolean z10 = this.f9051b;
        if (z10) {
            bundle.putBoolean(f9041n, z10);
        }
        long j10 = this.f9052c;
        if (j10 != com.google.android.exoplayer2.C.TIME_UNSET) {
            bundle.putLong(f9042o, j10);
        }
        long j11 = this.f9053d;
        if (j11 != com.google.android.exoplayer2.C.TIME_UNSET) {
            bundle.putLong(f9043p, j11);
        }
        long j12 = this.f9054e;
        if (i10 < 3 || j12 != 0) {
            bundle.putLong(f9044q, j12);
        }
        int i11 = this.f9055f;
        if (i11 != 0) {
            bundle.putInt(f9045r, i11);
        }
        long j13 = this.f9056g;
        if (j13 != 0) {
            bundle.putLong(f9046s, j13);
        }
        long j14 = this.f9057h;
        if (j14 != com.google.android.exoplayer2.C.TIME_UNSET) {
            bundle.putLong(f9047t, j14);
        }
        long j15 = this.f9058i;
        if (j15 != com.google.android.exoplayer2.C.TIME_UNSET) {
            bundle.putLong(f9048u, j15);
        }
        long j16 = this.f9059j;
        if (i10 >= 3 && j16 == 0) {
            return bundle;
        }
        bundle.putLong(f9049v, j16);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u4.class == obj.getClass()) {
            u4 u4Var = (u4) obj;
            if (this.f9052c == u4Var.f9052c && this.f9050a.equals(u4Var.f9050a) && this.f9051b == u4Var.f9051b && this.f9053d == u4Var.f9053d && this.f9054e == u4Var.f9054e && this.f9055f == u4Var.f9055f && this.f9056g == u4Var.f9056g && this.f9057h == u4Var.f9057h && this.f9058i == u4Var.f9058i && this.f9059j == u4Var.f9059j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9050a, Boolean.valueOf(this.f9051b));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        z3.F.d dVar = this.f9050a;
        sb2.append(dVar.f86470b);
        sb2.append(", periodIndex=");
        sb2.append(dVar.f86473e);
        sb2.append(", positionMs=");
        sb2.append(dVar.f86474f);
        sb2.append(", contentPositionMs=");
        sb2.append(dVar.f86475g);
        sb2.append(", adGroupIndex=");
        sb2.append(dVar.f86476h);
        sb2.append(", adIndexInAdGroup=");
        sb2.append(dVar.f86477i);
        sb2.append("}, isPlayingAd=");
        sb2.append(this.f9051b);
        sb2.append(", eventTimeMs=");
        sb2.append(this.f9052c);
        sb2.append(", durationMs=");
        sb2.append(this.f9053d);
        sb2.append(", bufferedPositionMs=");
        sb2.append(this.f9054e);
        sb2.append(", bufferedPercentage=");
        sb2.append(this.f9055f);
        sb2.append(", totalBufferedDurationMs=");
        sb2.append(this.f9056g);
        sb2.append(", currentLiveOffsetMs=");
        sb2.append(this.f9057h);
        sb2.append(", contentDurationMs=");
        sb2.append(this.f9058i);
        sb2.append(", contentBufferedPositionMs=");
        return F9.k.b(this.f9059j, "}", sb2);
    }
}
