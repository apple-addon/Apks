package p683i1;

import bi.C10085x;
import java.util.ArrayList;
import p419U0.C6543c;

/* JADX INFO: renamed from: i1.x */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C19081x {

    /* JADX INFO: renamed from: a */
    public final long f61093a;

    /* JADX INFO: renamed from: b */
    public final long f61094b;

    /* JADX INFO: renamed from: c */
    public final long f61095c;

    /* JADX INFO: renamed from: d */
    public final boolean f61096d;

    /* JADX INFO: renamed from: e */
    public final float f61097e;

    /* JADX INFO: renamed from: f */
    public final long f61098f;

    /* JADX INFO: renamed from: g */
    public final long f61099g;

    /* JADX INFO: renamed from: h */
    public final boolean f61100h;

    /* JADX INFO: renamed from: i */
    public final int f61101i;

    /* JADX INFO: renamed from: j */
    public final long f61102j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f61103k;

    /* JADX INFO: renamed from: l */
    public final long f61104l;

    /* JADX INFO: renamed from: m */
    public boolean f61105m;

    /* JADX INFO: renamed from: n */
    public boolean f61106n;

    /* JADX INFO: renamed from: o */
    public C19081x f61107o;

    public C19081x() {
        throw null;
    }

    public C19081x(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, boolean z12, int i10, long j15) {
        this.f61093a = j10;
        this.f61094b = j11;
        this.f61095c = j12;
        this.f61096d = z10;
        this.f61097e = f10;
        this.f61098f = j13;
        this.f61099g = j14;
        this.f61100h = z11;
        this.f61101i = i10;
        this.f61102j = j15;
        this.f61104l = 0L;
        this.f61105m = z12;
        this.f61106n = z12;
    }

    /* JADX INFO: renamed from: a */
    public final void m25297a() {
        C19081x c19081x = this.f61107o;
        if (c19081x == null) {
            this.f61105m = true;
            this.f61106n = true;
        } else if (c19081x != null) {
            c19081x.m25297a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m25298b() {
        C19081x c19081x = this.f61107o;
        if (c19081x != null) {
            return c19081x.m25298b();
        }
        return this.f61105m || this.f61106n;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PointerInputChange(id=");
        sb2.append((Object) C19080w.m25296b(this.f61093a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f61094b);
        sb2.append(", position=");
        sb2.append((Object) C6543c.m8818h(this.f61095c));
        sb2.append(", pressed=");
        sb2.append(this.f61096d);
        sb2.append(", pressure=");
        sb2.append(this.f61097e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f61098f);
        sb2.append(", previousPosition=");
        sb2.append((Object) C6543c.m8818h(this.f61099g));
        sb2.append(", previousPressed=");
        sb2.append(this.f61100h);
        sb2.append(", isConsumed=");
        sb2.append(m25298b());
        sb2.append(", type=");
        sb2.append((Object) C19047I.m25261a(this.f61101i));
        sb2.append(", historical=");
        Object obj = this.f61103k;
        if (obj == null) {
            obj = C10085x.f36819a;
        }
        sb2.append(obj);
        sb2.append(",scrollDelta=");
        sb2.append((Object) C6543c.m8818h(this.f61102j));
        sb2.append(')');
        return sb2.toString();
    }

    public C19081x(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11, int i10, ArrayList arrayList, long j15, long j16) {
        this(j10, j11, j12, z10, f10, j13, j14, z11, false, i10, j15);
        this.f61103k = arrayList;
        this.f61104l = j16;
    }
}
