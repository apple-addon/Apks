package p630f1;

import p179I8.C2316a;
import p419U0.C6543c;
import p683i1.C19080w;

/* JADX INFO: renamed from: f1.c */
/* JADX INFO: compiled from: MusicApp */
/* JADX INFO: loaded from: classes.dex */
public final class C18356c {

    /* JADX INFO: renamed from: a */
    public final long f58997a;

    /* JADX INFO: renamed from: b */
    public final long f58998b;

    /* JADX INFO: renamed from: c */
    public final long f58999c;

    /* JADX INFO: renamed from: d */
    public final boolean f59000d;

    /* JADX INFO: renamed from: e */
    public final float f59001e;

    /* JADX INFO: renamed from: f */
    public final long f59002f;

    /* JADX INFO: renamed from: g */
    public final long f59003g;

    /* JADX INFO: renamed from: h */
    public final boolean f59004h;

    /* JADX INFO: renamed from: i */
    public boolean f59005i;

    public C18356c(long j10, long j11, long j12, boolean z10, float f10, long j13, long j14, boolean z11) {
        this.f58997a = j10;
        this.f58998b = j11;
        this.f58999c = j12;
        this.f59000d = z10;
        this.f59001e = f10;
        this.f59002f = j13;
        this.f59003g = j14;
        this.f59004h = z11;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("IndirectPointerInputChange(id=");
        sb2.append((Object) C19080w.m25296b(this.f58997a));
        sb2.append(", uptimeMillis=");
        sb2.append(this.f58998b);
        sb2.append(", position=");
        sb2.append((Object) C6543c.m8818h(this.f58999c));
        sb2.append(", pressed=");
        sb2.append(this.f59000d);
        sb2.append(", pressure=");
        sb2.append(this.f59001e);
        sb2.append(", previousUptimeMillis=");
        sb2.append(this.f59002f);
        sb2.append(", previousPosition=");
        sb2.append((Object) C6543c.m8818h(this.f59003g));
        sb2.append(", previousPressed=");
        sb2.append(this.f59004h);
        sb2.append(", isConsumed=");
        return C2316a.m3648a(sb2, this.f59005i, ')');
    }
}
