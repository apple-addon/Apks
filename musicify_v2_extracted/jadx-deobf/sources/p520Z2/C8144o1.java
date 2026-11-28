package p520Z2;

import android.content.ComponentName;
import android.content.Context;
import com.google.android.exoplayer2.C16311C;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.C19981l;
import p118F9.C1362h;
import p118F9.C1364j;
import p170I.C2084W;
import p295O1.C4294h;

/* JADX INFO: renamed from: Z2.o1 */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C8144o1 {

    /* JADX INFO: renamed from: a */
    public final Context f28234a;

    /* JADX INFO: renamed from: b */
    public final int f28235b;

    /* JADX INFO: renamed from: c */
    public final boolean f28236c;

    /* JADX INFO: renamed from: d */
    public final C8170z0 f28237d;

    /* JADX INFO: renamed from: e */
    public final int f28238e;

    /* JADX INFO: renamed from: f */
    public final boolean f28239f;

    /* JADX INFO: renamed from: g */
    public final AtomicInteger f28240g;

    /* JADX INFO: renamed from: h */
    public final C8166x0 f28241h;

    /* JADX INFO: renamed from: i */
    public final AtomicBoolean f28242i;

    /* JADX INFO: renamed from: j */
    public final long f28243j;

    /* JADX INFO: renamed from: k */
    public final int f28244k;

    /* JADX INFO: renamed from: l */
    public final boolean f28245l;

    /* JADX INFO: renamed from: m */
    public final Integer f28246m;

    /* JADX INFO: renamed from: n */
    public final ComponentName f28247n;

    /* JADX INFO: renamed from: o */
    public final C8158t0 f28248o;

    public C8144o1(Context context, int i10, boolean z10, C8170z0 c8170z0, int i11, boolean z11, AtomicInteger atomicInteger, C8166x0 c8166x0, AtomicBoolean atomicBoolean, long j10, int i12, boolean z12, Integer num, ComponentName componentName, C8158t0 c8158t0) {
        this.f28234a = context;
        this.f28235b = i10;
        this.f28236c = z10;
        this.f28237d = c8170z0;
        this.f28238e = i11;
        this.f28239f = z11;
        this.f28240g = atomicInteger;
        this.f28241h = c8166x0;
        this.f28242i = atomicBoolean;
        this.f28243j = j10;
        this.f28244k = i12;
        this.f28245l = z12;
        this.f28246m = num;
        this.f28247n = componentName;
        this.f28248o = c8158t0;
    }

    /* JADX INFO: renamed from: a */
    public static C8144o1 m10669a(C8144o1 c8144o1, int i10, AtomicInteger atomicInteger, C8166x0 c8166x0, AtomicBoolean atomicBoolean, long j10, int i11, Integer num, int i12) {
        Context context = c8144o1.f28234a;
        int i13 = c8144o1.f28235b;
        boolean z10 = c8144o1.f28236c;
        C8170z0 c8170z0 = c8144o1.f28237d;
        int i14 = (i12 & 16) != 0 ? c8144o1.f28238e : i10;
        boolean z11 = (i12 & 32) != 0 ? c8144o1.f28239f : true;
        AtomicInteger atomicInteger2 = (i12 & 64) != 0 ? c8144o1.f28240g : atomicInteger;
        C8166x0 c8166x1 = (i12 & 128) != 0 ? c8144o1.f28241h : c8166x0;
        AtomicBoolean atomicBoolean2 = (i12 & 256) != 0 ? c8144o1.f28242i : atomicBoolean;
        long j11 = (i12 & 512) != 0 ? c8144o1.f28243j : j10;
        int i15 = (i12 & 1024) != 0 ? c8144o1.f28244k : i11;
        c8144o1.getClass();
        boolean z12 = (i12 & 4096) != 0 ? c8144o1.f28245l : true;
        Integer num2 = (i12 & C16311C.ROLE_FLAG_EASY_TO_READ) != 0 ? c8144o1.f28246m : num;
        ComponentName componentName = c8144o1.f28247n;
        Integer num3 = num2;
        C8158t0 c8158t0 = c8144o1.f28248o;
        c8144o1.getClass();
        return new C8144o1(context, i13, z10, c8170z0, i14, z11, atomicInteger2, c8166x1, atomicBoolean2, j11, i15, z12, num3, componentName, c8158t0);
    }

    /* JADX INFO: renamed from: b */
    public final C8144o1 m10670b(C8166x0 c8166x0, int i10) {
        return m10669a(this, i10, null, c8166x0, null, 0L, 0, null, 65391);
    }

    /* JADX INFO: renamed from: c */
    public final C8144o1 m10671c(C8099Z0 c8099z0) {
        return m10669a(m10670b(c8099z0.f28108b, 0), 0, new AtomicInteger(-1), null, new AtomicBoolean(false), 0L, 0, null, 65215);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8144o1) {
            C8144o1 c8144o1 = (C8144o1) obj;
            if (this.f28234a.equals(c8144o1.f28234a) && this.f28235b == c8144o1.f28235b && this.f28236c == c8144o1.f28236c && this.f28237d.equals(c8144o1.f28237d) && this.f28238e == c8144o1.f28238e && this.f28239f == c8144o1.f28239f && C19981l.m26521c(this.f28240g, c8144o1.f28240g) && C19981l.m26521c(this.f28241h, c8144o1.f28241h) && C19981l.m26521c(this.f28242i, c8144o1.f28242i) && this.f28243j == c8144o1.f28243j && this.f28244k == c8144o1.f28244k && this.f28245l == c8144o1.f28245l && C19981l.m26521c(this.f28246m, c8144o1.f28246m) && C19981l.m26521c(this.f28247n, c8144o1.f28247n) && this.f28248o.equals(c8144o1.f28248o)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iM2296b = C1364j.m2296b(C2084W.m3470a(-1, C2084W.m3470a(this.f28244k, C1362h.m2292b((this.f28242i.hashCode() + ((this.f28241h.hashCode() + ((this.f28240g.hashCode() + C1364j.m2296b(C2084W.m3470a(this.f28238e, (this.f28237d.hashCode() + C1364j.m2296b(C2084W.m3470a(this.f28235b, this.f28234a.hashCode() * 31, 31), 31, this.f28236c)) * 31, 31), 31, this.f28239f)) * 31)) * 31)) * 31, 31, this.f28243j), 31), 31), 31, this.f28245l);
        Integer num = this.f28246m;
        int iHashCode = (iM2296b + (num == null ? 0 : num.hashCode())) * 31;
        ComponentName componentName = this.f28247n;
        return this.f28248o.hashCode() + ((iHashCode + (componentName != null ? componentName.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "TranslationContext(context=" + this.f28234a + ", appWidgetId=" + this.f28235b + ", isRtl=" + this.f28236c + ", layoutConfiguration=" + this.f28237d + ", itemPosition=" + this.f28238e + ", isLazyCollectionDescendant=" + this.f28239f + ", lastViewId=" + this.f28240g + ", parentContext=" + this.f28241h + ", isBackgroundSpecified=" + this.f28242i + ", layoutSize=" + ((Object) C4294h.m6478d(this.f28243j)) + ", layoutCollectionViewId=" + this.f28244k + ", layoutCollectionItemId=-1, canUseSelectableGroup=" + this.f28245l + ", actionTargetId=" + this.f28246m + ", actionBroadcastReceiver=" + this.f28247n + ", glanceComponents=" + this.f28248o + ')';
    }
}
