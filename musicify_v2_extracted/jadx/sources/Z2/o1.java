package Z2;

import android.content.ComponentName;
import android.content.Context;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f27841a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27842b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f27843c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C2792z0 f27844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f27845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AtomicInteger f27847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C2788x0 f27848h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final AtomicBoolean f27849i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f27850j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f27851k;
    public final boolean l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Integer f27852m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final ComponentName f27853n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C2780t0 f27854o;

    public o1(Context context, int i10, boolean z10, C2792z0 c2792z0, int i11, boolean z11, AtomicInteger atomicInteger, C2788x0 c2788x0, AtomicBoolean atomicBoolean, long j10, int i12, boolean z12, Integer num, ComponentName componentName, C2780t0 c2780t0) {
        this.f27841a = context;
        this.f27842b = i10;
        this.f27843c = z10;
        this.f27844d = c2792z0;
        this.f27845e = i11;
        this.f27846f = z11;
        this.f27847g = atomicInteger;
        this.f27848h = c2788x0;
        this.f27849i = atomicBoolean;
        this.f27850j = j10;
        this.f27851k = i12;
        this.l = z12;
        this.f27852m = num;
        this.f27853n = componentName;
        this.f27854o = c2780t0;
    }

    public static o1 a(o1 o1Var, int i10, AtomicInteger atomicInteger, C2788x0 c2788x0, AtomicBoolean atomicBoolean, long j10, int i11, Integer num, int i12) {
        Context context = o1Var.f27841a;
        int i13 = o1Var.f27842b;
        boolean z10 = o1Var.f27843c;
        C2792z0 c2792z0 = o1Var.f27844d;
        int i14 = (i12 & 16) != 0 ? o1Var.f27845e : i10;
        boolean z11 = (i12 & 32) != 0 ? o1Var.f27846f : true;
        AtomicInteger atomicInteger2 = (i12 & 64) != 0 ? o1Var.f27847g : atomicInteger;
        C2788x0 c2788x1 = (i12 & 128) != 0 ? o1Var.f27848h : c2788x0;
        AtomicBoolean atomicBoolean2 = (i12 & 256) != 0 ? o1Var.f27849i : atomicBoolean;
        long j11 = (i12 & 512) != 0 ? o1Var.f27850j : j10;
        int i15 = (i12 & 1024) != 0 ? o1Var.f27851k : i11;
        o1Var.getClass();
        boolean z12 = (i12 & 4096) != 0 ? o1Var.l : true;
        Integer num2 = (i12 & com.google.android.exoplayer2.C.ROLE_FLAG_EASY_TO_READ) != 0 ? o1Var.f27852m : num;
        ComponentName componentName = o1Var.f27853n;
        Integer num3 = num2;
        C2780t0 c2780t0 = o1Var.f27854o;
        o1Var.getClass();
        return new o1(context, i13, z10, c2792z0, i14, z11, atomicInteger2, c2788x1, atomicBoolean2, j11, i15, z12, num3, componentName, c2780t0);
    }

    public final o1 b(C2788x0 c2788x0, int i10) {
        return a(this, i10, null, c2788x0, null, 0L, 0, null, 65391);
    }

    public final o1 c(Z0 z10) {
        return a(b(z10.f27716b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), 0L, 0, null, 65215);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof o1) {
            o1 o1Var = (o1) obj;
            if (this.f27841a.equals(o1Var.f27841a) && this.f27842b == o1Var.f27842b && this.f27843c == o1Var.f27843c && this.f27844d.equals(o1Var.f27844d) && this.f27845e == o1Var.f27845e && this.f27846f == o1Var.f27846f && kotlin.jvm.internal.l.c(this.f27847g, o1Var.f27847g) && kotlin.jvm.internal.l.c(this.f27848h, o1Var.f27848h) && kotlin.jvm.internal.l.c(this.f27849i, o1Var.f27849i) && this.f27850j == o1Var.f27850j && this.f27851k == o1Var.f27851k && this.l == o1Var.l && kotlin.jvm.internal.l.c(this.f27852m, o1Var.f27852m) && kotlin.jvm.internal.l.c(this.f27853n, o1Var.f27853n) && this.f27854o.equals(o1Var.f27854o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = F9.j.b(I.W.a(-1, I.W.a(this.f27851k, F9.h.b((this.f27849i.hashCode() + ((this.f27848h.hashCode() + ((this.f27847g.hashCode() + F9.j.b(I.W.a(this.f27845e, (this.f27844d.hashCode() + F9.j.b(I.W.a(this.f27842b, this.f27841a.hashCode() * 31, 31), 31, this.f27843c)) * 31, 31), 31, this.f27846f)) * 31)) * 31)) * 31, 31, this.f27850j), 31), 31), 31, this.l);
        Integer num = this.f27852m;
        int iHashCode = (iB + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.f27853n;
        return this.f27854o.hashCode() + ((iHashCode + (componentName != null ? componentName.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TranslationContext(context=" + this.f27841a + ", appWidgetId=" + this.f27842b + ", isRtl=" + this.f27843c + ", layoutConfiguration=" + this.f27844d + ", itemPosition=" + this.f27845e + ", isLazyCollectionDescendant=" + this.f27846f + ", lastViewId=" + this.f27847g + ", parentContext=" + this.f27848h + ", isBackgroundSpecified=" + this.f27849i + ", layoutSize=" + ((Object) O1.h.d(this.f27850j)) + ", layoutCollectionViewId=" + this.f27851k + ", layoutCollectionItemId=-1, canUseSelectableGroup=" + this.l + ", actionTargetId=" + this.f27852m + ", actionBroadcastReceiver=" + this.f27853n + ", glanceComponents=" + this.f27854o + ')';
    }
}
