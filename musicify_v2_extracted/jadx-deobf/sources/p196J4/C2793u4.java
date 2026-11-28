package p196J4;

import android.os.Bundle;
import com.google.android.exoplayer2.C16311C;
import java.util.Objects;
import p047C3.C0519d0;
import p112F3.C1255m;
import p118F9.C1365k;
import p987z3.InterfaceC25705F;

/* JADX INFO: renamed from: J4.u4 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C2793u4 {

    /* JADX INFO: renamed from: k */
    public static final InterfaceC25705F.d f9148k;

    /* JADX INFO: renamed from: l */
    public static final C2793u4 f9149l;

    /* JADX INFO: renamed from: m */
    public static final String f9150m;

    /* JADX INFO: renamed from: n */
    public static final String f9151n;

    /* JADX INFO: renamed from: o */
    public static final String f9152o;

    /* JADX INFO: renamed from: p */
    public static final String f9153p;

    /* JADX INFO: renamed from: q */
    public static final String f9154q;

    /* JADX INFO: renamed from: r */
    public static final String f9155r;

    /* JADX INFO: renamed from: s */
    public static final String f9156s;

    /* JADX INFO: renamed from: t */
    public static final String f9157t;

    /* JADX INFO: renamed from: u */
    public static final String f9158u;

    /* JADX INFO: renamed from: v */
    public static final String f9159v;

    /* JADX INFO: renamed from: a */
    public final InterfaceC25705F.d f9160a;

    /* JADX INFO: renamed from: b */
    public final boolean f9161b;

    /* JADX INFO: renamed from: c */
    public final long f9162c;

    /* JADX INFO: renamed from: d */
    public final long f9163d;

    /* JADX INFO: renamed from: e */
    public final long f9164e;

    /* JADX INFO: renamed from: f */
    public final int f9165f;

    /* JADX INFO: renamed from: g */
    public final long f9166g;

    /* JADX INFO: renamed from: h */
    public final long f9167h;

    /* JADX INFO: renamed from: i */
    public final long f9168i;

    /* JADX INFO: renamed from: j */
    public final long f9169j;

    static {
        InterfaceC25705F.d dVar = new InterfaceC25705F.d(null, 0, null, null, 0, 0L, 0L, -1, -1);
        f9148k = dVar;
        f9149l = new C2793u4(dVar, false, C16311C.TIME_UNSET, C16311C.TIME_UNSET, 0L, 0, 0L, C16311C.TIME_UNSET, C16311C.TIME_UNSET, 0L);
        int i10 = C0519d0.f1713a;
        f9150m = Integer.toString(0, 36);
        f9151n = Integer.toString(1, 36);
        f9152o = Integer.toString(2, 36);
        f9153p = Integer.toString(3, 36);
        f9154q = Integer.toString(4, 36);
        f9155r = Integer.toString(5, 36);
        f9156s = Integer.toString(6, 36);
        f9157t = Integer.toString(7, 36);
        f9158u = Integer.toString(8, 36);
        f9159v = Integer.toString(9, 36);
    }

    public C2793u4(InterfaceC25705F.d dVar, boolean z10, long j10, long j11, long j12, int i10, long j13, long j14, long j15, long j16) {
        C1255m.m2200n(z10 == (dVar.f88395h != -1));
        this.f9160a = dVar;
        this.f9161b = z10;
        this.f9162c = j10;
        this.f9163d = j11;
        this.f9164e = j12;
        this.f9165f = i10;
        this.f9166g = j13;
        this.f9167h = j14;
        this.f9168i = j15;
        this.f9169j = j16;
    }

    /* JADX INFO: renamed from: b */
    public static C2793u4 m4650b(int i10, Bundle bundle) {
        Bundle bundle2 = bundle.getBundle(f9150m);
        return new C2793u4(bundle2 == null ? f9148k : InterfaceC25705F.d.m32082c(i10, bundle2), bundle.getBoolean(f9151n, false), bundle.getLong(f9152o, C16311C.TIME_UNSET), bundle.getLong(f9153p, C16311C.TIME_UNSET), bundle.getLong(f9154q, 0L), bundle.getInt(f9155r, 0), bundle.getLong(f9156s, 0L), bundle.getLong(f9157t, C16311C.TIME_UNSET), bundle.getLong(f9158u, C16311C.TIME_UNSET), bundle.getLong(f9159v, 0L));
    }

    /* JADX INFO: renamed from: a */
    public final C2793u4 m4651a(boolean z10, boolean z11) {
        if (z10 && z11) {
            return this;
        }
        return new C2793u4(this.f9160a.m32084b(z10, z11), z10 && this.f9161b, this.f9162c, z10 ? this.f9163d : C16311C.TIME_UNSET, z10 ? this.f9164e : 0L, z10 ? this.f9165f : 0, z10 ? this.f9166g : 0L, z10 ? this.f9167h : C16311C.TIME_UNSET, z10 ? this.f9168i : C16311C.TIME_UNSET, z10 ? this.f9169j : 0L);
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m4652c(int i10) {
        Bundle bundle = new Bundle();
        InterfaceC25705F.d dVar = this.f9160a;
        if (i10 < 3 || !f9148k.m32083a(dVar)) {
            bundle.putBundle(f9150m, dVar.m32085d(i10));
        }
        boolean z10 = this.f9161b;
        if (z10) {
            bundle.putBoolean(f9151n, z10);
        }
        long j10 = this.f9162c;
        if (j10 != C16311C.TIME_UNSET) {
            bundle.putLong(f9152o, j10);
        }
        long j11 = this.f9163d;
        if (j11 != C16311C.TIME_UNSET) {
            bundle.putLong(f9153p, j11);
        }
        long j12 = this.f9164e;
        if (i10 < 3 || j12 != 0) {
            bundle.putLong(f9154q, j12);
        }
        int i11 = this.f9165f;
        if (i11 != 0) {
            bundle.putInt(f9155r, i11);
        }
        long j13 = this.f9166g;
        if (j13 != 0) {
            bundle.putLong(f9156s, j13);
        }
        long j14 = this.f9167h;
        if (j14 != C16311C.TIME_UNSET) {
            bundle.putLong(f9157t, j14);
        }
        long j15 = this.f9168i;
        if (j15 != C16311C.TIME_UNSET) {
            bundle.putLong(f9158u, j15);
        }
        long j16 = this.f9169j;
        if (i10 >= 3 && j16 == 0) {
            return bundle;
        }
        bundle.putLong(f9159v, j16);
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C2793u4.class == obj.getClass()) {
            C2793u4 c2793u4 = (C2793u4) obj;
            if (this.f9162c == c2793u4.f9162c && this.f9160a.equals(c2793u4.f9160a) && this.f9161b == c2793u4.f9161b && this.f9163d == c2793u4.f9163d && this.f9164e == c2793u4.f9164e && this.f9165f == c2793u4.f9165f && this.f9166g == c2793u4.f9166g && this.f9167h == c2793u4.f9167h && this.f9168i == c2793u4.f9168i && this.f9169j == c2793u4.f9169j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f9160a, Boolean.valueOf(this.f9161b));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SessionPositionInfo {PositionInfo {mediaItemIndex=");
        InterfaceC25705F.d dVar = this.f9160a;
        sb2.append(dVar.f88389b);
        sb2.append(", periodIndex=");
        sb2.append(dVar.f88392e);
        sb2.append(", positionMs=");
        sb2.append(dVar.f88393f);
        sb2.append(", contentPositionMs=");
        sb2.append(dVar.f88394g);
        sb2.append(", adGroupIndex=");
        sb2.append(dVar.f88395h);
        sb2.append(", adIndexInAdGroup=");
        sb2.append(dVar.f88396i);
        sb2.append("}, isPlayingAd=");
        sb2.append(this.f9161b);
        sb2.append(", eventTimeMs=");
        sb2.append(this.f9162c);
        sb2.append(", durationMs=");
        sb2.append(this.f9163d);
        sb2.append(", bufferedPositionMs=");
        sb2.append(this.f9164e);
        sb2.append(", bufferedPercentage=");
        sb2.append(this.f9165f);
        sb2.append(", totalBufferedDurationMs=");
        sb2.append(this.f9166g);
        sb2.append(", currentLiveOffsetMs=");
        sb2.append(this.f9167h);
        sb2.append(", contentDurationMs=");
        sb2.append(this.f9168i);
        sb2.append(", contentBufferedPositionMs=");
        return C1365k.m2298b(this.f9169j, "}", sb2);
    }
}
